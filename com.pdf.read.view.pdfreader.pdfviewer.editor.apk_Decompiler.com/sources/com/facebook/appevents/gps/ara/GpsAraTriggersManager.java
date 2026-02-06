package com.facebook.appevents.gps.ara;

import android.os.Bundle;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.gps.GpsDebugLogger;
import com.facebook.appevents.internal.Constants;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.ironsource.d9;
import java.util.Iterator;
import kotlin.Unit;
import oOOO0O0O.o0O0oo.C3942HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class GpsAraTriggersManager {
    @NotNull
    private static final String GPS_PREFIX = "gps";
    @NotNull
    public static final GpsAraTriggersManager INSTANCE = new Object();
    @NotNull
    private static final String REPLACEMENT_STRING = "_removed_";
    @NotNull
    private static final String TAG;
    private static boolean enabled;
    private static GpsDebugLogger gpsDebugLogger;
    private static String serverUri;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.facebook.appevents.gps.ara.GpsAraTriggersManager, java.lang.Object] */
    static {
        String cls = GpsAraTriggersManager.class.toString();
        C8255OooO0o0.OooOO0o(cls, "GpsAraTriggersManager::class.java.toString()");
        TAG = cls;
    }

    public static final /* synthetic */ GpsDebugLogger access$getGpsDebugLogger$p() {
        Class<GpsAraTriggersManager> cls = GpsAraTriggersManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return gpsDebugLogger;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ String access$getTAG$p() {
        Class<GpsAraTriggersManager> cls = GpsAraTriggersManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final void enable() {
        Class<GpsAraTriggersManager> cls = GpsAraTriggersManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                enabled = true;
                gpsDebugLogger = new GpsDebugLogger(FacebookSdk.getApplicationContext());
                serverUri = "https://www." + FacebookSdk.getFacebookDomain() + "/privacy_sandbox/mobile/register/trigger";
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final boolean HISPj7KHQ7() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            if (!enabled) {
                return false;
            }
            Class.forName("android.adservices.measurement.MeasurementManager");
            return true;
        } catch (Exception e) {
            Log.i(TAG, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
            GpsDebugLogger gpsDebugLogger2 = gpsDebugLogger;
            if (gpsDebugLogger2 != null) {
                Bundle bundle = new Bundle();
                bundle.putString(Constants.GPS_ARA_FAILED_REASON, e.toString());
                Unit unit = Unit.INSTANCE;
                gpsDebugLogger2.log(Constants.GPS_ARA_FAILED, bundle);
                return false;
            }
            C8255OooO0o0.Ooooo00("gpsDebugLogger");
            throw null;
        } catch (Error e2) {
            Log.i(TAG, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
            GpsDebugLogger gpsDebugLogger3 = gpsDebugLogger;
            if (gpsDebugLogger3 != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString(Constants.GPS_ARA_FAILED_REASON, e2.toString());
                Unit unit2 = Unit.INSTANCE;
                gpsDebugLogger3.log(Constants.GPS_ARA_FAILED, bundle2);
                return false;
            }
            C8255OooO0o0.Ooooo00("gpsDebugLogger");
            throw null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }

    public final String Wja3o2vx62(AppEvent appEvent) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = appEvent.getJSONObject();
            if (jSONObject == null) {
                return "";
            }
            if (jSONObject.length() == 0) {
                return "";
            }
            Iterator<String> keys = jSONObject.keys();
            C8255OooO0o0.OooOO0o(keys, "params.keys()");
            return C8313OooO0Oo.BsUTWEAMAI(C8313OooO0Oo.SJowARcXwM(C8313OooO0Oo.Wja3o2vx62(keys), new GpsAraTriggersManager$getEventParameters$1(jSONObject)), d9.i.c);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    /* JADX WARNING: type inference failed for: r11v7, types: [java.lang.Object, android.os.OutcomeReceiver] */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void registerTrigger(@org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.NotNull com.facebook.appevents.AppEvent r11) {
        /*
            r9 = this;
            java.lang.String r0 = "FAILURE_TRIGGER_REGISTRATION_FAILED"
            java.lang.String r1 = "gps_ara_failed_reason"
            java.lang.String r2 = "gps_ara_failed"
            java.lang.String r3 = "gpsDebugLogger"
            java.lang.String r4 = "?app_id="
            boolean r5 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r9)
            if (r5 == 0) goto L_0x0011
            return
        L_0x0011:
            java.lang.String r5 = "applicationId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r5)     // Catch:{ all -> 0x0066 }
            java.lang.String r5 = "event"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r5)     // Catch:{ all -> 0x0066 }
            boolean r5 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r9)     // Catch:{ all -> 0x0066 }
            if (r5 == 0) goto L_0x0023
            goto L_0x010f
        L_0x0023:
            org.json.JSONObject r5 = r11.getJSONObject()     // Catch:{ all -> 0x010b }
            java.lang.String r6 = "_eventName"
            java.lang.String r5 = r5.getString(r6)     // Catch:{ all -> 0x010b }
            java.lang.String r6 = "_removed_"
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r6)     // Catch:{ all -> 0x010b }
            if (r6 != 0) goto L_0x010f
            java.lang.String r6 = "eventName"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)     // Catch:{ all -> 0x010b }
            java.lang.String r6 = "gps"
            r7 = 0
            boolean r5 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r5, r6, r7)     // Catch:{ all -> 0x010b }
            if (r5 != 0) goto L_0x010f
            boolean r5 = r9.HISPj7KHQ7()     // Catch:{ all -> 0x0066 }
            if (r5 != 0) goto L_0x004a
            return
        L_0x004a:
            android.content.Context r5 = com.facebook.FacebookSdk.getApplicationContext()     // Catch:{ all -> 0x0066 }
            r6 = 0
            java.lang.Class r7 = oOOO0O0O.o.Wja3o2vx62.OooO0oo()     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            java.lang.Object r7 = r5.getSystemService(r7)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            android.adservices.measurement.MeasurementManager r7 = oOOO0O0O.o.Wja3o2vx62.OooO0o(r7)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            if (r7 != 0) goto L_0x006e
            android.content.Context r5 = r5.getApplicationContext()     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            android.adservices.measurement.MeasurementManager r7 = android.adservices.measurement.MeasurementManager.get(r5)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            goto L_0x006e
        L_0x0066:
            r10 = move-exception
            goto L_0x0110
        L_0x0069:
            r10 = move-exception
            goto L_0x00cd
        L_0x006b:
            r10 = move-exception
            goto L_0x00ec
        L_0x006e:
            if (r7 != 0) goto L_0x008f
            java.lang.String r10 = TAG     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            java.lang.String r11 = "FAILURE_GET_MEASUREMENT_MANAGER"
            android.util.Log.w(r10, r11)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            com.facebook.appevents.gps.GpsDebugLogger r10 = gpsDebugLogger     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            if (r10 == 0) goto L_0x008b
            android.os.Bundle r11 = new android.os.Bundle     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            r11.<init>()     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            java.lang.String r4 = "Failed to get measurement manager"
            r11.putString(r1, r4)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            r10.log(r2, r11)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            return
        L_0x008b:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r3)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            throw r6     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
        L_0x008f:
            java.lang.String r11 = r9.Wja3o2vx62(r11)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            r5.<init>()     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            java.lang.String r8 = serverUri     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            if (r8 == 0) goto L_0x00c7
            r5.append(r8)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            r5.append(r4)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            r5.append(r10)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            r10 = 38
            r5.append(r10)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            r5.append(r11)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            java.lang.String r10 = r5.toString()     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            android.net.Uri r10 = android.net.Uri.parse(r10)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            java.lang.String r11 = "parse(\"$serverUri?$appId…=$applicationId&$params\")"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r11)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            com.facebook.appevents.gps.ara.GpsAraTriggersManager$registerTrigger$outcomeReceiver$1 r11 = new com.facebook.appevents.gps.ara.GpsAraTriggersManager$registerTrigger$outcomeReceiver$1     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            r11.<init>()     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            java.util.concurrent.Executor r4 = com.facebook.FacebookSdk.getExecutor()     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            r7.registerTrigger(r10, r4, r11)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            goto L_0x0106
        L_0x00c7:
            java.lang.String r10 = "serverUri"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r10)     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
            throw r6     // Catch:{ Exception -> 0x006b, Error -> 0x0069 }
        L_0x00cd:
            java.lang.String r11 = TAG     // Catch:{ all -> 0x0066 }
            android.util.Log.w(r11, r0)     // Catch:{ all -> 0x0066 }
            com.facebook.appevents.gps.GpsDebugLogger r11 = gpsDebugLogger     // Catch:{ all -> 0x0066 }
            if (r11 == 0) goto L_0x00e8
            android.os.Bundle r0 = new android.os.Bundle     // Catch:{ all -> 0x0066 }
            r0.<init>()     // Catch:{ all -> 0x0066 }
            java.lang.String r10 = r10.toString()     // Catch:{ all -> 0x0066 }
            r0.putString(r1, r10)     // Catch:{ all -> 0x0066 }
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0066 }
            r11.log(r2, r0)     // Catch:{ all -> 0x0066 }
            goto L_0x0106
        L_0x00e8:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r3)     // Catch:{ all -> 0x0066 }
            throw r6     // Catch:{ all -> 0x0066 }
        L_0x00ec:
            java.lang.String r11 = TAG     // Catch:{ all -> 0x0066 }
            android.util.Log.w(r11, r0)     // Catch:{ all -> 0x0066 }
            com.facebook.appevents.gps.GpsDebugLogger r11 = gpsDebugLogger     // Catch:{ all -> 0x0066 }
            if (r11 == 0) goto L_0x0107
            android.os.Bundle r0 = new android.os.Bundle     // Catch:{ all -> 0x0066 }
            r0.<init>()     // Catch:{ all -> 0x0066 }
            java.lang.String r10 = r10.toString()     // Catch:{ all -> 0x0066 }
            r0.putString(r1, r10)     // Catch:{ all -> 0x0066 }
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0066 }
            r11.log(r2, r0)     // Catch:{ all -> 0x0066 }
        L_0x0106:
            return
        L_0x0107:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r3)     // Catch:{ all -> 0x0066 }
            throw r6     // Catch:{ all -> 0x0066 }
        L_0x010b:
            r10 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r10, r9)     // Catch:{ all -> 0x0066 }
        L_0x010f:
            return
        L_0x0110:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r10, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.gps.ara.GpsAraTriggersManager.registerTrigger(java.lang.String, com.facebook.appevents.AppEvent):void");
    }

    public final void registerTriggerAsync(@NotNull String str, @NotNull AppEvent appEvent) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(str, "applicationId");
                C8255OooO0o0.OooOOO0(appEvent, NotificationCompat.CATEGORY_EVENT);
                FacebookSdk.getExecutor().execute(new C3942HISPj7KHQ7(str, appEvent, 0));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
