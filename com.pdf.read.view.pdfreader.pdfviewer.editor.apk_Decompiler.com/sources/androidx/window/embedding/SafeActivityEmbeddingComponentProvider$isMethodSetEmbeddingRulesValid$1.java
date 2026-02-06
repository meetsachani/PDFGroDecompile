package androidx.window.embedding;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SafeActivityEmbeddingComponentProvider$isMethodSetEmbeddingRulesValid$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SafeActivityEmbeddingComponentProvider$isMethodSetEmbeddingRulesValid$1(BsUTWEAMAI bsUTWEAMAI) {
        super(0);
        this.this$0 = bsUTWEAMAI;
    }

    public final Boolean invoke() {
        Method method = BsUTWEAMAI.HISPj7KHQ7(this.this$0).getMethod("setEmbeddingRules", new Class[]{Set.class});
        C8255OooO0o0.OooOO0o(method, "setEmbeddingRulesMethod");
        return Boolean.valueOf(Modifier.isPublic(method.getModifiers()));
    }
}
