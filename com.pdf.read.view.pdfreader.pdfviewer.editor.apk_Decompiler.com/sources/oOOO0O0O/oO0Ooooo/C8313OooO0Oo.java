package oOOO0O0O.oO0oOOoo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.oO0oOOoo.OooO0Oo  reason: case insensitive filesystem */
public abstract class C8313OooO0Oo extends C8314OooO0o {
    public static String BsUTWEAMAI(C8310OooO00o oooO00o, String str) {
        C8255OooO0o0.OooOOO0(oooO00o, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("");
        int i = 0;
        for (Object next : oooO00o) {
            i++;
            if (i > 1) {
                sb.append(str);
            }
            C8255OooO0o0.OooO0Oo(sb, next, (Function1) null);
        }
        sb.append("");
        return sb.toString();
    }

    public static C8310OooO00o DxDJysLV5r(Function1 function1, Object obj) {
        C8255OooO0o0.OooOOO0(function1, "nextFunction");
        return obj == null ? C8306BsUTWEAMAI.HISPj7KHQ7 : new C8319OyIbF7L6XB(new Oooo000(obj, 21), function1);
    }

    public static C8310OooO00o OooO00o(Object... objArr) {
        return objArr.length == 0 ? C8306BsUTWEAMAI.HISPj7KHQ7 : new OooO(objArr, 0);
    }

    public static List OooO0O0(C8310OooO00o oooO00o) {
        Iterator it2 = oooO00o.iterator();
        if (!it2.hasNext()) {
            return EmptyList.INSTANCE;
        }
        Object next = it2.next();
        if (!it2.hasNext()) {
            return C8368OooOo0o.Oooo0o0(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it2.hasNext()) {
            arrayList.add(it2.next());
        }
        return arrayList;
    }

    public static Comparable OyIbF7L6XB(C8318OooOO0 oooOO0) {
        C8309OooO oooO = new C8309OooO(oooOO0);
        if (!oooO.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) oooO.next();
        while (oooO.hasNext()) {
            Comparable comparable2 = (Comparable) oooO.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Object R7N8DF4OVS(C8310OooO00o oooO00o) {
        Iterator it2 = oooO00o.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            while (it2.hasNext()) {
                next = it2.next();
            }
            return next;
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    public static C8323cWbN6pumKk SJowARcXwM(C8310OooO00o oooO00o, Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "transform");
        return new C8323cWbN6pumKk(new C8318OooOO0(oooO00o, function1), false, new C7098Wja3o2vx62(22));
    }

    public static C8310OooO00o Wja3o2vx62(Iterator it2) {
        C8255OooO0o0.OooOOO0(it2, "<this>");
        return new C8308HISPj7KHQ7(new OooO(it2, 3));
    }

    public static C8318OooOO0 cWbN6pumKk(C8310OooO00o oooO00o, Function1 function1) {
        C8255OooO0o0.OooOOO0(oooO00o, "<this>");
        C8255OooO0o0.OooOOO0(function1, "transform");
        return new C8318OooOO0(oooO00o, function1);
    }

    public static Object eyd3OXAZgV(C8323cWbN6pumKk cwbn6pumkk) {
        C8320R7N8DF4OVS r7n8df4ovs = new C8320R7N8DF4OVS(cwbn6pumkk);
        if (!r7n8df4ovs.hasNext()) {
            return null;
        }
        return r7n8df4ovs.next();
    }
}
