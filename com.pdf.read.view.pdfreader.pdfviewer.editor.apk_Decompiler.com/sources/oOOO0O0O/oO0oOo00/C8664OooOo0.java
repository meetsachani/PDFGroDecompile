package oOOO0O0O.oO0ooO00;

import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooOo0  reason: case insensitive filesystem */
public final class C8664OooOo0 extends C8692OoooOoo {
    @NotNull
    private float[] buffer;
    private int position;

    public C8664OooOo0(float[] fArr) {
        C8255OooO0o0.OooOOO0(fArr, "bufferWithData");
        this.buffer = fArr;
        this.position = fArr.length;
        Wja3o2vx62(10);
    }

    public final void BsUTWEAMAI(float f) {
        Wja3o2vx62(DxDJysLV5r() + 1);
        float[] fArr = this.buffer;
        int i = this.position;
        this.position = i + 1;
        fArr[i] = f;
    }

    public final int DxDJysLV5r() {
        return this.position;
    }

    public final Object HISPj7KHQ7() {
        float[] copyOf = Arrays.copyOf(this.buffer, this.position);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
        return copyOf;
    }

    public final void Wja3o2vx62(int i) {
        float[] fArr = this.buffer;
        if (fArr.length < i) {
            int length = fArr.length * 2;
            if (i < length) {
                i = length;
            }
            float[] copyOf = Arrays.copyOf(fArr, i);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
            this.buffer = copyOf;
        }
    }
}
