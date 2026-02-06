package oOOO0O0O.o0Ooo0oO;

import java.lang.reflect.Method;

/* renamed from: oOOO0O0O.o0Ooo0oO.OooOoO  reason: case insensitive filesystem */
public abstract class C5387OooOoO {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String JAVA_LANG_ACCESS_CLASSNAME = "sun.misc.JavaLangAccess";
    private static final Method getStackTraceDepthMethod;
    private static final Method getStackTraceElementMethod;
    private static final Object jla;

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0038  */
    static {
        /*
            r0 = 0
            r1 = 0
            java.lang.String r2 = "sun.misc.SharedSecrets"
            java.lang.Class r2 = java.lang.Class.forName(r2, r0, r1)     // Catch:{ ThreadDeath -> 0x0013, all -> 0x0015 }
            java.lang.String r3 = "getJavaLangAccess"
            java.lang.reflect.Method r2 = r2.getMethod(r3, r1)     // Catch:{ ThreadDeath -> 0x0013, all -> 0x0015 }
            java.lang.Object r2 = r2.invoke(r1, r1)     // Catch:{ ThreadDeath -> 0x0013, all -> 0x0015 }
            goto L_0x0016
        L_0x0013:
            r0 = move-exception
            goto L_0x0060
        L_0x0015:
            r2 = r1
        L_0x0016:
            jla = r2
            java.lang.String r3 = "sun.misc.JavaLangAccess"
            java.lang.Class<java.lang.Throwable> r4 = java.lang.Throwable.class
            if (r2 != 0) goto L_0x0020
        L_0x001e:
            r5 = r1
            goto L_0x0033
        L_0x0020:
            java.lang.Class r5 = java.lang.Integer.TYPE
            java.lang.Class[] r5 = new java.lang.Class[]{r4, r5}
            java.lang.String r6 = "getStackTraceElement"
            java.lang.Class r7 = java.lang.Class.forName(r3, r0, r1)     // Catch:{ ThreadDeath -> 0x0031, all -> 0x001e }
            java.lang.reflect.Method r5 = r7.getMethod(r6, r5)     // Catch:{ ThreadDeath -> 0x0031, all -> 0x001e }
            goto L_0x0033
        L_0x0031:
            r0 = move-exception
            goto L_0x005f
        L_0x0033:
            getStackTraceElementMethod = r5
            if (r2 != 0) goto L_0x0038
            goto L_0x005c
        L_0x0038:
            java.lang.String r5 = "getStackTraceDepth"
            java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch:{ IllegalAccessException | UnsupportedOperationException | InvocationTargetException -> 0x005c }
            java.lang.Class r0 = java.lang.Class.forName(r3, r0, r1)     // Catch:{ ThreadDeath -> 0x0047, all -> 0x0049 }
            java.lang.reflect.Method r0 = r0.getMethod(r5, r4)     // Catch:{ ThreadDeath -> 0x0047, all -> 0x0049 }
            goto L_0x004a
        L_0x0047:
            r0 = move-exception
            goto L_0x005b
        L_0x0049:
            r0 = r1
        L_0x004a:
            if (r0 != 0) goto L_0x004d
            goto L_0x005c
        L_0x004d:
            java.lang.Throwable r3 = new java.lang.Throwable     // Catch:{ IllegalAccessException | UnsupportedOperationException | InvocationTargetException -> 0x005c }
            r3.<init>()     // Catch:{ IllegalAccessException | UnsupportedOperationException | InvocationTargetException -> 0x005c }
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch:{ IllegalAccessException | UnsupportedOperationException | InvocationTargetException -> 0x005c }
            r0.invoke(r2, r3)     // Catch:{ IllegalAccessException | UnsupportedOperationException | InvocationTargetException -> 0x005c }
            r1 = r0
            goto L_0x005c
        L_0x005b:
            throw r0     // Catch:{ IllegalAccessException | UnsupportedOperationException | InvocationTargetException -> 0x005c }
        L_0x005c:
            getStackTraceDepthMethod = r1
            return
        L_0x005f:
            throw r0
        L_0x0060:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Ooo0oO.C5387OooOoO.<clinit>():void");
    }
}
