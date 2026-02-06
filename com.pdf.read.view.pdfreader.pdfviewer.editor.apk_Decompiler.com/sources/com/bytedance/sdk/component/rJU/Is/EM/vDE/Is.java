package com.bytedance.sdk.component.rJU.Is.EM.vDE;

public class Is {
    private int Is;
    private int vDE;

    public Is(int i, int i2, long j) {
        if (i2 >= i) {
            this.Is = i;
            this.vDE = i2;
            return;
        }
        throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
    }

    public static Is EM() {
        return new Is(1, 100, -1);
    }

    public static Is Eq() {
        return new Is(1, 100, 172800000);
    }

    public static Is eV() {
        return new Is(3, 100, 172800000);
    }

    public int Is() {
        return this.Is;
    }

    public int vDE() {
        return this.vDE;
    }
}
