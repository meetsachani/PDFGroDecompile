package com.moloco.sdk.internal.services.init;

import com.moloco.sdk.C4988OooooOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;

public final class SJowARcXwM {
    public C4988OooooOO DxDJysLV5r;
    public final eyd3OXAZgV HISPj7KHQ7;
    public final DxDJysLV5r Wja3o2vx62;
    public final C8365OooOo0 eyd3OXAZgV;

    public SJowARcXwM(eyd3OXAZgV eyd3oxazgv, DxDJysLV5r dxDJysLV5r, C8577R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "initApi");
        this.HISPj7KHQ7 = eyd3oxazgv;
        this.Wja3o2vx62 = dxDJysLV5r;
        this.eyd3OXAZgV = r7n8df4ovs;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(java.lang.String r7, com.moloco.sdk.publisher.MediationInfo r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.moloco.sdk.internal.services.init.l$d
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.moloco.sdk.internal.services.init.l$d r0 = (com.moloco.sdk.internal.services.init.l$d) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.d = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.internal.services.init.l$d r0 = new com.moloco.sdk.internal.services.init.l$d
            r0.<init>(r6, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f6401b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r7 = r0.a
            com.moloco.sdk.acm.SJowARcXwM r7 = (com.moloco.sdk.acm.SJowARcXwM) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0050
        L_0x002b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            com.moloco.sdk.acm.HISPj7KHQ7 r9 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.internal.client_metrics_data.d r9 = com.moloco.sdk.internal.client_metrics_data.d.SDKPerformInitAttempt
            java.lang.String r9 = r9.b()
            com.moloco.sdk.acm.SJowARcXwM r9 = com.moloco.sdk.acm.HISPj7KHQ7.OooO(r9)
            r0.a = r9
            r0.d = r3
            java.lang.Object r7 = r6.eyd3OXAZgV(r7, r8, r0)
            if (r7 != r1) goto L_0x004d
            return r1
        L_0x004d:
            r5 = r9
            r9 = r7
            r7 = r5
        L_0x0050:
            com.moloco.sdk.internal.services.init.Wja3o2vx62 r9 = (com.moloco.sdk.internal.services.init.Wja3o2vx62) r9
            com.moloco.sdk.internal.OooOOO0 r8 = r9.HISPj7KHQ7
            boolean r0 = r8 instanceof com.moloco.sdk.internal.OooOO0O
            java.lang.String r1 = "state"
            java.lang.String r2 = r9.Wja3o2vx62
            if (r0 == 0) goto L_0x0088
            com.moloco.sdk.acm.HISPj7KHQ7 r8 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r8 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r0 = com.moloco.sdk.internal.client_metrics_data.a.SDKPerformInitAttempt
            java.lang.String r0 = r0.b()
            r8.<init>(r0)
            com.moloco.sdk.internal.client_metrics_data.c r0 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r3 = r0.b()
            java.lang.String r4 = "failure"
            r8.BsUTWEAMAI(r3, r4)
            r8.BsUTWEAMAI(r1, r2)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r8)
            java.lang.String r8 = r0.b()
            r7.R7N8DF4OVS(r8, r4)
            r7.R7N8DF4OVS(r1, r2)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r7)
            goto L_0x00b7
        L_0x0088:
            boolean r8 = r8 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r8 == 0) goto L_0x00b7
            com.moloco.sdk.acm.HISPj7KHQ7 r8 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r8 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r0 = com.moloco.sdk.internal.client_metrics_data.a.SDKPerformInitAttempt
            java.lang.String r0 = r0.b()
            r8.<init>(r0)
            com.moloco.sdk.internal.client_metrics_data.c r0 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r3 = r0.b()
            java.lang.String r4 = "success"
            r8.BsUTWEAMAI(r3, r4)
            r8.BsUTWEAMAI(r1, r2)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r8)
            java.lang.String r8 = r0.b()
            r7.R7N8DF4OVS(r8, r4)
            r7.R7N8DF4OVS(r1, r2)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r7)
        L_0x00b7:
            com.moloco.sdk.internal.OooOOO0 r7 = r9.HISPj7KHQ7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.init.SJowARcXwM.HISPj7KHQ7(java.lang.String, com.moloco.sdk.publisher.MediationInfo, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0199  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x019d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x019e  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x02f0  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x02f3  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0347  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0366  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(java.lang.String r30, com.moloco.sdk.publisher.MediationInfo r31, boolean r32, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r33) {
        /*
            r29 = this;
            r0 = r33
            boolean r1 = r0 instanceof com.moloco.sdk.internal.services.init.l$c
            if (r1 == 0) goto L_0x0017
            r1 = r0
            com.moloco.sdk.internal.services.init.l$c r1 = (com.moloco.sdk.internal.services.init.l$c) r1
            int r2 = r1.l
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.l = r2
            r2 = r29
            goto L_0x001e
        L_0x0017:
            com.moloco.sdk.internal.services.init.l$c r1 = new com.moloco.sdk.internal.services.init.l$c
            r2 = r29
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.j
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r1.l
            java.lang.String r6 = "async"
            r7 = 5
            r8 = 4
            r9 = 2
            r10 = 3
            r11 = 1
            java.lang.String r12 = "result"
            if (r4 == 0) goto L_0x00be
            if (r4 == r11) goto L_0x0094
            if (r4 == r9) goto L_0x007c
            if (r4 == r10) goto L_0x006f
            if (r4 == r8) goto L_0x0066
            if (r4 != r7) goto L_0x005e
            int r4 = r1.h
            int r13 = r1.g
            boolean r14 = r1.f
            java.lang.Object r15 = r1.d
            kotlin.jvm.internal.Ref$ObjectRef r15 = (kotlin.jvm.internal.Ref$ObjectRef) r15
            java.lang.Object r7 = r1.c
            com.moloco.sdk.publisher.MediationInfo r7 = (com.moloco.sdk.publisher.MediationInfo) r7
            java.lang.Object r8 = r1.f6400b
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r10 = r1.a
            com.moloco.sdk.internal.services.init.SJowARcXwM r10 = (com.moloco.sdk.internal.services.init.SJowARcXwM) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r5 = r1
            r1 = r7
            r0 = r8
            r9 = r10
            r7 = r11
            r8 = r13
            r13 = r15
            r2 = 5
            r17 = 3
            goto L_0x032d
        L_0x005e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0066:
            java.lang.Object r1 = r1.a
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x02ec
        L_0x006f:
            int r3 = r1.g
            boolean r4 = r1.f
            java.lang.Object r1 = r1.a
            com.moloco.sdk.OooooOO r1 = (com.moloco.sdk.C4988OooooOO) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x01a0
        L_0x007c:
            int r4 = r1.g
            boolean r7 = r1.f
            java.lang.Object r8 = r1.c
            com.moloco.sdk.internal.services.init.DxDJysLV5r r8 = (com.moloco.sdk.internal.services.init.DxDJysLV5r) r8
            java.lang.Object r9 = r1.f6400b
            com.moloco.sdk.internal.services.init.HISPj7KHQ7 r9 = (com.moloco.sdk.internal.services.init.HISPj7KHQ7) r9
            java.lang.Object r10 = r1.a
            com.moloco.sdk.OooooOO r10 = (com.moloco.sdk.C4988OooooOO) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r0 = r1
            r5 = r7
            r1 = r10
            goto L_0x0169
        L_0x0094:
            int r4 = r1.i
            int r7 = r1.h
            int r8 = r1.g
            boolean r10 = r1.f
            java.lang.Object r13 = r1.e
            kotlin.jvm.internal.Ref$ObjectRef r13 = (kotlin.jvm.internal.Ref$ObjectRef) r13
            java.lang.Object r14 = r1.d
            kotlin.jvm.internal.Ref$ObjectRef r14 = (kotlin.jvm.internal.Ref$ObjectRef) r14
            java.lang.Object r15 = r1.c
            com.moloco.sdk.publisher.MediationInfo r15 = (com.moloco.sdk.publisher.MediationInfo) r15
            java.lang.Object r9 = r1.f6400b
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r5 = r1.a
            com.moloco.sdk.internal.services.init.SJowARcXwM r5 = (com.moloco.sdk.internal.services.init.SJowARcXwM) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r27 = r10
            r10 = r5
            r5 = r27
            r28 = r15
            r15 = r14
            r14 = r28
            goto L_0x00f8
        L_0x00be:
            kotlin.jvm.internal.Ref$ObjectRef r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOO(r0)
            r4 = 0
            r13 = r0
            r5 = r1
            r9 = r2
            r7 = r4
            r8 = 3
            r0 = r30
            r1 = r31
            r4 = r32
        L_0x00ce:
            if (r7 >= r8) goto L_0x033a
            com.moloco.sdk.internal.services.init.eyd3OXAZgV r10 = r9.HISPj7KHQ7
            r5.a = r9
            r5.f6400b = r0
            r5.c = r1
            r5.d = r13
            r5.e = r13
            r5.f = r4
            r5.g = r8
            r5.h = r7
            r5.i = r7
            r5.l = r11
            java.lang.Object r10 = r10.HISPj7KHQ7(r0, r1, r5)
            if (r10 != r3) goto L_0x00ed
            return r3
        L_0x00ed:
            r14 = r1
            r1 = r5
            r15 = r13
            r5 = r4
            r4 = r7
            r27 = r9
            r9 = r0
            r0 = r10
            r10 = r27
        L_0x00f8:
            r13.element = r0
            T r0 = r15.element
            if (r0 == 0) goto L_0x0335
            com.moloco.sdk.internal.OooOOO0 r0 = (com.moloco.sdk.internal.OooOOO0) r0
            boolean r13 = r0 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r13 == 0) goto L_0x01d5
            com.moloco.sdk.internal.OooOO0o r0 = (com.moloco.sdk.internal.C6861OooOO0o) r0
            java.lang.Object r0 = r0.HISPj7KHQ7
            com.moloco.sdk.OooooOO r0 = (com.moloco.sdk.C4988OooooOO) r0
            com.moloco.sdk.internal.MolocoLogger r7 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r8 = "Init, successful in attempt(#"
            r11 = 41
            java.lang.String r20 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0Oo(r8, r4, r11)
            r21 = 0
            r22 = 0
            java.lang.String r19 = "InitService"
            r23 = 12
            r24 = 0
            r18 = r7
            com.moloco.sdk.internal.MolocoLogger.info$default(r18, r19, r20, r21, r22, r23, r24)
            com.moloco.sdk.internal.services.init.HISPj7KHQ7 r8 = new com.moloco.sdk.internal.services.init.HISPj7KHQ7
            java.lang.String r11 = r14.getName()
            r8.<init>(r9, r11)
            com.moloco.sdk.internal.services.init.DxDJysLV5r r9 = r10.Wja3o2vx62
            java.lang.String r19 = "InitService"
            java.lang.String r20 = "Clearing cache for old init response"
            com.moloco.sdk.internal.MolocoLogger.info$default(r18, r19, r20, r21, r22, r23, r24)
            r1.a = r0
            r1.f6400b = r8
            r1.c = r9
            r7 = 0
            r1.d = r7
            r1.e = r7
            r1.f = r5
            r1.g = r4
            r13 = 2
            r1.l = r13
            r9.getClass()
            com.moloco.sdk.internal.services.init.h$c r10 = new com.moloco.sdk.internal.services.init.h$c
            r10.<init>(r9, r8, r7)
            oOOO0O0O.oOo00OoO.SJowARcXwM r7 = r9.Wja3o2vx62
            java.lang.Object r7 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r7, r10, r1)
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r7 != r10) goto L_0x015a
            goto L_0x015c
        L_0x015a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
        L_0x015c:
            if (r7 != r3) goto L_0x015f
            return r3
        L_0x015f:
            r27 = r1
            r1 = r0
            r0 = r27
            r28 = r9
            r9 = r8
            r8 = r28
        L_0x0169:
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r13 = 0
            r14 = 0
            java.lang.String r11 = "InitService"
            java.lang.String r12 = "Updating cache to new init response"
            r15 = 12
            r16 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r10, r11, r12, r13, r14, r15, r16)
            r0.a = r1
            r7 = 0
            r0.f6400b = r7
            r0.c = r7
            r0.f = r5
            r0.g = r4
            r10 = 3
            r0.l = r10
            r8.getClass()
            com.moloco.sdk.internal.services.init.h$e r10 = new com.moloco.sdk.internal.services.init.h$e
            r10.<init>(r8, r9, r1, r7)
            oOOO0O0O.oOo00OoO.SJowARcXwM r7 = r8.Wja3o2vx62
            java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r7, r10, r0)
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r0 != r7) goto L_0x0199
            goto L_0x019b
        L_0x0199:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x019b:
            if (r0 != r3) goto L_0x019e
            return r3
        L_0x019e:
            r3 = r4
            r4 = r5
        L_0x01a0:
            com.moloco.sdk.acm.HISPj7KHQ7 r0 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r0 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r5 = com.moloco.sdk.internal.client_metrics_data.a.SDKFetchInitAttempt
            java.lang.String r5 = r5.b()
            r0.<init>(r5)
            com.moloco.sdk.internal.client_metrics_data.c r5 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r5 = r5.b()
            java.lang.String r7 = "success"
            r0.BsUTWEAMAI(r5, r7)
            com.moloco.sdk.internal.client_metrics_data.c r5 = com.moloco.sdk.internal.client_metrics_data.c.RetryAttempt
            java.lang.String r5 = r5.b()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r0.BsUTWEAMAI(r5, r3)
            java.lang.String r3 = java.lang.String.valueOf(r4)
            r0.BsUTWEAMAI(r6, r3)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r0)
            com.moloco.sdk.internal.OooOO0o r0 = new com.moloco.sdk.internal.OooOO0o
            r0.<init>(r1)
            return r0
        L_0x01d5:
            r17 = 3
            boolean r13 = r0 instanceof com.moloco.sdk.internal.OooOO0O
            if (r13 == 0) goto L_0x02fe
            com.moloco.sdk.internal.OooOO0O r0 = (com.moloco.sdk.internal.OooOO0O) r0
            java.lang.Object r0 = r0.HISPj7KHQ7
            r13 = r0
            com.moloco.sdk.internal.services.init.cWbN6pumKk r13 = (com.moloco.sdk.internal.services.init.cWbN6pumKk) r13
            boolean r11 = r13 instanceof com.moloco.sdk.internal.services.init.BsUTWEAMAI
            if (r11 == 0) goto L_0x01eb
            com.moloco.sdk.internal.services.init.BsUTWEAMAI r13 = (com.moloco.sdk.internal.services.init.BsUTWEAMAI) r13
            com.moloco.sdk.internal.services.init.b r11 = r13.HISPj7KHQ7
            goto L_0x01f7
        L_0x01eb:
            boolean r11 = r13 instanceof com.moloco.sdk.internal.services.init.R7N8DF4OVS
            if (r11 == 0) goto L_0x02f8
            com.moloco.sdk.internal.services.init.R7N8DF4OVS r13 = (com.moloco.sdk.internal.services.init.R7N8DF4OVS) r13
            int r11 = r13.HISPj7KHQ7
            java.lang.String r11 = java.lang.String.valueOf(r11)
        L_0x01f7:
            com.moloco.sdk.acm.HISPj7KHQ7 r13 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r13 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r19 = com.moloco.sdk.internal.client_metrics_data.a.SDKFetchInitAttempt
            java.lang.String r2 = r19.b()
            r13.<init>(r2)
            com.moloco.sdk.internal.client_metrics_data.c r2 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r2 = r2.b()
            r19 = r7
            java.lang.String r7 = "failure"
            r13.BsUTWEAMAI(r2, r7)
            com.moloco.sdk.internal.client_metrics_data.c r2 = com.moloco.sdk.internal.client_metrics_data.c.RetryAttempt
            java.lang.String r2 = r2.b()
            java.lang.String r7 = java.lang.String.valueOf(r4)
            r13.BsUTWEAMAI(r2, r7)
            com.moloco.sdk.internal.client_metrics_data.c r2 = com.moloco.sdk.internal.client_metrics_data.c.Reason
            java.lang.String r2 = r2.b()
            java.lang.String r7 = java.lang.String.valueOf(r11)
            r13.BsUTWEAMAI(r2, r7)
            java.lang.String r2 = java.lang.String.valueOf(r5)
            r13.BsUTWEAMAI(r6, r2)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r13)
            com.moloco.sdk.internal.MolocoLogger r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r13 = "Init attempt(#"
            r7.<init>(r13)
            r7.append(r4)
            java.lang.String r4 = ") failed with error: "
            r7.append(r4)
            r7.append(r11)
            java.lang.String r22 = r7.toString()
            r23 = 0
            r24 = 0
            java.lang.String r21 = "InitService"
            r25 = 12
            r26 = 0
            r20 = r2
            com.moloco.sdk.internal.MolocoLogger.info$default(r20, r21, r22, r23, r24, r25, r26)
            boolean r4 = r0 instanceof com.moloco.sdk.internal.services.init.R7N8DF4OVS
            if (r4 == 0) goto L_0x0300
            r4 = r0
            com.moloco.sdk.internal.services.init.R7N8DF4OVS r4 = (com.moloco.sdk.internal.services.init.R7N8DF4OVS) r4
            int r7 = r4.HISPj7KHQ7
            oOOO0O0O.oO0O0O.OooOOOO r11 = oOOO0O0O.oO0O0O.OooOOOO.TooManyRequests
            int r11 = r11.OooO0oo()
            if (r7 == r11) goto L_0x0300
            oOOO0O0O.oO0O0O.OooOOOO r11 = oOOO0O0O.oO0O0O.OooOOOO.RequestTimeout
            int r11 = r11.OooO0oo()
            if (r7 == r11) goto L_0x0300
            r11 = 400(0x190, float:5.6E-43)
            if (r7 < r11) goto L_0x0300
            r11 = 500(0x1f4, float:7.0E-43)
            if (r7 < r11) goto L_0x0283
            goto L_0x0300
        L_0x0283:
            boolean r5 = r0 instanceof com.moloco.sdk.internal.services.init.R7N8DF4OVS
            if (r5 == 0) goto L_0x02d6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "Init response is non-retryable server failure: "
            r0.<init>(r5)
            int r4 = r4.HISPj7KHQ7
            java.lang.String r5 = ", clearing cache"
            java.lang.String r22 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0o0(r0, r4, r5)
            r23 = 0
            r24 = 0
            java.lang.String r21 = "InitService"
            r25 = 12
            r26 = 0
            r20 = r2
            com.moloco.sdk.internal.MolocoLogger.error$default(r20, r21, r22, r23, r24, r25, r26)
            com.moloco.sdk.internal.services.init.DxDJysLV5r r0 = r10.Wja3o2vx62
            com.moloco.sdk.internal.services.init.HISPj7KHQ7 r2 = new com.moloco.sdk.internal.services.init.HISPj7KHQ7
            java.lang.String r4 = r14.getName()
            r2.<init>(r9, r4)
            r1.a = r15
            r4 = 0
            r1.f6400b = r4
            r1.c = r4
            r1.d = r4
            r1.e = r4
            r7 = 4
            r1.l = r7
            r0.getClass()
            com.moloco.sdk.internal.services.init.h$c r5 = new com.moloco.sdk.internal.services.init.h$c
            r5.<init>(r0, r2, r4)
            oOOO0O0O.oOo00OoO.SJowARcXwM r0 = r0.Wja3o2vx62
            java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r0, r5, r1)
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r0 != r1) goto L_0x02d1
            goto L_0x02d3
        L_0x02d1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x02d3:
            if (r0 != r3) goto L_0x02eb
            return r3
        L_0x02d6:
            java.lang.String r1 = "Init response is non-retryable server or client failure: "
            java.lang.String r22 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0O0(r0, r1)
            r23 = 0
            r24 = 0
            java.lang.String r21 = "InitService"
            r25 = 12
            r26 = 0
            r20 = r2
            com.moloco.sdk.internal.MolocoLogger.error$default(r20, r21, r22, r23, r24, r25, r26)
        L_0x02eb:
            r1 = r15
        L_0x02ec:
            T r0 = r1.element
            if (r0 == 0) goto L_0x02f3
            com.moloco.sdk.internal.OooOOO0 r0 = (com.moloco.sdk.internal.OooOOO0) r0
            return r0
        L_0x02f3:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r12)
            r0 = 0
            throw r0
        L_0x02f8:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L_0x02fe:
            r19 = r7
        L_0x0300:
            r7 = 4
            r1.a = r10
            r1.f6400b = r9
            r1.c = r14
            r1.d = r15
            r0 = 0
            r1.e = r0
            r1.f = r5
            r1.g = r8
            r0 = r19
            r1.h = r0
            r2 = 5
            r1.l = r2
            r4 = r8
            r7 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r7, r1)
            if (r7 != r3) goto L_0x0321
            return r3
        L_0x0321:
            r8 = r4
            r13 = r15
            r7 = 1
            r4 = r0
            r0 = r9
            r9 = r10
            r27 = r5
            r5 = r1
            r1 = r14
            r14 = r27
        L_0x032d:
            int r4 = r4 + r7
            r2 = r29
            r11 = r7
            r7 = r4
            r4 = r14
            goto L_0x00ce
        L_0x0335:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r12)
            r0 = 0
            throw r0
        L_0x033a:
            com.moloco.sdk.internal.MolocoLogger r1 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Moloco SDK Init failed after all retries: "
            r0.<init>(r2)
            T r2 = r13.element
            if (r2 == 0) goto L_0x0366
            com.moloco.sdk.internal.OooOOO0 r2 = (com.moloco.sdk.internal.OooOOO0) r2
            r0.append(r2)
            java.lang.String r3 = r0.toString()
            r4 = 0
            r5 = 0
            java.lang.String r2 = "InitService"
            r6 = 12
            r7 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r1, r2, r3, r4, r5, r6, r7)
            T r0 = r13.element
            if (r0 == 0) goto L_0x0361
            com.moloco.sdk.internal.OooOOO0 r0 = (com.moloco.sdk.internal.OooOOO0) r0
            return r0
        L_0x0361:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r12)
            r0 = 0
            throw r0
        L_0x0366:
            r0 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.init.SJowARcXwM.Wja3o2vx62(java.lang.String, com.moloco.sdk.publisher.MediationInfo, boolean, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object eyd3OXAZgV(java.lang.String r18, com.moloco.sdk.publisher.MediationInfo r19, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r20
            boolean r3 = r2 instanceof com.moloco.sdk.internal.services.init.l$a
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.moloco.sdk.internal.services.init.l$a r3 = (com.moloco.sdk.internal.services.init.l$a) r3
            int r4 = r3.f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f = r4
            goto L_0x001e
        L_0x0019:
            com.moloco.sdk.internal.services.init.l$a r3 = new com.moloco.sdk.internal.services.init.l$a
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.d
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.f
            r6 = 0
            r7 = 2
            r8 = 1
            if (r5 == 0) goto L_0x0053
            if (r5 == r8) goto L_0x003e
            if (r5 != r7) goto L_0x0036
            java.lang.Object r1 = r3.a
            com.moloco.sdk.internal.services.init.SJowARcXwM r1 = (com.moloco.sdk.internal.services.init.SJowARcXwM) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x00e7
        L_0x0036:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x003e:
            java.lang.Object r1 = r3.c
            com.moloco.sdk.publisher.MediationInfo r1 = (com.moloco.sdk.publisher.MediationInfo) r1
            java.lang.Object r5 = r3.f6398b
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r8 = r3.a
            com.moloco.sdk.internal.services.init.SJowARcXwM r8 = (com.moloco.sdk.internal.services.init.SJowARcXwM) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r16 = r5
            r5 = r1
            r1 = r16
            goto L_0x009c
        L_0x0053:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            com.moloco.sdk.OooooOO r2 = r0.DxDJysLV5r
            if (r2 == 0) goto L_0x0075
            com.moloco.sdk.internal.MolocoLogger r9 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r12 = 0
            r13 = 0
            java.lang.String r10 = "InitService"
            java.lang.String r11 = "Returning current session init response"
            r14 = 12
            r15 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r9, r10, r11, r12, r13, r14, r15)
            com.moloco.sdk.internal.services.init.Wja3o2vx62 r1 = new com.moloco.sdk.internal.services.init.Wja3o2vx62
            com.moloco.sdk.internal.OooOO0o r3 = new com.moloco.sdk.internal.OooOO0o
            r3.<init>(r2)
            java.lang.String r2 = "in_memory"
            r1.<init>(r3, r2)
            return r1
        L_0x0075:
            com.moloco.sdk.internal.services.init.HISPj7KHQ7 r2 = new com.moloco.sdk.internal.services.init.HISPj7KHQ7
            java.lang.String r5 = r19.getName()
            r2.<init>(r1, r5)
            r3.a = r0
            r3.f6398b = r1
            r5 = r19
            r3.c = r5
            r3.f = r8
            com.moloco.sdk.internal.services.init.DxDJysLV5r r8 = r0.Wja3o2vx62
            r8.getClass()
            com.moloco.sdk.internal.services.init.h$d r9 = new com.moloco.sdk.internal.services.init.h$d
            r9.<init>(r8, r2, r6)
            oOOO0O0O.oOo00OoO.SJowARcXwM r2 = r8.Wja3o2vx62
            java.lang.Object r2 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r2, r9, r3)
            if (r2 != r4) goto L_0x009b
            return r4
        L_0x009b:
            r8 = r0
        L_0x009c:
            com.moloco.sdk.OooooOO r2 = (com.moloco.sdk.C4988OooooOO) r2
            if (r2 == 0) goto L_0x00c8
            com.moloco.sdk.internal.MolocoLogger r9 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r12 = 0
            r13 = 0
            java.lang.String r10 = "InitService"
            java.lang.String r11 = "Returning cached init response"
            r14 = 12
            r15 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r9, r10, r11, r12, r13, r14, r15)
            r8.DxDJysLV5r = r2
            com.moloco.sdk.internal.services.init.l$b r3 = new com.moloco.sdk.internal.services.init.l$b
            r3.<init>(r8, r1, r5, r6)
            r1 = 3
            oOOO0O0O.oO0oOoO0.OooOo0 r4 = r8.eyd3OXAZgV
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r4, r6, r6, r3, r1)
            com.moloco.sdk.internal.services.init.Wja3o2vx62 r1 = new com.moloco.sdk.internal.services.init.Wja3o2vx62
            com.moloco.sdk.internal.OooOO0o r3 = new com.moloco.sdk.internal.OooOO0o
            r3.<init>(r2)
            java.lang.String r2 = "cache"
            r1.<init>(r3, r2)
            return r1
        L_0x00c8:
            com.moloco.sdk.internal.MolocoLogger r9 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r12 = 0
            r13 = 0
            java.lang.String r10 = "InitService"
            java.lang.String r11 = "No cached response, fetching from server"
            r14 = 12
            r15 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r9, r10, r11, r12, r13, r14, r15)
            r3.a = r8
            r3.f6398b = r6
            r3.c = r6
            r3.f = r7
            r2 = 0
            java.lang.Object r2 = r8.Wja3o2vx62(r1, r5, r2, r3)
            if (r2 != r4) goto L_0x00e6
            return r4
        L_0x00e6:
            r1 = r8
        L_0x00e7:
            com.moloco.sdk.internal.OooOOO0 r2 = (com.moloco.sdk.internal.OooOOO0) r2
            boolean r3 = r2 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r3 == 0) goto L_0x00f7
            r3 = r2
            com.moloco.sdk.internal.OooOO0o r3 = (com.moloco.sdk.internal.C6861OooOO0o) r3
            java.lang.Object r3 = r3.HISPj7KHQ7
            com.moloco.sdk.OooooOO r3 = (com.moloco.sdk.C4988OooooOO) r3
            r1.DxDJysLV5r = r3
            goto L_0x0109
        L_0x00f7:
            boolean r1 = r2 instanceof com.moloco.sdk.internal.OooOO0O
            if (r1 == 0) goto L_0x0109
            com.moloco.sdk.internal.MolocoLogger r3 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r6 = 0
            r7 = 0
            java.lang.String r4 = "InitService"
            java.lang.String r5 = "Fetching init response failed"
            r8 = 12
            r9 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r3, r4, r5, r6, r7, r8, r9)
        L_0x0109:
            com.moloco.sdk.internal.services.init.Wja3o2vx62 r1 = new com.moloco.sdk.internal.services.init.Wja3o2vx62
            java.lang.String r3 = "network"
            r1.<init>(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.init.SJowARcXwM.eyd3OXAZgV(java.lang.String, com.moloco.sdk.publisher.MediationInfo, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
