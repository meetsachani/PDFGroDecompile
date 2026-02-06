package com.facebook.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.appevents.ondeviceprocessing.OnDeviceProcessingManager;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class cWbN6pumKk implements Runnable {
    public final /* synthetic */ Context o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ String o0000OOo;

    public /* synthetic */ cWbN6pumKk(Context context, String str, String str2) {
        this.o0000OO0 = 0;
        this.o0000OOO = str;
        this.o0000OO = context;
        this.o0000OOo = str2;
    }

    public final void run() {
        String str = this.o0000OOo;
        String str2 = this.o0000OOO;
        Context context = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                FetchedAppGateKeepersManager.HISPj7KHQ7(context, str2, str);
                return;
            case 1:
                FetchedAppSettingsManager.HISPj7KHQ7(context, str2, str);
                return;
            default:
                OnDeviceProcessingManager onDeviceProcessingManager = OnDeviceProcessingManager.INSTANCE;
                Class<OnDeviceProcessingManager> cls = OnDeviceProcessingManager.class;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(context, "$context");
                        SharedPreferences sharedPreferences = context.getSharedPreferences(str2, 0);
                        String str3 = str + "pingForOnDevice";
                        if (sharedPreferences.getLong(str3, 0) == 0) {
                            RemoteServiceWrapper.sendInstallEvent(str);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            edit.putLong(str3, System.currentTimeMillis());
                            edit.apply();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public /* synthetic */ cWbN6pumKk(Context context, String str, String str2, int i) {
        this.o0000OO0 = i;
        this.o0000OO = context;
        this.o0000OOO = str;
        this.o0000OOo = str2;
    }
}
