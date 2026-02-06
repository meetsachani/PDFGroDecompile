package oOOO0O0O.oO00O;

import com.ping.abis.client.util.DateTime;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o0Ooo0oO.C5377OooOOOO;
import oOOO0O0O.oO00OO.C7282BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO00O.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C7256BsUTWEAMAI {
    private static final ConcurrentHashMap<Class<?>, Object> NULL_CACHE;

    static {
        Boolean bool = new Boolean(true);
        String str = new String();
        Character ch = new Character(0);
        Byte b2 = new Byte((byte) 0);
        Short sh = new Short(0);
        Integer num = new Integer(0);
        Float f = new Float(0.0f);
        Long l = new Long(0);
        Double d = new Double(0.0d);
        BigInteger bigInteger = new BigInteger("0");
        BigDecimal bigDecimal = new BigDecimal("0");
        DateTime dateTime = new DateTime(0);
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = new ConcurrentHashMap<>();
        NULL_CACHE = concurrentHashMap;
        concurrentHashMap.put(Boolean.class, bool);
        concurrentHashMap.put(String.class, str);
        concurrentHashMap.put(Character.class, ch);
        concurrentHashMap.put(Byte.class, b2);
        concurrentHashMap.put(Short.class, sh);
        concurrentHashMap.put(Integer.class, num);
        concurrentHashMap.put(Float.class, f);
        concurrentHashMap.put(Long.class, l);
        concurrentHashMap.put(Double.class, d);
        concurrentHashMap.put(BigInteger.class, bigInteger);
        concurrentHashMap.put(BigDecimal.class, bigDecimal);
        concurrentHashMap.put(DateTime.class, dateTime);
    }

    public static Object HISPj7KHQ7(Object obj) {
        Object obj2;
        if (obj == null || eyd3OXAZgV(obj.getClass())) {
            return obj;
        }
        if (obj instanceof C7263OooO0Oo) {
            return (C7282BsUTWEAMAI) ((C7282BsUTWEAMAI) ((C7263OooO0Oo) obj)).DxDJysLV5r();
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            obj2 = Array.newInstance(cls.getComponentType(), Array.getLength(obj));
        } else if (obj instanceof C7275eyd3OXAZgV) {
            obj2 = ((C7275eyd3OXAZgV) obj).clone();
        } else if ("java.util.Arrays$ArrayList".equals(cls.getName())) {
            Object[] array = ((List) obj).toArray();
            Wja3o2vx62(array, array);
            return Arrays.asList(array);
        } else {
            try {
                obj2 = cls.newInstance();
            } catch (IllegalAccessException e) {
                throw C8275HISPj7KHQ7.Oooo00o(cls, e);
            } catch (InstantiationException e2) {
                throw C8275HISPj7KHQ7.Oooo00o(cls, e2);
            }
        }
        Wja3o2vx62(obj, obj2);
        return obj2;
    }

    public static void Wja3o2vx62(Object obj, Object obj2) {
        Object eyd3OXAZgV;
        Iterable<Object> iterable;
        Class<?> cls = obj.getClass();
        if (cls == obj2.getClass()) {
            int i = 0;
            if (cls.isArray()) {
                if (Array.getLength(obj) == Array.getLength(obj2)) {
                    if (obj instanceof Iterable) {
                        iterable = (Iterable) obj;
                    } else {
                        Class<?> cls2 = obj.getClass();
                        C8259OooOO0O.OooO0o(cls2.isArray(), "not an array or Iterable: %s", cls2);
                        iterable = !cls2.getComponentType().isPrimitive() ? Arrays.asList((Object[]) obj) : new C5377OooOOOO(obj, 3);
                    }
                    for (Object HISPj7KHQ7 : iterable) {
                        Array.set(obj2, i, HISPj7KHQ7(HISPj7KHQ7));
                        i++;
                    }
                    return;
                }
                throw new IllegalArgumentException();
            } else if (Collection.class.isAssignableFrom(cls)) {
                Collection<Object> collection = (Collection) obj;
                if (ArrayList.class.isAssignableFrom(cls)) {
                    ((ArrayList) obj2).ensureCapacity(collection.size());
                }
                Collection collection2 = (Collection) obj2;
                for (Object HISPj7KHQ72 : collection) {
                    collection2.add(HISPj7KHQ7(HISPj7KHQ72));
                }
            } else {
                boolean isAssignableFrom = C7263OooO0Oo.class.isAssignableFrom(cls);
                if (isAssignableFrom || !Map.class.isAssignableFrom(cls)) {
                    C7257DxDJysLV5r DxDJysLV5r = isAssignableFrom ? ((C7263OooO0Oo) obj).o0000OO0 : C7257DxDJysLV5r.DxDJysLV5r(cls, false);
                    for (String HISPj7KHQ73 : DxDJysLV5r.HISPj7KHQ7) {
                        C7260OooO00o HISPj7KHQ74 = DxDJysLV5r.HISPj7KHQ7(HISPj7KHQ73);
                        if (!HISPj7KHQ74.DxDJysLV5r() && ((!isAssignableFrom || !HISPj7KHQ74.BsUTWEAMAI()) && (eyd3OXAZgV = HISPj7KHQ74.eyd3OXAZgV(obj)) != null)) {
                            HISPj7KHQ74.cWbN6pumKk(obj2, HISPj7KHQ7(eyd3OXAZgV));
                        }
                    }
                } else if (C7275eyd3OXAZgV.class.isAssignableFrom(cls)) {
                    C7275eyd3OXAZgV eyd3oxazgv = (C7275eyd3OXAZgV) obj2;
                    C7275eyd3OXAZgV eyd3oxazgv2 = (C7275eyd3OXAZgV) obj;
                    int i2 = eyd3oxazgv2.o0000OO0;
                    while (i < i2) {
                        eyd3oxazgv.OyIbF7L6XB(i, HISPj7KHQ7(eyd3oxazgv2.cWbN6pumKk(i)));
                        i++;
                    }
                } else {
                    Map map = (Map) obj2;
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        map.put(entry.getKey(), HISPj7KHQ7(entry.getValue()));
                    }
                }
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARNING: Incorrect type for immutable var: ssa=java.lang.Class, code=java.lang.reflect.Type, for r3v0, types: [java.lang.Class] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean eyd3OXAZgV(java.lang.reflect.Type r3) {
        /*
            boolean r0 = r3 instanceof java.lang.reflect.WildcardType
            r1 = 0
            if (r0 == 0) goto L_0x0017
            java.lang.reflect.WildcardType r3 = (java.lang.reflect.WildcardType) r3
            java.lang.reflect.Type[] r0 = r3.getLowerBounds()
            int r2 = r0.length
            if (r2 == 0) goto L_0x0011
            r3 = r0[r1]
            goto L_0x0017
        L_0x0011:
            java.lang.reflect.Type[] r3 = r3.getUpperBounds()
            r3 = r3[r1]
        L_0x0017:
            boolean r0 = r3 instanceof java.lang.Class
            if (r0 != 0) goto L_0x001c
            return r1
        L_0x001c:
            java.lang.Class r3 = (java.lang.Class) r3
            boolean r0 = r3.isPrimitive()
            if (r0 != 0) goto L_0x0054
            java.lang.Class<java.lang.Character> r0 = java.lang.Character.class
            if (r3 == r0) goto L_0x0054
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            if (r3 == r0) goto L_0x0054
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            if (r3 == r0) goto L_0x0054
            java.lang.Class<java.lang.Long> r0 = java.lang.Long.class
            if (r3 == r0) goto L_0x0054
            java.lang.Class<java.lang.Short> r0 = java.lang.Short.class
            if (r3 == r0) goto L_0x0054
            java.lang.Class<java.lang.Byte> r0 = java.lang.Byte.class
            if (r3 == r0) goto L_0x0054
            java.lang.Class<java.lang.Float> r0 = java.lang.Float.class
            if (r3 == r0) goto L_0x0054
            java.lang.Class<java.lang.Double> r0 = java.lang.Double.class
            if (r3 == r0) goto L_0x0054
            java.lang.Class<java.math.BigInteger> r0 = java.math.BigInteger.class
            if (r3 == r0) goto L_0x0054
            java.lang.Class<java.math.BigDecimal> r0 = java.math.BigDecimal.class
            if (r3 == r0) goto L_0x0054
            java.lang.Class<com.ping.abis.client.util.DateTime> r0 = com.ping.abis.client.util.DateTime.class
            if (r3 == r0) goto L_0x0054
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            if (r3 != r0) goto L_0x0055
        L_0x0054:
            r1 = 1
        L_0x0055:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00O.C7256BsUTWEAMAI.eyd3OXAZgV(java.lang.Class):boolean");
    }
}
