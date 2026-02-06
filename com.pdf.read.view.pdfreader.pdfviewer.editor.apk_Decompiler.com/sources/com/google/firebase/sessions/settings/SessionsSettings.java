package com.google.firebase.sessions.settings;

import android.content.Context;
import androidx.datastore.preferences.HISPj7KHQ7;
import com.google.firebase.Firebase;
import com.google.firebase.FirebaseKt;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.ApplicationInfo;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import com.google.firebase.sessions.SessionDataStoreConfigs;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.reflect.KProperty;
import kotlin.time.DurationUnit;
import oOOO0O0O.o000o0OO.C1625cWbN6pumKk;
import oOOO0O0O.o000o0Oo.C1627HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOOO.C8278Wja3o2vx62;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public final class SessionsSettings {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "SessionsSettings";
    /* access modifiers changed from: private */
    @NotNull
    public static final C8278Wja3o2vx62 dataStore$delegate = HISPj7KHQ7.HISPj7KHQ7(SessionDataStoreConfigs.INSTANCE.getSETTINGS_CONFIG_NAME(), new C1627HISPj7KHQ7(SessionsSettings$Companion$dataStore$2.INSTANCE));
    @NotNull
    private final SettingsProvider localOverrideSettings;
    @NotNull
    private final SettingsProvider remoteSettings;

    public static final class Companion {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;

        static {
            PropertyReference2Impl propertyReference2Impl = new PropertyReference2Impl(Companion.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
            C8256OooO0oO.OooO00o(propertyReference2Impl);
            $$delegatedProperties = new KProperty[]{propertyReference2Impl};
        }

        private Companion() {
        }

        /* access modifiers changed from: private */
        public final C1625cWbN6pumKk getDataStore(Context context) {
            return (C1625cWbN6pumKk) SessionsSettings.dataStore$delegate.getValue(context, $$delegatedProperties[0]);
        }

        @NotNull
        public final SessionsSettings getInstance() {
            return ((FirebaseSessionsComponent) FirebaseKt.getApp(Firebase.INSTANCE).get(FirebaseSessionsComponent.class)).getSessionsSettings();
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public SessionsSettings(@NotNull SettingsProvider settingsProvider, @NotNull SettingsProvider settingsProvider2) {
        C8255OooO0o0.OooOOO0(settingsProvider, "localOverrideSettings");
        C8255OooO0o0.OooOOO0(settingsProvider2, "remoteSettings");
        this.localOverrideSettings = settingsProvider;
        this.remoteSettings = settingsProvider2;
    }

    private final boolean isValidSamplingRate(double d) {
        return 0.0d <= d && d <= 1.0d;
    }

    /* renamed from: isValidSessionRestartTimeout-LRDsOJo  reason: not valid java name */
    private final boolean m252isValidSessionRestartTimeoutLRDsOJo(long j) {
        int i = C8326HISPj7KHQ7.o0000OO0;
        return j > 0 && (C8326HISPj7KHQ7.SJowARcXwM(j) ^ true);
    }

    public final double getSamplingRate() {
        Double samplingRate = this.localOverrideSettings.getSamplingRate();
        if (samplingRate != null) {
            double doubleValue = samplingRate.doubleValue();
            if (isValidSamplingRate(doubleValue)) {
                return doubleValue;
            }
        }
        Double samplingRate2 = this.remoteSettings.getSamplingRate();
        if (samplingRate2 == null) {
            return 1.0d;
        }
        double doubleValue2 = samplingRate2.doubleValue();
        if (isValidSamplingRate(doubleValue2)) {
            return doubleValue2;
        }
        return 1.0d;
    }

    /* renamed from: getSessionRestartTimeout-UwyO8pc  reason: not valid java name */
    public final long m253getSessionRestartTimeoutUwyO8pc() {
        C8326HISPj7KHQ7 r0 = this.localOverrideSettings.m254getSessionRestartTimeoutFghU774();
        if (r0 != null) {
            long OooO0OO = r0.OooO0OO();
            if (m252isValidSessionRestartTimeoutLRDsOJo(OooO0OO)) {
                return OooO0OO;
            }
        }
        C8326HISPj7KHQ7 r02 = this.remoteSettings.m254getSessionRestartTimeoutFghU774();
        if (r02 != null) {
            long OooO0OO2 = r02.OooO0OO();
            if (m252isValidSessionRestartTimeoutLRDsOJo(OooO0OO2)) {
                return OooO0OO2;
            }
        }
        int i = C8326HISPj7KHQ7.o0000OO0;
        return C8328eyd3OXAZgV.cWbN6pumKk(30, DurationUnit.MINUTES);
    }

    public final boolean getSessionsEnabled() {
        Boolean sessionEnabled = this.localOverrideSettings.getSessionEnabled();
        if (sessionEnabled != null) {
            return sessionEnabled.booleanValue();
        }
        Boolean sessionEnabled2 = this.remoteSettings.getSessionEnabled();
        if (sessionEnabled2 != null) {
            return sessionEnabled2.booleanValue();
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0058 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object updateSettings(@org.jetbrains.annotations.NotNull oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1 r0 = (com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1 r0 = new com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0059
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0032:
            java.lang.Object r2 = r0.L$0
            com.google.firebase.sessions.settings.SessionsSettings r2 = (com.google.firebase.sessions.settings.SessionsSettings) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x004b
        L_0x003a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            com.google.firebase.sessions.settings.SettingsProvider r6 = r5.localOverrideSettings
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.updateSettings(r0)
            if (r6 != r1) goto L_0x004a
            return r1
        L_0x004a:
            r2 = r5
        L_0x004b:
            com.google.firebase.sessions.settings.SettingsProvider r6 = r2.remoteSettings
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r6.updateSettings(r0)
            if (r6 != r1) goto L_0x0059
            return r1
        L_0x0059:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.SessionsSettings.updateSettings(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    private SessionsSettings(Context context, C9869SJowARcXwM sJowARcXwM, C9869SJowARcXwM sJowARcXwM2, FirebaseInstallationsApi firebaseInstallationsApi, ApplicationInfo applicationInfo) {
        this(new LocalOverrideSettings(context), new RemoteSettings(sJowARcXwM2, firebaseInstallationsApi, applicationInfo, new RemoteSettingsFetcher(applicationInfo, sJowARcXwM, (String) null, 4, (C8263OyIbF7L6XB) null), Companion.getDataStore(context)));
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SessionsSettings(@org.jetbrains.annotations.NotNull com.google.firebase.FirebaseApp r8, @org.jetbrains.annotations.NotNull @com.google.firebase.annotations.concurrent.Blocking oOOO0O0O.oOo00OoO.C9869SJowARcXwM r9, @org.jetbrains.annotations.NotNull @com.google.firebase.annotations.concurrent.Background oOOO0O0O.oOo00OoO.C9869SJowARcXwM r10, @org.jetbrains.annotations.NotNull com.google.firebase.installations.FirebaseInstallationsApi r11) {
        /*
            r7 = this;
            java.lang.String r0 = "firebaseApp"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            java.lang.String r0 = "blockingDispatcher"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.lang.String r0 = "backgroundDispatcher"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.lang.String r0 = "firebaseInstallationsApi"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            android.content.Context r2 = r8.getApplicationContext()
            java.lang.String r0 = "firebaseApp.applicationContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r0)
            com.google.firebase.sessions.SessionEvents r0 = com.google.firebase.sessions.SessionEvents.INSTANCE
            com.google.firebase.sessions.ApplicationInfo r6 = r0.getApplicationInfo(r8)
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.SessionsSettings.<init>(com.google.firebase.FirebaseApp, oOOO0O0O.oOo00OoO.SJowARcXwM, oOOO0O0O.oOo00OoO.SJowARcXwM, com.google.firebase.installations.FirebaseInstallationsApi):void");
    }
}
