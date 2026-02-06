package oOOO0O0O.oO00OoOO;

import java.io.OutputStream;

/* renamed from: oOOO0O0O.oO00OoOO.SJowARcXwM  reason: case insensitive filesystem */
public final class C7359SJowARcXwM extends OutputStream {
    private static final C7361cWbN6pumKk[] BLACK_NONTERMINATING_CODES = new C7361cWbN6pumKk[40];
    private static final C7361cWbN6pumKk[] BLACK_TERMINATING_CODES = new C7361cWbN6pumKk[64];
    private static final C7361cWbN6pumKk[] WHITE_NONTERMINATING_CODES = new C7361cWbN6pumKk[40];
    private static final C7361cWbN6pumKk[] WHITE_TERMINATING_CODES = new C7361cWbN6pumKk[64];
    private int[] changesCurrentRow;
    private int changesCurrentRowLength = 0;
    private int[] changesReferenceRow;
    private int changesReferenceRowLength = 0;
    private final int columns;
    private int currentBufferLength = 0;
    private int currentRow = 0;
    private final int fillOrder;
    private final byte[] inputBuffer;
    private final int inputBufferLength;
    private byte outputBuffer = 0;
    private byte outputBufferBitLength = 0;
    private final int rows;
    private final OutputStream stream;

    static {
        int i = 0;
        while (true) {
            short[][] sArr = C7358R7N8DF4OVS.o0000OOO;
            if (i >= 9) {
                break;
            }
            int i2 = i + 4;
            int i3 = 0;
            while (true) {
                short[] sArr2 = C7358R7N8DF4OVS.o0000Oo0[i];
                if (i3 >= sArr2.length) {
                    break;
                }
                short s = C7358R7N8DF4OVS.o0000Oo[i][i3];
                short s2 = sArr2[i3];
                if (s < 64) {
                    WHITE_TERMINATING_CODES[s] = new C7361cWbN6pumKk(s2, i2);
                } else {
                    WHITE_NONTERMINATING_CODES[(s / 64) - 1] = new C7361cWbN6pumKk(s2, i2);
                }
                i3++;
            }
            i++;
        }
        int i4 = 0;
        while (true) {
            short[][] sArr3 = C7358R7N8DF4OVS.o0000OOO;
            if (i4 < 12) {
                int i5 = i4 + 2;
                int i6 = 0;
                while (true) {
                    short[] sArr4 = C7358R7N8DF4OVS.o0000OOO[i4];
                    if (i6 >= sArr4.length) {
                        break;
                    }
                    short s3 = C7358R7N8DF4OVS.o0000OOo[i4][i6];
                    short s4 = sArr4[i6];
                    if (s3 < 64) {
                        BLACK_TERMINATING_CODES[s3] = new C7361cWbN6pumKk(s4, i5);
                    } else {
                        BLACK_NONTERMINATING_CODES[(s3 / 64) - 1] = new C7361cWbN6pumKk(s4, i5);
                    }
                    i6++;
                }
                i4++;
            } else {
                return;
            }
        }
    }

    public C7359SJowARcXwM(OutputStream outputStream, int i, int i2) {
        this.stream = outputStream;
        this.columns = i;
        this.rows = i2;
        this.fillOrder = 1;
        this.changesReferenceRow = new int[i];
        this.changesCurrentRow = new int[i];
        int i3 = (i + 7) / 8;
        this.inputBufferLength = i3;
        this.inputBuffer = new byte[i3];
    }

