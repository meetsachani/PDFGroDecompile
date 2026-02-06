package oOOO0O0O.o000000;

import androidx.compose.runtime.snapshots.Wja3o2vx62;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o000000.OooOo0o  reason: case insensitive filesystem */
public final class C1078OooOo0o extends Wja3o2vx62 {
    private final boolean mergeParentObservers;
    private final boolean ownsParentSnapshot;
    private final Wja3o2vx62 parentSnapshot;
    private Function1<Object, Unit> readObserver;
    private final long threadId;
    private Function1<Object, Unit> writeObserver;

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r1 = r3.SJowARcXwM();
     */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1078OooOo0o(oOOO0O0O.o000000.Wja3o2vx62 r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function1 r5, boolean r6, boolean r7) {
        /*
            r2 = this;
            androidx.compose.runtime.snapshots.Wja3o2vx62 r0 = androidx.compose.runtime.snapshots.Wja3o2vx62.EMPTY
            if (r3 == 0) goto L_0x000c
            kotlin.jvm.functions.Function1 r1 = r3.SJowARcXwM()
            if (r1 != 0) goto L_0x001a
        L_0x000c:
            java.util.concurrent.atomic.AtomicReference r1 = androidx.compose.runtime.snapshots.eyd3OXAZgV.currentGlobalSnapshot
            java.lang.Object r1 = r1.get()
            androidx.compose.runtime.snapshots.HISPj7KHQ7 r1 = (androidx.compose.runtime.snapshots.HISPj7KHQ7) r1
            kotlin.jvm.functions.Function1 r1 = r1.SJowARcXwM()
        L_0x001a:
            kotlin.jvm.functions.Function1 r4 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOOO(r4, r1, r6)
            if (r3 == 0) goto L_0x0026
            kotlin.jvm.functions.Function1 r1 = r3.OooO0O0()
            if (r1 != 0) goto L_0x0034
        L_0x0026:
            java.util.concurrent.atomic.AtomicReference r1 = androidx.compose.runtime.snapshots.eyd3OXAZgV.currentGlobalSnapshot
            java.lang.Object r1 = r1.get()
            androidx.compose.runtime.snapshots.HISPj7KHQ7 r1 = (androidx.compose.runtime.snapshots.HISPj7KHQ7) r1
            kotlin.jvm.functions.Function1 r1 = r1.OooO0O0()
        L_0x0034:
            kotlin.jvm.functions.Function1 r5 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OyIbF7L6XB(r5, r1)
            r1 = 0
            r2.<init>(r1, r0, r4, r5)
            r2.parentSnapshot = r3
            r2.mergeParentObservers = r6
            r2.ownsParentSnapshot = r7
            kotlin.jvm.functions.Function1 r3 = super.SJowARcXwM()
            r2.readObserver = r3
            kotlin.jvm.functions.Function1 r3 = super.OooO0O0()
            r2.writeObserver = r3
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            long r3 = r3.getId()
            r2.threadId = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000000.C1078OooOo0o.<init>(oOOO0O0O.o000000.Wja3o2vx62, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, boolean):void");
    }

    public final void DxDJysLV5r() {
        Wja3o2vx62 wja3o2vx62;
        OooOO0O();
        if (this.ownsParentSnapshot && (wja3o2vx62 = this.parentSnapshot) != null) {
            wja3o2vx62.DxDJysLV5r();
        }
    }

    public final int OooO00o() {
        return Oooo00O().OooO00o();
    }

    public final Function1 OooO0O0() {
        return this.writeObserver;
    }

    public final void OooO0Oo() {
        OooOO0.Wja3o2vx62();
        throw null;
    }

    public final void OooO0o() {
        Oooo00O().OooO0o();
    }

    public final void OooO0o0() {
        OooOO0.Wja3o2vx62();
        throw null;
    }

    public final void OooO0oO(C1073OooOOo oooOOo) {
        Oooo00O().OooO0oO(oooOOo);
    }

    public final void OooOO0o(int i) {
        OooOO0.Wja3o2vx62();
        throw null;
    }

    public final void OooOOO(int i) {
        Oooo00O().OooOOO(i);
    }

    public final void OooOOO0(Wja3o2vx62 wja3o2vx62) {
        OooOO0.Wja3o2vx62();
        throw null;
    }

    public final SJowARcXwM OooOOOO(Function1 function1) {
        Function1 OooOOOO = eyd3OXAZgV.OooOOOO(function1, this.readObserver, true);
        return !this.mergeParentObservers ? eyd3OXAZgV.OooOO0(Oooo00O().OooOOOO((Function1) null), OooOOOO, true) : Oooo00O().OooOOOO(OooOOOO);
    }

    public final C5505OooOOO0 OooOOoo() {
        return Oooo00O().OooOOoo();
    }

    public final Function1 OooOo() {
        return this.readObserver;
    }

    public final C0781OooOO0O OooOo0() {
        return Oooo00O().OooOo0();
    }

    public final void OooOooo(C0781OooOO0O oooOO0O) {
        OooOO0.Wja3o2vx62();
        throw null;
    }

    public final void Oooo0(Function1 function1) {
        this.readObserver = function1;
    }

    public final Wja3o2vx62 Oooo000(Function1 function1, Function1 function12) {
        Function1 OooOOOO = eyd3OXAZgV.OooOOOO(function1, this.readObserver, true);
        Function1 OyIbF7L6XB = eyd3OXAZgV.OyIbF7L6XB(function12, this.writeObserver);
        return !this.mergeParentObservers ? new C1078OooOo0o(Oooo00O().Oooo000((Function1) null, OyIbF7L6XB), OooOOOO, OyIbF7L6XB, false, true) : Oooo00O().Oooo000(OooOOOO, OyIbF7L6XB);
    }

    public final Wja3o2vx62 Oooo00O() {
        Wja3o2vx62 wja3o2vx62 = this.parentSnapshot;
        return wja3o2vx62 == null ? (Wja3o2vx62) eyd3OXAZgV.currentGlobalSnapshot.get() : wja3o2vx62;
    }

    public final long Oooo00o() {
        return this.threadId;
    }

    public final void Oooo0O0(Function1 function1) {
        this.writeObserver = function1;
    }

    public final boolean OyIbF7L6XB() {
        return Oooo00O().OyIbF7L6XB();
    }

    public final int R7N8DF4OVS() {
        return Oooo00O().R7N8DF4OVS();
    }

    public final Function1 SJowARcXwM() {
        return this.readObserver;
    }

    public final Wja3o2vx62 cWbN6pumKk() {
        return Oooo00O().cWbN6pumKk();
    }
}
