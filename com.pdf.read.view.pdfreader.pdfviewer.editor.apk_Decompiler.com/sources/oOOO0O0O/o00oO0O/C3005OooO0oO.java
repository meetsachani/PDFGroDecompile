package oOOO0O0O.o00oO0o;

import androidx.collection.Wja3o2vx62;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.C0347OooO0o0;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.InvalidationResult;
import androidx.compose.runtime.SJowARcXwM;
import androidx.compose.runtime.eyd3OXAZgV;
import androidx.compose.runtime.internal.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOo0.C0771OooO;
import oOOO0O0O.OoooOo0.C0780OooOO0;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.OoooOo0.C0782OooOO0o;
import oOOO0O0O.o000000.C1073OooOOo;
import oOOO0O0O.o000000.C1075OooOOoo;
import oOOO0O0O.o00oO0O.C2960HISPj7KHQ7;
import oOOO0O0O.o0ooOO0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

/* renamed from: oOOO0O0O.o00oO0o.OooO0oO  reason: case insensitive filesystem */
public final class C3005OooO0oO implements C3013OooOOOo, C3001OooO0OO, C3049Ooooo0o {
    private final C9869SJowARcXwM _recomposeContext;
    private final Set<C3055OoooooO> abandonSet;
    private final C2996DxDJysLV5r applier;
    private final C2960HISPj7KHQ7 changes;
    private Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> composable;
    private final DxDJysLV5r composer;
    private final C0781OooOO0O conditionallyInvalidatedScopes;
    private final R7N8DF4OVS derivedStates;
    private boolean disposed;
    private final C0781OooOO0O invalidatedScopes;
    private C3005OooO0oO invalidationDelegate;
    private int invalidationDelegateGroup;
    private R7N8DF4OVS invalidations;
    private final boolean isRoot;
    private final C2960HISPj7KHQ7 lateChanges;
    private final Object lock = new Object();
    private final R7N8DF4OVS observations;
    private final R7N8DF4OVS observationsProcessed;
    private final C3009OooOO0o observerHolder;
    private final C3002OooO0Oo parent;
    private boolean pendingInvalidScopes;
    private final AtomicReference<Object> pendingModifications = new AtomicReference<>((Object) null);
    private final o00O0O slotTable;

    public C3005OooO0oO(C3002OooO0Oo oooO0Oo, C2997HISPj7KHQ7 hISPj7KHQ7) {
        this.parent = oooO0Oo;
        this.applier = hISPj7KHQ7;
        C0780OooOO0 oooOO0 = new C0780OooOO0(new C0781OooOO0O());
        this.abandonSet = oooOO0;
        o00O0O o00o0o = new o00O0O();
        if (oooO0Oo.eyd3OXAZgV()) {
            o00o0o.cWbN6pumKk();
        }
        if (oooO0Oo.BsUTWEAMAI()) {
            o00o0o.SJowARcXwM();
        }
        this.slotTable = o00o0o;
        this.observations = new R7N8DF4OVS();
        this.invalidatedScopes = new C0781OooOO0O();
        this.conditionallyInvalidatedScopes = new C0781OooOO0O();
        this.derivedStates = new R7N8DF4OVS();
        C2960HISPj7KHQ7 hISPj7KHQ72 = new C2960HISPj7KHQ7();
        this.changes = hISPj7KHQ72;
        C2960HISPj7KHQ7 hISPj7KHQ73 = new C2960HISPj7KHQ7();
        this.lateChanges = hISPj7KHQ73;
        this.observationsProcessed = new R7N8DF4OVS();
        this.invalidations = new R7N8DF4OVS();
        this.observerHolder = new C3009OooOO0o();
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(hISPj7KHQ7, oooO0Oo, o00o0o, oooOO0, hISPj7KHQ72, hISPj7KHQ73, this);
        oooO0Oo.OooO0Oo(dxDJysLV5r);
        this.composer = dxDJysLV5r;
        this._recomposeContext = null;
        this.isRoot = oooO0Oo instanceof C0347OooO0o0;
        this.composable = eyd3OXAZgV.HISPj7KHQ7;
    }

    public final boolean BsUTWEAMAI() {
        boolean z;
        synchronized (this.lock) {
            z = this.invalidations.BsUTWEAMAI() > 0;
        }
        return z;
    }

