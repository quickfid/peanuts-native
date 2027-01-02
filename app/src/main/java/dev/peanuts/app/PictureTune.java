package dev.peanuts.app;

import android.content.Context;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Low-cost picture quality tuning for Adreno/Vulkan (global default in Settings › Graphics › Picture, per-game override in Game settings › Graphics › Picture):
 * - Anisotropic filtering (DM_VK_ANISO: Auto / 2x / 4x / 8x; restart; safe mipmapped linear color samplers only)
 * - Mipmap sharpness (DM_VK_MIP_BIAS: Off / -0.15 / -0.30 / -0.50; restart; safe trilinear color samplers with free mip range only)
 * - SGSR sharpness (DM_VK_SGSR_SHARP: Off / Soft / Default / Crisp / Max; live via DM_CTL)
 * - Color vibrance (DM_VK_VIBRANCE: Off / 10% / 20% / 30% / 40%; live via DM_CTL, smart vibrance in present shader)
 * - Micro-contrast (DM_VK_CONTRAST: Off / Light 8% / Medium 15% / Deep 22%; live via DM_CTL, monotonic S-curve in present shader)
 */
final class PictureTune {
    private PictureTune() {}

    static final int[] ANISO_VALUES = {0, 2, 4, 8};
    static final String[] ANISO_NAMES = {"Auto (game's own)", "2x", "4x", "8x"};
    static final String[] ANISO_SHORT = {"Auto", "2x", "4x", "8x"};

    static final float[] MIP_VALUES = {0f, -0.15f, -0.30f, -0.50f};
    static final String[] MIP_NAMES = {"Off", "Low (-0.15, safest)", "Medium (-0.30, balanced)", "High (-0.50, crisp)"};
    static final String[] MIP_SHORT = {"Off", "Low (-0.15)", "Medium (-0.30)", "High (-0.50)"};

    static final float[] SGSR_VALUES = {0f, 1.0f, 2.0f, 2.6f, 3.2f};
    static final String[] SGSR_NAMES = {"Off", "Soft", "Default", "Crisp", "Max"};
    static final int SGSR_DEFAULT = 2;   // 2.0 (Qualcomm SGSR 1 default)

    static final int[] VIB_VALUES = {0, 10, 20, 30, 40};
    static final String[] VIB_NAMES = {"Off", "10% (subtle)", "20% (balanced)", "30% (vivid)", "40% (rich)"};
    static final String[] VIB_SHORT = {"Off", "10%", "20%", "30%", "40%"};

    static final int[] CON_VALUES = {0, 8, 15, 22};
    static final String[] CON_NAMES = {"Off", "Light (8%)", "Medium (15%)", "Deep (22%)"};
    static final String[] CON_SHORT = {"Off", "Light", "Medium", "Deep"};

    private static int clamp(int i, int n, int d) { return i >= 0 && i < n ? i : d; }

    // ---- Anisotropic filtering (restart) ----
    static int aniso(Context c) { return clamp(Prefs.of(c).getInt("pt_aniso", 0), ANISO_VALUES.length, 0); }
    static void anisoDefault(Context c, int i) { Prefs.of(c).edit().putInt("pt_aniso", clamp(i, ANISO_VALUES.length, 0)).commit(); }
    static boolean ownAniso(Context c, String id) { return Prefs.of(c).contains(Prefs.gameKey("pt_aniso", id)); }
    static int aniso(Context c, String id) { return clamp(Prefs.of(c).getInt(Prefs.gameKey("pt_aniso", id), aniso(c)), ANISO_VALUES.length, 0); }
    static void aniso(Context c, String id, Integer i) {
        if (i == null) Prefs.of(c).edit().remove(Prefs.gameKey("pt_aniso", id)).commit();
        else Prefs.of(c).edit().putInt(Prefs.gameKey("pt_aniso", id), clamp(i, ANISO_VALUES.length, 0)).commit();
    }

    // ---- Mipmap sharpness / LOD bias (restart) ----
    static int mip(Context c) { return clamp(Prefs.of(c).getInt("pt_mip", 0), MIP_VALUES.length, 0); }
    static void mipDefault(Context c, int i) { Prefs.of(c).edit().putInt("pt_mip", clamp(i, MIP_VALUES.length, 0)).commit(); }
    static boolean ownMip(Context c, String id) { return Prefs.of(c).contains(Prefs.gameKey("pt_mip", id)); }
    static int mip(Context c, String id) { return clamp(Prefs.of(c).getInt(Prefs.gameKey("pt_mip", id), mip(c)), MIP_VALUES.length, 0); }
    static void mip(Context c, String id, Integer i) {
        if (i == null) Prefs.of(c).edit().remove(Prefs.gameKey("pt_mip", id)).commit();
        else Prefs.of(c).edit().putInt(Prefs.gameKey("pt_mip", id), clamp(i, MIP_VALUES.length, 0)).commit();
    }

    // ---- SGSR 1 sharpness (live) ----
    static int sgsrSharp(Context c) { return clamp(Prefs.of(c).getInt("pt_sgsr_sharp", SGSR_DEFAULT), SGSR_VALUES.length, SGSR_DEFAULT); }
    static void sgsrSharpDefault(Context c, int i) { Prefs.of(c).edit().putInt("pt_sgsr_sharp", clamp(i, SGSR_VALUES.length, SGSR_DEFAULT)).commit(); }
    static boolean ownSgsrSharp(Context c, String id) { return Prefs.of(c).contains(Prefs.gameKey("pt_sgsr_sharp", id)); }
    static int sgsrSharp(Context c, String id) { return clamp(Prefs.of(c).getInt(Prefs.gameKey("pt_sgsr_sharp", id), sgsrSharp(c)), SGSR_VALUES.length, SGSR_DEFAULT); }
    static void sgsrSharp(Context c, String id, Integer i) {
        if (i == null) Prefs.of(c).edit().remove(Prefs.gameKey("pt_sgsr_sharp", id)).commit();
        else Prefs.of(c).edit().putInt(Prefs.gameKey("pt_sgsr_sharp", id), clamp(i, SGSR_VALUES.length, SGSR_DEFAULT)).commit();
        push(c, id);
    }

