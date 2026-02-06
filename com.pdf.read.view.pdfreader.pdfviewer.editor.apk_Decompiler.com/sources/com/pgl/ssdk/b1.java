package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.e1;
import java.lang.ref.WeakReference;

public class b1 extends e1 implements c1 {

    /* renamed from: b  reason: collision with root package name */
    private final HandlerThread f6820b;

    public b1(HandlerThread handlerThread, e1.a aVar) {
        super(handlerThread.getLooper(), aVar);
        this.f6820b = handlerThread;
    }

    public void a(e1.a aVar) {
        this.a = new WeakReference<>(aVar);
    }

    public void a(String str) {
        HandlerThread handlerThread = this.f6820b;
        if (handlerThread != null) {
            handlerThread.setName(str);
        }
    }
}
