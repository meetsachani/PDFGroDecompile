package androidx.navigation.serialization;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

final class RouteSerializerKt$generateRoutePattern$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ KSerializer $this_generateRoutePattern;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RouteSerializerKt$generateRoutePattern$1(KSerializer kSerializer) {
        super(0);
        this.$this_generateRoutePattern = kSerializer;
    }

    public final void invoke() {
        StringBuilder sb = new StringBuilder("Cannot generate route pattern from polymorphic class ");
        KClass OooOo0O = Wja3o2vx62.OooOo0O(this.$this_generateRoutePattern.getDescriptor());
        throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0oO(sb, OooOo0O != null ? OooOo0O.getSimpleName() : null, ". Routes can only be generated from concrete classes or objects."));
    }
}
