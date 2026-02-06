package oOOO0O0O.oO000;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import com.grow.common.utilities.ads.AdModuleController;
import oOOO0O0O.o000oOoO.C1651OooO;
import oOOO0O0O.o000oOoO.C1653OooO0O0;
import oOOO0O0O.o000oOoO.C1656OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO00o extends C1651OooO {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ Activity o0000OO0;

    public OooO00o(Activity activity, String str) {
        this.o0000OO0 = activity;
        this.o0000OO = str;
    }

    public final void onCustomTabsServiceConnected(ComponentName componentName, C1653OooO0O0 oooO0O0) {
        String str = this.o0000OO;
        Activity activity = this.o0000OO0;
        C8255OooO0o0.OooOOO0(componentName, "name");
        if (OooO0O0.isNewRequest) {
            OooO0O0.isNewRequest = false;
            AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
            try {
                new C1656OooO0o().HISPj7KHQ7().HISPj7KHQ7(activity, Uri.parse(str));
            } catch (Exception unused) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    activity.startActivity(intent);
                }
            }
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        C8255OooO0o0.OooOOO0(componentName, "name");
    }
}
