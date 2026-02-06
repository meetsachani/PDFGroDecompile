package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.base.zau;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zabh extends zau {
    final /* synthetic */ zabi zaa;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zabh(zabi zabi, Looper looper) {
        super(looper);
        this.zaa = zabi;
    }

    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            ((zabg) message.obj).zab(this.zaa);
        } else if (i != 2) {
            C2371HISPj7KHQ7.OooOOo0(i, "Unknown message id: ", "GACStateManager");
        } else {
            throw ((RuntimeException) message.obj);
        }
    }
}
