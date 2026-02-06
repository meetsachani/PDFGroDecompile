package com.vungle.ads.internal.util;

import android.os.CountDownTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0OO00O.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SuspendableTimer {
    /* access modifiers changed from: private */
    public final double durationSecs;
    /* access modifiers changed from: private */
    public boolean isCanceled;
    private boolean isPaused;
    private double nextDurationSecs;
    /* access modifiers changed from: private */
    @NotNull
    public final Function0<Unit> onFinish;
    /* access modifiers changed from: private */
    @NotNull
    public final Function0<Unit> onTick;
    /* access modifiers changed from: private */
    public final boolean repeats;
    private long startTimeMillis;
    @Nullable
    private CountDownTimer timer;

    public SuspendableTimer(double d, boolean z, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02) {
        C8255OooO0o0.OooOOO0(function0, "onTick");
        C8255OooO0o0.OooOOO0(function02, "onFinish");
        this.durationSecs = d;
        this.repeats = z;
        this.onTick = function0;
        this.onFinish = function02;
        this.nextDurationSecs = d;
    }

    private final CountDownTimer createCountdown(long j) {
        return new OooOOOO(j, this);
    }

    private final long getDurationMillis() {
        return (long) (this.durationSecs * ((double) 1000));
    }

    public static /* synthetic */ void getElapsedMillis$vungle_ads_release$annotations() {
    }

    private final double getElapsedSecs() {
        return (double) (getElapsedMillis$vungle_ads_release() / ((long) 1000));
    }

    private final long getNextDurationMillis() {
        return (long) (this.nextDurationSecs * ((double) 1000));
    }

    public static /* synthetic */ void getNextDurationSecs$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getStartTimeMillis$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getTimer$vungle_ads_release$annotations() {
    }

    public final void cancel() {
        this.isPaused = false;
        this.isCanceled = true;
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.timer = null;
    }

    public final long getElapsedMillis$vungle_ads_release() {
        long currentTimeMillis;
        long j;
        if (this.isPaused) {
            currentTimeMillis = getDurationMillis();
            j = getNextDurationMillis();
        } else {
            currentTimeMillis = System.currentTimeMillis();
            j = this.startTimeMillis;
        }
        return currentTimeMillis - j;
    }

    public final double getNextDurationSecs$vungle_ads_release() {
        return this.nextDurationSecs;
    }

    public final long getStartTimeMillis$vungle_ads_release() {
        return this.startTimeMillis;
    }

    @Nullable
    public final CountDownTimer getTimer$vungle_ads_release() {
        return this.timer;
    }

    public final void pause() {
        if (this.timer != null) {
            this.nextDurationSecs -= getElapsedSecs();
            this.isPaused = true;
            CountDownTimer countDownTimer = this.timer;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.timer = null;
        }
    }

    public final void reset() {
        cancel();
        start();
    }

    public final void resume() {
        if (this.isPaused) {
            this.isPaused = false;
            start();
        }
    }

    public final void setNextDurationSecs$vungle_ads_release(double d) {
        this.nextDurationSecs = d;
    }

    public final void setStartTimeMillis$vungle_ads_release(long j) {
        this.startTimeMillis = j;
    }

    public final void setTimer$vungle_ads_release(@Nullable CountDownTimer countDownTimer) {
        this.timer = countDownTimer;
    }

    public final void start() {
        this.startTimeMillis = System.currentTimeMillis();
        CountDownTimer createCountdown = createCountdown(getNextDurationMillis());
        this.timer = createCountdown;
        if (createCountdown != null) {
            createCountdown.start();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SuspendableTimer(double d, boolean z, Function0 function0, Function0 function02, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(d, z, (i & 4) != 0 ? AnonymousClass1.INSTANCE : function0, function02);
    }
}
