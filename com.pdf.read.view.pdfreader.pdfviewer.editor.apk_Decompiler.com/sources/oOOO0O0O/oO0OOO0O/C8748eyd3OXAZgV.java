package oOOO0O0O.oO0ooO0O;

import com.itextpdf.text.pdf.PdfBoolean;
import java.util.NoSuchElementException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.R7N8DF4OVS;
import kotlinx.serialization.json.BsUTWEAMAI;
import kotlinx.serialization.json.HISPj7KHQ7;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.Wja3o2vx62;
import kotlinx.serialization.json.internal.JsonDecodingException;
import kotlinx.serialization.json.internal.eyd3OXAZgV;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo0o0.C8600HISPj7KHQ7;
import oOOO0O0O.oO0oo0oo.C8604DxDJysLV5r;
import oOOO0O0O.oO0oo0oo.C8606OooO00o;
import oOOO0O0O.oO0oo0oo.C8607OooO0O0;
import oOOO0O0O.oO0oo0oo.C8610R7N8DF4OVS;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import oOOO0O0O.oO0ooO0.C8628OooO0o0;
import oOOO0O0O.oO0ooO0.C8636OyIbF7L6XB;
import oOOO0O0O.oO0ooO0.C8638SJowARcXwM;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oO0ooO0.C8640cWbN6pumKk;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C8748eyd3OXAZgV extends R7N8DF4OVS implements C8638SJowARcXwM {
    public final C8640cWbN6pumKk HISPj7KHQ7;
    @NotNull
    private final C8639Wja3o2vx62 json;
    @NotNull
    private final Wja3o2vx62 value;

    public C8748eyd3OXAZgV(C8639Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622) {
        this.json = wja3o2vx62;
        this.value = wja3o2vx622;
        this.HISPj7KHQ7 = wja3o2vx62.eyd3OXAZgV();
    }

    public final C8639Wja3o2vx62 DxDJysLV5r() {
        return this.json;
    }

    public final C8752eyd3OXAZgV HISPj7KHQ7() {
        return this.json.DxDJysLV5r();
    }

    public final Decoder OooO0o0(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return Oooo00O() != null ? OooOoo(Oooo00o(), serialDescriptor) : new C8726OooOO0(this.json, Oooo0oo()).OooO0o0(serialDescriptor);
    }

    public final boolean OooOOO(Object obj) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        BsUTWEAMAI Oooo0o = Oooo0o(str);
        try {
            int i = C8636OyIbF7L6XB.HISPj7KHQ7;
            String HISPj7KHQ72 = Oooo0o.HISPj7KHQ7();
            int i2 = C8742OooOoo0.HISPj7KHQ7;
            C8255OooO0o0.OooOOO0(HISPj7KHQ72, "<this>");
            Boolean bool = HISPj7KHQ72.equalsIgnoreCase("true") ? Boolean.TRUE : HISPj7KHQ72.equalsIgnoreCase(PdfBoolean.FALSE) ? Boolean.FALSE : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            Oooo("boolean");
            throw null;
        } catch (IllegalArgumentException unused) {
            Oooo("boolean");
            throw null;
        }
    }

    public final Object OooOOoo(C8600HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "deserializer");
        return DxDJysLV5r.OooO0OO(this, hISPj7KHQ7);
    }

    public final byte OooOo(Object obj) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        try {
            int DxDJysLV5r = C8636OyIbF7L6XB.DxDJysLV5r(Oooo0o(str));
            Byte valueOf = (-128 > DxDJysLV5r || DxDJysLV5r > 127) ? null : Byte.valueOf((byte) DxDJysLV5r);
            if (valueOf != null) {
                return valueOf.byteValue();
            }
            Oooo("byte");
            throw null;
        } catch (IllegalArgumentException unused) {
            Oooo("byte");
            throw null;
        }
    }

    public boolean OooOo00() {
        return !(Oooo0OO() instanceof JsonNull);
    }

    public final double OooOoO(Object obj) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        BsUTWEAMAI Oooo0o = Oooo0o(str);
        try {
            int i = C8636OyIbF7L6XB.HISPj7KHQ7;
            double parseDouble = Double.parseDouble(Oooo0o.HISPj7KHQ7());
            if (this.json.eyd3OXAZgV().HISPj7KHQ7() || (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble))) {
                return parseDouble;
            }
            Double valueOf = Double.valueOf(parseDouble);
            String obj2 = Oooo0OO().toString();
            C8255OooO0o0.OooOOO0(obj2, "output");
            throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.eyd3OXAZgV(-1, oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Ooooo00(str, valueOf, obj2));
        } catch (IllegalArgumentException unused) {
            Oooo("double");
            throw null;
        }
    }

    public final char OooOoO0(Object obj) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        try {
            String HISPj7KHQ72 = Oooo0o(str).HISPj7KHQ7();
            C8255OooO0o0.OooOOO0(HISPj7KHQ72, "<this>");
            int length = HISPj7KHQ72.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            } else if (length == 1) {
                return HISPj7KHQ72.charAt(0);
            } else {
                throw new IllegalArgumentException("Char sequence has more than one element.");
            }
        } catch (IllegalArgumentException unused) {
            Oooo("char");
            throw null;
        }
    }

    public final int OooOoOO(Object obj, SerialDescriptor serialDescriptor) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(serialDescriptor, "enumDescriptor");
        return eyd3OXAZgV.BsUTWEAMAI(serialDescriptor, this.json, Oooo0o(str).HISPj7KHQ7(), "");
    }

    public final Decoder OooOoo(Object obj, SerialDescriptor serialDescriptor) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(serialDescriptor, "inlineDescriptor");
        if (C8739OooOoO.HISPj7KHQ7(serialDescriptor)) {
            return new C8724OooO0oO(new C8741OooOoOO(Oooo0o(str).HISPj7KHQ7()), this.json);
        }
        Oooo0(str);
        return this;
    }

    public final float OooOoo0(Object obj) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        BsUTWEAMAI Oooo0o = Oooo0o(str);
        try {
            int i = C8636OyIbF7L6XB.HISPj7KHQ7;
            float parseFloat = Float.parseFloat(Oooo0o.HISPj7KHQ7());
            if (this.json.eyd3OXAZgV().HISPj7KHQ7() || (!Float.isInfinite(parseFloat) && !Float.isNaN(parseFloat))) {
                return parseFloat;
            }
            Float valueOf = Float.valueOf(parseFloat);
            String obj2 = Oooo0OO().toString();
            C8255OooO0o0.OooOOO0(obj2, "output");
            throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.eyd3OXAZgV(-1, oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Ooooo00(str, valueOf, obj2));
        } catch (IllegalArgumentException unused) {
            Oooo("float");
            throw null;
        }
    }

    public final long OooOooO(Object obj) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        BsUTWEAMAI Oooo0o = Oooo0o(str);
        try {
            int i = C8636OyIbF7L6XB.HISPj7KHQ7;
            return new C8741OooOoOO(Oooo0o.HISPj7KHQ7()).SJowARcXwM();
        } catch (JsonDecodingException e) {
            throw new NumberFormatException(e.getMessage());
        } catch (IllegalArgumentException unused) {
            Oooo("long");
            throw null;
        }
    }

    public final short OooOooo(Object obj) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        try {
            int DxDJysLV5r = C8636OyIbF7L6XB.DxDJysLV5r(Oooo0o(str));
            Short valueOf = (-32768 > DxDJysLV5r || DxDJysLV5r > 32767) ? null : Short.valueOf((short) DxDJysLV5r);
            if (valueOf != null) {
                return valueOf.shortValue();
            }
            Oooo("short");
            throw null;
        } catch (IllegalArgumentException unused) {
            Oooo("short");
            throw null;
        }
    }

    public final void Oooo(String str) {
        throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.DxDJysLV5r(-1, OooOOO0.OooO00o("Failed to parse literal as '", str, "' value"), Oooo0OO().toString());
    }

    public final String Oooo000(Object obj) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "tag");
        BsUTWEAMAI Oooo0o = Oooo0o(str);
        if (!this.json.eyd3OXAZgV().OooO0o()) {
            C8628OooO0o0 oooO0o0 = Oooo0o instanceof C8628OooO0o0 ? (C8628OooO0o0) Oooo0o : null;
            if (oooO0o0 == null) {
                throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.eyd3OXAZgV(-1, "Unexpected 'null' literal when non-nullable string was expected");
            } else if (!oooO0o0.BsUTWEAMAI()) {
                throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.DxDJysLV5r(-1, OooOOO0.OooO00o("String literal for key '", str, "' should be quoted.\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON."), Oooo0OO().toString());
            }
        }
        if (!(Oooo0o instanceof JsonNull)) {
            return Oooo0o.HISPj7KHQ7();
        }
        throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.DxDJysLV5r(-1, "Unexpected 'null' value instead of string literal", Oooo0OO().toString());
    }

    public abstract Wja3o2vx62 Oooo0O0(String str);

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = Oooo0O0(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlinx.serialization.json.Wja3o2vx62 Oooo0OO() {
        /*
            r1 = this;
            java.lang.Object r0 = r1.Oooo00O()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x000e
            kotlinx.serialization.json.Wja3o2vx62 r0 = r1.Oooo0O0(r0)
            if (r0 != 0) goto L_0x0012
        L_0x000e:
            kotlinx.serialization.json.Wja3o2vx62 r0 = r1.Oooo0oo()
        L_0x0012:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO0O.C8748eyd3OXAZgV.Oooo0OO():kotlinx.serialization.json.Wja3o2vx62");
    }

    public final BsUTWEAMAI Oooo0o(String str) {
        C8255OooO0o0.OooOOO0(str, "tag");
        Wja3o2vx62 Oooo0O0 = Oooo0O0(str);
        BsUTWEAMAI bsUTWEAMAI = Oooo0O0 instanceof BsUTWEAMAI ? (BsUTWEAMAI) Oooo0O0 : null;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI;
        }
        throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.DxDJysLV5r(-1, "Expected JsonPrimitive at " + str + ", found " + Oooo0O0, Oooo0OO().toString());
    }

    public String Oooo0o0(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return serialDescriptor.BsUTWEAMAI(i);
    }

    public final String Oooo0oO(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "<this>");
        String Oooo0o0 = Oooo0o0(serialDescriptor, i);
        C8255OooO0o0.OooOOO0(Oooo0o0, "nestedName");
        String str = (String) Oooo00O();
        return Oooo0o0;
    }

    public abstract Wja3o2vx62 Oooo0oo();

    public C8534HISPj7KHQ7 Wja3o2vx62(SerialDescriptor serialDescriptor) {
        C8534HISPj7KHQ7 hISPj7KHQ7;
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        Wja3o2vx62 Oooo0OO = Oooo0OO();
        C8607OooO0O0 kind = serialDescriptor.getKind();
        Class<HISPj7KHQ7> cls = HISPj7KHQ7.class;
        if (C8255OooO0o0.OooO0o(kind, OooO0OO.Wja3o2vx62) ? true : kind instanceof C8604DxDJysLV5r) {
            C8639Wja3o2vx62 wja3o2vx62 = this.json;
            if (Oooo0OO instanceof HISPj7KHQ7) {
                hISPj7KHQ7 = new C8731OooOOOO(wja3o2vx62, (HISPj7KHQ7) Oooo0OO);
            } else {
                throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.eyd3OXAZgV(-1, "Expected " + C8256OooO0oO.Wja3o2vx62(cls) + " as the serialized body of " + serialDescriptor.SJowARcXwM() + ", but had " + C8256OooO0oO.Wja3o2vx62(Oooo0OO.getClass()));
            }
        } else {
            Class<kotlinx.serialization.json.DxDJysLV5r> cls2 = kotlinx.serialization.json.DxDJysLV5r.class;
            if (C8255OooO0o0.OooO0o(kind, OooO0OO.eyd3OXAZgV)) {
                C8639Wja3o2vx62 wja3o2vx622 = this.json;
                SerialDescriptor OooO = oOOO0O0O.o00O00O.HISPj7KHQ7.OooO(serialDescriptor.cWbN6pumKk(0), wja3o2vx622.DxDJysLV5r());
                C8607OooO0O0 kind2 = OooO.getKind();
                if ((kind2 instanceof C8610R7N8DF4OVS) || C8255OooO0o0.OooO0o(kind2, C8606OooO00o.HISPj7KHQ7)) {
                    C8639Wja3o2vx62 wja3o2vx623 = this.json;
                    if (Oooo0OO instanceof kotlinx.serialization.json.DxDJysLV5r) {
                        hISPj7KHQ7 = new C8734OooOOo0(wja3o2vx623, (kotlinx.serialization.json.DxDJysLV5r) Oooo0OO);
                    } else {
                        throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.eyd3OXAZgV(-1, "Expected " + C8256OooO0oO.Wja3o2vx62(cls2) + " as the serialized body of " + serialDescriptor.SJowARcXwM() + ", but had " + C8256OooO0oO.Wja3o2vx62(Oooo0OO.getClass()));
                    }
                } else if (wja3o2vx622.eyd3OXAZgV().Wja3o2vx62()) {
                    C8639Wja3o2vx62 wja3o2vx624 = this.json;
                    if (Oooo0OO instanceof HISPj7KHQ7) {
                        hISPj7KHQ7 = new C8731OooOOOO(wja3o2vx624, (HISPj7KHQ7) Oooo0OO);
                    } else {
                        throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.eyd3OXAZgV(-1, "Expected " + C8256OooO0oO.Wja3o2vx62(cls) + " as the serialized body of " + serialDescriptor.SJowARcXwM() + ", but had " + C8256OooO0oO.Wja3o2vx62(Oooo0OO.getClass()));
                    }
                } else {
                    throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Wja3o2vx62(OooO);
                }
            } else {
                C8639Wja3o2vx62 wja3o2vx625 = this.json;
                if (Oooo0OO instanceof kotlinx.serialization.json.DxDJysLV5r) {
                    hISPj7KHQ7 = new C8730OooOOO0(wja3o2vx625, (kotlinx.serialization.json.DxDJysLV5r) Oooo0OO, (String) null, (SerialDescriptor) null);
                } else {
                    throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.eyd3OXAZgV(-1, "Expected " + C8256OooO0oO.Wja3o2vx62(cls2) + " as the serialized body of " + serialDescriptor.SJowARcXwM() + ", but had " + C8256OooO0oO.Wja3o2vx62(Oooo0OO.getClass()));
                }
            }
        }
        return hISPj7KHQ7;
    }

    public final Wja3o2vx62 cWbN6pumKk() {
        return Oooo0OO();
    }

    public void eyd3OXAZgV(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
    }
}
