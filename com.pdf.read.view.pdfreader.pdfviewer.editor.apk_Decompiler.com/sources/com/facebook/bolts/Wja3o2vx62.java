package com.facebook.bolts;

import com.ironsource.sdk.controller.f;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 implements Executor {
    private static final int MAX_DEPTH = 15;
    @NotNull
    private final ThreadLocal<Integer> executionDepth = new ThreadLocal<>();

    static {
        new BoltsExecutors$ImmediateExecutor$Companion((C8263OyIbF7L6XB) null);
    }

    public final void HISPj7KHQ7() {
        Integer num = this.executionDepth.get();
        if (num == null) {
            num = 0;
        }
        int intValue = num.intValue() - 1;
        if (intValue == 0) {
            this.executionDepth.remove();
        } else {
            this.executionDepth.set(Integer.valueOf(intValue));
        }
    }

    public final void execute(Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, f.b.g);
        Integer num = this.executionDepth.get();
        if (num == null) {
            num = 0;
        }
        int intValue = num.intValue() + 1;
        this.executionDepth.set(Integer.valueOf(intValue));
        if (intValue <= 15) {
            try {
                runnable.run();
            } finally {
                HISPj7KHQ7();
            }
        } else {
            BoltsExecutors.Companion.background().execute(runnable);
        }
    }
}
