package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.base.zau;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zabc extends zau {
    final /* synthetic */ zabe zaa;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zabc(zabe zabe, Looper looper) {
        super(looper);
        this.zaa = zabe;
    }

    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            zabe.zaj(this.zaa);
        } else if (i != 2) {
            C2371HISPj7KHQ7.OooOOo0(i, "Unknown message id: ", "GoogleApiClientImpl");
        } else {
            zabe.zai(this.zaa);
        }
    }
}
