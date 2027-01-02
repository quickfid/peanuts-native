package dev.peanuts.app;

/**
 * Sticks: Floating and Hidden, the pure rule (TouchControls): which stick a new touch takes. It runs the host's own hit test first (input_map.c hit(): the control
 * nearest in its radii within its grab, 1.5 for a button, 1.3 for the D-pad, 1.4 for a stick), so the launcher never floats a touch the host gives a button or the D-pad.
 * Otherwise the touch floats the nearest free stick whose zone holds it: Floating, ZONE radii around the stick; Hidden and Swipe, the stick's half of the view.
 * Each stick has its own mode (the layout's stick "mode": fixed, floating, hidden, swipe; swipe for the right stick only). In these modes
 * TouchControls gives the host the sticks parked off the view and sends that pointer shifted by (parked centre − touch-down point), so the host sees it come down on
 * the stick's centre and tilts the stick from there: no host change, every host build takes it.
 * A floated touch waits for its first move (settle()): once it moves it is the stick, and a tap, lifted before it moves, goes to the game's touchscreen where it came
 * down (no stick there for the host), also on a stick's own spot. So Floating and Hidden take no tap from the game.
 * Swipe (the right stick, a camera): the stick follows the finger's speed, not its place (swipe()), and goes back to the centre once the finger rests SWIPE_REST_MS.
 * Plain Java, no Android: packer/tests/test_android_sticks.py runs StickFloatJvmTest on it.
 */
final class StickFloat {
    static final int STICK = 1, DPAD = 2;   // input_map.h NXT_*
    /** A button and the ring around it (1.5 radii, the touch feel of #2303: the middle between two buttons pressed together, else the game's touch screen)
     *  never float a stick, so a stick and the buttons next to it feel the same */
    static final float BUTTON_GRAB = 1.5f;
    // shortcut: a fixed zone, in the stick's radii; a hold or a drag that starts in it is the stick's, not the game's touchscreen (a tap still reaches the game)
    // Widen it if thumbs miss the stick, narrow it if a game loses touch drags near the edges
    static final float ZONE = 2.5f;
    static final int WAIT = 0, FLOAT = 1, TAP = 2, NONE = 3;   // settle()
    /** A stick's mode, at its index in MODES (the format's names, ControlsDoc.MODES) */
    static final int FIXED = 0, FLOATING = 1, HIDDEN = 2, SWIPE = 3;
    static final String[] MODES = {"fixed", "floating", "hidden", "swipe"};
    // shortcut: a fixed scale; a finger moving one stick radius in about 100 ms (0.15 radii a 16 ms frame) tilts it fully at sensitivity 1, change it if swipes
    // feel slow or jumpy on most phones
    static final float SWIPE_SCALE = 0.15f;
    /** The time SWIPE_SCALE is measured over: a frame at 60 Hz, in ms */
    static final float SWIPE_FRAME_MS = 1000 / 60f;
    /** The shortest time between two events swipe() counts: event times are whole ms, so a shorter one says little */
    static final long SWIPE_MIN_MS = 4;
    /** Swipe: no movement for this long and the stick is back at its centre */
    static final long SWIPE_REST_MS = 60;
    private StickFloat() {}

    /** The host's own hit test (input_map.c hit()): the control nearest in its radii within its grab (BUTTON_GRAB for a button, 1.3 for the D-pad, 1.4 for a stick), or -1, the
     *  game's touchscreen */
    static int hit(int n, int[] kind, float[] cx, float[] cy, float[] r, float x, float y) {
        int host = -1; float hd = 0;
        for (int i = 0; i < n; i++) {
            float d = (float) Math.hypot(x - cx[i], y - cy[i]) / r[i], grab = kind[i] == STICK ? 1.4f : kind[i] == DPAD ? 1.3f : BUTTON_GRAB;
            if (d <= grab && (host < 0 || d < hd)) { host = i; hd = d; }
        }
        return host;
    }

    /** A mode's name (the layout's) as its index; Fixed for one this version does not know */
    static int mode(String name) {
        for (int i = 0; i < MODES.length; i++) if (MODES[i].equals(name)) return i;
        return FIXED;
    }

