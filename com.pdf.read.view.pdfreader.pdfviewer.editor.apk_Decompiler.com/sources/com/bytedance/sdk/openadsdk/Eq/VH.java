package com.bytedance.sdk.openadsdk.Eq;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.Eq.nO;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.YWK;
import java.util.List;

public class VH extends Eq implements nO.EM, nO.Eq, nO.Is, nO.vDE {
    private FilterWord Bm;
    private View Da;
    /* access modifiers changed from: private */
    public final nO EM;
    private int Eq;
    rJU Is;
    private Da PLq;
    private View VH;
    private PLq bTR;
    private int eAq;
    private Da eV;
    private EM nO;
    private TextView rJU;
    private int vDE;
    private int vZ;

    public VH(Context context, nO nOVar) {
        this(context, nOVar, (List<FilterWord>) null);
    }

    private boolean EM() {
        if (this.eAq == 0) {
            Eq();
        }
        return this.eAq < this.vZ;
    }

    private void Eq() {
        if (this.eAq <= 0) {
            this.eAq = Ayh.Eq(getContext());
            int eV2 = Ayh.eV(getContext());
            this.vZ = eV2;
            this.EM.Is(this.eAq, eV2);
        }
    }

    private Da vDE(Context context) {
        Da da = new Da(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = EM() ? this.vDE : Ayh.vDE(context, 12.0f);
        layoutParams.gravity = 80;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius((float) this.Eq);
        int rgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(rgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius((float) this.Eq);
        gradientDrawable2.setColor(rgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        int i = this.Eq;
        da.setPadding(0, i, 0, i);
        da.setGravity(17);
        da.setBackground(stateListDrawable);
        da.setTextColor(-1);
        da.setTextSize(16.0f);
        da.setText(iEF.Is(context, "tt_suggestion_commit"));
        da.setEnabled(false);
        da.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                VH.this.EM.EM();
            }
        });
        da.setLayoutParams(layoutParams);
        return da;
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams != null) {
            if (this.eAq == 0) {
                Eq();
            }
            layoutParams.width = Math.min(this.eAq, this.vZ) - (Ayh.vDE(getContext(), 16.0f) * 2);
        }
    }

    public VH(Context context, nO nOVar, List<FilterWord> list) {
        super(context);
        this.EM = nOVar;
        nOVar.Is((nO.Eq) this);
        nOVar.Is((nO.vDE) this);
        nOVar.Is((nO.EM) this);
        nOVar.Is((nO.Is) this);
        Eq();
        Is(context);
        if (list != null && !list.isEmpty()) {
            vDE(list);
        }
    }

    private void Is(Context context) {
        this.Eq = Ayh.vDE(context, 8.0f);
        this.vDE = Ayh.vDE(context, 20.0f);
        int vDE2 = Ayh.vDE(context, 56.0f);
        int vDE3 = Ayh.vDE(context, 30.0f);
        int vDE4 = Ayh.vDE(context, 12.0f);
        if (EM()) {
            vDE4 = this.vDE;
        }
        if (!EM()) {
            vDE2 = vDE3;
        }
        View view = new View(getContext());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, Ayh.vDE(getContext(), 98.0f));
        view.setBackground(iEF.Eq(context, "tt_ad_bg_header_gradient"));
        addView(view, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius((float) this.Eq);
        gradientDrawable.setColor(-1);
        setBackground(gradientDrawable);
        setLayoutParams(layoutParams2);
        EM em = new EM(context);
        int vDE5 = Ayh.vDE(context, 24.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(vDE5, vDE5);
        layoutParams3.setMargins(0, vDE4, vDE4, 0);
        layoutParams3.gravity = 8388661;
        em.setImageDrawable(PLq.Is(context, "tt_titlebar_close_seletor"));
        addView(em, layoutParams3);
        em.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                VH.this.EM.eV();
            }
        });
        EM em2 = new EM(context);
        this.nO = em2;
        em2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                VH.this.vDE();
            }
        });
        this.nO.setVisibility(8);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(vDE5, vDE5);
        layoutParams4.setMargins(vDE4, vDE4, 0, 0);
        layoutParams4.gravity = 8388659;
        Drawable Is2 = PLq.Is(context, "tt_leftbackicon_selector");
        Is2.setAutoMirrored(true);
        this.nO.setImageDrawable(Is2);
        addView(this.nO, layoutParams4);
        eV eVVar = new eV(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams5.setMargins(vDE4, vDE2, vDE4, vDE4);
        eVVar.setOrientation(1);
        addView(eVVar, layoutParams5);
        View Eq2 = Eq(context);
        this.Da = Eq2;
        eVVar.addView(Eq2);
        View EM2 = EM(context);
        this.VH = EM2;
        eVVar.addView(EM2);
        Da vDE6 = vDE(context);
        this.eV = vDE6;
        eVVar.addView(vDE6);
    }

    private View EM(Context context) {
        int i;
        eV eVVar = new eV(context);
        eVVar.setOrientation(1);
        if (!EM()) {
            i = Ayh.vDE(context, 200.0f);
        } else {
            i = Ayh.vDE(context, 358.0f);
        }
        eVVar.setLayoutParams(new LinearLayout.LayoutParams(-1, i));
        TextView textView = new TextView(context);
        textView.setText(iEF.Is(context, "tt_select_reason"));
        textView.setTextSize((float) (EM() ? 23 : 16));
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = Ayh.vDE(context, EM() ? 24.0f : 4.0f);
        eVVar.addView(textView, layoutParams);
        rJU rju = new rJU(context, this.EM);
        this.Is = rju;
        eVVar.addView(rju);
        if (vZ.eC().OD()) {
            Da da = new Da(context);
            this.PLq = da;
            da.setId(YWK.wY);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = EM() ? this.vDE : Ayh.vDE(context, 6.0f);
            layoutParams2.gravity = 17;
            this.PLq.setLayoutParams(layoutParams2);
            this.PLq.setFocusable(false);
            this.PLq.setHint(iEF.Is(context, "tt_add_bad_reason"));
            this.PLq.setHintTextColor(Color.parseColor("#57000000"));
            this.PLq.setTextColor(Color.rgb(22, 24, 35));
            this.PLq.setTextSize(15.0f);
            this.PLq.setGravity(8388615);
            this.PLq.setVisibility(0);
            this.PLq.setPadding(0, Ayh.vDE(context, 15.0f), 0, Ayh.vDE(context, 14.0f));
            this.PLq.setEllipsize(TextUtils.TruncateAt.END);
            this.PLq.setSingleLine();
            this.PLq.setMaxLines(1);
            this.PLq.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    VH.this.EM.rJU();
                }
            });
            eVVar.addView(this.PLq, layoutParams2);
            eVVar.addView(new PLq(context, Color.argb(128, 0, 0, 0)));
        }
        eVVar.setVisibility(8);
        return eVVar;
    }

    private View Eq(Context context) {
        eV eVVar = new eV(context);
        eVVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        eVVar.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setText(iEF.Is(context, "tt_like_this_ad"));
        textView.setTextSize((float) (EM() ? 23 : 16));
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        eVVar.addView(textView, layoutParams);
        TextView textView2 = new TextView(context);
        textView2.setText(iEF.Is(context, "tt_feel_hint"));
        int i = 14;
        textView2.setTextSize((float) (EM() ? 14 : 10));
        textView2.setAlpha(0.5f);
        textView2.setTextColor(Color.parseColor("#161823"));
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        if (EM()) {
            layoutParams2.topMargin = Ayh.vDE(context, 4.0f);
        }
        eVVar.addView(textView2, layoutParams2);
        eV eVVar2 = new eV(context);
        eVVar2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        int vDE2 = Ayh.vDE(context, 16.0f);
        int vDE3 = Ayh.vDE(context, 12.0f);
        int vDE4 = Ayh.vDE(context, 8.0f);
        if (EM()) {
            layoutParams3.topMargin = vDE2;
            layoutParams3.bottomMargin = vDE2;
        } else {
            layoutParams3.topMargin = vDE3;
            layoutParams3.bottomMargin = vDE4;
        }
        eVVar.addView(eVVar2, layoutParams3);
        eVVar2.addView(new eV(context, 1, this.EM));
        eV eVVar3 = new eV(context, 2, this.EM);
        ViewGroup.LayoutParams layoutParams4 = eVVar3.getLayoutParams();
        boolean z = layoutParams4 instanceof LinearLayout.LayoutParams;
        LinearLayout.LayoutParams layoutParams5 = layoutParams4;
        if (!z) {
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2);
            layoutParams6.weight = 1.0f;
            layoutParams5 = layoutParams6;
        }
        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams7.leftMargin = vDE2;
        layoutParams7.rightMargin = vDE2;
        eVVar2.addView(eVVar3, layoutParams5);
        eVVar2.addView(new eV(context, 3, this.EM));
        PLq pLq = new PLq(context);
        this.bTR = pLq;
        eVVar.addView(pLq);
        this.rJU = new TextView(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        if (!EM()) {
            vDE2 = vDE4;
        }
        layoutParams8.topMargin = vDE2;
        this.rJU.setTextColor(-16777216);
        this.rJU.setPadding(vDE3, vDE4, vDE3, vDE4);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius((float) vDE4);
        gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
        this.rJU.setBackground(gradientDrawable);
        this.rJU.setText(iEF.Is(context, "tt_report_this_ad"));
        if (!EM()) {
            i = 12;
        }
        this.rJU.setTextSize((float) i);
        Drawable Eq2 = iEF.Eq(context, "tt_report_ad_arrow");
        Eq2.setBounds(0, 0, vDE3, vDE3);
        this.rJU.setCompoundDrawables((Drawable) null, (Drawable) null, Eq2, (Drawable) null);
        this.rJU.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                VH.this.Is();
            }
        });
        eVVar.addView(this.rJU, layoutParams8);
        return eVVar;
    }

    private void vDE(List<FilterWord> list) {
        this.Is.Is(list);
    }

    public void vDE() {
        View view = this.VH;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.Da;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        EM em = this.nO;
        if (em != null) {
            em.setVisibility(8);
        }
        nO nOVar = this.EM;
        if (nOVar != null) {
            FilterWord filterWord = this.Bm;
            if (filterWord != null) {
                nOVar.Is(filterWord);
            } else {
                nOVar.Is(nO.Is);
            }
            this.EM.Eq((String) null);
        }
    }

    public void Is() {
        View view = this.VH;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.Da;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        EM em = this.nO;
        if (em != null) {
            em.setVisibility(0);
        }
        nO nOVar = this.EM;
        if (nOVar != null && nOVar.Eq()) {
            this.Bm = this.EM.vDE();
        }
    }

    public void Is(FilterWord filterWord) {
        if (filterWord != null) {
            if (this.eV != null && TextUtils.isEmpty(this.EM.bTR())) {
                this.eV.setEnabled(!nO.Is.equals(filterWord));
            }
            if (eV.Is.equals(filterWord) || eV.vDE.equals(filterWord)) {
                this.rJU.setVisibility(8);
                this.bTR.setVisibility(8);
            }
            if (eV.Eq.equals(filterWord) || nO.Is.equals(filterWord)) {
                this.rJU.setVisibility(0);
                this.bTR.setVisibility(0);
            }
        }
    }

    public void Is(int i) {
        if (nO.Eq == i) {
            this.Bm = null;
            vDE();
        }
    }

    public void Is(String str) {
        Da da;
        Da da2 = this.PLq;
        if (da2 != null) {
            da2.setText(str);
        }
        if (TextUtils.isEmpty(str)) {
            nO nOVar = this.EM;
            if (nOVar != null && (da = this.eV) != null) {
                da.setEnabled(nOVar.Eq());
                return;
            }
            return;
        }
        Da da3 = this.eV;
        if (da3 != null) {
            da3.setEnabled(true);
        }
    }

    public void Is(List<FilterWord> list) {
        vDE(list);
    }
}
