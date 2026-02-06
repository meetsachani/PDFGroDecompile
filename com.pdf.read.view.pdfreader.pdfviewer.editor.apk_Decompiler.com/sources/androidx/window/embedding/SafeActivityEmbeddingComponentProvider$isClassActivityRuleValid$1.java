package androidx.window.embedding;

import androidx.window.extensions.embedding.ActivityRule;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SafeActivityEmbeddingComponentProvider$isClassActivityRuleValid$1 extends Lambda implements Function0<Boolean> {
    public static final SafeActivityEmbeddingComponentProvider$isClassActivityRuleValid$1 INSTANCE = new SafeActivityEmbeddingComponentProvider$isClassActivityRuleValid$1();

    public SafeActivityEmbeddingComponentProvider$isClassActivityRuleValid$1() {
        super(0);
    }

    public final Boolean invoke() {
        boolean z;
        Method method = ActivityRule.class.getMethod("shouldAlwaysExpand", (Class[]) null);
        Class cls = Boolean.TYPE;
        Method method2 = ActivityRule.Builder.class.getMethod("setShouldAlwaysExpand", new Class[]{cls});
        C8255OooO0o0.OooOO0o(method, "shouldAlwaysExpandMethod");
        if (C5505OooOOO0.o0OOO0o(method) && C5505OooOOO0.Ooooooo(cls, method)) {
            C8255OooO0o0.OooOO0o(method2, "setShouldAlwaysExpandMethod");
            if (C5505OooOOO0.o0OOO0o(method2)) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
