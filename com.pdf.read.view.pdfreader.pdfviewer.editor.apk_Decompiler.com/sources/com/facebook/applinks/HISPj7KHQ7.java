package com.facebook.applinks;

import android.content.Context;
import com.facebook.applinks.AppLinkData;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;

public final class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ Context o0000OO0;
    public final /* synthetic */ AppLinkData.CompletionHandler o0000OOO;

    public HISPj7KHQ7(Context context, String str, AppLinkData.CompletionHandler completionHandler) {
        this.o0000OO0 = context;
        this.o0000OO = str;
        this.o0000OOO = completionHandler;
    }

    public final void run() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                AppLinkData.HISPj7KHQ7(this.o0000OO0, this.o0000OO, this.o0000OOO);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
