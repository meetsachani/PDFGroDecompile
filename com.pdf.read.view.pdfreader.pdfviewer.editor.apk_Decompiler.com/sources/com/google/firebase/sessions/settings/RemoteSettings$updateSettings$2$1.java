package com.google.firebase.sessions.settings;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@C8241eyd3OXAZgV(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", l = {125, 128, 131, 133, 134, 136}, m = "invokeSuspend")
public final class RemoteSettings$updateSettings$2$1 extends SuspendLambda implements Function2<JSONObject, C9872eyd3OXAZgV<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ RemoteSettings this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RemoteSettings$updateSettings$2$1(RemoteSettings remoteSettings, C9872eyd3OXAZgV<? super RemoteSettings$updateSettings$2$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = remoteSettings;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(this.this$0, eyd3oxazgv);
        remoteSettings$updateSettings$2$1.L$0 = obj;
        return remoteSettings$updateSettings$2$1;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00f4, code lost:
        if (((java.lang.Integer) r8.element) == null) goto L_0x0110;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00f6, code lost:
        r12.L$0 = r1;
        r12.L$1 = r0;
        r12.L$2 = null;
        r12.label = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x010d, code lost:
        if (r12.this$0.getSettingsCache().updateSessionRestartTimeout((java.lang.Integer) r8.element, r12) != r4) goto L_0x0110;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x010f, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0114, code lost:
        if (((java.lang.Double) r1.element) == null) goto L_0x0130;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0116, code lost:
        r12.L$0 = r0;
        r12.L$1 = null;
        r12.L$2 = null;
        r12.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x012d, code lost:
        if (r12.this$0.getSettingsCache().updateSamplingRate((java.lang.Double) r1.element, r12) != r4) goto L_0x0130;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x012f, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0134, code lost:
        if (((java.lang.Integer) r0.element) == null) goto L_0x0153;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0136, code lost:
        r12.L$0 = null;
        r12.L$1 = null;
        r12.L$2 = null;
        r12.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x014d, code lost:
        if (r12.this$0.getSettingsCache().updateSessionCacheDuration((java.lang.Integer) r0.element, r12) != r4) goto L_0x0150;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x014f, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0150, code lost:
        r13 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0153, code lost:
        r13 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0154, code lost:
        if (r13 != null) goto L_0x0174;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0156, code lost:
        r13 = r12.this$0.getSettingsCache();
        r0 = new java.lang.Integer(com.inmobi.commons.core.configs.AdConfig.DEFAULT_CONTEXTUAL_DATA_EXPIRY_TIME);
        r12.L$0 = null;
        r12.L$1 = null;
        r12.L$2 = null;
        r12.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0171, code lost:
        if (r13.updateSessionCacheDuration(r0, r12) != r4) goto L_0x0174;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0173, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0174, code lost:
        r13 = r12.this$0.getSettingsCache();
        r2 = new java.lang.Long(java.lang.System.currentTimeMillis());
        r12.L$0 = null;
        r12.L$1 = null;
        r12.L$2 = null;
        r12.label = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0190, code lost:
        if (r13.updateSessionCacheUpdatedTime(r2, r12) != r4) goto L_0x0193;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0192, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0195, code lost:
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ee  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.String r0 = "cache_duration"
            java.lang.String r1 = "session_timeout_seconds"
            java.lang.String r2 = "sampling_rate"
            java.lang.String r3 = "sessions_enabled"
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r12.label
            r6 = 0
            switch(r5) {
                case 0: goto L_0x004e;
                case 1: goto L_0x003d;
                case 2: goto L_0x0030;
                case 3: goto L_0x0027;
                case 4: goto L_0x0022;
                case 5: goto L_0x001d;
                case 6: goto L_0x0018;
                default: goto L_0x0010;
            }
        L_0x0010:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0018:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0193
        L_0x001d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0174
        L_0x0022:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0150
        L_0x0027:
            java.lang.Object r0 = r12.L$0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref$ObjectRef) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0130
        L_0x0030:
            java.lang.Object r0 = r12.L$1
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref$ObjectRef) r0
            java.lang.Object r1 = r12.L$0
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0110
        L_0x003d:
            java.lang.Object r0 = r12.L$2
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref$ObjectRef) r0
            java.lang.Object r1 = r12.L$1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
            java.lang.Object r2 = r12.L$0
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x00eb
        L_0x004e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            java.lang.Object r13 = r12.L$0
            org.json.JSONObject r13 = (org.json.JSONObject) r13
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Fetched settings: "
            r5.<init>(r7)
            r5.append(r13)
            java.lang.String r5 = r5.toString()
            java.lang.String r7 = "SessionConfigFetcher"
            android.util.Log.d(r7, r5)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
            r8.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            java.lang.String r10 = "app_quality"
            boolean r11 = r13.has(r10)
            if (r11 == 0) goto L_0x00cf
            java.lang.Object r13 = r13.get(r10)
            java.lang.String r10 = "null cannot be cast to non-null type org.json.JSONObject"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r13, r10)
            org.json.JSONObject r13 = (org.json.JSONObject) r13
            boolean r10 = r13.has(r3)     // Catch:{ JSONException -> 0x0097 }
            if (r10 == 0) goto L_0x009a
            java.lang.Object r3 = r13.get(r3)     // Catch:{ JSONException -> 0x0097 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ JSONException -> 0x0097 }
            goto L_0x009b
        L_0x0097:
            r13 = move-exception
            r3 = r6
            goto L_0x00c9
        L_0x009a:
            r3 = r6
        L_0x009b:
            boolean r10 = r13.has(r2)     // Catch:{ JSONException -> 0x00aa }
            if (r10 == 0) goto L_0x00ac
            java.lang.Object r2 = r13.get(r2)     // Catch:{ JSONException -> 0x00aa }
            java.lang.Double r2 = (java.lang.Double) r2     // Catch:{ JSONException -> 0x00aa }
            r5.element = r2     // Catch:{ JSONException -> 0x00aa }
            goto L_0x00ac
        L_0x00aa:
            r13 = move-exception
            goto L_0x00c9
        L_0x00ac:
            boolean r2 = r13.has(r1)     // Catch:{ JSONException -> 0x00aa }
            if (r2 == 0) goto L_0x00ba
            java.lang.Object r1 = r13.get(r1)     // Catch:{ JSONException -> 0x00aa }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ JSONException -> 0x00aa }
            r8.element = r1     // Catch:{ JSONException -> 0x00aa }
        L_0x00ba:
            boolean r1 = r13.has(r0)     // Catch:{ JSONException -> 0x00aa }
            if (r1 == 0) goto L_0x00d0
            java.lang.Object r13 = r13.get(r0)     // Catch:{ JSONException -> 0x00aa }
            java.lang.Integer r13 = (java.lang.Integer) r13     // Catch:{ JSONException -> 0x00aa }
            r9.element = r13     // Catch:{ JSONException -> 0x00aa }
            goto L_0x00d0
        L_0x00c9:
            java.lang.String r0 = "Error parsing the configs remotely fetched: "
            android.util.Log.e(r7, r0, r13)
            goto L_0x00d0
        L_0x00cf:
            r3 = r6
        L_0x00d0:
            if (r3 == 0) goto L_0x00ee
            com.google.firebase.sessions.settings.RemoteSettings r13 = r12.this$0
            com.google.firebase.sessions.settings.SettingsCache r13 = r13.getSettingsCache()
            r12.L$0 = r5
            r12.L$1 = r8
            r12.L$2 = r9
            r0 = 1
            r12.label = r0
            java.lang.Object r13 = r13.updateSettingsEnabled(r3, r12)
            if (r13 != r4) goto L_0x00e8
            return r4
        L_0x00e8:
            r2 = r5
            r1 = r8
            r0 = r9
        L_0x00eb:
            r8 = r1
            r1 = r2
            goto L_0x00f0
        L_0x00ee:
            r1 = r5
            r0 = r9
        L_0x00f0:
            T r13 = r8.element
            java.lang.Integer r13 = (java.lang.Integer) r13
            if (r13 == 0) goto L_0x0110
            com.google.firebase.sessions.settings.RemoteSettings r13 = r12.this$0
            com.google.firebase.sessions.settings.SettingsCache r13 = r13.getSettingsCache()
            T r2 = r8.element
            java.lang.Integer r2 = (java.lang.Integer) r2
            r12.L$0 = r1
            r12.L$1 = r0
            r12.L$2 = r6
            r3 = 2
            r12.label = r3
            java.lang.Object r13 = r13.updateSessionRestartTimeout(r2, r12)
            if (r13 != r4) goto L_0x0110
            return r4
        L_0x0110:
            T r13 = r1.element
            java.lang.Double r13 = (java.lang.Double) r13
            if (r13 == 0) goto L_0x0130
            com.google.firebase.sessions.settings.RemoteSettings r13 = r12.this$0
            com.google.firebase.sessions.settings.SettingsCache r13 = r13.getSettingsCache()
            T r1 = r1.element
            java.lang.Double r1 = (java.lang.Double) r1
            r12.L$0 = r0
            r12.L$1 = r6
            r12.L$2 = r6
            r2 = 3
            r12.label = r2
            java.lang.Object r13 = r13.updateSamplingRate(r1, r12)
            if (r13 != r4) goto L_0x0130
            return r4
        L_0x0130:
            T r13 = r0.element
            java.lang.Integer r13 = (java.lang.Integer) r13
            if (r13 == 0) goto L_0x0153
            com.google.firebase.sessions.settings.RemoteSettings r13 = r12.this$0
            com.google.firebase.sessions.settings.SettingsCache r13 = r13.getSettingsCache()
            T r0 = r0.element
            java.lang.Integer r0 = (java.lang.Integer) r0
            r12.L$0 = r6
            r12.L$1 = r6
            r12.L$2 = r6
            r1 = 4
            r12.label = r1
            java.lang.Object r13 = r13.updateSessionCacheDuration(r0, r12)
            if (r13 != r4) goto L_0x0150
            return r4
        L_0x0150:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            goto L_0x0154
        L_0x0153:
            r13 = r6
        L_0x0154:
            if (r13 != 0) goto L_0x0174
            com.google.firebase.sessions.settings.RemoteSettings r13 = r12.this$0
            com.google.firebase.sessions.settings.SettingsCache r13 = r13.getSettingsCache()
            java.lang.Integer r0 = new java.lang.Integer
            r1 = 86400(0x15180, float:1.21072E-40)
            r0.<init>(r1)
            r12.L$0 = r6
            r12.L$1 = r6
            r12.L$2 = r6
            r1 = 5
            r12.label = r1
            java.lang.Object r13 = r13.updateSessionCacheDuration(r0, r12)
            if (r13 != r4) goto L_0x0174
            return r4
        L_0x0174:
            com.google.firebase.sessions.settings.RemoteSettings r13 = r12.this$0
            com.google.firebase.sessions.settings.SettingsCache r13 = r13.getSettingsCache()
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r0)
            r12.L$0 = r6
            r12.L$1 = r6
            r12.L$2 = r6
            r0 = 6
            r12.label = r0
            java.lang.Object r13 = r13.updateSessionCacheUpdatedTime(r2, r12)
            if (r13 != r4) goto L_0x0193
            return r4
        L_0x0193:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull JSONObject jSONObject, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((RemoteSettings$updateSettings$2$1) create(jSONObject, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
