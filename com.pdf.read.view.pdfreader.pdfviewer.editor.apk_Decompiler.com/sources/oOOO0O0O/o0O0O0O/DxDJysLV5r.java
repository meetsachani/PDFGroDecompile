package oOOO0O0O.o0O0O0o;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o0O00OO.C3614OooO0oO;
import oOOO0O0O.o0O00OO.C3626OooOoOO;
import oOOO0O0O.o0O0OO0O.C3786OooO0Oo;

public final class DxDJysLV5r {
    private static final C3626OooOoOO NO_PATHS_SIGNAL;
    private final C0798eyd3OXAZgV cache = new C0787OooOOo();
    private final AtomicReference<C3786OooO0Oo> keyRef = new AtomicReference<>();

    /* JADX WARNING: type inference failed for: r12v0, types: [java.lang.Object, oOOO0O0O.o0O0oo0o.DxDJysLV5r] */
    static {
        Class<Object> cls = Object.class;
        Class<Object> cls2 = Object.class;
        Class<Object> cls3 = Object.class;
        NO_PATHS_SIGNAL = new C3626OooOoOO(cls, cls2, cls3, Collections.singletonList(new C3614OooO0oO(Object.class, Object.class, Object.class, Collections.emptyList(), new Object(), (C1502DxDJysLV5r) null)), (C1502DxDJysLV5r) null);
    }

    public static boolean Wja3o2vx62(C3626OooOoOO oooOoOO) {
        return NO_PATHS_SIGNAL.equals(oooOoOO);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: oOOO0O0O.o0O0OO0O.OooO0Oo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: oOOO0O0O.o0O0OO0O.OooO0Oo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: oOOO0O0O.o0O0OO0O.OooO0Oo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0O00OO.C3626OooOoOO HISPj7KHQ7(java.lang.Class r3, java.lang.Class r4, java.lang.Class r5) {
        /*
            r2 = this;
            java.util.concurrent.atomic.AtomicReference<oOOO0O0O.o0O0OO0O.OooO0Oo> r0 = r2.keyRef
            r1 = 0
            java.lang.Object r0 = r0.getAndSet(r1)
            oOOO0O0O.o0O0OO0O.OooO0Oo r0 = (oOOO0O0O.o0O0OO0O.C3786OooO0Oo) r0
            if (r0 != 0) goto L_0x0010
            oOOO0O0O.o0O0OO0O.OooO0Oo r0 = new oOOO0O0O.o0O0OO0O.OooO0Oo
            r0.<init>()
        L_0x0010:
            r0.HISPj7KHQ7(r3, r4, r5)
            oOOO0O0O.OoooOo0.eyd3OXAZgV r3 = r2.cache
            monitor-enter(r3)
            oOOO0O0O.OoooOo0.eyd3OXAZgV r4 = r2.cache     // Catch:{ all -> 0x0025 }
            java.lang.Object r4 = r4.get(r0)     // Catch:{ all -> 0x0025 }
            oOOO0O0O.o0O00OO.OooOoOO r4 = (oOOO0O0O.o0O00OO.C3626OooOoOO) r4     // Catch:{ all -> 0x0025 }
            monitor-exit(r3)     // Catch:{ all -> 0x0025 }
            java.util.concurrent.atomic.AtomicReference<oOOO0O0O.o0O0OO0O.OooO0Oo> r3 = r2.keyRef
            r3.set(r0)
            return r4
        L_0x0025:
            r4 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0025 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0O0o.DxDJysLV5r.HISPj7KHQ7(java.lang.Class, java.lang.Class, java.lang.Class):oOOO0O0O.o0O00OO.OooOoOO");
    }

    public final void eyd3OXAZgV(Class cls, Class cls2, Class cls3, C3626OooOoOO oooOoOO) {
        synchronized (this.cache) {
            C0798eyd3OXAZgV eyd3oxazgv = this.cache;
            C3786OooO0Oo oooO0Oo = new C3786OooO0Oo(cls, cls2, cls3);
            if (oooOoOO == null) {
                oooOoOO = NO_PATHS_SIGNAL;
            }
            eyd3oxazgv.put(oooO0Oo, oooOoOO);
        }
    }
}
