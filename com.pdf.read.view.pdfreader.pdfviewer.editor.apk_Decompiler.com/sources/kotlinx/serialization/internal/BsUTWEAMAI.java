package kotlinx.serialization.internal;

import kotlin.Pair;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO00.C8676Oooo00o;
import org.jetbrains.annotations.NotNull;

public final class BsUTWEAMAI extends C8676Oooo00o {
    @NotNull
    private final SerialDescriptor descriptor;

    public BsUTWEAMAI(KSerializer kSerializer, KSerializer kSerializer2) {
        super(kSerializer, kSerializer2);
        this.descriptor = Wja3o2vx62.Wja3o2vx62("kotlin.Pair", new SerialDescriptor[0], new PairSerializer$descriptor$1(kSerializer, kSerializer2));
    }

    public final Object HISPj7KHQ7(Object obj) {
        Pair pair = (Pair) obj;
        C8255OooO0o0.OooOOO0(pair, "<this>");
        return pair.getFirst();
    }

    public final Object Wja3o2vx62(Object obj) {
        Pair pair = (Pair) obj;
        C8255OooO0o0.OooOOO0(pair, "<this>");
        return pair.getSecond();
    }

    public final Object eyd3OXAZgV(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
}
