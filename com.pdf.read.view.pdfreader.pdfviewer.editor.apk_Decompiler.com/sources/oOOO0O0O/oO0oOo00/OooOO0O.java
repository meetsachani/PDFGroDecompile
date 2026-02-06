package oOOO0O0O.oO0oOo00;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00OoOo.C2515BsUTWEAMAI;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public abstract class OooOO0O extends C8255OooO0o0 {
    public static String OooooOo(String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        return C8313OooO0Oo.BsUTWEAMAI(C8313OooO0Oo.cWbN6pumKk(new OooO(str, 4), new C2515BsUTWEAMAI("    ", 2)), "\n");
    }

    public static String Oooooo(String str) {
        List list;
        C8255OooO0o0.OooOOO0(str, "<this>");
        if (!OooOO0.o0000Ooo("|")) {
            OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(str);
            if (!oyIbF7L6XB.hasNext()) {
                list = EmptyList.INSTANCE;
            } else {
                Object next = oyIbF7L6XB.next();
                if (!oyIbF7L6XB.hasNext()) {
                    list = C8368OooOo0o.Oooo0o0(next);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(next);
                    while (oyIbF7L6XB.hasNext()) {
                        arrayList.add(oyIbF7L6XB.next());
                    }
                    list = arrayList;
                }
            }
            int length = str.length();
            list.size();
            int o00Oo0 = oOOO0O0O.oO0oO0.OooOO0O.o00Oo0(list);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list.iterator();
            int i = 0;
            while (true) {
                String str2 = null;
                if (it2.hasNext()) {
                    Object next2 = it2.next();
                    int i2 = i + 1;
                    if (i >= 0) {
                        String str3 = (String) next2;
                        if (!(i == 0 || i == o00Oo0) || !OooOO0.o0000Ooo(str3)) {
                            int length2 = str3.length();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length2) {
                                    i3 = -1;
                                    break;
                                } else if (!C8253OooO0Oo.OooOo(str3.charAt(i3))) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (i3 != -1 && C8337OooOOo0.o0ooOO0(str3, "|", i3, false)) {
                                str2 = str3.substring(i3 + 1);
                                C8255OooO0o0.OooOO0o(str2, "substring(...)");
                            }
                            if (str2 == null) {
                                str2 = str3;
                            }
                        }
                        if (str2 != null) {
                            arrayList2.add(str2);
                        }
                        i = i2;
                    } else {
                        oOOO0O0O.oO0oO0.OooOO0O.o00oO0O();
                        throw null;
                    }
                } else {
                    StringBuilder sb = new StringBuilder(length);
                    OooOO0.o0000O0(arrayList2, sb, "\n", (Function1) null, Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                    return sb.toString();
                }
            }
        } else {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
    }

    public static String Oooooo0(String str) {
        List list;
        int i;
        Comparable comparable;
        C8255OooO0o0.OooOOO0(str, "<this>");
        OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(str);
        if (!oyIbF7L6XB.hasNext()) {
            list = EmptyList.INSTANCE;
        } else {
            Object next = oyIbF7L6XB.next();
            if (!oyIbF7L6XB.hasNext()) {
                list = C8368OooOo0o.Oooo0o0(next);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (oyIbF7L6XB.hasNext()) {
                    arrayList.add(oyIbF7L6XB.next());
                }
                list = arrayList;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next2 : list) {
            if (!OooOO0.o0000Ooo((String) next2)) {
                arrayList2.add(next2);
            }
        }
        ArrayList arrayList3 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (true) {
            i = 0;
            if (!it2.hasNext()) {
                break;
            }
            String str2 = (String) it2.next();
            int length = str2.length();
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (!C8253OooO0Oo.OooOo(str2.charAt(i))) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                i = str2.length();
            }
            arrayList3.add(Integer.valueOf(i));
        }
        Iterator it3 = arrayList3.iterator();
        if (!it3.hasNext()) {
            comparable = null;
        } else {
            comparable = (Comparable) it3.next();
            while (it3.hasNext()) {
                Comparable comparable2 = (Comparable) it3.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        }
        Integer num = (Integer) comparable;
        int intValue = num != null ? num.intValue() : 0;
        int length2 = str.length();
        list.size();
        int o00Oo0 = oOOO0O0O.oO0oO0.OooOO0O.o00Oo0(list);
        ArrayList arrayList4 = new ArrayList();
        for (Object next3 : list) {
            int i2 = i + 1;
            if (i >= 0) {
                String str3 = (String) next3;
                String o000OOo = ((i == 0 || i == o00Oo0) && OooOO0.o0000Ooo(str3)) ? null : OooOO0.o000OOo(intValue, str3);
                if (o000OOo != null) {
                    arrayList4.add(o000OOo);
                }
                i = i2;
            } else {
                oOOO0O0O.oO0oO0.OooOO0O.o00oO0O();
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder(length2);
        OooOO0.o0000O0(arrayList4, sb, "\n", (Function1) null, Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        return sb.toString();
    }
}
