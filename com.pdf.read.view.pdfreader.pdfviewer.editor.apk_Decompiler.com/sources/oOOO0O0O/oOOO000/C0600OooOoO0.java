package oOOO0O0O.Oooo000;

import android.app.Activity;
import android.content.Intent;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.OooOO0O;
import androidx.navigation.BsUTWEAMAI;
import com.google.firebase.messaging.Constants;
import com.grow.common.utilities.caller.activity.CallerSettingActivity;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.InstallUninstallMonitoringActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SettingActivity;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oooOoO.C7047OooO0oo;
import oOOO0O0O.o0oooOoO.C7068OooOooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooo000.OooOoO0  reason: case insensitive filesystem */
public final class C0600OooOoO0 extends OooOo00 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0600OooOoO0(AppCompatActivity appCompatActivity, int i) {
        super(true);
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = appCompatActivity;
    }

    public final void DxDJysLV5r() {
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                ((Function1) obj).invoke(this);
                return;
            case 1:
                ((OooOO0O) obj).OoooOO0();
                return;
            case 2:
                ((CallerSettingActivity) obj).finish();
                return;
            case 3:
                int i = ChooseFileActivity.o0000OOO;
                ChooseFileActivity chooseFileActivity = (ChooseFileActivity) obj;
                ConstraintLayout constraintLayout = chooseFileActivity.OooOOO0().R7N8DF4OVS.DxDJysLV5r;
                C8255OooO0o0.OooOO0o(constraintLayout, "containerSerchview");
                if (constraintLayout.getVisibility() == 0) {
                    ConstraintLayout constraintLayout2 = chooseFileActivity.OooOOO0().R7N8DF4OVS.DxDJysLV5r;
                    C8255OooO0o0.OooOO0o(constraintLayout2, "containerSerchview");
                    HISPj7KHQ7.HISPj7KHQ7(constraintLayout2);
                    TextView textView = chooseFileActivity.OooOOO0().R7N8DF4OVS.cWbN6pumKk;
                    C8255OooO0o0.OooOO0o(textView, "tvTitle");
                    HISPj7KHQ7.DxDJysLV5r(textView);
                    AppCompatImageView appCompatImageView = chooseFileActivity.OooOOO0().R7N8DF4OVS.eyd3OXAZgV;
                    C8255OooO0o0.OooOO0o(appCompatImageView, "btnSearch");
                    HISPj7KHQ7.DxDJysLV5r(appCompatImageView);
                    ChooseFileActivity.OooO0oo(chooseFileActivity, "");
                    return;
                }
                chooseFileActivity.finish();
                return;
            case 4:
                InstallUninstallMonitoringActivity installUninstallMonitoringActivity = (InstallUninstallMonitoringActivity) obj;
                if (installUninstallMonitoringActivity.getIntent().getBooleanExtra(Constants.MessagePayloadKeys.FROM, false)) {
                    C7047OooO0oo oooO0oo = new C7047OooO0oo(installUninstallMonitoringActivity, 3);
                    installUninstallMonitoringActivity.getClass();
                    Intent intent = new Intent(installUninstallMonitoringActivity, HomeActivity.class);
                    oooO0oo.invoke(intent);
                    if (!(installUninstallMonitoringActivity instanceof Activity)) {
                        intent.addFlags(268435456);
                        intent.addFlags(32768);
                    }
                    installUninstallMonitoringActivity.startActivity(intent);
                    installUninstallMonitoringActivity.finish();
                    return;
                }
                installUninstallMonitoringActivity.finish();
                return;
            case 5:
                SettingActivity settingActivity = (SettingActivity) obj;
                settingActivity.OooOOo0(true, new C7068OooOooo(settingActivity, 8));
                return;
            default:
                ((BsUTWEAMAI) obj).OooOo00();
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0600OooOoO0(Object obj, int i) {
        super(false);
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0600OooOoO0(boolean z, Function1 function1) {
        super(z);
        this.HISPj7KHQ7 = 0;
        this.Wja3o2vx62 = function1;
    }
}
