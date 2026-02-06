package com.facebook.appevents.iap;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.facebook.FacebookSdk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class InAppPurchaseActivityLifecycleTracker$initializeIfNotInitialized$1 implements ServiceConnection {
    public void onServiceConnected(@NotNull ComponentName componentName, @NotNull IBinder iBinder) {
        C8255OooO0o0.OooOOO0(componentName, "name");
        C8255OooO0o0.OooOOO0(iBinder, NotificationCompat.CATEGORY_SERVICE);
        InAppPurchaseActivityLifecycleTracker inAppPurchaseActivityLifecycleTracker = InAppPurchaseActivityLifecycleTracker.INSTANCE;
        InAppPurchaseActivityLifecycleTracker.inAppBillingObj = InAppPurchaseEventManager.asInterface(FacebookSdk.getApplicationContext(), iBinder);
    }

    public void onServiceDisconnected(@NotNull ComponentName componentName) {
        C8255OooO0o0.OooOOO0(componentName, "name");
    }
}
