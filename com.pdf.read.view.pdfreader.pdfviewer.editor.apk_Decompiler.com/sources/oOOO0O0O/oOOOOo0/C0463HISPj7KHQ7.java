package oOOO0O0O.OooOoO0;

import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import com.box.androidsdk.content.auth.BlockedIPErrorActivity;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.share.widget.ShareButtonBase;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.internal.NavigationMenuItemView;
import oOOO0O0O.OooOoo.C0484eyd3OXAZgV;
import oOOO0O0O.Oooo.C0585eyd3OXAZgV;
import oOOO0O0O.Oooo0o0.C0647R7N8DF4OVS;
import oOOO0O0O.OoooO00.OooO0o;
import oOOO0O0O.o0OoO0o0.C5020SJowARcXwM;
import oOOO0O0O.o0OoOo00.C5107OooO0o;
import oOOO0O0O.o0OoOo00.C5125cWbN6pumKk;

/* renamed from: oOOO0O0O.OooOoO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C0463HISPj7KHQ7 implements View.OnClickListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0463HISPj7KHQ7(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        Message message4;
        Message message5 = null;
        boolean z = true;
        Object obj = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                C0461BsUTWEAMAI bsUTWEAMAI = (C0461BsUTWEAMAI) obj;
                bsUTWEAMAI.getClass();
                if ((view == null && (message = bsUTWEAMAI.eyd3OXAZgV) != null) || ((view == null && (message = bsUTWEAMAI.HISPj7KHQ7) != null) || (view == null && (message = bsUTWEAMAI.Wja3o2vx62) != null))) {
                    message5 = Message.obtain(message);
                }
                if (message5 != null) {
                    message5.sendToTarget();
                }
                bsUTWEAMAI.BsUTWEAMAI.obtainMessage(1, bsUTWEAMAI.DxDJysLV5r).sendToTarget();
                return;
            case 1:
                ((C0484eyd3OXAZgV) obj).Wja3o2vx62();
                return;
            case 2:
                C0647R7N8DF4OVS r7n8df4ovs = (C0647R7N8DF4OVS) obj;
                if (view == r7n8df4ovs.eyd3OXAZgV && (message4 = r7n8df4ovs.DxDJysLV5r) != null) {
                    message5 = Message.obtain(message4);
                } else if (view == r7n8df4ovs.BsUTWEAMAI && (message3 = r7n8df4ovs.R7N8DF4OVS) != null) {
                    message5 = Message.obtain(message3);
                } else if (view == r7n8df4ovs.cWbN6pumKk && (message2 = r7n8df4ovs.SJowARcXwM) != null) {
                    message5 = Message.obtain(message2);
                }
                if (message5 != null) {
                    message5.sendToTarget();
                }
                r7n8df4ovs.OooO0o.obtainMessage(1, r7n8df4ovs.HISPj7KHQ7).sendToTarget();
                return;
            case 3:
                ((C0585eyd3OXAZgV) obj).HISPj7KHQ7();
                return;
            case 4:
                ((Toolbar) obj).DxDJysLV5r();
                return;
            case 5:
                ((Preference) obj).OooO0o0(view);
                return;
            case 6:
                ((BlockedIPErrorActivity) obj).finish();
                return;
            case 7:
                ShareButtonBase shareButtonBase = (ShareButtonBase) obj;
                if (!CrashShieldHandler.isObjectCrashing(this)) {
                    try {
                        int i = ShareButtonBase.o0000OO0;
                        shareButtonBase.Wja3o2vx62(view);
                        shareButtonBase.getDialog().show(shareButtonBase.getShareContent());
                        return;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, this);
                        return;
                    }
                } else {
                    return;
                }
            case 8:
                C5020SJowARcXwM sJowARcXwM = (C5020SJowARcXwM) obj;
                if (sJowARcXwM.o0000OO0 && sJowARcXwM.isShowing() && sJowARcXwM.OooO0OO()) {
                    sJowARcXwM.cancel();
                    return;
                }
                return;
            case 9:
                ((MaterialCalendar) obj).OooOO0();
                return;
            default:
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
                C5107OooO0o oooO0o = (C5107OooO0o) obj;
                C5125cWbN6pumKk cwbn6pumkk = oooO0o.o0000OOO;
                if (cwbn6pumkk != null) {
                    cwbn6pumkk.cWbN6pumKk(true);
                }
                OooO0o itemData = navigationMenuItemView.getItemData();
                boolean OooOOo = oooO0o.o0000OO.OooOOo(itemData, oooO0o, 0);
                if (itemData == null || !itemData.isCheckable() || !OooOOo) {
                    z = false;
                } else {
                    oooO0o.o0000OOO.R7N8DF4OVS(itemData);
                }
                C5125cWbN6pumKk cwbn6pumkk2 = oooO0o.o0000OOO;
                if (cwbn6pumkk2 != null) {
                    cwbn6pumkk2.cWbN6pumKk(false);
                }
                if (z) {
                    oooO0o.Wja3o2vx62();
                    return;
                }
                return;
        }
    }
}
