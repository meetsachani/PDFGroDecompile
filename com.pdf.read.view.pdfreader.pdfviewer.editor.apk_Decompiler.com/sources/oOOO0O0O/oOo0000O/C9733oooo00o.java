package oOOO0O0O.oOo0000O;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oOo0000O.oooo00o  reason: case insensitive filesystem */
public final class C9733oooo00o extends DxDJysLV5r {
    public final int o0000OO;
    public int o0000OO0;
    public final byte[] o0000OOO;
    public int o0000OOo = -1;

    public C9733oooo00o(byte[] bArr, int i, int i2) {
        boolean z = false;
        C5505OooOOO0.Oooo0oO(i >= 0, "offset must be >= 0");
        C5505OooOOO0.Oooo0oO(i2 >= 0, "length must be >= 0");
        int i3 = i2 + i;
        C5505OooOOO0.Oooo0oO(i3 <= bArr.length ? true : z, "offset + length exceeds array boundary");
        this.o0000OOO = bArr;
        this.o0000OO0 = i;
        this.o0000OO = i3;
    }

    public final int OooO0OO() {
        return this.o0000OO - this.o0000OO0;
    }

    public final C9690o000o00O OooOO0(int i) {
        Wja3o2vx62(i);
        int i2 = this.o0000OO0;
        this.o0000OO0 = i2 + i;
        return new C9733oooo00o(this.o0000OOO, i2, i);
    }

    public final void OoooO0O(ByteBuffer byteBuffer) {
        C5505OooOOO0.OoooO0O(byteBuffer, "dest");
        int remaining = byteBuffer.remaining();
        Wja3o2vx62(remaining);
        byteBuffer.put(this.o0000OOO, this.o0000OO0, remaining);
        this.o0000OO0 += remaining;
    }

    public final void o000000o(OutputStream outputStream, int i) {
        Wja3o2vx62(i);
        outputStream.write(this.o0000OOO, this.o0000OO0, i);
        this.o0000OO0 += i;
    }

    public final void o00oO0O(byte[] bArr, int i, int i2) {
        System.arraycopy(this.o0000OOO, this.o0000OO0, bArr, i, i2);
        this.o0000OO0 += i2;
    }

    public final void o0ooOoO() {
        this.o0000OOo = this.o0000OO0;
    }

    public final int readUnsignedByte() {
        Wja3o2vx62(1);
        int i = this.o0000OO0;
        this.o0000OO0 = i + 1;
        return this.o0000OOO[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final void reset() {
        int i = this.o0000OOo;
        if (i != -1) {
            this.o0000OO0 = i;
            return;
        }
        throw new InvalidMarkException();
    }

    public final void skipBytes(int i) {
        Wja3o2vx62(i);
        this.o0000OO0 += i;
    }
}
