package com.bytedance.sdk.openadsdk.core.act;

import android.content.ComponentName;
import androidx.annotation.NonNull;
import oOOO0O0O.o000oOoO.C1651OooO;
import oOOO0O0O.o000oOoO.C1653OooO0O0;

public class ActServiceConnection extends C1651OooO {
    private vDE mConnectionCallback;

    public ActServiceConnection(vDE vde) {
        this.mConnectionCallback = vde;
    }

    public void onCustomTabsServiceConnected(@NonNull ComponentName componentName, @NonNull C1653OooO0O0 oooO0O0) {
        vDE vde = this.mConnectionCallback;
        if (vde != null) {
            vde.Is(oooO0O0);
        }
    }

    public void onServiceDisconnected(ComponentName componentName) {
        vDE vde = this.mConnectionCallback;
        if (vde != null) {
            vde.Is();
        }
    }
}
