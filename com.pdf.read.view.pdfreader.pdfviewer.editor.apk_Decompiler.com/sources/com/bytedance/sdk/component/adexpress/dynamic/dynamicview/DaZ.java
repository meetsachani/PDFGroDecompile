package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.eV.PLq;
import com.bytedance.sdk.component.adexpress.rJU.Is;
import com.bytedance.sdk.component.utils.iEF;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.text.DecimalFormat;
import java.util.ArrayList;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONException;

public class DaZ extends rJU {
    public DaZ(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        this.Da += 6;
        if (this.eAq.Ayh()) {
            Is is = new Is(context, this.eAq.bTR(), this.eAq.eV(), 1, this.eAq.Da());
            this.sWS = is;
            is.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            this.sWS = textView;
            textView.setIncludeFontPadding(false);
        }
        this.sWS.setTag(Integer.valueOf(getClickArea()));
        addView(this.sWS, getWidgetLayoutParams());
    }

    private boolean Is() {
        DynamicRootView dynamicRootView = this.Bm;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || this.Bm.getRenderRequest().nO() == 4) ? false : true;
    }

    private void PLq() {
        if (this.sWS instanceof Is) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            } catch (JSONException unused) {
                arrayList.add(text);
            }
            ((Is) this.sWS).setMaxLines(1);
            ((Is) this.sWS).setTextColor(this.eAq.bTR());
            ((Is) this.sWS).setTextSize(this.eAq.eV());
            ((Is) this.sWS).setAnimationText(arrayList);
            ((Is) this.sWS).setAnimationType(this.eAq.Ki());
            ((Is) this.sWS).setAnimationDuration(this.eAq.Vf() * 1000);
            ((Is) this.sWS).Is();
        }
    }

    private void nO() {
        int Is;
        if (C3038OoooO.OooOOOo(this.vZ, "source") || C3038OoooO.OooOOOo(this.vZ, "title") || C3038OoooO.OooOOOo(this.vZ, "text_star")) {
            int[] vDE = PLq.vDE(this.eAq.rJU(), this.eAq.eV(), true);
            int Is2 = (int) bTR.Is(getContext(), (float) this.eAq.vDE());
            int Is3 = (int) bTR.Is(getContext(), (float) this.eAq.Eq());
            int Is4 = (int) bTR.Is(getContext(), (float) this.eAq.EM());
            int Is5 = (int) bTR.Is(getContext(), (float) this.eAq.Is());
            int min = Math.min(Is2, Is5);
            if (!C3038OoooO.OooOOOo(this.vZ, "source") || (Is = ((this.Da - ((int) bTR.Is(getContext(), this.eAq.eV()))) - Is2) - Is5) <= 1 || Is > min * 2) {
                int i = (((vDE[1] + Is2) + Is5) - this.Da) - 2;
                if (i > 1) {
                    if (i <= min * 2) {
                        int i2 = i / 2;
                        this.sWS.setPadding(Is3, Is2 - i2, Is4, Is5 - (i - i2));
                    } else if (i > Is2 + Is5) {
                        final int i3 = (i - Is2) - Is5;
                        this.sWS.setPadding(Is3, 0, Is4, 0);
                        if (i3 <= ((int) bTR.Is(getContext(), 1.0f)) + 1) {
                            ((TextView) this.sWS).setTextSize(this.eAq.eV() - 1.0f);
                        } else if (i3 <= (((int) bTR.Is(getContext(), 1.0f)) + 1) * 2) {
                            ((TextView) this.sWS).setTextSize(this.eAq.eV() - 2.0f);
                        } else {
                            post(new Runnable() {
                                public void run() {
                                    try {
                                        ViewGroup.LayoutParams layoutParams = DaZ.this.sWS.getLayoutParams();
                                        DaZ daZ = DaZ.this;
                                        layoutParams.height = daZ.Da + i3;
                                        daZ.sWS.setLayoutParams(layoutParams);
                                        DaZ.this.sWS.setTranslationY((float) (-i3));
                                        ((ViewGroup) DaZ.this.sWS.getParent()).setClipChildren(false);
                                        ((ViewGroup) DaZ.this.sWS.getParent().getParent()).setClipChildren(false);
                                    } catch (Throwable unused) {
                                    }
                                }
                            });
                        }
                    } else if (Is2 > Is5) {
                        this.sWS.setPadding(Is3, Is2 - (i - min), Is4, Is5 - min);
                    } else {
                        this.sWS.setPadding(Is3, Is2 - min, Is4, Is5 - (i - min));
                    }
                } else {
                    return;
                }
            } else {
                int i4 = Is / 2;
                this.sWS.setPadding(Is3, Is2 - i4, Is4, Is5 - (Is - i4));
                return;
            }
        }
        if (C3038OoooO.OooOOOo(this.vZ, "fillButton")) {
            this.sWS.setTextAlignment(2);
            ((TextView) this.sWS).setGravity(17);
        }
    }

    public boolean VH() {
        int i;
        double d;
        super.VH();
        if (TextUtils.isEmpty(getText())) {
            this.sWS.setVisibility(4);
            return true;
        } else if (this.eAq.Ayh()) {
            PLq();
            return true;
        } else {
            ((TextView) this.sWS).setText(this.eAq.rJU());
            ((TextView) this.sWS).setTextDirection(5);
            this.sWS.setTextAlignment(this.eAq.Da());
            ((TextView) this.sWS).setTextColor(this.eAq.bTR());
            ((TextView) this.sWS).setTextSize(this.eAq.eV());
            if (!this.eAq.HO()) {
                ((TextView) this.sWS).setMaxLines(1);
                ((TextView) this.sWS).setGravity(17);
                ((TextView) this.sWS).setEllipsize(TextUtils.TruncateAt.END);
            } else {
                int iEF = this.eAq.iEF();
                if (iEF > 0) {
                    ((TextView) this.sWS).setLines(iEF);
                    ((TextView) this.sWS).setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            Da da = this.vZ;
            if (!(da == null || da.nO() == null)) {
                if (!EM.vDE() || !Is() || (!C3038OoooO.OooOOOo(this.vZ, "text_star") && !C3038OoooO.OooOOOo(this.vZ, "score-count") && !C3038OoooO.OooOOOo(this.vZ, "score-count-type-1") && !C3038OoooO.OooOOOo(this.vZ, "score-count-type-2"))) {
                    if (C3038OoooO.OooOOOo(this.vZ, "score-count") || C3038OoooO.OooOOOo(this.vZ, "score-count-type-2")) {
                        try {
                            i = Integer.parseInt(getText());
                        } catch (NumberFormatException unused) {
                            i = -1;
                        }
                        if (i < 0) {
                            try {
                                if (EM.vDE()) {
                                    setVisibility(8);
                                    return true;
                                }
                                this.sWS.setVisibility(0);
                            } catch (Exception unused2) {
                            }
                        }
                        if (TextUtils.equals(this.vZ.nO().vDE(), "score-count-type-2")) {
                            ((TextView) this.sWS).setText(String.format(new DecimalFormat("(###,###,###)").format((long) i), new Object[]{Integer.valueOf(i)}));
                            ((TextView) this.sWS).setGravity(17);
                            return true;
                        }
                        Is((TextView) this.sWS, i, getContext(), "tt_comment_num");
                    } else if (C3038OoooO.OooOOOo(this.vZ, "text_star")) {
                        try {
                            d = Double.parseDouble(getText());
                        } catch (Exception unused3) {
                            d = -1.0d;
                        }
                        if (d < 0.0d || d > 5.0d) {
                            if (EM.vDE()) {
                                setVisibility(8);
                                return true;
                            }
                            this.sWS.setVisibility(0);
                        }
                        ((TextView) this.sWS).setIncludeFontPadding(false);
                        ((TextView) this.sWS).setText(String.format("%.1f", new Object[]{Double.valueOf(d)}));
                    } else if (TextUtils.equals("privacy-detail", this.vZ.nO().vDE())) {
                        ((TextView) this.sWS).setText("Permission list | Privacy policy");
                    } else if (C3038OoooO.OooOOOo(this.vZ, "development-name")) {
                        ((TextView) this.sWS).setText(iEF.Is(EM.Is(), "tt_text_privacy_development") + getText());
                    } else if (C3038OoooO.OooOOOo(this.vZ, "app-version")) {
                        ((TextView) this.sWS).setText(iEF.Is(EM.Is(), "tt_text_privacy_app_version") + getText());
                    } else {
                        ((TextView) this.sWS).setText(getText());
                    }
                    this.sWS.setTextAlignment(this.eAq.Da());
                    ((TextView) this.sWS).setGravity(this.eAq.VH());
                    if (EM.vDE()) {
                        nO();
                    }
                } else {
                    setVisibility(8);
                    return true;
                }
            }
            return true;
        }
    }

    public String getText() {
        String rJU = this.eAq.rJU();
        if (TextUtils.isEmpty(rJU)) {
            if (!EM.vDE() && C3038OoooO.OooOOOo(this.vZ, "text_star")) {
                rJU = CampaignEx.CLICKMODE_ON;
            }
            if (!EM.vDE() && C3038OoooO.OooOOOo(this.vZ, "score-count")) {
                rJU = "6870";
            }
        }
        return (C3038OoooO.OooOOOo(this.vZ, "title") || C3038OoooO.OooOOOo(this.vZ, "subtitle")) ? rJU.replace("\n", "") : rJU;
    }

    public void Is(TextView textView, int i, Context context, String str) {
        String format = String.format(iEF.Is(context, str), new Object[]{Integer.valueOf(i)});
        textView.setText("(" + format + ")");
        if (i == -1) {
            textView.setVisibility(8);
        }
    }
}
