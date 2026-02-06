package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.ExceptionConverter;
import java.io.OutputStream;
import oOOO0O0O.o0ooO0o0.C6785HISPj7KHQ7;
import oOOO0O0O.o0ooO0o0.C6787eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0ooO0OO.Oooo0o  reason: case insensitive filesystem */
public final class C6732Oooo0o extends OutputStream {
    private static final int AES_128 = 4;
    private static final int AES_256 = 5;
    private boolean aes;
    private boolean finished;
    public final C6787eyd3OXAZgV o0000OO;
    public final OutputStream o0000OO0;
    public final C6785HISPj7KHQ7 o0000OOO;
    private byte[] sb = new byte[1];

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0019 A[Catch:{ Exception -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0032 A[Catch:{ Exception -> 0x0030 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C6732Oooo0o(java.io.OutputStream r3, byte[] r4, int r5, int r6) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 1
            byte[] r1 = new byte[r0]
            r2.sb = r1
            r2.o0000OO0 = r3     // Catch:{ Exception -> 0x0030 }
            r3 = 4
            r1 = 0
            if (r6 == r3) goto L_0x0014
            r3 = 5
            if (r6 != r3) goto L_0x0012
            goto L_0x0014
        L_0x0012:
            r3 = r1
            goto L_0x0015
        L_0x0014:
            r3 = r0
        L_0x0015:
            r2.aes = r3     // Catch:{ Exception -> 0x0030 }
            if (r3 == 0) goto L_0x0032
            r3 = 16
            byte[] r3 = oOOO0O0O.o0ooO0o0.C6784DxDJysLV5r.HISPj7KHQ7(r3)     // Catch:{ Exception -> 0x0030 }
            byte[] r6 = new byte[r5]     // Catch:{ Exception -> 0x0030 }
            java.lang.System.arraycopy(r4, r1, r6, r1, r5)     // Catch:{ Exception -> 0x0030 }
            oOOO0O0O.o0ooO0o0.HISPj7KHQ7 r4 = new oOOO0O0O.o0ooO0o0.HISPj7KHQ7     // Catch:{ Exception -> 0x0030 }
            r4.<init>(r0, r6, r3)     // Catch:{ Exception -> 0x0030 }
            r2.o0000OOO = r4     // Catch:{ Exception -> 0x0030 }
            int r4 = r3.length     // Catch:{ Exception -> 0x0030 }
            r2.write(r3, r1, r4)     // Catch:{ Exception -> 0x0030 }
            goto L_0x003c
        L_0x0030:
            r3 = move-exception
            goto L_0x003d
        L_0x0032:
            oOOO0O0O.o0ooO0o0.eyd3OXAZgV r3 = new oOOO0O0O.o0ooO0o0.eyd3OXAZgV     // Catch:{ Exception -> 0x0030 }
            r3.<init>()     // Catch:{ Exception -> 0x0030 }
            r2.o0000OO = r3     // Catch:{ Exception -> 0x0030 }
            r3.Wja3o2vx62(r5, r4)     // Catch:{ Exception -> 0x0030 }
        L_0x003c:
            return
        L_0x003d:
            com.itextpdf.text.ExceptionConverter r4 = new com.itextpdf.text.ExceptionConverter
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6732Oooo0o.<init>(java.io.OutputStream, byte[], int, int):void");
    }

    public final void Wja3o2vx62() {
        if (!this.finished) {
            this.finished = true;
            if (this.aes) {
                try {
                    byte[] HISPj7KHQ7 = this.o0000OOO.HISPj7KHQ7();
                    this.o0000OO0.write(HISPj7KHQ7, 0, HISPj7KHQ7.length);
                } catch (Exception e) {
                    throw new ExceptionConverter(e);
                }
            }
        }
    }

    public final void close() {
        Wja3o2vx62();
        this.o0000OO0.close();
    }

    public final void flush() {
        this.o0000OO0.flush();
    }

    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public final void write(int i) {
        byte[] bArr = this.sb;
        bArr[0] = (byte) i;
        write(bArr, 0, 1);
    }

    public final void write(byte[] bArr, int i, int i2) {
        boolean z = this.aes;
        OutputStream outputStream = this.o0000OO0;
        if (z) {
            byte[] Wja3o2vx62 = this.o0000OOO.Wja3o2vx62(i, i2, bArr);
            if (Wja3o2vx62 != null && Wja3o2vx62.length != 0) {
                outputStream.write(Wja3o2vx62, 0, Wja3o2vx62.length);
                return;
            }
            return;
        }
        int min = Math.min(i2, 4192);
        byte[] bArr2 = new byte[min];
        while (i2 > 0) {
            int min2 = Math.min(i2, min);
            this.o0000OO.HISPj7KHQ7(bArr, i, min2, bArr2);
            outputStream.write(bArr2, 0, min2);
            i2 -= min2;
            i += min2;
        }
    }
}
