package oOOO0O0O.o0o0Oo0o;

import android.os.Bundle;
import android.view.View;
import com.grow.common.utilities.caller.activity.CallEndActivity;
import com.grow.common.utilities.caller.helper.CallerDataHelper$Companion;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00O00oO.C2023OooOO0O;
import oOOO0O0O.o0oOOoOO.C6326HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0Oo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C6301HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ CallEndActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6301HISPj7KHQ7(CallEndActivity callEndActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = callEndActivity;
    }

    public final Object invoke(Object obj) {
        CallEndActivity callEndActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                int i = CallEndActivity.o0000OO;
                callEndActivity.runOnUiThread(new C2023OooOO0O(callEndActivity, booleanValue));
                return Unit.INSTANCE;
            case 1:
                return CallEndActivity.OooO0o(callEndActivity, ((Boolean) obj).booleanValue());
            case 2:
                int i2 = CallEndActivity.o0000OO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                callEndActivity.getClass();
                HISPj7KHQ7.OooO0o0(callEndActivity, R.string.event_caller_end_document_click, (Bundle) null);
                CallerDataHelper$Companion callerDataHelper$Companion = C6326HISPj7KHQ7.HISPj7KHQ7;
                Function1 cWbN6pumKk = callerDataHelper$Companion.with().cWbN6pumKk();
                if (cWbN6pumKk != null) {
                    cWbN6pumKk.invoke(Integer.valueOf(R.string.key_redirect_home));
                }
                Function0 OooO0OO = callerDataHelper$Companion.with().OooO0OO();
                if (OooO0OO != null) {
                    OooO0OO.invoke();
                }
                return Unit.INSTANCE;
            case 3:
                int i3 = CallEndActivity.o0000OO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                callEndActivity.getClass();
                HISPj7KHQ7.OooO0o0(callEndActivity, R.string.event_caller_end_settings_click, (Bundle) null);
                CallerDataHelper$Companion callerDataHelper$Companion2 = C6326HISPj7KHQ7.HISPj7KHQ7;
                Function1 OooO0Oo = callerDataHelper$Companion2.with().OooO0Oo();
                if (OooO0Oo != null) {
                    OooO0Oo.invoke(Integer.valueOf(R.string.key_redirect_caller_setting));
                }
                Function0 OooO0OO2 = callerDataHelper$Companion2.with().OooO0OO();
                if (OooO0OO2 != null) {
                    OooO0OO2.invoke();
                }
                return Unit.INSTANCE;
            default:
                int i4 = CallEndActivity.o0000OO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                callEndActivity.getClass();
                HISPj7KHQ7.OooO0o0(callEndActivity, R.string.event_caller_end_app_icon_click, (Bundle) null);
                CallerDataHelper$Companion callerDataHelper$Companion3 = C6326HISPj7KHQ7.HISPj7KHQ7;
                Function1 cWbN6pumKk2 = callerDataHelper$Companion3.with().cWbN6pumKk();
                if (cWbN6pumKk2 != null) {
                    cWbN6pumKk2.invoke(Integer.valueOf(R.string.key_redirect_home));
                }
                Function0 OooO0OO3 = callerDataHelper$Companion3.with().OooO0OO();
                if (OooO0OO3 != null) {
                    OooO0OO3.invoke();
                }
                return Unit.INSTANCE;
        }
    }
}
