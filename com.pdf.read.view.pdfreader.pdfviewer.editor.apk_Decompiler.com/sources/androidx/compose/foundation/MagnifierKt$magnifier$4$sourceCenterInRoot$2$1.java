package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;

public final class MagnifierKt$magnifier$4$sourceCenterInRoot$2$1 extends Lambda implements Function0<eyd3OXAZgV> {
    final /* synthetic */ C3036Oooo0oO $anchorPositionInRoot$delegate;
    final /* synthetic */ C1491Wja3o2vx62 $density;
    final /* synthetic */ o00000O $updatedSourceCenter$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MagnifierKt$magnifier$4$sourceCenterInRoot$2$1(C1491Wja3o2vx62 wja3o2vx62, o00000O o00000o, C3036Oooo0oO oooo0oO) {
        super(0);
        this.$density = wja3o2vx62;
        this.$updatedSourceCenter$delegate = o00000o;
        this.$anchorPositionInRoot$delegate = oooo0oO;
    }

    public /* synthetic */ Object invoke() {
        return new eyd3OXAZgV(m77invokeF1C5BW0());
    }

    /* renamed from: invoke-F1C5BW0  reason: not valid java name */
    public final long m77invokeF1C5BW0() {
        long OooO0OO = ((eyd3OXAZgV) MagnifierKt$magnifier$4.m71invoke$lambda3(this.$updatedSourceCenter$delegate).invoke(this.$density)).OooO0OO();
        if (Wja3o2vx62.Oooo0OO(MagnifierKt$magnifier$4.m68invoke$lambda1(this.$anchorPositionInRoot$delegate)) && Wja3o2vx62.Oooo0OO(OooO0OO)) {
            return eyd3OXAZgV.OyIbF7L6XB(MagnifierKt$magnifier$4.m68invoke$lambda1(this.$anchorPositionInRoot$delegate), OooO0OO);
        }
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return eyd3OXAZgV.Unspecified;
    }
}
