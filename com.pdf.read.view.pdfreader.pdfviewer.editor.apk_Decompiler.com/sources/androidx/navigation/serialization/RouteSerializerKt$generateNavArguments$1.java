package androidx.navigation.serialization;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;

final class RouteSerializerKt$generateNavArguments$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ KSerializer $this_generateNavArguments;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RouteSerializerKt$generateNavArguments$1(KSerializer kSerializer) {
        super(0);
        this.$this_generateNavArguments = kSerializer;
    }

    public final void invoke() {
        throw new IllegalArgumentException("Cannot generate NavArguments for polymorphic serializer " + this.$this_generateNavArguments + ". Arguments can only be generated from concrete classes or objects.");
    }
}
