package oOOO0O0O.o;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.CallerManager;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel;
import oOOO0O0O.oO00000.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

public abstract class eyd3OXAZgV {
    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oO00000.Wja3o2vx62, java.lang.Object] */
    public static final Wja3o2vx62 BsUTWEAMAI() {
        if (Wja3o2vx62.instance == null) {
            Wja3o2vx62.instance = new Object();
        }
        Wja3o2vx62 HISPj7KHQ7 = Wja3o2vx62.instance;
        C8255OooO0o0.OooOO0(HISPj7KHQ7);
        return HISPj7KHQ7;
    }

    public static final boolean DxDJysLV5r(Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        if (Build.VERSION.SDK_INT >= 34) {
            Object systemService = context.getSystemService("notification");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            if (((NotificationManager) systemService).canUseFullScreenIntent()) {
                return true;
            }
        }
        return false;
    }

    public static final AdsControlModel HISPj7KHQ7() {
        AdsControlModel R7N8DF4OVS = BsUTWEAMAI().R7N8DF4OVS();
        return R7N8DF4OVS == null ? new AdsControlModel((AdsControlModel.Type) null, (AdsControlModel.Control) null, 3, (C8263OyIbF7L6XB) null) : R7N8DF4OVS;
    }

    public static final CallerManager Wja3o2vx62() {
        CallerManager SJowARcXwM = BsUTWEAMAI().SJowARcXwM();
        return SJowARcXwM == null ? new CallerManager(false, false, false, 7, (C8263OyIbF7L6XB) null) : SJowARcXwM;
    }

    public static final RCCommonDetailsModel eyd3OXAZgV() {
        return BsUTWEAMAI().OooO0O0();
    }
}
