package com.applovin.impl;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.Collection;
import java.util.HashSet;

public abstract class u {
    private static boolean a = true;

    /* renamed from: b  reason: collision with root package name */
    private static final Object f3535b = new Object();
    private static final Collection c = new HashSet();
    private static boolean d = false;
    private static a e = null;

    public static class a {
        private boolean a;

        /* renamed from: b  reason: collision with root package name */
        private String f3536b = "";
        private C0021a c = C0021a.NOT_SET;

        /* renamed from: com.applovin.impl.u$a$a  reason: collision with other inner class name */
        public enum C0021a {
            NOT_SET("dnt_not_set"),
            ON("dnt_on"),
            OFF("dnt_off");
            
            private final String a;

            private C0021a(String str) {
                this.a = str;
            }

            public String b() {
                return this.a;
            }
        }

        public boolean a(Object obj) {
            return obj instanceof a;
        }

        public C0021a b() {
            return this.c;
        }

        public boolean c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.a((Object) this) || c() != aVar.c()) {
                return false;
            }
            String a2 = a();
            String a3 = aVar.a();
            if (a2 != null ? !a2.equals(a3) : a3 != null) {
                return false;
            }
            C0021a b2 = b();
            C0021a b3 = aVar.b();
            return b2 != null ? b2.equals(b3) : b3 == null;
        }

        public int hashCode() {
            int i = c() ? 79 : 97;
            String a2 = a();
            int i2 = 43;
            int hashCode = ((i + 59) * 59) + (a2 == null ? 43 : a2.hashCode());
            C0021a b2 = b();
            int i3 = hashCode * 59;
            if (b2 != null) {
                i2 = b2.hashCode();
            }
            return i3 + i2;
        }

        public String toString() {
            return "AdvertisingInfoCollector.AdvertisingIdInformation(adTrackingLimited=" + c() + ", advertisingId=" + a() + ", dntCode=" + b() + ")";
        }

        public void a(boolean z) {
            this.a = z;
        }

        public void a(String str) {
            this.f3536b = str;
        }

        public void a(C0021a aVar) {
            this.c = aVar;
        }

        public String a() {
            return this.f3536b;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0020, code lost:
        if (r2 == false) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0022, code lost:
        r5 = c(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0026, code lost:
        monitor-enter(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        d = true;
        e = r5;
        r5 = new java.util.HashSet(r1);
        r1.clear();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0033, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0034, code lost:
        r5 = r5.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003c, code lost:
        if (r5.hasNext() == false) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003e, code lost:
        ((java.util.concurrent.CountDownLatch) r5.next()).countDown();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0053, code lost:
        if (r3.await(60, java.util.concurrent.TimeUnit.SECONDS) != false) goto L_0x0065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0055, code lost:
        com.applovin.impl.sdk.o.h("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }: collection timeout");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x005d, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x005e, code lost:
        com.applovin.impl.sdk.o.c("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", r5);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.applovin.impl.u.a a(android.content.Context r5) {
        /*
            com.applovin.impl.a7.a()
            java.lang.Object r0 = f3535b
            monitor-enter(r0)
            boolean r1 = d     // Catch:{ all -> 0x000e }
            if (r1 == 0) goto L_0x0010
            com.applovin.impl.u$a r5 = e     // Catch:{ all -> 0x000e }
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            return r5
        L_0x000e:
            r5 = move-exception
            goto L_0x006f
        L_0x0010:
            java.util.Collection r1 = c     // Catch:{ all -> 0x000e }
            boolean r2 = r1.isEmpty()     // Catch:{ all -> 0x000e }
            java.util.concurrent.CountDownLatch r3 = new java.util.concurrent.CountDownLatch     // Catch:{ all -> 0x000e }
            r4 = 1
            r3.<init>(r4)     // Catch:{ all -> 0x000e }
            r1.add(r3)     // Catch:{ all -> 0x000e }
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            if (r2 == 0) goto L_0x004b
            com.applovin.impl.u$a r5 = c(r5)
            monitor-enter(r0)
            d = r4     // Catch:{ all -> 0x0048 }
            e = r5     // Catch:{ all -> 0x0048 }
            java.util.HashSet r5 = new java.util.HashSet     // Catch:{ all -> 0x0048 }
            r5.<init>(r1)     // Catch:{ all -> 0x0048 }
            r1.clear()     // Catch:{ all -> 0x0048 }
            monitor-exit(r0)     // Catch:{ all -> 0x0048 }
            java.util.Iterator r5 = r5.iterator()
        L_0x0038:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x004b
            java.lang.Object r0 = r5.next()
            java.util.concurrent.CountDownLatch r0 = (java.util.concurrent.CountDownLatch) r0
            r0.countDown()
            goto L_0x0038
        L_0x0048:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0048 }
            throw r5
        L_0x004b:
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ InterruptedException -> 0x005d }
            r0 = 60
            boolean r5 = r3.await(r0, r5)     // Catch:{ InterruptedException -> 0x005d }
            if (r5 != 0) goto L_0x0065
            java.lang.String r5 = "DataCollector"
            java.lang.String r0 = "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }: collection timeout"
            com.applovin.impl.sdk.o.h(r5, r0)     // Catch:{ InterruptedException -> 0x005d }
            goto L_0x0065
        L_0x005d:
            r5 = move-exception
            java.lang.String r0 = "DataCollector"
            java.lang.String r1 = "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }"
            com.applovin.impl.sdk.o.c(r0, r1, r5)
        L_0x0065:
            java.lang.Object r5 = f3535b
            monitor-enter(r5)
            com.applovin.impl.u$a r0 = e     // Catch:{ all -> 0x006c }
            monitor-exit(r5)     // Catch:{ all -> 0x006c }
            return r0
        L_0x006c:
            r0 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x006c }
            throw r0
        L_0x006f:
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.u.a(android.content.Context):com.applovin.impl.u$a");
    }

    public static a b(Context context) {
        return a(context);
    }

    private static a c(Context context) {
        a collectGoogleAdvertisingInfo = collectGoogleAdvertisingInfo(context);
        if (collectGoogleAdvertisingInfo == null) {
            collectGoogleAdvertisingInfo = collectFireOSAdvertisingInfo(context);
        }
        return collectGoogleAdvertisingInfo == null ? new a() : collectGoogleAdvertisingInfo;
    }

    private static a collectFireOSAdvertisingInfo(Context context) {
        if (a) {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                a aVar = new a();
                aVar.a(StringUtils.emptyIfNull(Settings.Secure.getString(contentResolver, "advertising_id")));
                boolean z = Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 0;
                aVar.a(z);
                aVar.a(z ? a.C0021a.ON : a.C0021a.OFF);
                return aVar;
            } catch (Settings.SettingNotFoundException e2) {
                o.c("DataCollector", "Unable to determine if Fire OS limited ad tracking is turned on", e2);
            } catch (Throwable th) {
                o.c("DataCollector", "Unable to collect Fire OS IDFA", th);
            }
        }
        a = false;
        return null;
    }

    private static a collectGoogleAdvertisingInfo(Context context) {
        a7.a();
        if (a()) {
            try {
                a aVar = new a();
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                boolean isLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                aVar.a(isLimitAdTrackingEnabled);
                aVar.a(isLimitAdTrackingEnabled ? a.C0021a.ON : a.C0021a.OFF);
                aVar.a(advertisingIdInfo.getId());
                return aVar;
            } catch (Throwable th) {
                if (AppLovinSdkUtils.isFireOS(context)) {
                    return null;
                }
                o.c("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", th);
                return null;
            }
        } else if (AppLovinSdkUtils.isFireOS(context)) {
            return null;
        } else {
            o.h("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }");
            return null;
        }
    }

    public static boolean a() {
        return a7.a("com.google.android.gms.ads.identifier.AdvertisingIdClient");
    }
}
