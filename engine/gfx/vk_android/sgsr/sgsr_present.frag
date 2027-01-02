#version 450
//============================================================================================================
//
//
//                  Copyright (c) 2025, Qualcomm Innovation Center, Inc. All rights reserved.
//                              SPDX-License-Identifier: BSD-3-Clause
//
//============================================================================================================
// Snapdragon Game Super Resolution 1 (SGSR 1) as the present's scaling step (vka_present.c sgsr_copy, DM_VK_PRESENT_SGSR), from Qualcomm's
// sgsr/v1/include/glsl/sgsr1_shader_mobile_edge_direction.frag (https://github.com/SnapdragonStudios/snapdragon-gsr, d926f074), under its licence:
//
// Copyright (c) 2023, Qualcomm Innovation Center, Inc. All rights reserved.
//
// Redistribution and use in source and binary forms, with or without
// modification, are permitted provided that the following conditions are met:
//
// 1. Redistributions of source code must retain the above copyright notice,
//    this list of conditions and the following disclaimer.
//
// 2. Redistributions in binary form must reproduce the above copyright notice,
//    this list of conditions and the following disclaimer in the documentation
//    and/or other materials provided with the distribution.
//
// 3. Neither the name of the copyright holder nor the names of its contributors
//    may be used to endorse or promote products derived from this software
//    without specific prior written permission.
//
// THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
// AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
// IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
// ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE
// LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
// CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
// SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
// INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
// CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
// ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
// POSSIBILITY OF SUCH DAMAGE.
//
// SPDX-License-Identifier: BSD-3-Clause
//============================================================================================================
// The window texture's crop drawn into the letterbox of the swapchain image in one pass, drawn with fsr.vert's covering triangle (as the CRT look, crt/crt.frag).
// The swapchain pixel q is turned back to the letterbox pixel by q.x * m.xy + q.y * m.zw + t (fsr_copy's turns, for a pre-rotated swapchain), and the letterbox's
// own l in 0..1 to the texture coordinate uv.xy + l * uv.zw (uv.w < 0: the texture is stored bottom-up). Qualcomm's configuration as in ndsr_sgsr.comp:
// OperationMode 1 (RGBA: green leads the edge test), UseEdgeDirection, EdgeThreshold 8/255, EdgeSharpness 2.0. The input is the game's display-encoded picture and
// the target a UNORM swapchain image, so Qualcomm's clamp to 0..1 stays
precision mediump float;
precision highp int;
layout(set = 0, binding = 0) uniform mediump sampler2D ps0;
layout(push_constant) uniform P {
    ivec4 m; ivec2 t;
    highp vec2 size;          // the letterbox in pixels (dw, dh)
    highp vec4 uv;            // texture coordinates = uv.xy + l * uv.zw
    highp vec4 ViewportInfo;  // 1 / texture width, 1 / texture height, texture width, texture height
    highp vec4 tune;          // x: edge sharpness (<=0 skips SGSR edge pass), y: smart vibrance, z: S-curve micro-contrast, w: FXAA (>0.5 enables)
} pc;
layout(location = 0) out vec4 o;

#define OperationMode 1
#define UseEdgeDirection
#define EdgeThreshold 8.0/255.0

float fastLanczos2(float x)
{
	float wA = x-4.0;
	float wB = x*wA-wA;
	wA *= wA;
	return wB*wA;
}

vec2 weightY(float dx, float dy, float c, vec3 data)
{
	float std = data.x;
	vec2 dir = data.yz;

	float edgeDis = ((dx*dir.y)+(dy*dir.x));
	float x = (((dx*dx)+(dy*dy))+((edgeDis*edgeDis)*((clamp(((c*c)*std),0.0,1.0)*0.7)+-1.0)));

	float w = fastLanczos2(x);
	return vec2(w, w * c);
}

