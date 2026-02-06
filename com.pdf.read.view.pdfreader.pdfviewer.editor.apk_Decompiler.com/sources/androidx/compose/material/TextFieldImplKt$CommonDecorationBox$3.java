package androidx.compose.material;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.internal.HISPj7KHQ7;
import androidx.compose.ui.semantics.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00Ooo.C2564OooOo0O;
import oOOO0O0O.o00Ooo.C2597OooooOO;
import oOOO0O0O.o00Ooo.C2610o00O0O;
import oOOO0O0O.o00Ooo.C2611o00Oo0;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class TextFieldImplKt$CommonDecorationBox$3 extends Lambda implements Function6<Float, OooOO0O, OooOO0O, Float, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $border;
    final /* synthetic */ C2610o00O0O $colors;
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $innerTextField;
    final /* synthetic */ C0932OooO0O0 $interactionSource;
    final /* synthetic */ boolean $isError;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $label;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $leadingIcon;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $placeholder;
    final /* synthetic */ boolean $shouldOverrideTextStyleColor;
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $trailingIcon;
    final /* synthetic */ String $transformedText;
    final /* synthetic */ TextFieldType $type;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldImplKt$CommonDecorationBox$3(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, String str, boolean z, int i, C2610o00O0O o00o0o, boolean z2, C0932OooO0O0 oooO0O0, int i2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function24, TextFieldType textFieldType, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function25, boolean z3, C0971OooOoO oooOoO, boolean z4, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function26) {
        super(6);
        this.$label = function2;
        this.$placeholder = function22;
        this.$transformedText = str;
        this.$isError = z;
        this.$$dirty1 = i;
        this.$colors = o00o0o;
        this.$enabled = z2;
        this.$interactionSource = oooO0O0;
        this.$$dirty = i2;
        this.$leadingIcon = function23;
        this.$trailingIcon = function24;
        this.$type = textFieldType;
        this.$innerTextField = function25;
        this.$singleLine = z3;
        this.$contentPadding = oooOoO;
        this.$shouldOverrideTextStyleColor = z4;
        this.$border = function26;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        m182invokeRIQooxk(((Number) obj).floatValue(), ((OooOO0O) obj2).OooO0oo(), ((OooOO0O) obj3).OooO0oo(), ((Number) obj4).floatValue(), (C3061cWbN6pumKk) obj5, ((Number) obj6).intValue());
        return Unit.INSTANCE;
    }

    /* renamed from: invoke-RIQooxk  reason: not valid java name */
    public final void m182invokeRIQooxk(float f, long j, long j2, float f2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        HISPj7KHQ7 hISPj7KHQ7;
        float f3 = f;
        C3061cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        int i3 = i;
        if ((i3 & 14) == 0) {
            i2 = (((DxDJysLV5r) cwbn6pumkk2).OooO0Oo(f3) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i3 & 112) == 0) {
            i2 |= ((DxDJysLV5r) cwbn6pumkk2).OooO0o(j) ? 32 : 16;
        } else {
            long j3 = j;
        }
        if ((i3 & 896) == 0) {
            i2 |= ((DxDJysLV5r) cwbn6pumkk2).OooO0o(j2) ? 256 : 128;
        } else {
            long j4 = j2;
        }
        if ((i3 & 7168) == 0) {
            i2 |= ((DxDJysLV5r) cwbn6pumkk2).OooO0Oo(f2) ? 2048 : 1024;
        } else {
            float f4 = f2;
        }
        int i4 = i2;
        if ((46811 & i4) == 9362) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk2;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$label;
        if (function2 != null) {
            TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1 textFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1 = r1;
            TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1 textFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$12 = new TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1(f, j2, function2, i4, this.$shouldOverrideTextStyleColor, j);
            hISPj7KHQ7 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk2, 362863774, textFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1);
        } else {
            hISPj7KHQ7 = null;
        }
        HISPj7KHQ7 Wja3o2vx62 = (this.$placeholder == null || this.$transformedText.length() != 0) ? null : oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk2, 1120552650, new TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1(f2, this.$colors, this.$enabled, this.$$dirty, this.$$dirty1, this.$placeholder));
        String OooOo0O = C9591OooOO0o.OooOo0O(cwbn6pumkk2, C2597OooooOO.DefaultErrorMessage);
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        Boolean valueOf = Boolean.valueOf(this.$isError);
        boolean z = this.$isError;
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk2;
        dxDJysLV5r2.o0ooOO0(511388516);
        boolean OooO0oO = dxDJysLV5r2.OooO0oO(valueOf) | dxDJysLV5r2.OooO0oO(OooOo0O);
        Object OooooOo = dxDJysLV5r2.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new TextFieldImplKt$CommonDecorationBox$3$decorationBoxModifier$1$1(z, OooOo0O);
            dxDJysLV5r2.o000000(OooooOo);
        }
        dxDJysLV5r2.OooOo(false);
        OooO0O0 Wja3o2vx622 = eyd3OXAZgV.Wja3o2vx62(oyIbF7L6XB, false, (Function1) OooooOo);
        dxDJysLV5r2.o0ooOO0(-1083197798);
        long OooO0oo = ((OooOO0O) ((C2564OooOo0O) this.$colors).BsUTWEAMAI(this.$enabled, this.$isError, dxDJysLV5r2).getValue()).OooO0oo();
        dxDJysLV5r2.OooOo(false);
        Function2<C3061cWbN6pumKk, Integer, Unit> function22 = this.$leadingIcon;
        HISPj7KHQ7 Wja3o2vx623 = function22 != null ? oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r2, 1505327088, new TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1(OooO0oo, function22)) : null;
        dxDJysLV5r2.o0ooOO0(-1083197355);
        long OooO0oo2 = ((OooOO0O) ((C2564OooOo0O) this.$colors).SJowARcXwM(this.$enabled, this.$isError, dxDJysLV5r2).getValue()).OooO0oo();
        dxDJysLV5r2.OooOo(false);
        Function2<C3061cWbN6pumKk, Integer, Unit> function23 = this.$trailingIcon;
        HISPj7KHQ7 Wja3o2vx624 = function23 != null ? oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r2, -1894727196, new TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1(OooO0oo2, function23)) : null;
        int i5 = C2611o00Oo0.HISPj7KHQ7[this.$type.ordinal()];
        if (i5 == 1) {
            dxDJysLV5r2.o0ooOO0(-1083197019);
            Function2<C3061cWbN6pumKk, Integer, Unit> function24 = this.$innerTextField;
            boolean z2 = this.$singleLine;
            C0971OooOoO oooOoO = this.$contentPadding;
            int i6 = this.$$dirty;
            C0337OoooOOo.HISPj7KHQ7(Wja3o2vx622, function24, hISPj7KHQ7, Wja3o2vx62, Wja3o2vx623, Wja3o2vx624, z2, f, oooOoO, dxDJysLV5r2, ((i6 >> 6) & 3670016) | ((i6 >> 3) & 112) | ((i4 << 21) & 29360128) | ((this.$$dirty1 << 18) & 234881024));
            dxDJysLV5r2.OooOo(false);
            Unit unit = Unit.INSTANCE;
        } else if (i5 != 2) {
            dxDJysLV5r2.o0ooOO0(-1083194976);
            dxDJysLV5r2.OooOo(false);
            Unit unit2 = Unit.INSTANCE;
        } else {
            Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r2, -1083196463, -492369756);
            if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                cWbN6pumKk = BsUTWEAMAI.cWbN6pumKk(new R7N8DF4OVS(R7N8DF4OVS.Zero), C3031Oooo00o.o0000Oo);
                dxDJysLV5r2.o000000(cWbN6pumKk);
            }
            dxDJysLV5r2.OooOo(false);
            C3036Oooo0oO oooo0oO = (C3036Oooo0oO) cWbN6pumKk;
            HISPj7KHQ7 Wja3o2vx625 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r2, 139886979, new TextFieldImplKt$CommonDecorationBox$3$drawBorder$1(oooo0oO, this.$contentPadding, this.$border, this.$$dirty1));
            Function2<C3061cWbN6pumKk, Integer, Unit> function25 = this.$innerTextField;
            boolean z3 = this.$singleLine;
            Float valueOf2 = Float.valueOf(f);
            dxDJysLV5r2.o0ooOO0(511388516);
            boolean OooO0oO2 = dxDJysLV5r2.OooO0oO(valueOf2) | dxDJysLV5r2.OooO0oO(oooo0oO);
            Object OooooOo2 = dxDJysLV5r2.OooooOo();
            if (OooO0oO2 || OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo2 = new TextFieldImplKt$CommonDecorationBox$3$1$1(f3, oooo0oO);
                dxDJysLV5r2.o000000(OooooOo2);
            }
            dxDJysLV5r2.OooOo(false);
            C0971OooOoO oooOoO2 = this.$contentPadding;
            int i7 = this.$$dirty;
            C0317OooOoOO.eyd3OXAZgV(Wja3o2vx622, function25, Wja3o2vx62, hISPj7KHQ7, Wja3o2vx623, Wja3o2vx624, z3, f, (Function1) OooooOo2, Wja3o2vx625, oooOoO2, dxDJysLV5r2, ((i4 << 21) & 29360128) | ((i7 >> 3) & 112) | 805306368 | ((i7 >> 6) & 3670016), (this.$$dirty1 >> 6) & 14);
            dxDJysLV5r2.OooOo(false);
            Unit unit3 = Unit.INSTANCE;
        }
    }
}
