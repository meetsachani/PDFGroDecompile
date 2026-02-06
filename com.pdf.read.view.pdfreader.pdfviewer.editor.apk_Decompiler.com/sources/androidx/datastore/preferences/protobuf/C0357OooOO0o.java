package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import oOOO0O0O.o000oOoo.C1672HISPj7KHQ7;
import oOOO0O0O.o000oOoo.C1683OooOO0O;
import oOOO0O0O.o000oOoo.C1697OooOoO;
import oOOO0O0O.o000oOoo.C1700OooOoo;
import oOOO0O0O.o000oOoo.C1702OooOooO;
import oOOO0O0O.o000oOoo.C1707Oooo00O;
import oOOO0O0O.o000oOoo.C1710Oooo0OO;
import oOOO0O0O.o000oOoo.C1726Ooooo0o;
import oOOO0O0O.o000oOoo.C1731Oooooo0;
import oOOO0O0O.o000oOoo.C1740o000oOoO;

/* renamed from: androidx.datastore.preferences.protobuf.OooOO0o  reason: case insensitive filesystem */
public abstract class C0357OooOO0o {
    private static final int DEFAULT_LOOK_UP_START_NUMBER = 40;
    private static final Class<?> GENERATED_MESSAGE_CLASS;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final OooOOO0 UNKNOWN_FIELD_SET_FULL_SCHEMA;
    private static final OooOOO0 UNKNOWN_FIELD_SET_LITE_SCHEMA = new Object();

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, androidx.datastore.preferences.protobuf.OooOOO0] */
    static {
        Class<?> cls;
        Class<?> cls2;
        int i = C1726Ooooo0o.HISPj7KHQ7;
        OooOOO0 oooOOO0 = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        GENERATED_MESSAGE_CLASS = cls;
        try {
            int i2 = C1726Ooooo0o.HISPj7KHQ7;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                oooOOO0 = (OooOOO0) cls2.getConstructor((Class[]) null).newInstance((Object[]) null);
            }
        } catch (Throwable unused3) {
        }
        UNKNOWN_FIELD_SET_FULL_SCHEMA = oooOOO0;
    }

    public static int BsUTWEAMAI(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) list;
            i = 0;
            while (i2 < size) {
                i += OooO0O0.OooOOo((long) oooOoO.getInt(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO0O0.OooOOo((long) ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int DxDJysLV5r(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (OooO0O0.OooOOO(i) * size) + BsUTWEAMAI(list);
    }

    public static int HISPj7KHQ7(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return OooO0O0.DxDJysLV5r(i) * size;
    }

    public static int OooO(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) list;
            i = 0;
            while (i2 < size) {
                i += OooO0O0.OooO(oooOoO.getInt(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO0O0.OooO(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int OooO00o(int i, List list, C1731Oooooo0 oooooo0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += OooO0O0.OooO0OO(i, (C1740o000oOoO) list.get(i3), oooooo0);
        }
        return i2;
    }

    public static int OooO0O0(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (OooO0O0.OooOOO(i) * size) + OooO0OO(list);
    }

    public static int OooO0OO(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) list;
            i = 0;
            while (i2 < size) {
                i += OooO0O0.OooOOo((long) oooOoO.getInt(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO0O0.OooOOo((long) ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int OooO0Oo(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (OooO0O0.OooOOO(i) * list.size()) + OooO0o0(list);
    }

    public static int OooO0o(int i, Object obj, C1731Oooooo0 oooooo0) {
        int OooOOO = OooO0O0.OooOOO(i);
        int HISPj7KHQ72 = ((C1672HISPj7KHQ7) ((C1740o000oOoO) obj)).HISPj7KHQ7(oooooo0);
        return OooO0O0.OooOOOo(HISPj7KHQ72) + HISPj7KHQ72 + OooOOO;
    }

    public static int OooO0o0(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) list;
            i = 0;
            while (i2 < size) {
                i += OooO0O0.OooOOo(oooo0OO.getLong(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO0O0.OooOOo(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    public static int OooO0oO(int i, List list, C1731Oooooo0 oooooo0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int OooOOO = OooO0O0.OooOOO(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            int HISPj7KHQ72 = ((C1672HISPj7KHQ7) ((C1740o000oOoO) list.get(i2))).HISPj7KHQ7(oooooo0);
            OooOOO += OooO0O0.OooOOOo(HISPj7KHQ72) + HISPj7KHQ72;
        }
        return OooOOO;
    }

    public static int OooO0oo(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (OooO0O0.OooOOO(i) * size) + OooO(list);
    }

    public static int OooOO0(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (OooO0O0.OooOOO(i) * size) + OooOO0O(list);
    }

    public static int OooOO0O(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) list;
            i = 0;
            while (i2 < size) {
                i += OooO0O0.OooOO0O(oooo0OO.getLong(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO0O0.OooOO0O(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    public static int OooOO0o(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int OooOOO = OooO0O0.OooOOO(i) * size;
        if (list instanceof C1707Oooo00O) {
            C1707Oooo00O oooo00O = (C1707Oooo00O) list;
            while (i2 < size) {
                Object OooOOoo = oooo00O.OooOOoo();
                OooOOO = (OooOOoo instanceof ByteString ? OooO0O0.R7N8DF4OVS((ByteString) OooOOoo) : OooO0O0.OooOOO0((String) OooOOoo)) + OooOOO;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                OooOOO = (obj instanceof ByteString ? OooO0O0.R7N8DF4OVS((ByteString) obj) : OooO0O0.OooOOO0((String) obj)) + OooOOO;
                i2++;
            }
        }
        return OooOOO;
    }

    public static int OooOOO(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) list;
            i = 0;
            while (i2 < size) {
                i += OooO0O0.OooOOOo(oooOoO.getInt(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO0O0.OooOOOo(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int OooOOO0(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (OooO0O0.OooOOO(i) * size) + OooOOO(list);
    }

    public static int OooOOOO(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (OooO0O0.OooOOO(i) * size) + OooOOOo(list);
    }

    public static int OooOOOo(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) list;
            i = 0;
            while (i2 < size) {
                i += OooO0O0.OooOOo(oooo0OO.getLong(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO0O0.OooOOo(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    public static void OooOOo(OooOOO0 oooOOO0, Object obj, Object obj2) {
        ((OooOOOO) oooOOO0).getClass();
        C0353OooO0Oo oooO0Oo = (C0353OooO0Oo) obj;
        OooOOO oooOOO = oooO0Oo.unknownFields;
        OooOOO oooOOO2 = ((C0353OooO0Oo) obj2).unknownFields;
        if (!OooOOO.Wja3o2vx62().equals(oooOOO2)) {
            if (OooOOO.Wja3o2vx62().equals(oooOOO)) {
                oooOOO = OooOOO.cWbN6pumKk(oooOOO, oooOOO2);
            } else {
                oooOOO.R7N8DF4OVS(oooOOO2);
            }
        }
        oooO0Oo.unknownFields = oooOOO;
    }

    public static Object OooOOo0(Object obj, int i, C1702OooOooO oooOooO, C1700OooOoo oooOoo, Object obj2, OooOOO0 oooOOO0) {
        if (oooOoo == null) {
            return obj2;
        }
        if (oooOooO instanceof RandomAccess) {
            int size = oooOooO.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = (Integer) oooOooO.get(i3);
                int intValue = num.intValue();
                if (oooOoo.isInRange(intValue)) {
                    if (i3 != i2) {
                        oooOooO.set(i2, num);
                    }
                    i2++;
                } else {
                    obj2 = OooOo0(obj, i, intValue, obj2, oooOOO0);
                }
            }
            if (i2 != size) {
                oooOooO.subList(i2, size).clear();
            }
        } else {
            Iterator it2 = oooOooO.iterator();
            while (it2.hasNext()) {
                int intValue2 = ((Integer) it2.next()).intValue();
                if (!oooOoo.isInRange(intValue2)) {
                    obj2 = OooOo0(obj, i, intValue2, obj2, oooOOO0);
                    it2.remove();
                }
            }
        }
        return obj2;
    }

    public static void OooOOoo(Class cls) {
        if (!C0353OooO0Oo.class.isAssignableFrom(cls)) {
            int i = C1726Ooooo0o.HISPj7KHQ7;
            Class<?> cls2 = GENERATED_MESSAGE_CLASS;
            if (cls2 != null && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            }
        }
    }

    public static void OooOo(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.Wja3o2vx62(i, list, z);
        }
    }

    public static Object OooOo0(Object obj, int i, int i2, Object obj2, OooOOO0 oooOOO0) {
        if (obj2 == null) {
            obj2 = oooOOO0.HISPj7KHQ7(obj);
        }
        ((OooOOOO) oooOOO0).getClass();
        ((OooOOO) obj2).OooO00o(i << 3, Long.valueOf((long) i2));
        return obj2;
    }

    public static boolean OooOo00(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static OooOOO0 OooOo0O() {
        return UNKNOWN_FIELD_SET_FULL_SCHEMA;
    }

    public static OooOOO0 OooOo0o() {
        return UNKNOWN_FIELD_SET_LITE_SCHEMA;
    }

    public static void OooOoO(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.R7N8DF4OVS(i, list, z);
        }
    }

    public static void OooOoO0(int i, List list, C1683OooOO0O oooOO0O) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.DxDJysLV5r(i, list);
        }
    }

    public static void OooOoOO(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OyIbF7L6XB(i, list, z);
        }
    }

    public static void OooOoo(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OooO0Oo(i, list, z);
        }
    }

    public static void OooOoo0(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OooO0O0(i, list, z);
        }
    }

    public static void OooOooO(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OooO0o(i, list, z);
        }
    }

    public static void OooOooo(int i, List list, C1683OooOO0O oooOO0O, C1731Oooooo0 oooooo0) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                oooOO0O.OooO0oO(i, list.get(i2), oooooo0);
            }
        }
    }

    public static void Oooo0(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OooOOOO(i, list, z);
        }
    }

    public static void Oooo000(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OooO(i, list, z);
        }
    }

    public static void Oooo00O(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OooOO0O(i, list, z);
        }
    }

    public static void Oooo00o(int i, List list, C1683OooOO0O oooOO0O, C1731Oooooo0 oooooo0) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                oooOO0O.OooOOO0(i, list.get(i2), oooooo0);
            }
        }
    }

    public static void Oooo0O0(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OooOOo0(i, list, z);
        }
    }

    public static void Oooo0OO(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OooOOoo(i, list, z);
        }
    }

    public static void Oooo0o(int i, List list, C1683OooOO0O oooOO0O) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OooOo(i, list);
        }
    }

    public static void Oooo0o0(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OooOo0(i, list, z);
        }
    }

    public static void Oooo0oO(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OooOoO(i, list, z);
        }
    }

    public static void Oooo0oo(int i, List list, C1683OooOO0O oooOO0O, boolean z) {
        if (list != null && !list.isEmpty()) {
            oooOO0O.OooOoo0(i, list, z);
        }
    }

    public static int OyIbF7L6XB(List list) {
        return list.size() * 8;
    }

    public static int R7N8DF4OVS(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return OooO0O0.OyIbF7L6XB(i) * size;
    }

    public static int SJowARcXwM(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return OooO0O0.OooO00o(i) * size;
    }

    public static int Wja3o2vx62(List list) {
        return list.size();
    }

    public static int cWbN6pumKk(List list) {
        return list.size() * 4;
    }

    public static int eyd3OXAZgV(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int OooOOO = OooO0O0.OooOOO(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            OooOOO += OooO0O0.R7N8DF4OVS((ByteString) list.get(i2));
        }
        return OooOOO;
    }
}
