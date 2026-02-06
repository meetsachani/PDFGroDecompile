package com.bytedance.sdk.openadsdk.core.eAq.vDE;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.Dv;
import com.bytedance.sdk.openadsdk.core.widget.ID;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.YWK;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI;
import oOOO0O0O.o0O0OOO.C3793cWbN6pumKk;
import oOOO0O0O.o0O0Oo0o.C3818HISPj7KHQ7;

public class EM extends eV {
    private final Rect AE = new Rect();
    private View Ayh;
    private final Rect CM = new Rect();
    private TextView Dr;
    private int Hnc = 0;
    private final int Jx;
    private TextView Ki;
    private int LD = 0;
    private int Lv = 0;
    private ColorStateList NGr;
    private View OD;
    private final ID Pal;
    private TextView SFV;
    /* access modifiers changed from: private */
    public boolean UJ = false;
    private ImageView UYW;
    private TextView Vf;
    private float Xr;
    private final int ZFE;
    private ImageView Zc;
    private TextView Zgl;
    private ColorStateList Zz;
    private int cW = 0;
    private float cXu;
    private final Rect cq = new Rect();
    private final Rect fbV = new Rect();
    private int lc = 0;
    private float mKm;
    private TextView oGK;
    private boolean pM = false;
    private ImageView qE;
    private SeekBar qeX;
    private final zN sIi = new zN(this);
    private float sJ;
    private TextView sO;
    private final View.OnTouchListener sY = new View.OnTouchListener() {
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 2) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
            } else if (actionMasked == 3) {
                view.getParent().requestDisallowInterceptTouchEvent(false);
            }
            return false;
        }
    };
    private ImageView sp;
    private final Rect uiI = new Rect();
    private int vH = 0;
    private View vNj;
    private float yy;
    private ColorStateList zcA;

    public EM(Context context, ViewGroup viewGroup, boolean z, int i, feP fep, C3788BsUTWEAMAI bsUTWEAMAI, boolean z2) {
        super(context, viewGroup, z, i, fep, bsUTWEAMAI, z2);
        this.SSI = uQ.Is().getApplicationContext();
        EM(z2);
        this.Eq = viewGroup;
        this.feP = z;
        ID id = new ID(this);
        this.Pal = id;
        id.Is(this.feP);
        DisplayMetrics displayMetrics = this.SSI.getResources().getDisplayMetrics();
        this.ZFE = displayMetrics.widthPixels;
        this.Jx = displayMetrics.heightPixels;
        this.Xfp = i;
        this.by = bsUTWEAMAI;
        this.DaZ = fep;
        EM(8);
        Is(context, (View) this.Eq);
        EM();
        eAq();
    }

    private void DaZ() {
        DisplayMetrics displayMetrics = this.SSI.getResources().getDisplayMetrics();
        TextView textView = this.SFV;
        if (textView != null) {
            this.yy = textView.getTextSize();
            this.SFV.setTextSize(2, 14.0f);
            ColorStateList textColors = this.SFV.getTextColors();
            this.NGr = textColors;
            if (textColors != null) {
                this.SFV.setTextColor(-1);
            }
            this.sJ = this.SFV.getAlpha();
            this.SFV.setAlpha(0.85f);
            this.SFV.setShadowLayer(0.0f, (float) Ayh.vDE(this.SSI, 0.5f), (float) Ayh.vDE(this.SSI, 0.5f), iEF.bTR(this.SSI, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams = this.SFV.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.cq.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                Ayh.Is(this.SFV, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.cq.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.cq.bottom);
            }
        }
        TextView textView2 = this.Dr;
        if (textView2 != null) {
            this.cXu = textView2.getTextSize();
            this.Dr.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.Dr.getTextColors();
            this.Zz = textColors2;
            if (textColors2 != null) {
                this.Dr.setTextColor(-1);
            }
            this.Xr = this.Dr.getAlpha();
            this.Dr.setAlpha(0.85f);
            this.Dr.setShadowLayer(0.0f, (float) Ayh.vDE(this.SSI, 0.5f), (float) Ayh.vDE(this.SSI, 0.5f), iEF.bTR(this.SSI, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams2 = this.Dr.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.uiI.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                Rect rect = this.uiI;
                Ayh.Is(this.Dr, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.Zc;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.CM.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.Zc;
                Rect rect2 = this.CM;
                Ayh.Is(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.CM.bottom);
            }
        }
        ImageView imageView3 = this.Zc;
        if (imageView3 != null) {
            imageView3.setImageDrawable(iEF.Eq(this.SSI, "tt_shrink_fullscreen"));
        }
        TextView textView3 = this.Ki;
        if (textView3 != null) {
            ColorStateList textColors3 = textView3.getTextColors();
            this.zcA = textColors3;
            if (textColors3 != null) {
                this.Ki.setTextColor(-1);
            }
            this.mKm = this.Ki.getAlpha();
            this.Ki.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.Ki.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.AE.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                Rect rect3 = this.uiI;
                Ayh.Is(this.Ki, (int) TypedValue.applyDimension(1, 1.0f, displayMetrics), rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.Ayh;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.LD = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.Ayh.setLayoutParams(layoutParams5);
            this.Ayh.setBackgroundResource(iEF.EM(this.SSI, "tt_shadow_fullscreen_top"));
        }
        vDE(false, true);
    }

    private void SSI() {
        TextView textView = this.SFV;
        if (textView != null) {
            textView.setTextSize(0, this.yy);
            ColorStateList colorStateList = this.NGr;
            if (colorStateList != null) {
                this.SFV.setTextColor(colorStateList);
            }
            this.SFV.setAlpha(this.sJ);
            this.SFV.setShadowLayer((float) Ayh.vDE(this.SSI, 1.0f), 0.0f, 0.0f, iEF.bTR(this.SSI, "tt_72000000"));
            TextView textView2 = this.SFV;
            Rect rect = this.cq;
            Ayh.Is(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.Dr;
        if (textView3 != null) {
            textView3.setTextSize(0, this.cXu);
            ColorStateList colorStateList2 = this.Zz;
            if (colorStateList2 != null) {
                this.Dr.setTextColor(colorStateList2);
            }
            this.Dr.setAlpha(this.Xr);
            this.Dr.setShadowLayer((float) Ayh.vDE(this.SSI, 1.0f), 0.0f, 0.0f, iEF.bTR(this.SSI, "tt_72000000"));
            TextView textView4 = this.Dr;
            Rect rect2 = this.uiI;
            Ayh.Is(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.Zc;
        if (imageView != null) {
            Rect rect3 = this.CM;
            Ayh.Is(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.Zc;
        if (imageView2 != null) {
            imageView2.setImageDrawable(iEF.Eq(this.SSI, "tt_enlarge_video"));
        }
        TextView textView5 = this.Ki;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.zcA;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.Ki.setAlpha(this.mKm);
            TextView textView6 = this.Ki;
            Rect rect4 = this.uiI;
            Ayh.Is(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.Ayh;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.LD;
            this.Ayh.setLayoutParams(layoutParams);
            this.Ayh.setBackground(PLq.Is(this.SSI, "tt_video_black_desc_gradient"));
        }
        vDE(false, true);
    }

    public void Da() {
        Ayh.eV(this.rJU);
        Ayh.eV(this.OD);
    }

    public void EM() {
        super.EM();
        this.Pal.Is((View) this.Eq);
        int i = 8;
        Ayh.Is((View) this.sp, (this.feP || (this.Xfp & 1) == 1) ? 8 : 0);
        this.sp.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (EM.this.YWK()) {
                    EM em = EM.this;
                    em.zN.Eq(em, view);
                }
            }
        });
        TextView textView = this.Zgl;
        if (!this.feP || (this.Xfp & 2) == 2) {
            i = 0;
        }
        Ayh.Is((View) textView, i);
        this.Zgl.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (EM.this.YWK()) {
                    EM em = EM.this;
                    em.zN.EM(em, view);
                }
            }
        });
        this.qE.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (EM.this.YWK()) {
                    EM em = EM.this;
                    em.zN.eV(em, view);
                }
            }
        });
        this.UYW.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                EM.this.vDE(false, true);
                EM.this.Da();
                EM.this.bTR();
                EM.this.YWK();
            }
        });
        this.Zc.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (EM.this.YWK()) {
                    EM em = EM.this;
                    em.zN.vDE((C3793cWbN6pumKk) em, view);
                }
            }
        });
        this.qeX.setThumbOffset(0);
        this.qeX.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (EM.this.YWK()) {
                    EM em = EM.this;
                    em.zN.Is(em, i, z);
                }
            }

            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!EM.this.UJ && EM.this.SSI != null) {
                    seekBar.setThumb(PLq.Is(uQ.Is(), "tt_seek_thumb_press"));
                }
                if (EM.this.YWK()) {
                    seekBar.setThumbOffset(0);
                    EM em = EM.this;
                    em.zN.vDE((C3793cWbN6pumKk) em, seekBar.getProgress());
                }
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!EM.this.UJ && EM.this.SSI != null) {
                    seekBar.setThumb(PLq.Is(uQ.Is(), "tt_seek_thumb_normal"));
                }
                if (EM.this.YWK()) {
                    seekBar.setThumbOffset(0);
                    EM em = EM.this;
                    em.zN.Is((C3793cWbN6pumKk) em, seekBar.getProgress());
                }
            }
        });
        this.qeX.setOnTouchListener(this.sY);
    }

    public void Eq(boolean z) {
        TextView textView = this.Vf;
        if (textView != null) {
            Ayh.Is((View) textView, (!this.feP && z) ? 0 : 8);
        }
    }

    public void PLq() {
        Is(true, false);
    }

    public void VH() {
        this.qeX.setProgress(0);
        this.qeX.setSecondaryProgress(0);
        this.Dr.setText(iEF.Is(this.SSI, "tt_00_00"));
        this.SFV.setText(iEF.Is(this.SSI, "tt_00_00"));
        EM(8);
        if (Xfp()) {
            this.EM.setVisibility(8);
        }
        ImageView imageView = this.Da;
        if (imageView != null) {
            imageView.setImageDrawable((Drawable) null);
        }
        EM(8);
        Ayh.Is(this.vNj, 8);
        Ayh.Is(this.nO, 8);
        Ayh.Is((View) this.PLq, 8);
        Ayh.Is(this.eAq, 8);
        Ayh.Is((View) this.vZ, 8);
        Ayh.Is((View) this.Bm, 8);
        Ayh.Is((View) this.sWS, 8);
        Dv dv = this.hi;
        if (dv != null) {
            dv.Is(true);
        }
    }

    public void bTR() {
        feP fep;
        Ayh.rJU(this.rJU);
        Ayh.rJU(this.bTR);
        Ayh.eV(this.OD);
        if (!(this.Da == null || (fep = this.DaZ) == null || fep.Zs() == null || this.DaZ.Zs().OooOOo() == null)) {
            Ayh.rJU((View) this.Da);
            vDE.Is().Is(this.DaZ.Zs().OooOOo(), this.DaZ.Zs().SJowARcXwM(), this.DaZ.Zs().OooOo(), this.Da, this.DaZ);
        }
        if (this.eV.getVisibility() == 0) {
            Ayh.Is((View) this.eV, 8);
        }
    }

    public void eV() {
        this.sIi.removeMessages(1);
        this.sIi.sendMessageDelayed(this.sIi.obtainMessage(1), 2000);
    }

    public boolean nO() {
        return this.UJ;
    }

    public void rJU() {
        this.sIi.removeMessages(1);
    }

    public void vDE(boolean z) {
        int i = nO() ? this.Jx : this.uQ;
        int i2 = nO() ? this.ZFE : this.ID;
        if (this.ySz > 0 && this.Dv > 0 && i > 0) {
            if (!feP() && !nO() && (this.Xfp & 8) != 8) {
                i2 = Ayh.vDE(this.SSI, 228.0f);
            }
            int i3 = this.Dv;
            int i4 = this.ySz;
            int i5 = (int) (((float) i4) * ((((float) i) * 1.0f) / ((float) i3)));
            if (i5 > i2) {
                i = (int) (((float) i3) * ((((float) i2) * 1.0f) / ((float) i4)));
            } else {
                i2 = i5;
            }
            if (!z && !nO()) {
                i = this.uQ;
                i2 = this.ID;
            }
            this.EM.Is(i, i2);
        }
    }

    public void Is(Context context, View view) {
        super.Is(context, view);
        this.Zgl = (TextView) view.findViewById(YWK.TO);
        this.sp = (ImageView) view.findViewById(YWK.Sau);
        this.Ayh = view.findViewById(YWK.JSb);
        this.qE = (ImageView) view.findViewById(YWK.HZ);
        this.Vf = (TextView) view.findViewById(YWK.rU);
        this.Ki = (TextView) view.findViewById(YWK.qw);
        this.oGK = (TextView) view.findViewById(YWK.tXw);
        this.OD = view.findViewById(YWK.mZS);
        this.UYW = (ImageView) view.findViewById(YWK.iM);
        TextView textView = (TextView) view.findViewById(YWK.ki);
        this.sO = textView;
        textView.setText(iEF.Is(context, "tt_video_retry_des_txt"));
        this.qeX = (SeekBar) view.findViewById(YWK.mE);
        this.Dr = (TextView) view.findViewById(YWK.Ucx);
        this.SFV = (TextView) view.findViewById(YWK.GVh);
        this.vNj = view.findViewById(YWK.Tg);
        this.Zc = (ImageView) view.findViewById(YWK.iek);
        this.VH = view.findViewById(YWK.tm);
    }

    private void eV(boolean z) {
        if (z) {
            DaZ();
        } else {
            SSI();
        }
    }

    public void vDE(@Nullable ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (viewGroup != null && (viewGroup2 = this.Eq) != null && (viewGroup2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.UJ = false;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.Eq.getLayoutParams();
            marginLayoutParams.width = this.Hnc;
            marginLayoutParams.height = this.vH;
            marginLayoutParams.leftMargin = this.Lv;
            marginLayoutParams.topMargin = this.lc;
            this.Eq.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.addRule(3, this.cW);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                Rect rect = this.fbV;
                Ayh.Is(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
            }
            vDE(true);
            this.Zc.setImageDrawable(iEF.Eq(this.SSI, "tt_enlarge_video"));
            this.qeX.setThumb(PLq.Is(this.SSI, "tt_seek_thumb_normal"));
            this.qeX.setThumbOffset(0);
            C3818HISPj7KHQ7.eyd3OXAZgV(this.Eq, true);
            eV(this.UJ);
            Ayh.Is(this.Ayh, 8);
            if ((this.Xfp & 2) == 2) {
                Ayh.Is((View) this.Zgl, 0);
            }
        }
    }

    public void Is(String str) {
        TextView textView = this.Vf;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.Ki;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    public void Is(int i) {
        View view = this.vNj;
        if (view == null || view.getVisibility() != 0) {
            this.qeX.setProgress(i);
        }
    }

    public void Is(long j, long j2) {
        this.Dr.setText(C3818HISPj7KHQ7.Wja3o2vx62(j2));
        this.SFV.setText(C3818HISPj7KHQ7.Wja3o2vx62(j));
        this.qeX.setProgress(C3818HISPj7KHQ7.HISPj7KHQ7(j, j2));
    }

    public void Is() {
        Is(false, this.feP);
        Dv();
    }

    public void Is(long j) {
        this.SFV.setText(C3818HISPj7KHQ7.Wja3o2vx62(j));
    }

    public void Is(feP fep, WeakReference<Context> weakReference, boolean z) {
        String str;
        String str2;
        feP fep2;
        if (fep != null) {
            Is((View) this.Eq, uQ.Is());
            Is(false, this.feP);
            Ayh.Is(this.nO, 0);
            Ayh.Is((View) this.PLq, 0);
            Ayh.Is(this.eAq, 0);
            if (!(this.PLq == null || (fep2 = this.DaZ) == null || fep2.Zs() == null || this.DaZ.Zs().OooOOo() == null)) {
                vDE.Is().Is(this.DaZ.Zs().OooOOo(), this.DaZ.Zs().SJowARcXwM(), this.DaZ.Zs().OooOo(), this.PLq, this.DaZ);
            }
            if (!TextUtils.isEmpty(fep.ob())) {
                str = fep.ob();
            } else if (!TextUtils.isEmpty(fep.qw())) {
                str = fep.qw();
            } else if (!TextUtils.isEmpty(fep.Io())) {
                str = fep.Io();
            } else {
                str = "";
            }
            feP fep3 = this.DaZ;
            if (fep3 != null && fep3.Kc() != null && this.DaZ.Kc().Is() != null) {
                Ayh.Is((View) this.vZ, 0);
                Ayh.Is((View) this.Bm, 4);
                if (this.vZ != null) {
                    vDE.Is().Is(this.DaZ.Kc(), (ImageView) this.vZ, fep);
                    this.vZ.setOnClickListener(this.Tf);
                    this.vZ.setOnTouchListener(this.Tf);
                }
            } else if (!TextUtils.isEmpty(str)) {
                Ayh.Is((View) this.vZ, 4);
                Ayh.Is((View) this.Bm, 0);
                TextView textView = this.Bm;
                if (textView != null) {
                    textView.setText(str.substring(0, 1));
                    this.Bm.setOnClickListener(this.Tf);
                    this.Bm.setOnTouchListener(this.Tf);
                }
            }
            if (this.sWS != null && !TextUtils.isEmpty(str)) {
                this.sWS.setText(str);
            }
            Ayh.Is((View) this.sWS, 0);
            Ayh.Is((View) this.YWK, 0);
            int tm = fep.tm();
            if (tm == 4) {
                str2 = iEF.Is(this.SSI, "tt_video_download_apk");
            } else if (tm != 5) {
                str2 = iEF.Is(this.SSI, "tt_video_mobile_go_detail");
            } else {
                str2 = iEF.Is(this.SSI, "tt_video_dial_phone");
            }
            TextView textView2 = this.YWK;
            if (textView2 != null) {
                textView2.setText(str2);
                this.YWK.setOnClickListener(this.Tf);
                this.YWK.setOnTouchListener(this.Tf);
            }
        }
    }

    public boolean vDE(int i) {
        SeekBar seekBar = this.qeX;
        return seekBar != null && i > seekBar.getSecondaryProgress();
    }

    public void Is(@Nullable ViewGroup viewGroup) {
        if (viewGroup != null && (this.Eq.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.UJ = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.Eq.getLayoutParams();
            this.Lv = marginLayoutParams.leftMargin;
            this.lc = marginLayoutParams.topMargin;
            this.Hnc = marginLayoutParams.width;
            this.vH = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.Eq.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.cW = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.fbV.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                Ayh.Is(viewGroup, 0, 0, 0, 0);
            }
            vDE(true);
            this.Zc.setImageDrawable(iEF.Eq(this.SSI, "tt_shrink_video"));
            this.qeX.setThumb(PLq.Is(this.SSI, "tt_seek_thumb_fullscreen_selector"));
            this.qeX.setThumbOffset(0);
            C3818HISPj7KHQ7.eyd3OXAZgV(this.Eq, false);
            eV(this.UJ);
            Ayh.Is(this.Ayh, 8);
            if (!this.feP) {
                Ayh.Is((View) this.sp, 8);
                Ayh.Is((View) this.Zgl, 8);
            } else if ((this.Xfp & 1) == 1) {
                Ayh.Is((View) this.sp, 8);
            }
        }
    }

    public void Is(Message message) {
        if (message.what == 1) {
            PLq();
        }
    }

    public void Is(boolean z, boolean z2, boolean z3) {
        Ayh.Is(this.vNj, 0);
        int i = 8;
        if (this.UJ) {
            Ayh.Is(this.Ayh, 0);
            Ayh.Is((View) this.Ki, 0);
        } else if (z3) {
            Ayh.Is(this.Ayh, 8);
        }
        Ayh.Is((View) this.eV, (!z || this.rJU.getVisibility() == 0) ? 8 : 0);
        if (!this.feP && !this.UJ) {
            if ((this.Xfp & 1) != 1 && !z3) {
                Ayh.Is((View) this.sp, 0);
            }
            TextView textView = this.Zgl;
            if (!z3) {
                i = 0;
            }
            Ayh.Is((View) textView, i);
        }
        Ayh.Is((View) this.Dr, 0);
        Ayh.Is((View) this.SFV, 0);
        Ayh.Is((View) this.qeX, 0);
    }

    public void Is(boolean z, boolean z2) {
        Ayh.Is(this.vNj, 8);
        Ayh.Is(this.Ayh, 8);
        Ayh.Is((View) this.eV, 8);
        if (!this.feP && !this.UJ) {
            Ayh.Is((View) this.sp, 8);
            if ((this.Xfp & 2) != 2) {
                Ayh.Is((View) this.Zgl, 8);
            }
        } else if ((this.Xfp & 1) == 1) {
            Ayh.Is((View) this.sp, 8);
        }
        if (z2) {
            Ayh.Is((View) this.sp, 8);
            Ayh.Is((View) this.Zgl, 8);
        }
        Eq(false);
    }

    public void Is(View view, boolean z) {
        if (nO()) {
            String format = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            feP fep = this.DaZ;
            if (fep != null && !TextUtils.isEmpty(fep.qw())) {
                Is(this.DaZ.qw());
            }
            this.oGK.setText(format);
        } else {
            Is("");
            this.oGK.setText("");
        }
        if (!this.aW) {
            boolean z2 = false;
            Eq(this.feP && !this.UJ);
            if (YWK()) {
                Is is = this.zN;
                if (this.rJU.getVisibility() != 0) {
                    z2 = true;
                }
                is.Is(this, view, true, z2);
            }
        }
    }
}
