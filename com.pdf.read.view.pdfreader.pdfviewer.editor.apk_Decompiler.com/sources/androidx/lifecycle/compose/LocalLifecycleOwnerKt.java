package androidx.lifecycle.compose;

import oOOO0O0O.o00oO0o.C3045OoooOo0;

public final class LocalLifecycleOwnerKt {
    private static final C3045OoooOo0 LocalLifecycleOwner;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: oOOO0O0O.o00oO0o.OoooOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: oOOO0O0O.o00oO0o.OoooOo0} */
    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o00oO0o.OooO] */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0024, code lost:
        r1 = null;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 0
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r1 = androidx.lifecycle.LifecycleOwner.class
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch:{ all -> 0x0029 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = "androidx.compose.ui.platform.AndroidCompositionLocals_androidKt"
            java.lang.String r3 = "getLocalLifecycleOwner"
            java.lang.Class r1 = r1.loadClass(r2)     // Catch:{ all -> 0x0029 }
            java.lang.reflect.Method r1 = r1.getMethod(r3, r0)     // Catch:{ all -> 0x0029 }
            java.lang.annotation.Annotation[] r2 = r1.getAnnotations()     // Catch:{ all -> 0x0029 }
            int r3 = r2.length     // Catch:{ all -> 0x0029 }
            r4 = 0
        L_0x001c:
            if (r4 >= r3) goto L_0x002b
            r5 = r2[r4]     // Catch:{ all -> 0x0029 }
            boolean r5 = r5 instanceof oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI     // Catch:{ all -> 0x0029 }
            if (r5 == 0) goto L_0x0026
        L_0x0024:
            r1 = r0
            goto L_0x0035
        L_0x0026:
            int r4 = r4 + 1
            goto L_0x001c
        L_0x0029:
            r1 = move-exception
            goto L_0x003a
        L_0x002b:
            java.lang.Object r1 = r1.invoke(r0, r0)     // Catch:{ all -> 0x0029 }
            boolean r2 = r1 instanceof oOOO0O0O.o00oO0o.C3045OoooOo0     // Catch:{ all -> 0x0029 }
            if (r2 == 0) goto L_0x0024
            oOOO0O0O.o00oO0o.OoooOo0 r1 = (oOOO0O0O.o00oO0o.C3045OoooOo0) r1     // Catch:{ all -> 0x0029 }
        L_0x0035:
            java.lang.Object r1 = kotlin.Result.m4391constructorimpl(r1)     // Catch:{ all -> 0x0029 }
            goto L_0x0042
        L_0x003a:
            kotlin.Result$Failure r1 = kotlin.Wja3o2vx62.HISPj7KHQ7(r1)
            java.lang.Object r1 = kotlin.Result.m4391constructorimpl(r1)
        L_0x0042:
            boolean r2 = kotlin.Result.m4397isFailureimpl(r1)
            if (r2 == 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r0 = r1
        L_0x004a:
            oOOO0O0O.o00oO0o.OoooOo0 r0 = (oOOO0O0O.o00oO0o.C3045OoooOo0) r0
            if (r0 != 0) goto L_0x0056
            androidx.lifecycle.compose.LocalLifecycleOwnerKt$LocalLifecycleOwner$1$1 r0 = androidx.lifecycle.compose.LocalLifecycleOwnerKt$LocalLifecycleOwner$1$1.INSTANCE
            oOOO0O0O.o00oO0o.o00000OO r1 = new oOOO0O0O.o00oO0o.o00000OO
            r1.<init>(r0)
            r0 = r1
        L_0x0056:
            LocalLifecycleOwner = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LocalLifecycleOwnerKt.<clinit>():void");
    }

    public static final C3045OoooOo0 getLocalLifecycleOwner() {
        return LocalLifecycleOwner;
    }

    public static /* synthetic */ void getLocalLifecycleOwner$annotations() {
    }
}
