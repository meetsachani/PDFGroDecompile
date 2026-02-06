package com.inmobi.media;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.HandlerThread;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationServices;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.y6  reason: case insensitive filesystem */
public final class C6087y6 implements LocationListener {
    public static final C6087y6 a = new C6087y6();

    /* renamed from: b  reason: collision with root package name */
    public static final LocationManager f4594b;
    public static final HandlerThread c;
    public static GoogleApiClient d;
    public static final String e = "y6";
    public static boolean f;

    static {
        HandlerThread handlerThread = new HandlerThread("LThread");
        c = handlerThread;
        C5974q4.a(handlerThread, "LThread");
        Context d2 = Kb.d();
        if (d2 != null) {
            Object systemService = d2.getSystemService(FirebaseAnalytics.Param.LOCATION);
            f4594b = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        }
    }

    public static boolean c() {
        try {
            return P9.a(Kb.d(), "android.permission.ACCESS_FINE_LOCATION") || P9.a(Kb.d(), "android.permission.ACCESS_COARSE_LOCATION");
        } catch (Exception unused) {
            C8255OooO0o0.OooOO0o(e, "TAG");
            return false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        r0 = f4594b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e() {
        /*
            android.content.Context r0 = com.inmobi.media.Kb.d()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            android.location.LocationManager r0 = f4594b
            if (r0 == 0) goto L_0x0014
            boolean r0 = r0.isLocationEnabled()
            r2 = 1
            if (r0 != r2) goto L_0x0014
            r1 = r2
        L_0x0014:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6087y6.e():boolean");
    }

    public final void a() {
        LocationManager locationManager = f4594b;
        if (locationManager != null) {
            Criteria criteria = new Criteria();
            criteria.setBearingAccuracy(2);
            criteria.setPowerRequirement(2);
            criteria.setCostAllowed(false);
            String bestProvider = locationManager.getBestProvider(criteria, true);
            if (bestProvider != null) {
                C8255OooO0o0.OooOO0o(e, "TAG");
                locationManager.requestSingleUpdate(bestProvider, this, c.getLooper());
            } else {
                C8255OooO0o0.OooOO0o(e, "TAG");
            }
        }
        Unit unit = Unit.INSTANCE;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:32|33) */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(e, "TAG");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0028, code lost:
        if (((com.inmobi.commons.core.configs.SignalsConfig) r1).getIceConfig().isLocationEnabled() != false) goto L_0x0031;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:32:0x0089 */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0093 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0175 A[LOOP:0: B:85:0x016f->B:87:0x0175, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.util.HashMap b() {
        /*
            r12 = this;
            monitor-enter(r12)
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ all -> 0x002e }
            r0.<init>()     // Catch:{ all -> 0x002e }
            com.inmobi.media.Kb r1 = com.inmobi.media.Kb.a     // Catch:{ all -> 0x002e }
            java.lang.String r1 = r1.h()     // Catch:{ all -> 0x002e }
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0031
            java.util.LinkedHashMap r5 = com.inmobi.media.K2.a     // Catch:{ all -> 0x002e }
            java.lang.String r5 = "signals"
            com.inmobi.commons.core.configs.Config r1 = com.inmobi.media.I2.a(r5, r1, r4)     // Catch:{ all -> 0x002e }
            java.lang.String r5 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r5)     // Catch:{ all -> 0x002e }
            com.inmobi.commons.core.configs.SignalsConfig r1 = (com.inmobi.commons.core.configs.SignalsConfig) r1     // Catch:{ all -> 0x002e }
            com.inmobi.commons.core.configs.SignalsConfig$IceConfig r1 = r1.getIceConfig()     // Catch:{ all -> 0x002e }
            boolean r1 = r1.isLocationEnabled()     // Catch:{ all -> 0x002e }
            if (r1 == 0) goto L_0x002b
            goto L_0x0031
        L_0x002b:
            r1 = r4
            goto L_0x0147
        L_0x002e:
            r0 = move-exception
            goto L_0x018f
        L_0x0031:
            boolean r1 = e()     // Catch:{ Exception -> 0x0088 }
            if (r1 == 0) goto L_0x0085
            boolean r1 = c()     // Catch:{ Exception -> 0x0088 }
            if (r1 == 0) goto L_0x0085
            boolean r1 = f     // Catch:{ Exception -> 0x0088 }
            if (r1 == 0) goto L_0x006c
            android.content.Context r1 = com.inmobi.media.Kb.d()     // Catch:{ Exception -> 0x006c, IncompatibleClassChangeError -> 0x0061 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)     // Catch:{ Exception -> 0x006c, IncompatibleClassChangeError -> 0x0061 }
            com.google.android.gms.location.FusedLocationProviderClient r1 = com.google.android.gms.location.LocationServices.getFusedLocationProviderClient((android.content.Context) r1)     // Catch:{ Exception -> 0x006c, IncompatibleClassChangeError -> 0x0061 }
            java.lang.String r5 = "getFusedLocationProviderClient(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r5)     // Catch:{ Exception -> 0x006c, IncompatibleClassChangeError -> 0x0061 }
            com.google.android.gms.tasks.Task r1 = r1.getLastLocation()     // Catch:{ Exception -> 0x006c, IncompatibleClassChangeError -> 0x0061 }
            java.lang.String r5 = "getLastLocation(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r5)     // Catch:{ Exception -> 0x006c, IncompatibleClassChangeError -> 0x0061 }
            java.lang.Object r1 = r1.getResult()     // Catch:{ Exception -> 0x006c, IncompatibleClassChangeError -> 0x0061 }
            android.location.Location r1 = (android.location.Location) r1     // Catch:{ Exception -> 0x006c, IncompatibleClassChangeError -> 0x0061 }
            goto L_0x006d
        L_0x0061:
            r1 = move-exception
            java.lang.String r5 = e     // Catch:{ Exception -> 0x0088 }
            java.lang.String r6 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)     // Catch:{ Exception -> 0x0088 }
            r1.toString()     // Catch:{ Exception -> 0x0088 }
        L_0x006c:
            r1 = r4
        L_0x006d:
            android.location.LocationManager r5 = f4594b     // Catch:{ Exception -> 0x0089 }
            if (r5 == 0) goto L_0x0083
            android.content.Context r5 = com.inmobi.media.Kb.d()     // Catch:{ Exception -> 0x0089 }
            java.lang.String r6 = "android.permission.ACCESS_COARSE_LOCATION"
            boolean r5 = com.inmobi.media.P9.a(r5, r6)     // Catch:{ Exception -> 0x0089 }
            if (r5 == 0) goto L_0x0083
            r5 = 2
            android.location.Location r5 = a(r5, r5)     // Catch:{ Exception -> 0x0089 }
            goto L_0x0091
        L_0x0083:
            r5 = r4
            goto L_0x0091
        L_0x0085:
            r1 = r4
            r5 = r1
            goto L_0x0091
        L_0x0088:
            r1 = r4
        L_0x0089:
            java.lang.String r5 = e     // Catch:{ all -> 0x002e }
            java.lang.String r6 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)     // Catch:{ all -> 0x002e }
            goto L_0x0083
        L_0x0091:
            if (r1 != 0) goto L_0x009d
            if (r5 != 0) goto L_0x009d
            java.lang.String r1 = e     // Catch:{ all -> 0x002e }
            java.lang.String r5 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r5)     // Catch:{ all -> 0x002e }
            goto L_0x002b
        L_0x009d:
            if (r1 != 0) goto L_0x00b0
            java.lang.String r1 = e     // Catch:{ all -> 0x002e }
            java.lang.String r6 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r6)     // Catch:{ all -> 0x002e }
            java.util.Objects.toString(r5)     // Catch:{ all -> 0x002e }
            if (r5 == 0) goto L_0x0138
            r5.getTime()     // Catch:{ all -> 0x002e }
            goto L_0x0138
        L_0x00b0:
            if (r5 != 0) goto L_0x00c1
            java.lang.String r5 = e     // Catch:{ all -> 0x002e }
            java.lang.String r6 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)     // Catch:{ all -> 0x002e }
            r1.toString()     // Catch:{ all -> 0x002e }
            r1.getTime()     // Catch:{ all -> 0x002e }
            goto L_0x0147
        L_0x00c1:
            long r6 = r1.getTime()     // Catch:{ all -> 0x002e }
            long r8 = r5.getTime()     // Catch:{ all -> 0x002e }
            long r6 = r6 - r8
            r8 = 120000(0x1d4c0, double:5.9288E-319)
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 <= 0) goto L_0x00d3
            r8 = r3
            goto L_0x00d4
        L_0x00d3:
            r8 = r2
        L_0x00d4:
            r9 = -120000(0xfffffffffffe2b40, double:NaN)
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 >= 0) goto L_0x00dd
            r9 = r3
            goto L_0x00de
        L_0x00dd:
            r9 = r2
        L_0x00de:
            r10 = 0
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r6 <= 0) goto L_0x00e6
            r6 = r3
            goto L_0x00e7
        L_0x00e6:
            r6 = r2
        L_0x00e7:
            if (r8 == 0) goto L_0x00f7
            java.lang.String r5 = e     // Catch:{ all -> 0x002e }
            java.lang.String r6 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)     // Catch:{ all -> 0x002e }
            r1.toString()     // Catch:{ all -> 0x002e }
            r1.getTime()     // Catch:{ all -> 0x002e }
            goto L_0x0147
        L_0x00f7:
            if (r9 == 0) goto L_0x0107
            java.lang.String r1 = e     // Catch:{ all -> 0x002e }
            java.lang.String r6 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r6)     // Catch:{ all -> 0x002e }
            r5.toString()     // Catch:{ all -> 0x002e }
            r5.getTime()     // Catch:{ all -> 0x002e }
            goto L_0x0138
        L_0x0107:
            float r7 = r1.getAccuracy()     // Catch:{ all -> 0x002e }
            float r8 = r5.getAccuracy()     // Catch:{ all -> 0x002e }
            float r7 = r7 - r8
            int r7 = (int) r7     // Catch:{ all -> 0x002e }
            if (r7 <= 0) goto L_0x0115
            r8 = r3
            goto L_0x0116
        L_0x0115:
            r8 = r2
        L_0x0116:
            if (r7 >= 0) goto L_0x011a
            r9 = r3
            goto L_0x011b
        L_0x011a:
            r9 = r2
        L_0x011b:
            r10 = 200(0xc8, float:2.8E-43)
            if (r7 <= r10) goto L_0x0121
            r7 = r3
            goto L_0x0122
        L_0x0121:
            r7 = r2
        L_0x0122:
            if (r9 != 0) goto L_0x013a
            if (r6 == 0) goto L_0x012b
            if (r8 == 0) goto L_0x013a
            if (r7 != 0) goto L_0x012b
            goto L_0x013a
        L_0x012b:
            java.lang.String r1 = e     // Catch:{ all -> 0x002e }
            java.lang.String r6 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r6)     // Catch:{ all -> 0x002e }
            r5.toString()     // Catch:{ all -> 0x002e }
            r5.getTime()     // Catch:{ all -> 0x002e }
        L_0x0138:
            r1 = r5
            goto L_0x0147
        L_0x013a:
            java.lang.String r5 = e     // Catch:{ all -> 0x002e }
            java.lang.String r6 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)     // Catch:{ all -> 0x002e }
            r1.toString()     // Catch:{ all -> 0x002e }
            r1.getTime()     // Catch:{ all -> 0x002e }
        L_0x0147:
            if (r1 == 0) goto L_0x015f
            android.content.Context r2 = com.inmobi.media.Kb.d()     // Catch:{ all -> 0x002e }
            java.lang.String r5 = "android.permission.ACCESS_FINE_LOCATION"
            boolean r2 = com.inmobi.media.P9.a(r2, r5)     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x015a
            r2 = 3
            android.location.Location r4 = a(r3, r2)     // Catch:{ all -> 0x002e }
        L_0x015a:
            java.util.HashMap r1 = a(r1, r3, r4)     // Catch:{ all -> 0x002e }
            goto L_0x0167
        L_0x015f:
            android.location.Location r1 = com.inmobi.media.C5770ca.b()     // Catch:{ all -> 0x002e }
            java.util.HashMap r1 = a(r1, r2, r4)     // Catch:{ all -> 0x002e }
        L_0x0167:
            java.util.Set r1 = r1.entrySet()     // Catch:{ all -> 0x002e }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x002e }
        L_0x016f:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x018d
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x002e }
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch:{ all -> 0x002e }
            java.lang.Object r3 = r2.getKey()     // Catch:{ all -> 0x002e }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x002e }
            java.lang.Object r2 = r2.getValue()     // Catch:{ all -> 0x002e }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x002e }
            r0.put(r3, r2)     // Catch:{ all -> 0x002e }
            goto L_0x016f
        L_0x018d:
            monitor-exit(r12)
            return r0
        L_0x018f:
            monitor-exit(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6087y6.b():java.util.HashMap");
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0035 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void d() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = c()     // Catch:{ Exception -> 0x0035 }
            if (r0 == 0) goto L_0x003c
            boolean r0 = e()     // Catch:{ Exception -> 0x0035 }
            if (r0 == 0) goto L_0x003c
            r2.a()     // Catch:{ Exception -> 0x0035 }
            java.lang.Class<com.google.android.gms.common.api.GoogleApiClient> r0 = com.google.android.gms.common.api.GoogleApiClient.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r0)     // Catch:{ NoClassDefFoundError -> 0x003c }
            r0.getSimpleName()     // Catch:{ NoClassDefFoundError -> 0x003c }
            java.lang.Class<com.google.android.gms.location.FusedLocationProviderClient> r0 = com.google.android.gms.location.FusedLocationProviderClient.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r0)     // Catch:{ NoClassDefFoundError -> 0x003c }
            r0.getSimpleName()     // Catch:{ NoClassDefFoundError -> 0x003c }
            java.lang.Class<com.google.android.gms.location.LocationServices> r0 = com.google.android.gms.location.LocationServices.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r0)     // Catch:{ NoClassDefFoundError -> 0x003c }
            r0.getSimpleName()     // Catch:{ NoClassDefFoundError -> 0x003c }
            android.content.Context r0 = com.inmobi.media.Kb.d()     // Catch:{ Exception -> 0x0035 }
            a((android.content.Context) r0)     // Catch:{ Exception -> 0x0035 }
            goto L_0x003c
        L_0x0033:
            r0 = move-exception
            goto L_0x003e
        L_0x0035:
            java.lang.String r0 = e     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)     // Catch:{ all -> 0x0033 }
        L_0x003c:
            monitor-exit(r2)
            return
        L_0x003e:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6087y6.d():void");
    }

    public final void onLocationChanged(Location location) {
        LocationManager locationManager;
        C8255OooO0o0.OooOOO0(location, FirebaseAnalytics.Param.LOCATION);
        try {
            C8255OooO0o0.OooOO0o(e, "TAG");
            location.getTime();
            location.getLatitude();
            location.getLongitude();
            location.getAccuracy();
            if (c() && (locationManager = f4594b) != null) {
                locationManager.removeUpdates(this);
            }
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void onProviderDisabled(String str) {
        C8255OooO0o0.OooOOO0(str, IronSourceConstants.EVENTS_PROVIDER);
    }

    public final void onProviderEnabled(String str) {
        C8255OooO0o0.OooOOO0(str, IronSourceConstants.EVENTS_PROVIDER);
    }

    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener, java.lang.Object] */
    public static void a(Context context) {
        try {
            GoogleApiClient googleApiClient = d;
            if (googleApiClient == null) {
                C8255OooO0o0.OooOO0o(e, "TAG");
                C8255OooO0o0.OooOO0(context);
                GoogleApiClient build = new GoogleApiClient.Builder(context).addConnectionCallbacks(new C6073x6()).addOnConnectionFailedListener(new Object()).addApi(LocationServices.API).build();
                d = build;
                if (build != null) {
                    build.connect();
                    return;
                }
                return;
            }
            googleApiClient.connect();
        } catch (Exception unused) {
            C8255OooO0o0.OooOO0o(e, "TAG");
        }
    }

    public static final void a(ConnectionResult connectionResult) {
        C8255OooO0o0.OooOOO0(connectionResult, "it");
        f = false;
    }

    public static Location a(int i, int i2) {
        String bestProvider;
        Location location;
        Criteria criteria = new Criteria();
        criteria.setAccuracy(i);
        criteria.setPowerRequirement(i2);
        criteria.setCostAllowed(false);
        LocationManager locationManager = f4594b;
        Location location2 = null;
        if (locationManager != null && (bestProvider = locationManager.getBestProvider(criteria, true)) != null) {
            try {
                location = locationManager.getLastKnownLocation(bestProvider);
            } catch (Exception unused) {
                location = null;
            }
            if (location != null || i == 1) {
                location2 = location;
            } else {
                LocationManager locationManager2 = f4594b;
                if (locationManager2 != null) {
                    List<String> providers = locationManager2.getProviders(true);
                    C8255OooO0o0.OooOO0o(providers, "getProviders(...)");
                    int size = providers.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i3 = size - 1;
                            String str = providers.get(size);
                            try {
                                LocationManager locationManager3 = f4594b;
                                if (locationManager3 != null && locationManager3.isProviderEnabled(str)) {
                                    try {
                                        location2 = locationManager3.getLastKnownLocation(str);
                                    } catch (SecurityException unused2) {
                                    }
                                    if (location2 != null) {
                                        break;
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            if (i3 < 0) {
                                break;
                            }
                            size = i3;
                        }
                    }
                }
            }
        }
        C8255OooO0o0.OooOO0o(e, "TAG");
        return location2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x007a, code lost:
        if (((com.inmobi.commons.core.configs.SignalsConfig) r7).getIceConfig().isLocationEnabled() != false) goto L_0x007c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.HashMap a(android.location.Location r7, boolean r8, android.location.Location r9) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            android.content.Context r1 = com.inmobi.media.Kb.d()
            if (r1 != 0) goto L_0x000c
            return r0
        L_0x000c:
            r2 = 44
            if (r7 == 0) goto L_0x005a
            long r3 = r7.getTime()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x0027
            long r3 = r7.getTime()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r4 = "u-ll-ts"
            r0.put(r4, r3)
        L_0x0027:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            double r4 = r7.getLatitude()
            r3.append(r4)
            r3.append(r2)
            double r4 = r7.getLongitude()
            r3.append(r4)
            r3.append(r2)
            float r7 = r7.getAccuracy()
            int r7 = (int) r7
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            java.lang.String r3 = "u-latlong-accu"
            r0.put(r3, r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            java.lang.String r8 = "sdk-collected"
            r0.put(r8, r7)
        L_0x005a:
            com.inmobi.media.Kb r7 = com.inmobi.media.Kb.a
            java.lang.String r7 = r7.h()
            if (r7 == 0) goto L_0x007c
            java.util.LinkedHashMap r8 = com.inmobi.media.K2.a
            java.lang.String r8 = "signals"
            r3 = 0
            com.inmobi.commons.core.configs.Config r7 = com.inmobi.media.I2.a(r8, r7, r3)
            java.lang.String r8 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r7, r8)
            com.inmobi.commons.core.configs.SignalsConfig r7 = (com.inmobi.commons.core.configs.SignalsConfig) r7
            com.inmobi.commons.core.configs.SignalsConfig$IceConfig r7 = r7.getIceConfig()
            boolean r7 = r7.isLocationEnabled()
            if (r7 == 0) goto L_0x0089
        L_0x007c:
            boolean r7 = e()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "loc-allowed"
            r0.put(r8, r7)
        L_0x0089:
            if (r9 == 0) goto L_0x00c2
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            double r3 = r9.getLatitude()
            r7.append(r3)
            r7.append(r2)
            double r3 = r9.getLongitude()
            r7.append(r3)
            r7.append(r2)
            float r8 = r9.getAccuracy()
            int r8 = (int) r8
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "u-latlong-accu-fine"
            r0.put(r8, r7)
            long r7 = r9.getTime()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.String r8 = "u-ll-ts-fine"
            r0.put(r8, r7)
        L_0x00c2:
            boolean r7 = e()
            java.lang.String r8 = "loc-granularity"
            if (r7 == 0) goto L_0x00de
            boolean r7 = c()
            if (r7 == 0) goto L_0x00de
            java.lang.String r7 = "android.permission.ACCESS_COARSE_LOCATION"
            boolean r7 = com.inmobi.media.P9.a(r1, r7)
            if (r7 == 0) goto L_0x00e3
            java.lang.String r7 = "coarse"
            r0.put(r8, r7)
            goto L_0x00e3
        L_0x00de:
            java.lang.String r7 = "none"
            r0.put(r8, r7)
        L_0x00e3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6087y6.a(android.location.Location, boolean, android.location.Location):java.util.HashMap");
    }
}
