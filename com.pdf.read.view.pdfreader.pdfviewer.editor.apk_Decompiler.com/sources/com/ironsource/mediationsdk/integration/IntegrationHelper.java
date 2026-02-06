package com.ironsource.mediationsdk.integration;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.p;
import com.ironsource.q9;
import com.unity3d.mediation.LevelPlay;

@Deprecated
public class IntegrationHelper {
    private static final String a = "IntegrationHelper";

    /* renamed from: b  reason: collision with root package name */
    private static final String f4956b = "4.1";
    private static final String c = "4.3";

    public class a extends Thread {
        final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        public void run() {
            try {
                Log.w(IntegrationHelper.a, "--------------- Google Play Services --------------");
                if (this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), 128).metaData.containsKey("com.google.android.gms.version")) {
                    Log.i(IntegrationHelper.a, "Google Play Services - VERIFIED");
                    String advertiserId = p.j().getAdvertiserId(this.a);
                    if (!TextUtils.isEmpty(advertiserId)) {
                        Log.i(IntegrationHelper.a, "GAID is: " + advertiserId + " (use this for test devices)");
                        return;
                    }
                    return;
                }
                Log.e(IntegrationHelper.a, "Google Play Services - MISSING");
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                Log.e(IntegrationHelper.a, "Google Play Services - MISSING");
            }
        }
    }

    private static IntegrationData a(Context context, String str) {
        String str2;
        try {
            IntegrationData integrationData = (IntegrationData) Class.forName(str).getMethod("getIntegrationData", new Class[]{Context.class}).invoke((Object) null, new Object[]{context});
            Log.i(a, "Adapter " + integrationData.version + " - VERIFIED");
            return integrationData;
        } catch (ClassNotFoundException e) {
            q9.d().a((Throwable) e);
            str2 = "Adapter - MISSING";
            Log.e(a, str2);
            return null;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            str2 = "Adapter version - NOT VERIFIED";
            Log.e(a, str2);
            return null;
        }
    }

    private static void b(Context context) {
        Log.i(a, "*** Permissions ***");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.checkPermission("android.permission.INTERNET", context.getPackageName()) == 0) {
            Log.i(a, "android.permission.INTERNET - VERIFIED");
        } else {
            Log.e(a, "android.permission.INTERNET - MISSING");
        }
        if (packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0) {
            Log.i(a, "android.permission.ACCESS_NETWORK_STATE - VERIFIED");
        } else {
            Log.e(a, "android.permission.ACCESS_NETWORK_STATE - MISSING");
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void validateIntegration(android.content.Context r32) {
        /*
            r0 = 2
            java.lang.String r1 = "facebook"
            java.lang.String r2 = "admob"
            java.lang.String r3 = "vungle"
            r4 = -1
            r5 = 1
            java.lang.String r6 = "Verifying Integration:"
            java.lang.String r7 = "IntegrationHelper"
            android.util.Log.i(r7, r6)
            b(r32)
            java.lang.String r30 = "Verve"
            java.lang.String r31 = "Yandex"
            java.lang.String r8 = "AppLovin"
            java.lang.String r9 = "APS"
            java.lang.String r10 = "BidMachine"
            java.lang.String r11 = "Bigo"
            java.lang.String r12 = "Chartboost"
            java.lang.String r13 = "Fyber"
            java.lang.String r14 = "AdMob"
            java.lang.String r15 = "HyprMX"
            java.lang.String r16 = "InMobi"
            java.lang.String r17 = "IronSource"
            java.lang.String r18 = "Vungle"
            java.lang.String r19 = "Maio"
            java.lang.String r20 = "Facebook"
            java.lang.String r21 = "Mintegral"
            java.lang.String r22 = "MobileFuse"
            java.lang.String r23 = "Moloco"
            java.lang.String r24 = "MyTarget"
            java.lang.String r25 = "Ogury"
            java.lang.String r26 = "Pangle"
            java.lang.String r27 = "Smaato"
            java.lang.String r28 = "SuperAwesome"
            java.lang.String r29 = "UnityAds"
            java.lang.String[] r6 = new java.lang.String[]{r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31}
            r8 = 0
            r9 = r8
        L_0x0049:
            r10 = 24
            if (r9 >= r10) goto L_0x00f2
            r10 = r6[r9]
            r11 = r32
            boolean r12 = b(r11, r10)
            java.lang.String r13 = ">>>> "
            if (r12 == 0) goto L_0x00a4
            java.lang.String r12 = com.ironsource.environment.StringUtils.toLowerCase(r10)
            r12.getClass()
            int r14 = r12.hashCode()
            switch(r14) {
                case -805296079: goto L_0x007b;
                case 92668925: goto L_0x0072;
                case 497130182: goto L_0x0069;
                default: goto L_0x0067;
            }
        L_0x0067:
            r12 = r4
            goto L_0x0083
        L_0x0069:
            boolean r12 = r12.equals(r1)
            if (r12 != 0) goto L_0x0070
            goto L_0x0067
        L_0x0070:
            r12 = r0
            goto L_0x0083
        L_0x0072:
            boolean r12 = r12.equals(r2)
            if (r12 != 0) goto L_0x0079
            goto L_0x0067
        L_0x0079:
            r12 = r5
            goto L_0x0083
        L_0x007b:
            boolean r12 = r12.equals(r3)
            if (r12 != 0) goto L_0x0082
            goto L_0x0067
        L_0x0082:
            r12 = r8
        L_0x0083:
            switch(r12) {
                case 0: goto L_0x00a1;
                case 1: goto L_0x009e;
                case 2: goto L_0x009b;
                default: goto L_0x0086;
            }
        L_0x0086:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r13)
            r12.append(r10)
            java.lang.String r10 = " - VERIFIED"
            r12.append(r10)
            java.lang.String r10 = r12.toString()
        L_0x0097:
            android.util.Log.i(r7, r10)
            goto L_0x00ef
        L_0x009b:
            java.lang.String r10 = ">>>> Meta - VERIFIED"
            goto L_0x0097
        L_0x009e:
            java.lang.String r10 = ">>>> Google (AdMob and Ad Manager) - VERIFIED"
            goto L_0x0097
        L_0x00a1:
            java.lang.String r10 = ">>>> Liftoff Monetization - VERIFIED"
            goto L_0x0097
        L_0x00a4:
            java.lang.String r12 = com.ironsource.environment.StringUtils.toLowerCase(r10)
            r12.getClass()
            int r14 = r12.hashCode()
            switch(r14) {
                case -805296079: goto L_0x00c6;
                case 92668925: goto L_0x00bd;
                case 497130182: goto L_0x00b4;
                default: goto L_0x00b2;
            }
        L_0x00b2:
            r12 = r4
            goto L_0x00ce
        L_0x00b4:
            boolean r12 = r12.equals(r1)
            if (r12 != 0) goto L_0x00bb
            goto L_0x00b2
        L_0x00bb:
            r12 = r0
            goto L_0x00ce
        L_0x00bd:
            boolean r12 = r12.equals(r2)
            if (r12 != 0) goto L_0x00c4
            goto L_0x00b2
        L_0x00c4:
            r12 = r5
            goto L_0x00ce
        L_0x00c6:
            boolean r12 = r12.equals(r3)
            if (r12 != 0) goto L_0x00cd
            goto L_0x00b2
        L_0x00cd:
            r12 = r8
        L_0x00ce:
            switch(r12) {
                case 0: goto L_0x00ec;
                case 1: goto L_0x00e9;
                case 2: goto L_0x00e6;
                default: goto L_0x00d1;
            }
        L_0x00d1:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r13)
            r12.append(r10)
            java.lang.String r10 = " - NOT VERIFIED"
            r12.append(r10)
            java.lang.String r10 = r12.toString()
            android.util.Log.e(r7, r10)
            goto L_0x00ef
        L_0x00e6:
            java.lang.String r10 = ">>>> Meta - NOT VERIFIED"
            goto L_0x0097
        L_0x00e9:
            java.lang.String r10 = ">>>> Google (AdMob and Ad Manager) - NOT VERIFIED"
            goto L_0x0097
        L_0x00ec:
            java.lang.String r10 = ">>>> Liftoff Monetization - NOT VERIFIED"
            goto L_0x0097
        L_0x00ef:
            int r9 = r9 + r5
            goto L_0x0049
        L_0x00f2:
            r11 = r32
            a((android.content.Context) r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.integration.IntegrationHelper.validateIntegration(android.content.Context):void");
    }

    private static void a(Context context) {
        new a(context).start();
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0045 A[Catch:{ Exception -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0061 A[Catch:{ Exception -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0089 A[Catch:{ Exception -> 0x002b }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x008a A[Catch:{ Exception -> 0x002b }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean b(android.content.Context r9, java.lang.String r10) {
        /*
            java.lang.String r0 = "IntegrationHelper"
            java.lang.String r1 = "com.ironsource.adapters."
            java.lang.String r2 = "--------------- "
            r3 = 0
            java.lang.String r4 = com.ironsource.environment.StringUtils.toLowerCase(r10)     // Catch:{ Exception -> 0x002b }
            int r5 = r4.hashCode()     // Catch:{ Exception -> 0x002b }
            r6 = -805296079(0xffffffffd0002831, float:-8.6004705E9)
            r7 = 2
            r8 = 1
            if (r5 == r6) goto L_0x0038
            r6 = 92668925(0x58603fd, float:1.2602765E-35)
            if (r5 == r6) goto L_0x002e
            r6 = 497130182(0x1da19ac6, float:4.2776377E-21)
            if (r5 == r6) goto L_0x0021
            goto L_0x0042
        L_0x0021:
            java.lang.String r5 = "facebook"
            boolean r4 = r4.equals(r5)     // Catch:{ Exception -> 0x002b }
            if (r4 == 0) goto L_0x0042
            r4 = r3
            goto L_0x0043
        L_0x002b:
            r9 = move-exception
            goto L_0x009d
        L_0x002e:
            java.lang.String r5 = "admob"
            boolean r4 = r4.equals(r5)     // Catch:{ Exception -> 0x002b }
            if (r4 == 0) goto L_0x0042
            r4 = r8
            goto L_0x0043
        L_0x0038:
            java.lang.String r5 = "vungle"
            boolean r4 = r4.equals(r5)     // Catch:{ Exception -> 0x002b }
            if (r4 == 0) goto L_0x0042
            r4 = r7
            goto L_0x0043
        L_0x0042:
            r4 = -1
        L_0x0043:
            if (r4 == 0) goto L_0x0061
            if (r4 == r8) goto L_0x005e
            if (r4 == r7) goto L_0x005b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002b }
            r4.<init>(r2)     // Catch:{ Exception -> 0x002b }
            r4.append(r10)     // Catch:{ Exception -> 0x002b }
            java.lang.String r2 = " --------------"
            r4.append(r2)     // Catch:{ Exception -> 0x002b }
            java.lang.String r2 = r4.toString()     // Catch:{ Exception -> 0x002b }
            goto L_0x0063
        L_0x005b:
            java.lang.String r2 = "--------------- Liftoff Monetization --------------"
            goto L_0x0063
        L_0x005e:
            java.lang.String r2 = "--------------- Google (AdMob and Ad Manager) --------------"
            goto L_0x0063
        L_0x0061:
            java.lang.String r2 = "--------------- Meta --------------"
        L_0x0063:
            android.util.Log.i(r0, r2)     // Catch:{ Exception -> 0x002b }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002b }
            r2.<init>(r1)     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = com.ironsource.environment.StringUtils.toLowerCase(r10)     // Catch:{ Exception -> 0x002b }
            r2.append(r1)     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = "."
            r2.append(r1)     // Catch:{ Exception -> 0x002b }
            r2.append(r10)     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = "Adapter"
            r2.append(r1)     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x002b }
            com.ironsource.mediationsdk.IntegrationData r9 = a(r9, r1)     // Catch:{ Exception -> 0x002b }
            if (r9 != 0) goto L_0x008a
            return r3
        L_0x008a:
            java.lang.String r2 = "IronSource"
            boolean r2 = r10.equalsIgnoreCase(r2)     // Catch:{ Exception -> 0x002b }
            if (r2 != 0) goto L_0x0099
            boolean r9 = a((com.ironsource.mediationsdk.IntegrationData) r9)     // Catch:{ Exception -> 0x002b }
            if (r9 != 0) goto L_0x0099
            return r3
        L_0x0099:
            a((java.lang.String) r1)     // Catch:{ Exception -> 0x002b }
            return r8
        L_0x009d:
            com.ironsource.q9 r1 = com.ironsource.q9.d()
            r1.a((java.lang.Throwable) r9)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "isAdapterValid "
            r1.<init>(r2)
            r1.append(r10)
            java.lang.String r10 = r1.toString()
            android.util.Log.e(r0, r10, r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.integration.IntegrationHelper.b(android.content.Context, java.lang.String):boolean");
    }

    private static void a(String str) {
        try {
            Log.i(a, "SDK Version - " + ((String) Class.forName(str).getMethod("getAdapterSDKVersion", (Class[]) null).invoke((Object) null, (Object[]) null)));
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            Log.w("validateSDKVersion", "Unable to get SDK version");
        }
    }

    private static boolean a(IntegrationData integrationData) {
        if (integrationData.version.startsWith(f4956b) || integrationData.version.startsWith(c)) {
            Log.i(a, "Adapter - VERIFIED");
            return true;
        }
        Log.e(a, integrationData.name + " adapter " + integrationData.version + " is incompatible with SDK version " + LevelPlay.getSdkVersion() + ", please update your adapter to version 4.1.*");
        return false;
    }
}
