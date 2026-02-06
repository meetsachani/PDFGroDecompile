package oOOO0O0O.o000ooO0;

import android.text.Editable;
import oOOO0O0O.o000oo0o.C1787OooOooO;

/* renamed from: oOOO0O0O.o000ooO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1807DxDJysLV5r extends Editable.Factory {
    private static final Object INSTANCE_LOCK = new Object();
    private static volatile Editable.Factory sInstance;
    private static Class<?> sWatcherClass;

    /* JADX WARNING: Can't wrap try/catch for region: R(6:7|8|9|10|11|12) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x001f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.text.Editable.Factory getInstance() {
        /*
            android.text.Editable$Factory r0 = sInstance
            if (r0 != 0) goto L_0x0028
            java.lang.Object r0 = INSTANCE_LOCK
            monitor-enter(r0)
            android.text.Editable$Factory r1 = sInstance     // Catch:{ all -> 0x0022 }
            if (r1 != 0) goto L_0x0024
            oOOO0O0O.o000ooO0.DxDJysLV5r r1 = new oOOO0O0O.o000ooO0.DxDJysLV5r     // Catch:{ all -> 0x0022 }
            r1.<init>()     // Catch:{ all -> 0x0022 }
            java.lang.String r2 = "android.text.DynamicLayout$ChangeWatcher"
            java.lang.Class<oOOO0O0O.o000ooO0.DxDJysLV5r> r3 = oOOO0O0O.o000ooO0.C1807DxDJysLV5r.class
            java.lang.ClassLoader r3 = r3.getClassLoader()     // Catch:{ all -> 0x001f }
            r4 = 0
            java.lang.Class r2 = java.lang.Class.forName(r2, r4, r3)     // Catch:{ all -> 0x001f }
            sWatcherClass = r2     // Catch:{ all -> 0x001f }
        L_0x001f:
            sInstance = r1     // Catch:{ all -> 0x0022 }
            goto L_0x0024
        L_0x0022:
            r1 = move-exception
            goto L_0x0026
        L_0x0024:
            monitor-exit(r0)     // Catch:{ all -> 0x0022 }
            goto L_0x0028
        L_0x0026:
            monitor-exit(r0)     // Catch:{ all -> 0x0022 }
            throw r1
        L_0x0028:
            android.text.Editable$Factory r0 = sInstance
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000ooO0.C1807DxDJysLV5r.getInstance():android.text.Editable$Factory");
    }

    public final Editable newEditable(CharSequence charSequence) {
        Class<?> cls = sWatcherClass;
        return cls != null ? new C1787OooOooO(cls, charSequence) : super.newEditable(charSequence);
    }
}
