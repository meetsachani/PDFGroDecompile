package oOOO0O0O.o0oooOoO;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.grow.common.utilities.subscription_module.model.PaywallAllDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.AppScanningActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.dialog.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooooO0.C7140HISPj7KHQ7;
import oOOO0O0O.oO0000oO.cWbN6pumKk;

/* renamed from: oOOO0O0O.o0oooOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C7077Wja3o2vx62 implements Function0 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Serializable o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ C7077Wja3o2vx62(Activity activity, String str, String str2) {
        this.o0000OO0 = 1;
        this.o0000OOo = activity;
        this.o0000OO = str;
        this.o0000OOO = str2;
    }

    public final Object invoke() {
        Object obj = this.o0000OO;
        Object obj2 = this.o0000OOo;
        Serializable serializable = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                String str = (String) obj;
                String str2 = (String) serializable;
                AppScanningActivity appScanningActivity = (AppScanningActivity) obj2;
                int i = AppScanningActivity.o0000OOO;
                try {
                    Intent intent = new Intent("android.intent.action.MAIN");
                    intent.addCategory("android.intent.category.LAUNCHER");
                    intent.setPackage(str);
                    intent.setComponent(ComponentName.unflattenFromString(str + RemoteSettings.FORWARD_SLASH_STRING + str2));
                    intent.setFlags(270532608);
                    appScanningActivity.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.INSTANCE;
            case 1:
                C5505OooOOO0.o00000Oo((Activity) obj2, (String) obj, (String) serializable);
                return Unit.INSTANCE;
            case 2:
                Activity activity = (Activity) obj;
                HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(activity, (PaywallAllDataModel) ((Ref$ObjectRef) serializable).element, new C7140HISPj7KHQ7(activity, (Function0) obj2, 2));
                if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(activity)) {
                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o0(activity, R.string.event_key_sub_paywall_show, (Bundle) null);
                    hISPj7KHQ7.show();
                }
                return Unit.INSTANCE;
            default:
                return cWbN6pumKk.Wja3o2vx62((cWbN6pumKk) obj, (PermissionManager$PermissionsType) serializable, (Activity) obj2);
        }
    }

    public /* synthetic */ C7077Wja3o2vx62(Object obj, Serializable serializable, Object obj2, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = serializable;
        this.o0000OOo = obj2;
    }

    public /* synthetic */ C7077Wja3o2vx62(String str, AppScanningActivity appScanningActivity) {
        this.o0000OO0 = 0;
        this.o0000OO = str;
        this.o0000OOO = "";
        this.o0000OOo = appScanningActivity;
    }
}
