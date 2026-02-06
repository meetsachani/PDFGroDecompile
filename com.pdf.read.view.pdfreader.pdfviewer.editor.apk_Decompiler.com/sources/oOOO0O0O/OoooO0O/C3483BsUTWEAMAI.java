package oOOO0O0O.oOooo0o;

import android.os.Parcelable;
import java.io.Serializable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOooo0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3483BsUTWEAMAI {
    private Object defaultValue;
    private boolean defaultValuePresent;
    private boolean isNullable;
    private C3507OooOo0O type;
    private boolean unknownDefaultValuePresent;

    public final void DxDJysLV5r(C3507OooOo0O oooOo0O) {
        this.type = oooOo0O;
    }

    public final C3515R7N8DF4OVS HISPj7KHQ7() {
        C3507OooOo0O oooOo0;
        C3507OooOo0O oooOo0O = this.type;
        if (oooOo0O == null) {
            Object obj = this.defaultValue;
            if (obj instanceof Integer) {
                oooOo0O = C3507OooOo0O.HISPj7KHQ7;
            } else if (obj instanceof int[]) {
                oooOo0O = C3507OooOo0O.eyd3OXAZgV;
            } else if (obj instanceof Long) {
                oooOo0O = C3507OooOo0O.BsUTWEAMAI;
            } else if (obj instanceof long[]) {
                oooOo0O = C3507OooOo0O.R7N8DF4OVS;
            } else if (obj instanceof Float) {
                oooOo0O = C3507OooOo0O.SJowARcXwM;
            } else if (obj instanceof float[]) {
                oooOo0O = C3507OooOo0O.OyIbF7L6XB;
            } else if (obj instanceof Boolean) {
                oooOo0O = C3507OooOo0O.OooO0O0;
            } else if (obj instanceof boolean[]) {
                oooOo0O = C3507OooOo0O.OooO0OO;
            } else if ((obj instanceof String) || obj == null) {
                oooOo0O = C3507OooOo0O.OooO0o0;
            } else if (!(obj instanceof Object[]) || !(((Object[]) obj) instanceof String[])) {
                if (obj.getClass().isArray()) {
                    Class<?> componentType = obj.getClass().getComponentType();
                    C8255OooO0o0.OooOO0(componentType);
                    if (Parcelable.class.isAssignableFrom(componentType)) {
                        Class<?> componentType2 = obj.getClass().getComponentType();
                        C8255OooO0o0.OooOO0O(componentType2, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                        oooOo0 = new C3502OooOOo(componentType2);
                        oooOo0O = oooOo0;
                    }
                }
                if (obj.getClass().isArray()) {
                    Class<?> componentType3 = obj.getClass().getComponentType();
                    C8255OooO0o0.OooOO0(componentType3);
                    if (Serializable.class.isAssignableFrom(componentType3)) {
                        Class<?> componentType4 = obj.getClass().getComponentType();
                        C8255OooO0o0.OooOO0O(componentType4, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                        oooOo0 = new C3506OooOo00(componentType4);
                        oooOo0O = oooOo0;
                    }
                }
                if (obj instanceof Parcelable) {
                    oooOo0 = new C3504OooOOoo(obj.getClass());
                } else if (obj instanceof Enum) {
                    oooOo0 = new C3503OooOOo0(obj.getClass());
                } else if (obj instanceof Serializable) {
                    oooOo0 = new C3505OooOo0(obj.getClass());
                } else {
                    throw new IllegalArgumentException("Object of type " + obj.getClass().getName() + " is not supported for navigation arguments.");
                }
                oooOo0O = oooOo0;
            } else {
                oooOo0O = C3507OooOo0O.OooO0o;
            }
        }
        return new C3515R7N8DF4OVS(oooOo0O, this.isNullable, this.defaultValue, this.defaultValuePresent, this.unknownDefaultValuePresent);
    }

    public final void Wja3o2vx62(Object obj) {
        this.defaultValue = obj;
        this.defaultValuePresent = true;
    }

    public final void eyd3OXAZgV(boolean z) {
        this.isNullable = z;
    }
}
