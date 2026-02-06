package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.aidl.Is.EM;
import com.bytedance.sdk.openadsdk.multipro.aidl.Is.Eq;
import com.bytedance.sdk.openadsdk.multipro.aidl.Is.bTR;
import com.bytedance.sdk.openadsdk.multipro.aidl.Is.eV;
import com.bytedance.sdk.openadsdk.multipro.aidl.Is.rJU;
import com.bytedance.sdk.openadsdk.multipro.aidl.Is.vDE;

public class BinderPoolService extends Service {
    private static boolean Eq;
    public static volatile boolean Is;
    private final Binder vDE = new Is();

    public static class Is extends IBinderPool.Stub {
        public IBinder queryBinder(int i) throws RemoteException {
            if (i == 0) {
                return bTR.Is();
            }
            if (i == 1) {
                return eV.Is();
            }
            if (i == 4) {
                return Eq.Is();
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
            return vDE.Is();
        }
    }

    @Nullable
    public IBinder onBind(Intent intent) {
        return this.vDE;
    }

    public void onCreate() {
        super.onCreate();
        uQ.vDE(getApplicationContext());
        Is = true;
        if (!Eq) {
            VH.vDE().post(new Runnable() {
                public void run() {
                    vZ.eC().Is(BinderPoolService.this.getApplicationContext());
                }
            });
        }
        Eq = true;
    }

    public void onDestroy() {
        super.onDestroy();
    }
}
