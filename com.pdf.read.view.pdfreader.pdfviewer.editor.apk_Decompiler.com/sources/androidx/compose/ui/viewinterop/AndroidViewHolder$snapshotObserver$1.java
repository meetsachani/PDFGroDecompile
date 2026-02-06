package androidx.compose.ui.viewinterop;

import android.os.Looper;
import com.ironsource.sdk.controller.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidViewHolder$snapshotObserver$1 extends Lambda implements Function1<Function0<? extends Unit>, Unit> {
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder$snapshotObserver$1(eyd3OXAZgV eyd3oxazgv) {
        super(1);
        this.this$0 = eyd3oxazgv;
    }

    /* access modifiers changed from: private */
    /* renamed from: invoke$lambda-0  reason: not valid java name */
    public static final void m212invoke$lambda0(Function0 function0) {
        C8255OooO0o0.OooOOO0(function0, "$tmp0");
        function0.invoke();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Function0<Unit>) (Function0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Function0<Unit> function0) {
        C8255OooO0o0.OooOOO0(function0, f.b.g);
        if (this.this$0.getHandler().getLooper() == Looper.myLooper()) {
            function0.invoke();
        } else {
            this.this$0.getHandler().post(new Wja3o2vx62(function0, 1));
        }
    }
}
