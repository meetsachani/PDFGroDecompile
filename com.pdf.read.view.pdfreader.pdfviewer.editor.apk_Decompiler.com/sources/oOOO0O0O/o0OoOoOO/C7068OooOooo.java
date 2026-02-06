package oOOO0O0O.o0oooOoO;

import android.content.Intent;
import com.grow.common.utilities.caller.activity.CallerSettingActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.InstallUninstallMonitoringActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SettingActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ThemeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0oooOo.C7033HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oooOoO.OooOooo  reason: case insensitive filesystem */
public final /* synthetic */ class C7068OooOooo implements Function0 {
    public final /* synthetic */ SettingActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7068OooOooo(SettingActivity settingActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = settingActivity;
    }

    public final Object invoke() {
        SettingActivity settingActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return SettingActivity.OooOO0(settingActivity);
            case 1:
                int i = SettingActivity.o0000OOO;
                settingActivity.getClass();
                settingActivity.startActivity(new Intent(settingActivity, CallerSettingActivity.class));
                return Unit.INSTANCE;
            case 2:
                int i2 = SettingActivity.o0000OOO;
                settingActivity.OooOOOo();
                return Unit.INSTANCE;
            case 3:
                int i3 = SettingActivity.o0000OOO;
                settingActivity.getClass();
                settingActivity.startActivity(new Intent(settingActivity, InstallUninstallMonitoringActivity.class));
                return Unit.INSTANCE;
            case 4:
                int i4 = SettingActivity.o0000OOO;
                settingActivity.getClass();
                C7033HISPj7KHQ7.BsUTWEAMAI(false);
                Intent intent = new Intent(settingActivity, AppLanguageActivity.class);
                intent.putExtra("isFromSplash", false);
                settingActivity.startActivity(intent);
                return Unit.INSTANCE;
            case 5:
                int i5 = SettingActivity.o0000OOO;
                settingActivity.startActivity(new Intent(settingActivity, ThemeActivity.class));
                return Unit.INSTANCE;
            case 6:
                int i6 = SettingActivity.o0000OOO;
                settingActivity.OooOOOO();
                return Unit.INSTANCE;
            case 7:
                int i7 = SettingActivity.o0000OOO;
                settingActivity.OooOOOo();
                return Unit.INSTANCE;
            default:
                settingActivity.finish();
                return Unit.INSTANCE;
        }
    }
}
