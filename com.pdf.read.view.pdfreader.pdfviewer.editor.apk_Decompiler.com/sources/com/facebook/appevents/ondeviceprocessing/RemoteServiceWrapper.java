package com.facebook.appevents.ondeviceprocessing;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.internal.AppEventUtility;
import com.facebook.internal.FacebookSignatureValidator;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.ppml.receiver.IReceiverService;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.o0O0oooO.C3958HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RemoteServiceWrapper {
    @NotNull
    public static final RemoteServiceWrapper INSTANCE = new Object();
    @NotNull
    public static final String RECEIVER_SERVICE_ACTION = "ReceiverService";
    @NotNull
    public static final String RECEIVER_SERVICE_PACKAGE = "com.facebook.katana";
    @NotNull
    public static final String RECEIVER_SERVICE_PACKAGE_WAKIZASHI = "com.facebook.wakizashi";
    private static final String TAG = "RemoteServiceWrapper";
    @Nullable
    private static Boolean isServiceAvailable;

    public enum EventType {
        MOBILE_APP_INSTALL("MOBILE_APP_INSTALL"),
        CUSTOM_APP_EVENTS("CUSTOM_APP_EVENTS");
        
        @NotNull
        private final String eventType;

        private EventType(String str) {
            this.eventType = str;
        }

        @NotNull
        public String toString() {
            return this.eventType;
        }
    }

    public enum ServiceResult {
        OPERATION_SUCCESS,
        SERVICE_NOT_AVAILABLE,
        SERVICE_ERROR
    }

    public static final boolean isServiceAvailable() {
        Class<RemoteServiceWrapper> cls = RemoteServiceWrapper.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            if (isServiceAvailable == null) {
                isServiceAvailable = Boolean.valueOf(INSTANCE.HISPj7KHQ7(FacebookSdk.getApplicationContext()) != null);
            }
            Boolean bool = isServiceAvailable;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    @NotNull
    public static final ServiceResult sendCustomEvents(@NotNull String str, @NotNull List<AppEvent> list) {
        Class<RemoteServiceWrapper> cls = RemoteServiceWrapper.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(str, "applicationId");
            C8255OooO0o0.OooOOO0(list, "appEvents");
            return INSTANCE.Wja3o2vx62(EventType.CUSTOM_APP_EVENTS, str, list);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @NotNull
    public static final ServiceResult sendInstallEvent(@NotNull String str) {
        Class<RemoteServiceWrapper> cls = RemoteServiceWrapper.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(str, "applicationId");
            return INSTANCE.Wja3o2vx62(EventType.MOBILE_APP_INSTALL, str, EmptyList.INSTANCE);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public final Intent HISPj7KHQ7(Context context) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                Intent intent = new Intent(RECEIVER_SERVICE_ACTION);
                intent.setPackage("com.facebook.katana");
                if (packageManager.resolveService(intent, 0) != null && FacebookSignatureValidator.validateSignature(context, "com.facebook.katana")) {
                    return intent;
                }
                Intent intent2 = new Intent(RECEIVER_SERVICE_ACTION);
                intent2.setPackage("com.facebook.wakizashi");
                if (packageManager.resolveService(intent2, 0) == null || !FacebookSignatureValidator.validateSignature(context, "com.facebook.wakizashi")) {
                    return null;
                }
                return intent2;
            }
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final ServiceResult Wja3o2vx62(EventType eventType, String str, List list) {
        Context applicationContext;
        C3958HISPj7KHQ7 hISPj7KHQ7;
        String str2;
        ServiceResult serviceResult;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            ServiceResult serviceResult2 = ServiceResult.SERVICE_NOT_AVAILABLE;
            AppEventUtility.assertIsNotMainThread();
            applicationContext = FacebookSdk.getApplicationContext();
            Intent HISPj7KHQ7 = HISPj7KHQ7(applicationContext);
            if (HISPj7KHQ7 == null) {
                return serviceResult2;
            }
            hISPj7KHQ7 = new C3958HISPj7KHQ7();
            if (!applicationContext.bindService(HISPj7KHQ7, hISPj7KHQ7, 1)) {
                return ServiceResult.SERVICE_ERROR;
            }
            try {
                IBinder HISPj7KHQ72 = hISPj7KHQ7.HISPj7KHQ7();
                if (HISPj7KHQ72 != null) {
                    IReceiverService asInterface = IReceiverService.Stub.asInterface(HISPj7KHQ72);
                    Bundle buildEventsBundle = RemoteServiceParametersHelper.buildEventsBundle(eventType, str, list);
                    if (buildEventsBundle != null) {
                        asInterface.sendEvents(buildEventsBundle);
                        String str3 = TAG;
                        Utility.logd(str3, "Successfully sent events to the remote service: " + buildEventsBundle);
                    }
                    serviceResult2 = ServiceResult.OPERATION_SUCCESS;
                }
                applicationContext.unbindService(hISPj7KHQ7);
                Utility.logd(TAG, "Unbound from the remote service");
                return serviceResult2;
            } catch (InterruptedException e) {
                serviceResult = ServiceResult.SERVICE_ERROR;
                str2 = TAG;
                Utility.logd(str2, (Exception) e);
                applicationContext.unbindService(hISPj7KHQ7);
                Utility.logd(str2, "Unbound from the remote service");
                return serviceResult;
            } catch (RemoteException e2) {
                serviceResult = ServiceResult.SERVICE_ERROR;
                str2 = TAG;
                Utility.logd(str2, (Exception) e2);
                applicationContext.unbindService(hISPj7KHQ7);
                Utility.logd(str2, "Unbound from the remote service");
                return serviceResult;
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }
}
