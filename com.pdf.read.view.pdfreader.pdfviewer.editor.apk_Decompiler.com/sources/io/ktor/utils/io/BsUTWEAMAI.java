package io.ktor.utils.io;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import org.jetbrains.annotations.NotNull;

public abstract class BsUTWEAMAI {
    @NotNull
    private static final ReentrantReadWriteLock cacheLock = new ReentrantReadWriteLock();
    @NotNull
    private static final WeakHashMap<Class<? extends Throwable>, Function1<Throwable, Throwable>> exceptionCtors = new WeakHashMap<>();
    private static final int throwableFields = HISPj7KHQ7(Throwable.class, -1);

    public static final int HISPj7KHQ7(Class cls, int i) {
        Integer num;
        C8256OooO0oO.Wja3o2vx62(cls);
        int i2 = 0;
        do {
            try {
                Field[] declaredFields = cls.getDeclaredFields();
                C8255OooO0o0.OooOO0o(declaredFields, "declaredFields");
                int length = declaredFields.length;
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    if (!Modifier.isStatic(declaredFields[i4].getModifiers())) {
                        i3++;
                    }
                }
                i2 += i3;
                cls = cls.getSuperclass();
            } catch (Throwable th) {
                num = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
            }
        } while (cls != null);
        num = Result.m4391constructorimpl(Integer.valueOf(i2));
        Integer valueOf = Integer.valueOf(i);
        if (Result.m4397isFailureimpl(num)) {
            num = valueOf;
        }
        return ((Number) num).intValue();
    }

    /*  JADX ERROR: StackOverflow in pass: MarkFinallyVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    public static final java.lang.Throwable Wja3o2vx62(java.lang.Throwable r10, java.lang.Throwable r11) {
        /*
            r0 = 1
            java.lang.String r1 = "exception"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r1)
            java.lang.String r1 = "cause"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r1)
            boolean r1 = r10 instanceof oOOO0O0O.oO0oOoO0.C8359OooOOOO
            r2 = 0
            if (r1 == 0) goto L_0x002f
            oOOO0O0O.oO0oOoO0.OooOOOO r10 = (oOOO0O0O.oO0oOoO0.C8359OooOOOO) r10     // Catch:{ all -> 0x001b }
            java.lang.Throwable r10 = r10.createCopy()     // Catch:{ all -> 0x001b }
            java.lang.Object r10 = kotlin.Result.m4391constructorimpl(r10)     // Catch:{ all -> 0x001b }
            goto L_0x0024
        L_0x001b:
            r10 = move-exception
            kotlin.Result$Failure r10 = kotlin.Wja3o2vx62.HISPj7KHQ7(r10)
            java.lang.Object r10 = kotlin.Result.m4391constructorimpl(r10)
        L_0x0024:
            boolean r11 = kotlin.Result.m4397isFailureimpl(r10)
            if (r11 == 0) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r2 = r10
        L_0x002c:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            return r2
        L_0x002f:
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = cacheLock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r3 = r1.readLock()
            r3.lock()
            java.util.WeakHashMap<java.lang.Class<? extends java.lang.Throwable>, kotlin.jvm.functions.Function1<java.lang.Throwable, java.lang.Throwable>> r4 = exceptionCtors     // Catch:{ all -> 0x0180 }
            java.lang.Class r5 = r10.getClass()     // Catch:{ all -> 0x0180 }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ all -> 0x0180 }
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4     // Catch:{ all -> 0x0180 }
            r3.unlock()
            if (r4 == 0) goto L_0x0050
            java.lang.Object r10 = r4.invoke(r10)
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            return r10
        L_0x0050:
            int r3 = throwableFields
            java.lang.Class r4 = r10.getClass()
            r5 = 0
            int r4 = HISPj7KHQ7(r4, r5)
            if (r3 == r4) goto L_0x00a0
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r11 = r1.readLock()
            int r3 = r1.getWriteHoldCount()
            if (r3 != 0) goto L_0x006c
            int r3 = r1.getReadHoldCount()
            goto L_0x006d
        L_0x006c:
            r3 = r5
        L_0x006d:
            r4 = r5
        L_0x006e:
            if (r4 >= r3) goto L_0x0075
            r11.unlock()
            int r4 = r4 + r0
            goto L_0x006e
        L_0x0075:
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r1 = r1.writeLock()
            r1.lock()
            java.util.WeakHashMap<java.lang.Class<? extends java.lang.Throwable>, kotlin.jvm.functions.Function1<java.lang.Throwable, java.lang.Throwable>> r4 = exceptionCtors     // Catch:{ all -> 0x0094 }
            java.lang.Class r10 = r10.getClass()     // Catch:{ all -> 0x0094 }
            io.ktor.utils.io.ExceptionUtilsJvmKt$tryCopyException$4$1 r6 = io.ktor.utils.io.ExceptionUtilsJvmKt$tryCopyException$4$1.INSTANCE     // Catch:{ all -> 0x0094 }
            r4.put(r10, r6)     // Catch:{ all -> 0x0094 }
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0094 }
        L_0x0089:
            if (r5 >= r3) goto L_0x0090
            r11.lock()
            int r5 = r5 + r0
            goto L_0x0089
        L_0x0090:
            r1.unlock()
            return r2
        L_0x0094:
            r10 = move-exception
        L_0x0095:
            if (r5 >= r3) goto L_0x009c
            r11.lock()
            int r5 = r5 + r0
            goto L_0x0095
        L_0x009c:
            r1.unlock()
            throw r10
        L_0x00a0:
            java.lang.Class r1 = r10.getClass()
            java.lang.reflect.Constructor[] r1 = r1.getConstructors()
            java.lang.String r3 = "exception.javaClass.constructors"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r3)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB
            r4 = 27
            r3.<init>(r4)
            int r4 = r1.length
            if (r4 != 0) goto L_0x00b8
            goto L_0x00c8
        L_0x00b8:
            int r4 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String r4 = "copyOf(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r4)
            int r4 = r1.length
            if (r4 <= r0) goto L_0x00c8
            java.util.Arrays.sort(r1, r3)
        L_0x00c8:
            java.util.List r1 = oOOO0O0O.oO0oO0.C8179OooO0oO.OoooOo0(r1)
            java.util.Iterator r1 = r1.iterator()
            r3 = r2
        L_0x00d1:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x012d
            java.lang.Object r3 = r1.next()
            java.lang.reflect.Constructor r3 = (java.lang.reflect.Constructor) r3
            java.lang.String r4 = "constructor"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r4)
            java.lang.Class[] r4 = r3.getParameterTypes()
            int r6 = r4.length
            if (r6 == 0) goto L_0x0125
            java.lang.Class<java.lang.Throwable> r7 = java.lang.Throwable.class
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            if (r6 == r0) goto L_0x010b
            r9 = 2
            if (r6 == r9) goto L_0x00f4
        L_0x00f2:
            r3 = r2
            goto L_0x012b
        L_0x00f4:
            r6 = r4[r5]
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r8)
            if (r6 == 0) goto L_0x00f2
            r4 = r4[r0]
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r7)
            if (r4 == 0) goto L_0x00f2
            io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$1 r4 = new io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$1
            r4.<init>(r3)
        L_0x0109:
            r3 = r4
            goto L_0x012b
        L_0x010b:
            r4 = r4[r5]
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r7)
            if (r6 == 0) goto L_0x0119
            io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$2 r4 = new io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$2
            r4.<init>(r3)
            goto L_0x0109
        L_0x0119:
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r8)
            if (r4 == 0) goto L_0x00f2
            io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$3 r4 = new io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$3
            r4.<init>(r3)
            goto L_0x0109
        L_0x0125:
            io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$4 r4 = new io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$4
            r4.<init>(r3)
            goto L_0x0109
        L_0x012b:
            if (r3 == 0) goto L_0x00d1
        L_0x012d:
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = cacheLock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r4 = r1.readLock()
            int r6 = r1.getWriteHoldCount()
            if (r6 != 0) goto L_0x013e
            int r6 = r1.getReadHoldCount()
            goto L_0x013f
        L_0x013e:
            r6 = r5
        L_0x013f:
            r7 = r5
        L_0x0140:
            if (r7 >= r6) goto L_0x0147
            r4.unlock()
            int r7 = r7 + r0
            goto L_0x0140
        L_0x0147:
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r1 = r1.writeLock()
            r1.lock()
            java.util.WeakHashMap<java.lang.Class<? extends java.lang.Throwable>, kotlin.jvm.functions.Function1<java.lang.Throwable, java.lang.Throwable>> r7 = exceptionCtors     // Catch:{ all -> 0x0159 }
            java.lang.Class r10 = r10.getClass()     // Catch:{ all -> 0x0159 }
            if (r3 != 0) goto L_0x015b
            io.ktor.utils.io.ExceptionUtilsJvmKt$tryCopyException$5$1 r8 = io.ktor.utils.io.ExceptionUtilsJvmKt$tryCopyException$5$1.INSTANCE     // Catch:{ all -> 0x0159 }
            goto L_0x015c
        L_0x0159:
            r10 = move-exception
            goto L_0x0175
        L_0x015b:
            r8 = r3
        L_0x015c:
            r7.put(r10, r8)     // Catch:{ all -> 0x0159 }
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0159 }
        L_0x0161:
            if (r5 >= r6) goto L_0x0168
            r4.lock()
            int r5 = r5 + r0
            goto L_0x0161
        L_0x0168:
            r1.unlock()
            if (r3 == 0) goto L_0x0174
            java.lang.Object r10 = r3.invoke(r11)
            r2 = r10
            java.lang.Throwable r2 = (java.lang.Throwable) r2
        L_0x0174:
            return r2
        L_0x0175:
            if (r5 >= r6) goto L_0x017c
            r4.lock()
            int r5 = r5 + r0
            goto L_0x0175
        L_0x017c:
            r1.unlock()
            throw r10
        L_0x0180:
            r10 = move-exception
            r3.unlock()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.BsUTWEAMAI.Wja3o2vx62(java.lang.Throwable, java.lang.Throwable):java.lang.Throwable");
    }
}
