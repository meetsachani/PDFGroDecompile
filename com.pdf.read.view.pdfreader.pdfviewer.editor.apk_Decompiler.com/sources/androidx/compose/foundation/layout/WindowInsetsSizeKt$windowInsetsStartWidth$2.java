package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0988Oooo0oo;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class WindowInsetsSizeKt$windowInsetsStartWidth$2 extends Lambda implements Function3<C0988Oooo0oo, LayoutDirection, C1491Wja3o2vx62, Integer> {
    public static final WindowInsetsSizeKt$windowInsetsStartWidth$2 INSTANCE = new WindowInsetsSizeKt$windowInsetsStartWidth$2();

    public WindowInsetsSizeKt$windowInsetsStartWidth$2() {
        super(3);
    }

    public final Integer invoke(C0988Oooo0oo oooo0oo, LayoutDirection layoutDirection, C1491Wja3o2vx62 wja3o2vx62) {
        int i;
        C8255OooO0o0.OooOOO0(oooo0oo, "$this$$receiver");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        if (layoutDirection == LayoutDirection.Ltr) {
            i = oooo0oo.Wja3o2vx62(wja3o2vx62, layoutDirection);
        } else {
            i = oooo0oo.HISPj7KHQ7(wja3o2vx62, layoutDirection);
        }
        return Integer.valueOf(i);
    }
}
