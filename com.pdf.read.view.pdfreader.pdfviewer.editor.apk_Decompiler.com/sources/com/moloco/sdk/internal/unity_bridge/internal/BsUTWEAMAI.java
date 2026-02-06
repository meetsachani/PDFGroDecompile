package com.moloco.sdk.internal.unity_bridge.internal;

import android.os.Handler;
import android.os.Looper;
import io.ktor.util.collections.HISPj7KHQ7;

public final class BsUTWEAMAI {
    public final HISPj7KHQ7 HISPj7KHQ7 = new HISPj7KHQ7();

    public static Handler HISPj7KHQ7() {
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            return new Handler(myLooper);
        }
        throw new IllegalStateException("Can't create handler inside thread " + Thread.currentThread() + " that has not called Looper.prepare()");
    }
}
