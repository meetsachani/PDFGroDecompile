package androidx.datastore.core;

import java.io.File;
import java.io.IOException;
import kotlin.HISPj7KHQ7;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.o000o0OO.C1616OooOO0o;
import oOOO0O0O.o000o0OO.OooO;
import oOOO0O0O.o000o0OO.OooO0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8443DxDJysLV5r;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class SJowARcXwM implements OooO0o {
    /* access modifiers changed from: private */
    public static final String DEADLOCK_ERROR_MESSAGE = "Resource deadlock would occur";
    public static final cWbN6pumKk HISPj7KHQ7 = new Object();
    /* access modifiers changed from: private */
    public static final long INITIAL_WAIT_MILLIS = 10;
    /* access modifiers changed from: private */
    public static final long MAX_WAIT_MILLIS = 60000;
    private final String LOCK_ERROR_MESSAGE = "fcntl failed: EAGAIN";
    /* access modifiers changed from: private */
    public final String LOCK_SUFFIX = ".lock";
    /* access modifiers changed from: private */
    public final String VERSION_SUFFIX = ".version";
    private final C9869SJowARcXwM context;
    private final File file;
    private final C8593HISPj7KHQ7 inMemoryMutex = C8596eyd3OXAZgV.HISPj7KHQ7();
    private final C8218SJowARcXwM lazySharedCounter = HISPj7KHQ7.Wja3o2vx62(new MultiProcessCoordinator$lazySharedCounter$1(this));
    private final C8218SJowARcXwM lockFile$delegate = HISPj7KHQ7.Wja3o2vx62(new MultiProcessCoordinator$lockFile$2(this));
    private final C8507R7N8DF4OVS updateNotifications;

    public SJowARcXwM(C9869SJowARcXwM sJowARcXwM, File file2) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        C8255OooO0o0.OooOOO0(file2, "file");
        this.context = sJowARcXwM;
        this.file = file2;
        int i = OooO.HISPj7KHQ7;
        this.updateNotifications = new C8443DxDJysLV5r(new MulticastFileObserver$Companion$observe$1(file2, (C9872eyd3OXAZgV<? super MulticastFileObserver$Companion$observe$1>) null), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static final void R7N8DF4OVS(SJowARcXwM sJowARcXwM, File file2) {
        sJowARcXwM.getClass();
        File parentFile = file2.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                throw new IOException("Unable to create parent directories of " + file2);
            }
        }
        if (!file2.exists()) {
            file2.createNewFile();
        }
    }

    public static final File cWbN6pumKk(SJowARcXwM sJowARcXwM, String str) {
        sJowARcXwM.getClass();
        return new File(sJowARcXwM.file.getAbsolutePath() + str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00e5 A[SYNTHETIC, Splitter:B:60:0x00e5] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object BsUTWEAMAI(kotlin.jvm.functions.Function2 r19, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r20) {
        /*
            r18 = this;
            r1 = r18
            r2 = r19
            r0 = r20
            boolean r3 = r0 instanceof androidx.datastore.core.MultiProcessCoordinator$tryLock$1
            if (r3 == 0) goto L_0x0019
            r3 = r0
            androidx.datastore.core.MultiProcessCoordinator$tryLock$1 r3 = (androidx.datastore.core.MultiProcessCoordinator$tryLock$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001e
        L_0x0019:
            androidx.datastore.core.MultiProcessCoordinator$tryLock$1 r3 = new androidx.datastore.core.MultiProcessCoordinator$tryLock$1
            r3.<init>(r1, r0)
        L_0x001e:
            java.lang.Object r0 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L_0x0058
            if (r5 == r7) goto L_0x004b
            if (r5 != r6) goto L_0x0043
            boolean r2 = r3.Z$0
            java.lang.Object r4 = r3.L$2
            java.nio.channels.FileLock r4 = (java.nio.channels.FileLock) r4
            java.lang.Object r5 = r3.L$1
            java.io.Closeable r5 = (java.io.Closeable) r5
            java.lang.Object r3 = r3.L$0
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r3 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0040 }
            goto L_0x00e3
        L_0x0040:
            r0 = move-exception
            goto L_0x00fc
        L_0x0043:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x004b:
            boolean r2 = r3.Z$0
            java.lang.Object r3 = r3.L$0
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r3 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0055 }
            goto L_0x0074
        L_0x0055:
            r0 = move-exception
            goto L_0x0109
        L_0x0058:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r5 = r1.inMemoryMutex
            boolean r9 = r5.eyd3OXAZgV(r8)
            if (r9 != 0) goto L_0x007f
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x007a }
            r3.L$0 = r5     // Catch:{ all -> 0x007a }
            r3.Z$0 = r9     // Catch:{ all -> 0x007a }
            r3.label = r7     // Catch:{ all -> 0x007a }
            java.lang.Object r0 = r2.invoke(r0, r3)     // Catch:{ all -> 0x007a }
            if (r0 != r4) goto L_0x0072
            return r4
        L_0x0072:
            r3 = r5
            r2 = r9
        L_0x0074:
            if (r2 == 0) goto L_0x0079
            r3.OyIbF7L6XB(r8)
        L_0x0079:
            return r0
        L_0x007a:
            r0 = move-exception
            r3 = r5
            r2 = r9
            goto L_0x0109
        L_0x007f:
            java.io.FileInputStream r10 = new java.io.FileInputStream     // Catch:{ all -> 0x007a }
            oOOO0O0O.oO0oO00o.SJowARcXwM r0 = r1.lockFile$delegate     // Catch:{ all -> 0x007a }
            java.lang.Object r0 = r0.getValue()     // Catch:{ all -> 0x007a }
            java.io.File r0 = (java.io.File) r0     // Catch:{ all -> 0x007a }
            r10.<init>(r0)     // Catch:{ all -> 0x007a }
            r11 = 0
            java.nio.channels.FileChannel r12 = r10.getChannel()     // Catch:{ IOException -> 0x00a7 }
            r17 = 1
            r13 = 0
            r15 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.nio.channels.FileLock r0 = r12.tryLock(r13, r15, r17)     // Catch:{ IOException -> 0x00a7 }
            r12 = r0
            goto L_0x00c6
        L_0x00a0:
            r0 = move-exception
            r3 = r5
            r4 = r8
            r2 = r9
            r5 = r10
            goto L_0x00fc
        L_0x00a7:
            r0 = move-exception
            java.lang.String r12 = r0.getMessage()     // Catch:{ all -> 0x00a0 }
            if (r12 == 0) goto L_0x00b7
            java.lang.String r13 = r1.LOCK_ERROR_MESSAGE     // Catch:{ all -> 0x00a0 }
            boolean r12 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r12, r13, r11)     // Catch:{ all -> 0x00a0 }
            if (r12 != r7) goto L_0x00b7
            goto L_0x00c5
        L_0x00b7:
            java.lang.String r12 = r0.getMessage()     // Catch:{ all -> 0x00a0 }
            if (r12 == 0) goto L_0x00fb
            java.lang.String r13 = DEADLOCK_ERROR_MESSAGE     // Catch:{ all -> 0x00a0 }
            boolean r12 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r12, r13, r11)     // Catch:{ all -> 0x00a0 }
            if (r12 != r7) goto L_0x00fb
        L_0x00c5:
            r12 = r8
        L_0x00c6:
            if (r12 == 0) goto L_0x00c9
            goto L_0x00ca
        L_0x00c9:
            r7 = r11
        L_0x00ca:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)     // Catch:{ all -> 0x00f5 }
            r3.L$0 = r5     // Catch:{ all -> 0x00f5 }
            r3.L$1 = r10     // Catch:{ all -> 0x00f5 }
            r3.L$2 = r12     // Catch:{ all -> 0x00f5 }
            r3.Z$0 = r9     // Catch:{ all -> 0x00f5 }
            r3.label = r6     // Catch:{ all -> 0x00f5 }
            java.lang.Object r0 = r2.invoke(r0, r3)     // Catch:{ all -> 0x00f5 }
            if (r0 != r4) goto L_0x00df
            return r4
        L_0x00df:
            r3 = r5
            r2 = r9
            r5 = r10
            r4 = r12
        L_0x00e3:
            if (r4 == 0) goto L_0x00ec
            r4.release()     // Catch:{ all -> 0x00e9 }
            goto L_0x00ec
        L_0x00e9:
            r0 = move-exception
            r4 = r0
            goto L_0x0102
        L_0x00ec:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r5, r8)     // Catch:{ all -> 0x0055 }
            if (r2 == 0) goto L_0x00f4
            r3.OyIbF7L6XB(r8)
        L_0x00f4:
            return r0
        L_0x00f5:
            r0 = move-exception
            r3 = r5
            r2 = r9
            r5 = r10
            r4 = r12
            goto L_0x00fc
        L_0x00fb:
            throw r0     // Catch:{ all -> 0x00a0 }
        L_0x00fc:
            if (r4 == 0) goto L_0x0101
            r4.release()     // Catch:{ all -> 0x00e9 }
        L_0x0101:
            throw r0     // Catch:{ all -> 0x00e9 }
        L_0x0102:
            throw r4     // Catch:{ all -> 0x0103 }
        L_0x0103:
            r0 = move-exception
            r6 = r0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r5, r4)     // Catch:{ all -> 0x0055 }
            throw r6     // Catch:{ all -> 0x0055 }
        L_0x0109:
            if (r2 == 0) goto L_0x010e
            r3.OyIbF7L6XB(r8)
        L_0x010e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.SJowARcXwM.BsUTWEAMAI(kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C8507R7N8DF4OVS DxDJysLV5r() {
        return this.updateNotifications;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a0 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00b6 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00bd A[SYNTHETIC, Splitter:B:43:0x00bd] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00db A[SYNTHETIC, Splitter:B:58:0x00db] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(kotlin.jvm.functions.Function1 r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof androidx.datastore.core.MultiProcessCoordinator$lock$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            androidx.datastore.core.MultiProcessCoordinator$lock$1 r0 = (androidx.datastore.core.MultiProcessCoordinator$lock$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.datastore.core.MultiProcessCoordinator$lock$1 r0 = new androidx.datastore.core.MultiProcessCoordinator$lock$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x006e
            if (r2 == r5) goto L_0x005c
            if (r2 == r4) goto L_0x0046
            if (r2 != r3) goto L_0x003e
            java.lang.Object r9 = r0.L$2
            java.nio.channels.FileLock r9 = (java.nio.channels.FileLock) r9
            java.lang.Object r1 = r0.L$1
            java.io.Closeable r1 = (java.io.Closeable) r1
            java.lang.Object r0 = r0.L$0
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r0 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x003b }
            goto L_0x00bb
        L_0x003b:
            r10 = move-exception
            goto L_0x00d9
        L_0x003e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0046:
            java.lang.Object r9 = r0.L$2
            java.io.Closeable r9 = (java.io.Closeable) r9
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r2 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r2
            java.lang.Object r4 = r0.L$0
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x0056 }
            goto L_0x00a6
        L_0x0056:
            r10 = move-exception
            r1 = r9
            r0 = r2
        L_0x0059:
            r9 = r6
            goto L_0x00d9
        L_0x005c:
            java.lang.Object r9 = r0.L$2
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r9 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r9
            java.lang.Object r2 = r0.L$1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            java.lang.Object r5 = r0.L$0
            androidx.datastore.core.SJowARcXwM r5 = (androidx.datastore.core.SJowARcXwM) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r10 = r9
            r9 = r2
            goto L_0x0083
        L_0x006e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r10 = r8.inMemoryMutex
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r10
            r0.label = r5
            java.lang.Object r2 = r10.Wja3o2vx62(r6, r0)
            if (r2 != r1) goto L_0x0082
            return r1
        L_0x0082:
            r5 = r8
        L_0x0083:
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ all -> 0x00e5 }
            oOOO0O0O.oO0oO00o.SJowARcXwM r5 = r5.lockFile$delegate     // Catch:{ all -> 0x00e5 }
            java.lang.Object r5 = r5.getValue()     // Catch:{ all -> 0x00e5 }
            java.io.File r5 = (java.io.File) r5     // Catch:{ all -> 0x00e5 }
            r2.<init>(r5)     // Catch:{ all -> 0x00e5 }
            androidx.datastore.core.cWbN6pumKk r5 = HISPj7KHQ7     // Catch:{ all -> 0x00d4 }
            r0.L$0 = r9     // Catch:{ all -> 0x00d4 }
            r0.L$1 = r10     // Catch:{ all -> 0x00d4 }
            r0.L$2 = r2     // Catch:{ all -> 0x00d4 }
            r0.label = r4     // Catch:{ all -> 0x00d4 }
            java.lang.Object r4 = androidx.datastore.core.cWbN6pumKk.HISPj7KHQ7(r5, r2, r0)     // Catch:{ all -> 0x00d4 }
            if (r4 != r1) goto L_0x00a1
            return r1
        L_0x00a1:
            r7 = r4
            r4 = r9
            r9 = r2
            r2 = r10
            r10 = r7
        L_0x00a6:
            java.nio.channels.FileLock r10 = (java.nio.channels.FileLock) r10     // Catch:{ all -> 0x0056 }
            r0.L$0 = r2     // Catch:{ all -> 0x00ce }
            r0.L$1 = r9     // Catch:{ all -> 0x00ce }
            r0.L$2 = r10     // Catch:{ all -> 0x00ce }
            r0.label = r3     // Catch:{ all -> 0x00ce }
            java.lang.Object r0 = r4.invoke(r0)     // Catch:{ all -> 0x00ce }
            if (r0 != r1) goto L_0x00b7
            return r1
        L_0x00b7:
            r1 = r9
            r9 = r10
            r10 = r0
            r0 = r2
        L_0x00bb:
            if (r9 == 0) goto L_0x00c4
            r9.release()     // Catch:{ all -> 0x00c1 }
            goto L_0x00c4
        L_0x00c1:
            r9 = move-exception
            r10 = r0
            goto L_0x00df
        L_0x00c4:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r6)     // Catch:{ all -> 0x00cb }
            r0.OyIbF7L6XB(r6)
            return r10
        L_0x00cb:
            r9 = move-exception
            r10 = r0
            goto L_0x00e6
        L_0x00ce:
            r0 = move-exception
            r1 = r9
            r9 = r10
            r10 = r0
            r0 = r2
            goto L_0x00d9
        L_0x00d4:
            r9 = move-exception
            r0 = r10
            r1 = r2
            r10 = r9
            goto L_0x0059
        L_0x00d9:
            if (r9 == 0) goto L_0x00de
            r9.release()     // Catch:{ all -> 0x00c1 }
        L_0x00de:
            throw r10     // Catch:{ all -> 0x00c1 }
        L_0x00df:
            throw r9     // Catch:{ all -> 0x00e0 }
        L_0x00e0:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r9)     // Catch:{ all -> 0x00e5 }
            throw r0     // Catch:{ all -> 0x00e5 }
        L_0x00e5:
            r9 = move-exception
        L_0x00e6:
            r10.OyIbF7L6XB(r6)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.SJowARcXwM.HISPj7KHQ7(kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C1616OooOO0o OooO0Oo() {
        return (C1616OooOO0o) this.lazySharedCounter.getValue();
    }

    public final Object Wja3o2vx62(C9872eyd3OXAZgV eyd3oxazgv) {
        return this.lazySharedCounter.isInitialized() ? new Integer(OooO0Oo().eyd3OXAZgV()) : kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(this.context, new MultiProcessCoordinator$incrementAndGetVersion$$inlined$withLazyCounter$1(this, (C9872eyd3OXAZgV) null), eyd3oxazgv);
    }

    public final Object eyd3OXAZgV(C9872eyd3OXAZgV eyd3oxazgv) {
        return this.lazySharedCounter.isInitialized() ? new Integer(OooO0Oo().Wja3o2vx62()) : kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(this.context, new MultiProcessCoordinator$getVersion$$inlined$withLazyCounter$1(this, (C9872eyd3OXAZgV) null), eyd3oxazgv);
    }
}
