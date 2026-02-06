package oOOO0O0O.o00o00O0;

import android.os.Bundle;
import com.grow.common.utilities.caller.activity.CallEndActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import oOOO0O0O.o00o00Oo.C2710OooO0O0;
import oOOO0O0O.oO000o.C7234Wja3o2vx62;

/* renamed from: oOOO0O0O.o00o00O0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2697DxDJysLV5r extends C2710OooO0O0 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C2697DxDJysLV5r(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public void HISPj7KHQ7(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((C2701R7N8DF4OVS) this.Wja3o2vx62).DxDJysLV5r(false);
                return;
            case 2:
                boolean z = i != 0;
                C7234Wja3o2vx62 wja3o2vx62 = (C7234Wja3o2vx62) this.Wja3o2vx62;
                wja3o2vx62.isPageScrolling = z;
                if (i == 0) {
                    wja3o2vx62.OooOOOo(wja3o2vx62.currentPosition);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public void Wja3o2vx62(int i, float f, int i2) {
        switch (this.HISPj7KHQ7) {
            case 2:
                C7234Wja3o2vx62 wja3o2vx62 = (C7234Wja3o2vx62) this.Wja3o2vx62;
                if (!wja3o2vx62.isPageScrolling) {
                    C7234Wja3o2vx62.OooO00o(wja3o2vx62, i, f);
                    C7234Wja3o2vx62.OooO0oO(wja3o2vx62, i, f);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void eyd3OXAZgV(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((C2701R7N8DF4OVS) this.Wja3o2vx62).DxDJysLV5r(false);
                return;
            case 1:
                CallEndActivity callEndActivity = (CallEndActivity) this.Wja3o2vx62;
                callEndActivity.currentPage = i;
                if (i == 0) {
                    String string = callEndActivity.getResources().getString(R.string.event_caller_end_tab);
                    Bundle bundle = new Bundle();
                    bundle.putString(callEndActivity.getResources().getString(R.string.event_key_action), callEndActivity.getResources().getString(R.string.event_caller_end_nav_tools_pdf));
                    HISPj7KHQ7.OooO0o(bundle, string);
                    return;
                } else if (i == 1) {
                    String string2 = callEndActivity.getResources().getString(R.string.event_caller_end_tab);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(callEndActivity.getResources().getString(R.string.event_key_action), callEndActivity.getResources().getString(R.string.event_caller_end_nav_document));
                    HISPj7KHQ7.OooO0o(bundle2, string2);
                    return;
                } else if (i == 2) {
                    String string3 = callEndActivity.getResources().getString(R.string.event_caller_end_tab);
                    Bundle bundle3 = new Bundle();
                    bundle3.putString(callEndActivity.getResources().getString(R.string.event_key_action), callEndActivity.getResources().getString(R.string.event_caller_end_nav_other_pdf));
                    HISPj7KHQ7.OooO0o(bundle3, string3);
                    return;
                } else {
                    return;
                }
            default:
                C7234Wja3o2vx62 wja3o2vx62 = (C7234Wja3o2vx62) this.Wja3o2vx62;
                if (wja3o2vx62.currentPosition != i) {
                    C7234Wja3o2vx62.OyIbF7L6XB(wja3o2vx62, i);
                    wja3o2vx62.currentTabPosition = i;
                    return;
                }
                return;
        }
    }
}
