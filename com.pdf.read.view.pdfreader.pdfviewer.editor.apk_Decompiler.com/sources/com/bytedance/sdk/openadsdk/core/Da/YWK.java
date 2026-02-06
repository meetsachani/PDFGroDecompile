package com.bytedance.sdk.openadsdk.core.Da;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.eV;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class YWK extends rJU implements View.OnClickListener {
    private boolean uQ = false;

    public YWK(@NonNull Context context, @NonNull feP fep, String str, bTR btr, boolean z) {
        super(context, fep, false, str, false, false, btr);
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
        setNeedSelfManagerVideo(!z);
    }

    private void Dv() {
        bTR();
        RelativeLayout relativeLayout = this.bTR;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() != 0) {
                vDE.Is().Is(this.Is.Zs().OooOOo(), this.Is.Zs().SJowARcXwM(), this.Is.Zs().OooOo(), this.Da, this.Is);
            } else {
                return;
            }
        }
        ID();
    }

    private void ID() {
        Ayh.Is((View) this.bTR, 0);
        Ayh.Is((View) this.Da, 0);
        Ayh.Is((View) this.nO, 8);
    }

    public void EM() {
        ImageView imageView = this.nO;
        if (imageView != null) {
            Ayh.Is((View) imageView, 8);
        }
    }

    public void Eq() {
        if (this.uQ) {
            super.Eq();
        }
    }

    public void Is(boolean z) {
    }

    public void eV() {
        bTR();
        Ayh.Is((View) this.bTR, 0);
    }

    public void onClick(View view) {
        ImageView imageView = this.VH;
        if (imageView != null && imageView.getVisibility() == 0) {
            Ayh.eV((View) this.bTR);
        }
        Eq();
    }

    public void onWindowFocusChanged(boolean z) {
        ImageView imageView = this.VH;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowFocusChanged(z);
        } else {
            Dv();
        }
    }

    public void onWindowVisibilityChanged(int i) {
        ImageView imageView = this.VH;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i);
        } else {
            Dv();
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.uQ = z;
    }

    public void setShouldCheckNetChange(boolean z) {
        Eq eq = this.vDE;
        if (eq != null) {
            eq.eV(z);
        }
    }

    public void setShowAdInteractionView(boolean z) {
        eV feP;
        Eq eq = this.vDE;
        if (eq != null && (feP = eq.eAq()) != null) {
            feP.Is(z);
        }
    }

    public void vDE() {
        if (!this.eV || !Xfp.vDE(this.eAq)) {
            this.EM = false;
        }
        super.vDE();
    }

    public void Is(int i, int i2) {
        Eq eq = this.vDE;
        if (eq != null) {
            eq.vDE(i, i2);
        }
    }
}
