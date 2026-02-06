package androidx.window.embedding;

import androidx.window.extensions.embedding.SplitAttributes;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SafeActivityEmbeddingComponentProvider$isClassSplitTypeValid$1 extends Lambda implements Function0<Boolean> {
    public static final SafeActivityEmbeddingComponentProvider$isClassSplitTypeValid$1 INSTANCE = new SafeActivityEmbeddingComponentProvider$isClassSplitTypeValid$1();

    public SafeActivityEmbeddingComponentProvider$isClassSplitTypeValid$1() {
        super(0);
    }

    public final Boolean invoke() {
        boolean z;
        Class<SplitAttributes.SplitType.RatioSplitType> cls = SplitAttributes.SplitType.RatioSplitType.class;
        Class cls2 = Float.TYPE;
        Constructor<SplitAttributes.SplitType.RatioSplitType> declaredConstructor = cls.getDeclaredConstructor(new Class[]{cls2});
        Method method = cls.getMethod("getRatio", (Class[]) null);
        Method method2 = cls.getMethod("splitEqually", (Class[]) null);
        Class<SplitAttributes.SplitType.HingeSplitType> cls3 = SplitAttributes.SplitType.HingeSplitType.class;
        Constructor<SplitAttributes.SplitType.HingeSplitType> declaredConstructor2 = cls3.getDeclaredConstructor(new Class[]{SplitAttributes.SplitType.class});
        Method method3 = cls3.getMethod("getFallbackSplitType", (Class[]) null);
        Constructor<SplitAttributes.SplitType.ExpandContainersSplitType> declaredConstructor3 = SplitAttributes.SplitType.ExpandContainersSplitType.class.getDeclaredConstructor((Class[]) null);
        C8255OooO0o0.OooOO0o(declaredConstructor, "ratioSplitTypeConstructor");
        if (C5505OooOOO0.o0ooOoO(declaredConstructor)) {
            C8255OooO0o0.OooOO0o(method, "getRatioMethod");
            if (C5505OooOOO0.o0OOO0o(method) && C5505OooOOO0.Ooooooo(cls2, method)) {
                C8255OooO0o0.OooOO0o(declaredConstructor2, "hingeSplitTypeConstructor");
                if (C5505OooOOO0.o0ooOoO(declaredConstructor2)) {
                    C8255OooO0o0.OooOO0o(method2, "splitEquallyMethod");
                    if (C5505OooOOO0.o0OOO0o(method2) && C5505OooOOO0.Ooooooo(SplitAttributes.SplitType.RatioSplitType.class, method2)) {
                        C8255OooO0o0.OooOO0o(method3, "getFallbackSplitTypeMethod");
                        if (C5505OooOOO0.o0OOO0o(method3) && C5505OooOOO0.Ooooooo(SplitAttributes.SplitType.class, method3)) {
                            C8255OooO0o0.OooOO0o(declaredConstructor3, "expandContainersSplitTypeConstructor");
                            if (C5505OooOOO0.o0ooOoO(declaredConstructor3)) {
                                z = true;
                                return Boolean.valueOf(z);
                            }
                        }
                    }
                }
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
