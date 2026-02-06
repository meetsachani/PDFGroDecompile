package oOOO0O0O.o0O0OO0O;

import android.os.SystemClock;

public abstract class OyIbF7L6XB {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final double MILLIS_MULTIPLIER = (1.0d / Math.pow(10.0d, 6.0d));

    public static double HISPj7KHQ7(long j) {
        return ((double) (SystemClock.elapsedRealtimeNanos() - j)) * MILLIS_MULTIPLIER;
    }
}
