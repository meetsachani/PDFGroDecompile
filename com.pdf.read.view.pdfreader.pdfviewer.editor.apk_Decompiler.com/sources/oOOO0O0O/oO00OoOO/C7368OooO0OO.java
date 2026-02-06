package oOOO0O0O.oO00OoOo;

import com.tom_roush.pdfbox.io.HISPj7KHQ7;
import oOOO0O0O.oO0oOOOo.C8280BsUTWEAMAI;

/* renamed from: oOOO0O0O.oO00OoOo.OooO0OO  reason: case insensitive filesystem */
public final class C7368OooO0OO implements C7369OooO0Oo {
    private final C8280BsUTWEAMAI reader;

    public C7368OooO0OO(HISPj7KHQ7 hISPj7KHQ7) {
        this.reader = hISPj7KHQ7;
    }

    public final byte[] BsUTWEAMAI(int i) {
        return this.reader.BsUTWEAMAI(i);
    }

    public final void OooOO0O(int i, byte[] bArr) {
        this.reader.o00Ooo(i);
    }

    public final boolean R7N8DF4OVS() {
        return this.reader.R7N8DF4OVS();
    }

    public final void close() {
        this.reader.close();
    }

    public final long getPosition() {
        return this.reader.getPosition();
    }

    public final int peek() {
        return this.reader.peek();
    }

    public final int read() {
        return this.reader.read();
    }

    public final void unread(int i) {
        this.reader.o00Ooo(1);
    }

    public final int read(byte[] bArr) {
        return this.reader.read(bArr);
    }

    public final void unread(byte[] bArr) {
        this.reader.o00Ooo(bArr.length);
    }
}
