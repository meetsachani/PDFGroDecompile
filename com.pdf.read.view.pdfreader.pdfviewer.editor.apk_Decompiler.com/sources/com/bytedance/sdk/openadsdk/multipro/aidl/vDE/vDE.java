package com.bytedance.sdk.openadsdk.multipro.aidl.vDE;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.Eq.nO;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.core.Eq.bTR;
import com.bytedance.sdk.openadsdk.utils.jT;

public class vDE extends IDislikeClosedListener.Stub {
    /* access modifiers changed from: private */
    public final bTR.Is Is;
    /* access modifiers changed from: private */
    public final String vDE;

    public vDE(String str, bTR.Is is) {
        this.vDE = str;
        this.Is = is;
    }

    public void onItemClickClosed() throws RemoteException {
        jT.Is((Runnable) new Runnable() {
            public void run() {
                if (vDE.this.Is != null) {
                    vDE.this.Is.Is();
                    nO.Is(6, vDE.this.vDE);
                }
            }
        });
    }
}
