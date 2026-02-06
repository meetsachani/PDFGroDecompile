package oOOO0O0O.oO00O;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: oOOO0O0O.oO00O.OooO00o  reason: case insensitive filesystem */
public final class C7260OooO00o {
    private static final Map<Field, C7260OooO00o> CACHE = new WeakHashMap();
    private final Field field;
    private final boolean isPrimitive;
    private final String name;

    public C7260OooO00o(Field field2, String str) {
        this.field = field2;
        this.name = str == null ? null : str.intern();
        this.isPrimitive = C7256BsUTWEAMAI.eyd3OXAZgV(field2.getType());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0069, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oO00O.C7260OooO00o R7N8DF4OVS(java.lang.reflect.Field r5) {
        /*
            r0 = 0
            if (r5 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.util.Map<java.lang.reflect.Field, oOOO0O0O.oO00O.OooO00o> r1 = CACHE
            monitor-enter(r1)
            java.lang.Object r2 = r1.get(r5)     // Catch:{ all -> 0x0020 }
            oOOO0O0O.oO00O.OooO00o r2 = (oOOO0O0O.oO00O.C7260OooO00o) r2     // Catch:{ all -> 0x0020 }
            boolean r3 = r5.isEnumConstant()     // Catch:{ all -> 0x0020 }
            if (r2 != 0) goto L_0x0068
            if (r3 != 0) goto L_0x0022
            int r4 = r5.getModifiers()     // Catch:{ all -> 0x0020 }
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)     // Catch:{ all -> 0x0020 }
            if (r4 != 0) goto L_0x0068
            goto L_0x0022
        L_0x0020:
            r5 = move-exception
            goto L_0x006a
        L_0x0022:
            if (r3 == 0) goto L_0x0040
            java.lang.Class<oOOO0O0O.oO00O.OooOO0O> r2 = oOOO0O0O.oO00O.C7269OooOO0O.class
            java.lang.annotation.Annotation r2 = r5.getAnnotation(r2)     // Catch:{ all -> 0x0020 }
            oOOO0O0O.oO00O.OooOO0O r2 = (oOOO0O0O.oO00O.C7269OooOO0O) r2     // Catch:{ all -> 0x0020 }
            if (r2 == 0) goto L_0x0033
            java.lang.String r0 = r2.value()     // Catch:{ all -> 0x0020 }
            goto L_0x0054
        L_0x0033:
            java.lang.Class<oOOO0O0O.oO00O.OooO0o> r2 = oOOO0O0O.oO00O.C7264OooO0o.class
            java.lang.annotation.Annotation r2 = r5.getAnnotation(r2)     // Catch:{ all -> 0x0020 }
            oOOO0O0O.oO00O.OooO0o r2 = (oOOO0O0O.oO00O.C7264OooO0o) r2     // Catch:{ all -> 0x0020 }
            if (r2 == 0) goto L_0x003e
            goto L_0x0054
        L_0x003e:
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            return r0
        L_0x0040:
            java.lang.Class<oOOO0O0O.oO00O.OooO0o0> r2 = oOOO0O0O.oO00O.C7265OooO0o0.class
            java.lang.annotation.Annotation r2 = r5.getAnnotation(r2)     // Catch:{ all -> 0x0020 }
            oOOO0O0O.oO00O.OooO0o0 r2 = (oOOO0O0O.oO00O.C7265OooO0o0) r2     // Catch:{ all -> 0x0020 }
            if (r2 != 0) goto L_0x004c
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            return r0
        L_0x004c:
            java.lang.String r0 = r2.value()     // Catch:{ all -> 0x0020 }
            r2 = 1
            r5.setAccessible(r2)     // Catch:{ all -> 0x0020 }
        L_0x0054:
            java.lang.String r2 = "##default"
            boolean r2 = r2.equals(r0)     // Catch:{ all -> 0x0020 }
            if (r2 == 0) goto L_0x0060
            java.lang.String r0 = r5.getName()     // Catch:{ all -> 0x0020 }
        L_0x0060:
            oOOO0O0O.oO00O.OooO00o r2 = new oOOO0O0O.oO00O.OooO00o     // Catch:{ all -> 0x0020 }
            r2.<init>(r5, r0)     // Catch:{ all -> 0x0020 }
            r1.put(r5, r2)     // Catch:{ all -> 0x0020 }
        L_0x0068:
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            return r2
        L_0x006a:
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00O.C7260OooO00o.R7N8DF4OVS(java.lang.reflect.Field):oOOO0O0O.oO00O.OooO00o");
    }

    public final boolean BsUTWEAMAI() {
        return this.isPrimitive;
    }

    public final boolean DxDJysLV5r() {
        return Modifier.isFinal(this.field.getModifiers());
    }

    public final Field HISPj7KHQ7() {
        return this.field;
    }

    public final String Wja3o2vx62() {
        return this.name;
    }

    public final void cWbN6pumKk(Object obj, Object obj2) {
        Field field2 = this.field;
        if (Modifier.isFinal(field2.getModifiers())) {
            try {
                Object obj3 = field2.get(obj);
                if (obj2 == null) {
                    if (obj3 == null) {
                        return;
                    }
                } else if (obj2.equals(obj3)) {
                    return;
                }
                throw new IllegalArgumentException("expected final value <" + obj3 + "> but was <" + obj2 + "> on " + field2.getName() + " field in " + obj.getClass().getName());
            } catch (IllegalAccessException e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            try {
                field2.set(obj, obj2);
            } catch (SecurityException e2) {
                throw new IllegalArgumentException(e2);
            } catch (IllegalAccessException e3) {
                throw new IllegalArgumentException(e3);
            }
        }
    }

    public final Object eyd3OXAZgV(Object obj) {
        try {
            return this.field.get(obj);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
