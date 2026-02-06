package oOOO0O0O.oO0ooO00;

import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.Oooo0o0  reason: case insensitive filesystem */
public final class C8680Oooo0o0 extends C8692OoooOoo {
    @NotNull
    private long[] buffer;
    private int position;

    public C8680Oooo0o0(long[] jArr) {
        C8255OooO0o0.OooOOO0(jArr, "bufferWithData");
        this.buffer = jArr;
        this.position = jArr.length;
        Wja3o2vx62(10);
    }

    public final void BsUTWEAMAI(long j) {
        Wja3o2vx62(DxDJysLV5r() + 1);
        long[] jArr = this.buffer;
        int i = this.position;
        this.position = i + 1;
        jArr[i] = j;
    }

    public final int DxDJysLV5r() {
        return this.position;
    }

    public final Object HISPj7KHQ7() {
        long[] copyOf = Arrays.copyOf(this.buffer, this.position);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
        return copyOf;
    }

    public final void Wja3o2vx62(int i) {
        long[] jArr = this.buffer;
        if (jArr.length < i) {
            int length = jArr.length * 2;
            if (i < length) {
                i = length;
            }
            long[] copyOf = Arrays.copyOf(jArr, i);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
            this.buffer = copyOf;
        }
    }
}
