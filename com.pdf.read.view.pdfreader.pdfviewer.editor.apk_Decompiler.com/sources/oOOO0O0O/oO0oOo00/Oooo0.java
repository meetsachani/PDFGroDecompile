package oOOO0O0O.oO0ooO00;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class Oooo0 extends C8685OoooO00 {
    @NotNull
    private final SerialDescriptor descriptor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Oooo0(KSerializer kSerializer, KSerializer kSerializer2) {
        super(kSerializer, kSerializer2);
        C8255OooO0o0.OooOOO0(kSerializer, "kSerializer");
        C8255OooO0o0.OooOOO0(kSerializer2, "vSerializer");
        SerialDescriptor descriptor2 = kSerializer.getDescriptor();
        SerialDescriptor descriptor3 = kSerializer2.getDescriptor();
        C8255OooO0o0.OooOOO0(descriptor2, "keyDesc");
        C8255OooO0o0.OooOOO0(descriptor3, "valueDesc");
        this.descriptor = new C8674Oooo("kotlin.collections.LinkedHashMap", descriptor2, descriptor3);
    }

    public final int DxDJysLV5r(Object obj) {
        Map map = (Map) obj;
        C8255OooO0o0.OooOOO0(map, "<this>");
        return map.size();
    }

    public final Object HISPj7KHQ7() {
        return new LinkedHashMap();
    }

    public final Object SJowARcXwM(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        C8255OooO0o0.OooOOO0(linkedHashMap, "<this>");
        return linkedHashMap;
    }

    public final int Wja3o2vx62(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        C8255OooO0o0.OooOOO0(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    public final Object cWbN6pumKk(Object obj) {
        C8255OooO0o0.OooOOO0((Object) null, "<this>");
        return new LinkedHashMap((Map) null);
    }

    public final Iterator eyd3OXAZgV(Object obj) {
        Map map = (Map) obj;
        C8255OooO0o0.OooOOO0(map, "<this>");
        return map.entrySet().iterator();
    }

    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
}
