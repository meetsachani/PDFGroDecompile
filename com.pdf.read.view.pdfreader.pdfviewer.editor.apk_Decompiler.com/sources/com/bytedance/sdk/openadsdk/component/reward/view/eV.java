package com.bytedance.sdk.openadsdk.component.reward.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.VH.EM;
import com.bytedance.sdk.openadsdk.VH.vDE;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.bTR;
import com.bytedance.sdk.openadsdk.core.widget.YWK;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.json.JSONObject;

public class eV extends com.bytedance.sdk.openadsdk.core.eV.eV {
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.component.reward.Is.Is Da;
    private uQ EM;
    private TextView Eq;
    private YWK Is;
    private boolean bTR;
    private TextView eV;
    private TextView rJU;
    /* access modifiers changed from: private */
    public TextView vDE;

    public static class Is implements com.bytedance.sdk.component.eV.YWK {
        private final WeakReference<ImageView> EM;
        /* access modifiers changed from: private */
        public final String Eq;
        /* access modifiers changed from: private */
        public final feP Is;
        private final String vDE;

        public Is(ImageView imageView, feP fep, String str, String str2) {
            this.EM = new WeakReference<>(imageView);
            this.Is = fep;
            this.vDE = str;
            this.Eq = str2;
        }

        public void Is(PLq pLq) {
            Object vDE2 = pLq.vDE();
            if (vDE2 != null) {
                ImageView imageView = this.EM.get();
                if (vDE2 instanceof Bitmap) {
                    if (imageView != null) {
                        imageView.setImageBitmap((Bitmap) vDE2);
                    }
                } else if (vDE2 instanceof Drawable) {
                    if (vDE2 instanceof AnimatedImageDrawable) {
                        ((AnimatedImageDrawable) vDE2).start();
                    }
                    if (imageView != null) {
                        imageView.setImageDrawable((Drawable) vDE2);
                    }
                }
                Eq.vDE(this.Is, this.Eq, "load_vast_icon_success", (JSONObject) null);
            }
        }

        public void Is(int i, String str, @Nullable Throwable th) {
            Is(i, str, this.vDE);
        }

