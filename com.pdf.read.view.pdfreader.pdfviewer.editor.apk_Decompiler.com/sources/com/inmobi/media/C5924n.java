package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.n  reason: case insensitive filesystem */
public final class C5924n extends BroadcastReceiver {
    public final void onReceive(Context context, Intent intent) {
        if (C8255OooO0o0.OooO0o(intent != null ? intent.getAction() : null, "android.media.VOLUME_CHANGED_ACTION")) {
            C5996s.c();
        }
    }
}
