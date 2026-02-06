package androidx.compose.ui.viewinterop;

import androidx.compose.runtime.snapshots.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class AndroidViewHolder$runUpdate$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder$runUpdate$1(eyd3OXAZgV eyd3oxazgv) {
        super(0);
        this.this$0 = eyd3oxazgv;
    }

    public final void invoke() {
        if (this.this$0.hasUpdateBlock) {
            BsUTWEAMAI OooO0O0 = this.this$0.snapshotObserver;
            eyd3OXAZgV eyd3oxazgv = this.this$0;
            OooO0O0.OooO0Oo(eyd3oxazgv, eyd3oxazgv.onCommitAffectingUpdate, this.this$0.getUpdate());
        }
    }
}