    public final void DxDJysLV5r(Object obj) {
        C0346OooO0Oo Oooo0o;
        int i;
        Object obj2 = obj;
        if (!this.composer.Oooo0() && (Oooo0o = this.composer.Oooo0o()) != null) {
            Oooo0o.OooOo0o();
            if (!Oooo0o.OooOOO0(obj2)) {
                if (obj2 instanceof C1075OooOOoo) {
                    ((C1075OooOOoo) obj2).OyIbF7L6XB(1);
                }
                this.observations.HISPj7KHQ7(obj2, Oooo0o);
                if (obj2 instanceof SJowARcXwM) {
                    SJowARcXwM sJowARcXwM = (SJowARcXwM) obj2;
                    C3015OooOOo0 OooO0Oo = sJowARcXwM.OooO0Oo();
                    this.derivedStates.cWbN6pumKk(obj2);
                    C0782OooOO0o OyIbF7L6XB = OooO0Oo.OyIbF7L6XB();
                    Object[] objArr = OyIbF7L6XB.Wja3o2vx62;
                    long[] jArr = OyIbF7L6XB.HISPj7KHQ7;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                                int i3 = 8;
                                int i4 = 8 - ((~(i2 - length)) >>> 31);
                                int i5 = 0;
                                while (i5 < i4) {
                                    if ((j & 255) < 128) {
                                        C1073OooOOo oooOOo = (C1073OooOOo) objArr[(i2 << 3) + i5];
                                        if (oooOOo instanceof C1075OooOOoo) {
                                            ((C1075OooOOoo) oooOOo).OyIbF7L6XB(1);
                                        }
                                        this.derivedStates.HISPj7KHQ7(oooOOo, obj2);
                                        i = 8;
                                    } else {
                                        i = i3;
                                    }
                                    j >>= i;
                                    i5++;
                                    i3 = i;
                                }
                                if (i4 != i3) {
                                    break;
                                }
                            }
                            if (i2 == length) {
                                break;
                            }
                            i2++;
                        }
                    }
                    Oooo0o.OooOO0o(sJowARcXwM, OooO0Oo.SJowARcXwM());
                }
            }
        }
    }

    public final void HISPj7KHQ7() {
        this.pendingInvalidScopes = true;
    }

    public final void OooO() {
        Object andSet = this.pendingModifications.getAndSet((Object) null);
        if (C8255OooO0o0.OooO0o(andSet, C3006OooO0oo.PendingApplyNoModifications)) {
            return;
        }
        if (andSet instanceof Set) {
            SJowARcXwM((Set) andSet, false);
        } else if (andSet instanceof Object[]) {
            for (Set SJowARcXwM : (Set[]) andSet) {
                SJowARcXwM(SJowARcXwM, false);
            }
        } else if (andSet == null) {
            C3000OooO0O0.BsUTWEAMAI("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        } else {
            C3000OooO0O0.BsUTWEAMAI("corrupt pendingModifications drain: " + this.pendingModifications);
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:110:0x01cf  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o(oOOO0O0O.o00oO0O.C2960HISPj7KHQ7 r31) {
        /*
            r30 = this;
            r1 = r30
            r0 = 1
            oOOO0O0O.o00oO0o.OooO0o r2 = new oOOO0O0O.o00oO0o.OooO0o
            java.util.Set<oOOO0O0O.o00oO0o.OoooooO> r3 = r1.abandonSet
            r2.<init>(r3)
            boolean r3 = r31.DxDJysLV5r()     // Catch:{ all -> 0x01b1 }
            if (r3 == 0) goto L_0x001c
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r0 = r1.lateChanges
            boolean r0 = r0.DxDJysLV5r()
            if (r0 == 0) goto L_0x001b
            r2.HISPj7KHQ7()
        L_0x001b:
            return
        L_0x001c:
            java.lang.String r3 = "Compose:applyChanges"
            android.os.Trace.beginSection(r3)     // Catch:{ all -> 0x01b1 }
            oOOO0O0O.o00oO0o.DxDJysLV5r r3 = r1.applier     // Catch:{ all -> 0x01b5 }
            r3.getClass()     // Catch:{ all -> 0x01b5 }
            oOOO0O0O.o00oO0o.o00O0O r3 = r1.slotTable     // Catch:{ all -> 0x01b5 }
            oOOO0O0O.o00oO0o.o00o0O r3 = r3.OooOOO0()     // Catch:{ all -> 0x01b5 }
            r4 = 0
            oOOO0O0O.o00oO0o.DxDJysLV5r r5 = r1.applier     // Catch:{ all -> 0x01b9 }
            r6 = r31
            r6.eyd3OXAZgV(r5, r3, r2)     // Catch:{ all -> 0x01b9 }
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x01b9 }
            r3.OooOO0o(r0)     // Catch:{ all -> 0x01b5 }
            oOOO0O0O.o00oO0o.DxDJysLV5r r3 = r1.applier     // Catch:{ all -> 0x01b5 }
            r3.BsUTWEAMAI()     // Catch:{ all -> 0x01b5 }
            android.os.Trace.endSection()     // Catch:{ all -> 0x01b1 }
            r2.Wja3o2vx62()     // Catch:{ all -> 0x01b1 }
            r2.eyd3OXAZgV()     // Catch:{ all -> 0x01b1 }
            boolean r3 = r1.pendingInvalidScopes     // Catch:{ all -> 0x01b1 }
            if (r3 == 0) goto L_0x01a2
            java.lang.String r3 = "Compose:unobserve"
            android.os.Trace.beginSection(r3)     // Catch:{ all -> 0x019e }
            r1.pendingInvalidScopes = r4     // Catch:{ all -> 0x0123 }
            oOOO0O0O.o0ooOO0.R7N8DF4OVS r3 = r1.observations     // Catch:{ all -> 0x0123 }
            oOOO0O0O.OoooOo0.OooO r3 = r3.DxDJysLV5r()     // Catch:{ all -> 0x0123 }
            long[] r5 = r3.HISPj7KHQ7     // Catch:{ all -> 0x0123 }
            int r6 = r5.length     // Catch:{ all -> 0x0123 }
            int r6 = r6 + -2
            if (r6 < 0) goto L_0x0188
            r7 = r4
        L_0x0060:
            r8 = r5[r7]     // Catch:{ all -> 0x0123 }
            long r10 = ~r8     // Catch:{ all -> 0x0123 }
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r13
            int r10 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r10 == 0) goto L_0x0176
            int r10 = r7 - r6
            int r10 = ~r10     // Catch:{ all -> 0x0123 }
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r15 = r4
        L_0x007a:
            if (r15 >= r10) goto L_0x0169
            r16 = 255(0xff, double:1.26E-321)
            long r18 = r8 & r16
            r20 = 128(0x80, double:6.32E-322)
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r18 >= 0) goto L_0x014a
            int r18 = r7 << 3
            int r4 = r18 + r15
            java.lang.Object[] r0 = r3.Wja3o2vx62     // Catch:{ all -> 0x0123 }
            r0 = r0[r4]     // Catch:{ all -> 0x0123 }
            java.lang.Object[] r0 = r3.eyd3OXAZgV     // Catch:{ all -> 0x0123 }
            r0 = r0[r4]     // Catch:{ all -> 0x0123 }
            boolean r11 = r0 instanceof oOOO0O0O.OoooOo0.C0781OooOO0O     // Catch:{ all -> 0x0123 }
            if (r11 == 0) goto L_0x0128
            java.lang.String r11 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r11)     // Catch:{ all -> 0x0123 }
            oOOO0O0O.OoooOo0.OooOO0O r0 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r0     // Catch:{ all -> 0x0123 }
            java.lang.Object[] r11 = r0.Wja3o2vx62     // Catch:{ all -> 0x0123 }
            long[] r13 = r0.HISPj7KHQ7     // Catch:{ all -> 0x0123 }
            int r14 = r13.length     // Catch:{ all -> 0x0123 }
            int r14 = r14 + -2
            r25 = r2
            if (r14 < 0) goto L_0x0113
            r12 = 0
        L_0x00a9:
            r1 = r13[r12]     // Catch:{ all -> 0x00ea }
            r26 = r5
            r27 = r6
            long r5 = ~r1     // Catch:{ all -> 0x00ea }
            r24 = 7
            long r5 = r5 << r24
            long r5 = r5 & r1
            r22 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r22
            int r5 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r5 == 0) goto L_0x0104
            int r5 = r12 - r14
            int r5 = ~r5     // Catch:{ all -> 0x00ea }
            int r5 = r5 >>> 31
            r6 = 8
            int r5 = 8 - r5
            r6 = 0
        L_0x00ca:
            if (r6 >= r5) goto L_0x00fb
            long r28 = r1 & r16
            int r28 = (r28 > r20 ? 1 : (r28 == r20 ? 0 : -1))
            if (r28 >= 0) goto L_0x00f0
            int r28 = r12 << 3
            r29 = r13
            int r13 = r28 + r6
            r28 = r11[r13]     // Catch:{ all -> 0x00ea }
            androidx.compose.runtime.OooO0Oo r28 = (androidx.compose.runtime.C0346OooO0Oo) r28     // Catch:{ all -> 0x00ea }
            boolean r28 = r28.OooO0oO()     // Catch:{ all -> 0x00ea }
            r18 = 1
            r28 = r28 ^ 1
            if (r28 == 0) goto L_0x00ed
            r0.OooO0O0(r13)     // Catch:{ all -> 0x00ea }
            goto L_0x00ed
        L_0x00ea:
            r0 = move-exception
            goto L_0x0198
        L_0x00ed:
            r13 = 8
            goto L_0x00f3
        L_0x00f0:
            r29 = r13
            goto L_0x00ed
        L_0x00f3:
            long r1 = r1 >> r13
            r18 = 1
            int r6 = r6 + 1
            r13 = r29
            goto L_0x00ca
        L_0x00fb:
            r29 = r13
            r13 = 8
            r18 = 1
            if (r5 != r13) goto L_0x011e
            goto L_0x0108
        L_0x0104:
            r29 = r13
            r18 = 1
        L_0x0108:
            if (r12 == r14) goto L_0x011e
            int r12 = r12 + 1
            r5 = r26
            r6 = r27
            r13 = r29
            goto L_0x00a9
        L_0x0113:
            r26 = r5
            r27 = r6
            r24 = r12
            r22 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
        L_0x011e:
            boolean r0 = r0.Wja3o2vx62()     // Catch:{ all -> 0x00ea }
            goto L_0x0142
        L_0x0123:
            r0 = move-exception
            r25 = r2
            goto L_0x0198
        L_0x0128:
            r25 = r2
            r26 = r5
            r27 = r6
            r24 = r12
            r22 = r13
            java.lang.String r1 = "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r1)     // Catch:{ all -> 0x00ea }
            androidx.compose.runtime.OooO0Oo r0 = (androidx.compose.runtime.C0346OooO0Oo) r0     // Catch:{ all -> 0x00ea }
            boolean r0 = r0.OooO0oO()     // Catch:{ all -> 0x00ea }
            if (r0 != 0) goto L_0x0141
            r0 = 1
            goto L_0x0142
        L_0x0141:
            r0 = 0
        L_0x0142:
            if (r0 == 0) goto L_0x0147
            r3.SJowARcXwM(r4)     // Catch:{ all -> 0x00ea }
        L_0x0147:
            r0 = 8
            goto L_0x0155
        L_0x014a:
            r25 = r2
            r26 = r5
            r27 = r6
            r24 = r12
            r22 = r13
            r0 = r11
        L_0x0155:
            long r8 = r8 >> r0
            r1 = 1
            int r15 = r15 + r1
            r11 = r0
            r0 = r1
            r13 = r22
            r12 = r24
            r2 = r25
            r5 = r26
            r6 = r27
            r4 = 0
            r1 = r30
            goto L_0x007a
        L_0x0169:
            r1 = r0
            r25 = r2
            r26 = r5
            r27 = r6
            r0 = r11
            if (r10 != r0) goto L_0x018a
            r6 = r27
            goto L_0x017b
        L_0x0176:
            r1 = r0
            r25 = r2
            r26 = r5
        L_0x017b:
            if (r7 == r6) goto L_0x018a
            int r7 = r7 + r1
            r0 = r1
            r2 = r25
            r5 = r26
            r4 = 0
            r1 = r30
            goto L_0x0060
        L_0x0188:
            r25 = r2
        L_0x018a:
            r30.OooO0Oo()     // Catch:{ all -> 0x00ea }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00ea }
            android.os.Trace.endSection()     // Catch:{ all -> 0x019c }
        L_0x0192:
            r1 = r30
            goto L_0x01a5
        L_0x0195:
            r1 = r30
            goto L_0x01c7
        L_0x0198:
            android.os.Trace.endSection()     // Catch:{ all -> 0x019c }
            throw r0     // Catch:{ all -> 0x019c }
        L_0x019c:
            r0 = move-exception
            goto L_0x0195
        L_0x019e:
            r0 = move-exception
            r25 = r2
            goto L_0x0195
        L_0x01a2:
            r25 = r2
            goto L_0x0192
        L_0x01a5:
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r0 = r1.lateChanges
            boolean r0 = r0.DxDJysLV5r()
            if (r0 == 0) goto L_0x01b0
            r25.HISPj7KHQ7()
        L_0x01b0:
            return
        L_0x01b1:
            r0 = move-exception
            r25 = r2
            goto L_0x01c7
        L_0x01b5:
            r0 = move-exception
            r25 = r2
            goto L_0x01c2
        L_0x01b9:
            r0 = move-exception
            r25 = r2
            r2 = 0
            r3.OooOO0o(r2)     // Catch:{ all -> 0x01c1 }
            throw r0     // Catch:{ all -> 0x01c1 }
        L_0x01c1:
            r0 = move-exception
        L_0x01c2:
            android.os.Trace.endSection()     // Catch:{ all -> 0x01c6 }
            throw r0     // Catch:{ all -> 0x01c6 }
        L_0x01c6:
            r0 = move-exception
        L_0x01c7:
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r2 = r1.lateChanges
            boolean r2 = r2.DxDJysLV5r()
            if (r2 == 0) goto L_0x01d2
            r25.HISPj7KHQ7()
        L_0x01d2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0o.C3005OooO0oO.OooO00o(oOOO0O0O.o00oO0O.HISPj7KHQ7):void");
    }

    public final void OooO0O0() {
        synchronized (this.lock) {
            try {
                if (this.lateChanges.BsUTWEAMAI()) {
                    OooO00o(this.lateChanges);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                try {
                    R7N8DF4OVS();
                    throw e;
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable th2) {
                if (!this.abandonSet.isEmpty()) {
                    new C3003OooO0o(this.abandonSet).HISPj7KHQ7();
                }
                throw th2;
            }
        }
    }

    public final void OooO0OO() {
        synchronized (this.lock) {
            try {
                this.composer.OooOO0();
                if (!this.abandonSet.isEmpty()) {
                    new C3003OooO0o(this.abandonSet).HISPj7KHQ7();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                try {
                    R7N8DF4OVS();
                    throw e;
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable th2) {
                if (!this.abandonSet.isEmpty()) {
                    new C3003OooO0o(this.abandonSet).HISPj7KHQ7();
                }
                throw th2;
            }
        }
    }

    public final void OooO0Oo() {
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        int i3;
        boolean z;
        Object[] objArr;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        C0771OooO DxDJysLV5r = this.derivedStates.DxDJysLV5r();
        long[] jArr5 = DxDJysLV5r.HISPj7KHQ7;
        int length = jArr5.length - 2;
        long j = 255;
        char c = 7;
        long j2 = -9187201950435737472L;
        int i4 = 8;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j3 = jArr5[i5];
                if ((((~j3) << c) & j3 & j2) != j2) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    int i7 = 0;
                    while (i7 < i6) {
                        if ((j3 & j) < 128) {
                            int i8 = (i5 << 3) + i7;
                            Object obj = DxDJysLV5r.Wja3o2vx62[i8];
                            Object obj2 = DxDJysLV5r.eyd3OXAZgV[i8];
                            if (obj2 instanceof C0781OooOO0O) {
                                C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                C0781OooOO0O oooOO0O = (C0781OooOO0O) obj2;
                                Object[] objArr3 = oooOO0O.Wja3o2vx62;
                                long[] jArr6 = oooOO0O.HISPj7KHQ7;
                                int length2 = jArr6.length - 2;
                                jArr2 = jArr5;
                                i = length;
                                if (length2 >= 0) {
                                    int i9 = 0;
                                    while (true) {
                                        long j4 = jArr6[i9];
                                        i2 = i6;
                                        i3 = i7;
                                        if ((((~j4) << c) & j4 & -9187201950435737472L) != -9187201950435737472L) {
                                            int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                            int i11 = 0;
                                            while (i11 < i10) {
                                                if ((j4 & 255) < 128) {
                                                    int i12 = (i9 << 3) + i11;
                                                    objArr2 = objArr3;
                                                    jArr4 = jArr6;
                                                    if (!this.observations.eyd3OXAZgV((SJowARcXwM) objArr3[i12])) {
                                                        oooOO0O.OooO0O0(i12);
                                                    }
                                                } else {
                                                    objArr2 = objArr3;
                                                    jArr4 = jArr6;
                                                }
                                                j4 >>= 8;
                                                i11++;
                                                jArr6 = jArr4;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                            if (i10 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                        }
                                        if (i9 == length2) {
                                            break;
                                        }
                                        i9++;
                                        i6 = i2;
                                        i7 = i3;
                                        jArr6 = jArr3;
                                        objArr3 = objArr;
                                        c = 7;
                                    }
                                } else {
                                    i2 = i6;
                                    i3 = i7;
                                }
                                z = oooOO0O.Wja3o2vx62();
                            } else {
                                jArr2 = jArr5;
                                i = length;
                                i2 = i6;
                                i3 = i7;
                                C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                z = !this.observations.eyd3OXAZgV((SJowARcXwM) obj2);
                            }
                            if (z) {
                                DxDJysLV5r.SJowARcXwM(i8);
                            }
                        } else {
                            jArr2 = jArr5;
                            i = length;
                            i2 = i6;
                            i3 = i7;
                        }
                        j3 >>= 8;
                        i7 = i3 + 1;
                        i4 = 8;
                        jArr5 = jArr2;
                        length = i;
                        i6 = i2;
                        j = 255;
                        c = 7;
                    }
                    jArr = jArr5;
                    int i13 = length;
                    if (i6 != i4) {
                        break;
                    }
                    length = i13;
                } else {
                    jArr = jArr5;
                }
                if (i5 == length) {
                    break;
                }
                i5++;
                jArr5 = jArr;
                j = 255;
                c = 7;
                j2 = -9187201950435737472L;
                i4 = 8;
            }
        }
        if (this.conditionallyInvalidatedScopes.eyd3OXAZgV()) {
            C0781OooOO0O oooOO0O2 = this.conditionallyInvalidatedScopes;
            Object[] objArr4 = oooOO0O2.Wja3o2vx62;
            long[] jArr7 = oooOO0O2.HISPj7KHQ7;
            int length3 = jArr7.length - 2;
            if (length3 >= 0) {
                int i14 = 0;
                while (true) {
                    long j5 = jArr7[i14];
                    if ((((~j5) << 7) & j5 & -9187201950435737472L) != -9187201950435737472L) {
                        int i15 = 8 - ((~(i14 - length3)) >>> 31);
                        for (int i16 = 0; i16 < i15; i16++) {
                            if ((j5 & 255) < 128) {
                                int i17 = (i14 << 3) + i16;
                                if (!((C0346OooO0Oo) objArr4[i17]).OooOO0()) {
                                    oooOO0O2.OooO0O0(i17);
                                }
                            }
                            j5 >>= 8;
                        }
                        if (i15 != 8) {
                            return;
                        }
                    }
                    if (i14 != length3) {
                        i14++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final Object OooO0o(C3013OooOOOo oooOOOo, int i, Function0 function0) {
        if (oooOOOo == null || oooOOOo.equals(this) || i < 0) {
            return function0.invoke();
        }
        this.invalidationDelegate = (C3005OooO0oO) oooOOOo;
        this.invalidationDelegateGroup = i;
        try {
            return function0.invoke();
        } finally {
            this.invalidationDelegate = null;
            this.invalidationDelegateGroup = 0;
        }
    }

    public final void OooO0o0(HISPj7KHQ7 hISPj7KHQ7) {
        R7N8DF4OVS r7n8df4ovs;
        try {
            synchronized (this.lock) {
                OooO0oo();
                r7n8df4ovs = this.invalidations;
                this.invalidations = new R7N8DF4OVS();
                OooOOo0();
                this.composer.OooOOO0(r7n8df4ovs, hISPj7KHQ7);
            }
        } catch (Exception e) {
            this.invalidations = r7n8df4ovs;
            throw e;
        } catch (Exception e2) {
            R7N8DF4OVS();
            throw e2;
        } catch (Throwable th) {
            if (!this.abandonSet.isEmpty()) {
                new C3003OooO0o(this.abandonSet).HISPj7KHQ7();
            }
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public final void OooO0oO(C3033Oooo0OO oooo0OO) {
        C3003OooO0o oooO0o = new C3003OooO0o(this.abandonSet);
        C3066o00o0O OooOOO0 = oooo0OO.HISPj7KHQ7().OooOOO0();
        try {
            C3000OooO0O0.OooO0OO(OooOOO0, oooO0o);
            Unit unit = Unit.INSTANCE;
            OooOOO0.OooOO0o(true);
            oooO0o.Wja3o2vx62();
        } catch (Throwable th) {
            OooOOO0.OooOO0o(false);
            throw th;
        }
    }

    public final void OooO0oo() {
        Object andSet = this.pendingModifications.getAndSet(C3006OooO0oo.PendingApplyNoModifications);
        if (andSet == null) {
            return;
        }
        if (andSet.equals(C3006OooO0oo.PendingApplyNoModifications)) {
            C3000OooO0O0.BsUTWEAMAI("pending composition has not been applied");
            throw null;
        } else if (andSet instanceof Set) {
            SJowARcXwM((Set) andSet, true);
        } else if (andSet instanceof Object[]) {
            for (Set SJowARcXwM : (Set[]) andSet) {
                SJowARcXwM(SJowARcXwM, true);
            }
        } else {
            C3000OooO0O0.BsUTWEAMAI("corrupt pendingModifications drain: " + this.pendingModifications);
            throw null;
        }
    }

    public final C3009OooOO0o OooOO0() {
        return this.observerHolder;
    }

    public final C9869SJowARcXwM OooOO0O() {
        C9869SJowARcXwM sJowARcXwM = this._recomposeContext;
        return sJowARcXwM == null ? this.parent.OyIbF7L6XB() : sJowARcXwM;
    }

    public final void OooOO0o(ArrayList arrayList) {
        DxDJysLV5r dxDJysLV5r;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            } else if (!C8255OooO0o0.OooO0o(((C3035Oooo0o0) ((Pair) arrayList.get(i)).getFirst()).Wja3o2vx62(), this)) {
                break;
            } else {
                i++;
            }
        }
        C3000OooO0O0.OooO0Oo(z);
        try {
            dxDJysLV5r = this.composer;
            dxDJysLV5r.getClass();
            dxDJysLV5r.OoooO(arrayList);
            dxDJysLV5r.OooOO0O();
            Unit unit = Unit.INSTANCE;
        } catch (Exception e) {
            R7N8DF4OVS();
            throw e;
        } catch (Throwable th) {
            if (true ^ this.abandonSet.isEmpty()) {
                new C3003OooO0o(this.abandonSet).HISPj7KHQ7();
            }
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00b7, code lost:
        if (r6 == null) goto L_0x00be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00bd, code lost:
        return r6.OooOOO(r0, r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00be, code lost:
        r1.parent.OooO00o(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00c9, code lost:
        if (r1.composer.o000oOoO() == false) goto L_0x00ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        return androidx.compose.runtime.InvalidationResult.SCHEDULED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:?, code lost:
        return androidx.compose.runtime.InvalidationResult.DEFERRED;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.compose.runtime.InvalidationResult OooOOO(androidx.compose.runtime.C0346OooO0Oo r21, oOOO0O0O.o00oO0o.C3060Wja3o2vx62 r22, java.lang.Object r23) {
        /*
            r20 = this;
            r1 = r20
            r0 = r21
            r2 = r22
            r3 = r23
            java.lang.Object r4 = r1.lock
            monitor-enter(r4)
            oOOO0O0O.o00oO0o.OooO0oO r5 = r1.invalidationDelegate     // Catch:{ all -> 0x001e }
            r6 = 0
            if (r5 == 0) goto L_0x0021
            oOOO0O0O.o00oO0o.o00O0O r7 = r1.slotTable     // Catch:{ all -> 0x001e }
            int r8 = r1.invalidationDelegateGroup     // Catch:{ all -> 0x001e }
            boolean r7 = r7.OooOO0O(r8, r2)     // Catch:{ all -> 0x001e }
            if (r7 == 0) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r5 = r6
        L_0x001c:
            r6 = r5
            goto L_0x0021
        L_0x001e:
            r0 = move-exception
            goto L_0x00d1
        L_0x0021:
            if (r6 != 0) goto L_0x00b6
            androidx.compose.runtime.DxDJysLV5r r5 = r1.composer     // Catch:{ all -> 0x001e }
            boolean r5 = r5.o000oOoO()     // Catch:{ all -> 0x001e }
            if (r5 == 0) goto L_0x0037
            androidx.compose.runtime.DxDJysLV5r r5 = r1.composer     // Catch:{ all -> 0x001e }
            boolean r5 = r5.o0OO00O(r0, r3)     // Catch:{ all -> 0x001e }
            if (r5 == 0) goto L_0x0037
            androidx.compose.runtime.InvalidationResult r0 = androidx.compose.runtime.InvalidationResult.IMMINENT     // Catch:{ all -> 0x001e }
            monitor-exit(r4)
            return r0
        L_0x0037:
            r20.OooOOo0()     // Catch:{ all -> 0x001e }
            if (r3 != 0) goto L_0x0043
            oOOO0O0O.o0ooOO0.R7N8DF4OVS r5 = r1.invalidations     // Catch:{ all -> 0x001e }
            r5.SJowARcXwM(r0)     // Catch:{ all -> 0x001e }
            goto L_0x00b6
        L_0x0043:
            boolean r5 = r3 instanceof androidx.compose.runtime.SJowARcXwM     // Catch:{ all -> 0x001e }
            if (r5 != 0) goto L_0x004e
            oOOO0O0O.o0ooOO0.R7N8DF4OVS r5 = r1.invalidations     // Catch:{ all -> 0x001e }
            r5.SJowARcXwM(r0)     // Catch:{ all -> 0x001e }
            goto L_0x00b6
        L_0x004e:
            oOOO0O0O.o0ooOO0.R7N8DF4OVS r5 = r1.invalidations     // Catch:{ all -> 0x001e }
            oOOO0O0O.OoooOo0.OooO r5 = r5.DxDJysLV5r()     // Catch:{ all -> 0x001e }
            java.lang.Object r5 = r5.Wja3o2vx62(r0)     // Catch:{ all -> 0x001e }
            if (r5 == 0) goto L_0x00b1
            boolean r7 = r5 instanceof oOOO0O0O.OoooOo0.C0781OooOO0O     // Catch:{ all -> 0x001e }
            if (r7 == 0) goto L_0x00ac
            oOOO0O0O.OoooOo0.OooOO0O r5 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r5     // Catch:{ all -> 0x001e }
            java.lang.Object[] r7 = r5.Wja3o2vx62     // Catch:{ all -> 0x001e }
            long[] r5 = r5.HISPj7KHQ7     // Catch:{ all -> 0x001e }
            int r8 = r5.length     // Catch:{ all -> 0x001e }
            int r8 = r8 + -2
            if (r8 < 0) goto L_0x00b1
            r10 = 0
        L_0x006a:
            r11 = r5[r10]     // Catch:{ all -> 0x001e }
            long r13 = ~r11     // Catch:{ all -> 0x001e }
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L_0x00a7
            int r13 = r10 - r8
            int r13 = ~r13     // Catch:{ all -> 0x001e }
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L_0x0084:
            if (r15 >= r13) goto L_0x00a4
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.32E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L_0x009e
            int r16 = r10 << 3
            int r16 = r16 + r15
            r9 = r7[r16]     // Catch:{ all -> 0x001e }
            oOOO0O0O.o00oO0o.Oooo00o r14 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo0     // Catch:{ all -> 0x001e }
            if (r9 != r14) goto L_0x009b
            goto L_0x00b6
        L_0x009b:
            r9 = 8
            goto L_0x009f
        L_0x009e:
            r9 = r14
        L_0x009f:
            long r11 = r11 >> r9
            int r15 = r15 + 1
            r14 = r9
            goto L_0x0084
        L_0x00a4:
            r9 = r14
            if (r13 != r9) goto L_0x00b1
        L_0x00a7:
            if (r10 == r8) goto L_0x00b1
            int r10 = r10 + 1
            goto L_0x006a
        L_0x00ac:
            oOOO0O0O.o00oO0o.Oooo00o r7 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo0     // Catch:{ all -> 0x001e }
            if (r5 != r7) goto L_0x00b1
            goto L_0x00b6
        L_0x00b1:
            oOOO0O0O.o0ooOO0.R7N8DF4OVS r5 = r1.invalidations     // Catch:{ all -> 0x001e }
            r5.HISPj7KHQ7(r0, r3)     // Catch:{ all -> 0x001e }
        L_0x00b6:
            monitor-exit(r4)
            if (r6 == 0) goto L_0x00be
            androidx.compose.runtime.InvalidationResult r0 = r6.OooOOO(r0, r2, r3)
            return r0
        L_0x00be:
            oOOO0O0O.o00oO0o.OooO0Oo r0 = r1.parent
            r0.OooO00o(r1)
            androidx.compose.runtime.DxDJysLV5r r0 = r1.composer
            boolean r0 = r0.o000oOoO()
            if (r0 == 0) goto L_0x00ce
            androidx.compose.runtime.InvalidationResult r0 = androidx.compose.runtime.InvalidationResult.DEFERRED
            goto L_0x00d0
        L_0x00ce:
            androidx.compose.runtime.InvalidationResult r0 = androidx.compose.runtime.InvalidationResult.SCHEDULED
        L_0x00d0:
            return r0
        L_0x00d1:
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0o.C3005OooO0oO.OooOOO(androidx.compose.runtime.OooO0Oo, oOOO0O0O.o00oO0o.Wja3o2vx62, java.lang.Object):androidx.compose.runtime.InvalidationResult");
    }

    public final void OooOOO0() {
        synchronized (this.lock) {
            try {
                for (Object obj : this.slotTable.OooO0o()) {
                    C0346OooO0Oo oooO0Oo = obj instanceof C0346OooO0Oo ? (C0346OooO0Oo) obj : null;
                    if (oooO0Oo != null) {
                        oooO0Oo.OooO0oo();
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooOOOO(Object obj) {
        Object Wja3o2vx62 = this.observations.DxDJysLV5r().Wja3o2vx62(obj);
        if (Wja3o2vx62 == null) {
            return;
        }
        if (Wja3o2vx62 instanceof C0781OooOO0O) {
            C0781OooOO0O oooOO0O = (C0781OooOO0O) Wja3o2vx62;
            Object[] objArr = oooOO0O.Wja3o2vx62;
            long[] jArr = oooOO0O.HISPj7KHQ7;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                C0346OooO0Oo oooO0Oo = (C0346OooO0Oo) objArr[(i << 3) + i3];
                                if (oooO0Oo.OooO(obj) == InvalidationResult.IMMINENT) {
                                    this.observationsProcessed.HISPj7KHQ7(obj, oooO0Oo);
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            return;
                        }
                    }
                    if (i != length) {
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } else {
            C0346OooO0Oo oooO0Oo2 = (C0346OooO0Oo) Wja3o2vx62;
            if (oooO0Oo2.OooO(obj) == InvalidationResult.IMMINENT) {
                this.observationsProcessed.HISPj7KHQ7(obj, oooO0Oo2);
            }
        }
    }

    public final boolean OooOOOo() {
        return this.composer.o000oOoO();
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0068  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOOo(java.util.Set r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof androidx.compose.runtime.collection.HISPj7KHQ7
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x005c
            androidx.compose.runtime.collection.HISPj7KHQ7 r15 = (androidx.compose.runtime.collection.HISPj7KHQ7) r15
            androidx.collection.Wja3o2vx62 r15 = r15.HISPj7KHQ7()
            java.lang.Object[] r0 = r15.Wja3o2vx62
            long[] r15 = r15.HISPj7KHQ7
            int r3 = r15.length
            int r3 = r3 + -2
            if (r3 < 0) goto L_0x007d
            r4 = r1
        L_0x0016:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L_0x0057
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r1
        L_0x0030:
            if (r9 >= r7) goto L_0x0055
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.32E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L_0x0051
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r0[r10]
            oOOO0O0O.o0ooOO0.R7N8DF4OVS r11 = r14.observations
            boolean r11 = r11.eyd3OXAZgV(r10)
            if (r11 != 0) goto L_0x0050
            oOOO0O0O.o0ooOO0.R7N8DF4OVS r11 = r14.derivedStates
            boolean r10 = r11.eyd3OXAZgV(r10)
            if (r10 == 0) goto L_0x0051
        L_0x0050:
            return r2
        L_0x0051:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L_0x0030
        L_0x0055:
            if (r7 != r8) goto L_0x007d
        L_0x0057:
            if (r4 == r3) goto L_0x007d
            int r4 = r4 + 1
            goto L_0x0016
        L_0x005c:
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.Iterator r15 = r15.iterator()
        L_0x0062:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L_0x007d
            java.lang.Object r0 = r15.next()
            oOOO0O0O.o0ooOO0.R7N8DF4OVS r3 = r14.observations
            boolean r3 = r3.eyd3OXAZgV(r0)
            if (r3 != 0) goto L_0x007c
            oOOO0O0O.o0ooOO0.R7N8DF4OVS r3 = r14.derivedStates
            boolean r0 = r3.eyd3OXAZgV(r0)
            if (r0 == 0) goto L_0x0062
        L_0x007c:
            return r2
        L_0x007d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0o.C3005OooO0oO.OooOOo(java.util.Set):boolean");
    }

    public final void OooOOo0() {
        if (!this.observerHolder.HISPj7KHQ7()) {
            this.parent.getClass();
            C8255OooO0o0.OooO0o((Object) null, (Object) null);
        }
    }

    public final void OooOOoo(Function0 function0) {
        this.composer.OoooOOo(function0);
    }

    public final void OooOo(C0346OooO0Oo oooO0Oo, Object obj) {
        this.observations.R7N8DF4OVS(obj, oooO0Oo);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: androidx.compose.runtime.collection.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: androidx.compose.runtime.collection.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: androidx.compose.runtime.collection.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: androidx.compose.runtime.collection.HISPj7KHQ7} */
    /* JADX WARNING: type inference failed for: r2v9, types: [java.util.Set[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOo0(androidx.compose.runtime.collection.HISPj7KHQ7 r6) {
        /*
            r5 = this;
            r0 = 1
        L_0x0001:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r1 = r5.pendingModifications
            java.lang.Object r1 = r1.get()
            if (r1 != 0) goto L_0x000b
            r2 = r0
            goto L_0x0013
        L_0x000b:
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3006OooO0oo.PendingApplyNoModifications
            boolean r2 = r1.equals(r2)
        L_0x0013:
            if (r2 == 0) goto L_0x0017
            r2 = r6
            goto L_0x003e
        L_0x0017:
            boolean r2 = r1 instanceof java.util.Set
            if (r2 == 0) goto L_0x0024
            r2 = 2
            java.util.Set[] r2 = new java.util.Set[r2]
            r3 = 0
            r2[r3] = r1
            r2[r0] = r6
            goto L_0x003e
        L_0x0024:
            boolean r2 = r1 instanceof java.lang.Object[]
            if (r2 == 0) goto L_0x005d
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r2)
            r2 = r1
            java.util.Set[] r2 = (java.util.Set[]) r2
            java.lang.String r3 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            int r3 = r2.length
            int r4 = r3 + 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r4)
            r2[r3] = r6
        L_0x003e:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r3 = r5.pendingModifications
        L_0x0040:
            boolean r4 = r3.compareAndSet(r1, r2)
            if (r4 == 0) goto L_0x0056
            if (r1 != 0) goto L_0x0055
            java.lang.Object r6 = r5.lock
            monitor-enter(r6)
            r5.OooO()     // Catch:{ all -> 0x0052 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0052 }
            monitor-exit(r6)
            goto L_0x0055
        L_0x0052:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        L_0x0055:
            return
        L_0x0056:
            java.lang.Object r4 = r3.get()
            if (r4 == r1) goto L_0x0040
            goto L_0x0001
        L_0x005d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "corrupt pendingModifications: "
            r0.<init>(r1)
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r1 = r5.pendingModifications
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0o.C3005OooO0oO.OooOo0(androidx.compose.runtime.collection.HISPj7KHQ7):void");
    }

    public final boolean OooOo00() {
        R7N8DF4OVS r7n8df4ovs;
        boolean OoooOoO;
        synchronized (this.lock) {
            try {
                OooO0oo();
                try {
                    r7n8df4ovs = this.invalidations;
                    this.invalidations = new R7N8DF4OVS();
                    OooOOo0();
                    OoooOoO = this.composer.OoooOoO(r7n8df4ovs);
                    if (!OoooOoO) {
                        OooO();
                    }
                } catch (Exception e) {
                    this.invalidations = r7n8df4ovs;
                    throw e;
                } catch (Exception e2) {
                    R7N8DF4OVS();
                    throw e2;
                } catch (Throwable th) {
                    if (!this.abandonSet.isEmpty()) {
                        new C3003OooO0o(this.abandonSet).HISPj7KHQ7();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return OoooOoO;
    }

    public final void OooOo0O(Object obj) {
        synchronized (this.lock) {
            try {
                OooOOOO(obj);
                Object Wja3o2vx62 = this.derivedStates.DxDJysLV5r().Wja3o2vx62(obj);
                if (Wja3o2vx62 != null) {
                    if (Wja3o2vx62 instanceof C0781OooOO0O) {
                        C0781OooOO0O oooOO0O = (C0781OooOO0O) Wja3o2vx62;
                        Object[] objArr = oooOO0O.Wja3o2vx62;
                        long[] jArr = oooOO0O.HISPj7KHQ7;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            OooOOOO((SJowARcXwM) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    }
                                }
                                if (i == length) {
                                    break;
                                }
                                i++;
                            }
                        }
                    } else {
                        OooOOOO((SJowARcXwM) Wja3o2vx62);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } finally {
            }
        }
    }

    public final void OooOo0o(SJowARcXwM sJowARcXwM) {
        if (!this.observations.eyd3OXAZgV(sJowARcXwM)) {
            this.derivedStates.cWbN6pumKk(sJowARcXwM);
        }
    }

    public final void OyIbF7L6XB() {
        synchronized (this.lock) {
            try {
                OooO00o(this.changes);
                OooO();
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                try {
                    R7N8DF4OVS();
                    throw e;
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable th2) {
                if (!this.abandonSet.isEmpty()) {
                    new C3003OooO0o(this.abandonSet).HISPj7KHQ7();
                }
                throw th2;
            }
        }
    }

    public final void R7N8DF4OVS() {
        this.pendingModifications.set((Object) null);
        this.changes.Wja3o2vx62();
        this.lateChanges.Wja3o2vx62();
        if (!this.abandonSet.isEmpty()) {
            new C3003OooO0o(this.abandonSet).HISPj7KHQ7();
        }
    }

    public final void SJowARcXwM(Set set, boolean z) {
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        long j;
        int i3;
        boolean z2;
        Object[] objArr;
        Object[] objArr2;
        String str;
        long[] jArr3;
        int i4;
        String str2;
        long[] jArr4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        Object[] objArr3;
        long[] jArr5;
        Object[] objArr4;
        long[] jArr6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Set set2 = set;
        boolean z4 = z;
        char c = 7;
        long j2 = -9187201950435737472L;
        int i15 = 8;
        if (set2 instanceof androidx.compose.runtime.collection.HISPj7KHQ7) {
            Wja3o2vx62 HISPj7KHQ7 = ((androidx.compose.runtime.collection.HISPj7KHQ7) set2).HISPj7KHQ7();
            Object[] objArr5 = HISPj7KHQ7.Wja3o2vx62;
            long[] jArr7 = HISPj7KHQ7.HISPj7KHQ7;
            int length = jArr7.length - 2;
            if (length >= 0) {
                int i16 = 0;
                while (true) {
                    long j3 = jArr7[i16];
                    if ((((~j3) << c) & j3 & j2) != j2) {
                        int i17 = 8 - ((~(i16 - length)) >>> 31);
                        int i18 = 0;
                        while (i18 < i17) {
                            if ((j3 & 255) < 128) {
                                Object obj = objArr5[(i16 << 3) + i18];
                                if (obj instanceof C0346OooO0Oo) {
                                    ((C0346OooO0Oo) obj).OooO((Object) null);
                                } else {
                                    cWbN6pumKk(obj, z4);
                                    Object Wja3o2vx62 = this.derivedStates.DxDJysLV5r().Wja3o2vx62(obj);
                                    if (Wja3o2vx62 != null) {
                                        if (Wja3o2vx62 instanceof C0781OooOO0O) {
                                            C0781OooOO0O oooOO0O = (C0781OooOO0O) Wja3o2vx62;
                                            Object[] objArr6 = oooOO0O.Wja3o2vx62;
                                            long[] jArr8 = oooOO0O.HISPj7KHQ7;
                                            int length2 = jArr8.length - 2;
                                            if (length2 >= 0) {
                                                i10 = length;
                                                i13 = i16;
                                                int i19 = 0;
                                                while (true) {
                                                    long j4 = jArr8[i19];
                                                    i12 = i17;
                                                    i11 = i18;
                                                    if ((((~j4) << c) & j4 & -9187201950435737472L) != -9187201950435737472L) {
                                                        int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                                        for (int i21 = 0; i21 < i20; i21++) {
                                                            if ((j4 & 255) < 128) {
                                                                cWbN6pumKk((SJowARcXwM) objArr6[(i19 << 3) + i21], z4);
                                                            }
                                                            j4 >>= 8;
                                                        }
                                                        if (i20 != 8) {
                                                            break;
                                                        }
                                                    }
                                                    if (i19 == length2) {
                                                        break;
                                                    }
                                                    i19++;
                                                    i17 = i12;
                                                    i18 = i11;
                                                    c = 7;
                                                }
                                            }
                                        } else {
                                            i12 = i17;
                                            i11 = i18;
                                            i10 = length;
                                            i13 = i16;
                                            cWbN6pumKk((SJowARcXwM) Wja3o2vx62, z4);
                                        }
                                        i14 = 8;
                                    }
                                }
                                i12 = i17;
                                i11 = i18;
                                i10 = length;
                                i13 = i16;
                                i14 = 8;
                            } else {
                                i12 = i17;
                                i11 = i18;
                                i10 = length;
                                i13 = i16;
                                i14 = i15;
                            }
                            j3 >>= i14;
                            i18 = i11 + 1;
                            length = i10;
                            i15 = i14;
                            i16 = i13;
                            i17 = i12;
                            c = 7;
                        }
                        int i22 = length;
                        i9 = i16;
                        if (i17 != i15) {
                            break;
                        }
                        length = i22;
                    } else {
                        i9 = i16;
                    }
                    if (i9 == length) {
                        break;
                    }
                    i16 = i9 + 1;
                    c = 7;
                    j2 = -9187201950435737472L;
                    i15 = 8;
                }
            }
        } else {
            for (Object next : set2) {
                if (next instanceof C0346OooO0Oo) {
                    ((C0346OooO0Oo) next).OooO((Object) null);
                } else {
                    cWbN6pumKk(next, z4);
                    Object Wja3o2vx622 = this.derivedStates.DxDJysLV5r().Wja3o2vx62(next);
                    if (Wja3o2vx622 != null) {
                        if (Wja3o2vx622 instanceof C0781OooOO0O) {
                            C0781OooOO0O oooOO0O2 = (C0781OooOO0O) Wja3o2vx622;
                            Object[] objArr7 = oooOO0O2.Wja3o2vx62;
                            long[] jArr9 = oooOO0O2.HISPj7KHQ7;
                            int length3 = jArr9.length - 2;
                            if (length3 >= 0) {
                                int i23 = 0;
                                while (true) {
                                    long j5 = jArr9[i23];
                                    if ((((~j5) << 7) & j5 & -9187201950435737472L) != -9187201950435737472L) {
                                        int i24 = 8 - ((~(i23 - length3)) >>> 31);
                                        for (int i25 = 0; i25 < i24; i25++) {
                                            if ((j5 & 255) < 128) {
                                                cWbN6pumKk((SJowARcXwM) objArr7[(i23 << 3) + i25], z4);
                                            }
                                            j5 >>= 8;
                                        }
                                        if (i24 != 8) {
                                            break;
                                        }
                                    }
                                    if (i23 == length3) {
                                        break;
                                    }
                                    i23++;
                                }
                            }
                        } else {
                            cWbN6pumKk((SJowARcXwM) Wja3o2vx622, z4);
                        }
                    }
                }
            }
        }
        C0781OooOO0O oooOO0O3 = this.conditionallyInvalidatedScopes;
        C0781OooOO0O oooOO0O4 = this.invalidatedScopes;
        String str3 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        if (!z4 || !oooOO0O3.eyd3OXAZgV()) {
            String str4 = str3;
            if (oooOO0O4.eyd3OXAZgV()) {
                C0771OooO DxDJysLV5r = this.observations.DxDJysLV5r();
                long[] jArr10 = DxDJysLV5r.HISPj7KHQ7;
                int length4 = jArr10.length - 2;
                if (length4 >= 0) {
                    int i26 = 0;
                    while (true) {
                        long j6 = jArr10[i26];
                        if ((((~j6) << 7) & j6 & -9187201950435737472L) != -9187201950435737472L) {
                            int i27 = 8 - ((~(i26 - length4)) >>> 31);
                            int i28 = 0;
                            while (i28 < i27) {
                                if ((j6 & 255) < 128) {
                                    int i29 = (i26 << 3) + i28;
                                    Object obj2 = DxDJysLV5r.Wja3o2vx62[i29];
                                    Object obj3 = DxDJysLV5r.eyd3OXAZgV[i29];
                                    if (obj3 instanceof C0781OooOO0O) {
                                        String str5 = str4;
                                        C8255OooO0o0.OooOO0O(obj3, str5);
                                        C0781OooOO0O oooOO0O5 = (C0781OooOO0O) obj3;
                                        Object[] objArr8 = oooOO0O5.Wja3o2vx62;
                                        long[] jArr11 = oooOO0O5.HISPj7KHQ7;
                                        int length5 = jArr11.length - 2;
                                        jArr2 = jArr10;
                                        if (length5 >= 0) {
                                            str4 = str5;
                                            i3 = i27;
                                            int i30 = 0;
                                            while (true) {
                                                long j7 = jArr11[i30];
                                                i2 = i26;
                                                j = j6;
                                                if ((((~j7) << 7) & j7 & -9187201950435737472L) != -9187201950435737472L) {
                                                    int i31 = 8 - ((~(i30 - length5)) >>> 31);
                                                    int i32 = 0;
                                                    while (i32 < i31) {
                                                        if ((j7 & 255) < 128) {
                                                            int i33 = (i30 << 3) + i32;
                                                            objArr2 = objArr8;
                                                            if (oooOO0O4.HISPj7KHQ7((C0346OooO0Oo) objArr8[i33])) {
                                                                oooOO0O5.OooO0O0(i33);
                                                            }
                                                        } else {
                                                            objArr2 = objArr8;
                                                        }
                                                        j7 >>= 8;
                                                        i32++;
                                                        objArr8 = objArr2;
                                                    }
                                                    objArr = objArr8;
                                                    if (i31 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    objArr = objArr8;
                                                }
                                                if (i30 == length5) {
                                                    break;
                                                }
                                                i30++;
                                                i26 = i2;
                                                j6 = j;
                                                objArr8 = objArr;
                                            }
                                        } else {
                                            i2 = i26;
                                            j = j6;
                                            str4 = str5;
                                            i3 = i27;
                                        }
                                        z2 = oooOO0O5.Wja3o2vx62();
                                    } else {
                                        jArr2 = jArr10;
                                        i2 = i26;
                                        j = j6;
                                        i3 = i27;
                                        C8255OooO0o0.OooOO0O(obj3, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                        z2 = oooOO0O4.HISPj7KHQ7((C0346OooO0Oo) obj3);
                                    }
                                    if (z2) {
                                        DxDJysLV5r.SJowARcXwM(i29);
                                    }
                                } else {
                                    jArr2 = jArr10;
                                    i2 = i26;
                                    j = j6;
                                    i3 = i27;
                                }
                                j6 = j >> 8;
                                i28++;
                                i27 = i3;
                                jArr10 = jArr2;
                                i26 = i2;
                            }
                            jArr = jArr10;
                            int i34 = i26;
                            if (i27 != 8) {
                                break;
                            }
                            i = i34;
                        } else {
                            jArr = jArr10;
                            i = i26;
                        }
                        if (i == length4) {
                            break;
                        }
                        i26 = i + 1;
                        jArr10 = jArr;
                    }
                }
                OooO0Oo();
                oooOO0O4.BsUTWEAMAI();
                return;
            }
            return;
        }
        C0771OooO DxDJysLV5r2 = this.observations.DxDJysLV5r();
        long[] jArr12 = DxDJysLV5r2.HISPj7KHQ7;
        int length6 = jArr12.length - 2;
        if (length6 >= 0) {
            int i35 = 0;
            while (true) {
                long j8 = jArr12[i35];
                if ((((~j8) << 7) & j8 & -9187201950435737472L) != -9187201950435737472L) {
                    int i36 = 8 - ((~(i35 - length6)) >>> 31);
                    int i37 = 0;
                    while (i37 < i36) {
                        if ((j8 & 255) < 128) {
                            int i38 = (i35 << 3) + i37;
                            Object obj4 = DxDJysLV5r2.Wja3o2vx62[i38];
                            Object obj5 = DxDJysLV5r2.eyd3OXAZgV[i38];
                            if (obj5 instanceof C0781OooOO0O) {
                                C8255OooO0o0.OooOO0O(obj5, str3);
                                C0781OooOO0O oooOO0O6 = (C0781OooOO0O) obj5;
                                Object[] objArr9 = oooOO0O6.Wja3o2vx62;
                                jArr4 = jArr12;
                                long[] jArr13 = oooOO0O6.HISPj7KHQ7;
                                str2 = str3;
                                int length7 = jArr13.length - 2;
                                i5 = length6;
                                i6 = i35;
                                if (length7 >= 0) {
                                    int i39 = 0;
                                    while (true) {
                                        long j9 = jArr13[i39];
                                        i7 = i36;
                                        i8 = i37;
                                        if ((((~j9) << 7) & j9 & -9187201950435737472L) != -9187201950435737472L) {
                                            int i40 = 8 - ((~(i39 - length7)) >>> 31);
                                            int i41 = 0;
                                            while (i41 < i40) {
                                                if ((j9 & 255) < 128) {
                                                    jArr6 = jArr13;
                                                    int i42 = (i39 << 3) + i41;
                                                    objArr4 = objArr9;
                                                    C0346OooO0Oo oooO0Oo = (C0346OooO0Oo) objArr9[i42];
                                                    if (oooOO0O3.HISPj7KHQ7(oooO0Oo) || oooOO0O4.HISPj7KHQ7(oooO0Oo)) {
                                                        oooOO0O6.OooO0O0(i42);
                                                    }
                                                } else {
                                                    objArr4 = objArr9;
                                                    jArr6 = jArr13;
                                                }
                                                j9 >>= 8;
                                                i41++;
                                                jArr13 = jArr6;
                                                objArr9 = objArr4;
                                            }
                                            objArr3 = objArr9;
                                            jArr5 = jArr13;
                                            if (i40 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr3 = objArr9;
                                            jArr5 = jArr13;
                                        }
                                        if (i39 == length7) {
                                            break;
                                        }
                                        i39++;
                                        i36 = i7;
                                        i37 = i8;
                                        jArr13 = jArr5;
                                        objArr9 = objArr3;
                                    }
                                } else {
                                    i7 = i36;
                                    i8 = i37;
                                }
                                z3 = oooOO0O6.Wja3o2vx62();
                            } else {
                                str2 = str3;
                                jArr4 = jArr12;
                                i5 = length6;
                                i6 = i35;
                                i7 = i36;
                                i8 = i37;
                                C8255OooO0o0.OooOO0O(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                C0346OooO0Oo oooO0Oo2 = (C0346OooO0Oo) obj5;
                                z3 = oooOO0O3.HISPj7KHQ7(oooO0Oo2) || oooOO0O4.HISPj7KHQ7(oooO0Oo2);
                            }
                            if (z3) {
                                DxDJysLV5r2.SJowARcXwM(i38);
                            }
                        } else {
                            str2 = str3;
                            jArr4 = jArr12;
                            i5 = length6;
                            i6 = i35;
                            i7 = i36;
                            i8 = i37;
                        }
                        j8 >>= 8;
                        i37 = i8 + 1;
                        length6 = i5;
                        jArr12 = jArr4;
                        str3 = str2;
                        i35 = i6;
                        i36 = i7;
                    }
                    str = str3;
                    jArr3 = jArr12;
                    int i43 = length6;
                    int i44 = i35;
                    if (i36 != 8) {
                        break;
                    }
                    length6 = i43;
                    i4 = i44;
                } else {
                    str = str3;
                    jArr3 = jArr12;
                    i4 = i35;
                }
                if (i4 == length6) {
                    break;
                }
                i35 = i4 + 1;
                jArr12 = jArr3;
                str3 = str;
            }
        }
        oooOO0O3.BsUTWEAMAI();
        OooO0Oo();
    }

    public final void Wja3o2vx62(Function2 function2) {
        if (!this.disposed) {
            this.composable = function2;
            this.parent.HISPj7KHQ7(this, (HISPj7KHQ7) function2);
            return;
        }
        oOOO0O0O.o00O0O.SJowARcXwM.Oooo00o("The composition is disposed");
        throw null;
    }

    public final void cWbN6pumKk(Object obj, boolean z) {
        Object obj2 = obj;
        Object Wja3o2vx62 = this.observations.DxDJysLV5r().Wja3o2vx62(obj2);
        if (Wja3o2vx62 == null) {
            return;
        }
        if (Wja3o2vx62 instanceof C0781OooOO0O) {
            C0781OooOO0O oooOO0O = (C0781OooOO0O) Wja3o2vx62;
            Object[] objArr = oooOO0O.Wja3o2vx62;
            long[] jArr = oooOO0O.HISPj7KHQ7;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                C0346OooO0Oo oooO0Oo = (C0346OooO0Oo) objArr[(i << 3) + i3];
                                if (!this.observationsProcessed.R7N8DF4OVS(obj2, oooO0Oo) && oooO0Oo.OooO(obj2) != InvalidationResult.IGNORED) {
                                    if (!oooO0Oo.OooOO0() || z) {
                                        this.invalidatedScopes.DxDJysLV5r(oooO0Oo);
                                    } else {
                                        this.conditionallyInvalidatedScopes.DxDJysLV5r(oooO0Oo);
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            return;
                        }
                    }
                    if (i != length) {
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } else {
            C0346OooO0Oo oooO0Oo2 = (C0346OooO0Oo) Wja3o2vx62;
            if (!this.observationsProcessed.R7N8DF4OVS(obj2, oooO0Oo2) && oooO0Oo2.OooO(obj2) != InvalidationResult.IGNORED) {
                if (!oooO0Oo2.OooOO0() || z) {
                    this.invalidatedScopes.DxDJysLV5r(oooO0Oo2);
                } else {
                    this.conditionallyInvalidatedScopes.DxDJysLV5r(oooO0Oo2);
                }
            }
        }
    }

    public final void dispose() {
        C3066o00o0O OooOOO0;
        synchronized (this.lock) {
            try {
                if (!this.composer.o000oOoO()) {
                    if (!this.disposed) {
                        this.disposed = true;
                        this.composable = eyd3OXAZgV.Wja3o2vx62;
                        C2960HISPj7KHQ7 Oooo0oo = this.composer.Oooo0oo();
                        if (Oooo0oo != null) {
                            OooO00o(Oooo0oo);
                        }
                        boolean z = this.slotTable.OooO0o0() > 0;
                        if (z || (!this.abandonSet.isEmpty())) {
                            C3003OooO0o oooO0o = new C3003OooO0o(this.abandonSet);
                            if (z) {
                                this.applier.getClass();
                                OooOOO0 = this.slotTable.OooOOO0();
                                C3000OooO0O0.OooO0OO(OooOOO0, oooO0o);
                                Unit unit = Unit.INSTANCE;
                                OooOOO0.OooOO0o(true);
                                this.applier.clear();
                                this.applier.BsUTWEAMAI();
                                oooO0o.Wja3o2vx62();
                            }
                            oooO0o.HISPj7KHQ7();
                        }
                        this.composer.OooOo00();
                    }
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    oOOO0O0O.o00O0O.SJowARcXwM.Oooo00o("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.parent.OooO0oo(this);
    }

    public final InvalidationResult eyd3OXAZgV(C0346OooO0Oo oooO0Oo, Object obj) {
        C3005OooO0oO oooO0oO;
        if (oooO0Oo.OooO00o()) {
            oooO0Oo.OooOOo(true);
        }
        C3060Wja3o2vx62 SJowARcXwM = oooO0Oo.SJowARcXwM();
        if (SJowARcXwM == null || !SJowARcXwM.Wja3o2vx62()) {
            return InvalidationResult.IGNORED;
        }
        if (this.slotTable.OooOOO(SJowARcXwM)) {
            return !oooO0Oo.OyIbF7L6XB() ? InvalidationResult.IGNORED : OooOOO(oooO0Oo, SJowARcXwM, obj);
        }
        synchronized (this.lock) {
            oooO0oO = this.invalidationDelegate;
        }
        return (oooO0oO == null || !oooO0oO.composer.o000oOoO() || !oooO0oO.composer.o0OO00O(oooO0Oo, obj)) ? InvalidationResult.IGNORED : InvalidationResult.IMMINENT;
    }

    public final boolean isDisposed() {
        return this.disposed;
    }
}
