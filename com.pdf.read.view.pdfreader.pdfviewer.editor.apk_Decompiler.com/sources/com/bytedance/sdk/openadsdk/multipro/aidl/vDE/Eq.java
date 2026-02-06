package com.bytedance.sdk.openadsdk.multipro.aidl.vDE;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.Is.Eq.vDE;
import com.bytedance.sdk.openadsdk.utils.jT;

public class Eq extends IFullScreenVideoAdInteractionListener.Stub {
    /* access modifiers changed from: private */
    public vDE Is;

    public Eq(vDE vde) {
        this.Is = vde;
    }

    public void onAdClose() throws RemoteException {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (Eq.this.Is != null) {
                        Eq.this.Is.vDE();
                    }
                    Eq.this.Is();
                }
            });
        }
    }

    public void onAdShow() throws RemoteException {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (Eq.this.Is != null) {
                        Eq.this.Is.Is();
                    }
                }
            });
        }
    }

    public void onAdVideoBarClick() throws RemoteException {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (Eq.this.Is != null) {
                        Eq.this.Is.onAdClicked();
                    }
                }
            });
        }
    }

    public void onDestroy() throws RemoteException {
    }

    /* access modifiers changed from: private */
    public void Is() {
        this.Is = null;
    }
}
