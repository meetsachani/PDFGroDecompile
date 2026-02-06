package androidx.test.internal.platform;

public abstract class ServiceLoaderWrapper {

    public interface Factory<T> {
        Object Wja3o2vx62();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object HISPj7KHQ7(java.lang.Class r4, androidx.test.internal.platform.ServiceLoaderWrapper.Factory r5) {
        /*
            android.os.StrictMode$ThreadPolicy r0 = android.os.StrictMode.allowThreadDiskReads()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ServiceLoader r2 = java.util.ServiceLoader.load(r4)
            java.util.Iterator r2 = r2.iterator()
        L_0x0011:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x001f
            java.lang.Object r3 = r2.next()
            r1.add(r3)
            goto L_0x0011
        L_0x001f:
            android.os.StrictMode.setThreadPolicy(r0)
            boolean r0 = r1.isEmpty()
            r2 = 0
            if (r0 == 0) goto L_0x002a
            goto L_0x0036
        L_0x002a:
            int r0 = r1.size()
            r3 = 1
            if (r0 != r3) goto L_0x003e
            r4 = 0
            java.lang.Object r2 = r1.get(r4)
        L_0x0036:
            if (r2 != 0) goto L_0x003d
            java.lang.Object r4 = r5.Wja3o2vx62()
            return r4
        L_0x003d:
            return r2
        L_0x003e:
            java.util.Iterator r5 = r1.iterator()
        L_0x0042:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x006b
            java.lang.Object r0 = r5.next()
            if (r2 == 0) goto L_0x0055
            java.lang.String r1 = ", "
            java.lang.String r1 = r2.concat(r1)
            goto L_0x0057
        L_0x0055:
            java.lang.String r1 = ": "
        L_0x0057:
            java.lang.StringBuilder r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r1)
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            r1.append(r0)
            java.lang.String r2 = r1.toString()
            goto L_0x0042
        L_0x006b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Found more than one implementation for "
            r0.<init>(r1)
            java.lang.String r4 = r4.getName()
            r0.append(r4)
            r0.append(r2)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.test.internal.platform.ServiceLoaderWrapper.HISPj7KHQ7(java.lang.Class, androidx.test.internal.platform.ServiceLoaderWrapper$Factory):java.lang.Object");
    }
}
