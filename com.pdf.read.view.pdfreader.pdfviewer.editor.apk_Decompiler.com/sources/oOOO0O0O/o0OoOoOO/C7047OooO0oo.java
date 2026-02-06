package oOOO0O0O.o0oooOoO;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.InstallUninstallMonitoringActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.features.redirection.RedirectionUtilsKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helper.Mode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooO0oo  reason: case insensitive filesystem */
public final /* synthetic */ class C7047OooO0oo implements Function1 {
    public final /* synthetic */ InstallUninstallMonitoringActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7047OooO0oo(InstallUninstallMonitoringActivity installUninstallMonitoringActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = installUninstallMonitoringActivity;
    }

    public final Object invoke(Object obj) {
        InstallUninstallMonitoringActivity installUninstallMonitoringActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return InstallUninstallMonitoringActivity.OooO0o0(installUninstallMonitoringActivity, (View) obj);
            case 1:
                int i = InstallUninstallMonitoringActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_scan_install_always_on, installUninstallMonitoringActivity));
                installUninstallMonitoringActivity.OooO0o(Mode.ALWAYS_ON);
                return Unit.INSTANCE;
            case 2:
                int i2 = InstallUninstallMonitoringActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_scan_install_always_off, installUninstallMonitoringActivity));
                installUninstallMonitoringActivity.OooO0o(Mode.ALWAYS_OFF);
                return Unit.INSTANCE;
            default:
                Intent intent = (Intent) obj;
                C8255OooO0o0.OooOOO0(intent, "$this$launchScreen");
                InstallUninstallMonitoringActivity installUninstallMonitoringActivity2 = this.o0000OO;
                RedirectionUtilsKt.HISPj7KHQ7(intent, installUninstallMonitoringActivity2, (String) null, "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_home, installUninstallMonitoringActivity2), 18);
                return Unit.INSTANCE;
        }
    }
}
