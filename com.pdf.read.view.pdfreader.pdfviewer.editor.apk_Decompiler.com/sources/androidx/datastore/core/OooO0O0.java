package androidx.datastore.core;

import com.ironsource.vc;
import oOOO0O0O.o000o0OO.C1608HISPj7KHQ7;
import oOOO0O0O.o000o0OO.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8493OoooOOo;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooO0O0 implements OooO0o {
    private final String filePath;
    private final C8593HISPj7KHQ7 mutex = C8596eyd3OXAZgV.HISPj7KHQ7();
    private final C8507R7N8DF4OVS updateNotifications = new C8493OoooOOo(new SingleProcessCoordinator$updateNotifications$1((C9872eyd3OXAZgV<? super SingleProcessCoordinator$updateNotifications$1>) null));
    private final C1608HISPj7KHQ7 version = new C1608HISPj7KHQ7();

    public OooO0O0(String str) {
        C8255OooO0o0.OooOOO0(str, vc.c.c);
        this.filePath = str;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object BsUTWEAMAI(kotlin.jvm.functions.Function2 r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof androidx.datastore.core.SingleProcessCoordinator$tryLock$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            androidx.datastore.core.SingleProcessCoordinator$tryLock$1 r0 = (androidx.datastore.core.SingleProcessCoordinator$tryLock$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.datastore.core.SingleProcessCoordinator$tryLock$1 r0 = new androidx.datastore.core.SingleProcessCoordinator$tryLock$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            boolean r7 = r0.Z$0
            java.lang.Object r0 = r0.L$0
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r0 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ all -> 0x002e }
            goto L_0x0055
        L_0x002e:
            r8 = move-exception
            goto L_0x005f
        L_0x0030:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0038:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r8 = r6.mutex
            boolean r2 = r8.eyd3OXAZgV(r4)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)     // Catch:{ all -> 0x005b }
            r0.L$0 = r8     // Catch:{ all -> 0x005b }
            r0.Z$0 = r2     // Catch:{ all -> 0x005b }
            r0.label = r3     // Catch:{ all -> 0x005b }
            java.lang.Object r7 = r7.invoke(r5, r0)     // Catch:{ all -> 0x005b }
            if (r7 != r1) goto L_0x0052
            return r1
        L_0x0052:
            r0 = r8
            r8 = r7
            r7 = r2
        L_0x0055:
            if (r7 == 0) goto L_0x005a
            r0.OyIbF7L6XB(r4)
        L_0x005a:
            return r8
        L_0x005b:
            r7 = move-exception
            r0 = r8
            r8 = r7
            r7 = r2
        L_0x005f:
            if (r7 == 0) goto L_0x0064
            r0.OyIbF7L6XB(r4)
        L_0x0064:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.OooO0O0.BsUTWEAMAI(kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C8507R7N8DF4OVS DxDJysLV5r() {
        return this.updateNotifications;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0065 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(kotlin.jvm.functions.Function1 r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof androidx.datastore.core.SingleProcessCoordinator$lock$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            androidx.datastore.core.SingleProcessCoordinator$lock$1 r0 = (androidx.datastore.core.SingleProcessCoordinator$lock$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.datastore.core.SingleProcessCoordinator$lock$1 r0 = new androidx.datastore.core.SingleProcessCoordinator$lock$1
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0047
            if (r2 == r4) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r8 = r0.L$0
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r8 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x002f }
            goto L_0x0069
        L_0x002f:
            r9 = move-exception
            goto L_0x0071
        L_0x0031:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0039:
            java.lang.Object r8 = r0.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r8 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r8
            java.lang.Object r2 = r0.L$0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            r9 = r8
            r8 = r2
            goto L_0x0059
        L_0x0047:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r9 = r7.mutex
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r2 = r9.Wja3o2vx62(r5, r0)
            if (r2 != r1) goto L_0x0059
            return r1
        L_0x0059:
            r0.L$0 = r9     // Catch:{ all -> 0x006d }
            r0.L$1 = r5     // Catch:{ all -> 0x006d }
            r0.label = r3     // Catch:{ all -> 0x006d }
            java.lang.Object r8 = r8.invoke(r0)     // Catch:{ all -> 0x006d }
            if (r8 != r1) goto L_0x0066
            return r1
        L_0x0066:
            r6 = r9
            r9 = r8
            r8 = r6
        L_0x0069:
            r8.OyIbF7L6XB(r5)
            return r9
        L_0x006d:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L_0x0071:
            r8.OyIbF7L6XB(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.OooO0O0.HISPj7KHQ7(kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object Wja3o2vx62(C9872eyd3OXAZgV eyd3oxazgv) {
        return new Integer(this.version.DxDJysLV5r());
    }

    public final Object eyd3OXAZgV(C9872eyd3OXAZgV eyd3oxazgv) {
        return new Integer(this.version.Wja3o2vx62());
    }
}
