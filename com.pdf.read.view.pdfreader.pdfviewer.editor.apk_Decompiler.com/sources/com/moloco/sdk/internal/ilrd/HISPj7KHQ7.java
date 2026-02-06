package com.moloco.sdk.internal.ilrd;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.moloco.sdk.C4971Oooo0o;
import com.moloco.sdk.C4973Oooo0oO;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.OooO0o;
import com.moloco.sdk.internal.services.OyIbF7L6XB;
import com.moloco.sdk.internal.services.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.R7N8DF4OVS;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.sync.Wja3o2vx62;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 implements DefaultLifecycleObserver {
    public R7N8DF4OVS o000;
    public final String o0000OO;
    public final C8365OooOo0 o0000OO0;
    public final R7N8DF4OVS o0000OOO;
    public final long o0000OOo;
    public final long o0000Oo;
    public final int o0000Oo0;
    public final long o0000OoO;
    public final String o0000o;
    public final OooO0o o0000o0;
    public final OyIbF7L6XB o0000o0O;
    public final String o0000o0o;
    public final SJowARcXwM o0000oO0;
    public final OooO0OO o0000oOO;
    public final OooO0OO o0000oOo;
    public final OooO0OO o0000oo0;
    public final Wja3o2vx62 o0000ooO = C8596eyd3OXAZgV.HISPj7KHQ7();
    public final ArrayList o000O000 = new ArrayList();

    public HISPj7KHQ7(C8577R7N8DF4OVS r7n8df4ovs, String str, R7N8DF4OVS r7n8df4ovs2, long j, int i, long j2, long j3, OooO0o oooO0o, Lifecycle lifecycle, OyIbF7L6XB oyIbF7L6XB, String str2, String str3, SJowARcXwM sJowARcXwM) {
        C8577R7N8DF4OVS r7n8df4ovs3 = r7n8df4ovs;
        String str4 = str;
        R7N8DF4OVS r7n8df4ovs4 = r7n8df4ovs2;
        int i2 = i;
        OooO0o oooO0o2 = oooO0o;
        Lifecycle lifecycle2 = lifecycle;
        OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        OooO0OO oooO0OO = new OooO0OO(r7n8df4ovs3, oooO0o2, "SessionExpiryScheduler");
        OooO0OO oooO0OO2 = new OooO0OO(r7n8df4ovs3, oooO0o2, "SessionMaxLengthScheduler");
        OooO0OO oooO0OO3 = new OooO0OO(r7n8df4ovs3, oooO0o2, "UploadIntervalScheduler");
        C8255OooO0o0.OooOOO0(r7n8df4ovs4, "persistentHttpRequest");
        C8255OooO0o0.OooOOO0(oooO0o2, "timeProvider");
        C8255OooO0o0.OooOOO0(lifecycle2, "processLifeycle");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "advertisingIdService");
        C8255OooO0o0.OooOOO0(sJowARcXwM2, "dataStoreService");
        this.o0000OO0 = r7n8df4ovs3;
        this.o0000OO = str4;
        this.o0000OOO = r7n8df4ovs4;
        this.o0000OOo = j;
        this.o0000Oo0 = i2;
        this.o0000Oo = j2;
        this.o0000OoO = j3;
        this.o0000o0 = oooO0o2;
        this.o0000o0O = oyIbF7L6XB2;
        this.o0000o0o = str2;
        this.o0000o = str3;
        this.o0000oO0 = sJowARcXwM2;
        this.o0000oOO = oooO0OO;
        this.o0000oOo = oooO0OO2;
        this.o0000oo0 = oooO0OO3;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("ILRD repository initialized - url=", str4, ", uploadInterval=");
        OooOOO0.append(C8326HISPj7KHQ7.OooO0O0(j2));
        OooOOO0.append(", maxBatchSize=");
        OooOOO0.append(i2);
        OooOOO0.append(", sessionExpiry=");
        OooOOO0.append(C8326HISPj7KHQ7.OooO0O0(j));
        OooOOO0.append(", maxSessionLength=");
        OooOOO0.append(C8326HISPj7KHQ7.OooO0O0(j3));
        MolocoLogger.info$default(molocoLogger, "IlrdEventsRepository", OooOOO0.toString(), (Throwable) null, false, 12, (Object) null);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r7n8df4ovs3, (C9869SJowARcXwM) null, (CoroutineStart) null, new IlrdEventsRepository$a(this, lifecycle2, (C9872eyd3OXAZgV<? super IlrdEventsRepository$a>) null), 3);
    }

    public static final C4973Oooo0oO HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, OooO00o oooO00o) {
        C4971Oooo0o R7N8DF4OVS = C4973Oooo0oO.R7N8DF4OVS();
        R7N8DF4OVS.HISPj7KHQ7(UUID.randomUUID().toString());
        R7N8DF4OVS r7n8df4ovs = hISPj7KHQ7.o000;
        if (r7n8df4ovs != null) {
            R7N8DF4OVS.DxDJysLV5r(r7n8df4ovs.DxDJysLV5r());
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb = new StringBuilder("Event created: sessionId=");
            sb.append(r7n8df4ovs.DxDJysLV5r());
            sb.append(", sessionAge=");
            hISPj7KHQ7.o0000o0.getClass();
            sb.append(System.currentTimeMillis() - r7n8df4ovs.BsUTWEAMAI());
            sb.append("ms");
            MolocoLogger.info$default(molocoLogger, "IlrdEventsRepository", sb.toString(), (Throwable) null, false, 12, (Object) null);
        }
        if (oooO00o instanceof OyIbF7L6XB) {
            R7N8DF4OVS.eyd3OXAZgV(((OyIbF7L6XB) oooO00o).HISPj7KHQ7);
        } else if (oooO00o instanceof SJowARcXwM) {
            R7N8DF4OVS.Wja3o2vx62(((SJowARcXwM) oooO00o).HISPj7KHQ7);
        }
        return (C4973Oooo0oO) R7N8DF4OVS.build();
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(com.moloco.sdk.internal.ilrd.HISPj7KHQ7 r11, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r12) {
        /*
            r11.getClass()
            boolean r0 = r12 instanceof com.moloco.sdk.internal.ilrd.IlrdEventsRepository$e
            if (r0 == 0) goto L_0x0016
            r0 = r12
            com.moloco.sdk.internal.ilrd.IlrdEventsRepository$e r0 = (com.moloco.sdk.internal.ilrd.IlrdEventsRepository$e) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.e = r1
            goto L_0x001b
        L_0x0016:
            com.moloco.sdk.internal.ilrd.IlrdEventsRepository$e r0 = new com.moloco.sdk.internal.ilrd.IlrdEventsRepository$e
            r0.<init>(r11, r12)
        L_0x001b:
            java.lang.Object r12 = r0.c
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 0
            java.lang.String r4 = "ilrd_session_store"
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x0048
            if (r2 == r6) goto L_0x0040
            if (r2 != r5) goto L_0x0038
            java.lang.Object r11 = r0.f6285b
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r0 = r0.a
            com.moloco.sdk.internal.ilrd.HISPj7KHQ7 r0 = (com.moloco.sdk.internal.ilrd.HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x008f
        L_0x0038:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0040:
            java.lang.Object r11 = r0.a
            com.moloco.sdk.internal.ilrd.HISPj7KHQ7 r11 = (com.moloco.sdk.internal.ilrd.HISPj7KHQ7) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x0065
        L_0x0048:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            r0.a = r11
            r0.e = r6
            com.moloco.sdk.internal.services.SJowARcXwM r12 = r11.o0000oO0
            r12.getClass()
            kotlinx.coroutines.eyd3OXAZgV r2 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            com.moloco.sdk.internal.services.d0$f r6 = new com.moloco.sdk.internal.services.d0$f
            r6.<init>(r12, r4, r3)
            java.lang.Object r12 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r2, r6, r0)
            if (r12 != r1) goto L_0x0065
            goto L_0x00fa
        L_0x0065:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 != 0) goto L_0x006d
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L_0x00fa
        L_0x006d:
            com.moloco.sdk.internal.services.SJowARcXwM r2 = r11.o0000oO0
            r0.a = r11
            r0.f6285b = r12
            r0.e = r5
            r2.getClass()
            kotlinx.coroutines.eyd3OXAZgV r5 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            com.moloco.sdk.internal.services.d0$g r6 = new com.moloco.sdk.internal.services.d0$g
            r6.<init>(r2, r4, r3)
            java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r5, r6, r0)
            if (r0 != r1) goto L_0x0088
            goto L_0x008a
        L_0x0088:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x008a:
            if (r0 != r1) goto L_0x008d
            goto L_0x00fa
        L_0x008d:
            r0 = r11
            r11 = r12
        L_0x008f:
            com.moloco.sdk.internal.ilrd.R7N8DF4OVS r12 = new com.moloco.sdk.internal.ilrd.R7N8DF4OVS
            com.moloco.sdk.internal.services.OooO0o r1 = r0.o0000o0
            r12.<init>(r1, r11)
            com.moloco.sdk.internal.services.OooO0o r11 = r0.o0000o0
            r11.getClass()
            long r1 = java.lang.System.currentTimeMillis()
            long r3 = r12.BsUTWEAMAI()
            long r3 = r1 - r3
            com.moloco.sdk.internal.ilrd.eyd3OXAZgV r11 = r12.eyd3OXAZgV()
            long r5 = r0.o0000OoO
            long r5 = oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7.R7N8DF4OVS(r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x00c4
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r9 = 12
            r10 = 0
            java.lang.String r5 = "IlrdEventsRepository"
            java.lang.String r6 = "Discarding restored session - exceeded maximum length"
            r7 = 0
            r8 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r4, r5, r6, r7, r8, r9, r10)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L_0x00fa
        L_0x00c4:
            r3 = 0
            long r5 = r11.HISPj7KHQ7
            int r11 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r11 <= 0) goto L_0x00e8
            long r1 = r1 - r5
            long r3 = r0.o0000OOo
            long r3 = oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7.R7N8DF4OVS(r3)
            int r11 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r11 <= 0) goto L_0x00e8
            com.moloco.sdk.internal.MolocoLogger r1 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r6 = 12
            r7 = 0
            java.lang.String r2 = "IlrdEventsRepository"
            java.lang.String r3 = "Discarding restored session - exceeded inactivity timeout"
            r4 = 0
            r5 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L_0x00fa
        L_0x00e8:
            com.moloco.sdk.internal.MolocoLogger r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r7 = 12
            r8 = 0
            java.lang.String r3 = "IlrdEventsRepository"
            java.lang.String r4 = "ILRD session restored successfully"
            r5 = 0
            r6 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r2, r3, r4, r5, r6, r7, r8)
            r0.o000 = r12
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x00fa:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.ilrd.HISPj7KHQ7.Wja3o2vx62(com.moloco.sdk.internal.ilrd.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void BsUTWEAMAI() {
        String str = null;
        this.o000 = new R7N8DF4OVS(this.o0000o0, (String) null);
        this.o0000oOo.HISPj7KHQ7(this.o0000OoO, new IlrdEventsRepository$f(this, (C9872eyd3OXAZgV<? super IlrdEventsRepository$f>) null));
        this.o0000oo0.HISPj7KHQ7(this.o0000Oo, new IlrdEventsRepository$h(this, (C9872eyd3OXAZgV<? super IlrdEventsRepository$h>) null));
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("New session started: ");
        R7N8DF4OVS r7n8df4ovs = this.o000;
        if (r7n8df4ovs != null) {
            str = r7n8df4ovs.DxDJysLV5r();
        }
        sb.append(str);
        MolocoLogger.info$default(molocoLogger, "IlrdEventsRepository", sb.toString(), (Throwable) null, false, 12, (Object) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00ba, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r4, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00be, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c0, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00c1, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r3, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00c4, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r() {
        /*
            r10 = this;
            com.moloco.sdk.internal.ilrd.IlrdEventsRepository$h r0 = new com.moloco.sdk.internal.ilrd.IlrdEventsRepository$h
            r1 = 0
            r0.<init>(r10, r1)
            com.moloco.sdk.internal.ilrd.OooO0OO r2 = r10.o0000oo0
            long r3 = r10.o0000Oo
            r2.HISPj7KHQ7(r3, r0)
            java.util.ArrayList r0 = r10.o000O000
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L_0x0024
            com.moloco.sdk.internal.MolocoLogger r3 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r6 = 0
            r7 = 0
            java.lang.String r4 = "IlrdEventsRepository"
            java.lang.String r5 = "Request for sendEvent came, but event list is empty. Returning"
            r8 = 12
            r9 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r3, r4, r5, r6, r7, r8, r9)
            return
        L_0x0024:
            com.moloco.sdk.Oooo0oo r2 = com.moloco.sdk.C4966Oooo.SJowARcXwM()
            r2.eyd3OXAZgV()
            java.lang.String r3 = r10.o0000o0o
            r2.BsUTWEAMAI(r3)
            java.lang.String r3 = r10.o0000o
            r2.DxDJysLV5r(r3)
            com.moloco.sdk.internal.services.OyIbF7L6XB r3 = r10.o0000o0O
            com.moloco.sdk.internal.services.OooO0O0 r3 = (com.moloco.sdk.internal.services.OooO0O0) r3
            oOOO0O0O.oO0oOO0O.OooO0o0 r3 = r3.HISPj7KHQ7()
            boolean r4 = r3 instanceof com.moloco.sdk.internal.services.BsUTWEAMAI
            if (r4 == 0) goto L_0x0044
            com.moloco.sdk.internal.services.BsUTWEAMAI r3 = (com.moloco.sdk.internal.services.BsUTWEAMAI) r3
            goto L_0x0045
        L_0x0044:
            r3 = r1
        L_0x0045:
            if (r3 == 0) goto L_0x004c
            java.lang.String r3 = r3.HISPj7KHQ7
            r2.Wja3o2vx62(r3)
        L_0x004c:
            r2.HISPj7KHQ7(r0)
            com.google.protobuf.OooOooO r2 = r2.build()
            com.moloco.sdk.Oooo r2 = (com.moloco.sdk.C4966Oooo) r2
            com.moloco.sdk.internal.MolocoLogger r3 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Ilrd request created now sending it with "
            r4.<init>(r5)
            oOOO0O0O.o0o00oo0.OoooOOo r5 = r2.cWbN6pumKk()
            int r5 = r5.size()
            r4.append(r5)
            java.lang.String r5 = " events"
            r4.append(r5)
            java.lang.String r5 = r4.toString()
            r6 = 0
            r7 = 0
            java.lang.String r4 = "IlrdEventsRepository"
            r8 = 12
            r9 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r3, r4, r5, r6, r7, r8, r9)
            byte[] r2 = r2.toByteArray()
            java.lang.String r3 = "ilrdRequestProto.toByteArray()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            java.util.zip.GZIPOutputStream r4 = new java.util.zip.GZIPOutputStream     // Catch:{ all -> 0x00b6 }
            r4.<init>(r3)     // Catch:{ all -> 0x00b6 }
            r4.write(r2)     // Catch:{ all -> 0x00b8 }
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00b8 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r4, r1)     // Catch:{ all -> 0x00b6 }
            byte[] r2 = r3.toByteArray()     // Catch:{ all -> 0x00b6 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r3, r1)
            java.lang.String r1 = "ByteArrayOutputStream().…ByteArray()\n            }"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r1)
            oOOO0O0O.oO0O0O.DxDJysLV5r r1 = oOOO0O0O.oO0O0O.Wja3o2vx62.Wja3o2vx62()
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.R7N8DF4OVS r3 = r10.o0000OOO
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.cWbN6pumKk r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.cWbN6pumKk) r3
            java.lang.String r4 = r10.o0000OO
            java.lang.String r5 = "gzip"
            r3.HISPj7KHQ7(r4, r2, r1, r5)
            r0.clear()
            return
        L_0x00b6:
            r0 = move-exception
            goto L_0x00bf
        L_0x00b8:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x00ba }
        L_0x00ba:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r4, r0)     // Catch:{ all -> 0x00b6 }
            throw r1     // Catch:{ all -> 0x00b6 }
        L_0x00bf:
            throw r0     // Catch:{ all -> 0x00c0 }
        L_0x00c0:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r3, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.ilrd.HISPj7KHQ7.DxDJysLV5r():void");
    }

    public final void eyd3OXAZgV() {
        R7N8DF4OVS r7n8df4ovs = this.o000;
        if (r7n8df4ovs == null || r7n8df4ovs.R7N8DF4OVS) {
            BsUTWEAMAI();
        } else if (r7n8df4ovs != null) {
            this.o0000o0.getClass();
            long currentTimeMillis = System.currentTimeMillis() - r7n8df4ovs.BsUTWEAMAI();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Session validation - age: ", "ms, limit: ", currentTimeMillis);
            long j = this.o0000OoO;
            OooOO0o.append(C8326HISPj7KHQ7.R7N8DF4OVS(j));
            OooOO0o.append("ms");
            MolocoLogger.info$default(molocoLogger, "IlrdEventsRepository", OooOO0o.toString(), (Throwable) null, false, 12, (Object) null);
            if (currentTimeMillis > C8326HISPj7KHQ7.R7N8DF4OVS(j) || currentTimeMillis < 0) {
                MolocoLogger.info$default(molocoLogger, "IlrdEventsRepository", C0810OooO0o.OooO0oO("Session has invalid duration (", "ms), expiring", currentTimeMillis), (Throwable) null, false, 12, (Object) null);
                r7n8df4ovs.R7N8DF4OVS = true;
                BsUTWEAMAI();
            }
        }
    }

    public final void onPause(LifecycleOwner lifecycleOwner) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        IlrdEventsRepository$d ilrdEventsRepository$d = new IlrdEventsRepository$d(this, (C9872eyd3OXAZgV<? super IlrdEventsRepository$d>) null);
        kotlinx.coroutines.HISPj7KHQ7.cWbN6pumKk(this.o0000OO0, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, ilrdEventsRepository$d);
    }
}
