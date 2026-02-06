package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.aidl.Is.EM;
import com.bytedance.sdk.openadsdk.multipro.aidl.Is.bTR;
import com.bytedance.sdk.openadsdk.multipro.aidl.Is.eV;
import com.bytedance.sdk.openadsdk.multipro.aidl.Is.rJU;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;

public class Is {
    private static final Is vDE = new Is();
    /* access modifiers changed from: private */
    public long EM = 0;
    /* access modifiers changed from: private */
    public vDE Eq;
    /* access modifiers changed from: private */
    public IBinderPool Is;
    private final ServiceConnection eV = new ServiceConnection() {
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            jT.Is((Da) new Da("onServiceConnected") {
                public void run() {
                    IBinderPool unused = Is.this.Is = IBinderPool.Stub.asInterface(iBinder);
                    try {
                        Is.this.Is.asBinder().linkToDeath(Is.this.rJU, 0);
                    } catch (RemoteException e) {
                        ySz.Is("TTAD.BinderPool", "onServiceConnected throws :", e);
                    }
                    System.currentTimeMillis();
                    long unused2 = Is.this.EM;
                    if (Is.this.Eq != null) {
                        Is.this.Eq.onServiceConnected();
                    }
                }
            }, 5);
        }

        public void onServiceDisconnected(ComponentName componentName) {
        }
    };
    /* access modifiers changed from: private */
    public final IBinder.DeathRecipient rJU = new IBinder.DeathRecipient() {
        public void binderDied() {
            jT.Is((Da) new Da("binderDied") {
                public void run() {
                    try {
                        if (Is.this.Is.asBinder().isBinderAlive()) {
                            Is.this.Is.asBinder().unlinkToDeath(Is.this.rJU, 0);
                        }
                    } catch (Exception e) {
                        ySz.Eq("TTAD.BinderPool", e.getMessage());
                    }
                    IBinderPool unused = Is.this.Is = null;
                    Is.this.EM();
                }
            }, 5);
        }
    };

    private Is() {
        EM();
    }

    /* access modifiers changed from: private */
    public void EM() {
        if (vDE.Eq()) {
            Eq();
        }
    }

    public void Eq() {
        try {
            Context Is2 = uQ.Is();
            Is2.bindService(new Intent(Is2, BinderPoolService.class), this.eV, 1);
            this.EM = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }

    public void vDE() {
        try {
            Context Is2 = uQ.Is();
            Is2.startService(new Intent(Is2, BinderPoolService.class));
        } catch (Exception unused) {
        }
    }

    public static Is Is() {
        return vDE;
    }

    public void Is(vDE vde) {
        this.Eq = vde;
        if (this.Is != null) {
            jT.Is((Da) new Da("onServiceConnected2") {
                public void run() {
                    if (Is.this.Eq != null) {
                        Is.this.Eq.onServiceConnected();
                    }
                }
            }, 5);
        }
    }

    public IBinder Is(int i) {
        try {
            if (vDE.Eq()) {
                try {
                    IBinderPool iBinderPool = this.Is;
                    if (iBinderPool != null) {
                        return iBinderPool.queryBinder(i);
                    }
                    return null;
                } catch (RemoteException e) {
                    ySz.Eq("TTAD.BinderPool", e.getMessage());
                    sp.Da("queryBinder error");
                    return null;
                }
            } else if (i == 0) {
                return bTR.Is();
            } else {
                if (i == 1) {
                    return eV.Is();
                }
                if (i == 5) {
                    return rJU.vDE();
                }
                if (i == 6) {
                    return EM.Is();
                }
                if (i != 7) {
                    return null;
                }
                return com.bytedance.sdk.openadsdk.multipro.aidl.Is.vDE.Is();
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
