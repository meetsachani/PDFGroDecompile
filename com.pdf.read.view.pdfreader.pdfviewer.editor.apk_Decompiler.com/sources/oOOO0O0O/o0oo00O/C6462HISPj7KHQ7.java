package oOOO0O0O.o0oo00o;

import android.os.Bundle;
import com.grow.pdfpro.ui.activities.ExecutingSuccessActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0oo00o.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C6462HISPj7KHQ7 implements Function0 {
    public final /* synthetic */ ExecutingSuccessActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6462HISPj7KHQ7(ExecutingSuccessActivity executingSuccessActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = executingSuccessActivity;
    }

    public final Object invoke() {
        ExecutingSuccessActivity executingSuccessActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = ExecutingSuccessActivity.o0000OOO;
                HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_rateus_dialog_submit, executingSuccessActivity));
                return Unit.INSTANCE;
            case 1:
                return ExecutingSuccessActivity.OooO(executingSuccessActivity);
            default:
                int i2 = ExecutingSuccessActivity.o0000OOO;
                executingSuccessActivity.finish();
                return Unit.INSTANCE;
        }
    }
}
