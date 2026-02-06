package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.nO;
import com.bytedance.sdk.component.adexpress.dynamic.Eq.Is.Da;
import com.bytedance.sdk.component.adexpress.dynamic.Eq.Is.Is;
import com.bytedance.sdk.component.adexpress.dynamic.Eq.Is.rJU;
import com.bytedance.sdk.component.adexpress.dynamic.Eq.Is.vDE;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.rJU.Dv;
import com.bytedance.sdk.component.adexpress.rJU.Eq;
import com.bytedance.sdk.component.adexpress.rJU.ID;
import com.bytedance.sdk.component.adexpress.rJU.SSI;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.ironsource.jp;
import com.mbridge.msdk.foundation.entity.CampaignEx;

public class VH extends FrameLayout implements Da {
    private View.OnTouchListener Da;
    private View EM;
    private bTR Eq;
    private Context Is;
    private nO PLq;
    private int VH;
    /* access modifiers changed from: private */
    public ID bTR;
    private vZ eAq;
    private bTR eV;
    private boolean nO;
    private String rJU;
    private eV vDE;

    public VH(Context context, eV eVVar, bTR btr) {
        super(context);
        this.Is = context;
        this.vDE = eVVar;
        this.Eq = btr;
        bTR();
    }

    private boolean Da() {
        return !this.Eq.UJ() && !TextUtils.equals("9", this.rJU) && !TextUtils.equals("16", this.rJU) && !TextUtils.equals("17", this.rJU) && !TextUtils.equals("18", this.rJU) && !TextUtils.equals("20", this.rJU) && !TextUtils.equals("29", this.rJU) && !TextUtils.equals("10", this.rJU);
    }

    /* access modifiers changed from: private */
    public void VH() {
        if (this.Da != null) {
            setOnClickListener((View.OnClickListener) this.vDE.getDynamicClickListener());
            performClick();
            if (!this.Eq.Pal()) {
                setVisibility(8);
            }
        }
    }

