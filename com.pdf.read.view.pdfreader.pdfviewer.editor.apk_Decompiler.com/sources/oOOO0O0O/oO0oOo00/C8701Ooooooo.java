package oOOO0O0O.oO0ooO00;

import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.Ooooooo  reason: case insensitive filesystem */
public final class C8701Ooooooo extends C8692OoooOoo {
    @NotNull
    private short[] buffer;
    private int position;

    public C8701Ooooooo(short[] sArr) {
        C8255OooO0o0.OooOOO0(sArr, "bufferWithData");
        this.buffer = sArr;
        this.position = sArr.length;
        Wja3o2vx62(10);
    }

    public final void BsUTWEAMAI(short s) {
        Wja3o2vx62(DxDJysLV5r() + 1);
        short[] sArr = this.buffer;
        int i = this.position;
        this.position = i + 1;
        sArr[i] = s;
    }

    public final int DxDJysLV5r() {
        return this.position;
    }

    public final Object HISPj7KHQ7() {
        short[] copyOf = Arrays.copyOf(this.buffer, this.position);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
        return copyOf;
    }

    public final void Wja3o2vx62(int i) {
        short[] sArr = this.buffer;
        if (sArr.length < i) {
            int length = sArr.length * 2;
            if (i < length) {
                i = length;
            }
            short[] copyOf = Arrays.copyOf(sArr, i);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
            this.buffer = copyOf;
        }
    }
}
