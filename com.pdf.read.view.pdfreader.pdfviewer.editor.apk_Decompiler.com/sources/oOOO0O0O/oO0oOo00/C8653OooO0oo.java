package oOOO0O0O.oO0ooO00;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ClassValueCache$get$$inlined$getOrSet$1;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooO0oo  reason: case insensitive filesystem */
public final class C8653OooO0oo implements C8700OoooooO {
    @NotNull
    private final C8654OooOO0 classValue = new C8654OooOO0();
    @NotNull
    private final Function1<KClass<?>, KSerializer> compute;

    public C8653OooO0oo(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "compute");
        this.compute = function1;
    }

    public final KSerializer HISPj7KHQ7(KClass kClass) {
        C8255OooO0o0.OooOOO0(kClass, "key");
        Object OooO = this.classValue.get(OooO0O0.OooOO0o(kClass));
        C8255OooO0o0.OooOO0o(OooO, "get(...)");
        C8684OoooO0 ooooO0 = (C8684OoooO0) OooO;
        Object obj = ooooO0.HISPj7KHQ7.get();
        if (obj == null) {
            obj = ooooO0.HISPj7KHQ7(new ClassValueCache$get$$inlined$getOrSet$1(this, kClass));
        }
        return ((C8647OooO0O0) obj).HISPj7KHQ7;
    }

    public final Function1 Wja3o2vx62() {
        return this.compute;
    }
}
