package androidx.compose.ui.platform;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO00o extends HISPj7KHQ7 {
    private final C3036Oooo0oO content = BsUTWEAMAI.cWbN6pumKk((Object) null, C3031Oooo00o.o0000Oo);
    private boolean shouldCreateCompositionOnAttachedToWindow;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO00o(Context context) {
        super(context, (AttributeSet) null, 0);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    public final void HISPj7KHQ7(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(420213850);
        Function2 function2 = (Function2) this.content.getValue();
        if (function2 != null) {
            function2.invoke(dxDJysLV5r, 0);
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new ComposeView$Content$1(this, i));
        }
    }

    public CharSequence getAccessibilityClassName() {
        return OooO00o.class.getName();
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    public final void setContent(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2) {
        C8255OooO0o0.OooOOO0(function2, "content");
        this.shouldCreateCompositionOnAttachedToWindow = true;
        this.content.setValue(function2);
        if (isAttachedToWindow()) {
            eyd3OXAZgV();
        }
    }
}
