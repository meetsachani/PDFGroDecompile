package com.pgl.ssdk;

import com.pgl.ssdk.c1;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class d1<T extends c1> {
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private BlockingQueue<T> f6826b = new LinkedBlockingQueue();

    private d1(int i) {
        this.a = i;
    }

    public static d1 a(int i) {
        return new d1(i);
    }

    public T a() {
        return (c1) this.f6826b.poll();
    }
}
