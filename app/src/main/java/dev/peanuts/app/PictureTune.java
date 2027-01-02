package dev.peanuts.app;

import android.content.Context;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Unified, low-power picture enhancement preset (Settings › Graphics › Picture, Game settings › Graphics › Picture, and live in the in-game quick menu).
 * One toggle applies safe, balanced values without stretching the settings UI or spiking GPU power:
 * - Anisotropic filtering 4x (DM_VK_ANISO=4; next start; safe mipmapped linear color samplers only)
 * - Gentle mipmap LOD bias -0.15 (DM_VK_MIP_BIAS=-0.15; next start; safe trilinear color samplers only)
 * - Balanced SGSR 1 sharpness 2.35 (DM_VK_SGSR_SHARP=2.35; live via DM_CTL; 0 extra texture fetches)
 * - Smart vibrance +15% (DM_VK_VIBRANCE=15; live via DM_CTL; pure ALU in present shader)
 * - Light S-curve micro-contrast +8% (DM_VK_CONTRAST=8; live via DM_CTL; pure ALU in present shader)
 */
final class PictureTune {
    private PictureTune() {}

    private static final String KEY = "pt_enhance";

    static final int ANISO_ON = 4;
    static final float MIP_BIAS_ON = -0.15f;
    static final float SGSR_SHARP_ON = 2.35f;
    static final float SGSR_SHARP_OFF = 2.00f;
    static final int VIBRANCE_ON = 15;
    static final int CONTRAST_ON = 8;

    static boolean on(Context c) { return Prefs.of(c).getBoolean(KEY, false); }
    static void setDefault(Context c, boolean on) { Prefs.of(c).edit().putBoolean(KEY, on).commit(); }
    static boolean own(Context c, String id) { return Prefs.of(c).contains(Prefs.gameKey(KEY, id)); }
    static boolean on(Context c, String id) { return Prefs.of(c).getBoolean(Prefs.gameKey(KEY, id), on(c)); }
    static void set(Context c, String id, Boolean on) {
        if (on == null) Prefs.of(c).edit().remove(Prefs.gameKey(KEY, id)).commit();
        else Prefs.of(c).edit().putBoolean(Prefs.gameKey(KEY, id), on).commit();
        push(c, id);
    }

    /** Host environment lines for game launch (env.txt / Extra environment come later and win). */
    static void env(Context c, String id, List<String> env) {
        if (!on(c, id)) return;
        env.add("DM_VK_ANISO=" + ANISO_ON);
        env.add(String.format(Locale.US, "DM_VK_MIP_BIAS=%.2f", MIP_BIAS_ON));
        env.add(String.format(Locale.US, "DM_VK_SGSR_SHARP=%.2f", SGSR_SHARP_ON));
        env.add("DM_VK_VIBRANCE=" + VIBRANCE_ON);
        env.add("DM_VK_CONTRAST=" + CONTRAST_ON);
    }

    /** Live present-shader lines pushed through DM_CTL when toggled in-game. */
    static List<String> liveLines(Context c, String id) {
        boolean active = on(c, id);
        List<String> out = new ArrayList<>(3);
        out.add(String.format(Locale.US, "DM_VK_SGSR_SHARP=%.2f", active ? SGSR_SHARP_ON : SGSR_SHARP_OFF));
        out.add("DM_VK_VIBRANCE=" + (active ? VIBRANCE_ON : 0));
        out.add("DM_VK_CONTRAST=" + (active ? CONTRAST_ON : 0));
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