    // ---- Smart vibrance (live) ----
    static int vibrance(Context c) { return clamp(Prefs.of(c).getInt("pt_vibrance", 0), VIB_VALUES.length, 0); }
    static void vibranceDefault(Context c, int i) { Prefs.of(c).edit().putInt("pt_vibrance", clamp(i, VIB_VALUES.length, 0)).commit(); }
    static boolean ownVibrance(Context c, String id) { return Prefs.of(c).contains(Prefs.gameKey("pt_vibrance", id)); }
    static int vibrance(Context c, String id) { return clamp(Prefs.of(c).getInt(Prefs.gameKey("pt_vibrance", id), vibrance(c)), VIB_VALUES.length, 0); }
    static void vibrance(Context c, String id, Integer i) {
        if (i == null) Prefs.of(c).edit().remove(Prefs.gameKey("pt_vibrance", id)).commit();
        else Prefs.of(c).edit().putInt(Prefs.gameKey("pt_vibrance", id), clamp(i, VIB_VALUES.length, 0)).commit();
        push(c, id);
    }

    // ---- Micro-contrast (live) ----
    static int contrast(Context c) { return clamp(Prefs.of(c).getInt("pt_contrast", 0), CON_VALUES.length, 0); }
    static void contrastDefault(Context c, int i) { Prefs.of(c).edit().putInt("pt_contrast", clamp(i, CON_VALUES.length, 0)).commit(); }
    static boolean ownContrast(Context c, String id) { return Prefs.of(c).contains(Prefs.gameKey("pt_contrast", id)); }
    static int contrast(Context c, String id) { return clamp(Prefs.of(c).getInt(Prefs.gameKey("pt_contrast", id), contrast(c)), CON_VALUES.length, 0); }
    static void contrast(Context c, String id, Integer i) {
        if (i == null) Prefs.of(c).edit().remove(Prefs.gameKey("pt_contrast", id)).commit();
        else Prefs.of(c).edit().putInt(Prefs.gameKey("pt_contrast", id), clamp(i, CON_VALUES.length, 0)).commit();
        push(c, id);
    }

    // ---- Fast single-pass FXAA (live) ----
    static boolean fxaa(Context c) { return Prefs.of(c).getBoolean("pt_fxaa", false); }
    static void fxaaDefault(Context c, boolean on) { Prefs.of(c).edit().putBoolean("pt_fxaa", on).commit(); }
    static boolean ownFxaa(Context c, String id) { return Prefs.of(c).contains(Prefs.gameKey("pt_fxaa", id)); }
    static boolean fxaa(Context c, String id) { return Prefs.of(c).getBoolean(Prefs.gameKey("pt_fxaa", id), fxaa(c)); }
    static void fxaa(Context c, String id, Boolean on) {
        if (on == null) Prefs.of(c).edit().remove(Prefs.gameKey("pt_fxaa", id)).commit();
        else Prefs.of(c).edit().putBoolean(Prefs.gameKey("pt_fxaa", id), on).commit();
        push(c, id);
    }

    /** Host environment lines for game launch (env.txt / Extra environment come later and win). */
    static void env(Context c, String id, List<String> env) {
        int a = ANISO_VALUES[aniso(c, id)];
        if (a > 0) env.add("DM_VK_ANISO=" + a);
        float m = MIP_VALUES[mip(c, id)];
        if (m < 0f) env.add(String.format(Locale.US, "DM_VK_MIP_BIAS=%.2f", m));
        int si = sgsrSharp(c, id);
        if (si != SGSR_DEFAULT) env.add(String.format(Locale.US, "DM_VK_SGSR_SHARP=%.2f", SGSR_VALUES[si]));
        int v = VIB_VALUES[vibrance(c, id)];
        if (v != 0) env.add("DM_VK_VIBRANCE=" + v);
        int con = CON_VALUES[contrast(c, id)];
        if (con != 0) env.add("DM_VK_CONTRAST=" + con);
        if (fxaa(c, id)) env.add("DM_VK_FXAA=1");
    }

    /** Live present-shader lines pushed through DM_CTL when changed in-game or while running. */
    static List<String> liveLines(Context c, String id) {
        List<String> out = new ArrayList<>(4);
        out.add(String.format(Locale.US, "DM_VK_SGSR_SHARP=%.2f", SGSR_VALUES[sgsrSharp(c, id)]));
        out.add("DM_VK_VIBRANCE=" + VIB_VALUES[vibrance(c, id)]);
        out.add("DM_VK_CONTRAST=" + CON_VALUES[contrast(c, id)]);
        out.add("DM_VK_FXAA=" + (fxaa(c, id) ? 1 : 0));
        return out;
    }

    private static void push(Context c, String id) {
        File ext = c.getExternalFilesDir(null);
        if (ext == null) return;
        try (FileWriter w = new FileWriter(new File(ext, "ctl.txt"), true)) {
            StringBuilder b = new StringBuilder();
            for (String l : liveLines(c, id)) b.append("env ").append(l).append('\n');
            w.write(b.toString());
        } catch (IOException e) {
            Native.note("[RED] picture tune: could not send live setting (" + e.getMessage() + "); applies at next start");
        }
    }
}