    private void bTR() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.rJU = this.Eq.oGK();
        this.VH = this.Eq.UYW();
        this.nO = this.Eq.UJ();
        bTR Is2 = nO.Is(this.Is, this.vDE, this.Eq, this.PLq, this.eAq);
        this.eV = Is2;
        if (Is2 != null) {
            this.EM = Is2.Eq();
            if (this.Eq.qE()) {
                setBackgroundColor(Color.parseColor("#50000000"));
            }
            if (TextUtils.equals(this.rJU, "6")) {
                if (!this.Eq.pM() || TextUtils.isEmpty(this.Eq.lc())) {
                    this.bTR = new ID(this.Is, Color.parseColor("#99000000"));
                } else {
                    this.bTR = new ID(this.Is, bTR.Is(this.Eq.lc()));
                }
                FrameLayout frameLayout = new FrameLayout(this.Is);
                frameLayout.addView(this.bTR, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() {
                    public void run() {
                        VH.this.bTR.vDE();
                    }
                });
            }
            if (Is(this.rJU) && EM.vDE()) {
                int parseColor = Color.parseColor("#99000000");
                if (this.Eq.pM() && !TextUtils.isEmpty(this.Eq.lc())) {
                    try {
                        parseColor = bTR.Is(this.Eq.lc());
                    } catch (Exception unused) {
                    }
                }
                View view = new View(this.Is);
                view.setBackgroundColor(parseColor);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.eV.Eq());
            Is(this.eV.Eq());
            setVisibility(0);
        }
    }

    public void EM() {
        bTR btr = this.eV;
        if (btr != null) {
            btr.vDE();
        }
    }

    public void Eq() {
        bTR btr = this.eV;
        if (btr != null) {
            btr.Is();
        }
    }

    public void eV() {
        if (this.EM != null && TextUtils.equals(this.rJU, "2")) {
            View view = this.EM;
            if (view instanceof Eq) {
                ((Eq) view).Eq();
            }
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            bTR btr = this.eV;
            if (btr != null) {
                btr.vDE();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.Da instanceof com.bytedance.sdk.component.adexpress.dynamic.Eq.Is.Eq) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void rJU() {
        if (this.EM != null && TextUtils.equals(this.rJU, "2")) {
            View view = this.EM;
            if (view instanceof Eq) {
                ((Eq) view).EM();
            }
        }
    }

    private boolean Is(String str) {
        return TextUtils.equals(str, "24") || TextUtils.equals(str, "23") || TextUtils.equals(str, "25") || TextUtils.equals(str, "22") || TextUtils.equals(str, "1");
    }

    public void vDE() {
        if (Da()) {
            setOnClickListener((View.OnClickListener) this.vDE.getDynamicClickListener());
            performClick();
            if (!this.Eq.Pal()) {
                setVisibility(8);
            }
        }
    }

    public VH(Context context, eV eVVar, bTR btr, nO nOVar, vZ vZVar) {
        super(context);
        this.Is = context;
        this.vDE = eVVar;
        this.Eq = btr;
        this.PLq = nOVar;
        this.eAq = vZVar;
        bTR();
    }

    private void Is(ViewGroup viewGroup) {
        if (this.EM != null) {
            String str = this.rJU;
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case 48:
                    if (str.equals("0")) {
                        c = 0;
                        break;
                    }
                    break;
                case 49:
                    if (str.equals("1")) {
                        c = 1;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        c = 2;
                        break;
                    }
                    break;
                case 53:
                    if (str.equals(CampaignEx.CLICKMODE_ON)) {
                        c = 3;
                        break;
                    }
                    break;
                case 54:
                    if (str.equals("6")) {
                        c = 4;
                        break;
                    }
                    break;
                case 55:
                    if (str.equals(jp.e)) {
                        c = 5;
                        break;
                    }
                    break;
                case 56:
                    if (str.equals("8")) {
                        c = 6;
                        break;
                    }
                    break;
                case 57:
                    if (str.equals("9")) {
                        c = 7;
                        break;
                    }
                    break;
                case 1567:
                    if (str.equals("10")) {
                        c = 8;
                        break;
                    }
                    break;
                case 1568:
                    if (str.equals("11")) {
                        c = 9;
                        break;
                    }
                    break;
                case 1569:
                    if (str.equals("12")) {
                        c = 10;
                        break;
                    }
                    break;
                case 1570:
                    if (str.equals("13")) {
                        c = 11;
                        break;
                    }
                    break;
                case 1571:
                    if (str.equals("14")) {
                        c = 12;
                        break;
                    }
                    break;
                case 1573:
                    if (str.equals("16")) {
                        c = 13;
                        break;
                    }
                    break;
                case 1574:
                    if (str.equals("17")) {
                        c = 14;
                        break;
                    }
                    break;
                case 1575:
                    if (str.equals("18")) {
                        c = 15;
                        break;
                    }
                    break;
                case 1598:
                    if (str.equals("20")) {
                        c = 16;
                        break;
                    }
                    break;
                case 1600:
                    if (str.equals("22")) {
                        c = 17;
                        break;
                    }
                    break;
                case 1601:
                    if (str.equals("23")) {
                        c = 18;
                        break;
                    }
                    break;
                case 1602:
                    if (str.equals("24")) {
                        c = 19;
                        break;
                    }
                    break;
                case 1603:
                    if (str.equals("25")) {
                        c = 20;
                        break;
                    }
                    break;
                case 1607:
                    if (str.equals("29")) {
                        c = 21;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.Da = new com.bytedance.sdk.component.adexpress.dynamic.Eq.Is.eV(this, this.VH);
                    setBackgroundColor(Color.parseColor("#80000000"));
                    break;
                case 1:
                case 4:
                    if (!this.Eq.pM() || TextUtils.isEmpty(this.Eq.lc())) {
                        setBackgroundColor(Color.parseColor("#80000000"));
                    }
                    this.Da = new rJU(this);
                    break;
                case 2:
                case 5:
                    setBackgroundColor(Color.parseColor("#80000000"));
                    this.Da = new vDE(this, this);
                    break;
                case 3:
                    if (!this.Eq.pM() || TextUtils.isEmpty(this.Eq.lc())) {
                        setBackgroundColor(Color.parseColor("#80000000"));
                    } else {
                        setBackgroundColor(bTR.Is(this.Eq.lc()));
                    }
                    this.Da = new com.bytedance.sdk.component.adexpress.dynamic.Eq.Is.Eq(this);
                    this.EM.setTag(2);
                    break;
                case 6:
                case 9:
                    this.vDE.setClipChildren(false);
                    this.vDE.setClipChildren(false);
                    ViewGroup viewGroup2 = (ViewGroup) this.vDE.getParent();
                    if (viewGroup2 != null) {
                        viewGroup2.setClipChildren(false);
                        viewGroup2.setClipToPadding(false);
                    }
                    this.Da = new rJU(this);
                    break;
                case 7:
                case 14:
                    this.EM.setTag(2);
                    break;
                case 8:
                    this.Da = new com.bytedance.sdk.component.adexpress.dynamic.Eq.Is.EM(this, this.VH, this.nO);
                    break;
                case 10:
                    this.Da = new com.bytedance.sdk.component.adexpress.dynamic.Eq.Is.Eq(this);
                    this.EM.setTag(2);
                    break;
                case 11:
                case 19:
                    if (this.rJU.equals("24") && EM.vDE()) {
                        this.vDE.setClipChildren(false);
                        this.Da = new rJU(this);
                        break;
                    } else {
                        this.Da = new com.bytedance.sdk.component.adexpress.dynamic.Eq.Is.eV(this, this.VH);
                        break;
                    }
                case 12:
                    this.Da = new vDE(this, this);
                    break;
                case 13:
                    View view = this.EM;
                    if (!(view == null || !(view instanceof Dv) || ((Dv) view).getShakeLayout() == null)) {
                        ((Dv) this.EM).getShakeLayout().setTag(2);
                    }
                    this.EM.setTag(2);
                    break;
                case 15:
                    View view2 = this.EM;
                    if (!(view2 == null || !(view2 instanceof SSI) || ((SSI) view2).getWriggleLayout() == null)) {
                        ((SSI) this.EM).getWriggleLayout().setTag(2);
                    }
                    this.EM.setTag(2);
                    break;
                case 16:
                    this.Da = new Is(this, this.VH, viewGroup);
                    break;
                case 17:
                    if (!EM.vDE()) {
                        this.Da = new com.bytedance.sdk.component.adexpress.dynamic.Eq.Is.bTR(this, this.VH, viewGroup);
                        break;
                    } else {
                        this.Da = new Da(this, this.nO);
                        break;
                    }
                case 18:
                    if (EM.vDE()) {
                        this.Da = new rJU(this);
                        break;
                    }
                    break;
                case 20:
                    if (EM.vDE()) {
                        this.Da = new Da(this, this.nO);
                        break;
                    }
                    break;
                case 21:
                    View view3 = this.EM;
                    if (!(view3 == null || !(view3 instanceof com.bytedance.sdk.component.adexpress.rJU.rJU) || ((com.bytedance.sdk.component.adexpress.rJU.rJU) view3).getShakeView() == null)) {
                        ((com.bytedance.sdk.component.adexpress.rJU.rJU) this.EM).getShakeView().setTag(2);
                    }
                    this.Da = new com.bytedance.sdk.component.adexpress.dynamic.Eq.Is.eV(this, this.VH);
                    break;
            }
            View.OnTouchListener onTouchListener = this.Da;
            if (onTouchListener != null) {
                setOnTouchListener(onTouchListener);
            }
            if (Da()) {
                this.EM.setTag(2);
                setOnClickListener((View.OnClickListener) this.vDE.getDynamicClickListener());
            }
        }
    }

    public void Is() {
        if (TextUtils.equals(this.rJU, "6")) {
            ID id = this.bTR;
            if (id != null) {
                id.Eq();
                postDelayed(new Runnable() {
                    public void run() {
                        VH.this.VH();
                    }
                }, 300);
            }
        } else if (TextUtils.equals(this.rJU, "20")) {
            postDelayed(new Runnable() {
                public void run() {
                    VH.this.VH();
                }
            }, 400);
        } else {
            VH();
        }
    }
}
