package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.EM;
import com.bytedance.sdk.openadsdk.component.reward.top.Eq;
import com.bytedance.sdk.openadsdk.component.reward.top.vDE;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class vZ {
    private final Is EM;
    private final Activity Eq;
    Eq Is;
    private boolean eV = false;
    private boolean rJU;
    EM vDE;

    public vZ(Is is) {
        this.Eq = is.Vf;
        this.EM = is;
    }

    public void EM(boolean z) {
        Eq eq;
        if (!this.rJU && (eq = this.Is) != null) {
            eq.setShowSkip(z);
        }
    }

    public void Eq(boolean z) {
        Eq eq;
        if (!this.rJU && (eq = this.Is) != null) {
            eq.setShowSound(z);
        }
    }

    public void Is() {
        if (!this.eV) {
            this.eV = true;
            Is is = this.EM;
            Eq eq = is.Jx;
            if (eq != null) {
                this.Is = eq;
                this.rJU = true;
            } else {
                this.Is = (Eq) is.Ayh.findViewById(YWK.Vdi);
            }
            Eq eq2 = this.Is;
            if (eq2 != null) {
                eq2.Is(this.EM.vDE);
                if (this.EM.vDE.sZy()) {
                    Is(false);
                } else {
                    Is(this.EM.vDE.BI());
                }
            }
        }
    }

    public void eV(boolean z) {
        Eq eq;
        if (!this.rJU && (eq = this.Is) != null) {
            eq.setSkipEnable(z);
        }
    }

    public void vDE(boolean z) {
        Eq eq = this.Is;
        if (eq != null) {
            eq.setSoundMute(z);
        }
        EM em = this.vDE;
        if (em != null) {
            em.setSoundMute(z);
        }
    }

    public void EM() {
        Eq eq = this.Is;
        if (eq != null) {
            eq.clickSkip();
        }
    }

    public void Eq() {
        Eq eq;
        if (!this.rJU && (eq = this.Is) != null) {
            eq.showSkipButton();
        }
    }

    public void eV() {
        Eq eq;
        if (!this.rJU && (eq = this.Is) != null) {
            eq.setSkipInvisiable();
        }
    }

    public void vDE() {
        Eq eq;
        if (!this.rJU && (eq = this.Is) != null) {
            eq.showCountDownText();
        }
    }

    public void Is(boolean z) {
        Eq eq;
        if (!this.rJU && (eq = this.Is) != null) {
            eq.setShowDislike(z);
        }
    }

    public void Is(String str, CharSequence charSequence) {
        Eq eq;
        if (!this.rJU && (eq = this.Is) != null) {
            eq.setTime(String.valueOf(str), charSequence);
        }
    }

    public void Is(CharSequence charSequence) {
        Eq eq;
        if (!this.rJU && (eq = this.Is) != null) {
            eq.setSkipText(charSequence);
        }
    }

    public void Is(String str) {
        Eq eq = this.Is;
        if (eq != null) {
            eq.clickSound(str);
        }
    }

    public void Is(vDE vde) {
        Eq eq = this.Is;
        if (eq != null) {
            eq.setListener(vde);
        }
    }

    public void Is(EM em) {
        this.vDE = em;
    }

    public void Is(int i) {
        View findViewById;
        Eq eq = this.Is;
        if (eq != null && eq.getITopLayout() != null && i != 0 && (findViewById = this.Is.getITopLayout().findViewById(520093713)) != null && (findViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && findViewById.getWidth() > 0 && findViewById.getVisibility() == 0) {
            int[] iArr = new int[2];
            findViewById.getLocationOnScreen(iArr);
            int width = i - (findViewById.getWidth() + iArr[0]);
            if (width < Ayh.vDE((Context) this.Eq, 16.0f)) {
                ((ViewGroup.MarginLayoutParams) findViewById.getLayoutParams()).rightMargin = (Ayh.vDE((Context) this.Eq, 16.0f) - width) + ((ViewGroup.MarginLayoutParams) findViewById.getLayoutParams()).rightMargin;
                findViewById.requestLayout();
            }
        }
    }
}
