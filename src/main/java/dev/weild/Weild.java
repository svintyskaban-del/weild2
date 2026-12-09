package dev.weild;

import java.util.List;

public final class Weild {
    public static final Module WATERMARK  = new Module("Watermark",  "Weild logo on screen", true);
    public static final Module FPS        = new Module("FPS",        "FPS counter", true);
    public static final Module COORDS     = new Module("Coordinates","XYZ on screen", true);
    public static final Module MODULELIST = new Module("Module List","List of enabled modules", true);
    public static final Module FULLBRIGHT = new Module("Fullbright", "See in the dark", false);
    public static final Module ZOOM       = new Module("Zoom",       "Hold C to zoom", true);

    public static final List<Module> MODULES =
            List.of(WATERMARK, FPS, COORDS, MODULELIST, FULLBRIGHT, ZOOM);

    public static final int[] ACCENTS = {
            0xFFA855F7, 0xFF3B82F6, 0xFF22C55E, 0xFFEF4444, 0xFFF59E0B, 0xFFEC4899
    };
    public static int accent = ACCENTS[0];

    private Weild() {}

    public static int lerpColor(int a, int b, float t) {
        int r = (int) (((a >> 16) & 255) + (((b >> 16) & 255) - ((a >> 16) & 255)) * t);
        int g = (int) (((a >> 8) & 255) + (((b >> 8) & 255) - ((a >> 8) & 255)) * t);
        int bl = (int) ((a & 255) + ((b & 255) - (a & 255)) * t);
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }
}
