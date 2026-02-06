package coil.compose;

import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import coil.request.NullRequestDataException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0ooOO.C3467BsUTWEAMAI;
import oOOO0O0O.o0ooOO.C3473Wja3o2vx62;
import oOOO0O0O.o0ooOO.C3475eyd3OXAZgV;

final class UtilsKt$transformOf$1 extends Lambda implements Function1<C3467BsUTWEAMAI, C3467BsUTWEAMAI> {
    final /* synthetic */ HISPj7KHQ7 $error;
    final /* synthetic */ HISPj7KHQ7 $fallback;
    final /* synthetic */ HISPj7KHQ7 $placeholder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UtilsKt$transformOf$1(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, HISPj7KHQ7 hISPj7KHQ73) {
        super(1);
        this.$placeholder = hISPj7KHQ7;
        this.$fallback = hISPj7KHQ72;
        this.$error = hISPj7KHQ73;
    }

    public final C3467BsUTWEAMAI invoke(C3467BsUTWEAMAI bsUTWEAMAI) {
        if (bsUTWEAMAI instanceof C3475eyd3OXAZgV) {
            HISPj7KHQ7 hISPj7KHQ7 = this.$placeholder;
            C3475eyd3OXAZgV eyd3oxazgv = (C3475eyd3OXAZgV) bsUTWEAMAI;
            if (hISPj7KHQ7 == null) {
                return eyd3oxazgv;
            }
            eyd3oxazgv.getClass();
            return new C3475eyd3OXAZgV(hISPj7KHQ7);
        } else if (!(bsUTWEAMAI instanceof C3473Wja3o2vx62)) {
            return bsUTWEAMAI;
        } else {
            C3473Wja3o2vx62 wja3o2vx62 = (C3473Wja3o2vx62) bsUTWEAMAI;
            if (wja3o2vx62.eyd3OXAZgV().eyd3OXAZgV() instanceof NullRequestDataException) {
                HISPj7KHQ7 hISPj7KHQ72 = this.$fallback;
                if (hISPj7KHQ72 != null) {
                    return C3473Wja3o2vx62.Wja3o2vx62(wja3o2vx62, hISPj7KHQ72);
                }
                return wja3o2vx62;
            }
            HISPj7KHQ7 hISPj7KHQ73 = this.$error;
            return hISPj7KHQ73 != null ? C3473Wja3o2vx62.Wja3o2vx62(wja3o2vx62, hISPj7KHQ73) : wja3o2vx62;
        }
    }
}
