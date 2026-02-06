package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.Bm.sWS;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;
import oOOO0O0O.o0O0OOO.C3793cWbN6pumKk;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;

public class Dv {
    private ViewGroup Da;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.core.eAq.vDE.Is EM;
    private Context Eq;
    private View Is;
    private Wja3o2vx62 bTR;
    private vDE eV;
    private boolean rJU = false;
    private TextView vDE;

    public enum Is {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    public interface vDE {
        void PLq();

        boolean nO();
    }

    private void EM() {
        View view = this.Is;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public void Eq() {
        if (this.Eq != null) {
            EM();
        }
    }

    private void vDE() {
        this.bTR = null;
    }

    public void Is(Context context, ViewGroup viewGroup) {
        if (context != null && (viewGroup instanceof ViewGroup)) {
            this.Da = viewGroup;
            this.Eq = uQ.Is().getApplicationContext();
        }
    }

    private void Is(Context context, View view, boolean z) {
        ViewGroup.LayoutParams Is2;
        if (context != null && view != null && this.Is == null && (Is2 = Is(this.Da)) != null) {
            sWS sws = new sWS(context);
            this.Is = sws;
            sws.setLayoutParams(Is2);
            this.Da.addView(this.Is);
            this.vDE = (TextView) this.Is.findViewById(YWK.bx);
            View findViewById = this.Is.findViewById(YWK.kGI);
            if (z) {
                findViewById.setClickable(true);
                findViewById.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        Dv.this.Eq();
                        if (Dv.this.EM != null) {
                            Dv.this.EM.Is(Is.START_VIDEO, (String) null);
                        }
                    }
                });
                return;
            }
            findViewById.setOnClickListener((View.OnClickListener) null);
            findViewById.setClickable(false);
        }
    }

    private ViewGroup.LayoutParams Is(ViewGroup viewGroup) {
        if (viewGroup instanceof RelativeLayout) {
            return new RelativeLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof LinearLayout) {
            return new LinearLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        return null;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.eAq.vDE.Is is, vDE vde) {
        this.eV = vde;
        this.EM = is;
    }

    public boolean Is(int i, Wja3o2vx62 wja3o2vx62, boolean z) {
        Context context = this.Eq;
        if (context == null || wja3o2vx62 == null) {
            return true;
        }
        Is(context, (View) this.Da, z);
        this.bTR = wja3o2vx62;
        if (i == 1 || i == 2) {
            return Is(i);
        }
        return true;
    }

    private boolean Is(int i) {
        vDE vde;
        if (Is() || this.rJU) {
            return true;
        }
        if (!(this.EM == null || (vde = this.eV) == null)) {
            if (vde.nO()) {
                this.EM.eV((C3793cWbN6pumKk) null, (View) null);
            }
            this.EM.Is(Is.PAUSE_VIDEO, (String) null);
        }
        Is(this.bTR, true);
        return false;
    }

    public void Is(boolean z) {
        if (z) {
            vDE();
        }
        EM();
    }

    public boolean Is() {
        View view = this.Is;
        return view != null && view.getVisibility() == 0;
    }

    private void Is(Wja3o2vx62 wja3o2vx62, boolean z) {
        View view;
        String str;
        View view2;
        if (wja3o2vx62 != null && (view = this.Is) != null && this.Eq != null && view.getVisibility() != 0) {
            vDE vde = this.eV;
            if (vde != null) {
                vde.PLq();
            }
            double ceil = Math.ceil((((double) wja3o2vx62.OooOOO()) * 1.0d) / 1048576.0d);
            if (z) {
                str = String.format(iEF.Is(this.Eq, "tt_video_without_wifi_tips"), new Object[]{Float.valueOf(Double.valueOf(ceil).floatValue())});
            } else {
                str = iEF.Is(this.Eq, "tt_video_without_wifi_tips") + iEF.Is(this.Eq, "tt_video_bytesize");
            }
            Ayh.Is(this.Is, 0);
            Ayh.Is(this.vDE, (CharSequence) str);
            Log.i("VideoTrafficTipLayout", "showTrafficTipCover: ");
            if (Ayh.EM(this.Is) && (view2 = this.Is) != null) {
                view2.bringToFront();
                Log.i("VideoTrafficTipLayout", "showTrafficTipCover: bringToFront");
            }
        }
    }
}
