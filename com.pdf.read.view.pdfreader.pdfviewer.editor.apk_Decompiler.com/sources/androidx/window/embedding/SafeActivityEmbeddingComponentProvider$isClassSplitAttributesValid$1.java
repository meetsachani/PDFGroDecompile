package androidx.window.embedding;

import androidx.window.extensions.embedding.SplitAttributes;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SafeActivityEmbeddingComponentProvider$isClassSplitAttributesValid$1 extends Lambda implements Function0<Boolean> {
    public static final SafeActivityEmbeddingComponentProvider$isClassSplitAttributesValid$1 INSTANCE = new SafeActivityEmbeddingComponentProvider$isClassSplitAttributesValid$1();

    public SafeActivityEmbeddingComponentProvider$isClassSplitAttributesValid$1() {
        super(0);
    }

    public final Boolean invoke() {
        boolean z;
        Class<SplitAttributes> cls = SplitAttributes.class;
        Method method = cls.getMethod("getLayoutDirection", (Class[]) null);
        Method method2 = cls.getMethod("getSplitType", (Class[]) null);
        Class<SplitAttributes.Builder> cls2 = SplitAttributes.Builder.class;
        Method method3 = cls2.getMethod("setSplitType", new Class[]{SplitAttributes.SplitType.class});
        Class cls3 = Integer.TYPE;
        Method method4 = cls2.getMethod("setLayoutDirection", new Class[]{cls3});
        C8255OooO0o0.OooOO0o(method, "getLayoutDirectionMethod");
        if (C5505OooOOO0.o0OOO0o(method) && C5505OooOOO0.Ooooooo(cls3, method)) {
            C8255OooO0o0.OooOO0o(method2, "getSplitTypeMethod");
            if (C5505OooOOO0.o0OOO0o(method2) && C5505OooOOO0.Ooooooo(SplitAttributes.SplitType.class, method2)) {
                C8255OooO0o0.OooOO0o(method3, "setSplitTypeMethod");
                if (C5505OooOOO0.o0OOO0o(method3)) {
                    C8255OooO0o0.OooOO0o(method4, "setLayoutDirectionMethod");
                    if (C5505OooOOO0.o0OOO0o(method4)) {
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
