package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class vDE extends Dialog {
    private boolean Bm = false;
    private final Context Da;
    private Da EM;
    private Da Eq;
    public Is Is;
    private String PLq;
    private String VH;
    private View bTR;
    private String eAq;
    private com.bytedance.sdk.openadsdk.core.eV.Is eV;
    private String nO;
    private com.bytedance.sdk.openadsdk.core.eV.Is rJU;
    private EM vDE;
    private int vZ = -1;

    public interface Is {
        void Is();

        void vDE();
    }

    public vDE(Context context) {
        super(context, iEF.rJU(context, "tt_custom_dialog"));
        this.Da = context;
    }

    private void Is() {
        this.rJU.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Is is = vDE.this.Is;
                if (is != null) {
                    is.Is();
                }
            }
        });
        this.eV.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Is is = vDE.this.Is;
                if (is != null) {
                    is.vDE();
                }
            }
        });
    }

    private void vDE() {
        if (!TextUtils.isEmpty(this.nO)) {
            this.Eq.setText(this.nO);
            this.Eq.setVisibility(0);
        } else {
            this.Eq.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.VH)) {
            this.EM.setText(this.VH);
        }
        if (!TextUtils.isEmpty(this.PLq)) {
            this.rJU.setText(this.PLq);
        } else {
            this.rJU.setText(iEF.Is(uQ.Is(), "tt_postive_txt"));
        }
        if (!TextUtils.isEmpty(this.eAq)) {
            this.eV.setText(this.eAq);
        } else {
            this.eV.setText(iEF.Is(uQ.Is(), "tt_negtive_txt"));
        }
        int i = this.vZ;
        if (i != -1) {
            this.vDE.setImageResource(i);
            this.vDE.setVisibility(0);
        } else {
            this.vDE.setVisibility(8);
        }
        if (this.Bm) {
            this.bTR.setVisibility(8);
            this.eV.setVisibility(8);
            return;
        }
        this.eV.setVisibility(0);
        this.bTR.setVisibility(0);
    }

    public vDE Eq(String str) {
        this.eAq = str;
        return this;
    }

    public void onBackPressed() {
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(Is(this.Da));
        setCanceledOnTouchOutside(false);
        vDE();
        Is();
    }

    public void show() {
        super.show();
        vDE();
    }

    private View Is(Context context) {
        Context context2 = context;
        bTR btr = new bTR(context2);
        btr.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        eV eVVar = new eV(context2);
        RelativeLayout.LayoutParams BsUTWEAMAI = C3038OoooO.BsUTWEAMAI(-1, -2, 13);
        eVVar.setMinimumWidth(Is(260.0f));
        eVVar.setPadding(0, Is(32.0f), 0, 0);
        eVVar.setBackground(PLq.Is(context2, "tt_custom_dialog_bg"));
        eVVar.setOrientation(1);
        eVVar.setLayoutParams(BsUTWEAMAI);
        this.Eq = new Da(context2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = Is(16.0f);
        layoutParams.rightMargin = Is(16.0f);
        layoutParams.bottomMargin = Is(16.0f);
        this.Eq.setGravity(17);
        this.Eq.setVisibility(0);
        this.Eq.setTextColor(Color.parseColor("#333333"));
        this.Eq.setTextSize(18.0f);
        this.Eq.setLayoutParams(layoutParams);
        this.vDE = new EM(context2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.leftMargin = Is(16.0f);
        layoutParams2.rightMargin = Is(16.0f);
        layoutParams2.bottomMargin = Is(10.0f);
        this.vDE.setMaxHeight(Is(150.0f));
        this.vDE.setMaxWidth(Is(150.0f));
        this.vDE.setVisibility(0);
        this.vDE.setLayoutParams(layoutParams2);
        this.EM = new Da(context2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = Is(20.0f);
        layoutParams3.rightMargin = Is(20.0f);
        this.EM.setGravity(17);
        this.EM.setLineSpacing((float) Is(3.0f), 1.2f);
        this.EM.setTextSize(18.0f);
        this.EM.setTextColor(Color.parseColor("#000000"));
        this.EM.setLayoutParams(layoutParams3);
        View view = new View(context2);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 1);
        layoutParams4.topMargin = Is(32.0f);
        view.setBackgroundColor(Color.parseColor("#E4E4E4"));
        view.setLayoutParams(layoutParams4);
        eV eVVar2 = new eV(context2);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        eVVar2.setOrientation(0);
        eVVar2.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.eV.Is is = new com.bytedance.sdk.openadsdk.core.eV.Is(context2);
        this.eV = is;
        is.setId(520093718);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2);
        layoutParams6.leftMargin = Is(10.0f);
        layoutParams6.weight = 1.0f;
        this.eV.setPadding(0, Is(16.0f), 0, Is(16.0f));
        this.eV.setBackground((Drawable) null);
        this.eV.setGravity(17);
        this.eV.setSingleLine(true);
        this.eV.setTextColor(Color.parseColor("#999999"));
        this.eV.setTextSize(16.0f);
        this.eV.setLayoutParams(layoutParams6);
        this.bTR = new View(context2);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(1, -1);
        this.bTR.setBackgroundColor(Color.parseColor("#E4E4E4"));
        this.bTR.setLayoutParams(layoutParams7);
        this.rJU = new com.bytedance.sdk.openadsdk.core.eV.Is(context2);
        this.eV.setId(520093719);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(0, -2);
        layoutParams8.rightMargin = Is(10.0f);
        layoutParams8.weight = 1.0f;
        this.rJU.setPadding(0, Is(16.0f), 0, Is(16.0f));
        this.rJU.setBackground((Drawable) null);
        this.rJU.setGravity(17);
        this.rJU.setSingleLine(true);
        this.rJU.setTextColor(Color.parseColor("#38ADFF"));
        this.rJU.setTextSize(16.0f);
        this.rJU.setLayoutParams(layoutParams8);
        btr.addView(eVVar);
        eVVar.addView(this.Eq);
        eVVar.addView(this.vDE);
        eVVar.addView(this.EM);
        eVVar.addView(view);
        eVVar.addView(eVVar2);
        eVVar2.addView(this.eV);
        eVVar2.addView(this.bTR);
        eVVar2.addView(this.rJU);
        return btr;
    }

    public vDE vDE(String str) {
        this.PLq = str;
        return this;
    }

    private int Is(float f) {
        return Ayh.vDE(getContext(), f);
    }

    public vDE Is(Is is) {
        this.Is = is;
        return this;
    }

    public vDE Is(String str) {
        this.VH = str;
        return this;
    }
}
