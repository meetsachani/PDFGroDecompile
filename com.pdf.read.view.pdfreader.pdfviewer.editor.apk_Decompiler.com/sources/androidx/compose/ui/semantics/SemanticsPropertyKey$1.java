package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

final class SemanticsPropertyKey$1 extends Lambda implements Function2<Object, Object, Object> {
    public static final SemanticsPropertyKey$1 INSTANCE = new SemanticsPropertyKey$1();

    public SemanticsPropertyKey$1() {
        super(2);
    }

    public final Object invoke(Object obj, Object obj2) {
        return obj == null ? obj2 : obj;
    }
}
