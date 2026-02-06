package kotlinx.serialization.internal;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import oOOO0O0O.oO0ooO00.C8676Oooo00o;
import oOOO0O0O.oO0ooO00.C8682Oooo0oo;
import org.jetbrains.annotations.NotNull;

public final class eyd3OXAZgV extends C8676Oooo00o {
    @NotNull
    private final SerialDescriptor descriptor;

    public eyd3OXAZgV(KSerializer kSerializer, KSerializer kSerializer2) {
        super(kSerializer, kSerializer2);
        this.descriptor = Wja3o2vx62.eyd3OXAZgV("kotlin.collections.Map.Entry", OooO0OO.eyd3OXAZgV, new SerialDescriptor[0], new MapEntrySerializer$descriptor$1(kSerializer, kSerializer2));
    }

    public final Object HISPj7KHQ7(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        C8255OooO0o0.OooOOO0(entry, "<this>");
        return entry.getKey();
    }

    public final Object Wja3o2vx62(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        C8255OooO0o0.OooOOO0(entry, "<this>");
        return entry.getValue();
    }

    public final Object eyd3OXAZgV(Object obj, Object obj2) {
        return new C8682Oooo0oo(obj, obj2);
    }

    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
}
