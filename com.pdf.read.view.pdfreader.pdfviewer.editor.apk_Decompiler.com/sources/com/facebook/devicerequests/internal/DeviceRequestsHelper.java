package com.facebook.devicerequests.internal;

import android.graphics.Bitmap;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import com.facebook.FacebookSdk;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.SmartLoginOption;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0o0O00O.C6228Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class DeviceRequestsHelper {
    @NotNull
    public static final String DEVICE_INFO_DEVICE = "device";
    @NotNull
    public static final String DEVICE_INFO_MODEL = "model";
    @NotNull
    public static final String DEVICE_INFO_PARAM = "device_info";
    @NotNull
    public static final String DEVICE_TARGET_USER_ID = "target_user_id";
    @NotNull
    public static final DeviceRequestsHelper INSTANCE = new Object();
    @NotNull
    public static final String SDK_FLAVOR = "android";
    @NotNull
    public static final String SDK_HEADER = "fbsdk";
    @NotNull
    public static final String SERVICE_TYPE = "_fb._tcp.";
    private static final String TAG = "com.facebook.devicerequests.internal.DeviceRequestsHelper";
    @NotNull
    private static final HashMap<String, NsdManager.RegistrationListener> deviceRequestsListeners = new HashMap<>();

    public static final void cleanUpAdvertisementService(@Nullable String str) {
        Class<DeviceRequestsHelper> cls = DeviceRequestsHelper.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                INSTANCE.HISPj7KHQ7(str);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    @Nullable
    public static final Bitmap generateQRCode(@Nullable String str) {
        Class<DeviceRequestsHelper> cls = DeviceRequestsHelper.class;
        Bitmap bitmap = null;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            EnumMap enumMap = new EnumMap(EncodeHintType.class);
            enumMap.put(EncodeHintType.MARGIN, 2);
            try {
                C6228Wja3o2vx62 cWbN6pumKk = new C4456OooO0O0(14).cWbN6pumKk(str, BarcodeFormat.QR_CODE, enumMap);
                int DxDJysLV5r = cWbN6pumKk.DxDJysLV5r();
                int BsUTWEAMAI = cWbN6pumKk.BsUTWEAMAI();
                int[] iArr = new int[(DxDJysLV5r * BsUTWEAMAI)];
                for (int i = 0; i < DxDJysLV5r; i++) {
                    int i2 = i * BsUTWEAMAI;
                    for (int i3 = 0; i3 < BsUTWEAMAI; i3++) {
                        iArr[i2 + i3] = cWbN6pumKk.eyd3OXAZgV(i3, i) ? -16777216 : -1;
                    }
                }
                Bitmap createBitmap = Bitmap.createBitmap(BsUTWEAMAI, DxDJysLV5r, Bitmap.Config.ARGB_8888);
                try {
                    createBitmap.setPixels(iArr, 0, BsUTWEAMAI, 0, 0, BsUTWEAMAI, DxDJysLV5r);
                    return createBitmap;
                } catch (WriterException unused) {
                    bitmap = createBitmap;
                }
            } catch (WriterException unused2) {
                return bitmap;
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @NotNull
    public static final String getDeviceInfo(@Nullable Map<String, String> map) {
        Class<DeviceRequestsHelper> cls = DeviceRequestsHelper.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
                return null;
            }
        }
        String str = Build.DEVICE;
        C8255OooO0o0.OooOO0o(str, "DEVICE");
        map.put("device", str);
        String str2 = Build.MODEL;
        C8255OooO0o0.OooOO0o(str2, "MODEL");
        map.put("model", str2);
        String jSONObject = new JSONObject(map).toString();
        C8255OooO0o0.OooOO0o(jSONObject, "JSONObject(deviceInfo as Map<*, *>).toString()");
        return jSONObject;
    }

    public static final boolean isAvailable() {
        Class<DeviceRequestsHelper> cls = DeviceRequestsHelper.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            FetchedAppSettings appSettingsWithoutQuery = FetchedAppSettingsManager.getAppSettingsWithoutQuery(FacebookSdk.getApplicationId());
            return appSettingsWithoutQuery != null && appSettingsWithoutQuery.getSmartLoginOptions().contains(SmartLoginOption.Enabled);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final boolean startAdvertisementService(@Nullable String str) {
        Class<DeviceRequestsHelper> cls = DeviceRequestsHelper.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            if (isAvailable()) {
                return INSTANCE.Wja3o2vx62(str);
            }
            return false;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public final void HISPj7KHQ7(String str) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                NsdManager.RegistrationListener registrationListener = deviceRequestsListeners.get(str);
                if (registrationListener != null) {
                    Object systemService = FacebookSdk.getApplicationContext().getSystemService("servicediscovery");
                    C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
                    ((NsdManager) systemService).unregisterService(registrationListener);
                    deviceRequestsListeners.remove(str);
                }
            } catch (IllegalArgumentException e) {
                Utility.logd(TAG, (Exception) e);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final boolean Wja3o2vx62(String str) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            HashMap<String, NsdManager.RegistrationListener> hashMap = deviceRequestsListeners;
            if (hashMap.containsKey(str)) {
                return true;
            }
            String str2 = "fbsdk_" + "android-".concat(C8337OooOOo0.o00oO0O(FacebookSdk.getSdkVersion(), '.', '|')) + '_' + str;
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType(SERVICE_TYPE);
            nsdServiceInfo.setServiceName(str2);
            nsdServiceInfo.setPort(80);
            Object systemService = FacebookSdk.getApplicationContext().getSystemService("servicediscovery");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
            DeviceRequestsHelper$startAdvertisementServiceImpl$nsdRegistrationListener$1 deviceRequestsHelper$startAdvertisementServiceImpl$nsdRegistrationListener$1 = new DeviceRequestsHelper$startAdvertisementServiceImpl$nsdRegistrationListener$1(str2, str);
            hashMap.put(str, deviceRequestsHelper$startAdvertisementServiceImpl$nsdRegistrationListener$1);
            ((NsdManager) systemService).registerService(nsdServiceInfo, 1, deviceRequestsHelper$startAdvertisementServiceImpl$nsdRegistrationListener$1);
            return true;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }

    @NotNull
    public static final String getDeviceInfo() {
        Class<DeviceRequestsHelper> cls = DeviceRequestsHelper.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return getDeviceInfo((Map<String, String>) null);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }
}
