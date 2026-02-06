package oOOO0O0O.oOooo0o;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

/* renamed from: oOOO0O0O.oOooo0o.OooOOo0  reason: case insensitive filesystem */
public final class C3503OooOOo0 extends C3505OooOo0 {
    private final Class<Enum<?>> type;

    public C3503OooOOo0(Class cls) {
        super(cls, 0);
        if (cls.isEnum()) {
            this.type = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
    }

    /* renamed from: OooO00o */
    public final Enum OyIbF7L6XB(String str) {
        Enum enumR;
        C8255OooO0o0.OooOOO0(str, "value");
        Object[] enumConstants = this.type.getEnumConstants();
        C8255OooO0o0.OooOO0o(enumConstants, "type.enumConstants");
        int length = enumConstants.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumR = null;
                break;
            }
            enumR = enumConstants[i];
            if (C8337OooOOo0.o00Oo0(((Enum) enumR).name(), str, true)) {
                break;
            }
            i++;
        }
        Enum enumR2 = enumR;
        if (enumR2 != null) {
            return enumR2;
        }
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Enum value ", str, " not found for type ");
        OooOOO0.append(this.type.getName());
        OooOOO0.append('.');
        throw new IllegalArgumentException(OooOOO0.toString());
    }

    public final String Wja3o2vx62() {
        return this.type.getName();
    }
}
