package oOOO0O0O.o000OOoO;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import com.applovin.impl.adview.a;
import com.applovin.impl.h2;
import com.applovin.impl.sdk.i;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.inmobi.media.A;
import com.inmobi.media.E1;
import com.inmobi.media.P1;
import com.inmobi.media.Q5;
import com.inmobi.media.X5;
import com.ironsource.ko;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.activity.GuideActivity;
import java.util.regex.Pattern;
import oOOO0O0O.o00O00o0.BsUTWEAMAI;
import oOOO0O0O.o00O00o0.cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0OO0o0.C3979cWbN6pumKk;
import oOOO0O0O.o0OOO0O.C4015HISPj7KHQ7;
import oOOO0O0O.o0OOO0O.C4016Wja3o2vx62;
import oOOO0O0O.o0OOO0OO.HISPj7KHQ7;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;
import oOOO0O0O.o0OOo0O.C4138BsUTWEAMAI;
import oOOO0O0O.o0OOo0O.C4199cWbN6pumKk;
import oOOO0O0O.o0oooOo.C7033HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final /* synthetic */ class OooO0OO implements Runnable {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ OooO0OO(int i, E1 e1) {
        this.o0000OO0 = 9;
        this.o0000OO = i;
        this.o0000OOO = e1;
    }

    public final void run() {
        int i = this.o0000OO;
        Object obj = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                ((C1445OooO0Oo) obj).Wja3o2vx62(i);
                return;
            case 1:
                cWbN6pumKk cwbn6pumkk = ((BsUTWEAMAI) obj).HISPj7KHQ7;
                cwbn6pumkk.getClass();
                if (i == -3 || i == -2) {
                    if (i == -2 || cwbn6pumkk.SJowARcXwM()) {
                        cwbn6pumkk.Wja3o2vx62(0);
                        cwbn6pumkk.R7N8DF4OVS(3);
                        return;
                    }
                    cwbn6pumkk.R7N8DF4OVS(4);
                    return;
                } else if (i == -1) {
                    cwbn6pumkk.Wja3o2vx62(-1);
                    cwbn6pumkk.HISPj7KHQ7();
                    cwbn6pumkk.R7N8DF4OVS(1);
                    return;
                } else if (i != 1) {
                    C8900eyd3OXAZgV.OooO00o(i, "Unknown focus change type: ", "AudioFocusManager");
                    return;
                } else {
                    cwbn6pumkk.R7N8DF4OVS(2);
                    cwbn6pumkk.Wja3o2vx62(1);
                    return;
                }
            case 2:
                ((h2) obj).a(i);
                return;
            case 3:
                ((a) obj).a(i);
                return;
            case 4:
                ((i.a) obj).a(i);
                return;
            case 5:
                ((MaxAdPlacer) obj).a(i);
                return;
            case 6:
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
                wja3o2vx62.getClass();
                Pattern pattern = C4016Wja3o2vx62.HISPj7KHQ7;
                String format = i > 0 ? String.format("bytes=%d-", new Object[]{Integer.valueOf(i)}) : null;
                String str = ((C3979cWbN6pumKk) wja3o2vx62.HISPj7KHQ7).HISPj7KHQ7;
                ((C3711cWbN6pumKk) wja3o2vx62.BsUTWEAMAI).getClass();
                C4023Wja3o2vx62 OooOO0o = C3711cWbN6pumKk.OooOO0o(str, ko.a, (String) null, format, (String) null, 60000, 60000, (String) null);
                if (OooOO0o.o0000OO0) {
                    HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) OooOO0o.o0000OOO;
                    wja3o2vx62.R7N8DF4OVS = hISPj7KHQ7;
                    OooOO0o = hISPj7KHQ7.eyd3OXAZgV();
                    if (OooOO0o.o0000OO0) {
                        ((Handler) wja3o2vx62.DxDJysLV5r).post(new C4015HISPj7KHQ7(wja3o2vx62, 1));
                        return;
                    }
                }
                wja3o2vx62.R7N8DF4OVS((oOOO0O0O.o0OO0o00.cWbN6pumKk) OooOO0o.o0000OO);
                return;
            case 7:
                C4199cWbN6pumKk cwbn6pumkk2 = ((C4138BsUTWEAMAI) obj).HISPj7KHQ7;
                cwbn6pumkk2.getClass();
                if (i == -3 || i == -2) {
                    if (i == -2 || cwbn6pumkk2.SJowARcXwM()) {
                        cwbn6pumkk2.Wja3o2vx62(0);
                        cwbn6pumkk2.R7N8DF4OVS(2);
                        return;
                    }
                    cwbn6pumkk2.R7N8DF4OVS(3);
                    return;
                } else if (i == -1) {
                    cwbn6pumkk2.Wja3o2vx62(-1);
                    cwbn6pumkk2.HISPj7KHQ7();
                    return;
                } else if (i != 1) {
                    C3038OoooO.OooOO0(i, "Unknown focus change type: ", "AudioFocusManager");
                    return;
                } else {
                    cwbn6pumkk2.R7N8DF4OVS(1);
                    cwbn6pumkk2.Wja3o2vx62(1);
                    return;
                }
            case 8:
                SideSheetBehavior.OooOOO0((SideSheetBehavior) obj, i);
                return;
            case 9:
                A.b(i, (E1) obj);
                return;
            case 10:
                P1.a((P1) obj, i);
                return;
            case 11:
                Q5.a((Q5) obj, i);
                return;
            case 12:
                X5.a((X5) obj, i);
                return;
            case 13:
                int i2 = HomeActivity.o0000OOO;
                HomeActivity homeActivity = (HomeActivity) obj;
                Intent intent = new Intent(homeActivity, ChooseFileActivity.class);
                intent.putExtra(C7033HISPj7KHQ7.eyd3OXAZgV(), i);
                homeActivity.startActivity(intent);
                return;
            default:
                Activity activity = (Activity) obj;
                Intent intent2 = new Intent(activity, GuideActivity.class);
                intent2.putExtra("guide_type", i);
                intent2.setFlags(1342177280);
                activity.startActivity(intent2);
                return;
        }
    }

    public /* synthetic */ OooO0OO(Object obj, int i, int i2) {
        this.o0000OO0 = i2;
        this.o0000OOO = obj;
        this.o0000OO = i;
    }
}
