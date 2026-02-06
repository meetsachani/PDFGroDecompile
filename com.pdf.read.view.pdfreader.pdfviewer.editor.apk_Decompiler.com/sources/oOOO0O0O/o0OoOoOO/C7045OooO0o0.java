package oOOO0O0O.o0oooOoO;

import android.service.notification.StatusBarNotification;
import androidx.activity.result.ActivityResult;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.PermissionEventType;
import java.util.Map;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0000O.Wja3o2vx62;
import oOOO0O0O.oO000o0o.C7238HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0oooOoO.OooO0o0  reason: case insensitive filesystem */
public final /* synthetic */ class C7045OooO0o0 implements HISPj7KHQ7 {
    public final /* synthetic */ HomeActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7045OooO0o0(HomeActivity homeActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = homeActivity;
    }

    public final void HISPj7KHQ7(Object obj) {
        HomeActivity homeActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                ActivityResult activityResult = (ActivityResult) obj;
                int i = HomeActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(activityResult, "result");
                if (activityResult.eyd3OXAZgV() != -1) {
                    Wja3o2vx62.OooO0O0(homeActivity, new C7043OooO0Oo(homeActivity, 9));
                    return;
                }
                return;
            default:
                Map map = (Map) obj;
                int i2 = HomeActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(map, "permissions");
                boolean OooO0o = C8255OooO0o0.OooO0o(map.get("android.permission.POST_NOTIFICATIONS"), Boolean.TRUE);
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0oO(homeActivity, R.string.screen_home, PermissionEventType.NOTIFICATION, OooO0o);
                homeActivity.OooOoO0();
                if (OooO0o && C8252OooO0OO.OooOOoo(homeActivity)) {
                    int integer = homeActivity.getResources().getInteger(R.integer.sn_notification_id);
                    StatusBarNotification[] activeNotifications = C8368OooOo0o.Oooo00o(homeActivity).getActiveNotifications();
                    C8255OooO0o0.OooOO0o(activeNotifications, "getActiveNotifications(...)");
                    int length = activeNotifications.length;
                    int i3 = 0;
                    while (i3 < length) {
                        if (activeNotifications[i3].getId() != integer) {
                            i3++;
                        } else {
                            return;
                        }
                    }
                    C7238HISPj7KHQ7 hISPj7KHQ7 = new C7238HISPj7KHQ7(homeActivity, C3607eyd3OXAZgV.OooOo0o(R.string.sn_notification_channel_id, homeActivity));
                    hISPj7KHQ7.eyd3OXAZgV();
                    hISPj7KHQ7.BsUTWEAMAI();
                    return;
                }
                return;
        }
    }
}
