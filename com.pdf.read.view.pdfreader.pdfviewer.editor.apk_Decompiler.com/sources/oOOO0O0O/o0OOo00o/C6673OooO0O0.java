package oOOO0O0O.o0ooO00o;

import java.nio.channels.FileChannel;

/* renamed from: oOOO0O0O.o0ooO00o.OooO0O0  reason: case insensitive filesystem */
public final class C6673OooO0O0 extends C6684cWbN6pumKk {
    private final int bufferSize;
    private final FileChannel channel;
    private final C6672OooO00o mru;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C6673OooO0O0(java.nio.channels.FileChannel r18) {
        /*
            r17 = this;
            r0 = r17
            long r1 = r18.size()
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L_0x0048
            r5 = 4194304(0x400000, float:5.877472E-39)
            long r6 = (long) r5
            long r8 = r1 / r6
            int r8 = (int) r8
            long r9 = r1 % r6
            int r3 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            r4 = 0
            if (r3 != 0) goto L_0x001b
            r3 = r4
            goto L_0x001c
        L_0x001b:
            r3 = 1
        L_0x001c:
            int r8 = r8 + r3
            oOOO0O0O.o0ooO00o.OyIbF7L6XB[] r3 = new oOOO0O0O.o0ooO00o.C6680OyIbF7L6XB[r8]
        L_0x001f:
            if (r4 >= r8) goto L_0x0037
            long r9 = (long) r4
            long r13 = r9 * r6
            long r9 = r1 - r13
            long r15 = java.lang.Math.min(r9, r6)
            oOOO0O0O.o0ooO00o.OyIbF7L6XB r9 = new oOOO0O0O.o0ooO00o.OyIbF7L6XB
            r11 = r9
            r12 = r18
            r11.<init>(r12, r13, r15)
            r3[r4] = r9
            int r4 = r4 + 1
            goto L_0x001f
        L_0x0037:
            r0.<init>(r3)
            r1 = r18
            r0.channel = r1
            r0.bufferSize = r5
            oOOO0O0O.o0ooO00o.OooO00o r1 = new oOOO0O0O.o0ooO00o.OooO00o
            r1.<init>()
            r0.mru = r1
            return
        L_0x0048:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "File size must be greater than zero"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO00o.C6673OooO0O0.<init>(java.nio.channels.FileChannel):void");
    }

    public final void BsUTWEAMAI(C6675OooO0Oo oooO0Oo) {
        C6675OooO0Oo oooO0Oo2 = (C6675OooO0Oo) this.mru.HISPj7KHQ7(oooO0Oo);
        if (oooO0Oo2 != null) {
            oooO0Oo2.close();
        }
    }

    public final int DxDJysLV5r(long j) {
        return (int) (j / ((long) this.bufferSize));
    }

    public final void close() {
        super.close();
        this.channel.close();
    }
}
