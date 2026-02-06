package com.bytedance.sdk.openadsdk.common;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.Is;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import org.json.JSONException;
import org.json.JSONObject;

public class uQ extends Dialog {
    /* access modifiers changed from: private */
    public static final String[] vDE = {"SDK version", "App", "App version", "OS", "Device", "Creative info"};
    /* access modifiers changed from: private */
    public TextView EM;
    /* access modifiers changed from: private */
    public String Eq = "";
    private final Handler Is = new Handler(Looper.getMainLooper());
    private Button eV;
    private ImageView rJU;

    public uQ(@NonNull Context context) {
        super(context, iEF.rJU(context, "tt_privacy_dialog_theme_ad_report"));
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(Is(getContext()), new ViewGroup.LayoutParams(Ayh.Eq(getContext()), (int) (((double) Ayh.eV(getContext())) * 0.9d)));
        vDE();
        if (getWindow() != null) {
            getWindow().setGravity(80);
        }
    }

    public void show() {
        try {
            super.show();
            this.Is.postDelayed(new Runnable() {
                public void run() {
                    uQ.this.EM.setText(uQ.this.Eq);
                }
            }, 1000);
        } catch (Exception e) {
            ApmHelper.reportCustomError("showPrivacyAdReportDialogError", "showPrivacyAdReportDialogError", e);
        }
    }

    private void vDE() {
        final String rJU2 = sp.rJU();
        final String Da = sp.Da();
        final String str = "Android " + Build.VERSION.RELEASE;
        final String str2 = Build.BRAND + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Build.MODEL;
        this.eV.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ClipboardManager clipboardManager = (ClipboardManager) uQ.this.getContext().getSystemService("clipboard");
                if (clipboardManager != null) {
                    StringBuilder sb = new StringBuilder();
                    String[] strArr = {BuildConfig.VERSION_NAME, rJU2, Da, str, str2, uQ.this.Eq};
                    for (int i = 0; i < uQ.vDE.length; i++) {
                        sb.append(uQ.vDE[i]);
                        sb.append(": ");
                        sb.append(strArr[i]);
                        sb.append("\n");
                    }
                    try {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("pangle sdk build info", sb));
                    } catch (Throwable unused) {
                    }
                }
            }
        });
        this.rJU.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                uQ.this.EM.setText("loading ...");
                uQ.this.cancel();
            }
        });
    }

    public void Is(String str, feP fep) {
        JSONObject jSONObject;
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject = new JSONObject(str);
            } else {
                jSONObject = fep.dP();
            }
            this.Eq = Is.Is(jSONObject).toString();
        } catch (JSONException e) {
            ySz.Eq("TTPrivacyAdReportDialog", e.getMessage());
        }
    }

    private View Is(Context context) {
        Context context2 = context;
        eV eVVar = new eV(context2);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        eVVar.setBackground(PLq.Is(context2, "tt_ad_report_info_bg"));
        eVVar.setOrientation(1);
        eVVar.setLayoutParams(layoutParams);
        bTR btr = new bTR(context2);
        btr.setLayoutParams(new ViewGroup.LayoutParams(-1, Is(44.0f)));
        Da da = new Da(context2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(Is(191.0f), Is(24.0f));
        layoutParams2.addRule(13);
        da.setGravity(17);
        da.setText("Ad Report");
        da.setTextColor(Color.parseColor("#161823"));
        da.setTextSize(1, 17.0f);
        da.setLayoutParams(layoutParams2);
        this.rJU = new EM(context2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(Is(40.0f), Is(44.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.rightMargin = Is(8.0f);
        this.rJU.setPadding(Is(12.0f), Is(14.0f), Is(12.0f), Is(14.0f));
        this.rJU.setImageResource(iEF.EM(context2, "tt_ad_xmark"));
        this.rJU.setLayoutParams(layoutParams3);
        View view = new View(context2);
        ViewGroup.LayoutParams layoutParams4 = new ViewGroup.LayoutParams(-1, Is(0.5f));
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        view.setLayoutParams(layoutParams4);
        ScrollView scrollView = new ScrollView(context2);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams5.leftMargin = Is(16.0f);
        layoutParams5.rightMargin = Is(16.0f);
        layoutParams5.weight = 1.0f;
        layoutParams5.setMarginStart(Is(16.0f));
        layoutParams5.setMarginEnd(Is(16.0f));
        scrollView.setLayoutParams(layoutParams5);
        eV eVVar2 = new eV(context2);
        ViewGroup.LayoutParams layoutParams6 = new ViewGroup.LayoutParams(-1, -1);
        eVVar2.setOrientation(1);
        eVVar2.setLayoutParams(layoutParams6);
        String rJU2 = sp.rJU();
        String Da = sp.Da();
        eV Is2 = Is(context2, "SDK version", BuildConfig.VERSION_NAME);
        eV Is3 = Is(context2, "App", rJU2);
        eV Is4 = Is(context2, "App version", Da);
        eV Is5 = Is(context2, "OS", "Android " + Build.VERSION.RELEASE);
        eV Is6 = Is(context2, "Device", Build.BRAND + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Build.MODEL);
        eV Is7 = Is(context2, "Creative info", "loading ...");
        eV eVVar3 = new eV(context2);
        eV eVVar4 = Is7;
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, Is(76.0f));
        eVVar3.setBackgroundColor(-1);
        eVVar3.setLayoutParams(layoutParams7);
        this.eV = new Button(context2);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -1);
        int Is8 = Is(16.0f);
        layoutParams8.setMargins(Is8, Is8, Is8, Is8);
        this.eV.setBackground(PLq.Is(context2, "tt_ad_report_info_button_bg"));
        this.eV.setText("copy all");
        this.eV.setTextColor(Color.parseColor("#333333"));
        this.eV.setTextSize(14.0f);
        this.eV.setLayoutParams(layoutParams8);
        eVVar.addView(btr);
        btr.addView(da);
        btr.addView(this.rJU);
        eVVar.addView(view);
        eVVar.addView(scrollView);
        scrollView.addView(eVVar2);
        eVVar2.addView(Is2);
        eVVar2.addView(Is3);
        eVVar2.addView(Is4);
        eVVar2.addView(Is5);
        eVVar2.addView(Is6);
        eVVar2.addView(eVVar4);
        eVVar.addView(eVVar3);
        eVVar3.addView(this.eV);
        return eVVar;
    }

    private eV Is(Context context, String str, String str2) {
        eV eVVar = new eV(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, str.equals("Creative info") ? -2 : Is(74.0f));
        eVVar.setOrientation(1);
        eVVar.setPadding(0, Is(16.0f), 0, Is(16.0f));
        eVVar.setLayoutParams(layoutParams);
        Da da = new Da(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = Is(7.0f);
        da.setIncludeFontPadding(false);
        da.setText(str);
        da.setTextColor(Color.parseColor("#333333"));
        da.setTextSize(16.0f);
        da.setTypeface(Typeface.defaultFromStyle(1));
        da.setLayoutParams(layoutParams2);
        eVVar.addView(da);
        Da da2 = new Da(context);
        if (str.equals("Creative info")) {
            this.EM = da2;
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        da2.setIncludeFontPadding(false);
        da2.setTextColor(Color.parseColor("#666666"));
        da2.setText(str2);
        da2.setTextSize(14.0f);
        da2.setLayoutParams(layoutParams3);
        eVVar.addView(da2);
        return eVVar;
    }

    private int Is(float f) {
        return Ayh.vDE(getContext(), f);
    }
}
