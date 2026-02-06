package oOOO0O0O.oO0Ooooo;

import java.util.Timer;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0Ooooo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8062HISPj7KHQ7 {
    @NotNull
    private static Timer handlerDelayTimer = new Timer();

    public static final Timer HISPj7KHQ7() {
        return handlerDelayTimer;
    }

    public static final void Wja3o2vx62(Timer timer) {
        handlerDelayTimer = timer;
    }
}
