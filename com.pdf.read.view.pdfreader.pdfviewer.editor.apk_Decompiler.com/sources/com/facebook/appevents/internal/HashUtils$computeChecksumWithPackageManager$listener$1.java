package com.facebook.appevents.internal;

import android.util.Log;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HashUtils$computeChecksumWithPackageManager$listener$1 implements InvocationHandler {
    public final /* synthetic */ Condition DxDJysLV5r;
    public final /* synthetic */ Object HISPj7KHQ7;
    public final /* synthetic */ Ref$ObjectRef Wja3o2vx62;
    public final /* synthetic */ ReentrantLock eyd3OXAZgV;

    public HashUtils$computeChecksumWithPackageManager$listener$1(Object obj, Ref$ObjectRef ref$ObjectRef, ReentrantLock reentrantLock, Condition condition) {
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = ref$ObjectRef;
        this.eyd3OXAZgV = reentrantLock;
        this.DxDJysLV5r = condition;
    }

    @Nullable
    public Object invoke(@Nullable Object obj, @NotNull Method method, @NotNull Object[] objArr) {
        ReentrantLock reentrantLock = this.eyd3OXAZgV;
        C8255OooO0o0.OooOOO0(method, "method");
        C8255OooO0o0.OooOOO0(objArr, "objects");
        try {
            if (C8255OooO0o0.OooO0o(method.getName(), "onChecksumsReady") && objArr.length == 1) {
                List list = objArr[0];
                if (list instanceof List) {
                    C8255OooO0o0.OooOO0O(list, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    for (Object next : list) {
                        if (next != null) {
                            Method method2 = next.getClass().getMethod("getSplitName", (Class[]) null);
                            C8255OooO0o0.OooOO0o(method2, "c.javaClass.getMethod(\"getSplitName\")");
                            Method method3 = next.getClass().getMethod("getType", (Class[]) null);
                            C8255OooO0o0.OooOO0o(method3, "c.javaClass.getMethod(\"getType\")");
                            if (method2.invoke(next, (Object[]) null) == null && C8255OooO0o0.OooO0o(method3.invoke(next, (Object[]) null), this.HISPj7KHQ7)) {
                                Method method4 = next.getClass().getMethod("getValue", (Class[]) null);
                                C8255OooO0o0.OooOO0o(method4, "c.javaClass.getMethod(\"getValue\")");
                                Object invoke = method4.invoke(next, (Object[]) null);
                                C8255OooO0o0.OooOO0O(invoke, "null cannot be cast to non-null type kotlin.ByteArray");
                                this.Wja3o2vx62.element = new BigInteger(1, (byte[]) invoke).toString(16);
                                reentrantLock.lock();
                                this.DxDJysLV5r.signalAll();
                                reentrantLock.unlock();
                                return null;
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Log.d(HashUtils.TAG, "Can't fetch checksum.", th);
        }
        return null;
    }
}