    public final void Wja3o2vx62(int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            boolean z = ((i >> ((i2 - i3) - 1)) & 1) == 1;
            if (this.fillOrder == 1) {
                this.outputBuffer = (byte) ((z ? 1 << (7 - (this.outputBufferBitLength % 8)) : 0) | this.outputBuffer);
            } else {
                this.outputBuffer = (byte) ((z ? 1 << (this.outputBufferBitLength % 8) : 0) | this.outputBuffer);
            }
            byte b2 = (byte) (this.outputBufferBitLength + 1);
            this.outputBufferBitLength = b2;
            if (b2 == 8) {
                this.stream.write(this.outputBuffer);
                this.outputBuffer = 0;
                this.outputBufferBitLength = 0;
            }
        }
    }

    public final void close() {
        this.stream.close();
    }

    public final void eyd3OXAZgV(int i, boolean z) {
        int i2 = i / 64;
        C7361cWbN6pumKk[] cwbn6pumkkArr = z ? WHITE_NONTERMINATING_CODES : BLACK_NONTERMINATING_CODES;
        while (i2 > 0) {
            if (i2 >= cwbn6pumkkArr.length) {
                Wja3o2vx62(cwbn6pumkkArr[cwbn6pumkkArr.length - 1].HISPj7KHQ7, cwbn6pumkkArr[cwbn6pumkkArr.length - 1].Wja3o2vx62);
                i2 -= cwbn6pumkkArr.length;
            } else {
                C7361cWbN6pumKk cwbn6pumkk = cwbn6pumkkArr[i2 - 1];
                Wja3o2vx62(cwbn6pumkk.HISPj7KHQ7, cwbn6pumkk.Wja3o2vx62);
                i2 = 0;
            }
        }
        C7361cWbN6pumKk cwbn6pumkk2 = z ? WHITE_TERMINATING_CODES[i % 64] : BLACK_TERMINATING_CODES[i % 64];
        Wja3o2vx62(cwbn6pumkk2.HISPj7KHQ7, cwbn6pumkk2.Wja3o2vx62);
    }

    public final void flush() {
        this.stream.flush();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006e, code lost:
        if (r3 >= r7) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0070, code lost:
        r6[1] = r8[r3];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void write(int r13) {
        /*
            r12 = this;
            byte[] r0 = r12.inputBuffer
            int r1 = r12.currentBufferLength
            byte r13 = (byte) r13
            r0[r1] = r13
            r13 = 1
            int r1 = r1 + r13
            r12.currentBufferLength = r1
            int r0 = r12.inputBufferLength
            if (r1 != r0) goto L_0x010d
            int r0 = r12.currentRow
            int r0 = r0 + r13
            r12.currentRow = r0
            int[] r0 = r12.changesReferenceRow
            int[] r1 = r12.changesCurrentRow
            r12.changesReferenceRow = r1
            r12.changesCurrentRow = r0
            int r0 = r12.changesCurrentRowLength
            r12.changesReferenceRowLength = r0
            r0 = 0
            r12.changesCurrentRowLength = r0
            r2 = r13
            r1 = r0
        L_0x0025:
            int r3 = r12.columns
            r4 = 7
            if (r1 >= r3) goto L_0x004a
            int r3 = r1 / 8
            int r5 = r1 % 8
            byte[] r6 = r12.inputBuffer
            byte r3 = r6[r3]
            int r4 = r4 - r5
            int r3 = r3 >> r4
            r3 = r3 & r13
            if (r3 != r13) goto L_0x0039
            r3 = r13
            goto L_0x003a
        L_0x0039:
            r3 = r0
        L_0x003a:
            if (r3 != r2) goto L_0x0047
            int[] r3 = r12.changesCurrentRow
            int r4 = r12.changesCurrentRowLength
            r3[r4] = r1
            int r4 = r4 + r13
            r12.changesCurrentRowLength = r4
            r2 = r2 ^ 1
        L_0x0047:
            int r1 = r1 + 1
            goto L_0x0025
        L_0x004a:
            r2 = r13
            r1 = r0
        L_0x004c:
            int r3 = r12.columns
            if (r1 >= r3) goto L_0x00ee
            r5 = 2
            int[] r6 = new int[r5]
            r6[r0] = r3
            r6[r13] = r3
            r3 = r0
        L_0x0058:
            int r7 = r12.changesCurrentRowLength
            if (r3 >= r7) goto L_0x0074
            int[] r8 = r12.changesCurrentRow
            r9 = r8[r3]
            if (r1 < r9) goto L_0x006a
            if (r1 != 0) goto L_0x0067
            if (r2 == 0) goto L_0x0067
            goto L_0x006a
        L_0x0067:
            int r3 = r3 + 1
            goto L_0x0058
        L_0x006a:
            r6[r0] = r9
            int r3 = r3 + 1
            if (r3 >= r7) goto L_0x0074
            r3 = r8[r3]
            r6[r13] = r3
        L_0x0074:
            int[] r3 = new int[r5]
            int r7 = r12.columns
            r3[r0] = r7
            r3[r13] = r7
            r7 = r2 ^ 1
            r8 = r7
        L_0x007f:
            int r9 = r12.changesReferenceRowLength
            if (r8 >= r9) goto L_0x009b
            int[] r10 = r12.changesReferenceRow
            r11 = r10[r8]
            if (r11 > r1) goto L_0x0091
            if (r1 != 0) goto L_0x008e
            if (r8 != 0) goto L_0x008e
            goto L_0x0091
        L_0x008e:
            int r8 = r8 + 2
            goto L_0x007f
        L_0x0091:
            r3[r0] = r11
            int r8 = r8 + 1
            if (r8 >= r9) goto L_0x009b
            r8 = r10[r8]
            r3[r13] = r8
        L_0x009b:
            r8 = r6[r0]
            r9 = r3[r0]
            int r9 = r8 - r9
            r10 = r3[r13]
            if (r8 <= r10) goto L_0x00ac
            r1 = 4
            r12.Wja3o2vx62(r13, r1)
            r1 = r3[r13]
            goto L_0x004c
        L_0x00ac:
            r8 = 3
            if (r9 > r8) goto L_0x00d9
            r10 = -3
            if (r9 >= r10) goto L_0x00b3
            goto L_0x00d9
        L_0x00b3:
            r1 = 6
            switch(r9) {
                case -3: goto L_0x00d0;
                case -2: goto L_0x00cc;
                case -1: goto L_0x00c8;
                case 0: goto L_0x00c4;
                case 1: goto L_0x00c0;
                case 2: goto L_0x00bc;
                case 3: goto L_0x00b8;
                default: goto L_0x00b7;
            }
        L_0x00b7:
            goto L_0x00d3
        L_0x00b8:
            r12.Wja3o2vx62(r8, r4)
            goto L_0x00d3
        L_0x00bc:
            r12.Wja3o2vx62(r8, r1)
            goto L_0x00d3
        L_0x00c0:
            r12.Wja3o2vx62(r8, r8)
            goto L_0x00d3
        L_0x00c4:
            r12.Wja3o2vx62(r13, r13)
            goto L_0x00d3
        L_0x00c8:
            r12.Wja3o2vx62(r5, r8)
            goto L_0x00d3
        L_0x00cc:
            r12.Wja3o2vx62(r5, r1)
            goto L_0x00d3
        L_0x00d0:
            r12.Wja3o2vx62(r5, r4)
        L_0x00d3:
            r1 = r3[r0]
            int r1 = r1 + r9
            r2 = r7
            goto L_0x004c
        L_0x00d9:
            r12.Wja3o2vx62(r13, r8)
            r3 = r6[r0]
            int r3 = r3 - r1
            r12.eyd3OXAZgV(r3, r2)
            r1 = r6[r13]
            r3 = r6[r0]
            int r1 = r1 - r3
            r12.eyd3OXAZgV(r1, r7)
            r1 = r6[r13]
            goto L_0x004c
        L_0x00ee:
            int r1 = r12.currentRow
            int r2 = r12.rows
            if (r1 != r2) goto L_0x010b
            r1 = 12
            r12.Wja3o2vx62(r13, r1)
            r12.Wja3o2vx62(r13, r1)
            byte r13 = r12.outputBufferBitLength
            if (r13 == 0) goto L_0x0107
            java.io.OutputStream r13 = r12.stream
            byte r1 = r12.outputBuffer
            r13.write(r1)
        L_0x0107:
            r12.outputBuffer = r0
            r12.outputBufferBitLength = r0
        L_0x010b:
            r12.currentBufferLength = r0
        L_0x010d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOO.C7359SJowARcXwM.write(int):void");
    }
}
