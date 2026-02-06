package oOOO0O0O.o0o0Oo0o;

import android.os.Bundle;
import android.view.View;
import com.grow.common.utilities.caller.activity.CallerSettingActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helper.Mode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0Oo0o.R7N8DF4OVS  reason: case insensitive filesystem */
public final /* synthetic */ class C6302R7N8DF4OVS implements Function1 {
    public final /* synthetic */ CallerSettingActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6302R7N8DF4OVS(CallerSettingActivity callerSettingActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = callerSettingActivity;
    }

    public final Object invoke(Object obj) {
        CallerSettingActivity callerSettingActivity = this.o0000OO;
        View view = (View) obj;
        switch (this.o0000OO0) {
            case 0:
                return CallerSettingActivity.OooO0o0(callerSettingActivity, view);
            case 1:
                int i = CallerSettingActivity.o0000OO;
                C8255OooO0o0.OooOOO0(view, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_caller_setting_always_on, callerSettingActivity));
                callerSettingActivity.OooO0o(Mode.ALWAYS_ON);
                return Unit.INSTANCE;
            default:
                int i2 = CallerSettingActivity.o0000OO;
                C8255OooO0o0.OooOOO0(view, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_caller_setting_always_off, callerSettingActivity));
                callerSettingActivity.OooO0o(Mode.ALWAYS_OFF);
                return Unit.INSTANCE;
        }
    }
}
