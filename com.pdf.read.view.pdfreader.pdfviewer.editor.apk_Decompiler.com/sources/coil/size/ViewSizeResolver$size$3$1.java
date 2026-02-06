package coil.size;

import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oOo0o.C3148OooO00o;
import oOOO0O0O.o00oOo0o.C3149OyIbF7L6XB;
import oOOO0O0O.o00oOo0o.C3150R7N8DF4OVS;

final class ViewSizeResolver$size$3$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C3149OyIbF7L6XB $preDrawListener;
    final /* synthetic */ ViewTreeObserver $viewTreeObserver;
    final /* synthetic */ C3148OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewSizeResolver$size$3$1(C3148OooO00o oooO00o, ViewTreeObserver viewTreeObserver, C3149OyIbF7L6XB oyIbF7L6XB) {
        super(1);
        this.$viewTreeObserver = viewTreeObserver;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        C3148OooO00o oooO00o = this.this$0;
        ViewTreeObserver viewTreeObserver = this.$viewTreeObserver;
        C3149OyIbF7L6XB oyIbF7L6XB = this.$preDrawListener;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(oyIbF7L6XB);
        } else {
            ((C3150R7N8DF4OVS) oooO00o).HISPj7KHQ7().getViewTreeObserver().removeOnPreDrawListener(oyIbF7L6XB);
        }
    }
}
