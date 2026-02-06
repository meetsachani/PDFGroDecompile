package oOOO0O0O.o0O00O0o;

import androidx.annotation.NonNull;
import java.io.FileOutputStream;
import java.io.OutputStream;
import oOOO0O0O.o0O00OOO.OooO0O0;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;

public final class eyd3OXAZgV extends OutputStream {
    private Wja3o2vx62 arrayPool;
    private byte[] buffer;
    private int index;
    @NonNull
    private final OutputStream out;

    public eyd3OXAZgV(FileOutputStream fileOutputStream, Wja3o2vx62 wja3o2vx62) {
        this.out = fileOutputStream;
        this.arrayPool = wja3o2vx62;
        this.buffer = (byte[]) ((OooO0O0) wja3o2vx62).eyd3OXAZgV(byte[].class, 65536);
    }

    /* JADX INFO: finally extract failed */
    public final void close() {
        try {
            flush();
            this.out.close();
            byte[] bArr = this.buffer;
            if (bArr != null) {
                ((OooO0O0) this.arrayPool).SJowARcXwM(bArr);
                this.buffer = null;
            }
        } catch (Throwable th) {
            this.out.close();
            throw th;
        }
    }

    public final void flush() {
        int i = this.index;
        if (i > 0) {
            this.out.write(this.buffer, 0, i);
            this.index = 0;
        }
        this.out.flush();
    }

    public final void write(int i) {
        byte[] bArr = this.buffer;
        int i2 = this.index;
        int i3 = i2 + 1;
        this.index = i3;
        bArr[i2] = (byte) i;
        if (i3 == bArr.length && i3 > 0) {
            this.out.write(bArr, 0, i3);
            this.index = 0;
        }
    }

    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public final void write(byte[] bArr, int i, int i2) {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.index;
            if (i6 != 0 || i4 < this.buffer.length) {
                int min = Math.min(i4, this.buffer.length - i6);
                System.arraycopy(bArr, i5, this.buffer, this.index, min);
                int i7 = this.index + min;
                this.index = i7;
                i3 += min;
                byte[] bArr2 = this.buffer;
                if (i7 == bArr2.length && i7 > 0) {
                    this.out.write(bArr2, 0, i7);
                    this.index = 0;
                    continue;
                }
            } else {
                this.out.write(bArr, i5, i4);
                return;
            }
        } while (i3 < i2);
    }
}
