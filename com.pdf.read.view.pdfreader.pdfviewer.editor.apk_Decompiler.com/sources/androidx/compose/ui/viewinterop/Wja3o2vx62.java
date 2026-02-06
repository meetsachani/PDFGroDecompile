package androidx.compose.ui.viewinterop;

import kotlin.jvm.functions.Function0;

public final /* synthetic */ class Wja3o2vx62 implements Runnable {
    public final /* synthetic */ Function0 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Wja3o2vx62(Function0 function0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = function0;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                AndroidViewHolder$onCommitAffectingUpdate$1.m211invoke$lambda0(this.o0000OO);
                return;
            default:
                AndroidViewHolder$snapshotObserver$1.m212invoke$lambda0(this.o0000OO);
                return;
        }
    }
}
