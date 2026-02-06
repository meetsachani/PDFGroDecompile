package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0884cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;

final class VectorConvertersKt$IntSizeToVector$1 extends Lambda implements Function1<C1488OyIbF7L6XB, C0884cWbN6pumKk> {
    public static final VectorConvertersKt$IntSizeToVector$1 INSTANCE = new VectorConvertersKt$IntSizeToVector$1();

    public VectorConvertersKt$IntSizeToVector$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m33invokeozmzZPI(((C1488OyIbF7L6XB) obj).DxDJysLV5r());
    }

    /* renamed from: invoke-ozmzZPI  reason: not valid java name */
    public final C0884cWbN6pumKk m33invokeozmzZPI(long j) {
        return new C0884cWbN6pumKk((float) ((int) (j >> 32)), (float) ((int) (j & 4294967295L)));
    }
}
