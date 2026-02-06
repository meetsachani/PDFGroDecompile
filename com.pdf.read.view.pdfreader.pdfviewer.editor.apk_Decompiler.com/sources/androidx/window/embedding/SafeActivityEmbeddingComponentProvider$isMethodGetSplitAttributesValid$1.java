package androidx.window.embedding;

import androidx.window.extensions.embedding.SplitAttributes;
import androidx.window.extensions.embedding.SplitInfo;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SafeActivityEmbeddingComponentProvider$isMethodGetSplitAttributesValid$1 extends Lambda implements Function0<Boolean> {
    public static final SafeActivityEmbeddingComponentProvider$isMethodGetSplitAttributesValid$1 INSTANCE = new SafeActivityEmbeddingComponentProvider$isMethodGetSplitAttributesValid$1();

    public SafeActivityEmbeddingComponentProvider$isMethodGetSplitAttributesValid$1() {
        super(0);
    }

    public final Boolean invoke() {
        Method method = SplitInfo.class.getMethod("getSplitAttributes", (Class[]) null);
        C8255OooO0o0.OooOO0o(method, "getSplitAttributesMethod");
        return Boolean.valueOf(C5505OooOOO0.o0OOO0o(method) && C5505OooOOO0.Ooooooo(SplitAttributes.class, method));
    }
}