vec2 edgeDirection(vec4 left, vec4 right)
{
	vec2 dir;
	float RxLz = (right.x + (-left.z));
	float RwLy = (right.w + (-left.y));
	vec2 delta;
	delta.x = (RxLz + RwLy);
	delta.y = (RxLz + (-RwLy));
	float lengthInv = inversesqrt((delta.x * delta.x+ 3.075740e-05) + (delta.y * delta.y));
	dir.x = (delta.x * lengthInv);
	dir.y = (delta.y * lengthInv);
	return dir;
}

void main()
{
	ivec2 q = ivec2(gl_FragCoord.xy);
	highp vec2 lp = vec2(q.x * pc.m.xy + q.y * pc.m.zw + pc.t) + 0.5;
	highp vec2 in_TEXCOORD0 = pc.uv.xy + (lp / pc.size) * pc.uv.zw;
	highp vec4 ViewportInfo = pc.ViewportInfo;

	vec4 color;
	color.xyz = textureLod(ps0,in_TEXCOORD0.xy,0.0).xyz;

	// Optional fast single-pass FXAA (only touches high-contrast jagged edges; skips flat/subtle areas)
	bool fxaaOn = pc.tune.w > 0.5;
	if (fxaaOn)
	{
		highp vec2 rcp = ViewportInfo.xy;
		vec3 rgbNW = textureLod(ps0, in_TEXCOORD0 + vec2(-0.5, -0.5) * rcp, 0.0).xyz;
		vec3 rgbNE = textureLod(ps0, in_TEXCOORD0 + vec2( 0.5, -0.5) * rcp, 0.0).xyz;
		vec3 rgbSW = textureLod(ps0, in_TEXCOORD0 + vec2(-0.5,  0.5) * rcp, 0.0).xyz;
		vec3 rgbSE = textureLod(ps0, in_TEXCOORD0 + vec2( 0.5,  0.5) * rcp, 0.0).xyz;
		const vec3 lumW = vec3(0.299, 0.587, 0.114);
		float lumaM  = dot(color.xyz, lumW);
		float lumaNW = dot(rgbNW, lumW);
		float lumaNE = dot(rgbNE, lumW);
		float lumaSW = dot(rgbSW, lumW);
		float lumaSE = dot(rgbSE, lumW);
		float lumaMin = min(lumaM, min(min(lumaNW, lumaNE), min(lumaSW, lumaSE)));
		float lumaMax = max(lumaM, max(max(lumaNW, lumaNE), max(lumaSW, lumaSE)));
		if (lumaMax - lumaMin >= max(0.05, lumaMax * 0.125))
		{
			vec2 dir;
			dir.x = -((lumaNW + lumaNE) - (lumaSW + lumaSE));
			dir.y =  ((lumaNW + lumaSW) - (lumaNE + lumaSE));
			float dirReduce = max((lumaNW + lumaNE + lumaSW + lumaSE) * 0.03125, 0.0078125);
			float rcpDirMin = 1.0 / (min(abs(dir.x), abs(dir.y)) + dirReduce);
			highp vec2 stepUv = clamp(dir * rcpDirMin, vec2(-4.0), vec2(4.0)) * rcp;
			vec3 rgbA = 0.5 * (
				textureLod(ps0, in_TEXCOORD0 + stepUv * (1.0 / 3.0 - 0.5), 0.0).xyz +
				textureLod(ps0, in_TEXCOORD0 + stepUv * (2.0 / 3.0 - 0.5), 0.0).xyz);
			vec3 rgbB = rgbA * 0.5 + 0.25 * (
				textureLod(ps0, in_TEXCOORD0 + stepUv * -0.5, 0.0).xyz +
				textureLod(ps0, in_TEXCOORD0 + stepUv *  0.5, 0.0).xyz);
			float lumaB = dot(rgbB, lumW);
			color.xyz = (lumaB < lumaMin || lumaB > lumaMax) ? rgbA : rgbB;
		}
	}

	if (pc.tune.x > 0.0)
	{
		highp vec2 imgCoord = ((in_TEXCOORD0.xy*ViewportInfo.zw)+vec2(-0.5,0.5));
		highp vec2 imgCoordPixel = floor(imgCoord);
		highp vec2 coord = (imgCoordPixel*ViewportInfo.xy);
		vec2 pl = (imgCoord+(-imgCoordPixel));
		vec4  left = textureGather(ps0,coord, OperationMode);

		float edgeVote = abs(left.z - left.y) + abs(color[OperationMode] - left.y)  + abs(color[OperationMode] - left.z) ;
		if(edgeVote > EdgeThreshold)
		{
			coord.x += ViewportInfo.x;

			vec4 right = textureGather(ps0,coord + vec2(ViewportInfo.x, 0.0), OperationMode);
			vec4 upDown;
			upDown.xy = textureGather(ps0,coord + vec2(0.0, -ViewportInfo.y),OperationMode).wz;
			upDown.zw  = textureGather(ps0,coord+ vec2(0.0, ViewportInfo.y), OperationMode).yx;

			float mean = (left.y+left.z+right.x+right.w)*0.25;
			left = left - vec4(mean);
			right = right - vec4(mean);
			upDown = upDown - vec4(mean);
			color.w =color[OperationMode] - mean;

			float sum = (((((abs(left.x)+abs(left.y))+abs(left.z))+abs(left.w))+(((abs(right.x)+abs(right.y))+abs(right.z))+abs(right.w)))+(((abs(upDown.x)+abs(upDown.y))+abs(upDown.z))+abs(upDown.w)));
			float sumMean = 1.014185e+01/sum;
			float std = (sumMean*sumMean);

			vec3 data = vec3(std, edgeDirection(left, right));
			vec2 aWY = weightY(pl.x, pl.y+1.0, upDown.x,data);
			aWY += weightY(pl.x-1.0, pl.y+1.0, upDown.y,data);
			aWY += weightY(pl.x-1.0, pl.y-2.0, upDown.z,data);
			aWY += weightY(pl.x, pl.y-2.0, upDown.w,data);
			aWY += weightY(pl.x+1.0, pl.y-1.0, left.x,data);
			aWY += weightY(pl.x, pl.y-1.0, left.y,data);
			aWY += weightY(pl.x, pl.y, left.z,data);
			aWY += weightY(pl.x+1.0, pl.y, left.w,data);
			aWY += weightY(pl.x-1.0, pl.y-1.0, right.x,data);
			aWY += weightY(pl.x-2.0, pl.y-1.0, right.y,data);
			aWY += weightY(pl.x-2.0, pl.y, right.z,data);
			aWY += weightY(pl.x-1.0, pl.y, right.w,data);

			float finalY = aWY.y/aWY.x;
			float maxY = max(max(left.y,left.z),max(right.x,right.w));
			float minY = min(min(left.y,left.z),min(right.x,right.w));
			float edgeGain = fxaaOn ? pc.tune.x * 0.55 : pc.tune.x;
			float deltaY = clamp(edgeGain*finalY, minY, maxY) -color.w;

			//smooth high contrast input
			deltaY = clamp(deltaY, -23.0 / 255.0, 23.0 / 255.0);

			color.x = clamp((color.x+deltaY),0.0,1.0);
			color.y = clamp((color.y+deltaY),0.0,1.0);
			color.z = clamp((color.z+deltaY),0.0,1.0);
		}
	}

	// Smart vibrance: boosts muted/hazy tones more than already saturated colors (zero clipping)
	if (pc.tune.y != 0.0)
	{
		float luma = dot(color.xyz, vec3(0.2126, 0.7152, 0.0722));
		float mx = max(color.x, max(color.y, color.z));
		float mn = min(color.x, min(color.y, color.z));
		float sat = mx - mn;
		color.xyz = clamp(mix(vec3(luma), color.xyz, 1.0 + pc.tune.y * (1.0 - sat)), 0.0, 1.0);
	}
	// Monotonic S-curve micro-contrast: preserves 0, 0.5 and 1.0 with zero shadow crush or highlight clip
	if (pc.tune.z != 0.0)
	{
		vec3 c = color.xyz;
		color.xyz = clamp(c + pc.tune.z * (c * (1.0 - c)) * (c - 0.5) * 4.0, 0.0, 1.0);
	}

	o = vec4(color.xyz, 1.0);
}
