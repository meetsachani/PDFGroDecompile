package oOOO0O0O.o0oooOoO;

import android.content.Intent;
import android.provider.Settings;
import androidx.activity.result.ActivityResult;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.InstallUninstallMonitoringActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SettingActivity;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.oO0000O.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooOooO  reason: case insensitive filesystem */
public final /* synthetic */ class C7067OooOooO implements HISPj7KHQ7 {
    public final /* synthetic */ SettingActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7067OooOooO(SettingActivity settingActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = settingActivity;
    }

    public final void HISPj7KHQ7(Object obj) {
        SettingActivity settingActivity = this.o0000OO;
        ActivityResult activityResult = (ActivityResult) obj;
        switch (this.o0000OO0) {
            case 0:
                SettingActivity.OooO0o0(settingActivity, activityResult);
                return;
            case 1:
                int i = SettingActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(activityResult, "result");
                if (activityResult.eyd3OXAZgV() != -1) {
                    Wja3o2vx62.OooO0O0(settingActivity, new C7068OooOooo(settingActivity, 6));
                    return;
                }
                return;
            default:
                int i2 = SettingActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(activityResult, "result");
                if (Settings.canDrawOverlays(settingActivity)) {
                    settingActivity.getClass();
                    settingActivity.startActivity(new Intent(settingActivity, InstallUninstallMonitoringActivity.class));
                    return;
                }
                return;
        }
    }
}
