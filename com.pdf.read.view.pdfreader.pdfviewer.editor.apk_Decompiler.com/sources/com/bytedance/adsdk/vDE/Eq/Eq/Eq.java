package com.bytedance.adsdk.vDE.Eq.Eq;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.nO;
import com.bytedance.adsdk.vDE.rJU.rJU;
import com.bytedance.adsdk.vDE.ySz;
import java.util.ArrayList;
import java.util.List;

public class Eq extends EM {
    private LinearLayout Da;
    private final List<TextView> PLq = new ArrayList();
    private final LinearLayout.LayoutParams VH = new LinearLayout.LayoutParams(-2, -2);
    private String eAq;
    private final List<String> nO = new ArrayList();

    public Eq(VH vh, eV eVVar, Context context) {
        super(vh, eVVar);
        List<nO.Is> Eq;
        nO nOVar = this.bTR;
        if (nOVar != null && (Eq = nOVar.Eq()) != null && Eq.size() > 0) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.Da = linearLayout;
            int i = 0;
            linearLayout.setOrientation(0);
            vDE(Eq.get(0).bTR);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(80);
            this.Da.addView(linearLayout2);
            List<String> eAq2 = eAq();
            while (i < Eq.size()) {
                nO.Is is = Eq.get(i);
                TextView textView = new TextView(context);
                Is(textView, is, (eAq2 == null || i >= eAq2.size()) ? "" : eAq2.get(i));
                int i2 = is.rJU;
                if (i2 != 0) {
                    this.VH.bottomMargin = (int) (rJU.Is() * ((float) i2));
                    linearLayout2.addView(textView, this.VH);
                } else {
                    linearLayout2.addView(textView);
                }
                i++;
            }
            float Is = rJU.Is();
            Is((View) this.Da, (int) (((float) this.bTR.Is()) * Is), (int) (((float) this.bTR.vDE()) * Is));
        }
    }

    private void Eq(float f) {
        List<nO.Is> Eq;
        nO nOVar = this.bTR;
        if (nOVar != null && (Eq = nOVar.Eq()) != null && Eq.size() > 0) {
            this.Da.setOrientation(0);
            this.Da.setGravity(17);
            if (this.Da.getChildCount() > 0) {
                LinearLayout linearLayout = (LinearLayout) this.Da.getChildAt(0);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(80);
                this.Da.removeAllViews();
                if (linearLayout.getChildCount() == Eq.size()) {
                    List<String> eAq2 = eAq();
                    this.PLq.clear();
                    int i = 0;
                    while (i < Eq.size()) {
                        nO.Is is = Eq.get(i);
                        TextView textView = (TextView) linearLayout.getChildAt(i);
                        this.PLq.add(textView);
                        Is(textView, is, (eAq2 == null || i >= eAq2.size()) ? "" : eAq2.get(i));
                        i++;
                    }
                    linearLayout.removeAllViews();
                    for (int i2 = 0; i2 < Eq.size(); i2++) {
                        TextView textView2 = this.PLq.get(i2);
                        textView2.setAlpha(f);
                        linearLayout.setAlpha(f);
                        int i3 = Eq.get(i2).rJU;
                        if (i3 != 0) {
                            this.VH.bottomMargin = (int) (rJU.Is() * ((float) i3));
                            linearLayout.addView(textView2, this.VH);
                        } else {
                            linearLayout.addView(textView2);
                        }
                    }
                    this.Da.setAlpha(f);
                    this.Da.addView(linearLayout);
                    float Is = rJU.Is();
                    Is((View) this.Da, (int) (((float) this.bTR.Is()) * Is), (int) (((float) this.bTR.vDE()) * Is));
                }
            }
        }
    }

    private void Is(TextView textView, nO.Is is, String str) {
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        } else {
            textView.setText("");
        }
        if (!TextUtils.isEmpty(is.Eq)) {
            textView.setTextColor(Color.parseColor(is.Eq));
        }
        if (!TextUtils.isEmpty(is.EM)) {
            textView.setBackgroundColor(Color.parseColor(is.EM));
        }
        textView.setGravity(17);
        textView.setTextSize((float) is.eV);
    }

    private List<String> eAq() {
        VH vh;
        ySz Xfp;
        List<nO.Is> Eq;
        if (this.bTR == null || (vh = this.vDE) == null || (Xfp = vh.Xfp()) == null) {
            return null;
        }
        String EM = this.bTR.EM();
        if ((!TextUtils.isEmpty(EM) || !TextUtils.isEmpty(this.eAq)) && (Eq = this.bTR.Eq()) != null) {
            String str = this.eAq;
            if (TextUtils.isEmpty(str)) {
                str = Xfp.Is(EM);
            }
            if (!TextUtils.isEmpty(str)) {
                int length = str.length();
                this.nO.clear();
                for (int i = 0; i < Eq.size(); i++) {
                    nO.Is is = Eq.get(i);
                    int i2 = is.Is;
                    int i3 = is.vDE;
                    if (i2 < 0) {
                        i2 = Math.max(i2 + length, 0);
                    }
                    if (i3 < 0) {
                        i3 = Math.max(i3 + length, 0);
                    }
                    if (i2 + i3 > length) {
                        this.nO.add("");
                    } else {
                        if (Eq.size() == 1 && i2 == 0 && i3 == 0) {
                            i3 = length;
                        }
                        this.nO.add(str.substring(i2, i3 + i2));
                    }
                }
                return this.nO;
            }
        }
        return null;
    }

    private void vDE(String str) {
        if (TextUtils.isEmpty(str)) {
            this.Da.setGravity(17);
            return;
        }
        str.getClass();
        if (str.equals("left")) {
            this.Da.setGravity(3);
        } else if (!str.equals(TtmlNode.RIGHT)) {
            this.Da.setGravity(17);
        } else {
            this.Da.setGravity(5);
        }
    }

    public void vDE(Canvas canvas, Matrix matrix, int i) {
        if (this.Da != null) {
            canvas.save();
            canvas.concat(matrix);
            Is(i);
            Eq(rJU());
            this.Da.draw(canvas);
            canvas.restore();
            return;
        }
        super.vDE(canvas, matrix, i);
    }

    private static void Is(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void Is(String str) {
        this.eAq = str;
    }
}
