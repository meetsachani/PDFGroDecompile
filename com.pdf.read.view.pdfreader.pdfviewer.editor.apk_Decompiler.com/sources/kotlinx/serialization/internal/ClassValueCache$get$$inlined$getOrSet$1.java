package kotlinx.serialization.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.oO0ooO00.C8647OooO0O0;
import oOOO0O0O.oO0ooO00.C8653OooO0oo;

public final class ClassValueCache$get$$inlined$getOrSet$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ KClass $key$inlined;
    final /* synthetic */ C8653OooO0oo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClassValueCache$get$$inlined$getOrSet$1(C8653OooO0oo oooO0oo, KClass kClass) {
        super(0);
        this.this$0 = oooO0oo;
        this.$key$inlined = kClass;
    }

    public final Object invoke() {
        return new C8647OooO0O0((KSerializer) this.this$0.Wja3o2vx62().invoke(this.$key$inlined));
    }
}
