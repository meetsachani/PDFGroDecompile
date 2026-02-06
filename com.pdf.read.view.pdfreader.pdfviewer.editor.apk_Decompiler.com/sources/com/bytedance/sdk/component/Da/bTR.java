package com.bytedance.sdk.component.Da;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class bTR<V> extends FutureTask<V> implements Comparable<bTR<V>> {
    private int Is;
    private int vDE;

    public bTR(Callable<V> callable, int i, int i2) {
        super(callable);
        this.Is = i == -1 ? 5 : i;
        this.vDE = i2;
    }

    /* renamed from: Is */
    public int compareTo(bTR btr) {
        if (Is() < btr.Is()) {
            return 1;
        }
        return Is() > btr.Is() ? -1 : 0;
    }

    public int Is() {
        return this.Is;
    }
}