    /** The control (index) a touch down at (x, y) floats, or -1 (the host picks a button or the D-pad, or no free stick's zone holds it). taken[s]: the pointer
     *  floating stick s (0 left, 1 right), -1 when it is free. modes[s]: stick s's mode: Floating takes ZONE radii around it, Hidden and Swipe every touch on its
     *  side of mid (the view's middle), Fixed none (the host's own grab) */
    static int pick(int n, int[] kind, int[] stick, float[] cx, float[] cy, float[] r, int[] taken, float x, float y, int[] modes, float mid) {
        int host = hit(n, kind, cx, cy, r, x, y), best = -1; float bd = 0;
        if (host >= 0 && kind[host] != STICK) return -1;
        for (int i = 0; i < n; i++) {
            if (kind[i] != STICK) continue;
            float d = (float) Math.hypot(x - cx[i], y - cy[i]) / r[i];
            int md = modes[stick[i]];
            boolean in = md == FLOATING ? d <= ZONE : (md == HIDDEN || md == SWIPE) && (x < mid) == (cx[i] < mid);
            if (kind[i] == STICK && taken[stick[i]] < 0 && in && (best < 0 || d < bd)) { best = i; bd = d; }
        }
        return best;
    }

    /** A waiting touch (see above), now (dx, dy) from where it came down, ms after: FLOAT once it has moved past slop (the stick, tilted from where it came down);
     *  lifted (up) before that, TAP within tapMs (the game's touchscreen gets the tap) or NONE later (a thumb that rested and lifted: nothing); else WAIT */
    /** Swipe: the finger's movement (dx, dy, pixels) in the ms since it last moved as the stick's tilt (x right, y up, each -1..1, at most 1 long): sens × its movement
     *  in a 60 Hz frame at that speed / (SWIPE_SCALE × r), r the stick's radius. By speed, not by event: a 120 Hz screen gives events half as long, and one that comes
     *  late (a busy UI thread) holds more movement, and the tilt is the same. After a rest the time counts from when the stick went back to its centre */
    static float[] swipe(float dx, float dy, long ms, float r, float sens) {
        float k = sens * SWIPE_FRAME_MS / (Math.max(SWIPE_MIN_MS, Math.min(ms, SWIPE_REST_MS)) * SWIPE_SCALE * r), sx = dx * k, sy = -dy * k, m = (float) Math.hypot(sx, sy);
        return m > 1 ? new float[] {sx / m, sy / m} : new float[] {sx, sy};
    }

    /** Native-feeling touchscreen-to-camera-stick tracker for Swipe mode:
     *  - Integrates finger displacement into a bounded angular impulse (ms of full-stick turn), eliminating 120-240 Hz digitizer jitter
     *  - Applies anti-deadzone (SWIPE_ANTI_DZ) to clear host (STICK_DEAD 0.10) + game inner deadzones so slow micro-aim turns immediately with no jerk
     *  - Instantly reverses when finger changes direction and stops crisply when the finger freezes on the glass
     *  - Preserves excess displacement from fast flicks as smooth ease-out carry after finger lift (and cancels instantly on next touch-down) */
    static final long SWIPE_TICK_MS = 16;
    static final float SWIPE_TURN_MS = 320f;       // full-stick ms per 1.0 stick radius of horizontal swipe at 1x sens (~85-95 deg per comfortable swipe in BotW)
    static final float SWIPE_Y_RATIO = 0.78f;      // gentler vertical pitch so horizontal pans stay level
    static final float SWIPE_DRAIN_MS = 46f;       // smoothing window while finger is touching (filters 4 ms jitter, stops crisply when thumb pauses)
    static final float SWIPE_COAST_MS = 68f;       // smooth ease-out window while coasting after a fast flick
    static final float SWIPE_CARRY_MAX_MS = 300f;  // cap buffered carry so frantic swipes never spin out of control
    static final float SWIPE_FLICK_MIN_MS = 38f;   // below this on finger lift (slow aim), stop immediately with zero drift
    static final float SWIPE_ANTI_DZ = 0.22f;      // clears input_map.c STICK_DEAD (0.10) + typical Switch game deadzone (~0.16-0.20)
    static final float SWIPE_STOP_MS = 1.5f;       // snap tiny tail cleanly to zero so ticker stops
    static final float SWIPE_SLOP_SCALE = 0.45f;   // snappier swipe start slop (~10 px vs 24 px) while still keeping clean taps

