package androidx.datastore.core.okio;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o000o0OO.OooO0o;
import oOOO0O0O.o000o0OO.OooOOOO;
import oOOO0O0O.o000o0o0.C1630HISPj7KHQ7;
import oOOO0O0O.o000o0o0.C1631Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8787OooOo;

public final class eyd3OXAZgV implements OooOOOO {
    private final C1630HISPj7KHQ7 closed = new C1630HISPj7KHQ7();
    private final OooO0o coordinator;
    private final C8768OooO fileSystem;
    private final Function0<Unit> onClose;
    private final C8787OooOo path;
    private final C1631Wja3o2vx62 serializer;
    private final C8593HISPj7KHQ7 transactionMutex = C8596eyd3OXAZgV.HISPj7KHQ7();

    public eyd3OXAZgV(C8768OooO oooO, C8787OooOo oooOo, C1631Wja3o2vx62 wja3o2vx62, OooO0o oooO0o, Function0 function0) {
        C8255OooO0o0.OooOOO0(oooO, "fileSystem");
        C8255OooO0o0.OooOOO0(oooOo, "path");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "serializer");
        C8255OooO0o0.OooOOO0(oooO0o, "coordinator");
        this.fileSystem = oooO;
        this.path = oooOo;
        this.serializer = wja3o2vx62;
        this.coordinator = oooO0o;
        this.onClose = function0;
    }

    public final OooO0o HISPj7KHQ7() {
        return this.coordinator;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0082, code lost:
        r11 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x008e, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r11, r1);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:33:0x0081, B:38:0x008a] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0081 A[SYNTHETIC, Splitter:B:33:0x0081] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(kotlin.jvm.functions.Function3 r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof androidx.datastore.core.okio.OkioStorageConnection$readScope$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            androidx.datastore.core.okio.OkioStorageConnection$readScope$1 r0 = (androidx.datastore.core.okio.OkioStorageConnection$readScope$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.datastore.core.okio.OkioStorageConnection$readScope$1 r0 = new androidx.datastore.core.okio.OkioStorageConnection$readScope$1
            r0.<init>(r9, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            boolean r10 = r0.Z$0
            java.lang.Object r1 = r0.L$1
            oOOO0O0O.o000o0OO.Wja3o2vx62 r1 = (oOOO0O0O.o000o0OO.C1624Wja3o2vx62) r1
            java.lang.Object r0 = r0.L$0
            androidx.datastore.core.okio.eyd3OXAZgV r0 = (androidx.datastore.core.okio.eyd3OXAZgV) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ all -> 0x0032 }
            goto L_0x0071
        L_0x0032:
            r11 = move-exception
            goto L_0x008a
        L_0x0034:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x003c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            oOOO0O0O.o000o0o0.HISPj7KHQ7 r11 = r9.closed
            boolean r11 = r11.HISPj7KHQ7()
            r11 = r11 ^ r3
            if (r11 == 0) goto L_0x00a0
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r11 = r9.transactionMutex
            boolean r11 = r11.eyd3OXAZgV(r4)
            androidx.datastore.core.okio.HISPj7KHQ7 r2 = new androidx.datastore.core.okio.HISPj7KHQ7     // Catch:{ all -> 0x0093 }
            oOOO0O0O.oO0oooOO.OooO r5 = r9.fileSystem     // Catch:{ all -> 0x0093 }
            oOOO0O0O.oO0oooOO.OooOo r6 = r9.path     // Catch:{ all -> 0x0093 }
            oOOO0O0O.o000o0o0.Wja3o2vx62 r7 = r9.serializer     // Catch:{ all -> 0x0093 }
            r2.<init>(r5, r6, r7)     // Catch:{ all -> 0x0093 }
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r11)     // Catch:{ all -> 0x0084 }
            r0.L$0 = r9     // Catch:{ all -> 0x0084 }
            r0.L$1 = r2     // Catch:{ all -> 0x0084 }
            r0.Z$0 = r11     // Catch:{ all -> 0x0084 }
            r0.label = r3     // Catch:{ all -> 0x0084 }
            java.lang.Object r10 = r10.invoke(r2, r5, r0)     // Catch:{ all -> 0x0084 }
            if (r10 != r1) goto L_0x006c
            return r1
        L_0x006c:
            r0 = r9
            r1 = r2
            r8 = r11
            r11 = r10
            r10 = r8
        L_0x0071:
            r1.close()     // Catch:{ all -> 0x0076 }
            r1 = r4
            goto L_0x0077
        L_0x0076:
            r1 = move-exception
        L_0x0077:
            if (r1 != 0) goto L_0x0081
            if (r10 == 0) goto L_0x0080
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r10 = r0.transactionMutex
            r10.OyIbF7L6XB(r4)
        L_0x0080:
            return r11
        L_0x0081:
            throw r1     // Catch:{ all -> 0x0082 }
        L_0x0082:
            r11 = move-exception
            goto L_0x0098
        L_0x0084:
            r10 = move-exception
            r0 = r9
            r1 = r2
            r8 = r11
            r11 = r10
            r10 = r8
        L_0x008a:
            r1.close()     // Catch:{ all -> 0x008e }
            goto L_0x0092
        L_0x008e:
            r1 = move-exception
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r11, r1)     // Catch:{ all -> 0x0082 }
        L_0x0092:
            throw r11     // Catch:{ all -> 0x0082 }
        L_0x0093:
            r10 = move-exception
            r0 = r9
            r8 = r11
            r11 = r10
            r10 = r8
        L_0x0098:
            if (r10 == 0) goto L_0x009f
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r10 = r0.transactionMutex
            r10.OyIbF7L6XB(r4)
        L_0x009f:
            throw r11
        L_0x00a0:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "StorageConnection has already been disposed."
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.okio.eyd3OXAZgV.Wja3o2vx62(kotlin.jvm.functions.Function3, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void close() {
        this.closed.Wja3o2vx62();
        this.onClose.invoke();
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:70:0x011f */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00cd A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00dc A[SYNTHETIC, Splitter:B:41:0x00dc] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00fc A[SYNTHETIC, Splitter:B:53:0x00fc] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object eyd3OXAZgV(kotlin.jvm.functions.Function2 r11, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof androidx.datastore.core.okio.OkioStorageConnection$writeScope$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            androidx.datastore.core.okio.OkioStorageConnection$writeScope$1 r0 = (androidx.datastore.core.okio.OkioStorageConnection$writeScope$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.datastore.core.okio.OkioStorageConnection$writeScope$1 r0 = new androidx.datastore.core.okio.OkioStorageConnection$writeScope$1
            r0.<init>(r10, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L_0x005d
            if (r2 == r3) goto L_0x0047
            if (r2 != r4) goto L_0x003f
            java.lang.Object r11 = r0.L$3
            oOOO0O0O.o000o0OO.Wja3o2vx62 r11 = (oOOO0O0O.o000o0OO.C1624Wja3o2vx62) r11
            java.lang.Object r1 = r0.L$2
            oOOO0O0O.oO0oooOO.OooOo r1 = (oOOO0O0O.oO0oooOO.C8787OooOo) r1
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r2 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r2
            java.lang.Object r0 = r0.L$0
            androidx.datastore.core.okio.eyd3OXAZgV r0 = (androidx.datastore.core.okio.eyd3OXAZgV) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x003c }
            goto L_0x00d2
        L_0x003c:
            r12 = move-exception
            goto L_0x0103
        L_0x003f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0047:
            java.lang.Object r11 = r0.L$3
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r11 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r11
            java.lang.Object r2 = r0.L$2
            oOOO0O0O.oO0oooOO.OooOo r2 = (oOOO0O0O.oO0oooOO.C8787OooOo) r2
            java.lang.Object r3 = r0.L$1
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            java.lang.Object r6 = r0.L$0
            androidx.datastore.core.okio.eyd3OXAZgV r6 = (androidx.datastore.core.okio.eyd3OXAZgV) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            r12 = r11
            r11 = r3
            goto L_0x008a
        L_0x005d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            oOOO0O0O.o000o0o0.HISPj7KHQ7 r12 = r10.closed
            boolean r12 = r12.HISPj7KHQ7()
            r12 = r12 ^ r3
            if (r12 == 0) goto L_0x0130
            oOOO0O0O.oO0oooOO.OooOo r12 = r10.path
            oOOO0O0O.oO0oooOO.OooOo r2 = r12.BsUTWEAMAI()
            if (r2 == 0) goto L_0x0124
            oOOO0O0O.oO0oooOO.OooO r12 = r10.fileSystem
            r12.eyd3OXAZgV(r2)
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r12 = r10.transactionMutex
            r0.L$0 = r10
            r0.L$1 = r11
            r0.L$2 = r2
            r0.L$3 = r12
            r0.label = r3
            java.lang.Object r3 = r12.Wja3o2vx62(r5, r0)
            if (r3 != r1) goto L_0x0089
            return r1
        L_0x0089:
            r6 = r10
        L_0x008a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x010c }
            r3.<init>()     // Catch:{ all -> 0x010c }
            oOOO0O0O.oO0oooOO.OooOo r7 = r6.path     // Catch:{ all -> 0x010c }
            java.lang.String r7 = r7.eyd3OXAZgV()     // Catch:{ all -> 0x010c }
            r3.append(r7)     // Catch:{ all -> 0x010c }
            java.lang.String r7 = ".tmp"
            r3.append(r7)     // Catch:{ all -> 0x010c }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x010c }
            oOOO0O0O.oO0oooOO.OooOo r2 = r2.cWbN6pumKk(r3)     // Catch:{ all -> 0x010c }
            oOOO0O0O.oO0oooOO.OooO r3 = r6.fileSystem     // Catch:{ IOException -> 0x010e }
            r3.BsUTWEAMAI(r2)     // Catch:{ IOException -> 0x010e }
            androidx.datastore.core.okio.DxDJysLV5r r3 = new androidx.datastore.core.okio.DxDJysLV5r     // Catch:{ IOException -> 0x010e }
            oOOO0O0O.oO0oooOO.OooO r7 = r6.fileSystem     // Catch:{ IOException -> 0x010e }
            oOOO0O0O.o000o0o0.Wja3o2vx62 r8 = r6.serializer     // Catch:{ IOException -> 0x010e }
            java.lang.String r9 = "fileSystem"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r9)     // Catch:{ IOException -> 0x010e }
            java.lang.String r9 = "serializer"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r9)     // Catch:{ IOException -> 0x010e }
            r3.<init>(r7, r2, r8)     // Catch:{ IOException -> 0x010e }
            r0.L$0 = r6     // Catch:{ all -> 0x00fd }
            r0.L$1 = r12     // Catch:{ all -> 0x00fd }
            r0.L$2 = r2     // Catch:{ all -> 0x00fd }
            r0.L$3 = r3     // Catch:{ all -> 0x00fd }
            r0.label = r4     // Catch:{ all -> 0x00fd }
            java.lang.Object r11 = r11.invoke(r3, r0)     // Catch:{ all -> 0x00fd }
            if (r11 != r1) goto L_0x00ce
            return r1
        L_0x00ce:
            r1 = r2
            r11 = r3
            r0 = r6
            r2 = r12
        L_0x00d2:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x003c }
            r11.close()     // Catch:{ all -> 0x00d9 }
            r11 = r5
            goto L_0x00da
        L_0x00d9:
            r11 = move-exception
        L_0x00da:
            if (r11 != 0) goto L_0x00fc
            oOOO0O0O.oO0oooOO.OooO r11 = r0.fileSystem     // Catch:{ IOException -> 0x00ef }
            boolean r11 = r11.cWbN6pumKk(r1)     // Catch:{ IOException -> 0x00ef }
            if (r11 == 0) goto L_0x00f4
            oOOO0O0O.oO0oooOO.OooO r11 = r0.fileSystem     // Catch:{ IOException -> 0x00ef }
            oOOO0O0O.oO0oooOO.OooOo r12 = r0.path     // Catch:{ IOException -> 0x00ef }
            r11.Wja3o2vx62(r1, r12)     // Catch:{ IOException -> 0x00ef }
            goto L_0x00f4
        L_0x00ec:
            r11 = move-exception
            r12 = r2
            goto L_0x0120
        L_0x00ef:
            r11 = move-exception
            r6 = r0
            r12 = r2
            r2 = r1
            goto L_0x010f
        L_0x00f4:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00ec }
            r2.OyIbF7L6XB(r5)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x00fc:
            throw r11     // Catch:{ IOException -> 0x00ef }
        L_0x00fd:
            r11 = move-exception
            r1 = r2
            r0 = r6
            r2 = r12
            r12 = r11
            r11 = r3
        L_0x0103:
            r11.close()     // Catch:{ all -> 0x0107 }
            goto L_0x010b
        L_0x0107:
            r11 = move-exception
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r12, r11)     // Catch:{ IOException -> 0x00ef }
        L_0x010b:
            throw r12     // Catch:{ IOException -> 0x00ef }
        L_0x010c:
            r11 = move-exception
            goto L_0x0120
        L_0x010e:
            r11 = move-exception
        L_0x010f:
            oOOO0O0O.oO0oooOO.OooO r0 = r6.fileSystem     // Catch:{ all -> 0x010c }
            boolean r0 = r0.cWbN6pumKk(r2)     // Catch:{ all -> 0x010c }
            if (r0 == 0) goto L_0x011f
            oOOO0O0O.oO0oooOO.OooO r0 = r6.fileSystem     // Catch:{ IOException -> 0x011f }
            r0.getClass()     // Catch:{ IOException -> 0x011f }
            r0.BsUTWEAMAI(r2)     // Catch:{ IOException -> 0x011f }
        L_0x011f:
            throw r11     // Catch:{ all -> 0x010c }
        L_0x0120:
            r12.OyIbF7L6XB(r5)
            throw r11
        L_0x0124:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "must have a parent path"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L_0x0130:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "StorageConnection has already been disposed."
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.okio.eyd3OXAZgV.eyd3OXAZgV(kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
