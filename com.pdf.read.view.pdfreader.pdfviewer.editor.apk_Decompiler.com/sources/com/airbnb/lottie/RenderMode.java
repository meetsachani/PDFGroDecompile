package com.airbnb.lottie;

public enum RenderMode {
    AUTOMATIC,
    HARDWARE,
    SOFTWARE;

    public boolean useSoftwareRendering(int i, boolean z, int i2) {
        int ordinal = ordinal();
        if (ordinal == 1) {
            return false;
        }
        if (ordinal == 2) {
            return true;
        }
        if ((!z || i >= 28) && i2 <= 4) {
            return i <= 25;
        }
        return true;
    }
}
