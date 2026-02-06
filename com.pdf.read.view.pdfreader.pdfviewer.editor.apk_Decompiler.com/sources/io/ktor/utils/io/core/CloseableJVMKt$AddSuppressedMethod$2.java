package io.ktor.utils.io.core;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

final class CloseableJVMKt$AddSuppressedMethod$2 extends Lambda implements Function0<Method> {
    public static final CloseableJVMKt$AddSuppressedMethod$2 INSTANCE = new CloseableJVMKt$AddSuppressedMethod$2();

    public CloseableJVMKt$AddSuppressedMethod$2() {
        super(0);
    }

    @Nullable
    public final Method invoke() {
        Class<Throwable> cls = Throwable.class;
        try {
            return cls.getMethod("addSuppressed", new Class[]{cls});
        } catch (Throwable unused) {
            return null;
        }
    }
}
