package oOOO0O0O.o0oooOoO;

import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.PermissionActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooOoO  reason: case insensitive filesystem */
public final /* synthetic */ class C7062OooOoO implements Function1 {
    public final /* synthetic */ PermissionActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7062OooOoO(PermissionActivity permissionActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = permissionActivity;
    }

    public final Object invoke(Object obj) {
        PermissionActivity permissionActivity = this.o0000OO;
        View view = (View) obj;
        switch (this.o0000OO0) {
            case 0:
                int i = PermissionActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(view, "it");
                permissionActivity.OooO0o(R.string.event_key_ob_permission_continue);
                return Unit.INSTANCE;
            default:
                int i2 = PermissionActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(view, "it");
                permissionActivity.OooO0o(R.string.event_key_ob_permission_container);
                return Unit.INSTANCE;
        }
    }
}
