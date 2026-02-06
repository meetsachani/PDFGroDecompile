package oOOO0O0O.o0oooOoO;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.google.firebase.messaging.Constants;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.AppScanningActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.InstallUninstallMonitoringActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C7038HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ AppScanningActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7038HISPj7KHQ7(AppScanningActivity appScanningActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = appScanningActivity;
    }

    public final Object invoke(Object obj) {
        String str = null;
        AppScanningActivity appScanningActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return AppScanningActivity.OooO0o0(appScanningActivity, (OooOo00) obj);
            case 1:
                int i = AppScanningActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                if (appScanningActivity.OooOO0o()) {
                    String string = appScanningActivity.getResources().getString(R.string.event_key_open);
                    C8255OooO0o0.OooOO0o(string, "getString(...)");
                    appScanningActivity.OooOOO0(string);
                    Intent intent = appScanningActivity.getIntent();
                    if (intent != null) {
                        str = intent.getStringExtra("package_name");
                    }
                    if (str == null) {
                        str = "";
                    }
                    C7077Wja3o2vx62 wja3o2vx62 = new C7077Wja3o2vx62(str, appScanningActivity);
                    try {
                        Intent launchIntentForPackage = appScanningActivity.getPackageManager().getLaunchIntentForPackage(str);
                        if (launchIntentForPackage != null) {
                            launchIntentForPackage.setFlags(270532608);
                            appScanningActivity.startActivity(launchIntentForPackage);
                        } else {
                            wja3o2vx62.invoke();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        wja3o2vx62.invoke();
                    }
                    appScanningActivity.finish();
                } else {
                    String string2 = appScanningActivity.getResources().getString(R.string.event_key_done);
                    C8255OooO0o0.OooOO0o(string2, "getString(...)");
                    appScanningActivity.OooOOO0(string2);
                    appScanningActivity.finish();
                }
                return Unit.INSTANCE;
            default:
                int i2 = AppScanningActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_scan_install_set, appScanningActivity));
                Intent putExtra = new Intent(appScanningActivity, InstallUninstallMonitoringActivity.class).putExtra(Constants.MessagePayloadKeys.FROM, true);
                C8255OooO0o0.OooOO0o(putExtra, "putExtra(...)");
                putExtra.addFlags(1073741824);
                appScanningActivity.startActivity(putExtra);
                return Unit.INSTANCE;
        }
    }
}
