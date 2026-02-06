package oOOO0O0O.o00O0OO0;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import oOOO0O0O.o00O000.C1866OooO0Oo;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o.C1956SJowARcXwM;
import oOOO0O0O.o00O00o0.Oooo0;
import oOOO0O0O.o00O0Oo0.C2164Wja3o2vx62;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oo00o.C3521OooO0o0;
import oOOO0O0O.oo00o.C3523OooO0oo;
import oOOO0O0O.oo00o.C3524OooOO0o;

/* renamed from: oOOO0O0O.o00O0OO0.Ooooo00  reason: case insensitive filesystem */
public final class C2116Ooooo00 implements C2210OoooO00 {
    private static final String TAG = "SampleQueue";
    private int absoluteFirstIndex;
    private boolean allSamplesAreSyncSamples = true;
    private int capacity = 1000;
    private C2199Oooo[] cryptoDatas = new C2199Oooo[1000];
    private C3521OooO0o0 currentDrmSession;
    private Wja3o2vx62 downstreamFormat;
    private final C3523OooO0oo drmEventDispatcher;
    private final C3524OooOO0o drmSessionManager;
    private final C2113OoooOo0 extrasHolder = new Object();
    private int[] flags = new int[1000];
    private boolean isLastSampleQueued;
    private long largestDiscardedTimestampUs = Long.MIN_VALUE;
    private long largestQueuedTimestampUs = Long.MIN_VALUE;
    private int length;
    private boolean loggedUnexpectedNonSyncSample;
    private long[] offsets = new long[1000];
    private boolean pendingSplice;
    private int readPosition;
    private int relativeFirstIndex;
    private final C2112OoooOOo sampleDataQueue;
    private long sampleOffsetUs;
    private final o00O0O sharedSampleMetadata = new o00O0O(new C1956SJowARcXwM(20));
    private int[] sizes = new int[1000];
    private long[] sourceIds = new long[1000];
    private long startTimeUs = Long.MIN_VALUE;
    private long[] timesUs = new long[1000];
    private Wja3o2vx62 unadjustedUpstreamFormat;
    private Wja3o2vx62 upstreamFormat;
    private boolean upstreamFormatAdjustmentRequired;
    private C2115OoooOoo upstreamFormatChangeListener;
    private boolean upstreamFormatRequired = true;
    private boolean upstreamKeyframeRequired = true;
    private long upstreamSourceId;

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o00O0OO0.OoooOo0, java.lang.Object] */
    public C2116Ooooo00(C2164Wja3o2vx62 wja3o2vx62, C3524OooOO0o oooOO0o, C3523OooO0oo oooO0oo) {
        this.drmSessionManager = oooOO0o;
        this.drmEventDispatcher = oooO0oo;
        this.sampleDataQueue = new C2112OoooOOo(wja3o2vx62);
    }

    public final long BsUTWEAMAI(int i) {
        this.largestDiscardedTimestampUs = Math.max(this.largestDiscardedTimestampUs, OooO0OO(i));
        this.length -= i;
        int i2 = this.absoluteFirstIndex + i;
        this.absoluteFirstIndex = i2;
        int i3 = this.relativeFirstIndex + i;
        this.relativeFirstIndex = i3;
        int i4 = this.capacity;
        if (i3 >= i4) {
            this.relativeFirstIndex = i3 - i4;
        }
        int i5 = this.readPosition - i;
        this.readPosition = i5;
        if (i5 < 0) {
            this.readPosition = 0;
        }
        this.sharedSampleMetadata.DxDJysLV5r(i2);
        if (this.length != 0) {
            return this.offsets[this.relativeFirstIndex];
        }
        int i6 = this.relativeFirstIndex;
        if (i6 == 0) {
            i6 = this.capacity;
        }
        int i7 = i6 - 1;
        return this.offsets[i7] + ((long) this.sizes[i7]);
    }

    public final int DxDJysLV5r(C1866OooO0Oo oooO0Oo, int i, boolean z) {
        return this.sampleDataQueue.OooO0O0(oooO0Oo, i, z);
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final void HISPj7KHQ7(long r10, int r12, int r13, int r14, oOOO0O0O.o00O0OoO.C2199Oooo r15) {
        /*
            r9 = this;
            boolean r0 = r9.upstreamFormatAdjustmentRequired
            if (r0 == 0) goto L_0x000c
            androidx.media3.common.Wja3o2vx62 r0 = r9.unadjustedUpstreamFormat
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r0)
            r9.Wja3o2vx62(r0)
        L_0x000c:
            r0 = r12 & 1
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0014
            r3 = r1
            goto L_0x0015
        L_0x0014:
            r3 = r2
        L_0x0015:
            boolean r4 = r9.upstreamKeyframeRequired
            if (r4 == 0) goto L_0x001e
            if (r3 != 0) goto L_0x001c
            return
        L_0x001c:
            r9.upstreamKeyframeRequired = r2
        L_0x001e:
            long r4 = r9.sampleOffsetUs
            long r10 = r10 + r4
            boolean r4 = r9.allSamplesAreSyncSamples
            if (r4 == 0) goto L_0x004b
            long r4 = r9.startTimeUs
            int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r4 >= 0) goto L_0x002c
            return
        L_0x002c:
            if (r0 != 0) goto L_0x004b
            boolean r0 = r9.loggedUnexpectedNonSyncSample
            if (r0 != 0) goto L_0x0049
            java.lang.String r0 = "SampleQueue"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Overriding unexpected non-sync sample for format: "
            r4.<init>(r5)
            androidx.media3.common.Wja3o2vx62 r5 = r9.upstreamFormat
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r0, r4)
            r9.loggedUnexpectedNonSyncSample = r1
        L_0x0049:
            r12 = r12 | 1
        L_0x004b:
            boolean r0 = r9.pendingSplice
            if (r0 == 0) goto L_0x00ab
            if (r3 == 0) goto L_0x00aa
            monitor-enter(r9)
            int r0 = r9.length     // Catch:{ all -> 0x0061 }
            if (r0 != 0) goto L_0x0063
            long r3 = r9.largestDiscardedTimestampUs     // Catch:{ all -> 0x0061 }
            int r0 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x005e
            r0 = r1
            goto L_0x005f
        L_0x005e:
            r0 = r2
        L_0x005f:
            monitor-exit(r9)
            goto L_0x009f
        L_0x0061:
            r10 = move-exception
            goto L_0x00a8
        L_0x0063:
            monitor-enter(r9)     // Catch:{ all -> 0x0061 }
            long r3 = r9.largestDiscardedTimestampUs     // Catch:{ all -> 0x00a5 }
            int r0 = r9.readPosition     // Catch:{ all -> 0x00a5 }
            long r5 = r9.OooO0OO(r0)     // Catch:{ all -> 0x00a5 }
            long r3 = java.lang.Math.max(r3, r5)     // Catch:{ all -> 0x00a5 }
            monitor-exit(r9)     // Catch:{ all -> 0x0061 }
            int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r0 < 0) goto L_0x0078
            monitor-exit(r9)
            r0 = r2
            goto L_0x009f
        L_0x0078:
            int r0 = r9.length     // Catch:{ all -> 0x0061 }
            int r3 = r0 + -1
            int r3 = r9.OooO0o0(r3)     // Catch:{ all -> 0x0061 }
        L_0x0080:
            int r4 = r9.readPosition     // Catch:{ all -> 0x0061 }
            if (r0 <= r4) goto L_0x0097
            long[] r4 = r9.timesUs     // Catch:{ all -> 0x0061 }
            r4 = r4[r3]     // Catch:{ all -> 0x0061 }
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 < 0) goto L_0x0097
            int r0 = r0 + -1
            int r3 = r3 + -1
            r4 = -1
            if (r3 != r4) goto L_0x0080
            int r3 = r9.capacity     // Catch:{ all -> 0x0061 }
            int r3 = r3 - r1
            goto L_0x0080
        L_0x0097:
            int r3 = r9.absoluteFirstIndex     // Catch:{ all -> 0x0061 }
            int r3 = r3 + r0
            r9.SJowARcXwM(r3)     // Catch:{ all -> 0x0061 }
            monitor-exit(r9)
            r0 = r1
        L_0x009f:
            if (r0 != 0) goto L_0x00a2
            goto L_0x00aa
        L_0x00a2:
            r9.pendingSplice = r2
            goto L_0x00ab
        L_0x00a5:
            r10 = move-exception
            monitor-exit(r9)     // Catch:{ all -> 0x0061 }
            throw r10     // Catch:{ all -> 0x0061 }
        L_0x00a8:
            monitor-exit(r9)
            throw r10
        L_0x00aa:
            return
        L_0x00ab:
            oOOO0O0O.o00O0OO0.OoooOOo r0 = r9.sampleDataQueue
            long r3 = r0.Wja3o2vx62()
            long r5 = (long) r13
            long r3 = r3 - r5
            long r5 = (long) r14
            long r3 = r3 - r5
            monitor-enter(r9)
            int r14 = r9.length     // Catch:{ all -> 0x00d4 }
            if (r14 <= 0) goto L_0x00d7
            int r14 = r14 - r1
            int r14 = r9.OooO0o0(r14)     // Catch:{ all -> 0x00d4 }
            long[] r0 = r9.offsets     // Catch:{ all -> 0x00d4 }
            r5 = r0[r14]     // Catch:{ all -> 0x00d4 }
            int[] r0 = r9.sizes     // Catch:{ all -> 0x00d4 }
            r14 = r0[r14]     // Catch:{ all -> 0x00d4 }
            long r7 = (long) r14     // Catch:{ all -> 0x00d4 }
            long r5 = r5 + r7
            int r14 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r14 > 0) goto L_0x00cf
            r14 = r1
            goto L_0x00d0
        L_0x00cf:
            r14 = r2
        L_0x00d0:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oo(r14)     // Catch:{ all -> 0x00d4 }
            goto L_0x00d7
        L_0x00d4:
            r10 = move-exception
            goto L_0x01b7
        L_0x00d7:
            r14 = 536870912(0x20000000, float:1.0842022E-19)
            r14 = r14 & r12
            if (r14 == 0) goto L_0x00de
            r14 = r1
            goto L_0x00df
        L_0x00de:
            r14 = r2
        L_0x00df:
            r9.isLastSampleQueued = r14     // Catch:{ all -> 0x00d4 }
            long r5 = r9.largestQueuedTimestampUs     // Catch:{ all -> 0x00d4 }
            long r5 = java.lang.Math.max(r5, r10)     // Catch:{ all -> 0x00d4 }
            r9.largestQueuedTimestampUs = r5     // Catch:{ all -> 0x00d4 }
            int r14 = r9.length     // Catch:{ all -> 0x00d4 }
            int r14 = r9.OooO0o0(r14)     // Catch:{ all -> 0x00d4 }
            long[] r0 = r9.timesUs     // Catch:{ all -> 0x00d4 }
            r0[r14] = r10     // Catch:{ all -> 0x00d4 }
            long[] r10 = r9.offsets     // Catch:{ all -> 0x00d4 }
            r10[r14] = r3     // Catch:{ all -> 0x00d4 }
            int[] r10 = r9.sizes     // Catch:{ all -> 0x00d4 }
            r10[r14] = r13     // Catch:{ all -> 0x00d4 }
            int[] r10 = r9.flags     // Catch:{ all -> 0x00d4 }
            r10[r14] = r12     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o00O0OoO.Oooo[] r10 = r9.cryptoDatas     // Catch:{ all -> 0x00d4 }
            r10[r14] = r15     // Catch:{ all -> 0x00d4 }
            long[] r10 = r9.sourceIds     // Catch:{ all -> 0x00d4 }
            long r11 = r9.upstreamSourceId     // Catch:{ all -> 0x00d4 }
            r10[r14] = r11     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o00O0OO0.o00O0O r10 = r9.sharedSampleMetadata     // Catch:{ all -> 0x00d4 }
            boolean r10 = r10.cWbN6pumKk()     // Catch:{ all -> 0x00d4 }
            if (r10 != 0) goto L_0x0123
            oOOO0O0O.o00O0OO0.o00O0O r10 = r9.sharedSampleMetadata     // Catch:{ all -> 0x00d4 }
            java.lang.Object r10 = r10.R7N8DF4OVS()     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o00O0OO0.OoooOoO r10 = (oOOO0O0O.o00O0OO0.C2114OoooOoO) r10     // Catch:{ all -> 0x00d4 }
            androidx.media3.common.Wja3o2vx62 r10 = r10.HISPj7KHQ7     // Catch:{ all -> 0x00d4 }
            androidx.media3.common.Wja3o2vx62 r11 = r9.upstreamFormat     // Catch:{ all -> 0x00d4 }
            boolean r10 = r10.equals(r11)     // Catch:{ all -> 0x00d4 }
            if (r10 != 0) goto L_0x0143
        L_0x0123:
            androidx.media3.common.Wja3o2vx62 r10 = r9.upstreamFormat     // Catch:{ all -> 0x00d4 }
            r10.getClass()     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.oo00o.OooOO0o r11 = r9.drmSessionManager     // Catch:{ all -> 0x00d4 }
            if (r11 == 0) goto L_0x0133
            oOOO0O0O.oo00o.OooO0oo r12 = r9.drmEventDispatcher     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.oo00o.OooOO0O r11 = r11.DxDJysLV5r(r12, r10)     // Catch:{ all -> 0x00d4 }
            goto L_0x0135
        L_0x0133:
            oOOO0O0O.o0oooOoO.OooO0o r11 = oOOO0O0O.oo00o.OooOO0O.o000OO     // Catch:{ all -> 0x00d4 }
        L_0x0135:
            oOOO0O0O.o00O0OO0.o00O0O r12 = r9.sharedSampleMetadata     // Catch:{ all -> 0x00d4 }
            int r13 = r9.OooO0oo()     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o00O0OO0.OoooOoO r14 = new oOOO0O0O.o00O0OO0.OoooOoO     // Catch:{ all -> 0x00d4 }
            r14.<init>(r10, r11)     // Catch:{ all -> 0x00d4 }
            r12.HISPj7KHQ7(r13, r14)     // Catch:{ all -> 0x00d4 }
        L_0x0143:
            int r10 = r9.length     // Catch:{ all -> 0x00d4 }
            int r10 = r10 + r1
            r9.length = r10     // Catch:{ all -> 0x00d4 }
            int r11 = r9.capacity     // Catch:{ all -> 0x00d4 }
            if (r10 != r11) goto L_0x01b5
            int r10 = r11 + 1000
            long[] r12 = new long[r10]     // Catch:{ all -> 0x00d4 }
            long[] r13 = new long[r10]     // Catch:{ all -> 0x00d4 }
            long[] r14 = new long[r10]     // Catch:{ all -> 0x00d4 }
            int[] r15 = new int[r10]     // Catch:{ all -> 0x00d4 }
            int[] r0 = new int[r10]     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o00O0OoO.Oooo[] r1 = new oOOO0O0O.o00O0OoO.C2199Oooo[r10]     // Catch:{ all -> 0x00d4 }
            int r3 = r9.relativeFirstIndex     // Catch:{ all -> 0x00d4 }
            int r11 = r11 - r3
            long[] r4 = r9.offsets     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r4, r3, r13, r2, r11)     // Catch:{ all -> 0x00d4 }
            long[] r3 = r9.timesUs     // Catch:{ all -> 0x00d4 }
            int r4 = r9.relativeFirstIndex     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r3, r4, r14, r2, r11)     // Catch:{ all -> 0x00d4 }
            int[] r3 = r9.flags     // Catch:{ all -> 0x00d4 }
            int r4 = r9.relativeFirstIndex     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r3, r4, r15, r2, r11)     // Catch:{ all -> 0x00d4 }
            int[] r3 = r9.sizes     // Catch:{ all -> 0x00d4 }
            int r4 = r9.relativeFirstIndex     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r3, r4, r0, r2, r11)     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o00O0OoO.Oooo[] r3 = r9.cryptoDatas     // Catch:{ all -> 0x00d4 }
            int r4 = r9.relativeFirstIndex     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r3, r4, r1, r2, r11)     // Catch:{ all -> 0x00d4 }
            long[] r3 = r9.sourceIds     // Catch:{ all -> 0x00d4 }
            int r4 = r9.relativeFirstIndex     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r3, r4, r12, r2, r11)     // Catch:{ all -> 0x00d4 }
            int r3 = r9.relativeFirstIndex     // Catch:{ all -> 0x00d4 }
            long[] r4 = r9.offsets     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r4, r2, r13, r11, r3)     // Catch:{ all -> 0x00d4 }
            long[] r4 = r9.timesUs     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r4, r2, r14, r11, r3)     // Catch:{ all -> 0x00d4 }
            int[] r4 = r9.flags     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r4, r2, r15, r11, r3)     // Catch:{ all -> 0x00d4 }
            int[] r4 = r9.sizes     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r4, r2, r0, r11, r3)     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o00O0OoO.Oooo[] r4 = r9.cryptoDatas     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r4, r2, r1, r11, r3)     // Catch:{ all -> 0x00d4 }
            long[] r4 = r9.sourceIds     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r4, r2, r12, r11, r3)     // Catch:{ all -> 0x00d4 }
            r9.offsets = r13     // Catch:{ all -> 0x00d4 }
            r9.timesUs = r14     // Catch:{ all -> 0x00d4 }
            r9.flags = r15     // Catch:{ all -> 0x00d4 }
            r9.sizes = r0     // Catch:{ all -> 0x00d4 }
            r9.cryptoDatas = r1     // Catch:{ all -> 0x00d4 }
            r9.sourceIds = r12     // Catch:{ all -> 0x00d4 }
            r9.relativeFirstIndex = r2     // Catch:{ all -> 0x00d4 }
            r9.capacity = r10     // Catch:{ all -> 0x00d4 }
        L_0x01b5:
            monitor-exit(r9)
            return
        L_0x01b7:
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.C2116Ooooo00.HISPj7KHQ7(long, int, int, int, oOOO0O0O.o00O0OoO.Oooo):void");
    }

    public final synchronized boolean OooO() {
        return this.isLastSampleQueued;
    }

    public final int OooO00o() {
        return this.absoluteFirstIndex;
    }

    public final synchronized long OooO0O0() {
        return this.largestQueuedTimestampUs;
    }

    public final long OooO0OO(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int OooO0o0 = OooO0o0(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.timesUs[OooO0o0]);
            if ((this.flags[OooO0o0] & 1) != 0) {
                break;
            }
            OooO0o0--;
            if (OooO0o0 == -1) {
                OooO0o0 = this.capacity - 1;
            }
        }
        return j;
    }

    public final int OooO0Oo() {
        return this.absoluteFirstIndex + this.readPosition;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x003a, code lost:
        return 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized int OooO0o(long r9, boolean r11) {
        /*
            r8 = this;
            monitor-enter(r8)
            int r0 = r8.readPosition     // Catch:{ all -> 0x0037 }
            int r2 = r8.OooO0o0(r0)     // Catch:{ all -> 0x0037 }
            int r0 = r8.readPosition     // Catch:{ all -> 0x0037 }
            int r1 = r8.length     // Catch:{ all -> 0x0037 }
            r7 = 0
            if (r0 == r1) goto L_0x0010
            r3 = 1
            goto L_0x0011
        L_0x0010:
            r3 = r7
        L_0x0011:
            if (r3 == 0) goto L_0x0039
            long[] r3 = r8.timesUs     // Catch:{ all -> 0x0037 }
            r3 = r3[r2]     // Catch:{ all -> 0x0037 }
            int r3 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x001c
            goto L_0x0039
        L_0x001c:
            long r3 = r8.largestQueuedTimestampUs     // Catch:{ all -> 0x0037 }
            int r3 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0027
            if (r11 == 0) goto L_0x0027
            int r1 = r1 - r0
            monitor-exit(r8)
            return r1
        L_0x0027:
            int r3 = r1 - r0
            r6 = 1
            r1 = r8
            r4 = r9
            int r9 = r1.OyIbF7L6XB(r2, r3, r4, r6)     // Catch:{ all -> 0x0037 }
            r10 = -1
            if (r9 != r10) goto L_0x0035
            monitor-exit(r8)
            return r7
        L_0x0035:
            monitor-exit(r8)
            return r9
        L_0x0037:
            r9 = move-exception
            goto L_0x003b
        L_0x0039:
            monitor-exit(r8)
            return r7
        L_0x003b:
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.C2116Ooooo00.OooO0o(long, boolean):int");
    }

    public final int OooO0o0(int i) {
        int i2 = this.relativeFirstIndex + i;
        int i3 = this.capacity;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized Wja3o2vx62 OooO0oO() {
        return this.upstreamFormatRequired ? null : this.upstreamFormat;
    }

    public final int OooO0oo() {
        return this.absoluteFirstIndex + this.length;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0021, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean OooOO0(boolean r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.readPosition     // Catch:{ all -> 0x001d }
            int r1 = r4.length     // Catch:{ all -> 0x001d }
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L_0x000b
            r0 = r3
            goto L_0x000c
        L_0x000b:
            r0 = r2
        L_0x000c:
            if (r0 != 0) goto L_0x0022
            if (r5 != 0) goto L_0x001f
            boolean r5 = r4.isLastSampleQueued     // Catch:{ all -> 0x001d }
            if (r5 != 0) goto L_0x001f
            androidx.media3.common.Wja3o2vx62 r5 = r4.upstreamFormat     // Catch:{ all -> 0x001d }
            if (r5 == 0) goto L_0x0020
            androidx.media3.common.Wja3o2vx62 r0 = r4.downstreamFormat     // Catch:{ all -> 0x001d }
            if (r5 == r0) goto L_0x0020
            goto L_0x001f
        L_0x001d:
            r5 = move-exception
            goto L_0x0042
        L_0x001f:
            r2 = r3
        L_0x0020:
            monitor-exit(r4)
            return r2
        L_0x0022:
            oOOO0O0O.o00O0OO0.o00O0O r5 = r4.sharedSampleMetadata     // Catch:{ all -> 0x001d }
            int r0 = r4.OooO0Oo()     // Catch:{ all -> 0x001d }
            java.lang.Object r5 = r5.BsUTWEAMAI(r0)     // Catch:{ all -> 0x001d }
            oOOO0O0O.o00O0OO0.OoooOoO r5 = (oOOO0O0O.o00O0OO0.C2114OoooOoO) r5     // Catch:{ all -> 0x001d }
            androidx.media3.common.Wja3o2vx62 r5 = r5.HISPj7KHQ7     // Catch:{ all -> 0x001d }
            androidx.media3.common.Wja3o2vx62 r0 = r4.downstreamFormat     // Catch:{ all -> 0x001d }
            if (r5 == r0) goto L_0x0036
            monitor-exit(r4)
            return r3
        L_0x0036:
            int r5 = r4.readPosition     // Catch:{ all -> 0x001d }
            int r5 = r4.OooO0o0(r5)     // Catch:{ all -> 0x001d }
            boolean r5 = r4.OooOO0O(r5)     // Catch:{ all -> 0x001d }
            monitor-exit(r4)
            return r5
        L_0x0042:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.C2116Ooooo00.OooOO0(boolean):boolean");
    }

    public final boolean OooOO0O(int i) {
        C3521OooO0o0 oooO0o0 = this.currentDrmSession;
        return oooO0o0 == null || oooO0o0.getState() == 4 || ((this.flags[i] & 1073741824) == 0 && this.currentDrmSession.Wja3o2vx62());
    }

    public final void OooOO0o() {
        C3521OooO0o0 oooO0o0 = this.currentDrmSession;
        if (oooO0o0 != null && oooO0o0.getState() == 1) {
            DrmSession$DrmSessionException error = this.currentDrmSession.getError();
            error.getClass();
            throw error;
        }
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:29:0x003b=Splitter:B:29:0x003b, B:52:0x009d=Splitter:B:52:0x009d} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int OooOOO(oOOO0O0O.o00O00o0.Oooo0 r11, oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS r12, int r13, boolean r14) {
        /*
            r10 = this;
            r0 = r13 & 2
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0008
            r0 = r2
            goto L_0x0009
        L_0x0008:
            r0 = r1
        L_0x0009:
            oOOO0O0O.o00O0OO0.OoooOo0 r3 = r10.extrasHolder
            monitor-enter(r10)
            r12.o0000OOo = r1     // Catch:{ all -> 0x002f }
            int r4 = r10.readPosition     // Catch:{ all -> 0x002f }
            int r5 = r10.length     // Catch:{ all -> 0x002f }
            if (r4 == r5) goto L_0x0016
            r4 = r2
            goto L_0x0017
        L_0x0016:
            r4 = r1
        L_0x0017:
            r5 = -4
            r6 = 4
            r7 = -3
            r8 = -5
            if (r4 != 0) goto L_0x0045
            if (r14 != 0) goto L_0x003b
            boolean r14 = r10.isLastSampleQueued     // Catch:{ all -> 0x002f }
            if (r14 == 0) goto L_0x0024
            goto L_0x003b
        L_0x0024:
            androidx.media3.common.Wja3o2vx62 r14 = r10.upstreamFormat     // Catch:{ all -> 0x002f }
            if (r14 == 0) goto L_0x0039
            if (r0 != 0) goto L_0x0032
            androidx.media3.common.Wja3o2vx62 r0 = r10.downstreamFormat     // Catch:{ all -> 0x002f }
            if (r14 == r0) goto L_0x0039
            goto L_0x0032
        L_0x002f:
            r11 = move-exception
            goto L_0x00cc
        L_0x0032:
            r10.OooOOO0(r14, r11)     // Catch:{ all -> 0x002f }
            monitor-exit(r10)
        L_0x0036:
            r7 = r8
            goto L_0x00a2
        L_0x0039:
            monitor-exit(r10)
            goto L_0x00a2
        L_0x003b:
            r12.DxDJysLV5r(r6)     // Catch:{ all -> 0x002f }
            r3 = -9223372036854775808
            r12.o0000Oo0 = r3     // Catch:{ all -> 0x002f }
            monitor-exit(r10)
        L_0x0043:
            r7 = r5
            goto L_0x00a2
        L_0x0045:
            oOOO0O0O.o00O0OO0.o00O0O r4 = r10.sharedSampleMetadata     // Catch:{ all -> 0x002f }
            int r9 = r10.OooO0Oo()     // Catch:{ all -> 0x002f }
            java.lang.Object r4 = r4.BsUTWEAMAI(r9)     // Catch:{ all -> 0x002f }
            oOOO0O0O.o00O0OO0.OoooOoO r4 = (oOOO0O0O.o00O0OO0.C2114OoooOoO) r4     // Catch:{ all -> 0x002f }
            androidx.media3.common.Wja3o2vx62 r4 = r4.HISPj7KHQ7     // Catch:{ all -> 0x002f }
            if (r0 != 0) goto L_0x009d
            androidx.media3.common.Wja3o2vx62 r0 = r10.downstreamFormat     // Catch:{ all -> 0x002f }
            if (r4 == r0) goto L_0x005a
            goto L_0x009d
        L_0x005a:
            int r11 = r10.readPosition     // Catch:{ all -> 0x002f }
            int r11 = r10.OooO0o0(r11)     // Catch:{ all -> 0x002f }
            boolean r0 = r10.OooOO0O(r11)     // Catch:{ all -> 0x002f }
            if (r0 != 0) goto L_0x006a
            r12.o0000OOo = r2     // Catch:{ all -> 0x002f }
            monitor-exit(r10)
            goto L_0x00a2
        L_0x006a:
            int[] r0 = r10.flags     // Catch:{ all -> 0x002f }
            r0 = r0[r11]     // Catch:{ all -> 0x002f }
            r12.DxDJysLV5r(r0)     // Catch:{ all -> 0x002f }
            int r0 = r10.readPosition     // Catch:{ all -> 0x002f }
            int r4 = r10.length     // Catch:{ all -> 0x002f }
            int r4 = r4 - r2
            if (r0 != r4) goto L_0x0083
            if (r14 != 0) goto L_0x007e
            boolean r14 = r10.isLastSampleQueued     // Catch:{ all -> 0x002f }
            if (r14 == 0) goto L_0x0083
        L_0x007e:
            r14 = 536870912(0x20000000, float:1.0842022E-19)
            r12.HISPj7KHQ7(r14)     // Catch:{ all -> 0x002f }
        L_0x0083:
            long[] r14 = r10.timesUs     // Catch:{ all -> 0x002f }
            r7 = r14[r11]     // Catch:{ all -> 0x002f }
            r12.o0000Oo0 = r7     // Catch:{ all -> 0x002f }
            int[] r14 = r10.sizes     // Catch:{ all -> 0x002f }
            r14 = r14[r11]     // Catch:{ all -> 0x002f }
            r3.HISPj7KHQ7 = r14     // Catch:{ all -> 0x002f }
            long[] r14 = r10.offsets     // Catch:{ all -> 0x002f }
            r7 = r14[r11]     // Catch:{ all -> 0x002f }
            r3.Wja3o2vx62 = r7     // Catch:{ all -> 0x002f }
            oOOO0O0O.o00O0OoO.Oooo[] r14 = r10.cryptoDatas     // Catch:{ all -> 0x002f }
            r11 = r14[r11]     // Catch:{ all -> 0x002f }
            r3.eyd3OXAZgV = r11     // Catch:{ all -> 0x002f }
            monitor-exit(r10)
            goto L_0x0043
        L_0x009d:
            r10.OooOOO0(r4, r11)     // Catch:{ all -> 0x002f }
            monitor-exit(r10)
            goto L_0x0036
        L_0x00a2:
            if (r7 != r5) goto L_0x00cb
            boolean r11 = r12.eyd3OXAZgV(r6)
            if (r11 != 0) goto L_0x00cb
            r11 = r13 & 1
            if (r11 == 0) goto L_0x00af
            r1 = r2
        L_0x00af:
            r11 = r13 & 4
            if (r11 != 0) goto L_0x00c4
            if (r1 == 0) goto L_0x00bd
            oOOO0O0O.o00O0OO0.OoooOOo r11 = r10.sampleDataQueue
            oOOO0O0O.o00O0OO0.OoooOo0 r13 = r10.extrasHolder
            r11.eyd3OXAZgV(r12, r13)
            goto L_0x00c4
        L_0x00bd:
            oOOO0O0O.o00O0OO0.OoooOOo r11 = r10.sampleDataQueue
            oOOO0O0O.o00O0OO0.OoooOo0 r13 = r10.extrasHolder
            r11.SJowARcXwM(r12, r13)
        L_0x00c4:
            if (r1 != 0) goto L_0x00cb
            int r11 = r10.readPosition
            int r11 = r11 + r2
            r10.readPosition = r11
        L_0x00cb:
            return r7
        L_0x00cc:
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.C2116Ooooo00.OooOOO(oOOO0O0O.o00O00o0.Oooo0, oOOO0O0O.o00O00Oo.R7N8DF4OVS, int, boolean):int");
    }

    public final void OooOOO0(Wja3o2vx62 wja3o2vx62, Oooo0 oooo0) {
        Wja3o2vx62 wja3o2vx622;
        Wja3o2vx62 wja3o2vx623 = this.downstreamFormat;
        boolean z = wja3o2vx623 == null;
        DrmInitData drmInitData = wja3o2vx623 == null ? null : wja3o2vx623.OooO;
        this.downstreamFormat = wja3o2vx62;
        DrmInitData drmInitData2 = wja3o2vx62.OooO;
        C3524OooOO0o oooOO0o = this.drmSessionManager;
        if (oooOO0o != null) {
            int BsUTWEAMAI = oooOO0o.BsUTWEAMAI(wja3o2vx62);
            OooOO0O oooOO0O = new OooOO0O(wja3o2vx62);
            oooOO0O.Oooo0(BsUTWEAMAI);
            wja3o2vx622 = new Wja3o2vx62(oooOO0O);
        } else {
            wja3o2vx622 = wja3o2vx62;
        }
        oooo0.Wja3o2vx62 = wja3o2vx622;
        oooo0.HISPj7KHQ7 = this.currentDrmSession;
        if (this.drmSessionManager != null) {
            if (z || !C1919OooOo0o.HISPj7KHQ7(drmInitData, drmInitData2)) {
                C3521OooO0o0 oooO0o0 = this.currentDrmSession;
                C3521OooO0o0 eyd3OXAZgV = this.drmSessionManager.eyd3OXAZgV(this.drmEventDispatcher, wja3o2vx62);
                this.currentDrmSession = eyd3OXAZgV;
                oooo0.HISPj7KHQ7 = eyd3OXAZgV;
                if (oooO0o0 != null) {
                    oooO0o0.BsUTWEAMAI(this.drmEventDispatcher);
                }
            }
        }
    }

    public final void OooOOOO() {
        C3521OooO0o0 oooO0o0 = this.currentDrmSession;
        if (oooO0o0 != null) {
            oooO0o0.BsUTWEAMAI(this.drmEventDispatcher);
            this.currentDrmSession = null;
            this.downstreamFormat = null;
        }
    }

    public final void OooOOOo(boolean z) {
        this.sampleDataQueue.OyIbF7L6XB();
        this.length = 0;
        this.absoluteFirstIndex = 0;
        this.relativeFirstIndex = 0;
        this.readPosition = 0;
        this.upstreamKeyframeRequired = true;
        this.startTimeUs = Long.MIN_VALUE;
        this.largestDiscardedTimestampUs = Long.MIN_VALUE;
        this.largestQueuedTimestampUs = Long.MIN_VALUE;
        this.isLastSampleQueued = false;
        this.sharedSampleMetadata.Wja3o2vx62();
        if (z) {
            this.unadjustedUpstreamFormat = null;
            this.upstreamFormat = null;
            this.upstreamFormatRequired = true;
            this.allSamplesAreSyncSamples = true;
        }
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized boolean OooOOo(long r11, boolean r13) {
        /*
            r10 = this;
            monitor-enter(r10)
            monitor-enter(r10)     // Catch:{ all -> 0x0066 }
            r0 = 0
            r10.readPosition = r0     // Catch:{ all -> 0x006a }
            oOOO0O0O.o00O0OO0.OoooOOo r1 = r10.sampleDataQueue     // Catch:{ all -> 0x006a }
            r1.OooO00o()     // Catch:{ all -> 0x006a }
            monitor-exit(r10)     // Catch:{ all -> 0x0066 }
            int r1 = r10.readPosition     // Catch:{ all -> 0x0066 }
            int r3 = r10.OooO0o0(r1)     // Catch:{ all -> 0x0066 }
            int r1 = r10.readPosition     // Catch:{ all -> 0x0066 }
            int r2 = r10.length     // Catch:{ all -> 0x0066 }
            r8 = 1
            if (r1 == r2) goto L_0x001a
            r4 = r8
            goto L_0x001b
        L_0x001a:
            r4 = r0
        L_0x001b:
            if (r4 == 0) goto L_0x0068
            long[] r4 = r10.timesUs     // Catch:{ all -> 0x0066 }
            r4 = r4[r3]     // Catch:{ all -> 0x0066 }
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r4 < 0) goto L_0x0068
            long r4 = r10.largestQueuedTimestampUs     // Catch:{ all -> 0x0066 }
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x002e
            if (r13 != 0) goto L_0x002e
            goto L_0x0068
        L_0x002e:
            boolean r4 = r10.allSamplesAreSyncSamples     // Catch:{ all -> 0x0066 }
            r9 = -1
            if (r4 == 0) goto L_0x0050
            int r2 = r2 - r1
            r1 = r0
        L_0x0035:
            if (r1 >= r2) goto L_0x004a
            long[] r4 = r10.timesUs     // Catch:{ all -> 0x0066 }
            r4 = r4[r3]     // Catch:{ all -> 0x0066 }
            int r4 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r4 < 0) goto L_0x0040
            goto L_0x0059
        L_0x0040:
            int r3 = r3 + 1
            int r4 = r10.capacity     // Catch:{ all -> 0x0066 }
            if (r3 != r4) goto L_0x0047
            r3 = r0
        L_0x0047:
            int r1 = r1 + 1
            goto L_0x0035
        L_0x004a:
            if (r13 == 0) goto L_0x004d
            goto L_0x004e
        L_0x004d:
            r2 = r9
        L_0x004e:
            r1 = r2
            goto L_0x0059
        L_0x0050:
            int r4 = r2 - r1
            r7 = 1
            r2 = r10
            r5 = r11
            int r1 = r2.OyIbF7L6XB(r3, r4, r5, r7)     // Catch:{ all -> 0x0066 }
        L_0x0059:
            if (r1 != r9) goto L_0x005d
            monitor-exit(r10)
            return r0
        L_0x005d:
            r10.startTimeUs = r11     // Catch:{ all -> 0x0066 }
            int r11 = r10.readPosition     // Catch:{ all -> 0x0066 }
            int r11 = r11 + r1
            r10.readPosition = r11     // Catch:{ all -> 0x0066 }
            monitor-exit(r10)
            return r8
        L_0x0066:
            r11 = move-exception
            goto L_0x006d
        L_0x0068:
            monitor-exit(r10)
            return r0
        L_0x006a:
            r11 = move-exception
            monitor-exit(r10)     // Catch:{ all -> 0x0066 }
            throw r11     // Catch:{ all -> 0x0066 }
        L_0x006d:
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.C2116Ooooo00.OooOOo(long, boolean):boolean");
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized boolean OooOOo0(int r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            monitor-enter(r4)     // Catch:{ all -> 0x001f }
            r0 = 0
            r4.readPosition = r0     // Catch:{ all -> 0x0023 }
            oOOO0O0O.o00O0OO0.OoooOOo r1 = r4.sampleDataQueue     // Catch:{ all -> 0x0023 }
            r1.OooO00o()     // Catch:{ all -> 0x0023 }
            monitor-exit(r4)     // Catch:{ all -> 0x001f }
            int r1 = r4.absoluteFirstIndex     // Catch:{ all -> 0x001f }
            if (r5 < r1) goto L_0x0021
            int r2 = r4.length     // Catch:{ all -> 0x001f }
            int r2 = r2 + r1
            if (r5 <= r2) goto L_0x0015
            goto L_0x0021
        L_0x0015:
            r2 = -9223372036854775808
            r4.startTimeUs = r2     // Catch:{ all -> 0x001f }
            int r5 = r5 - r1
            r4.readPosition = r5     // Catch:{ all -> 0x001f }
            monitor-exit(r4)
            r5 = 1
            return r5
        L_0x001f:
            r5 = move-exception
            goto L_0x0026
        L_0x0021:
            monitor-exit(r4)
            return r0
        L_0x0023:
            r5 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x001f }
            throw r5     // Catch:{ all -> 0x001f }
        L_0x0026:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.C2116Ooooo00.OooOOo0(int):boolean");
    }

    public final void OooOOoo(long j) {
        this.startTimeUs = j;
    }

    public final synchronized void OooOo0(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.readPosition + i <= this.length) {
                    z = true;
                    C8253OooO0Oo.OooO0oo(z);
                    this.readPosition += i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z = false;
        C8253OooO0Oo.OooO0oo(z);
        this.readPosition += i;
    }

    public final void OooOo00(C2115OoooOoo ooooOoo) {
        this.upstreamFormatChangeListener = ooooOoo;
    }

    public final int OyIbF7L6XB(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.timesUs[i];
            if (j2 > j) {
                return i3;
            }
            if (!z || (this.flags[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.capacity) {
                i = 0;
            }
        }
        return i3;
    }

    public final void R7N8DF4OVS(long j, boolean z, boolean z2) {
        long j2;
        int i;
        C2112OoooOOo ooooOOo = this.sampleDataQueue;
        synchronized (this) {
            try {
                int i2 = this.length;
                j2 = -1;
                if (i2 != 0) {
                    long[] jArr = this.timesUs;
                    int i3 = this.relativeFirstIndex;
                    if (j >= jArr[i3]) {
                        if (z2 && (i = this.readPosition) != i2) {
                            i2 = i + 1;
                        }
                        int OyIbF7L6XB = OyIbF7L6XB(i3, i2, j, z);
                        if (OyIbF7L6XB != -1) {
                            j2 = BsUTWEAMAI(OyIbF7L6XB);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ooooOOo.HISPj7KHQ7(j2);
    }

    public final void SJowARcXwM(int i) {
        int OooO0oo = OooO0oo() - i;
        boolean z = false;
        C8253OooO0Oo.OooO0oo(OooO0oo >= 0 && OooO0oo <= this.length - this.readPosition);
        int i2 = this.length - OooO0oo;
        this.length = i2;
        this.largestQueuedTimestampUs = Math.max(this.largestDiscardedTimestampUs, OooO0OO(i2));
        if (OooO0oo == 0 && this.isLastSampleQueued) {
            z = true;
        }
        this.isLastSampleQueued = z;
        this.sharedSampleMetadata.eyd3OXAZgV(i);
        int i3 = this.length;
        if (i3 != 0) {
            int OooO0o0 = OooO0o0(i3 - 1);
            long j = this.offsets[OooO0o0];
            int i4 = this.sizes[OooO0o0];
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0119, code lost:
        if (r2 != 16) goto L_0x011b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x011b, code lost:
        r2 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(androidx.media3.common.Wja3o2vx62 r8) {
        /*
            r7 = this;
            r0 = 1
            r1 = 0
            long r2 = r7.sampleOffsetUs
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0028
            long r2 = r8.OooOO0
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0028
            oOOO0O0O.o00O000.OooOO0O r2 = new oOOO0O0O.o00O000.OooOO0O
            r2.<init>(r8)
            long r3 = r8.OooOO0
            long r5 = r7.sampleOffsetUs
            long r3 = r3 + r5
            r2.Ooooooo(r3)
            androidx.media3.common.Wja3o2vx62 r3 = new androidx.media3.common.Wja3o2vx62
            r3.<init>(r2)
            goto L_0x0029
        L_0x0028:
            r3 = r8
        L_0x0029:
            r7.upstreamFormatAdjustmentRequired = r1
            r7.unadjustedUpstreamFormat = r8
            monitor-enter(r7)
            r7.upstreamFormatRequired = r1     // Catch:{ all -> 0x0061 }
            androidx.media3.common.Wja3o2vx62 r8 = r7.upstreamFormat     // Catch:{ all -> 0x0061 }
            boolean r8 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7(r3, r8)     // Catch:{ all -> 0x0061 }
            if (r8 == 0) goto L_0x003c
            monitor-exit(r7)
            r0 = r1
            goto L_0x0122
        L_0x003c:
            oOOO0O0O.o00O0OO0.o00O0O r8 = r7.sharedSampleMetadata     // Catch:{ all -> 0x0061 }
            boolean r8 = r8.cWbN6pumKk()     // Catch:{ all -> 0x0061 }
            if (r8 != 0) goto L_0x0064
            oOOO0O0O.o00O0OO0.o00O0O r8 = r7.sharedSampleMetadata     // Catch:{ all -> 0x0061 }
            java.lang.Object r8 = r8.R7N8DF4OVS()     // Catch:{ all -> 0x0061 }
            oOOO0O0O.o00O0OO0.OoooOoO r8 = (oOOO0O0O.o00O0OO0.C2114OoooOoO) r8     // Catch:{ all -> 0x0061 }
            androidx.media3.common.Wja3o2vx62 r8 = r8.HISPj7KHQ7     // Catch:{ all -> 0x0061 }
            boolean r8 = r8.equals(r3)     // Catch:{ all -> 0x0061 }
            if (r8 == 0) goto L_0x0064
            oOOO0O0O.o00O0OO0.o00O0O r8 = r7.sharedSampleMetadata     // Catch:{ all -> 0x0061 }
            java.lang.Object r8 = r8.R7N8DF4OVS()     // Catch:{ all -> 0x0061 }
            oOOO0O0O.o00O0OO0.OoooOoO r8 = (oOOO0O0O.o00O0OO0.C2114OoooOoO) r8     // Catch:{ all -> 0x0061 }
            androidx.media3.common.Wja3o2vx62 r8 = r8.HISPj7KHQ7     // Catch:{ all -> 0x0061 }
            r7.upstreamFormat = r8     // Catch:{ all -> 0x0061 }
            goto L_0x0066
        L_0x0061:
            r8 = move-exception
            goto L_0x012e
        L_0x0064:
            r7.upstreamFormat = r3     // Catch:{ all -> 0x0061 }
        L_0x0066:
            boolean r8 = r7.allSamplesAreSyncSamples     // Catch:{ all -> 0x0061 }
            androidx.media3.common.Wja3o2vx62 r2 = r7.upstreamFormat     // Catch:{ all -> 0x0061 }
            java.lang.String r3 = r2.OooO0o0     // Catch:{ all -> 0x0061 }
            java.lang.String r2 = r2.OooO00o     // Catch:{ all -> 0x0061 }
            int r4 = oOOO0O0O.o00O000.C1886Oooo00O.HISPj7KHQ7     // Catch:{ all -> 0x0061 }
            if (r3 != 0) goto L_0x0075
        L_0x0072:
            r2 = r1
            goto L_0x011c
        L_0x0075:
            r4 = -1
            int r5 = r3.hashCode()
            switch(r5) {
                case -2123537834: goto L_0x00f6;
                case -432837260: goto L_0x00eb;
                case -432837259: goto L_0x00e0;
                case -53558318: goto L_0x00d5;
                case 187078296: goto L_0x00ca;
                case 187094639: goto L_0x00bf;
                case 1504578661: goto L_0x00b4;
                case 1504619009: goto L_0x00a9;
                case 1504831518: goto L_0x009b;
                case 1903231877: goto L_0x008d;
                case 1903589369: goto L_0x007f;
                default: goto L_0x007d;
            }
        L_0x007d:
            goto L_0x0100
        L_0x007f:
            java.lang.String r5 = "audio/g711-mlaw"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x0089
            goto L_0x0100
        L_0x0089:
            r4 = 10
            goto L_0x0100
        L_0x008d:
            java.lang.String r5 = "audio/g711-alaw"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x0097
            goto L_0x0100
        L_0x0097:
            r4 = 9
            goto L_0x0100
        L_0x009b:
            java.lang.String r5 = "audio/mpeg"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x00a5
            goto L_0x0100
        L_0x00a5:
            r4 = 8
            goto L_0x0100
        L_0x00a9:
            java.lang.String r5 = "audio/flac"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x00b2
            goto L_0x0100
        L_0x00b2:
            r4 = 7
            goto L_0x0100
        L_0x00b4:
            java.lang.String r5 = "audio/eac3"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x00bd
            goto L_0x0100
        L_0x00bd:
            r4 = 6
            goto L_0x0100
        L_0x00bf:
            java.lang.String r5 = "audio/raw"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x00c8
            goto L_0x0100
        L_0x00c8:
            r4 = 5
            goto L_0x0100
        L_0x00ca:
            java.lang.String r5 = "audio/ac3"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x00d3
            goto L_0x0100
        L_0x00d3:
            r4 = 4
            goto L_0x0100
        L_0x00d5:
            java.lang.String r5 = "audio/mp4a-latm"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x00de
            goto L_0x0100
        L_0x00de:
            r4 = 3
            goto L_0x0100
        L_0x00e0:
            java.lang.String r5 = "audio/mpeg-L2"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x00e9
            goto L_0x0100
        L_0x00e9:
            r4 = 2
            goto L_0x0100
        L_0x00eb:
            java.lang.String r5 = "audio/mpeg-L1"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x00f4
            goto L_0x0100
        L_0x00f4:
            r4 = r0
            goto L_0x0100
        L_0x00f6:
            java.lang.String r5 = "audio/eac3-joc"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x00ff
            goto L_0x0100
        L_0x00ff:
            r4 = r1
        L_0x0100:
            switch(r4) {
                case 0: goto L_0x011b;
                case 1: goto L_0x011b;
                case 2: goto L_0x011b;
                case 3: goto L_0x0105;
                case 4: goto L_0x011b;
                case 5: goto L_0x011b;
                case 6: goto L_0x011b;
                case 7: goto L_0x011b;
                case 8: goto L_0x011b;
                case 9: goto L_0x011b;
                case 10: goto L_0x011b;
                default: goto L_0x0103;
            }
        L_0x0103:
            goto L_0x0072
        L_0x0105:
            if (r2 != 0) goto L_0x0109
            goto L_0x0072
        L_0x0109:
            oOOO0O0O.o00O000.Oooo000 r2 = oOOO0O0O.o00O000.C1886Oooo00O.eyd3OXAZgV(r2)     // Catch:{ all -> 0x0061 }
            if (r2 != 0) goto L_0x0111
            goto L_0x0072
        L_0x0111:
            int r2 = r2.HISPj7KHQ7()     // Catch:{ all -> 0x0061 }
            if (r2 == 0) goto L_0x0072
            r3 = 16
            if (r2 == r3) goto L_0x0072
        L_0x011b:
            r2 = r0
        L_0x011c:
            r8 = r8 & r2
            r7.allSamplesAreSyncSamples = r8     // Catch:{ all -> 0x0061 }
            r7.loggedUnexpectedNonSyncSample = r1     // Catch:{ all -> 0x0061 }
            monitor-exit(r7)
        L_0x0122:
            oOOO0O0O.o00O0OO0.OoooOoo r8 = r7.upstreamFormatChangeListener
            if (r8 == 0) goto L_0x012d
            if (r0 == 0) goto L_0x012d
            oOOO0O0O.o00O0OO0.OoooO0O r8 = (oOOO0O0O.o00O0OO0.C2109OoooO0O) r8
            r8.OooOo0o()
        L_0x012d:
            return
        L_0x012e:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.C2116Ooooo00.Wja3o2vx62(androidx.media3.common.Wja3o2vx62):void");
    }

    public final void cWbN6pumKk() {
        long BsUTWEAMAI;
        C2112OoooOOo ooooOOo = this.sampleDataQueue;
        synchronized (this) {
            int i = this.length;
            BsUTWEAMAI = i == 0 ? -1 : BsUTWEAMAI(i);
        }
        ooooOOo.HISPj7KHQ7(BsUTWEAMAI);
    }

    public final void eyd3OXAZgV(C1913OooOOOo oooOOOo, int i, int i2) {
        this.sampleDataQueue.OooO0OO(i, oooOOOo);
    }
}
