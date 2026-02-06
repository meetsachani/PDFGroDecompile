package com.bytedance.sdk.component.Da.Is;

import com.bytedance.sdk.component.Da.Is.Eq;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class EM<T extends Eq> {
    private int Is;
    private BlockingQueue<T> vDE = new LinkedBlockingQueue();

    private EM(int i) {
        this.Is = i;
    }

    public static EM Is(int i) {
        return new EM(i);
    }

    public T Is() {
        return (Eq) this.vDE.poll();
    }

    public boolean Is(T t) {
        if (t == null) {
            return false;
        }
        t.Is();
        if (this.vDE.size() >= this.Is) {
            return false;
        }
        return this.vDE.offer(t);
    }
}
