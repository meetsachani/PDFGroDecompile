package androidx.compose.runtime.snapshots;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000000.OooOO0;
import oOOO0O0O.o000000.SJowARcXwM;
import oOOO0O0O.o000000.Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class HISPj7KHQ7 extends Wja3o2vx62 {
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public HISPj7KHQ7(int r4, androidx.compose.runtime.snapshots.Wja3o2vx62 r5) {
        /*
            r3 = this;
            java.lang.Object r0 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO()
            monitor-enter(r0)
            java.util.List r1 = androidx.compose.runtime.snapshots.eyd3OXAZgV.globalWriteObservers     // Catch:{ all -> 0x0017 }
            java.lang.Object r2 = oOOO0O0O.oO0oO0.OooOO0.o0000o0(r1)     // Catch:{ all -> 0x0017 }
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch:{ all -> 0x0017 }
            if (r2 != 0) goto L_0x0019
            androidx.compose.runtime.snapshots.GlobalSnapshot$1$1$1 r2 = new androidx.compose.runtime.snapshots.GlobalSnapshot$1$1$1     // Catch:{ all -> 0x0017 }
            r2.<init>(r1)     // Catch:{ all -> 0x0017 }
            goto L_0x0019
        L_0x0017:
            r4 = move-exception
            goto L_0x001f
        L_0x0019:
            monitor-exit(r0)
            r0 = 0
            r3.<init>(r4, r5, r0, r2)
            return
        L_0x001f:
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.HISPj7KHQ7.<init>(int, androidx.compose.runtime.snapshots.Wja3o2vx62):void");
    }

    public final void DxDJysLV5r() {
        synchronized (eyd3OXAZgV.OooOOO()) {
            OooO0oo();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void OooO0Oo() {
        OooOO0.Wja3o2vx62();
        throw null;
    }

    public final void OooO0o() {
        eyd3OXAZgV.HISPj7KHQ7();
    }

    public final void OooO0o0() {
        OooOO0.Wja3o2vx62();
        throw null;
    }

    public final SJowARcXwM OooOOOO(Function1 function1) {
        return (SJowARcXwM) eyd3OXAZgV.OooO0oo(new SnapshotKt$takeNewSnapshot$1(new GlobalSnapshot$takeNestedSnapshot$1(function1)));
    }

    public final C5505OooOOO0 OooOOoo() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot".toString());
    }

    public final Wja3o2vx62 Oooo000(Function1 function1, Function1 function12) {
        return (Wja3o2vx62) ((SJowARcXwM) eyd3OXAZgV.OooO0oo(new SnapshotKt$takeNewSnapshot$1(new GlobalSnapshot$takeNestedMutableSnapshot$1(function1, function12))));
    }
}
