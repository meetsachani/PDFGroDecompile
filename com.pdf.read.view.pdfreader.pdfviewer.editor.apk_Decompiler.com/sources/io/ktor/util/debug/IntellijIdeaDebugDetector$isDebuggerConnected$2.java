package io.ktor.util.debug;

import java.lang.management.ManagementFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

final class IntellijIdeaDebugDetector$isDebuggerConnected$2 extends Lambda implements Function0<Boolean> {
    public static final IntellijIdeaDebugDetector$isDebuggerConnected$2 INSTANCE = new IntellijIdeaDebugDetector$isDebuggerConnected$2();

    public IntellijIdeaDebugDetector$isDebuggerConnected$2() {
        super(0);
    }

    @NotNull
    public final Boolean invoke() {
        boolean z;
        try {
            z = OooOO0.o0Oo0oo(ManagementFactory.getRuntimeMXBean().getInputArguments().toString(), "jdwp", false);
        } catch (Throwable unused) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
