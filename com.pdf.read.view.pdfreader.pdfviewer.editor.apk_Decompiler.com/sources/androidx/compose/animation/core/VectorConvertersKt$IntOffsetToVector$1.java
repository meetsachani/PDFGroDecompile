package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0884cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;

final class VectorConvertersKt$IntOffsetToVector$1 extends Lambda implements Function1<C1492cWbN6pumKk, C0884cWbN6pumKk> {
    public static final VectorConvertersKt$IntOffsetToVector$1 INSTANCE = new VectorConvertersKt$IntOffsetToVector$1();

    public VectorConvertersKt$IntOffsetToVector$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m31invokegyyYBs(((C1492cWbN6pumKk) obj).DxDJysLV5r());
    }

    /* renamed from: invoke--gyyYBs  reason: not valid java name */
    public final C0884cWbN6pumKk m31invokegyyYBs(long j) {
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        return new C0884cWbN6pumKk((float) ((int) (j >> 32)), (float) ((int) (j & 4294967295L)));
    }
}
