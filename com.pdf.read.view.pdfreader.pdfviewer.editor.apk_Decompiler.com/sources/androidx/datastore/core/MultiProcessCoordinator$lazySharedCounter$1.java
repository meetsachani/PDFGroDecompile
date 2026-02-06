package androidx.datastore.core;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000o0OO.C1616OooOO0o;

final class MultiProcessCoordinator$lazySharedCounter$1 extends Lambda implements Function0<C1616OooOO0o> {
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MultiProcessCoordinator$lazySharedCounter$1(SJowARcXwM sJowARcXwM) {
        super(0);
        this.this$0 = sJowARcXwM;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0053  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000o0OO.C1616OooOO0o invoke() {
        /*
            r5 = this;
            java.lang.String r0 = "datastore_shared_counter"
            java.lang.System.loadLibrary(r0)
            androidx.datastore.core.MultiProcessCoordinator$lazySharedCounter$1$1 r0 = new androidx.datastore.core.MultiProcessCoordinator$lazySharedCounter$1$1
            androidx.datastore.core.SJowARcXwM r1 = r5.this$0
            r0.<init>(r1)
            java.lang.Object r0 = r0.invoke()
            java.io.File r0 = (java.io.File) r0
            r1 = 939524096(0x38000000, float:3.0517578E-5)
            android.os.ParcelFileDescriptor r0 = android.os.ParcelFileDescriptor.open(r0, r1)     // Catch:{ all -> 0x004f }
            int r1 = r0.getFd()     // Catch:{ all -> 0x004d }
            androidx.datastore.core.NativeSharedCounter r2 = oOOO0O0O.o000o0OO.C1616OooOO0o.nativeSharedCounter     // Catch:{ all -> 0x004d }
            int r2 = r2.nativeTruncateFile(r1)     // Catch:{ all -> 0x004d }
            if (r2 != 0) goto L_0x0045
            androidx.datastore.core.NativeSharedCounter r2 = oOOO0O0O.o000o0OO.C1616OooOO0o.nativeSharedCounter     // Catch:{ all -> 0x004d }
            long r1 = r2.nativeCreateSharedCounter(r1)     // Catch:{ all -> 0x004d }
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L_0x003d
            oOOO0O0O.o000o0OO.OooOO0o r3 = new oOOO0O0O.o000o0OO.OooOO0o     // Catch:{ all -> 0x004d }
            r3.<init>(r1)     // Catch:{ all -> 0x004d }
            r0.close()
            return r3
        L_0x003d:
            java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x004d }
            java.lang.String r2 = "Failed to mmap counter file"
            r1.<init>(r2)     // Catch:{ all -> 0x004d }
            throw r1     // Catch:{ all -> 0x004d }
        L_0x0045:
            java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x004d }
            java.lang.String r2 = "Failed to truncate counter file"
            r1.<init>(r2)     // Catch:{ all -> 0x004d }
            throw r1     // Catch:{ all -> 0x004d }
        L_0x004d:
            r1 = move-exception
            goto L_0x0051
        L_0x004f:
            r1 = move-exception
            r0 = 0
        L_0x0051:
            if (r0 == 0) goto L_0x0056
            r0.close()
        L_0x0056:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.MultiProcessCoordinator$lazySharedCounter$1.invoke():oOOO0O0O.o000o0OO.OooOO0o");
    }
}
