package com.google.android.gms.internal.ads;

import android.os.Looper;
import java.util.Objects;

final class zzcbw implements Runnable {
    public zzcbw(zzcby zzcby) {
        Objects.requireNonNull(zzcby);
    }

    public final void run() {
        Looper.myLooper().quit();
    }
}
