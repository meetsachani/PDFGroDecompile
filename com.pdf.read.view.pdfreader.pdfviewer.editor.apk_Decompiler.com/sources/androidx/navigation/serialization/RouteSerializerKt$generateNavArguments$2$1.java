package androidx.navigation.serialization;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOooo0o.C3507OooOo0O;
import oOOO0O0O.oOooo0o.C3518cWbN6pumKk;

final class RouteSerializerKt$generateNavArguments$2$1 extends Lambda implements Function1<C3518cWbN6pumKk, Unit> {
    final /* synthetic */ int $index;
    final /* synthetic */ String $name;
    final /* synthetic */ KSerializer $this_generateNavArguments;
    final /* synthetic */ Map<KType, C3507OooOo0O> $typeMap;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RouteSerializerKt$generateNavArguments$2$1(KSerializer kSerializer, int i, Map<KType, ? extends C3507OooOo0O> map, String str) {
        super(1);
        this.$this_generateNavArguments = kSerializer;
        this.$index = i;
        this.$typeMap = map;
        this.$name = str;
    }

    public final void invoke(C3518cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "$this$navArgument");
        throw null;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C2371HISPj7KHQ7.OooOo00(obj);
        invoke((C3518cWbN6pumKk) null);
        return Unit.INSTANCE;
    }
}
