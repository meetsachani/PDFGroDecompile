package androidx.window.embedding;

import android.app.Activity;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SafeActivityEmbeddingComponentProvider$isMethodIsActivityEmbeddedValid$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SafeActivityEmbeddingComponentProvider$isMethodIsActivityEmbeddedValid$1(BsUTWEAMAI bsUTWEAMAI) {
        super(0);
        this.this$0 = bsUTWEAMAI;
    }

    public final Boolean invoke() {
        boolean z;
        Method method = BsUTWEAMAI.HISPj7KHQ7(this.this$0).getMethod("isActivityEmbedded", new Class[]{Activity.class});
        C8255OooO0o0.OooOO0o(method, "isActivityEmbeddedMethod");
        if (Modifier.isPublic(method.getModifiers())) {
            Class cls = Boolean.TYPE;
            C8255OooO0o0.OooOOO0(cls, "clazz");
            if (method.getReturnType().equals(cls)) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
