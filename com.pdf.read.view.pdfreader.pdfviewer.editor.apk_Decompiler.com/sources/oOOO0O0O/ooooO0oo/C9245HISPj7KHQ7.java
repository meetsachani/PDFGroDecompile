package oOOO0O0O.oOOOO0Oo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO0oO.C9252HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.error.NoParameterFoundException;

/* renamed from: oOOO0O0O.oOOOO0Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public class C9245HISPj7KHQ7 {
    @NotNull
    private final List<Object> _values;
    private int index;
    @Nullable
    private final Boolean useIndexedValues;

    public C9245HISPj7KHQ7(int i, ArrayList arrayList) {
        arrayList = (i & 1) != 0 ? new ArrayList() : arrayList;
        C8255OooO0o0.OooOOO0(arrayList, "_values");
        this._values = arrayList;
        this.useIndexedValues = null;
    }

    public final List BsUTWEAMAI() {
        return this._values;
    }

    public Object DxDJysLV5r(KClass kClass) {
        Object obj;
        Object obj2;
        C8255OooO0o0.OooOOO0(kClass, "clazz");
        if (this._values.isEmpty()) {
            return null;
        }
        Boolean bool = this.useIndexedValues;
        if (bool == null) {
            Object eyd3OXAZgV = eyd3OXAZgV(kClass);
            if (eyd3OXAZgV != null) {
                return eyd3OXAZgV;
            }
            Iterator it2 = this._values.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (kClass.isInstance(obj2)) {
                    break;
                }
            }
            if (obj2 == null) {
                return null;
            }
        } else if (bool.equals(Boolean.TRUE)) {
            return eyd3OXAZgV(kClass);
        } else {
            Iterator it3 = this._values.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it3.next();
                if (kClass.isInstance(obj)) {
                    break;
                }
            }
            if (obj2 == null) {
                return null;
            }
        }
        return obj2;
    }

    public final void HISPj7KHQ7(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "value");
        this._values.add(obj);
    }

    public final Object Wja3o2vx62(int i, KClass kClass) {
        C8255OooO0o0.OooOOO0(kClass, "clazz");
        if (this._values.size() > i) {
            return this._values.get(i);
        }
        throw new NoParameterFoundException("Can't get injected parameter #" + i + " from " + this + " for type '" + C9252HISPj7KHQ7.HISPj7KHQ7(kClass) + '\'');
    }

    public final Object eyd3OXAZgV(KClass kClass) {
        Object obj = this._values.get(this.index);
        Object obj2 = null;
        if (!kClass.isInstance(obj)) {
            obj = null;
        }
        if (obj != null) {
            obj2 = obj;
        }
        if (obj2 != null && this.index < OooOO0O.o00Oo0(this._values)) {
            this.index++;
        }
        return obj2;
    }

    public final String toString() {
        return "DefinitionParameters" + OooOO0.o0000oo0(this._values);
    }
}
