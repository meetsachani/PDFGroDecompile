package com.google.firebase.sessions.settings;

import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.ApplicationInfo;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.HISPj7KHQ7;
import kotlin.text.Regex;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o000o0OO.C1625cWbN6pumKk;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RemoteSettings implements SettingsProvider {
    @NotNull
    private static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    @Deprecated
    public static final String FORWARD_SLASH_STRING = "/";
    @NotNull
    @Deprecated
    public static final String TAG = "SessionConfigFetcher";
    @NotNull
    private final ApplicationInfo appInfo;
    @NotNull
    private final C9869SJowARcXwM backgroundDispatcher;
    @NotNull
    private final CrashlyticsSettingsFetcher configsFetcher;
    @NotNull
    private final C8593HISPj7KHQ7 fetchInProgress = C8596eyd3OXAZgV.HISPj7KHQ7();
    @NotNull
    private final FirebaseInstallationsApi firebaseInstallationsApi;
    @NotNull
    private final C8218SJowARcXwM settingsCache$delegate;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public RemoteSettings(@NotNull C9869SJowARcXwM sJowARcXwM, @NotNull FirebaseInstallationsApi firebaseInstallationsApi2, @NotNull ApplicationInfo applicationInfo, @NotNull CrashlyticsSettingsFetcher crashlyticsSettingsFetcher, @NotNull C1625cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "backgroundDispatcher");
        C8255OooO0o0.OooOOO0(firebaseInstallationsApi2, "firebaseInstallationsApi");
        C8255OooO0o0.OooOOO0(applicationInfo, "appInfo");
        C8255OooO0o0.OooOOO0(crashlyticsSettingsFetcher, "configsFetcher");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "dataStore");
        this.backgroundDispatcher = sJowARcXwM;
        this.firebaseInstallationsApi = firebaseInstallationsApi2;
        this.appInfo = applicationInfo;
        this.configsFetcher = crashlyticsSettingsFetcher;
        this.settingsCache$delegate = HISPj7KHQ7.Wja3o2vx62(new RemoteSettings$settingsCache$2(cwbn6pumkk));
    }

    /* access modifiers changed from: private */
    public final SettingsCache getSettingsCache() {
        return (SettingsCache) this.settingsCache$delegate.getValue();
    }

    private final String removeForwardSlashesIn(String str) {
        return new Regex(FORWARD_SLASH_STRING).replace((CharSequence) str, "");
    }

    public final void clearCachedSettings$com_google_firebase_firebase_sessions() {
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(this.backgroundDispatcher), (C9869SJowARcXwM) null, (CoroutineStart) null, new RemoteSettings$clearCachedSettings$1(this, (C9872eyd3OXAZgV<? super RemoteSettings$clearCachedSettings$1>) null), 3);
    }

    @Nullable
    public Double getSamplingRate() {
        return getSettingsCache().sessionSamplingRate();
    }

    @Nullable
    public Boolean getSessionEnabled() {
        return getSettingsCache().sessionsEnabled();
    }

    @Nullable
    /* renamed from: getSessionRestartTimeout-FghU774  reason: not valid java name */
    public C8326HISPj7KHQ7 m251getSessionRestartTimeoutFghU774() {
        Integer sessionRestartTimeout = getSettingsCache().sessionRestartTimeout();
        if (sessionRestartTimeout == null) {
            return null;
        }
        int i = C8326HISPj7KHQ7.o0000OO0;
        return new C8326HISPj7KHQ7(C8328eyd3OXAZgV.cWbN6pumKk(sessionRestartTimeout.intValue(), DurationUnit.SECONDS));
    }

    public boolean isSettingsStale() {
        return getSettingsCache().hasCacheExpired$com_google_firebase_firebase_sessions();
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0090 A[Catch:{ all -> 0x009b }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a1 A[SYNTHETIC, Splitter:B:41:0x00a1] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00c3 A[Catch:{ all -> 0x004d }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object updateSettings(@org.jetbrains.annotations.NotNull oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV<? super kotlin.Unit> r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof com.google.firebase.sessions.settings.RemoteSettings$updateSettings$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.google.firebase.sessions.settings.RemoteSettings$updateSettings$1 r0 = (com.google.firebase.sessions.settings.RemoteSettings$updateSettings$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.google.firebase.sessions.settings.RemoteSettings$updateSettings$1 r0 = new com.google.firebase.sessions.settings.RemoteSettings$updateSettings$1
            r0.<init>(r14, r15)
        L_0x0018:
            java.lang.Object r15 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 1
            java.lang.String r5 = "SessionConfigFetcher"
            r6 = 2
            r7 = 0
            if (r2 == 0) goto L_0x005e
            if (r2 == r4) goto L_0x0051
            if (r2 == r6) goto L_0x0040
            if (r2 != r3) goto L_0x0038
            java.lang.Object r0 = r0.L$0
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r0 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)     // Catch:{ all -> 0x0035 }
            goto L_0x014a
        L_0x0035:
            r15 = move-exception
            goto L_0x0152
        L_0x0038:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x0040:
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r2 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r2
            java.lang.Object r4 = r0.L$0
            com.google.firebase.sessions.settings.RemoteSettings r4 = (com.google.firebase.sessions.settings.RemoteSettings) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)     // Catch:{ all -> 0x004d }
            goto L_0x00b5
        L_0x004d:
            r15 = move-exception
            r0 = r2
            goto L_0x0152
        L_0x0051:
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r2 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r2
            java.lang.Object r4 = r0.L$0
            com.google.firebase.sessions.settings.RemoteSettings r4 = (com.google.firebase.sessions.settings.RemoteSettings) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            r15 = r2
            goto L_0x0086
        L_0x005e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r15 = r14.fetchInProgress
            boolean r15 = r15.DxDJysLV5r()
            if (r15 != 0) goto L_0x0076
            com.google.firebase.sessions.settings.SettingsCache r15 = r14.getSettingsCache()
            boolean r15 = r15.hasCacheExpired$com_google_firebase_firebase_sessions()
            if (r15 != 0) goto L_0x0076
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            return r15
        L_0x0076:
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r15 = r14.fetchInProgress
            r0.L$0 = r14
            r0.L$1 = r15
            r0.label = r4
            java.lang.Object r2 = r15.Wja3o2vx62(r7, r0)
            if (r2 != r1) goto L_0x0085
            return r1
        L_0x0085:
            r4 = r14
        L_0x0086:
            com.google.firebase.sessions.settings.SettingsCache r2 = r4.getSettingsCache()     // Catch:{ all -> 0x009b }
            boolean r2 = r2.hasCacheExpired$com_google_firebase_firebase_sessions()     // Catch:{ all -> 0x009b }
            if (r2 != 0) goto L_0x00a1
            java.lang.String r0 = "Remote settings cache not expired. Using cached values."
            android.util.Log.d(r5, r0)     // Catch:{ all -> 0x009b }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x009b }
            r15.OyIbF7L6XB(r7)
            return r0
        L_0x009b:
            r0 = move-exception
            r13 = r0
            r0 = r15
            r15 = r13
            goto L_0x0152
        L_0x00a1:
            com.google.firebase.sessions.InstallationId$Companion r2 = com.google.firebase.sessions.InstallationId.Companion     // Catch:{ all -> 0x009b }
            com.google.firebase.installations.FirebaseInstallationsApi r8 = r4.firebaseInstallationsApi     // Catch:{ all -> 0x009b }
            r0.L$0 = r4     // Catch:{ all -> 0x009b }
            r0.L$1 = r15     // Catch:{ all -> 0x009b }
            r0.label = r6     // Catch:{ all -> 0x009b }
            java.lang.Object r2 = r2.create(r8, r0)     // Catch:{ all -> 0x009b }
            if (r2 != r1) goto L_0x00b2
            return r1
        L_0x00b2:
            r13 = r2
            r2 = r15
            r15 = r13
        L_0x00b5:
            com.google.firebase.sessions.InstallationId r15 = (com.google.firebase.sessions.InstallationId) r15     // Catch:{ all -> 0x004d }
            java.lang.String r15 = r15.getFid()     // Catch:{ all -> 0x004d }
            java.lang.String r8 = ""
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r8)     // Catch:{ all -> 0x004d }
            if (r8 == 0) goto L_0x00ce
            java.lang.String r15 = "Error getting Firebase Installation ID. Skipping this Session Event."
            android.util.Log.w(r5, r15)     // Catch:{ all -> 0x004d }
            kotlin.Unit r15 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x004d }
            r2.OyIbF7L6XB(r7)
            return r15
        L_0x00ce:
            java.lang.String r8 = "X-Crashlytics-Installation-ID"
            kotlin.Pair r9 = new kotlin.Pair     // Catch:{ all -> 0x004d }
            r9.<init>(r8, r15)     // Catch:{ all -> 0x004d }
            java.lang.String r15 = "X-Crashlytics-Device-Model"
            java.lang.String r8 = "%s/%s"
            java.lang.String r10 = android.os.Build.MANUFACTURER     // Catch:{ all -> 0x004d }
            java.lang.String r11 = android.os.Build.MODEL     // Catch:{ all -> 0x004d }
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r11}     // Catch:{ all -> 0x004d }
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r10, r6)     // Catch:{ all -> 0x004d }
            java.lang.String r6 = java.lang.String.format(r8, r6)     // Catch:{ all -> 0x004d }
            java.lang.String r6 = r4.removeForwardSlashesIn(r6)     // Catch:{ all -> 0x004d }
            kotlin.Pair r8 = new kotlin.Pair     // Catch:{ all -> 0x004d }
            r8.<init>(r15, r6)     // Catch:{ all -> 0x004d }
            java.lang.String r15 = "X-Crashlytics-OS-Build-Version"
            java.lang.String r6 = android.os.Build.VERSION.INCREMENTAL     // Catch:{ all -> 0x004d }
            java.lang.String r10 = "INCREMENTAL"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r10)     // Catch:{ all -> 0x004d }
            java.lang.String r6 = r4.removeForwardSlashesIn(r6)     // Catch:{ all -> 0x004d }
            kotlin.Pair r10 = new kotlin.Pair     // Catch:{ all -> 0x004d }
            r10.<init>(r15, r6)     // Catch:{ all -> 0x004d }
            java.lang.String r15 = "X-Crashlytics-OS-Display-Version"
            java.lang.String r6 = android.os.Build.VERSION.RELEASE     // Catch:{ all -> 0x004d }
            java.lang.String r11 = "RELEASE"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r11)     // Catch:{ all -> 0x004d }
            java.lang.String r6 = r4.removeForwardSlashesIn(r6)     // Catch:{ all -> 0x004d }
            kotlin.Pair r11 = new kotlin.Pair     // Catch:{ all -> 0x004d }
            r11.<init>(r15, r6)     // Catch:{ all -> 0x004d }
            java.lang.String r15 = "X-Crashlytics-API-Client-Version"
            com.google.firebase.sessions.ApplicationInfo r6 = r4.appInfo     // Catch:{ all -> 0x004d }
            java.lang.String r6 = r6.getSessionSdkVersion()     // Catch:{ all -> 0x004d }
            kotlin.Pair r12 = new kotlin.Pair     // Catch:{ all -> 0x004d }
            r12.<init>(r15, r6)     // Catch:{ all -> 0x004d }
            kotlin.Pair[] r15 = new kotlin.Pair[]{r9, r8, r10, r11, r12}     // Catch:{ all -> 0x004d }
            java.util.Map r15 = kotlin.collections.HISPj7KHQ7.SJowARcXwM(r15)     // Catch:{ all -> 0x004d }
            java.lang.String r6 = "Fetching settings from server."
            android.util.Log.d(r5, r6)     // Catch:{ all -> 0x004d }
            com.google.firebase.sessions.settings.CrashlyticsSettingsFetcher r5 = r4.configsFetcher     // Catch:{ all -> 0x004d }
            com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1 r6 = new com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1     // Catch:{ all -> 0x004d }
            r6.<init>(r4, r7)     // Catch:{ all -> 0x004d }
            com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2 r4 = new com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2     // Catch:{ all -> 0x004d }
            r4.<init>(r7)     // Catch:{ all -> 0x004d }
            r0.L$0 = r2     // Catch:{ all -> 0x004d }
            r0.L$1 = r7     // Catch:{ all -> 0x004d }
            r0.label = r3     // Catch:{ all -> 0x004d }
            java.lang.Object r15 = r5.doConfigFetch(r15, r6, r4, r0)     // Catch:{ all -> 0x004d }
            if (r15 != r1) goto L_0x0149
            return r1
        L_0x0149:
            r0 = r2
        L_0x014a:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0035 }
            r0.OyIbF7L6XB(r7)
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            return r15
        L_0x0152:
            r0.OyIbF7L6XB(r7)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.RemoteSettings.updateSettings(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
