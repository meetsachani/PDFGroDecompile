package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.i.hp;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class ho {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private a f2293;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private List<Field> f2294;

    /* renamed from: ｋ  reason: contains not printable characters */
    private hp f2295;

    public class a {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private int f2297;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private hp f2298;

        private a() {
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final void m3224(hp hpVar) {
            this.f2298 = hpVar;
            this.f2297 = hpVar.m3233();
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public boolean m3225(Field field) {
            if (this.f2298 == null || (field.getModifiers() & this.f2298.m3206()) != this.f2298.m3206() || (field.getModifiers() & this.f2298.m3208()) != 0 || this.f2298.m3234().contains(field.getType())) {
                return false;
            }
            if (this.f2298.m3232() ? field.getType().equals(this.f2298.m3231()) : this.f2298.m3231().isAssignableFrom(field.getType())) {
                int i = this.f2297;
                if (i == 0) {
                    return true;
                }
                this.f2297 = i - 1;
            }
            return false;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final hp m3226() {
            return this.f2298;
        }

        public /* synthetic */ a(ho hoVar) {
            this();
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:18|19|20|21|22|30|23) */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:6|7|8|9|10|11|(1:14)(2:15|(7:18|19|20|21|22|30|23))) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0035 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x001a */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0024 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0025  */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.reflect.Field[] m3218(java.lang.Class r2, boolean r3, int r4, java.util.List<java.lang.String> r5) {
        /*
        L_0x0000:
            if (r2 == 0) goto L_0x000d
            boolean r0 = com.ironsource.adqualitysdk.sdk.i.jz.m3820((java.lang.Class) r2, (java.util.List<java.lang.String>) r5)
            if (r0 != 0) goto L_0x000d
            java.lang.Class r2 = r2.getSuperclass()
            goto L_0x0000
        L_0x000d:
            r5 = 0
            java.lang.reflect.Field[] r0 = new java.lang.reflect.Field[r5]
            if (r2 == 0) goto L_0x0045
            java.lang.reflect.Field[] r0 = new java.lang.reflect.Field[r5]
            java.lang.reflect.Field[] r1 = new java.lang.reflect.Field[r5]
            java.lang.reflect.Field[] r0 = r2.getDeclaredFields()     // Catch:{ Error -> 0x001a }
        L_0x001a:
            java.lang.reflect.Field[] r1 = r2.getFields()     // Catch:{ Error -> 0x001e }
        L_0x001e:
            java.lang.reflect.Field[] r0 = com.ironsource.adqualitysdk.sdk.i.jz.m3837(r0, r1)
            if (r3 != 0) goto L_0x0025
            return r0
        L_0x0025:
            java.lang.Class r2 = r2.getSuperclass()
        L_0x0029:
            if (r2 == 0) goto L_0x0045
            if (r5 == r4) goto L_0x0045
            java.lang.reflect.Field[] r3 = r2.getDeclaredFields()     // Catch:{ Error -> 0x0035 }
            java.lang.reflect.Field[] r0 = com.ironsource.adqualitysdk.sdk.i.jz.m3837(r0, r3)     // Catch:{ Error -> 0x0035 }
        L_0x0035:
            java.lang.reflect.Field[] r3 = r2.getFields()     // Catch:{ Error -> 0x003e }
            java.lang.reflect.Field[] r3 = com.ironsource.adqualitysdk.sdk.i.jz.m3837(r0, r3)     // Catch:{ Error -> 0x003e }
            r0 = r3
        L_0x003e:
            java.lang.Class r2 = r2.getSuperclass()
            int r5 = r5 + 1
            goto L_0x0029
        L_0x0045:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ho.m3218(java.lang.Class, boolean, int, java.util.List):java.lang.reflect.Field[]");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final <T> Field m3219(Class cls, Class<T> cls2) {
        Field r3;
        synchronized (ju.class) {
            try {
                if (this.f2295 == null) {
                    this.f2295 = new hp();
                }
                this.f2295.m3236(cls2);
                r3 = m3220(cls, this.f2295);
            } catch (Throwable th) {
                throw th;
            }
        }
        return r3;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Field m3220(Class cls, hp hpVar) {
        synchronized (ju.class) {
            try {
                if (this.f2294 == null) {
                    this.f2294 = new ArrayList();
                }
                this.f2294.clear();
                m3217(cls, hpVar, this.f2294);
                if (this.f2294.isEmpty()) {
                    return null;
                }
                Field field = this.f2294.get(0);
                return field;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final Field m3221(Class cls, final String str) {
        AnonymousClass2 r0 = new a(this) {
            /* renamed from: ｋ  reason: contains not printable characters */
            public final boolean m3223(Field field) {
                return field.getType().getName().toLowerCase().startsWith(str.toLowerCase());
            }
        };
        synchronized (ho.class) {
            try {
                if (this.f2294 == null) {
                    this.f2294 = new ArrayList();
                }
                this.f2294.clear();
                m3214(cls, r0, this.f2294);
                if (this.f2294.isEmpty()) {
                    return null;
                }
                Field field = this.f2294.get(0);
                return field;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m3214(Class cls, a aVar, List<Field> list) {
        for (Field field : m3215(cls, aVar.m3226())) {
            if (aVar.m3225(field)) {
                field.setAccessible(true);
                list.add(field);
            }
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m3217(Class cls, hp hpVar, List<Field> list) {
        synchronized (ho.class) {
            try {
                if (this.f2293 == null) {
                    this.f2293 = new a(this);
                }
                this.f2293.m3224(hpVar);
                m3214(cls, this.f2293, list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final List<Field> m3222(Class cls, hp hpVar) {
        ArrayList arrayList = new ArrayList();
        m3217(cls, hpVar, arrayList);
        return arrayList;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static Field[] m3215(Class cls, hp hpVar) {
        if (hpVar != null && hpVar.m3209()) {
            return m3218(cls, hpVar.m3209(), hpVar.m3207(), (List<String>) null);
        }
        try {
            return cls.getDeclaredFields();
        } catch (Error unused) {
            return cls.getFields();
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static hp.e m3216() {
        return new hp.e();
    }
}
