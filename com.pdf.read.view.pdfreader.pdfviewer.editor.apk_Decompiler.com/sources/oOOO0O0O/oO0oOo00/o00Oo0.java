package oOOO0O0O.oO0ooO00;

import java.util.ArrayList;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.internal.HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO0.C8628OooO0o0;
import oOOO0O0O.oO0ooO0.C8636OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public abstract class o00Oo0 implements Encoder, C8535Wja3o2vx62 {
    @NotNull
    private final ArrayList<Object> tagStack = new ArrayList<>();

    public final Encoder BsUTWEAMAI(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOoO(OooOooO(serialDescriptor, i), serialDescriptor.cWbN6pumKk(i));
    }

    public final void OooO(SerialDescriptor serialDescriptor, int i, byte b2) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        ((HISPj7KHQ7) this).Oooo0O0(OooOooO(serialDescriptor, i), C8636OyIbF7L6XB.HISPj7KHQ7(Byte.valueOf(b2)));
    }

    public final C8535Wja3o2vx62 OooO00o(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return ((HISPj7KHQ7) this).Wja3o2vx62(serialDescriptor);
    }

    public final void OooO0O0(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "enumDescriptor");
        String str = (String) OooOooo();
        C8255OooO0o0.OooOOO0(str, "tag");
        ((HISPj7KHQ7) this).Oooo0O0(str, C8636OyIbF7L6XB.Wja3o2vx62(serialDescriptor.BsUTWEAMAI(i)));
    }

    public abstract void OooO0Oo(KSerializer kSerializer, Object obj);

    public final void OooO0o0(long j) {
        String str = (String) OooOooo();
        C8255OooO0o0.OooOOO0(str, "tag");
        ((HISPj7KHQ7) this).Oooo0O0(str, C8636OyIbF7L6XB.HISPj7KHQ7(Long.valueOf(j)));
    }

    public final void OooO0oO(SerialDescriptor serialDescriptor, int i, char c) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        ((HISPj7KHQ7) this).Oooo0O0(OooOooO(serialDescriptor, i), C8636OyIbF7L6XB.Wja3o2vx62(String.valueOf(c)));
    }

    public final void OooOO0(short s) {
        String str = (String) OooOooo();
        C8255OooO0o0.OooOOO0(str, "tag");
        ((HISPj7KHQ7) this).Oooo0O0(str, C8636OyIbF7L6XB.HISPj7KHQ7(Short.valueOf(s)));
    }

    public final void OooOO0O(boolean z) {
        String str = (String) OooOooo();
        C8255OooO0o0.OooOOO0(str, "tag");
        Boolean valueOf = Boolean.valueOf(z);
        int i = C8636OyIbF7L6XB.HISPj7KHQ7;
        ((HISPj7KHQ7) this).Oooo0O0(str, new C8628OooO0o0(valueOf, false, (SerialDescriptor) null));
    }

    public final void OooOO0o(SerialDescriptor serialDescriptor, int i, float f) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        OooOoO0(OooOooO(serialDescriptor, i), f);
    }

    public final void OooOOO(float f) {
        OooOoO0(OooOooo(), f);
    }

    public final void OooOOO0(int i, int i2, SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        ((HISPj7KHQ7) this).Oooo0O0(OooOooO(serialDescriptor, i), C8636OyIbF7L6XB.HISPj7KHQ7(Integer.valueOf(i2)));
    }

    public final void OooOOOO(char c) {
        String str = (String) OooOooo();
        C8255OooO0o0.OooOOO0(str, "tag");
        ((HISPj7KHQ7) this).Oooo0O0(str, C8636OyIbF7L6XB.Wja3o2vx62(String.valueOf(c)));
    }

    public final void OooOOOo(SerialDescriptor serialDescriptor, int i, boolean z) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        String OooOooO = OooOooO(serialDescriptor, i);
        Boolean valueOf = Boolean.valueOf(z);
        int i2 = C8636OyIbF7L6XB.HISPj7KHQ7;
        ((HISPj7KHQ7) this).Oooo0O0(OooOooO, new C8628OooO0o0(valueOf, false, (SerialDescriptor) null));
    }

    public final void OooOOo0(SerialDescriptor serialDescriptor, int i, String str) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(str, "value");
        ((HISPj7KHQ7) this).Oooo0O0(OooOooO(serialDescriptor, i), C8636OyIbF7L6XB.Wja3o2vx62(str));
    }

    public final void OooOOoo(int i) {
        String str = (String) OooOooo();
        C8255OooO0o0.OooOOO0(str, "tag");
        ((HISPj7KHQ7) this).Oooo0O0(str, C8636OyIbF7L6XB.HISPj7KHQ7(Integer.valueOf(i)));
    }

    public abstract void OooOo(Object obj, double d);

    public final void OooOo0(SerialDescriptor serialDescriptor, int i, double d) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        OooOo(OooOooO(serialDescriptor, i), d);
    }

    public final void OooOo00(SerialDescriptor serialDescriptor, int i, short s) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        ((HISPj7KHQ7) this).Oooo0O0(OooOooO(serialDescriptor, i), C8636OyIbF7L6XB.HISPj7KHQ7(Short.valueOf(s)));
    }

    public final void OooOo0O(SerialDescriptor serialDescriptor, int i, long j) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        ((HISPj7KHQ7) this).Oooo0O0(OooOooO(serialDescriptor, i), C8636OyIbF7L6XB.HISPj7KHQ7(Long.valueOf(j)));
    }

    public final void OooOo0o(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        String str2 = (String) OooOooo();
        C8255OooO0o0.OooOOO0(str2, "tag");
        ((HISPj7KHQ7) this).Oooo0O0(str2, C8636OyIbF7L6XB.Wja3o2vx62(str));
    }

    public abstract Encoder OooOoO(Object obj, SerialDescriptor serialDescriptor);

    public abstract void OooOoO0(Object obj, float f);

    public abstract void OooOoOO(SerialDescriptor serialDescriptor);

    public final Object OooOoo() {
        return OooOO0.o0000O(this.tagStack);
    }

    public final Object OooOoo0() {
        return OooOO0.o000OO(this.tagStack);
    }

    public abstract String OooOooO(SerialDescriptor serialDescriptor, int i);

    public final Object OooOooo() {
        if (!this.tagStack.isEmpty()) {
            ArrayList<Object> arrayList = this.tagStack;
            return arrayList.remove(OooOO0O.o00Oo0(arrayList));
        }
        throw new SerializationException("No tag in stack for requested element");
    }

    public final void Oooo000(Object obj) {
        this.tagStack.add(obj);
    }

    public void OyIbF7L6XB(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(kSerializer, "serializer");
        Oooo000(OooOooO(serialDescriptor, i));
        C8252OooO0OO.OooO(this, kSerializer, obj);
    }

    public final void R7N8DF4OVS(double d) {
        OooOo(OooOooo(), d);
    }

    public final void SJowARcXwM(byte b2) {
        String str = (String) OooOooo();
        C8255OooO0o0.OooOOO0(str, "tag");
        ((HISPj7KHQ7) this).Oooo0O0(str, C8636OyIbF7L6XB.HISPj7KHQ7(Byte.valueOf(b2)));
    }

    public final void cWbN6pumKk(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(kSerializer, "serializer");
        Oooo000(OooOooO(serialDescriptor, i));
        OooO0Oo(kSerializer, obj);
    }

    public final void eyd3OXAZgV(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        if (!this.tagStack.isEmpty()) {
            OooOooo();
        }
        OooOoOO(serialDescriptor);
    }
}
