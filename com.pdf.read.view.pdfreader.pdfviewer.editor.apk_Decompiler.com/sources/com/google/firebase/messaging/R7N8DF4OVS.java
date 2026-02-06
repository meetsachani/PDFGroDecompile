package com.google.firebase.messaging;

import android.content.Context;
import com.google.android.gms.tasks.OnSuccessListener;

public final /* synthetic */ class R7N8DF4OVS implements OnSuccessListener {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ Context o0000OO0;

    public /* synthetic */ R7N8DF4OVS(Context context, boolean z) {
        this.o0000OO0 = context;
        this.o0000OO = z;
    }

    public final void onSuccess(Object obj) {
        ProxyNotificationPreferences.setProxyRetentionPreferences(this.o0000OO0, this.o0000OO);
    }
}
