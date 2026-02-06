package oOOO0O0O.o0Oo0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.C4168Oooo00O;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0o.C4275OooO0OO;
import oOOO0O0O.o0OOo0o.C4277OooO0o;
import oOOO0O0O.o0OOo0o.C4281OooOO0;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0OOoOo.C4430OooOo0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo0.C4678Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo0.OooO00o;

/* renamed from: oOOO0O0O.o0Oo0.OoooOOo  reason: case insensitive filesystem */
public final class C4540OoooOOo implements C4336OooOoO0 {
    private static final String TAG = "SampleQueue";
    private int absoluteFirstIndex;
    private int capacity = 1000;
    private C4330OooOo[] cryptoDatas = new C4330OooOo[1000];
    @Nullable
    private C4275OooO0OO currentDrmSession;
    @Nullable
    private Oooo000 downstreamFormat;
    @Nullable
    private final C4277OooO0o drmEventDispatcher;
    @Nullable
    private final C4281OooOO0 drmSessionManager;
    private final C4538OoooOO0 extrasHolder = new Object();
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
    private final C4534OoooO sampleDataQueue;
    private long sampleOffsetUs;
    private final C4551OoooooO sharedSampleMetadata = new C4551OoooooO(new C4430OooOo0(8));
    private int[] sizes = new int[1000];
    private int[] sourceIds = new int[1000];
    private long startTimeUs = Long.MIN_VALUE;
    private long[] timesUs = new long[1000];
    @Nullable
    private Oooo000 unadjustedUpstreamFormat;
    private boolean upstreamAllSamplesAreSyncSamples;
    @Nullable
    private Oooo000 upstreamFormat;
    private boolean upstreamFormatAdjustmentRequired;
    @Nullable
    private C4539OoooOOO upstreamFormatChangeListener;
    private boolean upstreamFormatRequired = true;
    private boolean upstreamKeyframeRequired = true;
    private int upstreamSourceId;

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.o0Oo0.OoooOO0] */
    public C4540OoooOOo(C4678Wja3o2vx62 wja3o2vx62, C4281OooOO0 oooOO0, C4277OooO0o oooO0o) {
        this.drmSessionManager = oooOO0;
        this.drmEventDispatcher = oooO0o;
        this.sampleDataQueue = new C4534OoooO(wja3o2vx62);
    }

    public final long BsUTWEAMAI(int i) {
        this.largestDiscardedTimestampUs = Math.max(this.largestDiscardedTimestampUs, OooO0O0(i));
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

    public final void DxDJysLV5r(int i, C4643OooOoo0 oooOoo0) {
        this.sampleDataQueue.OooO0OO(i, oooOoo0);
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
    public final void HISPj7KHQ7(long r10, int r12, int r13, int r14, oOOO0O0O.o0OOo0oO.C4330OooOo r15) {
        /*
            r9 = this;
            boolean r0 = r9.upstreamFormatAdjustmentRequired
            if (r0 == 0) goto L_0x000c
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r9.unadjustedUpstreamFormat
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r0)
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
            boolean r4 = r9.upstreamAllSamplesAreSyncSamples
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
            oOOO0O0O.o0OOo0O.Oooo000 r5 = r9.upstreamFormat
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r0, r4)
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
            long r5 = r9.OooO0O0(r0)     // Catch:{ all -> 0x00a5 }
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
            int r3 = r9.OooO0Oo(r3)     // Catch:{ all -> 0x0061 }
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
            oOOO0O0O.o0Oo0.OoooO r0 = r9.sampleDataQueue
            long r3 = r0.Wja3o2vx62()
            long r5 = (long) r13
            long r3 = r3 - r5
            long r5 = (long) r14
            long r3 = r3 - r5
            monitor-enter(r9)
            int r14 = r9.length     // Catch:{ all -> 0x00d4 }
            if (r14 <= 0) goto L_0x00d7
            int r14 = r14 - r1
            int r14 = r9.OooO0Oo(r14)     // Catch:{ all -> 0x00d4 }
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
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO00o(r14)     // Catch:{ all -> 0x00d4 }
            goto L_0x00d7
        L_0x00d4:
            r10 = move-exception
            goto L_0x01b9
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
            int r14 = r9.OooO0Oo(r14)     // Catch:{ all -> 0x00d4 }
            long[] r0 = r9.timesUs     // Catch:{ all -> 0x00d4 }
            r0[r14] = r10     // Catch:{ all -> 0x00d4 }
            long[] r10 = r9.offsets     // Catch:{ all -> 0x00d4 }
            r10[r14] = r3     // Catch:{ all -> 0x00d4 }
            int[] r10 = r9.sizes     // Catch:{ all -> 0x00d4 }
            r10[r14] = r13     // Catch:{ all -> 0x00d4 }
            int[] r10 = r9.flags     // Catch:{ all -> 0x00d4 }
            r10[r14] = r12     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o0OOo0oO.OooOo[] r10 = r9.cryptoDatas     // Catch:{ all -> 0x00d4 }
            r10[r14] = r15     // Catch:{ all -> 0x00d4 }
            int[] r10 = r9.sourceIds     // Catch:{ all -> 0x00d4 }
            int r11 = r9.upstreamSourceId     // Catch:{ all -> 0x00d4 }
            r10[r14] = r11     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o0Oo0.OoooooO r10 = r9.sharedSampleMetadata     // Catch:{ all -> 0x00d4 }
            boolean r10 = r10.cWbN6pumKk()     // Catch:{ all -> 0x00d4 }
            if (r10 != 0) goto L_0x0123
            oOOO0O0O.o0Oo0.OoooooO r10 = r9.sharedSampleMetadata     // Catch:{ all -> 0x00d4 }
            java.lang.Object r10 = r10.R7N8DF4OVS()     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o0Oo0.o000oOoO r10 = (oOOO0O0O.o0Oo0.o000oOoO) r10     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o0OOo0O.Oooo000 r10 = r10.HISPj7KHQ7     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o0OOo0O.Oooo000 r11 = r9.upstreamFormat     // Catch:{ all -> 0x00d4 }
            boolean r10 = r10.equals(r11)     // Catch:{ all -> 0x00d4 }
            if (r10 != 0) goto L_0x0145
        L_0x0123:
            oOOO0O0O.o0OOo0o.OooOO0 r10 = r9.drmSessionManager     // Catch:{ all -> 0x00d4 }
            if (r10 == 0) goto L_0x0130
            oOOO0O0O.o0OOo0o.OooO0o r11 = r9.drmEventDispatcher     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o0OOo0O.Oooo000 r12 = r9.upstreamFormat     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o0OOo0o.OooO r10 = r10.Wja3o2vx62(r11, r12)     // Catch:{ all -> 0x00d4 }
            goto L_0x0132
        L_0x0130:
            oOOO0O0O.o0OOo0OO.R7N8DF4OVS r10 = oOOO0O0O.o0OOo0o.C4272OooO.OooOOO0     // Catch:{ all -> 0x00d4 }
        L_0x0132:
            oOOO0O0O.o0Oo0.OoooooO r11 = r9.sharedSampleMetadata     // Catch:{ all -> 0x00d4 }
            int r12 = r9.OooO0oO()     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o0Oo0.o000oOoO r13 = new oOOO0O0O.o0Oo0.o000oOoO     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o0OOo0O.Oooo000 r14 = r9.upstreamFormat     // Catch:{ all -> 0x00d4 }
            r14.getClass()     // Catch:{ all -> 0x00d4 }
            r13.<init>(r14, r10)     // Catch:{ all -> 0x00d4 }
            r11.HISPj7KHQ7(r12, r13)     // Catch:{ all -> 0x00d4 }
        L_0x0145:
            int r10 = r9.length     // Catch:{ all -> 0x00d4 }
            int r10 = r10 + r1
            r9.length = r10     // Catch:{ all -> 0x00d4 }
            int r11 = r9.capacity     // Catch:{ all -> 0x00d4 }
            if (r10 != r11) goto L_0x01b7
            int r10 = r11 + 1000
            int[] r12 = new int[r10]     // Catch:{ all -> 0x00d4 }
            long[] r13 = new long[r10]     // Catch:{ all -> 0x00d4 }
            long[] r14 = new long[r10]     // Catch:{ all -> 0x00d4 }
            int[] r15 = new int[r10]     // Catch:{ all -> 0x00d4 }
            int[] r0 = new int[r10]     // Catch:{ all -> 0x00d4 }
            oOOO0O0O.o0OOo0oO.OooOo[] r1 = new oOOO0O0O.o0OOo0oO.C4330OooOo[r10]     // Catch:{ all -> 0x00d4 }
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
            oOOO0O0O.o0OOo0oO.OooOo[] r3 = r9.cryptoDatas     // Catch:{ all -> 0x00d4 }
            int r4 = r9.relativeFirstIndex     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r3, r4, r1, r2, r11)     // Catch:{ all -> 0x00d4 }
            int[] r3 = r9.sourceIds     // Catch:{ all -> 0x00d4 }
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
            oOOO0O0O.o0OOo0oO.OooOo[] r4 = r9.cryptoDatas     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r4, r2, r1, r11, r3)     // Catch:{ all -> 0x00d4 }
            int[] r4 = r9.sourceIds     // Catch:{ all -> 0x00d4 }
            java.lang.System.arraycopy(r4, r2, r12, r11, r3)     // Catch:{ all -> 0x00d4 }
            r9.offsets = r13     // Catch:{ all -> 0x00d4 }
            r9.timesUs = r14     // Catch:{ all -> 0x00d4 }
            r9.flags = r15     // Catch:{ all -> 0x00d4 }
            r9.sizes = r0     // Catch:{ all -> 0x00d4 }
            r9.cryptoDatas = r1     // Catch:{ all -> 0x00d4 }
            r9.sourceIds = r12     // Catch:{ all -> 0x00d4 }
            r9.relativeFirstIndex = r2     // Catch:{ all -> 0x00d4 }
            r9.capacity = r10     // Catch:{ all -> 0x00d4 }
        L_0x01b7:
            monitor-exit(r9)
            return
        L_0x01b9:
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0.C4540OoooOOo.HISPj7KHQ7(long, int, int, int, oOOO0O0O.o0OOo0oO.OooOo):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0021, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean OooO(boolean r5) {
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
            oOOO0O0O.o0OOo0O.Oooo000 r5 = r4.upstreamFormat     // Catch:{ all -> 0x001d }
            if (r5 == 0) goto L_0x0020
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r4.downstreamFormat     // Catch:{ all -> 0x001d }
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
            oOOO0O0O.o0Oo0.OoooooO r5 = r4.sharedSampleMetadata     // Catch:{ all -> 0x001d }
            int r0 = r4.OooO0OO()     // Catch:{ all -> 0x001d }
            java.lang.Object r5 = r5.BsUTWEAMAI(r0)     // Catch:{ all -> 0x001d }
            oOOO0O0O.o0Oo0.o000oOoO r5 = (oOOO0O0O.o0Oo0.o000oOoO) r5     // Catch:{ all -> 0x001d }
            oOOO0O0O.o0OOo0O.Oooo000 r5 = r5.HISPj7KHQ7     // Catch:{ all -> 0x001d }
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r4.downstreamFormat     // Catch:{ all -> 0x001d }
            if (r5 == r0) goto L_0x0036
            monitor-exit(r4)
            return r3
        L_0x0036:
            int r5 = r4.readPosition     // Catch:{ all -> 0x001d }
            int r5 = r4.OooO0Oo(r5)     // Catch:{ all -> 0x001d }
            boolean r5 = r4.OooOO0(r5)     // Catch:{ all -> 0x001d }
            monitor-exit(r4)
            return r5
        L_0x0042:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0.C4540OoooOOo.OooO(boolean):boolean");
    }

    public final synchronized long OooO00o() {
        return this.largestQueuedTimestampUs;
    }

    public final long OooO0O0(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int OooO0Oo = OooO0Oo(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.timesUs[OooO0Oo]);
            if ((this.flags[OooO0Oo] & 1) != 0) {
                break;
            }
            OooO0Oo--;
            if (OooO0Oo == -1) {
                OooO0Oo = this.capacity - 1;
            }
        }
        return j;
    }

    public final int OooO0OO() {
        return this.absoluteFirstIndex + this.readPosition;
    }

    public final int OooO0Oo(int i) {
        int i2 = this.relativeFirstIndex + i;
        int i3 = this.capacity;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized Oooo000 OooO0o() {
        return this.upstreamFormatRequired ? null : this.upstreamFormat;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x003a, code lost:
        return 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized int OooO0o0(long r9, boolean r11) {
        /*
            r8 = this;
            monitor-enter(r8)
            int r0 = r8.readPosition     // Catch:{ all -> 0x0037 }
            int r2 = r8.OooO0Oo(r0)     // Catch:{ all -> 0x0037 }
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0.C4540OoooOOo.OooO0o0(long, boolean):int");
    }

    public final int OooO0oO() {
        return this.absoluteFirstIndex + this.length;
    }

    public final synchronized boolean OooO0oo() {
        return this.isLastSampleQueued;
    }

    public final boolean OooOO0(int i) {
        C4275OooO0OO oooO0OO = this.currentDrmSession;
        return oooO0OO == null || oooO0OO.getState() == 4 || ((this.flags[i] & 1073741824) == 0 && this.currentDrmSession.Wja3o2vx62());
    }

    public final void OooOO0O() {
        C4275OooO0OO oooO0OO = this.currentDrmSession;
        if (oooO0OO != null && oooO0OO.getState() == 1) {
            DrmSession$DrmSessionException error = this.currentDrmSession.getError();
            error.getClass();
            throw error;
        }
    }

    public final void OooOO0o(Oooo000 oooo000, C4168Oooo00O oooo00O) {
        Oooo000 oooo0002;
        Oooo000 oooo0003 = this.downstreamFormat;
        boolean z = oooo0003 == null;
        DrmInitData drmInitData = z ? null : oooo0003.o0000oo0;
        this.downstreamFormat = oooo000;
        DrmInitData drmInitData2 = oooo000.o0000oo0;
        C4281OooOO0 oooOO0 = this.drmSessionManager;
        if (oooOO0 != null) {
            int DxDJysLV5r = oooOO0.DxDJysLV5r(oooo000);
            C4166OooOooo oooOooo = new C4166OooOooo(oooo000);
            oooOooo.OooOoo0(DxDJysLV5r);
            oooo0002 = new Oooo000(oooOooo);
        } else {
            oooo0002 = oooo000;
        }
        oooo00O.Wja3o2vx62 = oooo0002;
        oooo00O.HISPj7KHQ7 = this.currentDrmSession;
        if (this.drmSessionManager != null) {
            if (z || !C4650Oooo0o0.HISPj7KHQ7(drmInitData, drmInitData2)) {
                C4275OooO0OO oooO0OO = this.currentDrmSession;
                C4275OooO0OO BsUTWEAMAI = this.drmSessionManager.BsUTWEAMAI(this.drmEventDispatcher, oooo000);
                this.currentDrmSession = BsUTWEAMAI;
                oooo00O.HISPj7KHQ7 = BsUTWEAMAI;
                if (oooO0OO != null) {
                    oooO0OO.BsUTWEAMAI(this.drmEventDispatcher);
                }
            }
        }
    }

    public final void OooOOO() {
        C4275OooO0OO oooO0OO = this.currentDrmSession;
        if (oooO0OO != null) {
            oooO0OO.BsUTWEAMAI(this.drmEventDispatcher);
            this.currentDrmSession = null;
            this.downstreamFormat = null;
        }
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:49:0x0091=Splitter:B:49:0x0091, B:29:0x003a=Splitter:B:29:0x003a} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int OooOOO0(oOOO0O0O.o0OOo0O.C4168Oooo00O r12, oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk r13, int r14, boolean r15) {
        /*
            r11 = this;
            r0 = r14 & 2
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0008
            r0 = r2
            goto L_0x0009
        L_0x0008:
            r0 = r1
        L_0x0009:
            oOOO0O0O.o0Oo0.OoooOO0 r3 = r11.extrasHolder
            monitor-enter(r11)
            r13.o0000OOO = r1     // Catch:{ all -> 0x002f }
            int r4 = r11.readPosition     // Catch:{ all -> 0x002f }
            int r5 = r11.length     // Catch:{ all -> 0x002f }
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
            if (r4 != 0) goto L_0x0040
            if (r15 != 0) goto L_0x003a
            boolean r15 = r11.isLastSampleQueued     // Catch:{ all -> 0x002f }
            if (r15 == 0) goto L_0x0024
            goto L_0x003a
        L_0x0024:
            oOOO0O0O.o0OOo0O.Oooo000 r15 = r11.upstreamFormat     // Catch:{ all -> 0x002f }
            if (r15 == 0) goto L_0x0038
            if (r0 != 0) goto L_0x0032
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r11.downstreamFormat     // Catch:{ all -> 0x002f }
            if (r15 == r0) goto L_0x0038
            goto L_0x0032
        L_0x002f:
            r12 = move-exception
            goto L_0x00c0
        L_0x0032:
            r11.OooOO0o(r15, r12)     // Catch:{ all -> 0x002f }
            monitor-exit(r11)
        L_0x0036:
            r7 = r8
            goto L_0x0096
        L_0x0038:
            monitor-exit(r11)
            goto L_0x0096
        L_0x003a:
            r13.BsUTWEAMAI(r6)     // Catch:{ all -> 0x002f }
            monitor-exit(r11)
        L_0x003e:
            r7 = r5
            goto L_0x0096
        L_0x0040:
            oOOO0O0O.o0Oo0.OoooooO r15 = r11.sharedSampleMetadata     // Catch:{ all -> 0x002f }
            int r4 = r11.OooO0OO()     // Catch:{ all -> 0x002f }
            java.lang.Object r15 = r15.BsUTWEAMAI(r4)     // Catch:{ all -> 0x002f }
            oOOO0O0O.o0Oo0.o000oOoO r15 = (oOOO0O0O.o0Oo0.o000oOoO) r15     // Catch:{ all -> 0x002f }
            oOOO0O0O.o0OOo0O.Oooo000 r15 = r15.HISPj7KHQ7     // Catch:{ all -> 0x002f }
            if (r0 != 0) goto L_0x0091
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r11.downstreamFormat     // Catch:{ all -> 0x002f }
            if (r15 == r0) goto L_0x0055
            goto L_0x0091
        L_0x0055:
            int r12 = r11.readPosition     // Catch:{ all -> 0x002f }
            int r12 = r11.OooO0Oo(r12)     // Catch:{ all -> 0x002f }
            boolean r15 = r11.OooOO0(r12)     // Catch:{ all -> 0x002f }
            if (r15 != 0) goto L_0x0065
            r13.o0000OOO = r2     // Catch:{ all -> 0x002f }
            monitor-exit(r11)
            goto L_0x0096
        L_0x0065:
            int[] r15 = r11.flags     // Catch:{ all -> 0x002f }
            r15 = r15[r12]     // Catch:{ all -> 0x002f }
            r13.BsUTWEAMAI(r15)     // Catch:{ all -> 0x002f }
            long[] r15 = r11.timesUs     // Catch:{ all -> 0x002f }
            r7 = r15[r12]     // Catch:{ all -> 0x002f }
            r13.o0000OOo = r7     // Catch:{ all -> 0x002f }
            long r9 = r11.startTimeUs     // Catch:{ all -> 0x002f }
            int r15 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r15 >= 0) goto L_0x007d
            r15 = -2147483648(0xffffffff80000000, float:-0.0)
            r13.HISPj7KHQ7(r15)     // Catch:{ all -> 0x002f }
        L_0x007d:
            int[] r15 = r11.sizes     // Catch:{ all -> 0x002f }
            r15 = r15[r12]     // Catch:{ all -> 0x002f }
            r3.HISPj7KHQ7 = r15     // Catch:{ all -> 0x002f }
            long[] r15 = r11.offsets     // Catch:{ all -> 0x002f }
            r7 = r15[r12]     // Catch:{ all -> 0x002f }
            r3.Wja3o2vx62 = r7     // Catch:{ all -> 0x002f }
            oOOO0O0O.o0OOo0oO.OooOo[] r15 = r11.cryptoDatas     // Catch:{ all -> 0x002f }
            r12 = r15[r12]     // Catch:{ all -> 0x002f }
            r3.eyd3OXAZgV = r12     // Catch:{ all -> 0x002f }
            monitor-exit(r11)
            goto L_0x003e
        L_0x0091:
            r11.OooOO0o(r15, r12)     // Catch:{ all -> 0x002f }
            monitor-exit(r11)
            goto L_0x0036
        L_0x0096:
            if (r7 != r5) goto L_0x00bf
            boolean r12 = r13.DxDJysLV5r(r6)
            if (r12 != 0) goto L_0x00bf
            r12 = r14 & 1
            if (r12 == 0) goto L_0x00a3
            r1 = r2
        L_0x00a3:
            r12 = r14 & 4
            if (r12 != 0) goto L_0x00b8
            if (r1 == 0) goto L_0x00b1
            oOOO0O0O.o0Oo0.OoooO r12 = r11.sampleDataQueue
            oOOO0O0O.o0Oo0.OoooOO0 r14 = r11.extrasHolder
            r12.eyd3OXAZgV(r13, r14)
            goto L_0x00b8
        L_0x00b1:
            oOOO0O0O.o0Oo0.OoooO r12 = r11.sampleDataQueue
            oOOO0O0O.o0Oo0.OoooOO0 r14 = r11.extrasHolder
            r12.SJowARcXwM(r13, r14)
        L_0x00b8:
            if (r1 != 0) goto L_0x00bf
            int r12 = r11.readPosition
            int r12 = r12 + r2
            r11.readPosition = r12
        L_0x00bf:
            return r7
        L_0x00c0:
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0.C4540OoooOOo.OooOOO0(oOOO0O0O.o0OOo0O.Oooo00O, oOOO0O0O.o0OOo0o0.cWbN6pumKk, int, boolean):int");
    }

    public final void OooOOOO(boolean z) {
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
    public final synchronized boolean OooOOOo(long r9, boolean r11) {
        /*
            r8 = this;
            monitor-enter(r8)
            monitor-enter(r8)     // Catch:{ all -> 0x0040 }
            r0 = 0
            r8.readPosition = r0     // Catch:{ all -> 0x0044 }
            oOOO0O0O.o0Oo0.OoooO r1 = r8.sampleDataQueue     // Catch:{ all -> 0x0044 }
            r1.OooO00o()     // Catch:{ all -> 0x0044 }
            monitor-exit(r8)     // Catch:{ all -> 0x0040 }
            int r1 = r8.readPosition     // Catch:{ all -> 0x0040 }
            int r3 = r8.OooO0Oo(r1)     // Catch:{ all -> 0x0040 }
            int r1 = r8.readPosition     // Catch:{ all -> 0x0040 }
            int r2 = r8.length     // Catch:{ all -> 0x0040 }
            if (r1 == r2) goto L_0x0042
            long[] r4 = r8.timesUs     // Catch:{ all -> 0x0040 }
            r4 = r4[r3]     // Catch:{ all -> 0x0040 }
            int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r4 < 0) goto L_0x0042
            long r4 = r8.largestQueuedTimestampUs     // Catch:{ all -> 0x0040 }
            int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x0028
            if (r11 != 0) goto L_0x0028
            goto L_0x0042
        L_0x0028:
            int r4 = r2 - r1
            r7 = 1
            r2 = r8
            r5 = r9
            int r11 = r2.OyIbF7L6XB(r3, r4, r5, r7)     // Catch:{ all -> 0x0040 }
            r1 = -1
            if (r11 != r1) goto L_0x0036
            monitor-exit(r8)
            return r0
        L_0x0036:
            r8.startTimeUs = r9     // Catch:{ all -> 0x0040 }
            int r9 = r8.readPosition     // Catch:{ all -> 0x0040 }
            int r9 = r9 + r11
            r8.readPosition = r9     // Catch:{ all -> 0x0040 }
            monitor-exit(r8)
            r9 = 1
            return r9
        L_0x0040:
            r9 = move-exception
            goto L_0x0047
        L_0x0042:
            monitor-exit(r8)
            return r0
        L_0x0044:
            r9 = move-exception
            monitor-exit(r8)     // Catch:{ all -> 0x0040 }
            throw r9     // Catch:{ all -> 0x0040 }
        L_0x0047:
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0.C4540OoooOOo.OooOOOo(long, boolean):boolean");
    }

    public final void OooOOo(C4539OoooOOO ooooOOO) {
        this.upstreamFormatChangeListener = ooooOOO;
    }

    public final void OooOOo0(long j) {
        this.startTimeUs = j;
    }

    public final synchronized void OooOOoo(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.readPosition + i <= this.length) {
                    z = true;
                    C3607eyd3OXAZgV.OooO00o(z);
                    this.readPosition += i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z = false;
        C3607eyd3OXAZgV.OooO00o(z);
        this.readPosition += i;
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
        C4534OoooO ooooO = this.sampleDataQueue;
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
        ooooO.HISPj7KHQ7(j2);
    }

    public final void SJowARcXwM(int i) {
        int OooO0oO = OooO0oO() - i;
        boolean z = false;
        C3607eyd3OXAZgV.OooO00o(OooO0oO >= 0 && OooO0oO <= this.length - this.readPosition);
        int i2 = this.length - OooO0oO;
        this.length = i2;
        this.largestQueuedTimestampUs = Math.max(this.largestDiscardedTimestampUs, OooO0O0(i2));
        if (OooO0oO == 0 && this.isLastSampleQueued) {
            z = true;
        }
        this.isLastSampleQueued = z;
        this.sharedSampleMetadata.eyd3OXAZgV(i);
        int i3 = this.length;
        if (i3 != 0) {
            int OooO0Oo = OooO0Oo(i3 - 1);
            long j = this.offsets[OooO0Oo];
            int i4 = this.sizes[OooO0Oo];
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0117, code lost:
        if (r8 != 16) goto L_0x0119;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0119, code lost:
        r8 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o0OOo0O.Oooo000 r8) {
        /*
            r7 = this;
            r0 = 1
            r1 = 0
            long r2 = r7.sampleOffsetUs
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0028
            long r2 = r8.o0000ooO
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0028
            oOOO0O0O.o0OOo0O.OooOooo r2 = new oOOO0O0O.o0OOo0O.OooOooo
            r2.<init>(r8)
            long r3 = r8.o0000ooO
            long r5 = r7.sampleOffsetUs
            long r3 = r3 + r5
            r2.OoooOo0(r3)
            oOOO0O0O.o0OOo0O.Oooo000 r3 = new oOOO0O0O.o0OOo0O.Oooo000
            r3.<init>(r2)
            goto L_0x0029
        L_0x0028:
            r3 = r8
        L_0x0029:
            r7.upstreamFormatAdjustmentRequired = r1
            r7.unadjustedUpstreamFormat = r8
            monitor-enter(r7)
            r7.upstreamFormatRequired = r1     // Catch:{ all -> 0x0061 }
            oOOO0O0O.o0OOo0O.Oooo000 r8 = r7.upstreamFormat     // Catch:{ all -> 0x0061 }
            boolean r8 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7(r3, r8)     // Catch:{ all -> 0x0061 }
            if (r8 == 0) goto L_0x003c
            monitor-exit(r7)
            r0 = r1
            goto L_0x011f
        L_0x003c:
            oOOO0O0O.o0Oo0.OoooooO r8 = r7.sharedSampleMetadata     // Catch:{ all -> 0x0061 }
            boolean r8 = r8.cWbN6pumKk()     // Catch:{ all -> 0x0061 }
            if (r8 != 0) goto L_0x0064
            oOOO0O0O.o0Oo0.OoooooO r8 = r7.sharedSampleMetadata     // Catch:{ all -> 0x0061 }
            java.lang.Object r8 = r8.R7N8DF4OVS()     // Catch:{ all -> 0x0061 }
            oOOO0O0O.o0Oo0.o000oOoO r8 = (oOOO0O0O.o0Oo0.o000oOoO) r8     // Catch:{ all -> 0x0061 }
            oOOO0O0O.o0OOo0O.Oooo000 r8 = r8.HISPj7KHQ7     // Catch:{ all -> 0x0061 }
            boolean r8 = r8.equals(r3)     // Catch:{ all -> 0x0061 }
            if (r8 == 0) goto L_0x0064
            oOOO0O0O.o0Oo0.OoooooO r8 = r7.sharedSampleMetadata     // Catch:{ all -> 0x0061 }
            java.lang.Object r8 = r8.R7N8DF4OVS()     // Catch:{ all -> 0x0061 }
            oOOO0O0O.o0Oo0.o000oOoO r8 = (oOOO0O0O.o0Oo0.o000oOoO) r8     // Catch:{ all -> 0x0061 }
            oOOO0O0O.o0OOo0O.Oooo000 r8 = r8.HISPj7KHQ7     // Catch:{ all -> 0x0061 }
            r7.upstreamFormat = r8     // Catch:{ all -> 0x0061 }
            goto L_0x0066
        L_0x0061:
            r8 = move-exception
            goto L_0x012b
        L_0x0064:
            r7.upstreamFormat = r3     // Catch:{ all -> 0x0061 }
        L_0x0066:
            oOOO0O0O.o0OOo0O.Oooo000 r8 = r7.upstreamFormat     // Catch:{ all -> 0x0061 }
            java.lang.String r2 = r8.o0000oO0     // Catch:{ all -> 0x0061 }
            java.lang.String r8 = r8.o0000o0O     // Catch:{ all -> 0x0061 }
            int r3 = oOOO0O0O.o0Oo0Oo.OooOo00.HISPj7KHQ7     // Catch:{ all -> 0x0061 }
            if (r2 != 0) goto L_0x0073
        L_0x0070:
            r8 = r1
            goto L_0x011a
        L_0x0073:
            r3 = -1
            int r4 = r2.hashCode()
            switch(r4) {
                case -2123537834: goto L_0x00f4;
                case -432837260: goto L_0x00e9;
                case -432837259: goto L_0x00de;
                case -53558318: goto L_0x00d3;
                case 187078296: goto L_0x00c8;
                case 187094639: goto L_0x00bd;
                case 1504578661: goto L_0x00b2;
                case 1504619009: goto L_0x00a7;
                case 1504831518: goto L_0x0099;
                case 1903231877: goto L_0x008b;
                case 1903589369: goto L_0x007d;
                default: goto L_0x007b;
            }
        L_0x007b:
            goto L_0x00fe
        L_0x007d:
            java.lang.String r4 = "audio/g711-mlaw"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0087
            goto L_0x00fe
        L_0x0087:
            r3 = 10
            goto L_0x00fe
        L_0x008b:
            java.lang.String r4 = "audio/g711-alaw"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0095
            goto L_0x00fe
        L_0x0095:
            r3 = 9
            goto L_0x00fe
        L_0x0099:
            java.lang.String r4 = "audio/mpeg"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00a3
            goto L_0x00fe
        L_0x00a3:
            r3 = 8
            goto L_0x00fe
        L_0x00a7:
            java.lang.String r4 = "audio/flac"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00b0
            goto L_0x00fe
        L_0x00b0:
            r3 = 7
            goto L_0x00fe
        L_0x00b2:
            java.lang.String r4 = "audio/eac3"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00bb
            goto L_0x00fe
        L_0x00bb:
            r3 = 6
            goto L_0x00fe
        L_0x00bd:
            java.lang.String r4 = "audio/raw"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00c6
            goto L_0x00fe
        L_0x00c6:
            r3 = 5
            goto L_0x00fe
        L_0x00c8:
            java.lang.String r4 = "audio/ac3"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00d1
            goto L_0x00fe
        L_0x00d1:
            r3 = 4
            goto L_0x00fe
        L_0x00d3:
            java.lang.String r4 = "audio/mp4a-latm"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00dc
            goto L_0x00fe
        L_0x00dc:
            r3 = 3
            goto L_0x00fe
        L_0x00de:
            java.lang.String r4 = "audio/mpeg-L2"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00e7
            goto L_0x00fe
        L_0x00e7:
            r3 = 2
            goto L_0x00fe
        L_0x00e9:
            java.lang.String r4 = "audio/mpeg-L1"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00f2
            goto L_0x00fe
        L_0x00f2:
            r3 = r0
            goto L_0x00fe
        L_0x00f4:
            java.lang.String r4 = "audio/eac3-joc"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00fd
            goto L_0x00fe
        L_0x00fd:
            r3 = r1
        L_0x00fe:
            switch(r3) {
                case 0: goto L_0x0119;
                case 1: goto L_0x0119;
                case 2: goto L_0x0119;
                case 3: goto L_0x0103;
                case 4: goto L_0x0119;
                case 5: goto L_0x0119;
                case 6: goto L_0x0119;
                case 7: goto L_0x0119;
                case 8: goto L_0x0119;
                case 9: goto L_0x0119;
                case 10: goto L_0x0119;
                default: goto L_0x0101;
            }
        L_0x0101:
            goto L_0x0070
        L_0x0103:
            if (r8 != 0) goto L_0x0107
            goto L_0x0070
        L_0x0107:
            oOOO0O0O.o00O00o.OooOO0 r8 = oOOO0O0O.o0Oo0Oo.OooOo00.DxDJysLV5r(r8)     // Catch:{ all -> 0x0061 }
            if (r8 != 0) goto L_0x010f
            goto L_0x0070
        L_0x010f:
            int r8 = r8.HISPj7KHQ7()     // Catch:{ all -> 0x0061 }
            if (r8 == 0) goto L_0x0070
            r2 = 16
            if (r8 == r2) goto L_0x0070
        L_0x0119:
            r8 = r0
        L_0x011a:
            r7.upstreamAllSamplesAreSyncSamples = r8     // Catch:{ all -> 0x0061 }
            r7.loggedUnexpectedNonSyncSample = r1     // Catch:{ all -> 0x0061 }
            monitor-exit(r7)
        L_0x011f:
            oOOO0O0O.o0Oo0.OoooOOO r8 = r7.upstreamFormatChangeListener
            if (r8 == 0) goto L_0x012a
            if (r0 == 0) goto L_0x012a
            oOOO0O0O.o0Oo0.Oooo0oo r8 = (oOOO0O0O.o0Oo0.C4533Oooo0oo) r8
            r8.OooOo0()
        L_0x012a:
            return
        L_0x012b:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0.C4540OoooOOo.Wja3o2vx62(oOOO0O0O.o0OOo0O.Oooo000):void");
    }

    public final void cWbN6pumKk() {
        long BsUTWEAMAI;
        C4534OoooO ooooO = this.sampleDataQueue;
        synchronized (this) {
            int i = this.length;
            BsUTWEAMAI = i == 0 ? -1 : BsUTWEAMAI(i);
        }
        ooooO.HISPj7KHQ7(BsUTWEAMAI);
    }

    public final int eyd3OXAZgV(OooO00o oooO00o, int i, boolean z) {
        return this.sampleDataQueue.OooO0O0(oooO00o, i, z);
    }
}
