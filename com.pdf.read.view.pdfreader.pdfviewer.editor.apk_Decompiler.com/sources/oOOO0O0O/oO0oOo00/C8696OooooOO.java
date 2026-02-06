package oOOO0O0O.oO0ooO00;

import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.oO0oO00o.C8200OooO;
import oOOO0O0O.oO0oO00o.C8204OooO0Oo;
import oOOO0O0O.oO0oO00o.C8205OooO0o;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oO00o.C8209OooOO0;
import oOOO0O0O.oO0oO00o.C8211OooOO0o;
import oOOO0O0O.oO0oO00o.C8212OooOOO;
import oOOO0O0O.oO0oO00o.C8215OooOOOo;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooooOO  reason: case insensitive filesystem */
public abstract class C8696OooooOO {
    @NotNull
    private static final Map<KClass<? extends Object>, KSerializer> BUILTIN_SERIALIZERS;

    static {
        Pair pair = new Pair(C8256OooO0oO.Wja3o2vx62(String.class), o00O0O.HISPj7KHQ7);
        Pair pair2 = new Pair(C8256OooO0oO.Wja3o2vx62(Character.TYPE), C8652OooO0oO.HISPj7KHQ7);
        Pair pair3 = new Pair(C8256OooO0oO.Wja3o2vx62(char[].class), C8650OooO0o.HISPj7KHQ7);
        Pair pair4 = new Pair(C8256OooO0oO.Wja3o2vx62(Double.TYPE), C8662OooOOo0.HISPj7KHQ7);
        Pair pair5 = new Pair(C8256OooO0oO.Wja3o2vx62(double[].class), C8660OooOOOo.HISPj7KHQ7);
        Pair pair6 = new Pair(C8256OooO0oO.Wja3o2vx62(Float.TYPE), C8666OooOo0o.HISPj7KHQ7);
        Pair pair7 = new Pair(C8256OooO0oO.Wja3o2vx62(float[].class), C8665OooOo0O.HISPj7KHQ7);
        Pair pair8 = new Pair(C8256OooO0oO.Wja3o2vx62(Long.TYPE), C8681Oooo0oO.HISPj7KHQ7);
        Pair pair9 = new Pair(C8256OooO0oO.Wja3o2vx62(long[].class), C8679Oooo0o.HISPj7KHQ7);
        Pair pair10 = new Pair(C8256OooO0oO.Wja3o2vx62(C8209OooOO0.class), o0OOO0o.HISPj7KHQ7);
        Pair pair11 = new Pair(C8256OooO0oO.Wja3o2vx62(C8211OooOO0o.class), C8712o0ooOoO.HISPj7KHQ7);
        Pair pair12 = new Pair(C8256OooO0oO.Wja3o2vx62(Integer.TYPE), Oooo000.HISPj7KHQ7);
        Pair pair13 = new Pair(C8256OooO0oO.Wja3o2vx62(int[].class), C8673OooOooo.HISPj7KHQ7);
        Pair pair14 = new Pair(C8256OooO0oO.Wja3o2vx62(C8207OooO0oO.class), C8711o0ooOO0.HISPj7KHQ7);
        Pair pair15 = new Pair(C8256OooO0oO.Wja3o2vx62(C8200OooO.class), o00oO0O.HISPj7KHQ7);
        Pair pair16 = new Pair(C8256OooO0oO.Wja3o2vx62(Short.TYPE), C8713ooOO.HISPj7KHQ7);
        Pair pair17 = new Pair(C8256OooO0oO.Wja3o2vx62(short[].class), o0OoOo0.HISPj7KHQ7);
        Pair pair18 = new Pair(C8256OooO0oO.Wja3o2vx62(C8212OooOOO.class), oo0o0Oo.HISPj7KHQ7);
        Pair pair19 = new Pair(C8256OooO0oO.Wja3o2vx62(C8215OooOOOo.class), o0OO00O.HISPj7KHQ7);
        Pair pair20 = new Pair(C8256OooO0oO.Wja3o2vx62(Byte.TYPE), C8646OooO00o.HISPj7KHQ7);
        Pair pair21 = new Pair(C8256OooO0oO.Wja3o2vx62(byte[].class), C8702OyIbF7L6XB.HISPj7KHQ7);
        Pair pair22 = new Pair(C8256OooO0oO.Wja3o2vx62(C8204OooO0Oo.class), oo000o.HISPj7KHQ7);
        Pair pair23 = new Pair(C8256OooO0oO.Wja3o2vx62(C8205OooO0o.class), C8710o00ooo.HISPj7KHQ7);
        Pair pair24 = new Pair(C8256OooO0oO.Wja3o2vx62(Boolean.TYPE), C8706cWbN6pumKk.HISPj7KHQ7);
        Pair pair25 = new Pair(C8256OooO0oO.Wja3o2vx62(boolean[].class), C8703R7N8DF4OVS.HISPj7KHQ7);
        C8267cWbN6pumKk Wja3o2vx62 = C8256OooO0oO.Wja3o2vx62(Unit.class);
        Pair pair26 = pair25;
        C8255OooO0o0.OooOOO0(Unit.INSTANCE, "<this>");
        Pair pair27 = new Pair(Wja3o2vx62, o0O0O00.HISPj7KHQ7);
        Pair pair28 = new Pair(C8256OooO0oO.Wja3o2vx62(Void.class), C8687OoooOO0.HISPj7KHQ7);
        C8267cWbN6pumKk Wja3o2vx622 = C8256OooO0oO.Wja3o2vx62(C8326HISPj7KHQ7.class);
        int i = C8326HISPj7KHQ7.o0000OO0;
        Pair pair29 = pair28;
        BUILTIN_SERIALIZERS = HISPj7KHQ7.SJowARcXwM(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair26, pair27, pair29, new Pair(Wja3o2vx622, C8661OooOOo.HISPj7KHQ7));
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0012  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final oOOO0O0O.oO0ooO00.C8695OooooO0 HISPj7KHQ7(java.lang.String r5) {
        /*
            oOOO0O0O.oO0oo0oo.BsUTWEAMAI r0 = oOOO0O0O.oO0oo0oo.C8603BsUTWEAMAI.OyIbF7L6XB
            java.util.Map<kotlin.reflect.KClass<? extends java.lang.Object>, kotlinx.serialization.KSerializer> r1 = BUILTIN_SERIALIZERS
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x000c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0060
            java.lang.Object r2 = r1.next()
            kotlin.reflect.KClass r2 = (kotlin.reflect.KClass) r2
            java.lang.String r2 = r2.getSimpleName()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
            java.lang.String r2 = eyd3OXAZgV(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "kotlin."
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            boolean r3 = r5.equalsIgnoreCase(r3)
            if (r3 != 0) goto L_0x003e
            boolean r3 = r5.equalsIgnoreCase(r2)
            if (r3 != 0) goto L_0x003e
            goto L_0x000c
        L_0x003e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name "
            java.lang.String r3 = " there already exist "
            java.lang.StringBuilder r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r1, r5, r3)
            java.lang.String r1 = eyd3OXAZgV(r2)
            r5.append(r1)
            java.lang.String r1 = "Serializer.\n                Please refer to SerialDescriptor documentation for additional information.\n            "
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = oOOO0O0O.oO0oOo00.OooOO0O.Oooooo0(r5)
            r0.<init>(r5)
            throw r0
        L_0x0060:
            oOOO0O0O.oO0ooO00.OooooO0 r1 = new oOOO0O0O.oO0ooO00.OooooO0
            r1.<init>(r5, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO00.C8696OooooOO.HISPj7KHQ7(java.lang.String):oOOO0O0O.oO0ooO00.OooooO0");
    }

    public static final KSerializer Wja3o2vx62(KClass kClass) {
        C8255OooO0o0.OooOOO0(kClass, "<this>");
        return BUILTIN_SERIALIZERS.get(kClass);
    }

    public static final String eyd3OXAZgV(String str) {
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char charAt = str.charAt(0);
        sb.append(Character.isLowerCase(charAt) ? C8253OooO0Oo.Oooo0OO(charAt) : String.valueOf(charAt));
        String substring = str.substring(1);
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        sb.append(substring);
        return sb.toString();
    }
}
