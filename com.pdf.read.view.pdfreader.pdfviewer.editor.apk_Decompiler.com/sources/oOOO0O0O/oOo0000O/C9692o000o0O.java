package oOOO0O0O.oOo0000O;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Logger;

/* renamed from: oOOO0O0O.oOo0000O.o000o0O  reason: case insensitive filesystem */
public final class C9692o000o0O implements C9668o0000oo {
    private static final Method addMethod;
    private static final Constructor<?> defaultConstructor;
    private static final RuntimeException initializationException;
    private static final Logger logger = Logger.getLogger(C9692o000o0O.class.getName());
    private static final Object[] one = {1L};
    private static final Method sumMethod;
    private final Object instance;

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0051 A[ADDED_TO_REGION] */
    static {
        /*
            java.lang.Class<oOOO0O0O.oOo0000O.o000o0O> r0 = oOOO0O0O.oOo0000O.C9692o000o0O.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            logger = r0
            r0 = 0
            java.lang.String r1 = "java.util.concurrent.atomic.LongAdder"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ all -> 0x0042 }
            java.lang.String r2 = "add"
            java.lang.Class r3 = java.lang.Long.TYPE     // Catch:{ all -> 0x0042 }
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch:{ all -> 0x0042 }
            java.lang.reflect.Method r2 = r1.getMethod(r2, r3)     // Catch:{ all -> 0x0042 }
            java.lang.String r3 = "sum"
            java.lang.reflect.Method r3 = r1.getMethod(r3, r0)     // Catch:{ all -> 0x003f }
            java.lang.reflect.Constructor[] r1 = r1.getConstructors()     // Catch:{ all -> 0x003a }
            int r4 = r1.length     // Catch:{ all -> 0x003a }
            r5 = 0
        L_0x002b:
            if (r5 >= r4) goto L_0x003c
            r6 = r1[r5]     // Catch:{ all -> 0x003a }
            java.lang.Class[] r7 = r6.getParameterTypes()     // Catch:{ all -> 0x003a }
            int r7 = r7.length     // Catch:{ all -> 0x003a }
            if (r7 != 0) goto L_0x0037
            goto L_0x003d
        L_0x0037:
            int r5 = r5 + 1
            goto L_0x002b
        L_0x003a:
            r1 = move-exception
            goto L_0x0045
        L_0x003c:
            r6 = r0
        L_0x003d:
            r1 = r0
            goto L_0x004f
        L_0x003f:
            r1 = move-exception
            r3 = r0
            goto L_0x0045
        L_0x0042:
            r1 = move-exception
            r2 = r0
            r3 = r2
        L_0x0045:
            java.util.logging.Logger r4 = logger
            java.util.logging.Level r5 = java.util.logging.Level.FINE
            java.lang.String r6 = "LongAdder can not be found via reflection, this is normal for JDK7 and below"
            r4.log(r5, r6, r1)
            r6 = r0
        L_0x004f:
            if (r1 != 0) goto L_0x005c
            if (r6 == 0) goto L_0x005c
            defaultConstructor = r6
            addMethod = r2
            sumMethod = r3
            initializationException = r0
            goto L_0x0069
        L_0x005c:
            defaultConstructor = r0
            addMethod = r0
            sumMethod = r0
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            initializationException = r0
        L_0x0069:
            r0 = 1
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            one = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9692o000o0O.<clinit>():void");
    }

    public C9692o000o0O() {
        RuntimeException runtimeException = initializationException;
        if (runtimeException == null) {
            try {
                this.instance = defaultConstructor.newInstance((Object[]) null);
            } catch (InstantiationException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException(e3);
            }
        } else {
            throw runtimeException;
        }
    }

    public static boolean Wja3o2vx62() {
        return initializationException == null;
    }

    public final void HISPj7KHQ7() {
        try {
            addMethod.invoke(this.instance, one);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }
}
