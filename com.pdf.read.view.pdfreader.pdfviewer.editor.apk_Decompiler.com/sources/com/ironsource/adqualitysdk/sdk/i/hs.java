package com.ironsource.adqualitysdk.sdk.i;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class hs {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private hs f2311;

    /* renamed from: ｋ  reason: contains not printable characters */
    private dp f2312;

    public static class b {

        /* renamed from: ｋ  reason: contains not printable characters */
        private hv f2313;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private int f2314;

        private b() {
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final hv m3264() {
            return this.f2313;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final void m3266(hv hvVar) {
            this.f2313 = hvVar;
            this.f2314 = hvVar.m3282();
        }

        public /* synthetic */ b(byte b2) {
            this();
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final boolean m3265(Method method) {
            boolean z;
            if (this.f2313 == null || (method.getModifiers() & this.f2313.m3206()) != this.f2313.m3206() || (method.getModifiers() & this.f2313.m3208()) != 0 || this.f2313.m3283().contains(method.getReturnType())) {
                return false;
            }
            Class[] parameterTypes = method.getParameterTypes();
            if (this.f2313.m3280() != -1 && this.f2313.m3280() != parameterTypes.length) {
                return false;
            }
            List<Class> r2 = this.f2313.m3281();
            if (r2 != null) {
                if (r2.size() != parameterTypes.length) {
                    return false;
                }
                for (int i = 0; i < r2.size(); i++) {
                    if (!r2.get(i).equals(parameterTypes[i])) {
                        return false;
                    }
                }
            }
            if (this.f2313.m3285() != null) {
                z = this.f2313.m3284() ? method.getReturnType().equals(this.f2313.m3285()) : this.f2313.m3285().isAssignableFrom(method.getReturnType());
            } else {
                z = true;
            }
            if (z) {
                int i2 = this.f2314;
                if (i2 == 0) {
                    return true;
                }
                this.f2314 = i2 - 1;
            }
            return false;
        }
    }

    public hs() {
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static void m3254(Class cls, hv hvVar, List<Method> list) {
        b bVar = new b((byte) 0);
        bVar.m3266(hvVar);
        m3256(cls, bVar, list);
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static List<Method> m3255(Class cls, hv hvVar) {
        ArrayList arrayList = new ArrayList();
        m3254(cls, hvVar, (List<Method>) arrayList);
        return arrayList;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static Method m3257(Class cls, hv hvVar) {
        ArrayList arrayList = new ArrayList();
        m3254(cls, hvVar, (List<Method>) arrayList);
        if (!arrayList.isEmpty()) {
            return (Method) arrayList.get(0);
        }
        return null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final hs m3259() {
        return this.f2311;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m3263() {
        return this.f2312.m2757();
    }

    public hs(dp dpVar, hs hsVar) {
        this.f2312 = dpVar;
        this.f2311 = hsVar;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static void m3256(Class cls, b bVar, List<Method> list) {
        List<Method> list2;
        hv r0 = bVar.m3264();
        if (r0 == null || !r0.m3209()) {
            list2 = Arrays.asList(cls.getDeclaredMethods());
        } else {
            list2 = m3253(cls, r0.m3209(), r0.m3207());
        }
        for (Method next : list2) {
            if (bVar.m3265(next)) {
                list.add(next);
            }
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static List<Method> m3253(Class cls, boolean z, int i) {
        int i2 = 0;
        Method[] methodArr = new Method[0];
        if (cls != null) {
            methodArr = jz.m3822(cls.getDeclaredMethods(), cls.getMethods());
            if (!z) {
                return Arrays.asList(methodArr);
            }
            Class superclass = cls.getSuperclass();
            while (superclass != null && i2 != i) {
                methodArr = jz.m3822(jz.m3822(methodArr, superclass.getDeclaredMethods()), superclass.getMethods());
                superclass = superclass.getSuperclass();
                i2++;
            }
        }
        return Arrays.asList(methodArr);
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final Cdo m3262(String str) {
        Cdo doVar;
        hs hsVar = this;
        do {
            doVar = hsVar.f2312.m2754().get(str);
            if (doVar != null || (hsVar = hsVar.f2311) == null) {
                return doVar;
            }
            doVar = hsVar.f2312.m2754().get(str);
            break;
        } while ((hsVar = hsVar.f2311) == null);
        return doVar;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final List<dn> m3261() {
        ArrayList arrayList = new ArrayList(this.f2312.m2753());
        hs hsVar = this.f2311;
        if (hsVar != null) {
            arrayList.addAll(hsVar.m3261());
        }
        return arrayList;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final dt m3260(String str) {
        dt dtVar;
        hs hsVar = this;
        do {
            dtVar = hsVar.f2312.m2758().get(str);
            if (dtVar != null || (hsVar = hsVar.f2311) == null) {
                return dtVar;
            }
            dtVar = hsVar.f2312.m2758().get(str);
            break;
        } while ((hsVar = hsVar.f2311) == null);
        return dtVar;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final List<String> m3258() {
        ArrayList arrayList = new ArrayList(this.f2312.m2755());
        hs hsVar = this.f2311;
        if (hsVar != null) {
            arrayList.addAll(hsVar.m3258());
        }
        return arrayList;
    }
}
