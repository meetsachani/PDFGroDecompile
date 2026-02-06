package com.facebook.internal;

import android.content.Context;
import com.facebook.FacebookSdk;
import java.lang.reflect.Method;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AttributionIdentifiers {
    @NotNull
    private static final String ANDROID_ID_COLUMN_NAME = "androidid";
    @NotNull
    private static final String ATTRIBUTION_ID_COLUMN_NAME = "aid";
    @NotNull
    public static final String ATTRIBUTION_ID_CONTENT_PROVIDER = "com.facebook.katana.provider.AttributionIdProvider";
    @NotNull
    private static final String ATTRIBUTION_ID_CONTENT_PROVIDER_WAKIZASHI = "com.facebook.wakizashi.provider.AttributionIdProvider";
    private static final int CONNECTION_RESULT_SUCCESS = 0;
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final long IDENTIFIER_REFRESH_INTERVAL_MILLIS = 3600000;
    @NotNull
    private static final String LIMIT_TRACKING_COLUMN_NAME = "limit_tracking";
    /* access modifiers changed from: private */
    public static final String TAG = AttributionIdentifiers.class.getCanonicalName();
    @Nullable
    public static AttributionIdentifiers cachedIdentifiers;
    /* access modifiers changed from: private */
    @Nullable
    public String androidAdvertiserIdValue;
    /* access modifiers changed from: private */
    @Nullable
    public String androidInstallerPackage;
    /* access modifiers changed from: private */
    @Nullable
    public String attributionId;
    /* access modifiers changed from: private */
    public long fetchTime;
    /* access modifiers changed from: private */
    public boolean isTrackingLimited;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static boolean HISPj7KHQ7(Context context) {
            Method methodQuietly = Utility.getMethodQuietly("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", (Class<?>[]) new Class[]{Context.class});
            if (methodQuietly == null) {
                return false;
            }
            Object invokeMethodQuietly = Utility.invokeMethodQuietly((Object) null, methodQuietly, context);
            return (invokeMethodQuietly instanceof Integer) && C8255OooO0o0.OooO0o(invokeMethodQuietly, 0);
        }

        public static /* synthetic */ void getATTRIBUTION_ID_CONTENT_PROVIDER$facebook_core_release$annotations() {
        }

        public static /* synthetic */ void getCachedIdentifiers$facebook_core_release$annotations() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:104:0x01eb  */
        /* JADX WARNING: Removed duplicated region for block: B:107:0x01f1  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0080  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x00d1  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x00e4 A[Catch:{ Exception -> 0x00fc, all -> 0x00f9 }] */
        /* JADX WARNING: Removed duplicated region for block: B:69:0x014c A[Catch:{ Exception -> 0x00fc, all -> 0x00f9 }] */
        /* JADX WARNING: Removed duplicated region for block: B:70:0x0155 A[Catch:{ Exception -> 0x00fc, all -> 0x00f9 }] */
        /* JADX WARNING: Removed duplicated region for block: B:72:0x0158 A[Catch:{ Exception -> 0x00fc, all -> 0x00f9 }] */
        /* JADX WARNING: Removed duplicated region for block: B:74:0x015d A[Catch:{ Exception -> 0x00fc, all -> 0x00f9 }] */
        /* JADX WARNING: Removed duplicated region for block: B:76:0x0167 A[Catch:{ Exception -> 0x00fc, all -> 0x00f9 }] */
        /* JADX WARNING: Removed duplicated region for block: B:98:0x01ce A[SYNTHETIC, Splitter:B:98:0x01ce] */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.facebook.internal.AttributionIdentifiers getAttributionIdentifiers(@org.jetbrains.annotations.NotNull android.content.Context r19) {
            /*
                r18 = this;
                r1 = r19
                java.lang.String r2 = "limit_tracking"
                java.lang.String r3 = "androidid"
                java.lang.String r4 = "aid"
                java.lang.String r5 = "Caught unexpected exception in getAttributionId(): "
                java.lang.String r0 = "context"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
                java.lang.String r6 = "android_id"
                r7 = 0
                r8 = 0
                boolean r0 = HISPj7KHQ7(r19)     // Catch:{ Exception -> 0x0073 }
                if (r0 != 0) goto L_0x001b
            L_0x0019:
                r11 = r8
                goto L_0x007e
            L_0x001b:
                java.lang.String r0 = "com.google.android.gms.ads.identifier.AdvertisingIdClient"
                java.lang.String r9 = "getAdvertisingIdInfo"
                java.lang.Class<android.content.Context> r10 = android.content.Context.class
                java.lang.Class[] r10 = new java.lang.Class[]{r10}     // Catch:{ Exception -> 0x0073 }
                java.lang.reflect.Method r0 = com.facebook.internal.Utility.getMethodQuietly((java.lang.String) r0, (java.lang.String) r9, (java.lang.Class<?>[]) r10)     // Catch:{ Exception -> 0x0073 }
                if (r0 != 0) goto L_0x002c
                goto L_0x0019
            L_0x002c:
                java.lang.Object[] r9 = new java.lang.Object[]{r19}     // Catch:{ Exception -> 0x0073 }
                java.lang.Object r0 = com.facebook.internal.Utility.invokeMethodQuietly(r8, r0, r9)     // Catch:{ Exception -> 0x0073 }
                if (r0 != 0) goto L_0x0037
                goto L_0x0019
            L_0x0037:
                java.lang.Class r9 = r0.getClass()     // Catch:{ Exception -> 0x0073 }
                java.lang.String r10 = "getId"
                java.lang.Class[] r11 = new java.lang.Class[r7]     // Catch:{ Exception -> 0x0073 }
                java.lang.reflect.Method r9 = com.facebook.internal.Utility.getMethodQuietly((java.lang.Class<?>) r9, (java.lang.String) r10, (java.lang.Class<?>[]) r11)     // Catch:{ Exception -> 0x0073 }
                java.lang.Class r10 = r0.getClass()     // Catch:{ Exception -> 0x0073 }
                java.lang.String r11 = "isLimitAdTrackingEnabled"
                java.lang.Class[] r12 = new java.lang.Class[r7]     // Catch:{ Exception -> 0x0073 }
                java.lang.reflect.Method r10 = com.facebook.internal.Utility.getMethodQuietly((java.lang.Class<?>) r10, (java.lang.String) r11, (java.lang.Class<?>[]) r12)     // Catch:{ Exception -> 0x0073 }
                if (r9 == 0) goto L_0x0019
                if (r10 != 0) goto L_0x0054
                goto L_0x0019
            L_0x0054:
                com.facebook.internal.AttributionIdentifiers r11 = new com.facebook.internal.AttributionIdentifiers     // Catch:{ Exception -> 0x0073 }
                r11.<init>()     // Catch:{ Exception -> 0x0073 }
                java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x0073 }
                java.lang.Object r9 = com.facebook.internal.Utility.invokeMethodQuietly(r0, r9, r12)     // Catch:{ Exception -> 0x0073 }
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ Exception -> 0x0073 }
                r11.androidAdvertiserIdValue = r9     // Catch:{ Exception -> 0x0073 }
                java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x0073 }
                java.lang.Object r0 = com.facebook.internal.Utility.invokeMethodQuietly(r0, r10, r9)     // Catch:{ Exception -> 0x0073 }
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ Exception -> 0x0073 }
                if (r0 == 0) goto L_0x0075
                boolean r0 = r0.booleanValue()     // Catch:{ Exception -> 0x0073 }
                goto L_0x0076
            L_0x0073:
                r0 = move-exception
                goto L_0x007a
            L_0x0075:
                r0 = r7
            L_0x0076:
                r11.isTrackingLimited = r0     // Catch:{ Exception -> 0x0073 }
                goto L_0x007e
            L_0x007a:
                com.facebook.internal.Utility.logd((java.lang.String) r6, (java.lang.Exception) r0)
                goto L_0x0019
            L_0x007e:
                if (r11 != 0) goto L_0x00d6
                boolean r0 = HISPj7KHQ7(r19)
                if (r0 != 0) goto L_0x0088
            L_0x0086:
                r11 = r8
                goto L_0x00cf
            L_0x0088:
                com.facebook.internal.Wja3o2vx62 r9 = new com.facebook.internal.Wja3o2vx62
                r9.<init>()
                android.content.Intent r0 = new android.content.Intent
                java.lang.String r10 = "com.google.android.gms.ads.identifier.service.START"
                r0.<init>(r10)
                java.lang.String r10 = "com.google.android.gms"
                r0.setPackage(r10)
                r10 = 1
                boolean r0 = r1.bindService(r0, r9, r10)     // Catch:{ SecurityException -> 0x0086 }
                if (r0 == 0) goto L_0x0086
                com.facebook.internal.HISPj7KHQ7 r0 = new com.facebook.internal.HISPj7KHQ7     // Catch:{ Exception -> 0x00c3 }
                android.os.IBinder r10 = r9.HISPj7KHQ7()     // Catch:{ Exception -> 0x00c3 }
                r0.<init>(r10)     // Catch:{ Exception -> 0x00c3 }
                com.facebook.internal.AttributionIdentifiers r10 = new com.facebook.internal.AttributionIdentifiers     // Catch:{ Exception -> 0x00c3 }
                r10.<init>()     // Catch:{ Exception -> 0x00c3 }
                java.lang.String r11 = r0.SJowARcXwM()     // Catch:{ Exception -> 0x00c3 }
                r10.androidAdvertiserIdValue = r11     // Catch:{ Exception -> 0x00c3 }
                boolean r0 = r0.OyIbF7L6XB()     // Catch:{ Exception -> 0x00c3 }
                r10.isTrackingLimited = r0     // Catch:{ Exception -> 0x00c3 }
                r1.unbindService(r9)
                r11 = r10
                goto L_0x00cf
            L_0x00c1:
                r0 = move-exception
                goto L_0x00cb
            L_0x00c3:
                r0 = move-exception
                com.facebook.internal.Utility.logd((java.lang.String) r6, (java.lang.Exception) r0)     // Catch:{ all -> 0x00c1 }
                r1.unbindService(r9)
                goto L_0x0086
            L_0x00cb:
                r1.unbindService(r9)
                throw r0
            L_0x00cf:
                if (r11 != 0) goto L_0x00d6
                com.facebook.internal.AttributionIdentifiers r11 = new com.facebook.internal.AttributionIdentifiers
                r11.<init>()
            L_0x00d6:
                android.os.Looper r0 = android.os.Looper.myLooper()     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                android.os.Looper r6 = android.os.Looper.getMainLooper()     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r6)     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                if (r0 != 0) goto L_0x01ce
                com.facebook.internal.AttributionIdentifiers r0 = com.facebook.internal.AttributionIdentifiers.cachedIdentifiers     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                if (r0 == 0) goto L_0x0100
                long r9 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                long r12 = r0.fetchTime     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                long r9 = r9 - r12
                r12 = 3600000(0x36ee80, double:1.7786363E-317)
                int r6 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
                if (r6 >= 0) goto L_0x0100
                return r0
            L_0x00f9:
                r0 = move-exception
                goto L_0x01ef
            L_0x00fc:
                r0 = move-exception
                r1 = r8
                goto L_0x01d6
            L_0x0100:
                java.lang.String[] r14 = new java.lang.String[]{r4, r3, r2}     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                android.content.pm.PackageManager r0 = r19.getPackageManager()     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                java.lang.String r6 = "com.facebook.katana.provider.AttributionIdProvider"
                android.content.pm.ProviderInfo r0 = r0.resolveContentProvider(r6, r7)     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                android.content.pm.PackageManager r6 = r19.getPackageManager()     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                java.lang.String r9 = "com.facebook.wakizashi.provider.AttributionIdProvider"
                android.content.pm.ProviderInfo r6 = r6.resolveContentProvider(r9, r7)     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                if (r0 == 0) goto L_0x012f
                java.lang.String r0 = r0.packageName     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                java.lang.String r7 = "contentProviderInfo.packageName"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r7)     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                boolean r0 = com.facebook.internal.FacebookSignatureValidator.validateSignature(r1, r0)     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                if (r0 == 0) goto L_0x012f
                java.lang.String r0 = "content://com.facebook.katana.provider.AttributionIdProvider"
                android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
            L_0x012d:
                r13 = r0
                goto L_0x0146
            L_0x012f:
                if (r6 == 0) goto L_0x0145
                java.lang.String r0 = r6.packageName     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                java.lang.String r6 = "wakizashiProviderInfo.packageName"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r6)     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                boolean r0 = com.facebook.internal.FacebookSignatureValidator.validateSignature(r1, r0)     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                if (r0 == 0) goto L_0x0145
                java.lang.String r0 = "content://com.facebook.wakizashi.provider.AttributionIdProvider"
                android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                goto L_0x012d
            L_0x0145:
                r13 = r8
            L_0x0146:
                android.content.pm.PackageManager r0 = r19.getPackageManager()     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                if (r0 == 0) goto L_0x0155
                java.lang.String r6 = r19.getPackageName()     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                java.lang.String r0 = r0.getInstallerPackageName(r6)     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                goto L_0x0156
            L_0x0155:
                r0 = r8
            L_0x0156:
                if (r0 == 0) goto L_0x015b
                r11.androidInstallerPackage = r0     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
            L_0x015b:
                if (r13 != 0) goto L_0x0167
                long r0 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                r11.fetchTime = r0     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                com.facebook.internal.AttributionIdentifiers.cachedIdentifiers = r11     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                return r11
            L_0x0167:
                android.content.ContentResolver r12 = r19.getContentResolver()     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                r17 = 0
                r15 = 0
                r16 = 0
                android.database.Cursor r1 = r12.query(r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                if (r1 == 0) goto L_0x01bf
                boolean r0 = r1.moveToFirst()     // Catch:{ Exception -> 0x01b0 }
                if (r0 != 0) goto L_0x017d
                goto L_0x01bf
            L_0x017d:
                int r0 = r1.getColumnIndex(r4)     // Catch:{ Exception -> 0x01b0 }
                int r3 = r1.getColumnIndex(r3)     // Catch:{ Exception -> 0x01b0 }
                int r2 = r1.getColumnIndex(r2)     // Catch:{ Exception -> 0x01b0 }
                java.lang.String r0 = r1.getString(r0)     // Catch:{ Exception -> 0x01b0 }
                r11.attributionId = r0     // Catch:{ Exception -> 0x01b0 }
                if (r3 <= 0) goto L_0x01b2
                if (r2 <= 0) goto L_0x01b2
                java.lang.String r0 = r11.getAndroidAdvertiserId()     // Catch:{ Exception -> 0x01b0 }
                if (r0 != 0) goto L_0x01b2
                java.lang.String r0 = r1.getString(r3)     // Catch:{ Exception -> 0x01b0 }
                r11.androidAdvertiserIdValue = r0     // Catch:{ Exception -> 0x01b0 }
                java.lang.String r0 = r1.getString(r2)     // Catch:{ Exception -> 0x01b0 }
                boolean r0 = java.lang.Boolean.parseBoolean(r0)     // Catch:{ Exception -> 0x01b0 }
                r11.isTrackingLimited = r0     // Catch:{ Exception -> 0x01b0 }
                goto L_0x01b2
            L_0x01ad:
                r0 = move-exception
                r8 = r1
                goto L_0x01ef
            L_0x01b0:
                r0 = move-exception
                goto L_0x01d6
            L_0x01b2:
                r1.close()
                long r0 = java.lang.System.currentTimeMillis()
                r11.fetchTime = r0
                com.facebook.internal.AttributionIdentifiers.cachedIdentifiers = r11
                return r11
            L_0x01bf:
                long r2 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x01b0 }
                r11.fetchTime = r2     // Catch:{ Exception -> 0x01b0 }
                com.facebook.internal.AttributionIdentifiers.cachedIdentifiers = r11     // Catch:{ Exception -> 0x01b0 }
                if (r1 == 0) goto L_0x01cd
                r1.close()
            L_0x01cd:
                return r11
            L_0x01ce:
                com.facebook.FacebookException r0 = new com.facebook.FacebookException     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                java.lang.String r1 = "getAttributionIdentifiers cannot be called on the main thread."
                r0.<init>((java.lang.String) r1)     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
                throw r0     // Catch:{ Exception -> 0x00fc, all -> 0x00f9 }
            L_0x01d6:
                java.lang.String r2 = com.facebook.internal.AttributionIdentifiers.TAG     // Catch:{ all -> 0x01ad }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x01ad }
                r3.<init>(r5)     // Catch:{ all -> 0x01ad }
                r3.append(r0)     // Catch:{ all -> 0x01ad }
                java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x01ad }
                com.facebook.internal.Utility.logd((java.lang.String) r2, (java.lang.String) r0)     // Catch:{ all -> 0x01ad }
                if (r1 == 0) goto L_0x01ee
                r1.close()
            L_0x01ee:
                return r8
            L_0x01ef:
                if (r8 == 0) goto L_0x01f4
                r8.close()
            L_0x01f4:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.AttributionIdentifiers.Companion.getAttributionIdentifiers(android.content.Context):com.facebook.internal.AttributionIdentifiers");
        }

        public final boolean isTrackingLimited(@NotNull Context context) {
            C8255OooO0o0.OooOOO0(context, "context");
            AttributionIdentifiers attributionIdentifiers = getAttributionIdentifiers(context);
            return attributionIdentifiers != null && attributionIdentifiers.isTrackingLimited();
        }
    }

    @Nullable
    public static final AttributionIdentifiers getAttributionIdentifiers(@NotNull Context context) {
        return Companion.getAttributionIdentifiers(context);
    }

    public static final boolean isTrackingLimited(@NotNull Context context) {
        return Companion.isTrackingLimited(context);
    }

    @Nullable
    public final String getAndroidAdvertiserId() {
        if (!FacebookSdk.isInitialized() || !FacebookSdk.getAdvertiserIDCollectionEnabled()) {
            return null;
        }
        return this.androidAdvertiserIdValue;
    }

    @Nullable
    public final String getAndroidInstallerPackage() {
        return this.androidInstallerPackage;
    }

    @Nullable
    public final String getAttributionId() {
        return this.attributionId;
    }

    public final boolean isTrackingLimited() {
        return this.isTrackingLimited;
    }
}
