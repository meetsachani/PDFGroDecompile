package androidx.compose.foundation;

import androidx.compose.ui.semantics.Wja3o2vx62;
import androidx.compose.ui.semantics.cWbN6pumKk;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import oOOO0O0O.o0000o0.C1292BsUTWEAMAI;
import oOOO0O0O.o0000o0.C1294HISPj7KHQ7;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ClickableKt$genericClickableWithoutGesture$clickSemantics$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ String $onClickLabel;
    final /* synthetic */ Function0<Unit> $onLongClick;
    final /* synthetic */ String $onLongClickLabel;
    final /* synthetic */ C1292BsUTWEAMAI $role;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableKt$genericClickableWithoutGesture$clickSemantics$1(C1292BsUTWEAMAI bsUTWEAMAI, String str, Function0<Unit> function0, String str2, boolean z, Function0<Unit> function02) {
        super(1);
        this.$role = bsUTWEAMAI;
        this.$onClickLabel = str;
        this.$onLongClick = function0;
        this.$onLongClickLabel = str2;
        this.$enabled = z;
        this.$onClick = function02;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        C1292BsUTWEAMAI bsUTWEAMAI = this.$role;
        if (bsUTWEAMAI != null) {
            OooO0OO.OooO(oooO0Oo, bsUTWEAMAI.SJowARcXwM());
        }
        String str = this.$onClickLabel;
        final Function0<Unit> function0 = this.$onClick;
        AnonymousClass1 r1 = new Function0<Boolean>() {
            public final Boolean invoke() {
                function0.invoke();
                return Boolean.TRUE;
            }
        };
        KProperty[] kPropertyArr = OooO0OO.HISPj7KHQ7;
        cWbN6pumKk SJowARcXwM = Wja3o2vx62.SJowARcXwM();
        C1294HISPj7KHQ7 hISPj7KHQ7 = new C1294HISPj7KHQ7(str, r1);
        oOOO0O0O.o0000o0.cWbN6pumKk cwbn6pumkk = (oOOO0O0O.o0000o0.cWbN6pumKk) oooO0Oo;
        cwbn6pumkk.OooO0Oo(SJowARcXwM, hISPj7KHQ7);
        final Function0<Unit> function02 = this.$onLongClick;
        if (function02 != null) {
            cwbn6pumkk.OooO0Oo(Wja3o2vx62.OyIbF7L6XB(), new C1294HISPj7KHQ7(this.$onLongClickLabel, new Function0<Boolean>() {
                public final Boolean invoke() {
                    function02.invoke();
                    return Boolean.TRUE;
                }
            }));
        }
        if (!this.$enabled) {
            OooO0OO.Wja3o2vx62(oooO0Oo);
        }
    }
}
