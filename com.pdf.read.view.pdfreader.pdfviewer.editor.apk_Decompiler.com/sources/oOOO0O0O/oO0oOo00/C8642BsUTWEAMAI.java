package oOOO0O0O.oO0ooO00;

import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8642BsUTWEAMAI extends C8692OoooOoo {
    @NotNull
    private boolean[] buffer;
    private int position;

    public C8642BsUTWEAMAI(boolean[] zArr) {
        C8255OooO0o0.OooOOO0(zArr, "bufferWithData");
        this.buffer = zArr;
        this.position = zArr.length;
        Wja3o2vx62(10);
    }

    public final void BsUTWEAMAI(boolean z) {
        Wja3o2vx62(DxDJysLV5r() + 1);
        boolean[] zArr = this.buffer;
        int i = this.position;
        this.position = i + 1;
        zArr[i] = z;
    }

    public final int DxDJysLV5r() {
        return this.position;
    }

    public final Object HISPj7KHQ7() {
        boolean[] copyOf = Arrays.copyOf(this.buffer, this.position);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
        return copyOf;
    }

    public final void Wja3o2vx62(int i) {
        boolean[] zArr = this.buffer;
        if (zArr.length < i) {
            int length = zArr.length * 2;
            if (i < length) {
                i = length;
            }
            boolean[] copyOf = Arrays.copyOf(zArr, i);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
            this.buffer = copyOf;
        }
    }
}
