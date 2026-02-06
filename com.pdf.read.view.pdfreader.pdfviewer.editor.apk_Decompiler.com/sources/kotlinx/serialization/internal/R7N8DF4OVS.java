package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo0o0.C8600HISPj7KHQ7;
import oOOO0O0O.oO0ooO0.C8636OyIbF7L6XB;
import oOOO0O0O.oO0ooO0O.C8748eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public abstract class R7N8DF4OVS implements Decoder, C8534HISPj7KHQ7 {
    private boolean flag;
    @NotNull
    private final ArrayList<Object> tagStack = new ArrayList<>();

    public final int BsUTWEAMAI(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "enumDescriptor");
        return OooOoOO(Oooo00o(), serialDescriptor);
    }

    public final float OooO(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOoo0(((C8748eyd3OXAZgV) this).Oooo0oO(serialDescriptor, i));
    }

    public final Object OooO00o(SerialDescriptor serialDescriptor, int i, C8600HISPj7KHQ7 hISPj7KHQ7, Object obj) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "deserializer");
        String Oooo0oO = ((C8748eyd3OXAZgV) this).Oooo0oO(serialDescriptor, i);
        TaggedDecoder$decodeNullableSerializableElement$1 taggedDecoder$decodeNullableSerializableElement$1 = new TaggedDecoder$decodeNullableSerializableElement$1(this, hISPj7KHQ7, obj);
        Oooo0(Oooo0oO);
        Object invoke = taggedDecoder$decodeNullableSerializableElement$1.invoke();
        if (!this.flag) {
            Oooo00o();
        }
        this.flag = false;
        return invoke;
    }

    public final long OooO0O0() {
        return OooOooO(Oooo00o());
    }

    public final String OooO0OO(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return Oooo000(((C8748eyd3OXAZgV) this).Oooo0oO(serialDescriptor, i));
    }

    public final Decoder OooO0o(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOoo(((C8748eyd3OXAZgV) this).Oooo0oO(serialDescriptor, i), serialDescriptor.cWbN6pumKk(i));
    }

    public final short OooO0oO() {
        return OooOooo(Oooo00o());
    }

    public final float OooO0oo() {
        return OooOoo0(Oooo00o());
    }

    public final double OooOO0() {
        return OooOoO(Oooo00o());
    }

    public final boolean OooOO0O() {
        return OooOOO(Oooo00o());
    }

    public final char OooOO0o() {
        return OooOoO0(Oooo00o());
    }

    public abstract boolean OooOOO(Object obj);

    public final Object OooOOO0(SerialDescriptor serialDescriptor, int i, C8600HISPj7KHQ7 hISPj7KHQ7, Object obj) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "deserializer");
        String Oooo0oO = ((C8748eyd3OXAZgV) this).Oooo0oO(serialDescriptor, i);
        TaggedDecoder$decodeSerializableElement$1 taggedDecoder$decodeSerializableElement$1 = new TaggedDecoder$decodeSerializableElement$1(this, hISPj7KHQ7, obj);
        Oooo0(Oooo0oO);
        Object invoke = taggedDecoder$decodeSerializableElement$1.invoke();
        if (!this.flag) {
            Oooo00o();
        }
        this.flag = false;
        return invoke;
    }

    public final String OooOOOO() {
        return Oooo000(Oooo00o());
    }

    public final char OooOOOo(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOoO0(((C8748eyd3OXAZgV) this).Oooo0oO(serialDescriptor, i));
    }

    public final boolean OooOOo(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOOO(((C8748eyd3OXAZgV) this).Oooo0oO(serialDescriptor, i));
    }

    public final byte OooOOo0(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOo(((C8748eyd3OXAZgV) this).Oooo0oO(serialDescriptor, i));
    }

    public abstract byte OooOo(Object obj);

    public final short OooOo0(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOooo(((C8748eyd3OXAZgV) this).Oooo0oO(serialDescriptor, i));
    }

    public final double OooOo0O(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOoO(((C8748eyd3OXAZgV) this).Oooo0oO(serialDescriptor, i));
    }

    public final byte OooOo0o() {
        return OooOo(Oooo00o());
    }

    public abstract double OooOoO(Object obj);

    public abstract char OooOoO0(Object obj);

    public abstract int OooOoOO(Object obj, SerialDescriptor serialDescriptor);

    public abstract Decoder OooOoo(Object obj, SerialDescriptor serialDescriptor);

    public abstract float OooOoo0(Object obj);

    public abstract long OooOooO(Object obj);

    public abstract short OooOooo(Object obj);

    public final void Oooo0(Object obj) {
        this.tagStack.add(obj);
    }

    public abstract String Oooo000(Object obj);

    public final Object Oooo00O() {
        return OooOO0.o0000O(this.tagStack);
    }

    public final Object Oooo00o() {
        ArrayList<Object> arrayList = this.tagStack;
        Object remove = arrayList.remove(OooOO0O.o00Oo0(arrayList));
        this.flag = true;
        return remove;
    }

    public final int OyIbF7L6XB(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8748eyd3OXAZgV eyd3oxazgv = (C8748eyd3OXAZgV) this;
        try {
            return C8636OyIbF7L6XB.DxDJysLV5r(eyd3oxazgv.Oooo0o(eyd3oxazgv.Oooo0oO(serialDescriptor, i)));
        } catch (IllegalArgumentException unused) {
            eyd3oxazgv.Oooo("int");
            throw null;
        }
    }

    public final long R7N8DF4OVS(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOooO(((C8748eyd3OXAZgV) this).Oooo0oO(serialDescriptor, i));
    }

    public final int SJowARcXwM() {
        C8748eyd3OXAZgV eyd3oxazgv = (C8748eyd3OXAZgV) this;
        String str = (String) Oooo00o();
        C8255OooO0o0.OooOOO0(str, "tag");
        try {
            return C8636OyIbF7L6XB.DxDJysLV5r(eyd3oxazgv.Oooo0o(str));
        } catch (IllegalArgumentException unused) {
            eyd3oxazgv.Oooo("int");
            throw null;
        }
    }
}
