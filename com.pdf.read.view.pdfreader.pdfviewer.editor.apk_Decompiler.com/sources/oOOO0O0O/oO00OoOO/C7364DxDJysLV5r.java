package oOOO0O0O.oO00OoOo;

import java.io.EOFException;
import java.io.PushbackInputStream;
import oOOO0O0O.oOOoOOO0.C9573SJowARcXwM;

/* renamed from: oOOO0O0O.oO00OoOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7364DxDJysLV5r implements C7369OooO0Oo {
    private final PushbackInputStream input;
    private int position = 0;

    public C7364DxDJysLV5r(C9573SJowARcXwM sJowARcXwM) {
        this.input = new PushbackInputStream(sJowARcXwM, 32767);
    }

    public final byte[] BsUTWEAMAI(int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        do {
            int read = this.input.read(bArr, i2, i - i2);
            if (read > 0) {
                this.position += read;
            } else {
                read = -1;
            }
            if (read >= 0) {
                i2 += read;
            } else {
                throw new EOFException();
            }
        } while (i2 < i);
        return bArr;
    }

    public final void OooOO0O(int i, byte[] bArr) {
        this.input.unread(bArr, 0, i);
        this.position -= i;
    }

    public final boolean R7N8DF4OVS() {
        return peek() == -1;
    }

    public final void close() {
        this.input.close();
    }

    public final long getPosition() {
        return (long) this.position;
    }

    public final int peek() {
        int read = this.input.read();
        if (read != -1) {
            this.input.unread(read);
        }
        return read;
    }

    public final int read() {
        int read = this.input.read();
        this.position++;
        return read;
    }

    public final void unread(int i) {
        this.input.unread(i);
        this.position--;
    }

    public final int read(byte[] bArr) {
        int read = this.input.read(bArr);
        if (read <= 0) {
            return -1;
        }
        this.position += read;
        return read;
    }

    public final void unread(byte[] bArr) {
        this.input.unread(bArr);
        this.position -= bArr.length;
    }
}
