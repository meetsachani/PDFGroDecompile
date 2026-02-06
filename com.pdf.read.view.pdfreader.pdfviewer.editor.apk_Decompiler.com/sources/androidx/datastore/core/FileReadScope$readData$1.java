package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o000o0OO.C1621OyIbF7L6XB;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.FileReadScope", f = "FileStorage.kt", l = {169, 178}, m = "readData$suspendImpl")
final class FileReadScope$readData$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C1621OyIbF7L6XB this$0;

    public FileReadScope$readData$1(C1621OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super FileReadScope$readData$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0033, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0034, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r5, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0037, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0052, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0056, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            r4.result = r5
            int r5 = r4.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r5 | r0
            r4.label = r5
            r1 = r5 & r0
            r2 = 0
            if (r1 == 0) goto L_0x0013
            int r5 = r5 - r0
            r4.label = r5
            r5 = r4
            goto L_0x0018
        L_0x0013:
            androidx.datastore.core.FileReadScope$readData$1 r5 = new androidx.datastore.core.FileReadScope$readData$1
            r5.<init>(r2, r4)
        L_0x0018:
            java.lang.Object r0 = r5.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            if (r1 == 0) goto L_0x0058
            r3 = 1
            if (r1 == r3) goto L_0x0040
            r3 = 2
            if (r1 != r3) goto L_0x0038
            java.lang.Object r5 = r5.L$0
            java.io.Closeable r5 = (java.io.Closeable) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0031 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r5, r2)
            goto L_0x004f
        L_0x0031:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0033 }
        L_0x0033:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r5, r0)
            throw r1
        L_0x0038:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0040:
            java.lang.Object r1 = r5.L$1
            java.io.Closeable r1 = (java.io.Closeable) r1
            java.lang.Object r5 = r5.L$0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r5)
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0050 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r2)     // Catch:{ FileNotFoundException -> 0x0057 }
        L_0x004f:
            return r0
        L_0x0050:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0052 }
        L_0x0052:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r5)     // Catch:{ FileNotFoundException -> 0x0057 }
            throw r0     // Catch:{ FileNotFoundException -> 0x0057 }
        L_0x0057:
            throw r2
        L_0x0058:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.FileReadScope$readData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
