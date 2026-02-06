package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.o00oO0o.C3005OooO0oO;
import oOOO0O0O.o00oO0o.C3013OooOOOo;

final class Recomposer$performRecompose$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ C3013OooOOOo $composition;
    final /* synthetic */ C0781OooOO0O $modifiedValues;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Recomposer$performRecompose$1$1(C0781OooOO0O oooOO0O, C3013OooOOOo oooOOOo) {
        super(0);
        this.$modifiedValues = oooOO0O;
        this.$composition = oooOOOo;
    }

    public final void invoke() {
        C0781OooOO0O oooOO0O = this.$modifiedValues;
        C3013OooOOOo oooOOOo = this.$composition;
        Object[] objArr = oooOO0O.Wja3o2vx62;
        long[] jArr = oooOO0O.HISPj7KHQ7;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            ((C3005OooO0oO) oooOOOo).OooOo0O(objArr[(i << 3) + i3]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i != length) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }
}
