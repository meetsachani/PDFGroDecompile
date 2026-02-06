package oOOO0O0O.o0o0Oo0o;

import com.grow.common.utilities.caller.activity.CallEndActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oOOoo0.C6332eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0o0Oo0o.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C6303Wja3o2vx62 implements Function0 {
    public final /* synthetic */ CallEndActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6303Wja3o2vx62(CallEndActivity callEndActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = callEndActivity;
    }

    public final Object invoke() {
        CallEndActivity callEndActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = CallEndActivity.o0000OO;
                return C3607eyd3OXAZgV.OooOo0o(R.string.caller_private_number, callEndActivity);
            default:
                int i2 = CallEndActivity.o0000OO;
                callEndActivity.OooO();
                Function1 eyd3OXAZgV = callEndActivity.OooO0Oo().eyd3OXAZgV();
                if (eyd3OXAZgV != null) {
                    eyd3OXAZgV.invoke(callEndActivity);
                }
                C6332eyd3OXAZgV.R7N8DF4OVS(false);
                C6332eyd3OXAZgV.cWbN6pumKk(false);
                callEndActivity.finish();
                return Unit.INSTANCE;
        }
    }
}
