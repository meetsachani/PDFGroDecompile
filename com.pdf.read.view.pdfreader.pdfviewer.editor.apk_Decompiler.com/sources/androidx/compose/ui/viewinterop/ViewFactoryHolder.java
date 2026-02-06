package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.View;
import androidx.compose.ui.input.nestedscroll.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00oO0o.C3002OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class ViewFactoryHolder extends eyd3OXAZgV {
    private Function1<? super Context, View> factory;
    private View typedView;
    private Function1<View, Unit> updateBlock = DxDJysLV5r.Wja3o2vx62();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewFactoryHolder(Context context, C3002OooO0Oo oooO0Oo, HISPj7KHQ7 hISPj7KHQ7) {
        super(context, oooO0Oo, hISPj7KHQ7);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "dispatcher");
    }

    public final Function1<Context, View> getFactory() {
        return this.factory;
    }

    public /* bridge */ /* synthetic */ androidx.compose.ui.platform.HISPj7KHQ7 getSubCompositionView() {
        return null;
    }

    public final View getTypedView$ui_release() {
        return this.typedView;
    }

    public final Function1<View, Unit> getUpdateBlock() {
        return this.updateBlock;
    }

    public View getViewRoot() {
        return this;
    }

    public final void setFactory(Function1<? super Context, View> function1) {
        this.factory = function1;
        if (function1 != null) {
            Context context = getContext();
            C8255OooO0o0.OooOO0o(context, "context");
            View invoke = function1.invoke(context);
            this.typedView = invoke;
            setView$ui_release(invoke);
        }
    }

    public final void setTypedView$ui_release(View view) {
        this.typedView = view;
    }

    public final void setUpdateBlock(Function1<View, Unit> function1) {
        C8255OooO0o0.OooOOO0(function1, "value");
        this.updateBlock = function1;
        setUpdate(new ViewFactoryHolder$updateBlock$1(this));
    }
}
