package com.bytedance.sdk.openadsdk.Eq;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.eV.vDE;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import java.util.Locale;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class eAq extends Dialog {
    /* access modifiers changed from: private */
    public Da EM;
    /* access modifiers changed from: private */
    public vDE Eq;
    private eV Is;
    /* access modifiers changed from: private */
    public final nO bTR;
    /* access modifiers changed from: private */
    public Da eV;
    private EM rJU;
    /* access modifiers changed from: private */
    public Is vDE;

    public interface Is {
        void Eq();

        void Is();

        void Is(int i, FilterWord filterWord, String str);

        void vDE();
    }

    public eAq(@NonNull Context context, nO nOVar) {
        super(context, iEF.rJU(context, "tt_quick_option_dialog"));
        setCanceledOnTouchOutside(false);
        this.bTR = nOVar;
    }

    public void dismiss() {
        vDE();
        super.dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        eV Is2 = Is(uQ.Is());
        this.Is = Is2;
        setContentView(Is2);
        Is((View) this.Is);
        Eq();
        Is();
        EM();
    }

    public void show() {
        super.show();
        Is is = this.vDE;
        if (is != null) {
            is.Is();
        }
    }

    private void EM() {
        setOnCancelListener(new DialogInterface.OnCancelListener() {
            public void onCancel(DialogInterface dialogInterface) {
                if (eAq.this.vDE != null) {
                    eAq.this.vDE.Eq();
                }
            }
        });
    }

    private void Eq() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Window window = getWindow();
        if (window != null) {
            if (window.getDecorView() != null) {
                window.getDecorView().setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
        }
    }

    private void Is(View view) {
        Is((EditText) this.Eq);
        nO nOVar = this.bTR;
        if (nOVar != null) {
            String bTR2 = nOVar.bTR();
            if (!TextUtils.isEmpty(bTR2)) {
                this.Eq.setText(bTR2);
                this.EM.setText(String.format(Locale.getDefault(), "%d%s", new Object[]{Integer.valueOf(bTR2.length()), "/200"}));
            }
            this.eV.setEnabled(!TextUtils.isEmpty(bTR2));
        }
        this.eV.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                String obj = eAq.this.Eq.getText().toString();
                if (eAq.this.vDE != null) {
                    eAq.this.vDE.Is(4, nO.Is, obj);
                }
                eAq.this.dismiss();
            }
        });
        this.rJU.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (eAq.this.vDE != null) {
                    eAq.this.vDE.vDE();
                }
                eAq.this.dismiss();
            }
        });
        this.Eq.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable editable) {
            }

            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                Da da;
                int round = Math.round((float) charSequence.length());
                eAq.this.EM.setText(OooOOO0.DxDJysLV5r(round, "/200"));
                boolean z = true;
                if (round <= 0) {
                    da = eAq.this.eV;
                    if (eAq.this.bTR == null || TextUtils.isEmpty(eAq.this.bTR.bTR())) {
                        z = false;
                    }
                } else if (!eAq.this.eV.isEnabled()) {
                    da = eAq.this.eV;
                } else {
                    return;
                }
                da.setEnabled(z);
            }
        });
    }

    public void vDE() {
        InputMethodManager inputMethodManager;
        vDE vde = this.Eq;
        if (vde != null && (inputMethodManager = (InputMethodManager) vde.getContext().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(this.Is.getWindowToken(), 0);
        }
    }

    public static void Is(EditText editText) {
        editText.setFilters(new InputFilter[]{new InputFilter() {
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                while (i < i2) {
                    int type = Character.getType(charSequence.charAt(i));
                    if (type == 19 || type == 28) {
                        return "";
                    }
                    i++;
                }
                return null;
            }
        }, new InputFilter.LengthFilter(200)});
    }

    public void Is(Is is) {
        this.vDE = is;
    }

    public void Is() {
        vDE vde = this.Eq;
        if (vde != null) {
            vde.requestFocus();
            Window window = getWindow();
            if (window != null) {
                window.setSoftInputMode(5);
            }
        }
    }

    public void Is(String str, feP fep) {
        nO nOVar = this.bTR;
        if (nOVar != null) {
            nOVar.Is(str, fep);
        }
    }

    private eV Is(Context context) {
        Context context2 = context;
        eV eVVar = new eV(context2);
        eVVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        eVVar.setOrientation(1);
        eVVar.setBackground(PLq.Is(context2, "tt_dislike_dialog_bg"));
        bTR btr = new bTR(context2);
        btr.setLayoutParams(new LinearLayout.LayoutParams(-1, Ayh.vDE(context2, 48.0f)));
        this.rJU = new EM(context2);
        int vDE2 = Ayh.vDE(context2, 24.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(vDE2, vDE2);
        layoutParams.addRule(16);
        layoutParams.addRule(11);
        int vDE3 = Ayh.vDE(context2, 10.0f);
        layoutParams.topMargin = vDE3;
        layoutParams.rightMargin = vDE3;
        this.rJU.setLayoutParams(layoutParams);
        this.rJU.setClickable(true);
        this.rJU.setFocusable(true);
        this.rJU.setImageDrawable(PLq.Is(context2, "tt_titlebar_close_seletor"));
        Da da = new Da(context2);
        RelativeLayout.LayoutParams BsUTWEAMAI = C3038OoooO.BsUTWEAMAI(-1, -2, 16);
        BsUTWEAMAI.topMargin = Ayh.vDE(context2, 12.0f);
        da.setLayoutParams(BsUTWEAMAI);
        da.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        da.setGravity(17);
        da.setSingleLine(true);
        da.setText(iEF.Is(context2, "tt_other_reason"));
        da.setTextColor(Color.parseColor("#161823"));
        da.setTextSize(15.0f);
        da.setTypeface(Typeface.defaultFromStyle(0));
        View view = new View(context2);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, Ayh.vDE(context2, 0.5f)));
        view.setBackgroundColor(Color.argb(51, 22, 24, 35));
        eV eVVar2 = new eV(context2);
        eVVar2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        eVVar2.setOrientation(1);
        vDE vde = new vDE(context2);
        this.Eq = vde;
        vde.setFilters(new InputFilter[]{new InputFilter.LengthFilter(200), new InputFilter.AllCaps()});
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = Ayh.vDE(context2, 16.0f);
        layoutParams2.rightMargin = Ayh.vDE(context2, 16.0f);
        layoutParams2.topMargin = Ayh.vDE(context2, 11.5f);
        this.Eq.setLayoutParams(layoutParams2);
        this.Eq.setLines(4);
        this.Eq.setGravity(48);
        this.Eq.setTextSize(15.0f);
        this.Eq.setTextColor(Color.rgb(22, 24, 35));
        this.Eq.setHintTextColor(Color.parseColor("#57161823"));
        this.Eq.setBackground((Drawable) null);
        this.Eq.setImeOptions(268435456);
        eV eVVar3 = new eV(context2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        int vDE4 = Ayh.vDE(context2, 16.0f);
        int vDE5 = Ayh.vDE(context2, 17.0f);
        eVVar3.setPadding(vDE4, vDE5, vDE4, vDE5);
        eVVar3.setLayoutParams(layoutParams3);
        eVVar3.setOrientation(0);
        this.EM = new Da(context2);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.gravity = 8388611;
        this.EM.setLayoutParams(layoutParams4);
        this.EM.setText("0/200");
        this.EM.setGravity(8388611);
        this.EM.setTextColor(Color.parseColor("#57161823"));
        this.EM.setTextSize(15.0f);
        this.eV = new Da(context2);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 8388613;
        this.eV.setLayoutParams(layoutParams5);
        this.eV.setTextSize(14.0f);
        this.eV.setTextColor(-1);
        this.eV.setVisibility(0);
        this.eV.setSingleLine(true);
        int vDE6 = Ayh.vDE(context2, 27.0f);
        int vDE7 = Ayh.vDE(context2, 5.0f);
        this.eV.setPadding(vDE6, vDE7, vDE6, vDE7);
        int vDE8 = Ayh.vDE(context2, 6.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f = (float) vDE8;
        gradientDrawable.setCornerRadius(f);
        int rgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(rgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(f);
        gradientDrawable2.setColor(rgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        this.eV.setBackground(stateListDrawable);
        this.eV.setText(iEF.Is(context2, "tt_done"));
        this.eV.setEnabled(false);
        eVVar.addView(btr);
        eVVar.addView(view);
        eVVar.addView(eVVar2);
        btr.addView(this.rJU);
        btr.addView(da);
        eVVar2.addView(this.Eq);
        eVVar2.addView(eVVar3);
        eVVar3.addView(this.EM);
        eVVar3.addView(this.eV);
        return eVVar;
    }
}
