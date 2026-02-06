package androidx.activity;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooo000.OooO0OO;
import oOOO0O0O.Oooo000.OooOOOO;

public final class ComponentActivity$fullyDrawnReporter$2 extends Lambda implements Function0<OooOOOO> {
    final /* synthetic */ ComponentActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ComponentActivity$fullyDrawnReporter$2(ComponentActivity componentActivity) {
        super(0);
        this.this$0 = componentActivity;
    }

    public final OooOOOO invoke() {
        OooO0OO access$getReportFullyDrawnExecutor$p = this.this$0.reportFullyDrawnExecutor;
        final ComponentActivity componentActivity = this.this$0;
        return new OooOOOO(access$getReportFullyDrawnExecutor$p, new Function0<Unit>() {
            public final void invoke() {
                componentActivity.reportFullyDrawn();
            }
        });
    }
}
