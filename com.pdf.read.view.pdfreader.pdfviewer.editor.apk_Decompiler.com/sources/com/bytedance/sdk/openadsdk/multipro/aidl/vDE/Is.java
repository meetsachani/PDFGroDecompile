package com.bytedance.sdk.openadsdk.multipro.aidl.vDE;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.Is.EM.vDE;
import com.bytedance.sdk.openadsdk.utils.jT;

public class Is extends IAppOpenAdInteractionListener.Stub {
    /* access modifiers changed from: private */
    public vDE Is;

    public Is(vDE vde) {
        this.Is = vde;
    }

    public void onAdClicked() throws RemoteException {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (Is.this.Is != null) {
                        Is.this.Is.onAdClicked();
                    }
                }
            });
        }
    }

    public void onAdShow() throws RemoteException {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (Is.this.Is != null) {
                        Is.this.Is.Is();
                    }
                }
            });
        }
    }

    public void onAdSkip() throws RemoteException {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (Is.this.Is != null) {
                        Is.this.Is.vDE();
                    }
                }
            });
        }
    }

    public void onAdTimeOver() throws RemoteException {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (Is.this.Is != null) {
                        Is.this.Is.Eq();
                    }
                }
            });
        }
    }

    public void onDestroy() throws RemoteException {
        Is();
    }

    private void Is() {
        this.Is = null;
    }
}
