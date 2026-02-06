package kotlinx.serialization;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.reflect.KClass;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import oOOO0O0O.oO0ooO00.C8705Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 extends C8705Wja3o2vx62 {
    /* access modifiers changed from: private */
    @NotNull
    public List<? extends Annotation> _annotations = EmptyList.INSTANCE;
    @NotNull
    private final KClass<Object> baseClass;
    @NotNull
    private final C8218SJowARcXwM descriptor$delegate = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.PUBLICATION, new PolymorphicSerializer$descriptor$2(this));

    public Wja3o2vx62(C8267cWbN6pumKk cwbn6pumkk) {
        this.baseClass = cwbn6pumkk;
    }

    public final KClass HISPj7KHQ7() {
        return this.baseClass;
    }

    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.descriptor$delegate.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.baseClass + ')';
    }
}
