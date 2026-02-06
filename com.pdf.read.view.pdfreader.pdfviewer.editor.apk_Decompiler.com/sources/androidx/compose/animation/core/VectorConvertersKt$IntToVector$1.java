package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0881R7N8DF4OVS;

final class VectorConvertersKt$IntToVector$1 extends Lambda implements Function1<Integer, C0881R7N8DF4OVS> {
    public static final VectorConvertersKt$IntToVector$1 INSTANCE = new VectorConvertersKt$IntToVector$1();

    public VectorConvertersKt$IntToVector$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final C0881R7N8DF4OVS invoke(int i) {
        return new C0881R7N8DF4OVS((float) i);
    }
}
