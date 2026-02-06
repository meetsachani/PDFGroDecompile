package oOOO0O0O.oO0oO0;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public abstract class OooOO0O extends C8368OooOo0o {
    public static int o00O0O(List list, Comparable comparable) {
        int size = list.size();
        C8255OooO0o0.OooOOO0(list, "<this>");
        int i = 0;
        oo000o(list.size(), 0, size);
        int i2 = size - 1;
        while (i <= i2) {
            int i3 = (i + i2) >>> 1;
            int OooO0o0 = eyd3OXAZgV.OooO0o0((Comparable) list.get(i3), comparable);
            if (OooO0o0 < 0) {
                i = i3 + 1;
            } else if (OooO0o0 <= 0) {
                return i3;
            } else {
                i2 = i3 - 1;
            }
        }
        return -(i + 1);
    }

    public static int o00Oo0(List list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        return list.size() - 1;
    }

    public static List o00Ooo(Object... objArr) {
        C8255OooO0o0.OooOOO0(objArr, "elements");
        return objArr.length > 0 ? C8179OooO0oO.OoooOo0(objArr) : EmptyList.INSTANCE;
    }

    public static ArrayList o00o0O(Object... objArr) {
        C8255OooO0o0.OooOOO0(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C8178OooO0o0(objArr, true));
    }

    public static void o00oO0O() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static void o00oO0o() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static final List o00ooo(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : C8368OooOo0o.Oooo0o0(list.get(0)) : EmptyList.INSTANCE;
    }

    public static final void oo000o(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException(C5436HISPj7KHQ7.BsUTWEAMAI(i2, i3, "fromIndex (", ") is greater than toIndex (", ")."));
        } else if (i2 < 0) {
            throw new IndexOutOfBoundsException(OooOOO0.SJowARcXwM("fromIndex (", i2, ") is less than zero."));
        } else if (i3 > i) {
            throw new IndexOutOfBoundsException(C5436HISPj7KHQ7.BsUTWEAMAI(i3, i, "toIndex (", ") is greater than size (", ")."));
        }
    }

    public static ArrayList ooOO(Object... objArr) {
        C8255OooO0o0.OooOOO0(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C8178OooO0o0(objArr, true));
    }
}