    static final class SwipeTracker {
        private float impX, impY;
        private long lastTickMs, lastFeedMs;
        private boolean active, coasting;

        void reset() { impX = impY = 0; lastTickMs = lastFeedMs = 0; active = false; coasting = false; }

        boolean active() { return active; }

        /** Feed a finger delta (dx, dy in pixels) on a stick of radius r at sensitivity sens and timestamp nowMs. */
        void feed(float dx, float dy, float r, float sens, long nowMs) {
            if (r <= 0 || sens <= 0 || (dx == 0 && dy == 0)) return;
            float scale = sens * SWIPE_TURN_MS / r;
            float ax = dx * scale;
            float ay = -dy * scale * SWIPE_Y_RATIO;
            // Instant reversal: when the user reverses direction mid-swipe, drop opposing buffered impulse immediately
            if (ax != 0 && impX != 0 && (ax > 0) != (impX > 0)) impX *= 0.2f;
            if (ay != 0 && impY != 0 && (ay > 0) != (impY > 0)) impY *= 0.2f;
            impX += ax;
            impY += ay;
            float m = (float) Math.hypot(impX, impY);
            if (m > SWIPE_CARRY_MAX_MS) { float f = SWIPE_CARRY_MAX_MS / m; impX *= f; impY *= f; }
            if (lastTickMs == 0) lastTickMs = nowMs;
            lastFeedMs = nowMs;
            coasting = false;
            active = true;
        }

        /** Called on finger lift: slow/precise aiming stops immediately with zero drift; fast flicks coast out smoothly. */
        void release(long nowMs) {
            float m = (float) Math.hypot(impX, impY);
            if (!active || m < SWIPE_FLICK_MIN_MS || (lastFeedMs > 0 && nowMs - lastFeedMs > 45)) {
                reset();
                return;
            }
            coasting = true;
        }

        /** Advance by elapsed ms since last step, writing normalized stick (-1..1, len <= 1) into out[0..1].
         *  Returns true while more ticks are needed, false once settled cleanly at centre (0, 0). */
        boolean step(long nowMs, boolean fingerDown, float[] out) {
            if (!active) { out[0] = 0; out[1] = 0; return false; }
            long dt = lastTickMs > 0 ? Math.max(1L, Math.min(nowMs - lastTickMs, 40L)) : SWIPE_TICK_MS;
            lastTickMs = nowMs;
            // If finger is held still on the glass for >= 20 ms, damp rapidly for a crisp native-like stop (~64 ms)
            if (fingerDown && lastFeedMs > 0 && nowMs - lastFeedMs >= 20) {
                float damp = (float) Math.exp(-dt / 12.0);
                impX *= damp;
                impY *= damp;
            }
            float mag = (float) Math.hypot(impX, impY);
            if (mag <= SWIPE_STOP_MS) {
                reset();
                out[0] = 0; out[1] = 0;
                return false;
            }
            float win = fingerDown ? SWIPE_DRAIN_MS : SWIPE_COAST_MS;
            float raw = Math.min(1f, mag / win);
            // Smooth sub-linear curve starting at SWIPE_ANTI_DZ so micro-aim breaks past game deadzone without stiction
            float floor = mag < 6f ? SWIPE_ANTI_DZ * (0.82f + 0.18f * (mag / 6f)) : SWIPE_ANTI_DZ;
            float curved = floor + (1f - floor) * (float) Math.pow(raw, 0.85);
            if (curved > 1f) curved = 1f;
            out[0] = (impX / mag) * curved;
            out[1] = (impY / mag) * curved;
            // Drain impulse proportional to stick output (plus gentle extra decay while coasting)
            float drain = raw * dt + (fingerDown ? 0f : 0.12f * dt);
            if (drain >= mag) {
                impX = 0; impY = 0;
            } else {
                float keep = (mag - drain) / mag;
                impX *= keep;
                impY *= keep;
            }
            return true;
        }
    }

    static int settle(float dx, float dy, long ms, boolean up, float slop, long tapMs) {
        if (Math.hypot(dx, dy) > slop) return FLOAT;
        return !up ? WAIT : ms <= tapMs ? TAP : NONE;
    }
}
