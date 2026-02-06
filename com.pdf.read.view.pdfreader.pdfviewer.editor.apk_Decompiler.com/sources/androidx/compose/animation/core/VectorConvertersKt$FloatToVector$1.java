package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0881R7N8DF4OVS;

final class VectorConvertersKt$FloatToVector$1 extends Lambda implements Function1<Float, C0881R7N8DF4OVS> {
    public static final VectorConvertersKt$FloatToVector$1 INSTANCE = new VectorConvertersKt$FloatToVector$1();

    public VectorConvertersKt$FloatToVector$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).floatValue());
    }

    public final C0881R7N8DF4OVS invoke(float f) {
        return new C0881R7N8DF4OVS(f);
    }
}
