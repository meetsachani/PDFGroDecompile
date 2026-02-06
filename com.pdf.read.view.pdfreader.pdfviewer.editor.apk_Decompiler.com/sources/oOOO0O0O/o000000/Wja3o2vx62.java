package oOOO0O0O.o000000;

import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.OoooOo0.C0788OooOOo0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class Wja3o2vx62 extends SJowARcXwM {
    private static final HISPj7KHQ7 Companion = new Object();
    private static final int[] EmptyIntArray = new int[0];
    private boolean applied;
    private List<? extends C1073OooOOo> merged;
    private C0781OooOO0O modified;
    private androidx.compose.runtime.snapshots.Wja3o2vx62 previousIds = androidx.compose.runtime.snapshots.Wja3o2vx62.EMPTY;
    private int[] previousPinnedSnapshots = EmptyIntArray;
    private final Function1<Object, Unit> readObserver;
    private int snapshots = 1;
    private int writeCount;
    private final Function1<Object, Unit> writeObserver;

    public Wja3o2vx62(int i, androidx.compose.runtime.snapshots.Wja3o2vx62 wja3o2vx62, Function1 function1, Function1 function12) {
        super(i, wja3o2vx62);
        this.readObserver = function1;
        this.writeObserver = function12;
    }

    public void DxDJysLV5r() {
        if (!BsUTWEAMAI()) {
            super.DxDJysLV5r();
            OooO0o0();
        }
    }

    public final void OooO() {
        for (int OooOoO0 : this.previousPinnedSnapshots) {
            eyd3OXAZgV.OooOoO0(OooOoO0);
        }
        OooO0oo();
    }

    public int OooO00o() {
        return this.writeCount;
    }

    public Function1 OooO0O0() {
        return this.writeObserver;
    }

    public void OooO0Oo() {
        this.snapshots++;
    }

    public void OooO0o() {
        if (!this.applied && !BsUTWEAMAI()) {
            OooOOo();
        }
    }

    public void OooO0o0() {
        int i = this.snapshots;
        if (i > 0) {
            int i2 = i - 1;
            this.snapshots = i2;
            if (i2 == 0 && !this.applied) {
                C0781OooOO0O OooOo0 = OooOo0();
                if (OooOo0 != null) {
                    if (true ^ this.applied) {
                        OooOooo((C0781OooOO0O) null);
                        int R7N8DF4OVS = R7N8DF4OVS();
                        Object[] objArr = OooOo0.Wja3o2vx62;
                        long[] jArr = OooOo0.HISPj7KHQ7;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i3 = 0;
                            while (true) {
                                long j = jArr[i3];
                                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                                    for (int i5 = 0; i5 < i4; i5++) {
                                        if ((255 & j) < 128) {
                                            for (OooOo00 BsUTWEAMAI = ((C1073OooOOo) objArr[(i3 << 3) + i5]).BsUTWEAMAI(); BsUTWEAMAI != null; BsUTWEAMAI = BsUTWEAMAI.eyd3OXAZgV()) {
                                                if (BsUTWEAMAI.DxDJysLV5r() == R7N8DF4OVS || OooOO0.o00000(this.previousIds, Integer.valueOf(BsUTWEAMAI.DxDJysLV5r()))) {
                                                    BsUTWEAMAI.R7N8DF4OVS(0);
                                                }
                                            }
                                        }
                                        j >>= 8;
                                    }
                                    if (i4 != 8) {
                                        break;
                                    }
                                }
                                if (i3 == length) {
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else {
                        SJowARcXwM.Oooo00o("Unsupported operation on a snapshot that has been applied");
                        throw null;
                    }
                }
                Wja3o2vx62();
                return;
            }
            return;
        }
        SJowARcXwM.Oooo00O("no pending nested snapshots");
        throw null;
    }

    public void OooO0oO(C1073OooOOo oooOOo) {
        C0781OooOO0O OooOo0 = OooOo0();
        if (OooOo0 == null) {
            int i = C0788OooOOo0.HISPj7KHQ7;
            OooOo0 = new C0781OooOO0O();
            OooOooo(OooOo0);
        }
        OooOo0.DxDJysLV5r(oooOOo);
    }

    public void OooOOO(int i) {
        this.writeCount = i;
    }

    public SJowARcXwM OooOOOO(Function1 function1) {
        DxDJysLV5r dxDJysLV5r;
        OooOOo0();
        if (!this.applied || this.pinningTrackingHandle >= 0) {
            int R7N8DF4OVS = R7N8DF4OVS();
            OooOoO(R7N8DF4OVS());
            synchronized (eyd3OXAZgV.OooOOO()) {
                int R7N8DF4OVS2 = eyd3OXAZgV.nextSnapshotId;
                eyd3OXAZgV.nextSnapshotId = R7N8DF4OVS2 + 1;
                eyd3OXAZgV.openSnapshots = eyd3OXAZgV.openSnapshots.OooO0o0(R7N8DF4OVS2);
                dxDJysLV5r = new DxDJysLV5r(R7N8DF4OVS2, eyd3OXAZgV.OooO0oO(cWbN6pumKk(), R7N8DF4OVS + 1, R7N8DF4OVS2), eyd3OXAZgV.OooOOOO(function1, SJowARcXwM(), true), this);
            }
            if (!this.applied && !BsUTWEAMAI()) {
                int R7N8DF4OVS3 = R7N8DF4OVS();
                synchronized (eyd3OXAZgV.OooOOO()) {
                    int R7N8DF4OVS4 = eyd3OXAZgV.nextSnapshotId;
                    eyd3OXAZgV.nextSnapshotId = R7N8DF4OVS4 + 1;
                    OooOO0o(R7N8DF4OVS4);
                    eyd3OXAZgV.openSnapshots = eyd3OXAZgV.openSnapshots.OooO0o0(R7N8DF4OVS());
                    Unit unit = Unit.INSTANCE;
                }
                OooOOO0(eyd3OXAZgV.OooO0oO(cWbN6pumKk(), R7N8DF4OVS3 + 1, R7N8DF4OVS()));
            }
            return dxDJysLV5r;
        }
        SJowARcXwM.Oooo00o("Unsupported operation on a disposed or applied snapshot");
        throw null;
    }

    public final void OooOOo() {
        OooOoO(R7N8DF4OVS());
        Unit unit = Unit.INSTANCE;
        if (!this.applied && !BsUTWEAMAI()) {
            int R7N8DF4OVS = R7N8DF4OVS();
            synchronized (eyd3OXAZgV.OooOOO()) {
                int R7N8DF4OVS2 = eyd3OXAZgV.nextSnapshotId;
                eyd3OXAZgV.nextSnapshotId = R7N8DF4OVS2 + 1;
                OooOO0o(R7N8DF4OVS2);
                eyd3OXAZgV.openSnapshots = eyd3OXAZgV.openSnapshots.OooO0o0(R7N8DF4OVS());
            }
            OooOOO0(eyd3OXAZgV.OooO0oO(cWbN6pumKk(), R7N8DF4OVS + 1, R7N8DF4OVS()));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a9, code lost:
        r1.applied = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00ab, code lost:
        if (r4 == null) goto L_0x00cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00ad, code lost:
        r7 = new androidx.compose.runtime.collection.HISPj7KHQ7(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00b7, code lost:
        if ((!r7.isEmpty()) == false) goto L_0x00cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b9, code lost:
        r8 = r5.size();
        r9 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00be, code lost:
        if (r9 >= r8) goto L_0x00cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00c0, code lost:
        ((kotlin.jvm.functions.Function2) r5.get(r9)).invoke(r7, r1);
        r9 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00cb, code lost:
        if (r2 == null) goto L_0x00ea;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00d1, code lost:
        if (r2.eyd3OXAZgV() == false) goto L_0x00ea;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d3, code lost:
        r7 = new androidx.compose.runtime.collection.HISPj7KHQ7(r2);
        r8 = r5.size();
        r9 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00dd, code lost:
        if (r9 >= r8) goto L_0x00ea;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00df, code lost:
        ((kotlin.jvm.functions.Function2) r5.get(r9)).invoke(r7, r1);
        r9 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ea, code lost:
        r5 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00ee, code lost:
        monitor-enter(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        OooO();
        androidx.compose.runtime.snapshots.eyd3OXAZgV.OooO();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00ff, code lost:
        if (r4 == null) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        r15 = r4.Wja3o2vx62;
        r4 = r4.HISPj7KHQ7;
        r6 = r4.length - 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0108, code lost:
        if (r6 < 0) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x010a, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x010b, code lost:
        r0 = r4[r3];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0113, code lost:
        if (((((~r0) << 7) & r0) & -9187201950435737472L) == -9187201950435737472L) goto L_0x0144;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0115, code lost:
        r7 = 8 - ((~(r3 - r6)) >>> 31);
        r8 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x011d, code lost:
        if (r8 >= r7) goto L_0x013f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0125, code lost:
        if ((r0 & 255) >= 128) goto L_0x0139;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0127, code lost:
        androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOo0((oOOO0O0O.o000000.C1073OooOOo) r15[(r3 << 3) + r8]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0133, code lost:
        r1 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0137, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0139, code lost:
        r0 = r0 >> 8;
        r8 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0141, code lost:
        if (r7 != 8) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0146, code lost:
        if (r3 == r6) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0148, code lost:
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x014b, code lost:
        if (r2 == null) goto L_0x0195;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x014d, code lost:
        r0 = r2.Wja3o2vx62;
        r1 = r2.HISPj7KHQ7;
        r2 = r1.length - 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0154, code lost:
        if (r2 < 0) goto L_0x0195;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0156, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0157, code lost:
        r6 = r1[r3];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0160, code lost:
        if (((((~r6) << 7) & r6) & -9187201950435737472L) == -9187201950435737472L) goto L_0x018c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0162, code lost:
        r4 = 8 - ((~(r3 - r2)) >>> 31);
        r8 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x016a, code lost:
        if (r8 >= r4) goto L_0x0184;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0174, code lost:
        if ((r6 & 255) >= 128) goto L_0x0180;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0176, code lost:
        androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOo0((oOOO0O0O.o000000.C1073OooOOo) r0[(r3 << 3) + r8]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0180, code lost:
        r6 = r6 >> 8;
        r8 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0184, code lost:
        r15 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0189, code lost:
        if (r4 != 8) goto L_0x0195;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x018c, code lost:
        r15 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0191, code lost:
        if (r3 == r2) goto L_0x0195;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0193, code lost:
        r3 = r3 + r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0195, code lost:
        r1 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:?, code lost:
        r0 = r1.merged;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0199, code lost:
        if (r0 == null) goto L_0x01b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x019b, code lost:
        r2 = r0.size();
        r6 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01a0, code lost:
        if (r6 >= r2) goto L_0x01b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01a2, code lost:
        androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOo0((oOOO0O0O.o000000.C1073OooOOo) r0.get(r6));
        r6 = r6 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01ae, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01b0, code lost:
        r1.merged = null;
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01b5, code lost:
        monitor-exit(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01b8, code lost:
        return oOOO0O0O.o000000.OooO00o.HISPj7KHQ7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01b9, code lost:
        monitor-exit(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x01ba, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.o0OoooOo.C5505OooOOO0 OooOOoo() {
        /*
            r21 = this;
            r1 = r21
            r0 = 1
            oOOO0O0O.OoooOo0.OooOO0O r2 = r21.OooOo0()
            r3 = 0
            if (r2 == 0) goto L_0x002f
            java.util.concurrent.atomic.AtomicReference r4 = androidx.compose.runtime.snapshots.eyd3OXAZgV.currentGlobalSnapshot
            java.lang.Object r4 = r4.get()
            oOOO0O0O.o000000.Wja3o2vx62 r4 = (oOOO0O0O.o000000.Wja3o2vx62) r4
            androidx.compose.runtime.snapshots.Wja3o2vx62 r5 = androidx.compose.runtime.snapshots.eyd3OXAZgV.openSnapshots
            java.util.concurrent.atomic.AtomicReference r6 = androidx.compose.runtime.snapshots.eyd3OXAZgV.currentGlobalSnapshot
            java.lang.Object r6 = r6.get()
            androidx.compose.runtime.snapshots.HISPj7KHQ7 r6 = (androidx.compose.runtime.snapshots.HISPj7KHQ7) r6
            int r6 = r6.R7N8DF4OVS()
            androidx.compose.runtime.snapshots.Wja3o2vx62 r5 = r5.OooO00o(r6)
            java.util.HashMap r4 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooO00o(r4, r1, r5)
            goto L_0x0030
        L_0x002f:
            r4 = r3
        L_0x0030:
            kotlin.collections.EmptyList r5 = kotlin.collections.EmptyList.INSTANCE
            java.lang.Object r6 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO()
            monitor-enter(r6)
            androidx.compose.runtime.snapshots.eyd3OXAZgV.OooO0o(r21)     // Catch:{ all -> 0x007f }
            if (r2 == 0) goto L_0x0082
            int r7 = r2.DxDJysLV5r     // Catch:{ all -> 0x007f }
            if (r7 != 0) goto L_0x0041
            goto L_0x0082
        L_0x0041:
            java.util.concurrent.atomic.AtomicReference r5 = androidx.compose.runtime.snapshots.eyd3OXAZgV.currentGlobalSnapshot     // Catch:{ all -> 0x007f }
            java.lang.Object r5 = r5.get()     // Catch:{ all -> 0x007f }
            androidx.compose.runtime.snapshots.HISPj7KHQ7 r5 = (androidx.compose.runtime.snapshots.HISPj7KHQ7) r5     // Catch:{ all -> 0x007f }
            int r7 = androidx.compose.runtime.snapshots.eyd3OXAZgV.nextSnapshotId     // Catch:{ all -> 0x007f }
            androidx.compose.runtime.snapshots.Wja3o2vx62 r8 = androidx.compose.runtime.snapshots.eyd3OXAZgV.openSnapshots     // Catch:{ all -> 0x007f }
            int r9 = r5.R7N8DF4OVS()     // Catch:{ all -> 0x007f }
            androidx.compose.runtime.snapshots.Wja3o2vx62 r8 = r8.OooO00o(r9)     // Catch:{ all -> 0x007f }
            oOOO0O0O.o0OoooOo.OooOOO0 r4 = r1.OooOoO0(r7, r4, r8)     // Catch:{ all -> 0x007f }
            oOOO0O0O.o000000.OooO00o r7 = oOOO0O0O.o000000.OooO00o.HISPj7KHQ7     // Catch:{ all -> 0x007f }
            boolean r7 = r4.equals(r7)     // Catch:{ all -> 0x007f }
            if (r7 != 0) goto L_0x0069
            monitor-exit(r6)
            return r4
        L_0x0069:
            r21.eyd3OXAZgV()     // Catch:{ all -> 0x007f }
            kotlin.jvm.functions.Function1 r4 = androidx.compose.runtime.snapshots.eyd3OXAZgV.emptyLambda     // Catch:{ all -> 0x007f }
            androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOoO(r5, r4)     // Catch:{ all -> 0x007f }
            oOOO0O0O.OoooOo0.OooOO0O r4 = r5.modified     // Catch:{ all -> 0x007f }
            r1.OooOooo(r3)     // Catch:{ all -> 0x007f }
            r5.modified = r3     // Catch:{ all -> 0x007f }
            java.util.List r5 = androidx.compose.runtime.snapshots.eyd3OXAZgV.applyObservers     // Catch:{ all -> 0x007f }
            goto L_0x00a6
        L_0x007f:
            r0 = move-exception
            goto L_0x01bb
        L_0x0082:
            r21.eyd3OXAZgV()     // Catch:{ all -> 0x007f }
            java.util.concurrent.atomic.AtomicReference r4 = androidx.compose.runtime.snapshots.eyd3OXAZgV.currentGlobalSnapshot     // Catch:{ all -> 0x007f }
            java.lang.Object r4 = r4.get()     // Catch:{ all -> 0x007f }
            androidx.compose.runtime.snapshots.HISPj7KHQ7 r4 = (androidx.compose.runtime.snapshots.HISPj7KHQ7) r4     // Catch:{ all -> 0x007f }
            kotlin.jvm.functions.Function1 r7 = androidx.compose.runtime.snapshots.eyd3OXAZgV.emptyLambda     // Catch:{ all -> 0x007f }
            androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOoO(r4, r7)     // Catch:{ all -> 0x007f }
            oOOO0O0O.OoooOo0.OooOO0O r4 = r4.modified     // Catch:{ all -> 0x007f }
            if (r4 == 0) goto L_0x00a5
            boolean r7 = r4.eyd3OXAZgV()     // Catch:{ all -> 0x007f }
            if (r7 == 0) goto L_0x00a5
            java.util.List r5 = androidx.compose.runtime.snapshots.eyd3OXAZgV.applyObservers     // Catch:{ all -> 0x007f }
            goto L_0x00a6
        L_0x00a5:
            r4 = r3
        L_0x00a6:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x007f }
            monitor-exit(r6)
            r1.applied = r0
            if (r4 == 0) goto L_0x00cb
            androidx.compose.runtime.collection.HISPj7KHQ7 r7 = new androidx.compose.runtime.collection.HISPj7KHQ7
            r7.<init>(r4)
            boolean r8 = r7.isEmpty()
            r8 = r8 ^ r0
            if (r8 == 0) goto L_0x00cb
            int r8 = r5.size()
            r9 = 0
        L_0x00be:
            if (r9 >= r8) goto L_0x00cb
            java.lang.Object r10 = r5.get(r9)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r10.invoke(r7, r1)
            int r9 = r9 + r0
            goto L_0x00be
        L_0x00cb:
            if (r2 == 0) goto L_0x00ea
            boolean r7 = r2.eyd3OXAZgV()
            if (r7 == 0) goto L_0x00ea
            androidx.compose.runtime.collection.HISPj7KHQ7 r7 = new androidx.compose.runtime.collection.HISPj7KHQ7
            r7.<init>(r2)
            int r8 = r5.size()
            r9 = 0
        L_0x00dd:
            if (r9 >= r8) goto L_0x00ea
            java.lang.Object r10 = r5.get(r9)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r10.invoke(r7, r1)
            int r9 = r9 + r0
            goto L_0x00dd
        L_0x00ea:
            java.lang.Object r5 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO()
            monitor-enter(r5)
            r21.OooO()     // Catch:{ all -> 0x01ae }
            androidx.compose.runtime.snapshots.eyd3OXAZgV.OooO()     // Catch:{ all -> 0x01ae }
            r9 = 255(0xff, double:1.26E-321)
            r11 = 7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r14 = 8
            if (r4 == 0) goto L_0x014b
            java.lang.Object[] r15 = r4.Wja3o2vx62     // Catch:{ all -> 0x0137 }
            long[] r4 = r4.HISPj7KHQ7     // Catch:{ all -> 0x0137 }
            int r6 = r4.length     // Catch:{ all -> 0x0137 }
            int r6 = r6 + -2
            if (r6 < 0) goto L_0x014b
            r3 = 0
        L_0x010b:
            r0 = r4[r3]     // Catch:{ all -> 0x0137 }
            long r7 = ~r0     // Catch:{ all -> 0x0137 }
            long r7 = r7 << r11
            long r7 = r7 & r0
            long r7 = r7 & r12
            int r7 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r7 == 0) goto L_0x0144
            int r7 = r3 - r6
            int r7 = ~r7     // Catch:{ all -> 0x0137 }
            int r7 = r7 >>> 31
            int r7 = 8 - r7
            r8 = 0
        L_0x011d:
            if (r8 >= r7) goto L_0x013f
            long r19 = r0 & r9
            r17 = 128(0x80, double:6.32E-322)
            int r19 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r19 >= 0) goto L_0x0139
            int r19 = r3 << 3
            int r19 = r19 + r8
            r19 = r15[r19]     // Catch:{ all -> 0x0137 }
            oOOO0O0O.o000000.OooOOo r19 = (oOOO0O0O.o000000.C1073OooOOo) r19     // Catch:{ all -> 0x0137 }
            androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOo0(r19)     // Catch:{ all -> 0x0137 }
            goto L_0x0139
        L_0x0133:
            r1 = r21
            goto L_0x01b9
        L_0x0137:
            r0 = move-exception
            goto L_0x0133
        L_0x0139:
            long r0 = r0 >> r14
            r16 = 1
            int r8 = r8 + 1
            goto L_0x011d
        L_0x013f:
            r16 = 1
            if (r7 != r14) goto L_0x014b
            goto L_0x0146
        L_0x0144:
            r16 = 1
        L_0x0146:
            if (r3 == r6) goto L_0x014b
            int r3 = r3 + 1
            goto L_0x010b
        L_0x014b:
            if (r2 == 0) goto L_0x0195
            java.lang.Object[] r0 = r2.Wja3o2vx62     // Catch:{ all -> 0x0137 }
            long[] r1 = r2.HISPj7KHQ7     // Catch:{ all -> 0x0137 }
            int r2 = r1.length     // Catch:{ all -> 0x0137 }
            int r2 = r2 + -2
            if (r2 < 0) goto L_0x0195
            r3 = 0
        L_0x0157:
            r6 = r1[r3]     // Catch:{ all -> 0x0137 }
            long r9 = ~r6     // Catch:{ all -> 0x0137 }
            long r8 = r9 << r11
            long r8 = r8 & r6
            long r8 = r8 & r12
            int r4 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r4 == 0) goto L_0x018c
            int r4 = r3 - r2
            int r4 = ~r4     // Catch:{ all -> 0x0137 }
            int r4 = r4 >>> 31
            int r4 = 8 - r4
            r8 = 0
        L_0x016a:
            if (r8 >= r4) goto L_0x0184
            r9 = 255(0xff, double:1.26E-321)
            long r19 = r6 & r9
            r17 = 128(0x80, double:6.32E-322)
            int r15 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r15 >= 0) goto L_0x0180
            int r15 = r3 << 3
            int r15 = r15 + r8
            r15 = r0[r15]     // Catch:{ all -> 0x0137 }
            oOOO0O0O.o000000.OooOOo r15 = (oOOO0O0O.o000000.C1073OooOOo) r15     // Catch:{ all -> 0x0137 }
            androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOo0(r15)     // Catch:{ all -> 0x0137 }
        L_0x0180:
            long r6 = r6 >> r14
            r15 = 1
            int r8 = r8 + r15
            goto L_0x016a
        L_0x0184:
            r9 = 255(0xff, double:1.26E-321)
            r15 = 1
            r17 = 128(0x80, double:6.32E-322)
            if (r4 != r14) goto L_0x0195
            goto L_0x0191
        L_0x018c:
            r9 = 255(0xff, double:1.26E-321)
            r15 = 1
            r17 = 128(0x80, double:6.32E-322)
        L_0x0191:
            if (r3 == r2) goto L_0x0195
            int r3 = r3 + r15
            goto L_0x0157
        L_0x0195:
            r1 = r21
            java.util.List<? extends oOOO0O0O.o000000.OooOOo> r0 = r1.merged     // Catch:{ all -> 0x01ae }
            if (r0 == 0) goto L_0x01b0
            int r2 = r0.size()     // Catch:{ all -> 0x01ae }
            r6 = 0
        L_0x01a0:
            if (r6 >= r2) goto L_0x01b0
            java.lang.Object r3 = r0.get(r6)     // Catch:{ all -> 0x01ae }
            oOOO0O0O.o000000.OooOOo r3 = (oOOO0O0O.o000000.C1073OooOOo) r3     // Catch:{ all -> 0x01ae }
            androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOo0(r3)     // Catch:{ all -> 0x01ae }
            r3 = 1
            int r6 = r6 + r3
            goto L_0x01a0
        L_0x01ae:
            r0 = move-exception
            goto L_0x01b9
        L_0x01b0:
            r0 = 0
            r1.merged = r0     // Catch:{ all -> 0x01ae }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x01ae }
            monitor-exit(r5)
            oOOO0O0O.o000000.OooO00o r0 = oOOO0O0O.o000000.OooO00o.HISPj7KHQ7
            return r0
        L_0x01b9:
            monitor-exit(r5)
            throw r0
        L_0x01bb:
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000000.Wja3o2vx62.OooOOoo():oOOO0O0O.o0OoooOo.OooOOO0");
    }

    /* renamed from: OooOo */
    public Function1 SJowARcXwM() {
        return this.readObserver;
    }

    public C0781OooOO0O OooOo0() {
        return this.modified;
    }

    public final boolean OooOo00() {
        return this.applied;
    }

    public final androidx.compose.runtime.snapshots.Wja3o2vx62 OooOo0O() {
        return this.previousIds;
    }

    public final int[] OooOo0o() {
        return this.previousPinnedSnapshots;
    }

    public final void OooOoO(int i) {
        synchronized (eyd3OXAZgV.OooOOO()) {
            this.previousIds = this.previousIds.OooO0o0(i);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final C5505OooOOO0 OooOoO0(int i, HashMap hashMap, androidx.compose.runtime.snapshots.Wja3o2vx62 wja3o2vx62) {
        C0781OooOO0O oooOO0O;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        androidx.compose.runtime.snapshots.Wja3o2vx62 wja3o2vx622;
        long[] jArr;
        Object[] objArr;
        int i2;
        androidx.compose.runtime.snapshots.Wja3o2vx62 wja3o2vx623;
        C0781OooOO0O oooOO0O2;
        long[] jArr2;
        Object[] objArr2;
        int i3;
        OooOo00 OooOo0o;
        OooOo00 oooOo00;
        HashMap hashMap2 = hashMap;
        androidx.compose.runtime.snapshots.Wja3o2vx62 OooO0Oo = cWbN6pumKk().OooO0o0(R7N8DF4OVS()).OooO0Oo(this.previousIds);
        C0781OooOO0O OooOo0 = OooOo0();
        C8255OooO0o0.OooOO0(OooOo0);
        Object[] objArr3 = OooOo0.Wja3o2vx62;
        long[] jArr3 = OooOo0.HISPj7KHQ7;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i4 = 0;
            arrayList2 = null;
            arrayList = null;
            while (true) {
                long j = jArr3[i4];
                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                    int i5 = 8;
                    int i6 = 8 - ((~(i4 - length)) >>> 31);
                    int i7 = 0;
                    while (i7 < i6) {
                        if ((j & 255) < 128) {
                            C1073OooOOo oooOOo = (C1073OooOOo) objArr3[(i4 << 3) + i7];
                            OooOo00 BsUTWEAMAI = oooOOo.BsUTWEAMAI();
                            oooOO0O2 = OooOo0;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            OooOo00 OooOo0o2 = eyd3OXAZgV.OooOo0o(BsUTWEAMAI, i, wja3o2vx62);
                            if (OooOo0o2 == null || (OooOo0o = eyd3OXAZgV.OooOo0o(BsUTWEAMAI, R7N8DF4OVS(), OooO0Oo)) == null) {
                                wja3o2vx623 = OooO0Oo;
                            } else {
                                wja3o2vx623 = OooO0Oo;
                                if (OooOo0o.DxDJysLV5r() != 1 && !OooOo0o2.equals(OooOo0o)) {
                                    OooOo00 OooOo0o3 = eyd3OXAZgV.OooOo0o(BsUTWEAMAI, R7N8DF4OVS(), cWbN6pumKk());
                                    if (OooOo0o3 != null) {
                                        if (hashMap2 == null || (oooOo00 = (OooOo00) hashMap2.get(OooOo0o2)) == null) {
                                            oooOo00 = oooOOo.cWbN6pumKk(OooOo0o, OooOo0o2, OooOo0o3);
                                        }
                                        if (oooOo00 == null) {
                                            return new OyIbF7L6XB(this);
                                        }
                                        if (!oooOo00.equals(OooOo0o3)) {
                                            if (oooOo00.equals(OooOo0o2)) {
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                arrayList2.add(new Pair(oooOOo, OooOo0o2.Wja3o2vx62()));
                                                if (arrayList == null) {
                                                    arrayList = new ArrayList();
                                                }
                                                arrayList.add(oooOOo);
                                            } else {
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                arrayList2.add(!oooOo00.equals(OooOo0o) ? new Pair(oooOOo, oooOo00) : new Pair(oooOOo, OooOo0o.Wja3o2vx62()));
                                            }
                                        }
                                    } else {
                                        eyd3OXAZgV.OooOo0O();
                                        throw null;
                                    }
                                }
                            }
                            i3 = 8;
                        } else {
                            wja3o2vx623 = OooO0Oo;
                            oooOO0O2 = OooOo0;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i3 = i5;
                        }
                        j >>= i3;
                        i7++;
                        i5 = i3;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        OooOo0 = oooOO0O2;
                        OooO0Oo = wja3o2vx623;
                    }
                    wja3o2vx622 = OooO0Oo;
                    oooOO0O = OooOo0;
                    objArr = objArr3;
                    jArr = jArr3;
                    i2 = 1;
                    if (i6 != i5) {
                        break;
                    }
                } else {
                    wja3o2vx622 = OooO0Oo;
                    oooOO0O = OooOo0;
                    objArr = objArr3;
                    jArr = jArr3;
                    i2 = 1;
                }
                if (i4 == length) {
                    arrayList3 = arrayList2;
                    break;
                }
                i4 += i2;
                objArr3 = objArr;
                jArr3 = jArr;
                OooOo0 = oooOO0O;
                OooO0Oo = wja3o2vx622;
            }
        } else {
            oooOO0O = OooOo0;
            arrayList3 = null;
            arrayList = null;
        }
        arrayList2 = arrayList3;
        if (arrayList2 != null) {
            OooOOo();
            int size = arrayList2.size();
            for (int i8 = 0; i8 < size; i8++) {
                Pair pair = (Pair) arrayList2.get(i8);
                C1073OooOOo oooOOo2 = (C1073OooOOo) pair.component1();
                OooOo00 oooOo002 = (OooOo00) pair.component2();
                oooOo002.R7N8DF4OVS(R7N8DF4OVS());
                synchronized (eyd3OXAZgV.OooOOO()) {
                    oooOo002.BsUTWEAMAI(oooOOo2.BsUTWEAMAI());
                    oooOOo2.R7N8DF4OVS(oooOo002);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        if (arrayList != null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                oooOO0O.OooO00o((C1073OooOOo) arrayList.get(i9));
            }
            List<? extends C1073OooOOo> list = this.merged;
            if (list != null) {
                arrayList = OooOO0.o0000OOo(arrayList, list);
            }
            this.merged = arrayList;
        }
        return OooO00o.HISPj7KHQ7;
    }

    public final void OooOoOO(androidx.compose.runtime.snapshots.Wja3o2vx62 wja3o2vx62) {
        synchronized (eyd3OXAZgV.OooOOO()) {
            this.previousIds = this.previousIds.OooO0Oo(wja3o2vx62);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void OooOoo(int[] iArr) {
        if (iArr.length != 0) {
            int[] iArr2 = this.previousPinnedSnapshots;
            if (iArr2.length != 0) {
                int length = iArr2.length;
                int length2 = iArr.length;
                int[] copyOf = Arrays.copyOf(iArr2, length + length2);
                System.arraycopy(iArr, 0, copyOf, length, length2);
                C8255OooO0o0.OooOO0(copyOf);
                iArr = copyOf;
            }
            this.previousPinnedSnapshots = iArr;
        }
    }

    public final void OooOoo0(int i) {
        if (i >= 0) {
            int[] iArr = this.previousPinnedSnapshots;
            C8255OooO0o0.OooOOO0(iArr, "<this>");
            int length = iArr.length;
            int[] copyOf = Arrays.copyOf(iArr, length + 1);
            copyOf[length] = i;
            this.previousPinnedSnapshots = copyOf;
        }
    }

    public final void OooOooO() {
        this.applied = true;
    }

    public void OooOooo(C0781OooOO0O oooOO0O) {
        this.modified = oooOO0O;
    }

    public Wja3o2vx62 Oooo000(Function1 function1, Function1 function12) {
        eyd3OXAZgV eyd3oxazgv;
        OooOOo0();
        if (!this.applied || this.pinningTrackingHandle >= 0) {
            OooOoO(R7N8DF4OVS());
            synchronized (eyd3OXAZgV.OooOOO()) {
                int R7N8DF4OVS = eyd3OXAZgV.nextSnapshotId;
                eyd3OXAZgV.nextSnapshotId = R7N8DF4OVS + 1;
                eyd3OXAZgV.openSnapshots = eyd3OXAZgV.openSnapshots.OooO0o0(R7N8DF4OVS);
                androidx.compose.runtime.snapshots.Wja3o2vx62 cWbN6pumKk = cWbN6pumKk();
                OooOOO0(cWbN6pumKk.OooO0o0(R7N8DF4OVS));
                eyd3oxazgv = new eyd3OXAZgV(R7N8DF4OVS, eyd3OXAZgV.OooO0oO(cWbN6pumKk, R7N8DF4OVS() + 1, R7N8DF4OVS), eyd3OXAZgV.OooOOOO(function1, SJowARcXwM(), true), eyd3OXAZgV.OyIbF7L6XB(function12, OooO0O0()), this);
            }
            if (!this.applied && !BsUTWEAMAI()) {
                int R7N8DF4OVS2 = R7N8DF4OVS();
                synchronized (eyd3OXAZgV.OooOOO()) {
                    int R7N8DF4OVS3 = eyd3OXAZgV.nextSnapshotId;
                    eyd3OXAZgV.nextSnapshotId = R7N8DF4OVS3 + 1;
                    OooOO0o(R7N8DF4OVS3);
                    eyd3OXAZgV.openSnapshots = eyd3OXAZgV.openSnapshots.OooO0o0(R7N8DF4OVS());
                    Unit unit = Unit.INSTANCE;
                }
                OooOOO0(eyd3OXAZgV.OooO0oO(cWbN6pumKk(), R7N8DF4OVS2 + 1, R7N8DF4OVS()));
            }
            return eyd3oxazgv;
        }
        SJowARcXwM.Oooo00o("Unsupported operation on a disposed or applied snapshot");
        throw null;
    }

    public boolean OyIbF7L6XB() {
        return false;
    }

    public final void eyd3OXAZgV() {
        eyd3OXAZgV.openSnapshots = eyd3OXAZgV.openSnapshots.OooO00o(R7N8DF4OVS()).SJowARcXwM(this.previousIds);
    }
}
