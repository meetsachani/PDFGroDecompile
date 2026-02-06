package oOOO0O0O.ooOOoOOo;

import com.ping.comed.hash.Wja3o2vx62;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: oOOO0O0O.ooOOoOOo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C9982OyIbF7L6XB extends C9985Wja3o2vx62 {
    private static final long C1 = -8663945395140668459L;
    private static final long C2 = 5545529020109919103L;
    private static final int CHUNK_SIZE = 16;
    private long h1;
    private long h2;
    private int length = 0;

    public C9982OyIbF7L6XB(int i) {
        super(16);
        long j = (long) i;
        this.h1 = j;
        this.h2 = j;
    }

    public final void o00Ooo(ByteBuffer byteBuffer) {
        long j = byteBuffer.getLong();
        long j2 = byteBuffer.getLong();
        long rotateLeft = (Long.rotateLeft(j * C1, 31) * C2) ^ this.h1;
        this.h1 = rotateLeft;
        long rotateLeft2 = Long.rotateLeft(rotateLeft, 27);
        long j3 = this.h2;
        this.h1 = ((rotateLeft2 + j3) * 5) + 1390208809;
        long rotateLeft3 = (Long.rotateLeft(j2 * C2, 33) * C1) ^ j3;
        this.h2 = rotateLeft3;
        this.h2 = ((Long.rotateLeft(rotateLeft3, 31) + this.h1) * 5) + 944331445;
        this.length += 16;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x006b, code lost:
        r7 = r7 ^ ((long) (r14.get(8) & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0073, code lost:
        r0 = r14.getLong();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0083, code lost:
        r4 = (((long) (r14.get(5) & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 40) ^ r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0090, code lost:
        r3 = r4 ^ (((long) (r14.get(4) & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 32);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x009d, code lost:
        r2 = r3 ^ (((long) (r14.get(3) & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 24);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00aa, code lost:
        r0 = (((long) (r14.get(2) & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 16) ^ r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00b7, code lost:
        r0 = r0 ^ (((long) (r14.get(1) & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00c3, code lost:
        r0 = r0 ^ ((long) (r14.get(0) & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00cc, code lost:
        r13.h1 = (java.lang.Long.rotateLeft(r0 * C1, 31) * C2) ^ r13.h1;
        r13.h2 ^= java.lang.Long.rotateLeft(r7 * C2, 33) * C1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00f0, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0030, code lost:
        r7 = r7 ^ (((long) (r14.get(13) & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 40);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x003c, code lost:
        r7 = r7 ^ (((long) (r14.get(12) & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 32);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0048, code lost:
        r7 = r7 ^ (((long) (r14.get(11) & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 24);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0054, code lost:
        r7 = r7 ^ (((long) (r14.get(10) & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 16);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0060, code lost:
        r7 = r7 ^ (((long) (r14.get(9) & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 8);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o00o0O(java.nio.ByteBuffer r14) {
        /*
            r13 = this;
            int r0 = r13.length
            int r1 = r14.remaining()
            int r1 = r1 + r0
            r13.length = r1
            int r0 = r14.remaining()
            r1 = 16
            r2 = 24
            r3 = 32
            r4 = 40
            r5 = 48
            r6 = 8
            r7 = 0
            switch(r0) {
                case 1: goto L_0x00c2;
                case 2: goto L_0x00b6;
                case 3: goto L_0x00a9;
                case 4: goto L_0x009c;
                case 5: goto L_0x008f;
                case 6: goto L_0x0082;
                case 7: goto L_0x0078;
                case 8: goto L_0x0073;
                case 9: goto L_0x006b;
                case 10: goto L_0x0060;
                case 11: goto L_0x0054;
                case 12: goto L_0x0048;
                case 13: goto L_0x003c;
                case 14: goto L_0x0030;
                case 15: goto L_0x0026;
                default: goto L_0x001e;
            }
        L_0x001e:
            java.lang.AssertionError r14 = new java.lang.AssertionError
            java.lang.String r0 = "Should never get here."
            r14.<init>(r0)
            throw r14
        L_0x0026:
            r0 = 14
            byte r0 = r14.get(r0)
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r7 = (long) r0
            long r7 = r7 << r5
        L_0x0030:
            r0 = 13
            byte r0 = r14.get(r0)
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r9 = (long) r0
            long r4 = r9 << r4
            long r7 = r7 ^ r4
        L_0x003c:
            r0 = 12
            byte r0 = r14.get(r0)
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r4 = (long) r0
            long r3 = r4 << r3
            long r7 = r7 ^ r3
        L_0x0048:
            r0 = 11
            byte r0 = r14.get(r0)
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r3 = (long) r0
            long r2 = r3 << r2
            long r7 = r7 ^ r2
        L_0x0054:
            r0 = 10
            byte r0 = r14.get(r0)
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r2 = (long) r0
            long r0 = r2 << r1
            long r7 = r7 ^ r0
        L_0x0060:
            r0 = 9
            byte r0 = r14.get(r0)
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r0 = (long) r0
            long r0 = r0 << r6
            long r7 = r7 ^ r0
        L_0x006b:
            byte r0 = r14.get(r6)
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r0 = (long) r0
            long r7 = r7 ^ r0
        L_0x0073:
            long r0 = r14.getLong()
            goto L_0x00cc
        L_0x0078:
            r0 = 6
            byte r0 = r14.get(r0)
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r9 = (long) r0
            long r9 = r9 << r5
            goto L_0x0083
        L_0x0082:
            r9 = r7
        L_0x0083:
            r0 = 5
            byte r0 = r14.get(r0)
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r11 = (long) r0
            long r4 = r11 << r4
            long r4 = r4 ^ r9
            goto L_0x0090
        L_0x008f:
            r4 = r7
        L_0x0090:
            r0 = 4
            byte r0 = r14.get(r0)
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r9 = (long) r0
            long r9 = r9 << r3
            long r3 = r4 ^ r9
            goto L_0x009d
        L_0x009c:
            r3 = r7
        L_0x009d:
            r0 = 3
            byte r0 = r14.get(r0)
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r9 = (long) r0
            long r9 = r9 << r2
            long r2 = r3 ^ r9
            goto L_0x00aa
        L_0x00a9:
            r2 = r7
        L_0x00aa:
            r0 = 2
            byte r0 = r14.get(r0)
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r4 = (long) r0
            long r0 = r4 << r1
            long r0 = r0 ^ r2
            goto L_0x00b7
        L_0x00b6:
            r0 = r7
        L_0x00b7:
            r2 = 1
            byte r2 = r14.get(r2)
            r2 = r2 & 255(0xff, float:3.57E-43)
            long r2 = (long) r2
            long r2 = r2 << r6
            long r0 = r0 ^ r2
            goto L_0x00c3
        L_0x00c2:
            r0 = r7
        L_0x00c3:
            r2 = 0
            byte r14 = r14.get(r2)
            r14 = r14 & 255(0xff, float:3.57E-43)
            long r2 = (long) r14
            long r0 = r0 ^ r2
        L_0x00cc:
            long r2 = r13.h1
            r4 = -8663945395140668459(0x87c37b91114253d5, double:-2.8811287363897357E-271)
            long r0 = r0 * r4
            r14 = 31
            long r0 = java.lang.Long.rotateLeft(r0, r14)
            r9 = 5545529020109919103(0x4cf5ad432745937f, double:5.573325460219186E62)
            long r0 = r0 * r9
            long r0 = r0 ^ r2
            r13.h1 = r0
            long r0 = r13.h2
            long r7 = r7 * r9
            r14 = 33
            long r2 = java.lang.Long.rotateLeft(r7, r14)
            long r2 = r2 * r4
            long r0 = r0 ^ r2
            r13.h2 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooOOoOOo.C9982OyIbF7L6XB.o00o0O(java.nio.ByteBuffer):void");
    }

    public final Wja3o2vx62 ooOO() {
        long j = this.h1;
        long j2 = (long) this.length;
        long j3 = j ^ j2;
        long j4 = j2 ^ this.h2;
        long j5 = j3 + j4;
        long j6 = j4 + j5;
        long j7 = (j5 ^ (j5 >>> 33)) * -49064778989728563L;
        long j8 = (j7 ^ (j7 >>> 33)) * -4265267296055464877L;
        long j9 = (j6 ^ (j6 >>> 33)) * -49064778989728563L;
        long j10 = (j9 ^ (j9 >>> 33)) * -4265267296055464877L;
        long j11 = j10 ^ (j10 >>> 33);
        long j12 = (j8 ^ (j8 >>> 33)) + j11;
        this.h1 = j12;
        this.h2 = j11 + j12;
        return Wja3o2vx62.fromBytesNoCopy(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.h1).putLong(this.h2).array());
    }
}