        private void Is(int i, String str, String str2) {
            final int i2 = i;
            final String str3 = str;
            final String str4 = str2;
            Eq.Is((Da) new Da("load_vast_icon_fail") {
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("error_code", i2);
                        jSONObject.put("description", i2 + ":" + str3);
                        jSONObject.put("url", str4);
                    } catch (Throwable unused) {
                    }
                    Eq.vDE(Is.this.Is, Is.this.Eq, "load_vast_icon_fail", jSONObject);
                }
            });
        }
    }

    public eV(@NonNull Context context) {
        super(context);
        setOrientation(1);
        setVisibility(8);
        setBackgroundColor(-1);
    }

    private void EM() {
        this.bTR = true;
        feP fep = this.Da.vDE;
        int SFV = fep.SFV();
        if ((SFV == 43 || SFV == 44) && SSI.vDE(fep)) {
            Eq();
        } else if (this.Da.SFV == 1) {
            rJU();
        } else {
            eV();
        }
        if (this.vDE == null) {
            this.vDE = (TextView) this.Da.Ayh.findViewById(520093705);
        }
        TextView textView = this.vDE;
        if (textView != null) {
            textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int width = ((ViewGroup) eV.this.vDE.getParent()).getWidth();
                    if (width > 0) {
                        eV.this.vDE.setMaxWidth((int) (((float) width) * 0.45f));
                    }
                }
            });
            if (!fep.sZy()) {
                this.vDE.setText(fep.Pal() == 3 ? getButtonTextForNewStyleBar() : fep.tXw());
            } else if (fep.LCB() != null && TextUtils.isEmpty(fep.LCB().rJU())) {
                Ayh.Is((View) this.vDE, 8);
            }
        }
        if (!(this.EM == null || fep.Kc() == null || TextUtils.isEmpty(fep.Kc().Is()))) {
            String Is2 = fep.Kc().Is();
            if (fep.sZy()) {
                EM.Is(fep.Kc()).Eq(1).Is((com.bytedance.sdk.component.eV.YWK) new vDE(fep, fep.Kc().Is(), new Is(this.EM, fep, Is2, this.Da.eV)));
                if (!(fep.LCB() == null || fep.LCB().vDE() == null)) {
                    fep.LCB().vDE().vDE(0);
                }
            } else {
                com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(fep.Kc(), (ImageView) this.EM, fep);
            }
        }
        TextView textView2 = this.eV;
        if (textView2 != null) {
            textView2.setText(fep.qw());
        }
        TextView textView3 = this.rJU;
        if (textView3 != null) {
            textView3.setText(Is(fep));
        }
        if (this.Eq != null) {
            String DaZ = SSI.DaZ(this.Da.vDE);
            if (TextUtils.isEmpty(DaZ)) {
                DaZ = "Play now";
            }
            this.Eq.setText(DaZ);
            this.Eq.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (eV.this.Da != null) {
                        com.bytedance.sdk.openadsdk.component.reward.Is.Is(eV.this.Da);
                    }
                }
            });
        }
        YWK ywk = this.Is;
        if (ywk != null) {
            Ayh.Is((TextView) null, ywk, fep);
        }
        if (this.Da.SFV == 2 && fep.Pal() == 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.vDE.getLayoutParams();
            layoutParams.height = Ayh.vDE(this.Da.oGK, 55.0f);
            layoutParams.topMargin = Ayh.vDE(this.Da.oGK, 20.0f);
            this.vDE.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
            layoutParams2.bottomMargin = Ayh.vDE(this.Da.oGK, 12.0f);
            setLayoutParams(layoutParams2);
        }
        vDE();
    }

    private void eV() {
        setOrientation(0);
        setGravity(16);
        Context context = getContext();
        setPadding(Ayh.vDE(context, 16.0f), Ayh.vDE(context, 12.0f), Ayh.vDE(context, 16.0f), Ayh.vDE(context, 12.0f));
        uQ uQVar = new uQ(context);
        this.EM = uQVar;
        uQVar.setBackgroundColor(0);
        this.EM.setId(com.bytedance.sdk.openadsdk.utils.YWK.vDE);
        addView(this.EM, new LinearLayout.LayoutParams(Ayh.vDE(context, 48.0f), Ayh.vDE(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.eV.eV eVVar = new com.bytedance.sdk.openadsdk.core.eV.eV(context);
        eVVar.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.leftMargin = Ayh.vDE(context, 12.0f);
        layoutParams.weight = 1.0f;
        addView(eVVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.eV.Da da = new com.bytedance.sdk.openadsdk.core.eV.Da(context);
        this.eV = da;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        da.setEllipsize(truncateAt);
        this.eV.setGravity(16);
        this.eV.setSingleLine(true);
        this.eV.setTextSize(2, 17.0f);
        this.eV.setId(com.bytedance.sdk.openadsdk.utils.YWK.Eq);
        this.eV.setTextColor(-16777216);
        eVVar.addView(this.eV, new LinearLayout.LayoutParams(-1, -2));
        YWK ywk = new YWK(context);
        this.Is = ywk;
        ywk.setId(com.bytedance.sdk.openadsdk.utils.YWK.eV);
        eVVar.addView(this.Is, new LinearLayout.LayoutParams(-2, Ayh.vDE(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.eV.Da da2 = new com.bytedance.sdk.openadsdk.core.eV.Da(context);
        this.vDE = da2;
        da2.setGravity(17);
        this.vDE.setEllipsize(truncateAt);
        this.vDE.setSingleLine(true);
        this.vDE.setTextColor(-1);
        this.vDE.setTextSize(2, 16.0f);
        this.vDE.setId(520093705);
        this.vDE.setBackground(Is(context));
        this.vDE.setText(this.Da.vDE.tXw());
        addView(this.vDE, new LinearLayout.LayoutParams(Ayh.vDE(context, 164.0f), Ayh.vDE(context, 36.0f)));
    }

    private String getCnOrEnBtnText() {
        return this.Da.vDE.tm() != 4 ? "View" : "Install";
    }

    private void rJU() {
        Context context = getContext();
        setPadding(Ayh.vDE(context, 16.0f), Ayh.vDE(context, 16.0f), Ayh.vDE(context, 16.0f), Ayh.vDE(context, 24.0f));
        com.bytedance.sdk.openadsdk.core.eV.eV eVVar = new com.bytedance.sdk.openadsdk.core.eV.eV(context);
        eVVar.setOrientation(0);
        eVVar.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = Ayh.vDE(context, 12.0f);
        addView(eVVar, layoutParams);
        uQ uQVar = new uQ(context);
        this.EM = uQVar;
        uQVar.setBackgroundColor(0);
        this.EM.setId(com.bytedance.sdk.openadsdk.utils.YWK.vDE);
        eVVar.addView(this.EM, new LinearLayout.LayoutParams(Ayh.vDE(context, 48.0f), Ayh.vDE(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.eV.eV eVVar2 = new com.bytedance.sdk.openadsdk.core.eV.eV(context);
        eVVar2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = Ayh.vDE(context, 12.0f);
        eVVar.addView(eVVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.eV.Da da = new com.bytedance.sdk.openadsdk.core.eV.Da(context);
        this.eV = da;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        da.setEllipsize(truncateAt);
        this.eV.setGravity(16);
        this.eV.setSingleLine(true);
        this.eV.setTextSize(2, 17.0f);
        this.eV.setId(com.bytedance.sdk.openadsdk.utils.YWK.Eq);
        this.eV.setTextColor(-16777216);
        eVVar2.addView(this.eV, new LinearLayout.LayoutParams(-1, -2));
        YWK ywk = new YWK(context);
        this.Is = ywk;
        ywk.setId(com.bytedance.sdk.openadsdk.utils.YWK.eV);
        eVVar2.addView(this.Is, new LinearLayout.LayoutParams(-2, Ayh.vDE(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.eV.Da da2 = new com.bytedance.sdk.openadsdk.core.eV.Da(context);
        this.vDE = da2;
        da2.setGravity(17);
        this.vDE.setEllipsize(truncateAt);
        this.vDE.setSingleLine(true);
        this.vDE.setTextColor(-1);
        this.vDE.setTextSize(2, 16.0f);
        this.vDE.setId(520093705);
        this.vDE.setBackground(Is(context));
        this.vDE.setText(this.Da.vDE.tXw());
        addView(this.vDE, new LinearLayout.LayoutParams(-1, Ayh.vDE(context, 36.0f)));
    }

    public void Eq() {
        Context context = getContext();
        int vDE2 = Ayh.vDE(context, 12.0f);
        setPadding(vDE2, vDE2, vDE2, vDE2);
        com.bytedance.sdk.openadsdk.core.eV.eV eVVar = new com.bytedance.sdk.openadsdk.core.eV.eV(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        eVVar.setOrientation(0);
        eVVar.setGravity(16);
        addView(eVVar, layoutParams);
        uQ uQVar = new uQ(context);
        this.EM = uQVar;
        uQVar.setBackgroundColor(0);
        this.EM.setId(com.bytedance.sdk.openadsdk.utils.YWK.vDE);
        eVVar.addView(this.EM, new LinearLayout.LayoutParams(Ayh.vDE(context, 54.0f), Ayh.vDE(context, 54.0f)));
        com.bytedance.sdk.openadsdk.core.eV.eV eVVar2 = new com.bytedance.sdk.openadsdk.core.eV.eV(context);
        eVVar2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = Ayh.vDE(context, 12.0f);
        eVVar.addView(eVVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.eV.Da da = new com.bytedance.sdk.openadsdk.core.eV.Da(context);
        this.eV = da;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        da.setEllipsize(truncateAt);
        this.eV.setGravity(16);
        this.eV.setSingleLine(true);
        this.eV.setTextSize(2, 17.0f);
        this.eV.setId(com.bytedance.sdk.openadsdk.utils.YWK.Eq);
        this.eV.setTextColor(-16777216);
        eVVar2.addView(this.eV, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.eV.Da da2 = new com.bytedance.sdk.openadsdk.core.eV.Da(context);
        this.rJU = da2;
        da2.setTextColor(-16777216);
        this.rJU.setTextSize(2, 13.0f);
        this.rJU.setMaxLines(2);
        this.rJU.setAlpha(0.8f);
        this.rJU.setEllipsize(truncateAt);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = Ayh.vDE(context, 4.0f);
        eVVar2.addView(this.rJU, layoutParams3);
        com.bytedance.sdk.openadsdk.core.eV.eV eVVar3 = new com.bytedance.sdk.openadsdk.core.eV.eV(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = Ayh.vDE(context, 12.0f);
        eVVar3.setOrientation(0);
        addView(eVVar3, layoutParams4);
        com.bytedance.sdk.openadsdk.core.eV.Da da3 = new com.bytedance.sdk.openadsdk.core.eV.Da(context);
        this.Eq = da3;
        da3.setGravity(17);
        this.Eq.setEllipsize(truncateAt);
        this.Eq.setSingleLine(true);
        this.Eq.setTextColor(-16777216);
        this.Eq.setTextSize(2, 16.0f);
        this.Eq.setBackground(vDE(context));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, Ayh.vDE(context, 36.0f), 1.0f);
        layoutParams5.rightMargin = Ayh.vDE(context, 3.0f);
        eVVar3.addView(this.Eq, layoutParams5);
        com.bytedance.sdk.openadsdk.core.eV.Da da4 = new com.bytedance.sdk.openadsdk.core.eV.Da(context);
        this.vDE = da4;
        da4.setGravity(17);
        this.vDE.setEllipsize(truncateAt);
        this.vDE.setSingleLine(true);
        this.vDE.setTextColor(-1);
        this.vDE.setTextSize(2, 16.0f);
        this.vDE.setId(520093705);
        this.vDE.setBackground(Eq(context));
        this.vDE.setText(this.Da.vDE.tXw());
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, Ayh.vDE(context, 36.0f), 1.0f);
        layoutParams6.leftMargin = Ayh.vDE(context, 3.0f);
        eVVar3.addView(this.vDE, layoutParams6);
    }

    public String getButtonTextForNewStyleBar() {
        boolean z;
        String str;
        String bTR2 = sp.bTR(this.Da.oGK);
        if (bTR2 == null) {
            bTR2 = "";
        }
        try {
            z = bTR2.equals(Locale.ENGLISH.getLanguage());
        } catch (Throwable unused) {
            z = false;
        }
        if (TextUtils.isEmpty(this.Da.vDE.tXw())) {
            str = this.Da.vDE.tm() != 4 ? "View" : "Install";
        } else {
            str = this.Da.vDE.tXw();
            if (str == null || !sp.rJU(str) || str.length() <= 2) {
                if (str != null && !sp.rJU(str) && str.length() > 7 && z) {
                    str = getCnOrEnBtnText();
                }
            } else if (z) {
                str = getCnOrEnBtnText();
            }
        }
        if (z && !sp.rJU(str)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.vDE.getLayoutParams();
            layoutParams.bottomMargin = Ayh.vDE(this.Da.oGK, 4.0f);
            this.vDE.setLayoutParams(layoutParams);
        }
        return str;
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0 && !this.bTR) {
            EM();
        }
    }

    private String Is(feP fep) {
        if (!TextUtils.isEmpty(fep.qw())) {
            return fep.qw();
        }
        if (!TextUtils.isEmpty(fep.Io())) {
            return fep.Io();
        }
        return "";
    }

    public void vDE() {
        com.bytedance.sdk.openadsdk.core.vDE.eV eV2 = this.Da.zN.eV();
        final com.bytedance.sdk.openadsdk.core.vDE.vDE EM2 = this.Da.zN.EM();
        final feP fep = this.Da.vDE;
        if (fep.sY() != null) {
            if (!(fep.Pal() == 5 || this.vDE == null)) {
                if (fep.sY().eV) {
                    this.vDE.setOnClickListener(eV2);
                    this.vDE.setOnTouchListener(eV2);
                } else {
                    this.vDE.setOnClickListener(EM2);
                }
            }
            if (fep.Pal() == 1) {
                if (fep.sY().Is) {
                    Ayh.Is((View) this, (View.OnClickListener) eV2, "TTBaseVideoActivity#mRlDownloadBar");
                    Ayh.Is((View) this, (View.OnTouchListener) eV2, "TTBaseVideoActivity#mRlDownloadBar");
                    this.eV.setOnClickListener(eV2);
                    this.eV.setOnTouchListener(eV2);
                    this.Is.setOnClickListener(eV2);
                    this.Is.setOnTouchListener(eV2);
                    this.EM.setOnClickListener(eV2);
                    this.EM.setOnTouchListener(eV2);
                    return;
                }
                Ayh.Is((View) this, (View.OnClickListener) EM2, "TTBaseVideoActivity#mRlDownloadBar");
                this.eV.setOnClickListener(EM2);
                this.Is.setOnClickListener(EM2);
                this.EM.setOnClickListener(EM2);
            } else if (fep.Pal() == 5) {
                if (fep.sY().eV) {
                    AnonymousClass3 r1 = new bTR("VAST_ACTION_BUTTON", fep.LCB(), eV2) {
                    };
                    AnonymousClass4 r3 = new bTR("VAST_ICON", fep.LCB(), eV2) {
                    };
                    TextView textView = this.vDE;
                    if (textView != null) {
                        textView.setOnClickListener(r1);
                        this.vDE.setOnTouchListener(r1);
                    }
                    uQ uQVar = this.EM;
                    if (uQVar != null) {
                        uQVar.setOnClickListener(r3);
                        this.EM.setOnTouchListener(r3);
                    }
                    TextView textView2 = this.eV;
                    if (textView2 != null && !TextUtils.isEmpty(textView2.getText())) {
                        this.eV.setOnClickListener(r1);
                        this.eV.setOnTouchListener(r1);
                        return;
                    }
                    return;
                }
                AnonymousClass5 r0 = new View.OnClickListener() {
                    public void onClick(View view) {
                        View.OnClickListener onClickListener = EM2;
                        if (onClickListener != null) {
                            onClickListener.onClick(view);
                        }
                        if (view == null || !"VAST_ICON".equals(view.getTag(570425345))) {
                            if (fep.LCB() != null) {
                                fep.LCB().Is().bTR(eV.this.Da.iEF.eAq());
                            }
                        } else if (fep.LCB() != null && fep.LCB().vDE() != null) {
                            fep.LCB().vDE().Is(eV.this.Da.iEF.eAq());
                        }
                    }
                };
                TextView textView3 = this.vDE;
                if (textView3 != null) {
                    textView3.setOnClickListener(r0);
                }
                TextView textView4 = this.eV;
                if (textView4 != null && !TextUtils.isEmpty(textView4.getText())) {
                    this.eV.setOnClickListener(r0);
                }
                uQ uQVar2 = this.EM;
                if (uQVar2 != null) {
                    uQVar2.setTag(570425345, "VAST_ICON");
                    this.EM.setOnClickListener(EM2);
                }
            } else if (fep.sY().Eq) {
                Ayh.Is((View) this, (View.OnClickListener) eV2, "TTBaseVideoActivity#mRlDownloadBar");
                Ayh.Is((View) this, (View.OnTouchListener) eV2, "TTBaseVideoActivity#mRlDownloadBar");
            } else {
                Ayh.Is((View) this, (View.OnClickListener) EM2, "TTBaseVideoActivity#mRlDownloadBar");
            }
        }
    }

    public void Is() {
        Keyframe ofFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe ofFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe ofFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe ofFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe keyframe = ofFloat2;
        Keyframe keyframe2 = ofFloat3;
        Keyframe keyframe3 = ofFloat4;
        Keyframe ofFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe ofFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofKeyframe("scaleX", new Keyframe[]{ofFloat, keyframe, keyframe2, keyframe3, ofFloat5, ofFloat6}), PropertyValuesHolder.ofKeyframe("scaleY", new Keyframe[]{ofFloat, keyframe, keyframe2, keyframe3, ofFloat5, ofFloat6})});
        ofPropertyValuesHolder.setDuration(1000);
        ofPropertyValuesHolder.start();
    }

    public void Is(com.bytedance.sdk.openadsdk.component.reward.Is.Is is) {
        this.Da = is;
        if (is.vDE.Pal() == 1) {
            EM();
        }
    }

    private static Drawable Is(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#1A73E8"));
        gradientDrawable.setCornerRadius((float) Ayh.vDE(context, 18.0f));
        return gradientDrawable;
    }

    private static Drawable vDE(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#000000"));
        gradientDrawable.setAlpha(30);
        gradientDrawable.setCornerRadius((float) Ayh.vDE(context, 8.0f));
        return gradientDrawable;
    }

    private static Drawable Eq(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FE2C55"));
        gradientDrawable.setCornerRadius((float) Ayh.vDE(context, 8.0f));
        return gradientDrawable;
    }
}
