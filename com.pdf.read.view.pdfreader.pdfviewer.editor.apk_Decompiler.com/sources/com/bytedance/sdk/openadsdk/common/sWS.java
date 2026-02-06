package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.Eq.VH;
import com.bytedance.sdk.openadsdk.Eq.eAq;
import com.bytedance.sdk.openadsdk.Eq.nO;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class sWS extends Eq implements nO.vDE {
    private Context EM;
    private Is Eq;
    private View Is;
    /* access modifiers changed from: private */
    public final nO bTR;
    private String eV;
    private boolean rJU;
    private feP vDE;

    public interface Is {
        void Is(View view);

        void Is(FilterWord filterWord);

        void vDE(View view);
    }

    public sWS(@NonNull Context context, @NonNull feP fep) {
        this(context.getApplicationContext());
        this.vDE = fep;
        this.EM = context;
        EM();
        eV();
    }

    private void EM() {
        this.bTR.Is(this.vDE.TO());
        this.bTR.Is((nO.vDE) this);
    }

    private void eV() {
        nO nOVar;
        feP fep = this.vDE;
        if (fep != null && (nOVar = this.bTR) != null) {
            nOVar.Is(fep.bx());
        }
    }

    private eAq.Is rJU() {
        return new eAq.Is() {
            public void Eq() {
                sWS.this.setVisibility(0);
            }

            public void Is() {
                sWS.this.setVisibility(8);
            }

            public void vDE() {
                sWS.this.setVisibility(0);
            }

            public void Is(int i, FilterWord filterWord, String str) {
                sWS.this.bTR.Eq(str);
                sWS.this.setVisibility(0);
            }
        };
    }

    public void Eq() {
        Context context = this.EM;
        if (context instanceof Activity) {
            boolean z = !((Activity) context).isFinishing();
            eAq eaq = new eAq(this.EM, this.bTR);
            eaq.Is(rJU());
            eaq.Is("", this.vDE);
            if (z && !eaq.isShowing()) {
                eaq.show();
            }
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nO nOVar = this.bTR;
        if (nOVar != null) {
            nOVar.Is();
        }
    }

    public void setCallback(Is is) {
        this.Eq = is;
    }

    public void setDislikeSource(String str) {
        this.eV = str;
        this.bTR.vDE(str);
    }

    public void vDE() {
        setVisibility(8);
        this.rJU = false;
        Is is = this.Eq;
        if (is != null) {
            is.vDE(this);
        }
    }

    private void Is(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (sWS.this.bTR != null) {
                    sWS.this.bTR.eV();
                } else {
                    sWS.this.vDE();
                }
            }
        });
        setBackgroundColor(Color.parseColor("#80000000"));
        this.Is = new VH(context, this.bTR);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = Ayh.vDE(getContext(), 20.0f);
        layoutParams.rightMargin = Ayh.vDE(getContext(), 20.0f);
        this.Is.setLayoutParams(layoutParams);
        this.Is.setClickable(true);
        eV();
    }

    public sWS(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public sWS(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public sWS(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.rJU = false;
        this.bTR = new nO();
        Is(context, attributeSet);
    }

    public void Is() {
        if (this.Is.getParent() == null) {
            addView(this.Is);
        }
        setVisibility(0);
        this.rJU = true;
        Is is = this.Eq;
        if (is != null) {
            is.Is((View) this);
        }
    }

    public void Is(int i) {
        if (nO.vDE == i) {
            FilterWord vDE2 = this.bTR.vDE();
            if (vDE2 != null && !nO.Is.equals(vDE2)) {
                Is is = this.Eq;
                if (is != null) {
                    try {
                        is.Is(vDE2);
                    } catch (Throwable unused) {
                    }
                }
                vDE();
            }
        } else if (nO.Eq == i) {
            vDE();
        } else if (nO.eV == i) {
            Eq();
        }
    }
}
