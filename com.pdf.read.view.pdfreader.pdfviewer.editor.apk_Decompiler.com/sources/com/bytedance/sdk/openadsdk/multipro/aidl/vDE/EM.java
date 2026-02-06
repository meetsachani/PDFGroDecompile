package com.bytedance.sdk.openadsdk.multipro.aidl.vDE;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.Is.eV.Is;
import com.bytedance.sdk.openadsdk.utils.jT;

public class EM extends IRewardAdInteractionListener.Stub {
    /* access modifiers changed from: private */
    public Is Is;

    public EM(Is is) {
        this.Is = is;
    }

    public void onAdClose() throws RemoteException {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (EM.this.Is != null) {
                        EM.this.Is.vDE();
                    }
                    EM.this.Is();
                }
            });
        }
    }

    public void onAdShow() throws RemoteException {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (EM.this.Is != null) {
                        EM.this.Is.Is();
                    }
                }
            });
        }
    }

    public void onAdVideoBarClick() throws RemoteException {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (EM.this.Is != null) {
                        EM.this.Is.onAdClicked();
                    }
                }
            });
        }
    }

    public void onDestroy() throws RemoteException {
    }

    public void onRewardVerify(boolean z, int i, String str, int i2, String str2) throws RemoteException {
        if (this.Is != null) {
            final boolean z2 = z;
            final int i3 = i;
            final String str3 = str;
            final int i4 = i2;
            final String str4 = str2;
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (EM.this.Is != null) {
                        EM.this.Is.Is(z2, i3, str3, i4, str4);
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void Is() {
        this.Is = null;
    }
}
