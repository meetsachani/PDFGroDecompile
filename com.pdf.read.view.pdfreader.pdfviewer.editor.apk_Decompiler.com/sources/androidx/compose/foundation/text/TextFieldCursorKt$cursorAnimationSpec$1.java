package androidx.compose.foundation.text;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0852OooOOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldCursorKt$cursorAnimationSpec$1 extends Lambda implements Function1<C0852OooOOoo, Unit> {
    public static final TextFieldCursorKt$cursorAnimationSpec$1 INSTANCE = new TextFieldCursorKt$cursorAnimationSpec$1();

    public TextFieldCursorKt$cursorAnimationSpec$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C0852OooOOoo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C0852OooOOoo oooOOoo) {
        C8255OooO0o0.OooOOO0(oooOOoo, "$this$keyframes");
        oooOOoo.BsUTWEAMAI(1000);
        Float valueOf = Float.valueOf(1.0f);
        oooOOoo.HISPj7KHQ7(0, valueOf);
        oooOOoo.HISPj7KHQ7(499, valueOf);
        Float valueOf2 = Float.valueOf(0.0f);
        oooOOoo.HISPj7KHQ7(500, valueOf2);
        oooOOoo.HISPj7KHQ7(DescriptorProtos$Edition.EDITION_PROTO3_VALUE, valueOf2);
    }
}
