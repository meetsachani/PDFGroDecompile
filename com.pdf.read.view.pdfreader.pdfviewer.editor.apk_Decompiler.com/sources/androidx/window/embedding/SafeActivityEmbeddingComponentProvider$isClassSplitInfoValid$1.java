package androidx.window.embedding;

import androidx.window.extensions.embedding.ActivityStack;
import androidx.window.extensions.embedding.SplitInfo;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SafeActivityEmbeddingComponentProvider$isClassSplitInfoValid$1 extends Lambda implements Function0<Boolean> {
    public static final SafeActivityEmbeddingComponentProvider$isClassSplitInfoValid$1 INSTANCE = new SafeActivityEmbeddingComponentProvider$isClassSplitInfoValid$1();

    public SafeActivityEmbeddingComponentProvider$isClassSplitInfoValid$1() {
        super(0);
    }

    public final Boolean invoke() {
        boolean z;
        Class<SplitInfo> cls = SplitInfo.class;
        Method method = cls.getMethod("getPrimaryActivityStack", (Class[]) null);
        Method method2 = cls.getMethod("getSecondaryActivityStack", (Class[]) null);
        Method method3 = cls.getMethod("getSplitRatio", (Class[]) null);
        C8255OooO0o0.OooOO0o(method, "getPrimaryActivityStackMethod");
        if (C5505OooOOO0.o0OOO0o(method) && C5505OooOOO0.Ooooooo(ActivityStack.class, method)) {
            C8255OooO0o0.OooOO0o(method2, "getSecondaryActivityStackMethod");
            if (C5505OooOOO0.o0OOO0o(method2) && C5505OooOOO0.Ooooooo(ActivityStack.class, method2)) {
                C8255OooO0o0.OooOO0o(method3, "getSplitRatioMethod");
                if (C5505OooOOO0.o0OOO0o(method3) && C5505OooOOO0.Ooooooo(Float.TYPE, method3)) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
