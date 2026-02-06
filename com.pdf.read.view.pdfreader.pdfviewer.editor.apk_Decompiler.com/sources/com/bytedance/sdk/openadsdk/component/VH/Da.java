package com.bytedance.sdk.openadsdk.component.VH;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class Da {
    private static boolean Is;
    private static Drawable vDE;
    private TextView EM;
    private uQ Eq;

    public static Drawable Eq() {
        return vDE;
    }

    public void Is(Eq eq, feP fep, float f, float f2, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (eq != null) {
            this.Eq = eq.getHostAppIcon();
            this.EM = eq.getHostAppName();
            View userInfo = eq.getUserInfo();
            if (eq instanceof EM) {
                uQ uQVar = this.Eq;
                if (!(uQVar == null || (layoutParams2 = uQVar.getLayoutParams()) == null)) {
                    if (fep.rXH() == 1) {
                        int vDE2 = Ayh.vDE(this.Eq.getContext(), 40.0f);
                        layoutParams2.width = vDE2;
                        layoutParams2.height = vDE2;
                    } else {
                        int vDE3 = Ayh.vDE(this.Eq.getContext(), 30.0f);
                        layoutParams2.width = vDE3;
                        layoutParams2.height = vDE3;
                    }
                    this.Eq.setLayoutParams(layoutParams2);
                }
                if (this.EM != null) {
                    if (fep.rXH() == 1) {
                        this.EM.setTextSize(30.0f);
                    } else {
                        this.EM.setTextSize(24.0f);
                    }
                }
                if (!(userInfo == null || (layoutParams = userInfo.getLayoutParams()) == null)) {
                    if (fep.rXH() == 1) {
                        layoutParams.height = Ayh.vDE(userInfo.getContext(), 107.0f);
                    } else {
                        layoutParams.height = Ayh.vDE(userInfo.getContext(), 60.0f);
                    }
                    userInfo.setLayoutParams(layoutParams);
                }
            }
            if (userInfo != null) {
                userInfo.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                    }
                });
            }
        }
    }

    public void vDE() {
        if (!Is) {
            try {
                int VH = VH.vDE().VH();
                if (VH != 0) {
                    vDE = com.bytedance.sdk.openadsdk.core.uQ.Is().getResources().getDrawable(VH);
                }
                Is = true;
            } catch (Throwable unused) {
                Is = true;
            }
        }
    }

    public void Is() {
        String Da = VH.vDE().Da();
        if (TextUtils.isEmpty(Da)) {
            this.EM.setVisibility(8);
        } else {
            this.EM.setText(Da);
        }
        vDE();
        try {
            Drawable drawable = vDE;
            if (drawable == null) {
                this.Eq.setVisibility(8);
                return;
            }
            this.Eq.setImageDrawable(drawable);
            if (this.EM.getVisibility() == 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.Eq.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.Eq.setLayoutParams(marginLayoutParams);
            }
        } catch (Throwable unused) {
            this.Eq.setVisibility(8);
        }
    }
}
