package oOOO0O0O.oO0oOo0;

import java.text.DecimalFormat;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOo0.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8327Wja3o2vx62 {
    private static final boolean durationAssertionsEnabled = false;
    @NotNull
    private static final ThreadLocal<DecimalFormat>[] precisionFormats;

    static {
        ThreadLocal<DecimalFormat>[] threadLocalArr = new ThreadLocal[4];
        for (int i = 0; i < 4; i++) {
            threadLocalArr[i] = new ThreadLocal<>();
        }
        precisionFormats = threadLocalArr;
    }

    public static final boolean HISPj7KHQ7() {
        return durationAssertionsEnabled;
    }
}
