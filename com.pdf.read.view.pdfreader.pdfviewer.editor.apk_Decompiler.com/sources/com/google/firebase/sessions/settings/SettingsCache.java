package com.google.firebase.sessions.settings;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import oOOO0O0O.o000o0OO.C1625cWbN6pumKk;
import oOOO0O0O.o000o0oo.C1643DxDJysLV5r;
import oOOO0O0O.o000o0oo.C1646Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SettingsCache {
    /* access modifiers changed from: private */
    @NotNull
    public static final C1646Wja3o2vx62 CACHE_DURATION_SECONDS = new C1646Wja3o2vx62("firebase_sessions_cache_duration");
    /* access modifiers changed from: private */
    @NotNull
    public static final C1646Wja3o2vx62 CACHE_UPDATED_TIME = new C1646Wja3o2vx62("firebase_sessions_cache_updated_time");
    @NotNull
    private static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final C1646Wja3o2vx62 RESTART_TIMEOUT_SECONDS = new C1646Wja3o2vx62("firebase_sessions_restart_timeout");
    /* access modifiers changed from: private */
    @NotNull
    public static final C1646Wja3o2vx62 SAMPLING_RATE = new C1646Wja3o2vx62(LocalOverrideSettings.SAMPLING_RATE);
    /* access modifiers changed from: private */
    @NotNull
    public static final C1646Wja3o2vx62 SESSIONS_ENABLED = new C1646Wja3o2vx62(LocalOverrideSettings.SESSIONS_ENABLED);
    @NotNull
    @Deprecated
    public static final String TAG = "SettingsCache";
    /* access modifiers changed from: private */
    @NotNull
    public final C1625cWbN6pumKk dataStore;
    private SessionConfigs sessionConfigs;

    @C8241eyd3OXAZgV(c = "com.google.firebase.sessions.settings.SettingsCache$1", f = "SettingsCache.kt", l = {46}, m = "invokeSuspend")
    /* renamed from: com.google.firebase.sessions.settings.SettingsCache$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        Object L$0;
        int label;
        final /* synthetic */ SettingsCache this$0;

        {
            this.this$0 = r1;
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(this.this$0, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            SettingsCache settingsCache;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                SettingsCache settingsCache2 = this.this$0;
                C8507R7N8DF4OVS data = settingsCache2.dataStore.getData();
                this.L$0 = settingsCache2;
                this.label = 1;
                Object OooO0O0 = BsUTWEAMAI.OooO0O0(data, this);
                if (OooO0O0 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                settingsCache = settingsCache2;
                obj = OooO0O0;
            } else if (i == 1) {
                settingsCache = (SettingsCache) this.L$0;
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            settingsCache.updateSessionConfigs(new androidx.datastore.preferences.core.HISPj7KHQ7(kotlin.collections.HISPj7KHQ7.OooO0o(((C1643DxDJysLV5r) obj).HISPj7KHQ7()), true));
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final C1646Wja3o2vx62 getCACHE_DURATION_SECONDS() {
            return SettingsCache.CACHE_DURATION_SECONDS;
        }

        @NotNull
        public final C1646Wja3o2vx62 getCACHE_UPDATED_TIME() {
            return SettingsCache.CACHE_UPDATED_TIME;
        }

        @NotNull
        public final C1646Wja3o2vx62 getRESTART_TIMEOUT_SECONDS() {
            return SettingsCache.RESTART_TIMEOUT_SECONDS;
        }

        @NotNull
        public final C1646Wja3o2vx62 getSAMPLING_RATE() {
            return SettingsCache.SAMPLING_RATE;
        }

        @NotNull
        public final C1646Wja3o2vx62 getSESSIONS_ENABLED() {
            return SettingsCache.SESSIONS_ENABLED;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public SettingsCache(@NotNull C1625cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "dataStore");
        this.dataStore = cwbn6pumkk;
        Object unused = HISPj7KHQ7.OyIbF7L6XB(EmptyCoroutineContext.INSTANCE, new AnonymousClass1(this, (C9872eyd3OXAZgV<? super AnonymousClass1>) null));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T> java.lang.Object updateConfigValue(oOOO0O0O.o000o0oo.C1646Wja3o2vx62 r6, T r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$1 r0 = (com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$1 r0 = new com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$1
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ IOException -> 0x0027 }
            goto L_0x0058
        L_0x0027:
            r6 = move-exception
            goto L_0x0045
        L_0x0029:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0031:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            oOOO0O0O.o000o0OO.cWbN6pumKk r8 = r5.dataStore     // Catch:{ IOException -> 0x0027 }
            com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2 r2 = new com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2     // Catch:{ IOException -> 0x0027 }
            r4 = 0
            r2.<init>(r7, r6, r5, r4)     // Catch:{ IOException -> 0x0027 }
            r0.label = r3     // Catch:{ IOException -> 0x0027 }
            java.lang.Object r6 = androidx.datastore.preferences.core.eyd3OXAZgV.Wja3o2vx62(r8, r2, r0)     // Catch:{ IOException -> 0x0027 }
            if (r6 != r1) goto L_0x0058
            return r1
        L_0x0045:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Failed to update cache config value: "
            r7.<init>(r8)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "SettingsCache"
            android.util.Log.w(r7, r6)
        L_0x0058:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.SettingsCache.updateConfigValue(oOOO0O0O.o000o0oo.Wja3o2vx62, java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void updateSessionConfigs(C1643DxDJysLV5r dxDJysLV5r) {
        this.sessionConfigs = new SessionConfigs((Boolean) dxDJysLV5r.Wja3o2vx62(SESSIONS_ENABLED), (Double) dxDJysLV5r.Wja3o2vx62(SAMPLING_RATE), (Integer) dxDJysLV5r.Wja3o2vx62(RESTART_TIMEOUT_SECONDS), (Integer) dxDJysLV5r.Wja3o2vx62(CACHE_DURATION_SECONDS), (Long) dxDJysLV5r.Wja3o2vx62(CACHE_UPDATED_TIME));
    }

    public final boolean hasCacheExpired$com_google_firebase_firebase_sessions() {
        SessionConfigs sessionConfigs2 = this.sessionConfigs;
        if (sessionConfigs2 != null) {
            Long cacheUpdatedTime = sessionConfigs2.getCacheUpdatedTime();
            SessionConfigs sessionConfigs3 = this.sessionConfigs;
            if (sessionConfigs3 != null) {
                Integer cacheDuration = sessionConfigs3.getCacheDuration();
                return cacheUpdatedTime == null || cacheDuration == null || (System.currentTimeMillis() - cacheUpdatedTime.longValue()) / ((long) 1000) >= ((long) cacheDuration.intValue());
            }
            C8255OooO0o0.Ooooo00("sessionConfigs");
            throw null;
        }
        C8255OooO0o0.Ooooo00("sessionConfigs");
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object removeConfigs$com_google_firebase_firebase_sessions(@org.jetbrains.annotations.NotNull oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.google.firebase.sessions.settings.SettingsCache$removeConfigs$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.google.firebase.sessions.settings.SettingsCache$removeConfigs$1 r0 = (com.google.firebase.sessions.settings.SettingsCache$removeConfigs$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.google.firebase.sessions.settings.SettingsCache$removeConfigs$1 r0 = new com.google.firebase.sessions.settings.SettingsCache$removeConfigs$1
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ IOException -> 0x0027 }
            goto L_0x0058
        L_0x0027:
            r6 = move-exception
            goto L_0x0045
        L_0x0029:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0031:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            oOOO0O0O.o000o0OO.cWbN6pumKk r6 = r5.dataStore     // Catch:{ IOException -> 0x0027 }
            com.google.firebase.sessions.settings.SettingsCache$removeConfigs$2 r2 = new com.google.firebase.sessions.settings.SettingsCache$removeConfigs$2     // Catch:{ IOException -> 0x0027 }
            r4 = 0
            r2.<init>(r5, r4)     // Catch:{ IOException -> 0x0027 }
            r0.label = r3     // Catch:{ IOException -> 0x0027 }
            java.lang.Object r6 = androidx.datastore.preferences.core.eyd3OXAZgV.Wja3o2vx62(r6, r2, r0)     // Catch:{ IOException -> 0x0027 }
            if (r6 != r1) goto L_0x0058
            return r1
        L_0x0045:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to remove config values: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "SettingsCache"
            android.util.Log.w(r0, r6)
        L_0x0058:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.SettingsCache.removeConfigs$com_google_firebase_firebase_sessions(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    @Nullable
    public final Integer sessionRestartTimeout() {
        SessionConfigs sessionConfigs2 = this.sessionConfigs;
        if (sessionConfigs2 != null) {
            return sessionConfigs2.getSessionRestartTimeout();
        }
        C8255OooO0o0.Ooooo00("sessionConfigs");
        throw null;
    }

    @Nullable
    public final Double sessionSamplingRate() {
        SessionConfigs sessionConfigs2 = this.sessionConfigs;
        if (sessionConfigs2 != null) {
            return sessionConfigs2.getSessionSamplingRate();
        }
        C8255OooO0o0.Ooooo00("sessionConfigs");
        throw null;
    }

    @Nullable
    public final Boolean sessionsEnabled() {
        SessionConfigs sessionConfigs2 = this.sessionConfigs;
        if (sessionConfigs2 != null) {
            return sessionConfigs2.getSessionEnabled();
        }
        C8255OooO0o0.Ooooo00("sessionConfigs");
        throw null;
    }

    @Nullable
    public final Object updateSamplingRate(@Nullable Double d, @NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        Object updateConfigValue = updateConfigValue(SAMPLING_RATE, d, eyd3oxazgv);
        return updateConfigValue == CoroutineSingletons.COROUTINE_SUSPENDED ? updateConfigValue : Unit.INSTANCE;
    }

    @Nullable
    public final Object updateSessionCacheDuration(@Nullable Integer num, @NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        Object updateConfigValue = updateConfigValue(CACHE_DURATION_SECONDS, num, eyd3oxazgv);
        return updateConfigValue == CoroutineSingletons.COROUTINE_SUSPENDED ? updateConfigValue : Unit.INSTANCE;
    }

    @Nullable
    public final Object updateSessionCacheUpdatedTime(@Nullable Long l, @NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        Object updateConfigValue = updateConfigValue(CACHE_UPDATED_TIME, l, eyd3oxazgv);
        return updateConfigValue == CoroutineSingletons.COROUTINE_SUSPENDED ? updateConfigValue : Unit.INSTANCE;
    }

    @Nullable
    public final Object updateSessionRestartTimeout(@Nullable Integer num, @NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        Object updateConfigValue = updateConfigValue(RESTART_TIMEOUT_SECONDS, num, eyd3oxazgv);
        return updateConfigValue == CoroutineSingletons.COROUTINE_SUSPENDED ? updateConfigValue : Unit.INSTANCE;
    }

    @Nullable
    public final Object updateSettingsEnabled(@Nullable Boolean bool, @NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        Object updateConfigValue = updateConfigValue(SESSIONS_ENABLED, bool, eyd3oxazgv);
        return updateConfigValue == CoroutineSingletons.COROUTINE_SUSPENDED ? updateConfigValue : Unit.INSTANCE;
    }
}
