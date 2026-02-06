package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o000OO.C1420OooOOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ScrollableKt$pointerScrollable$2 extends Lambda implements Function1<C1415OooO0oO, Boolean> {
    public static final ScrollableKt$pointerScrollable$2 INSTANCE = new ScrollableKt$pointerScrollable$2();

    public ScrollableKt$pointerScrollable$2() {
        super(1);
    }

    public final Boolean invoke(C1415OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(oooO0oO, "down");
        return Boolean.valueOf(!C1420OooOOo0.R7N8DF4OVS(oooO0oO.OooO00o(), C1420OooOOo0.Mouse));
    }
}
