package oOOO0O0O.oO0ooO00;

import java.util.Arrays;
import oOOO0O0O.oO0oO00o.C8200OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.o00oO0o  reason: case insensitive filesystem */
public final class C8709o00oO0o extends C8692OoooOoo {
    @NotNull
    private int[] buffer;
    private int position;

    public C8709o00oO0o(int[] iArr) {
        this.buffer = iArr;
        this.position = iArr.length;
        Wja3o2vx62(10);
    }

    public final void BsUTWEAMAI(int i) {
        Wja3o2vx62(DxDJysLV5r() + 1);
        int[] iArr = this.buffer;
        int i2 = this.position;
        this.position = i2 + 1;
        iArr[i2] = i;
    }

    public final int DxDJysLV5r() {
        return this.position;
    }

    public final Object HISPj7KHQ7() {
        int[] copyOf = Arrays.copyOf(this.buffer, this.position);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
        return new C8200OooO(copyOf);
    }

    public final void Wja3o2vx62(int i) {
        int[] iArr = this.buffer;
        if (iArr.length < i) {
            int length = iArr.length * 2;
            if (i < length) {
                i = length;
            }
            int[] copyOf = Arrays.copyOf(iArr, i);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
            this.buffer = copyOf;
        }
    }
}
