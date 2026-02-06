package oOOO0O0O.o0oooOoO;

import android.os.Bundle;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OverlayPermissionActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class OooOo implements Function1 {
    public final /* synthetic */ OverlayPermissionActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooOo(OverlayPermissionActivity overlayPermissionActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = overlayPermissionActivity;
    }

    public final Object invoke(Object obj) {
        OverlayPermissionActivity overlayPermissionActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = OverlayPermissionActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((OooOo00) obj, "$this$addCallback");
                overlayPermissionActivity.finish();
                eyd3OXAZgV.OooO0O0();
                return Unit.INSTANCE;
            case 1:
                int i2 = OverlayPermissionActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                overlayPermissionActivity.OooO0o(R.string.event_key_overlay_permission_continue);
                return Unit.INSTANCE;
            case 2:
                int i3 = OverlayPermissionActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                overlayPermissionActivity.OooO0o(R.string.event_key_overlay_permission_container);
                return Unit.INSTANCE;
            default:
                int i4 = OverlayPermissionActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                overlayPermissionActivity.getClass();
                HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_ovrlay_permi_later, overlayPermissionActivity));
                overlayPermissionActivity.finish();
                eyd3OXAZgV.OooO0O0();
                return Unit.INSTANCE;
        }
    }
}
