package androidx.compose.foundation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class ScrollState$Companion$Saver$2 extends Lambda implements Function1<Integer, C0290OooO0Oo> {
    public static final ScrollState$Companion$Saver$2 INSTANCE = new ScrollState$Companion$Saver$2();

    public ScrollState$Companion$Saver$2() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final C0290OooO0Oo invoke(int i) {
        return new C0290OooO0Oo(i);
    }
}
