package oOOO0O0O.o00OO0OO;

import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2203Oooo0OO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class Wja3o2vx62 implements SJowARcXwM {
    private static final int DEFAULT_OFFSET = 30000;
    private static final int MATCH_BYTE_RANGE = 100000;
    private static final int MATCH_RANGE = 72000;
    private static final int STATE_IDLE = 4;
    private static final int STATE_READ_LAST_PAGE = 1;
    private static final int STATE_SEEK = 2;
    private static final int STATE_SEEK_TO_END = 0;
    private static final int STATE_SKIP = 3;
    private long end;
    private long endGranule;
    private final cWbN6pumKk pageHeader;
    /* access modifiers changed from: private */
    public final long payloadEndPosition;
    /* access modifiers changed from: private */
    public final long payloadStartPosition;
    private long positionBeforeSeekToEnd;
    private long start;
    private long startGranule;
    private int state;
    /* access modifiers changed from: private */
    public final OooO0O0 streamReader;
    private long targetGranule;
    /* access modifiers changed from: private */
    public long totalGranules;

    public Wja3o2vx62(OooO0O0 oooO0O0, long j, long j2, long j3, long j4, boolean z) {
        C8253OooO0Oo.OooO0oo(j >= 0 && j2 > j);
        this.streamReader = oooO0O0;
        this.payloadStartPosition = j;
        this.payloadEndPosition = j2;
        if (j3 == j2 - j || z) {
            this.totalGranules = j4;
            this.state = 4;
        } else {
            this.state = 0;
        }
        this.pageHeader = new cWbN6pumKk();
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c5 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00c6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long OyIbF7L6XB(oOOO0O0O.o00O0OoO.C2187OooOOo0 r23) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            int r2 = r0.state
            r3 = 0
            r5 = -1
            r7 = 0
            r8 = 1
            r9 = 4
            if (r2 == 0) goto L_0x0102
            if (r2 == r8) goto L_0x0115
            r8 = 2
            r12 = 3
            if (r2 == r8) goto L_0x0023
            if (r2 == r12) goto L_0x0020
            if (r2 != r9) goto L_0x001a
            return r5
        L_0x001a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0020:
            r4 = r5
            goto L_0x00c8
        L_0x0023:
            long r13 = r0.start
            long r10 = r0.end
            int r2 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r2 != 0) goto L_0x002f
        L_0x002b:
            r2 = r5
            r4 = r2
            goto L_0x00c1
        L_0x002f:
            long r10 = r23.getPosition()
            oOOO0O0O.o00OO0OO.cWbN6pumKk r2 = r0.pageHeader
            long r13 = r0.end
            boolean r2 = r2.Wja3o2vx62(r1, r13)
            if (r2 != 0) goto L_0x004e
            long r2 = r0.start
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 == 0) goto L_0x0046
            r4 = r5
            goto L_0x00c1
        L_0x0046:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "No ogg page can be found."
            r1.<init>(r2)
            throw r1
        L_0x004e:
            oOOO0O0O.o00OO0OO.cWbN6pumKk r2 = r0.pageHeader
            r2.HISPj7KHQ7(r1, r7)
            r23.resetPeekPosition()
            long r13 = r0.targetGranule
            oOOO0O0O.o00OO0OO.cWbN6pumKk r2 = r0.pageHeader
            long r7 = r2.Wja3o2vx62
            long r13 = r13 - r7
            int r15 = r2.DxDJysLV5r
            int r2 = r2.BsUTWEAMAI
            int r15 = r15 + r2
            int r2 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r2 > 0) goto L_0x006e
            r16 = 72000(0x11940, double:3.55727E-319)
            int r2 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r2 >= 0) goto L_0x006e
            goto L_0x002b
        L_0x006e:
            int r2 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r2 >= 0) goto L_0x0077
            r0.end = r10
            r0.endGranule = r7
            goto L_0x0085
        L_0x0077:
            long r3 = r23.getPosition()
            long r7 = (long) r15
            long r3 = r3 + r7
            r0.start = r3
            oOOO0O0O.o00OO0OO.cWbN6pumKk r3 = r0.pageHeader
            long r3 = r3.Wja3o2vx62
            r0.startGranule = r3
        L_0x0085:
            long r3 = r0.end
            long r7 = r0.start
            long r3 = r3 - r7
            r10 = 100000(0x186a0, double:4.94066E-319)
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 >= 0) goto L_0x0096
            r0.end = r7
            r4 = r5
            r2 = r7
            goto L_0x00c1
        L_0x0096:
            long r3 = (long) r15
            if (r2 > 0) goto L_0x009c
            r10 = 2
            goto L_0x009e
        L_0x009c:
            r10 = 1
        L_0x009e:
            long r3 = r3 * r10
            long r10 = r23.getPosition()
            long r10 = r10 - r3
            long r2 = r0.end
            long r5 = r0.start
            long r16 = r2 - r5
            long r16 = r16 * r13
            long r13 = r0.endGranule
            long r7 = r0.startGranule
            long r13 = r13 - r7
            long r16 = r16 / r13
            long r16 = r16 + r10
            r7 = 1
            long r20 = r2 - r7
            r18 = r5
            long r2 = oOOO0O0O.o00O00O.C1919OooOo0o.OyIbF7L6XB(r16, r18, r20)
            r4 = -1
        L_0x00c1:
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x00c6
            return r2
        L_0x00c6:
            r0.state = r12
        L_0x00c8:
            oOOO0O0O.o00OO0OO.cWbN6pumKk r2 = r0.pageHeader
            r2.Wja3o2vx62(r1, r4)
            oOOO0O0O.o00OO0OO.cWbN6pumKk r2 = r0.pageHeader
            r3 = 0
            r2.HISPj7KHQ7(r1, r3)
            oOOO0O0O.o00OO0OO.cWbN6pumKk r2 = r0.pageHeader
            long r3 = r2.Wja3o2vx62
            long r5 = r0.targetGranule
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x00e9
            r23.resetPeekPosition()
            r0.state = r9
            long r1 = r0.startGranule
            r5 = 2
            long r1 = r1 + r5
            long r1 = -r1
            return r1
        L_0x00e9:
            r5 = 2
            int r3 = r2.DxDJysLV5r
            int r2 = r2.BsUTWEAMAI
            int r3 = r3 + r2
            r1.skipFully(r3)
            long r2 = r23.getPosition()
            r0.start = r2
            oOOO0O0O.o00OO0OO.cWbN6pumKk r2 = r0.pageHeader
            long r2 = r2.Wja3o2vx62
            r0.startGranule = r2
            r4 = -1
            goto L_0x00c8
        L_0x0102:
            long r5 = r23.getPosition()
            r0.positionBeforeSeekToEnd = r5
            r0.state = r8
            long r10 = r0.payloadEndPosition
            r12 = 65307(0xff1b, double:3.2266E-319)
            long r10 = r10 - r12
            int r2 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r2 <= 0) goto L_0x0115
            return r10
        L_0x0115:
            oOOO0O0O.o00OO0OO.cWbN6pumKk r2 = r0.pageHeader
            r5 = 0
            r2.HISPj7KHQ7 = r5
            r2.Wja3o2vx62 = r3
            r2.eyd3OXAZgV = r5
            r2.DxDJysLV5r = r5
            r2.BsUTWEAMAI = r5
            r3 = -1
            boolean r2 = r2.Wja3o2vx62(r1, r3)
            if (r2 == 0) goto L_0x0174
            oOOO0O0O.o00OO0OO.cWbN6pumKk r2 = r0.pageHeader
            r2.HISPj7KHQ7(r1, r5)
            oOOO0O0O.o00OO0OO.cWbN6pumKk r2 = r0.pageHeader
            int r3 = r2.DxDJysLV5r
            int r2 = r2.BsUTWEAMAI
            int r3 = r3 + r2
            r1.skipFully(r3)
            oOOO0O0O.o00OO0OO.cWbN6pumKk r2 = r0.pageHeader
            long r2 = r2.Wja3o2vx62
        L_0x013d:
            oOOO0O0O.o00OO0OO.cWbN6pumKk r4 = r0.pageHeader
            int r5 = r4.HISPj7KHQ7
            r5 = r5 & r9
            if (r5 == r9) goto L_0x016d
            r5 = -1
            boolean r4 = r4.Wja3o2vx62(r1, r5)
            if (r4 == 0) goto L_0x016d
            long r10 = r23.getPosition()
            long r12 = r0.payloadEndPosition
            int r4 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r4 >= 0) goto L_0x016d
            oOOO0O0O.o00OO0OO.cWbN6pumKk r4 = r0.pageHeader
            boolean r4 = r4.HISPj7KHQ7(r1, r8)
            if (r4 == 0) goto L_0x016d
            oOOO0O0O.o00OO0OO.cWbN6pumKk r4 = r0.pageHeader
            int r7 = r4.DxDJysLV5r
            int r4 = r4.BsUTWEAMAI
            int r7 = r7 + r4
            r1.skipFully(r7)     // Catch:{ EOFException -> 0x016d }
            oOOO0O0O.o00OO0OO.cWbN6pumKk r2 = r0.pageHeader
            long r2 = r2.Wja3o2vx62
            goto L_0x013d
        L_0x016d:
            r0.totalGranules = r2
            r0.state = r9
            long r1 = r0.positionBeforeSeekToEnd
            return r1
        L_0x0174:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO0OO.Wja3o2vx62.OyIbF7L6XB(oOOO0O0O.o00O0OoO.OooOOo0):long");
    }

    public final C2203Oooo0OO createSeekMap() {
        if (this.totalGranules != 0) {
            return new HISPj7KHQ7(this);
        }
        return null;
    }

    public final void startSeek(long j) {
        this.targetGranule = C1919OooOo0o.OyIbF7L6XB(j, 0, this.totalGranules - 1);
        this.state = 2;
        this.start = this.payloadStartPosition;
        this.end = this.payloadEndPosition;
        this.startGranule = 0;
        this.endGranule = this.totalGranules;
    }
}
