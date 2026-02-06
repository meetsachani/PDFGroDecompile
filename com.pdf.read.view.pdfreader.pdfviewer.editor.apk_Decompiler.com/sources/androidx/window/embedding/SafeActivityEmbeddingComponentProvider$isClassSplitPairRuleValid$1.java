package androidx.window.embedding;

import androidx.window.extensions.embedding.SplitPairRule;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SafeActivityEmbeddingComponentProvider$isClassSplitPairRuleValid$1 extends Lambda implements Function0<Boolean> {
    public static final SafeActivityEmbeddingComponentProvider$isClassSplitPairRuleValid$1 INSTANCE = new SafeActivityEmbeddingComponentProvider$isClassSplitPairRuleValid$1();

    public SafeActivityEmbeddingComponentProvider$isClassSplitPairRuleValid$1() {
        super(0);
    }

    public final Boolean invoke() {
        boolean z;
        Class<SplitPairRule> cls = SplitPairRule.class;
        Method method = cls.getMethod("getFinishPrimaryWithSecondary", (Class[]) null);
        Method method2 = cls.getMethod("getFinishSecondaryWithPrimary", (Class[]) null);
        Method method3 = cls.getMethod("shouldClearTop", (Class[]) null);
        C8255OooO0o0.OooOO0o(method, "getFinishPrimaryWithSecondaryMethod");
        if (C5505OooOOO0.o0OOO0o(method)) {
            Class cls2 = Integer.TYPE;
            if (C5505OooOOO0.Ooooooo(cls2, method)) {
                C8255OooO0o0.OooOO0o(method2, "getFinishSecondaryWithPrimaryMethod");
                if (C5505OooOOO0.o0OOO0o(method2) && C5505OooOOO0.Ooooooo(cls2, method2)) {
                    C8255OooO0o0.OooOO0o(method3, "shouldClearTopMethod");
                    if (C5505OooOOO0.o0OOO0o(method3) && C5505OooOOO0.Ooooooo(Boolean.TYPE, method3)) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
