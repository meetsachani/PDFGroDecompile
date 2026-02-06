package oOOO0O0O.oO0ooO00;

import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.SJowARcXwM  reason: case insensitive filesystem */
public final class C8704SJowARcXwM extends C8692OoooOoo {
    @NotNull
    private byte[] buffer;
    private int position;

    public C8704SJowARcXwM(byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "bufferWithData");
        this.buffer = bArr;
        this.position = bArr.length;
        Wja3o2vx62(10);
    }

    public final void BsUTWEAMAI(byte b2) {
        Wja3o2vx62(DxDJysLV5r() + 1);
        byte[] bArr = this.buffer;
        int i = this.position;
        this.position = i + 1;
        bArr[i] = b2;
    }

    public final int DxDJysLV5r() {
        return this.position;
    }

    public final Object HISPj7KHQ7() {
        byte[] copyOf = Arrays.copyOf(this.buffer, this.position);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
        return copyOf;
    }

    public final void Wja3o2vx62(int i) {
        byte[] bArr = this.buffer;
        if (bArr.length < i) {
            int length = bArr.length * 2;
            if (i < length) {
                i = length;
            }
            byte[] copyOf = Arrays.copyOf(bArr, i);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
            this.buffer = copyOf;
        }
    }
}
