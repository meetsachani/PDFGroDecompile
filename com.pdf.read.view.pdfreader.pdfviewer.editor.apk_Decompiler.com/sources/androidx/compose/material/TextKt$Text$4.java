package androidx.compose.material;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oOo.C1338OooO00o;
import oOOO0O0O.o0000oOo.C1342OooO0o;
import oOOO0O0O.o0000oOo.C1345OooO0oo;
import oOOO0O0O.o000O0o.SJowARcXwM;
import oOOO0O0O.o000O0o.cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TextKt$Text$4 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $color;
    final /* synthetic */ C1338OooO00o $fontFamily;
    final /* synthetic */ long $fontSize;
    final /* synthetic */ C1342OooO0o $fontStyle;
    final /* synthetic */ C1345OooO0oo $fontWeight;
    final /* synthetic */ Map<String, Object> $inlineContent;
    final /* synthetic */ long $letterSpacing;
    final /* synthetic */ long $lineHeight;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<OooOO0O, Unit> $onTextLayout;
    final /* synthetic */ int $overflow;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ OooOOO $style;
    final /* synthetic */ DxDJysLV5r $text;
    final /* synthetic */ cWbN6pumKk $textAlign;
    final /* synthetic */ SJowARcXwM $textDecoration;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextKt$Text$4(DxDJysLV5r dxDJysLV5r, OooO0O0 oooO0O0, long j, long j2, C1342OooO0o oooO0o, C1345OooO0oo oooO0oo, C1338OooO00o oooO00o, long j3, SJowARcXwM sJowARcXwM, cWbN6pumKk cwbn6pumkk, long j4, int i, boolean z, int i2, Map<String, Object> map, Function1<? super OooOO0O, Unit> function1, OooOOO oooOOO, int i3, int i4, int i5) {
        super(2);
        this.$text = dxDJysLV5r;
        this.$modifier = oooO0O0;
        this.$color = j;
        this.$fontSize = j2;
        this.$fontStyle = oooO0o;
        this.$fontWeight = oooO0oo;
        this.$fontFamily = oooO00o;
        this.$letterSpacing = j3;
        this.$textDecoration = sJowARcXwM;
        this.$textAlign = cwbn6pumkk;
        this.$lineHeight = j4;
        this.$overflow = i;
        this.$softWrap = z;
        this.$maxLines = i2;
        this.$inlineContent = map;
        this.$onTextLayout = function1;
        this.$style = oooOOO;
        this.$$changed = i3;
        this.$$changed1 = i4;
        this.$$default = i5;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C3061cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        DxDJysLV5r dxDJysLV5r = this.$text;
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        C0341Ooooo00.Wja3o2vx62(dxDJysLV5r2, this.$modifier, this.$color, this.$fontSize, this.$fontStyle, this.$fontWeight, this.$fontFamily, this.$letterSpacing, this.$textDecoration, this.$textAlign, this.$lineHeight, this.$overflow, this.$softWrap, this.$maxLines, this.$inlineContent, this.$onTextLayout, this.$style, cwbn6pumkk2, this.$$changed | 1, this.$$changed1, this.$$default);
    }
}
