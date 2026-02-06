package oOOO0O0O.oO0ooO00;

import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooO0o0  reason: case insensitive filesystem */
public final class C8651OooO0o0 extends C8692OoooOoo {
    @NotNull
    private char[] buffer;
    private int position;

    public C8651OooO0o0(char[] cArr) {
        C8255OooO0o0.OooOOO0(cArr, "bufferWithData");
        this.buffer = cArr;
        this.position = cArr.length;
        Wja3o2vx62(10);
    }

    public final void BsUTWEAMAI(char c) {
        Wja3o2vx62(DxDJysLV5r() + 1);
        char[] cArr = this.buffer;
        int i = this.position;
        this.position = i + 1;
        cArr[i] = c;
    }

    public final int DxDJysLV5r() {
        return this.position;
    }

    public final Object HISPj7KHQ7() {
        char[] copyOf = Arrays.copyOf(this.buffer, this.position);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
        return copyOf;
    }

    public final void Wja3o2vx62(int i) {
        char[] cArr = this.buffer;
        if (cArr.length < i) {
            int length = cArr.length * 2;
            if (i < length) {
                i = length;
            }
            char[] copyOf = Arrays.copyOf(cArr, i);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
            this.buffer = copyOf;
        }
    }
}
