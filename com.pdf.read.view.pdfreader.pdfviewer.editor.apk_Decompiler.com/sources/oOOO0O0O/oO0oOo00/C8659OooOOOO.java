package oOOO0O0O.oO0ooO00;

import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooOOOO  reason: case insensitive filesystem */
public final class C8659OooOOOO extends C8692OoooOoo {
    @NotNull
    private double[] buffer;
    private int position;

    public C8659OooOOOO(double[] dArr) {
        C8255OooO0o0.OooOOO0(dArr, "bufferWithData");
        this.buffer = dArr;
        this.position = dArr.length;
        Wja3o2vx62(10);
    }

    public final void BsUTWEAMAI(double d) {
        Wja3o2vx62(DxDJysLV5r() + 1);
        double[] dArr = this.buffer;
        int i = this.position;
        this.position = i + 1;
        dArr[i] = d;
    }

    public final int DxDJysLV5r() {
        return this.position;
    }

    public final Object HISPj7KHQ7() {
        double[] copyOf = Arrays.copyOf(this.buffer, this.position);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
        return copyOf;
    }

    public final void Wja3o2vx62(int i) {
        double[] dArr = this.buffer;
        if (dArr.length < i) {
            int length = dArr.length * 2;
            if (i < length) {
                i = length;
            }
            double[] copyOf = Arrays.copyOf(dArr, i);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
            this.buffer = copyOf;
        }
    }
}
