package oOOO0O0O.o00OOOoO;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import oOOO0O0O.oO0ooO0o.C8749DxDJysLV5r;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import oOOO0O0O.oOooo0o.C3500OooOOOO;
import oOOO0O0O.oOooo0o.C3507OooOo0O;

/* renamed from: oOOO0O0O.o00OOOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2325HISPj7KHQ7 extends C6676OooO0o {
    private int elementIndex = -1;
    private final Map<String, List<String>> map = new LinkedHashMap();
    private final KSerializer serializer;
    private final C8752eyd3OXAZgV serializersModule = C8749DxDJysLV5r.HISPj7KHQ7();
    private final Map<String, C3507OooOo0O> typeMap;

    public C2325HISPj7KHQ7(KSerializer kSerializer, LinkedHashMap linkedHashMap) {
        this.serializer = kSerializer;
        this.typeMap = linkedHashMap;
    }

    public final C8752eyd3OXAZgV HISPj7KHQ7() {
        return this.serializersModule;
    }

    public final Encoder OooO0OO(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        if (C8255OooO0o0.OooO0o(serialDescriptor.getKind(), OooO0OO.HISPj7KHQ7) && serialDescriptor.isInline() && serialDescriptor.DxDJysLV5r() == 1) {
            this.elementIndex = 0;
        }
        return this;
    }

    public final void OooO0Oo(KSerializer kSerializer, Object obj) {
        C8255OooO0o0.OooOOO0(kSerializer, "serializer");
        o0000O0O(obj);
    }

    public final void OooO0oo() {
        o0000O0O((Object) null);
    }

    public final void OoooOoO(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        this.elementIndex = i;
    }

    public final void OoooOoo(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "value");
        o0000O0O(obj);
    }

    public final Map o0000O0(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "value");
        super.OooO0Oo(this.serializer, obj);
        return HISPj7KHQ7.OooO0Oo(this.map);
    }

    public final void o0000O0O(Object obj) {
        String BsUTWEAMAI = this.serializer.getDescriptor().BsUTWEAMAI(this.elementIndex);
        C3507OooOo0O oooOo0O = this.typeMap.get(BsUTWEAMAI);
        if (oooOo0O != null) {
            this.map.put(BsUTWEAMAI, oooOo0O instanceof C3500OooOOOO ? ((C3500OooOOOO) oooOo0O).OooO0o0(obj) : C8368OooOo0o.Oooo0o0(oooOo0O.cWbN6pumKk(obj)));
            return;
        }
        throw new IllegalStateException(OooOOO0.OooO00o("Cannot find NavType for argument ", BsUTWEAMAI, ". Please provide NavType through typeMap.").toString());
    }
}
