package com.bytedance.adsdk.ugeno.vDE;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.artifex.sonui.editor.R;
import com.bytedance.adsdk.ugeno.EM;
import com.bytedance.adsdk.ugeno.EM.VH;
import com.bytedance.adsdk.ugeno.Is;
import com.bytedance.adsdk.ugeno.bTR.Is;
import com.bytedance.adsdk.ugeno.core.Bm;
import com.bytedance.adsdk.ugeno.core.Da;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.core.ID;
import com.bytedance.adsdk.ugeno.core.PLq;
import com.bytedance.adsdk.ugeno.core.YWK;
import com.bytedance.adsdk.ugeno.core.bTR;
import com.bytedance.adsdk.ugeno.core.nO;
import com.bytedance.adsdk.ugeno.core.sWS;
import com.bytedance.adsdk.ugeno.core.vDE.EM;
import com.bytedance.adsdk.ugeno.core.vDE.eV;
import com.bytedance.adsdk.ugeno.core.vDE.rJU;
import com.bytedance.adsdk.ugeno.core.vDE.vDE;
import com.bytedance.adsdk.ugeno.core.vZ;
import com.bytedance.adsdk.ugeno.vDE.Is;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.ironsource.d9;
import com.ironsource.dc;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class Eq<T extends View> implements View.OnTouchListener, EM, sWS.Is, sWS.vDE {
    protected float AE;
    protected String Ayh;
    protected float Bm;
    protected Map<Integer, vZ> CM;
    protected bTR.Is Da;
    protected boolean DaZ;
    protected boolean Dr;
    protected float Dv;
    protected JSONObject EM;
    protected JSONObject Eq;
    private float FfN;
    private boolean GVh;
    protected Is.C0037Is Gj;
    protected boolean HO;
    private boolean HZ;
    protected float Hnc;
    protected float ID;
    private ID Io;
    private boolean Is;
    protected boolean JB;
    private String JSb;
    protected float Jx;
    @Deprecated
    private rJU Kc;
    protected float Ki;
    protected float LD;
    protected int Lv;
    protected float NGr;
    protected float OD;
    protected String PLq;
    protected float Pal;
    protected boolean RP;
    protected boolean SFV;
    protected float SSI;
    @Deprecated
    private EM.Is Sau;
    private boolean TO;
    protected boolean Tf;
    private boolean Tg;
    protected float UJ;
    protected float UYW;
    /* access modifiers changed from: private */
    public boolean Ucx;
    protected PLq VH;
    protected ImageView.ScaleType Vf;
    protected boolean Xfp;
    protected YWK Xr;
    private boolean YOp;
    protected float YWK;
    protected float ZFE;
    protected boolean Zc;
    protected boolean Zgl;
    private boolean Zs;
    protected sWS Zz;
    protected float aW;
    protected Is<ViewGroup> bTR;
    private com.bytedance.adsdk.ugeno.EM.Is.Is bx;
    protected boolean by;
    protected ViewGroup.LayoutParams cW;
    protected Da cXu;
    protected float cq;
    protected String eAq;
    private boolean eC;
    /* access modifiers changed from: protected */
    public T eV;
    protected com.bytedance.adsdk.ugeno.Is.Is fbV;
    protected float feP;
    protected float hi;
    protected boolean iEF;
    @Deprecated
    private com.bytedance.adsdk.ugeno.core.vDE.Eq iM;
    private JSONObject iek;
    protected boolean jT;
    private boolean kGI;
    @Deprecated
    private eV ki;
    protected String lc;
    private boolean mE;
    protected float mKm;
    @Deprecated
    private vDE mZS;
    protected boolean nO;
    private boolean nr;
    protected boolean oGK;
    protected VH oS;
    private boolean ob;
    protected int pM;
    protected boolean qE;
    private boolean qd;
    protected float qeX;
    private boolean qw;
    protected Is<ViewGroup> rJU;
    private boolean rQ;
    private nO rU;
    private GradientDrawable rmy;
    private String sBS;
    protected boolean sIi;
    protected float sJ;
    private boolean sLi;
    protected float sO;
    protected float sWS;
    protected float sY;
    protected int sp;
    private boolean tXw;
    private boolean tm;
    protected float uQ;
    /* access modifiers changed from: protected */
    public com.bytedance.adsdk.ugeno.core.rJU uiI;
    /* access modifiers changed from: protected */
    public Context vDE;
    protected boolean vH;
    protected float vNj;
    protected float vW;
    protected float vZ;
    private boolean wt;
    protected float ySz;
    protected float yy;
    private com.bytedance.adsdk.ugeno.core.Is zA;
    protected float zN;
    protected com.bytedance.adsdk.ugeno.Is.rJU zcA;

    public Eq(Context context) {
        this(context, (Is<ViewGroup>) null);
    }

    @Deprecated
    private void EM() {
        com.bytedance.adsdk.ugeno.core.vDE.EM EM2;
        this.eV.setVisibility(this.Lv);
        float f = this.sJ;
        if (f != 0.0f) {
            this.eV.setRotation(f);
        }
        bTR.Is is = this.Da;
        if (is != null && TextUtils.isEmpty(is.vDE())) {
            this.eV.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    Eq eq = Eq.this;
                    if (eq.cXu != null) {
                        boolean unused = eq.Ucx;
                    }
                }
            });
        } else if (vDE(1) && !this.HZ) {
            this.eV.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    Log.d("GesThrough_UGenWidget", "UGenWidget onClick handling");
                    Eq eq = Eq.this;
                    if (eq.Zz != null && eq.Ucx) {
                        Eq eq2 = Eq.this;
                        Eq eq3 = Eq.this;
                        eq2.Zz.Is(eq2.CM.get(1), (sWS.vDE) eq3, (sWS.Is) eq3);
                    }
                }
            });
        }
        if (this.Zz != null && vDE(4)) {
            if (vDE(1)) {
                Log.d("GesThrough_UGenWidget", "onSlide & onTap, view.id: " + Tf());
                this.qw = true;
                this.ki = new eV(this.vDE, this.CM.get(4), this.CM.get(1), this.qw, Dr());
            } else {
                Log.d("GesThrough_UGenWidget", "onSlide only, view.id: " + Tf());
                this.ki = new eV(this.vDE, this.CM.get(4), this.qw, Dr());
            }
        }
        if (this.Zz != null && vDE(1) && this.HZ) {
            Log.d("GesThrough_UGenWidget", "onTap only, mOnlyTap: " + this.HZ + ", view.id: " + Tf());
            this.iM = new com.bytedance.adsdk.ugeno.core.vDE.Eq(this.vDE, this.CM.get(1));
        }
        VH();
        if (!(this.Zz == null || !vDE(3) || (EM2 = com.bytedance.adsdk.ugeno.eV.Is().EM()) == null)) {
            this.Sau = EM2.Is(this.vDE, this);
            new Object() {
            };
        }
        if (this.Zz != null && vDE(9)) {
            rJU rju = new rJU(this.vDE, this.CM.get(9), this);
            this.Kc = rju;
            rju.Is(this.Zz);
        }
        if (vDE(10)) {
            vDE vde = new vDE(this.vDE, this.CM.get(10), this);
            this.mZS = vde;
            vde.Is(this.Zz);
        }
    }

    private void SFV() {
        if (TextUtils.equals("dashed", this.lc)) {
            GradientDrawable gradientDrawable = this.rmy;
            float f = this.UJ;
            gradientDrawable.setStroke((int) f, this.pM, 3.0f * f, f);
        } else if (TextUtils.equals("dotted", this.lc)) {
            GradientDrawable gradientDrawable2 = this.rmy;
            float f2 = this.UJ;
            gradientDrawable2.setStroke((int) f2, this.pM, f2 / 2.0f, f2);
        } else {
            this.rmy.setStroke((int) this.UJ, this.pM);
        }
    }

    private void VH() {
        vZ vZVar;
        if (this.Zz != null && vDE(18) && (vZVar = this.CM.get(18)) != null) {
            JSONObject Eq2 = vZVar.Eq();
            if (Eq2 != null) {
                try {
                    Eq2.put("rotateZ", com.bytedance.adsdk.ugeno.Eq.vDE.Is(Eq2.optString("rotateZ"), this.EM));
                } catch (JSONException unused) {
                }
            }
            this.Zz.Is(vZVar, (sWS.vDE) this, (sWS.Is) this);
        }
    }

    private void Zc() {
        float f = this.Dr ? this.UYW : this.OD;
        float f2 = this.SFV ? this.vNj : this.OD;
        float f3 = this.Zc ? this.sO : this.OD;
        float f4 = this.sIi ? this.qeX : this.OD;
        this.rmy.setCornerRadii(new float[]{f, f, f2, f2, f4, f4, f3, f3});
    }

    private void nO() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.PLq);
        this.eV.setContentDescription(sb);
    }

    public int Ayh() {
        return this.sp;
    }

    public void Bm() {
        this.eV.setPadding((int) (this.Tf ? this.hi : this.SSI), (int) (this.jT ? this.aW : this.SSI), (int) (this.JB ? this.zN : this.SSI), (int) (this.Zgl ? this.vW : this.SSI));
    }

    public void Da() {
        nO nOVar = this.rU;
        if (nOVar != null) {
            nOVar.vDE();
        }
        com.bytedance.adsdk.ugeno.Is.Is is = this.fbV;
        if (is != null) {
            is.Eq();
        }
        com.bytedance.adsdk.ugeno.Is.rJU rju = this.zcA;
        if (rju != null) {
            rju.Eq();
        }
    }

    public JSONObject DaZ() {
        return this.Eq;
    }

    public boolean Dr() {
        return this.kGI;
    }

    public float Dv() {
        return this.yy;
    }

    public float HO() {
        return this.cq;
    }

    public float ID() {
        return this.Pal;
    }

    public T Is() {
        return null;
    }

    public String JB() {
        return this.eAq;
    }

    public void Ki() {
    }

    public float OD() {
        T t = this.eV;
        if (t instanceof com.bytedance.adsdk.ugeno.Is.bTR) {
            return ((com.bytedance.adsdk.ugeno.Is.bTR) t).getRipple();
        }
        return 0.0f;
    }

    public T PLq() {
        return this.eV;
    }

    public void SSI() {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        if (TextUtils.isEmpty(this.Ayh)) {
            if (this.RP) {
                Is(this.Gj);
                return;
            }
            this.rmy.setColor(this.sp);
            EM(this.sp);
        } else if (this.Ayh.startsWith("local://")) {
            String replace = this.Ayh.replace("local://", "");
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = this.oGK ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565;
                options.inPurgeable = true;
                options.inInputShareable = true;
                Bitmap decodeStream = BitmapFactory.decodeStream(this.vDE.getResources().openRawResource(com.bytedance.adsdk.ugeno.bTR.EM.vDE(this.vDE, replace)), (Rect) null, options);
                if (this.oGK) {
                    Bitmap Is2 = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, decodeStream, (int) this.Ki);
                    if (Is2 != null) {
                        bitmapDrawable = new BitmapDrawable(this.vDE.getResources(), Is2);
                        Is((Drawable) bitmapDrawable);
                    }
                    bitmapDrawable2 = new BitmapDrawable(this.vDE.getResources(), decodeStream);
                } else {
                    bitmapDrawable2 = new BitmapDrawable(this.vDE.getResources(), decodeStream);
                }
                bitmapDrawable = bitmapDrawable2;
                Is((Drawable) bitmapDrawable);
            } catch (Throwable unused) {
            }
        } else {
            hi();
        }
    }

    public String Tf() {
        return this.PLq;
    }

    public float UYW() {
        T t = this.eV;
        if (t instanceof com.bytedance.adsdk.ugeno.Is.bTR) {
            return ((com.bytedance.adsdk.ugeno.Is.bTR) t).getShine();
        }
        return 0.0f;
    }

    public com.bytedance.adsdk.ugeno.EM.Is.Is Vf() {
        return this.bx;
    }

    public sWS Xfp() {
        return this.Zz;
    }

    public float YWK() {
        return this.LD;
    }

    public int Zgl() {
        return (int) this.Bm;
    }

    public bTR.Is aW() {
        return this.Da;
    }

    public void bTR() {
        com.bytedance.adsdk.ugeno.core.Is is = this.zA;
        if (is != null) {
            nO nOVar = new nO(this.eV, is);
            this.rU = nOVar;
            nOVar.Is();
        }
        com.bytedance.adsdk.ugeno.Is.Is is2 = this.fbV;
        if (is2 != null) {
            is2.Is();
        }
        com.bytedance.adsdk.ugeno.Is.rJU rju = this.zcA;
        if (rju != null) {
            rju.vDE();
        }
        VH vh = this.oS;
        if (vh != null) {
            vh.eV();
        }
        if (this.mZS != null && vDE(10)) {
            this.mZS.Is();
        }
        if (this.Kc != null && vDE(9)) {
            this.Kc.Is();
        }
    }

    public Is by() {
        return this.rJU;
    }

    public JSONObject eAq() {
        return this.EM;
    }

    public Eq<T> eV(String str) {
        return vDE(str);
    }

    public float feP() {
        return this.sJ;
    }

    public void hi() {
        com.bytedance.adsdk.ugeno.eV.Is().vDE().Is(this.VH, this.Ayh, new Is.C0035Is() {
            public void Is(final Bitmap bitmap) {
                if (bitmap != null) {
                    Eq eq = Eq.this;
                    if (eq.oGK) {
                        final Bitmap Is2 = com.bytedance.adsdk.ugeno.bTR.Da.Is(eq.vDE, bitmap, (int) eq.Ki);
                        if (Is2 != null) {
                            com.bytedance.adsdk.ugeno.bTR.Da.Is(new Runnable() {
                                public void run() {
                                    Eq.this.Is((Drawable) new BitmapDrawable(Is2));
                                }
                            });
                            return;
                        }
                        return;
                    }
                    com.bytedance.adsdk.ugeno.bTR.Da.Is(new Runnable() {
                        public void run() {
                            Eq.this.Is((Drawable) new BitmapDrawable(bitmap));
                        }
                    });
                }
            }
        });
    }

    public float iEF() {
        return this.OD;
    }

    public int jT() {
        return (int) this.vZ;
    }

    public void oGK() {
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        eV eVVar;
        sWS sws;
        com.bytedance.adsdk.ugeno.core.vDE.Eq eq;
        Log.d("GesThrough_UGenWidget", "UGenWidget onTouch event: " + motionEvent.toString());
        int action = motionEvent.getAction();
        if (action == 0) {
            Ki();
        } else if (action == 1 || action == 3) {
            oGK();
        }
        YWK ywk = this.Xr;
        if (ywk != null) {
            ywk.Is(this, motionEvent);
        }
        if (vDE(17) && motionEvent.getAction() == 0) {
            this.Zz.Is(this.CM.get(17), (sWS.vDE) this, (sWS.Is) this);
        }
        if (vDE(1) && this.HZ && (sws = this.Zz) != null && (eq = this.iM) != null) {
            return eq.Is(sws, this, motionEvent);
        }
        sWS sws2 = this.Zz;
        if (sws2 != null && (eVVar = this.ki) != null) {
            return eVVar.Is(sws2, this, motionEvent, Dr());
        }
        VH vh = this.oS;
        if (vh != null) {
            return vh.Is(motionEvent);
        }
        return false;
    }

    public boolean qE() {
        return this.Hnc > 0.0f;
    }

    public boolean qeX() {
        return this.wt;
    }

    public Eq<T> rJU(String str) {
        return Eq(str);
    }

    public float sO() {
        T t = this.eV;
        if (t instanceof com.bytedance.adsdk.ugeno.Is.bTR) {
            return ((com.bytedance.adsdk.ugeno.Is.bTR) t).getStretch();
        }
        return 0.0f;
    }

    public float sWS() {
        return this.AE;
    }

    public boolean sp() {
        return this.vH;
    }

    public float uQ() {
        return this.Jx;
    }

    public void vDE(JSONObject jSONObject) {
        this.EM = jSONObject;
        vZ();
    }

    public float vNj() {
        T t = this.eV;
        if (t instanceof com.bytedance.adsdk.ugeno.Is.bTR) {
            return ((com.bytedance.adsdk.ugeno.Is.bTR) t).getRubIn();
        }
        return 0.0f;
    }

    public boolean vW() {
        return this.nO;
    }

    public void vZ() {
        this.kGI = this.EM.optBoolean("gesture_through_enable", false);
        Log.d("GesThrough_UGenWidget", "mGestureThroughEnabled: " + this.kGI);
    }

    public float ySz() {
        return this.NGr;
    }

    public ViewGroup.LayoutParams zN() {
        return this.cW;
    }

    public Eq(Context context, Is<ViewGroup> is) {
        this.vZ = -2.0f;
        this.Bm = -2.0f;
        this.lc = "solid";
        this.Lv = 0;
        this.vH = true;
        this.mKm = 0.0f;
        this.AE = 0.0f;
        this.LD = 0.0f;
        this.ZFE = 1.0f;
        this.Jx = 1.0f;
        this.Pal = 1.0f;
        this.sY = 0.0f;
        this.yy = 0.0f;
        this.NGr = 0.0f;
        this.sJ = 0.0f;
        this.cq = 1.0f;
        this.nr = true;
        this.Ucx = true;
        this.TO = false;
        this.sLi = false;
        this.kGI = false;
        this.FfN = 12.0f;
        this.vDE = context;
        this.rJU = is;
        this.CM = new HashMap();
        this.rmy = new GradientDrawable();
        this.eV = Is();
    }

    private void Eq() {
        if (this.Is) {
            this.eV.setTranslationX(this.AE);
        }
        if (this.YOp) {
            this.eV.setTranslationY(this.LD);
        }
        if (this.qd) {
            this.eV.setScaleX(this.Jx);
        }
        if (this.rQ) {
            this.eV.setScaleY(this.Pal);
        }
        if (this.Zs) {
            this.eV.setRotation(this.sY);
        }
        if (this.ob) {
            this.eV.setRotationX(this.yy);
        }
        if (this.eC) {
            this.eV.setRotationY(-this.NGr);
        }
        if (this.tm) {
            this.eV.setAlpha(this.cq);
        }
        float f = this.sJ;
        if (f != 0.0f) {
            this.eV.setRotation(f);
        }
        if (this.Zs || this.ob || this.eC) {
            this.eV.setCameraDistance(10000.0f);
        }
    }

    private ImageView.ScaleType PLq(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(TtmlNode.CENTER)) {
                    c = 0;
                    break;
                }
                break;
            case 101393:
                if (str.equals("fit")) {
                    c = 1;
                    break;
                }
                break;
            case 3062416:
                if (str.equals("crop")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.Vf = ImageView.ScaleType.CENTER;
                break;
            case 1:
                this.Vf = ImageView.ScaleType.FIT_CENTER;
                break;
            case 2:
                this.Vf = ImageView.ScaleType.CENTER_CROP;
                break;
            default:
                this.Vf = ImageView.ScaleType.FIT_XY;
                break;
        }
        return this.Vf;
    }

    private boolean eAq(String str) {
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, "hidden")) {
            return false;
        }
        return true;
    }

    public void Is(JSONObject jSONObject) {
        this.EM = jSONObject;
        vZ();
        JSONObject jSONObject2 = this.Eq;
        if (jSONObject2 != null) {
            Iterator<String> keys = jSONObject2.keys();
            Is<ViewGroup> is = this.rJU;
            Is.C0040Is nO2 = is instanceof Is ? is.nO() : null;
            while (keys.hasNext()) {
                String next = keys.next();
                String Is2 = com.bytedance.adsdk.ugeno.Eq.vDE.Is(this.Eq.optString(next), jSONObject);
                Is(next, Is2);
                if (nO2 != null) {
                    nO2.Is(this.vDE, next, Is2);
                }
            }
            if (nO2 != null) {
                Is(nO2.Is());
            }
            if (this.iek != null && this.EM != null) {
                try {
                    if (vW()) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("i18n", this.iek);
                        this.EM.put("xNode", jSONObject3);
                        return;
                    }
                    this.EM.put("i18n", this.iek);
                } catch (JSONException unused) {
                }
            }
        }
    }

    public void eV() {
        if (this.Io != null && !this.tXw) {
            this.tXw = true;
        }
    }

    public void rJU() {
        if (this.Io != null && !this.GVh) {
            this.GVh = true;
        }
    }

    public void vDE() {
        SSI();
        Bm();
        Eq(this.Lv);
        Eq();
        EM();
        VH vh = this.oS;
        if (vh != null) {
            vh.Is();
            this.oS.vDE();
            this.oS.Eq();
        }
        this.eV.setOnTouchListener(this);
        nO();
        ViewGroup viewGroup = (ViewGroup) this.eV.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(!this.nr);
        }
        com.bytedance.adsdk.ugeno.Is.Is is = this.fbV;
        if (is != null) {
            is.EM();
        }
        com.bytedance.adsdk.ugeno.Is.rJU rju = this.zcA;
        if (rju != null) {
            rju.Is();
        }
        VH vh2 = this.oS;
        if (vh2 != null) {
            vh2.EM();
        }
        if (this.Zz != null && vDE(22)) {
            this.Zz.Is(this.CM.get(22), (sWS.vDE) this, (sWS.Is) this);
        }
    }

    public com.bytedance.adsdk.ugeno.Is.Is nO(String str) {
        com.bytedance.adsdk.ugeno.Is.Is is = this.fbV;
        if (is != null && TextUtils.equals(str, is.eV())) {
            return this.fbV;
        }
        com.bytedance.adsdk.ugeno.Is.rJU rju = this.zcA;
        if (rju != null) {
            return rju.Is(str);
        }
        return null;
    }

    public void eV(int i) {
        if (vW()) {
            T t = this.eV;
            if (t instanceof vDE) {
                ((vDE) t).Is(i);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) t.getParent();
            if (viewGroup instanceof vDE) {
                ((vDE) viewGroup).Is(this.eV, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.eV.getLayoutParams();
        layoutParams.width = i;
        this.eV.setLayoutParams(layoutParams);
    }

    public void rJU(int i) {
        if (vW()) {
            T t = this.eV;
            if (t instanceof vDE) {
                ((vDE) t).vDE(i);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) t.getParent();
            if (viewGroup instanceof vDE) {
                ((vDE) viewGroup).vDE(this.eV, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.eV.getLayoutParams();
        layoutParams.height = i;
        this.eV.setLayoutParams(layoutParams);
    }

    public void Da(String str) {
        this.eAq = str;
    }

    public List<com.bytedance.adsdk.ugeno.EM.EM.Eq> VH(String str) {
        VH vh;
        if (TextUtils.isEmpty(str) || (vh = this.oS) == null) {
            return null;
        }
        return vh.Is(str);
    }

    public void bTR(String str) {
        this.PLq = str;
    }

    public void Is(ID id) {
        this.Io = id;
    }

    public void Is(YWK ywk) {
        this.Xr = ywk;
    }

    public void Eq(int i) {
        ViewGroup viewGroup = (ViewGroup) this.eV.getParent();
        if (viewGroup instanceof vDE) {
            ((vDE) viewGroup).Eq(this.eV, i);
        } else {
            this.eV.setVisibility(i);
        }
    }

    public void Is(sWS sws) {
        this.Zz = sws;
    }

    public void Is(Is.C0037Is is) {
        if (is != null) {
            this.rmy.setShape(0);
            this.rmy.setOrientation(is.Is);
            if (Build.VERSION.SDK_INT >= 29) {
                this.rmy.setColors(is.vDE, is.Eq);
            } else {
                this.rmy.setColors(is.vDE);
            }
            Zc();
            SFV();
            this.eV.setBackground(this.rmy);
        }
    }

    public boolean vDE(int i) {
        Map<Integer, vZ> map = this.CM;
        return map != null && map.containsKey(Integer.valueOf(i));
    }

    public void Eq(JSONObject jSONObject) {
        this.Eq = jSONObject;
    }

    public Eq<T> vDE(String str) {
        if (TextUtils.isEmpty(this.eAq) || !TextUtils.equals(this.eAq, str)) {
            return null;
        }
        return this;
    }

    public Eq<T> Eq(String str) {
        if (nO(str) != null) {
            return this;
        }
        return null;
    }

    public void vDE(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && this.CM != null) {
            try {
                int Is2 = Bm.Is(str).Is();
                vZ vZVar = new vZ();
                vZVar.Is(Is2);
                vZVar.Is(this);
                JSONObject jSONObject = new JSONObject(str2);
                if (Is2 == 3) {
                    try {
                        this.FfN = Float.parseFloat(com.bytedance.adsdk.ugeno.Eq.vDE.Is(jSONObject.optString("shakeAmplitude"), this.EM));
                    } catch (NumberFormatException unused) {
                        this.FfN = 12.0f;
                    }
                }
                if (!(this.Zz instanceof com.bytedance.adsdk.ugeno.core.Is.vDE)) {
                    Is(Is2, jSONObject, vZVar);
                    return;
                }
                throw null;
            } catch (JSONException unused2) {
            }
        }
    }

    public void EM(int i) {
        this.rmy.setShape(0);
        this.rmy.setColor(i);
        Zc();
        SFV();
        this.eV.setBackground(this.rmy);
    }

    public void Is(Drawable drawable) {
        this.eV.setBackground(drawable);
    }

    public void Is(ViewGroup.LayoutParams layoutParams) {
        T t = this.eV;
        if (t != null) {
            t.setLayoutParams(layoutParams);
        }
        this.cW = layoutParams;
    }

    public Eq<T> EM(String str) {
        return Is(str);
    }

    public void Is(boolean z, boolean z2) {
        if (this.eV != null) {
            Is(this.cW);
            if (z) {
                eV((int) this.vZ);
            }
            if (z2) {
                rJU((int) this.Bm);
            }
        }
    }

    public void Is(bTR.Is is) {
        this.Da = is;
    }

    public void vDE(Canvas canvas) {
        if (this instanceof Is) {
            com.bytedance.adsdk.ugeno.Is.Is is = this.fbV;
            if (is != null) {
                is.vDE(canvas);
            }
            com.bytedance.adsdk.ugeno.Is.rJU rju = this.zcA;
            if (rju != null) {
                rju.vDE(canvas);
            }
        }
    }

    public Eq<T> Is(String str) {
        if (TextUtils.isEmpty(this.PLq) || !TextUtils.equals(this.PLq, str)) {
            return null;
        }
        return this;
    }

    public void Is(boolean z) {
        this.nO = z;
    }

    public void Is(Is is) {
        this.rJU = is;
    }

    public void Is(PLq pLq) {
        this.VH = pLq;
    }

    public void Is(Da da) {
        this.cXu = da;
    }

    public void vDE(int i, int i2, int i3, int i4) {
        nO nOVar = this.rU;
        if (nOVar != null) {
            nOVar.Is(i, i2);
        }
        com.bytedance.adsdk.ugeno.Is.Is is = this.fbV;
        if (is != null) {
            is.Is(i, i2);
        }
        com.bytedance.adsdk.ugeno.Is.rJU rju = this.zcA;
        if (rju != null) {
            rju.Is(i, i2);
        }
    }

    public void Is(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -1964681502:
                    if (str.equals("clickable")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1901681170:
                    if (str.equals("onRenderSuccess")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1721943862:
                    if (str.equals("translateX")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1721943861:
                    if (str.equals("translateY")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1501175880:
                    if (str.equals("paddingLeft")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1375815020:
                    if (str.equals("minWidth")) {
                        c = 5;
                        break;
                    }
                    break;
                case -1351184668:
                    if (str.equals("onDelay")) {
                        c = 6;
                        break;
                    }
                    break;
                case -1337252761:
                    if (str.equals("onShake")) {
                        c = 7;
                        break;
                    }
                    break;
                case -1337126126:
                    if (str.equals("onSlide")) {
                        c = 8;
                        break;
                    }
                    break;
                case -1336288090:
                    if (str.equals("onTimer")) {
                        c = 9;
                        break;
                    }
                    break;
                case -1335874424:
                    if (str.equals("onTwist")) {
                        c = 10;
                        break;
                    }
                    break;
                case -1332194002:
                    if (str.equals("background")) {
                        c = 11;
                        break;
                    }
                    break;
                case -1291329255:
                    if (str.equals("events")) {
                        c = 12;
                        break;
                    }
                    break;
                case -1267206133:
                    if (str.equals("opacity")) {
                        c = 13;
                        break;
                    }
                    break;
                case -1228066334:
                    if (str.equals("borderTopLeftRadius")) {
                        c = 14;
                        break;
                    }
                    break;
                case -1221029593:
                    if (str.equals("height")) {
                        c = 15;
                        break;
                    }
                    break;
                case -1081309778:
                    if (str.equals("margin")) {
                        c = 16;
                        break;
                    }
                    break;
                case -1044792121:
                    if (str.equals("marginTop")) {
                        c = 17;
                        break;
                    }
                    break;
                case -1013407967:
                    if (str.equals("onDown")) {
                        c = 18;
                        break;
                    }
                    break;
                case -933876756:
                    if (str.equals("backgroundDrawable")) {
                        c = 19;
                        break;
                    }
                    break;
                case -925180581:
                    if (str.equals("rotate")) {
                        c = 20;
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c = 21;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c = 22;
                        break;
                    }
                    break;
                case -806339567:
                    if (str.equals("padding")) {
                        c = 23;
                        break;
                    }
                    break;
                case -681357156:
                    if (str.equals("triggerFunc")) {
                        c = 24;
                        break;
                    }
                    break;
                case -289173127:
                    if (str.equals("marginBottom")) {
                        c = 25;
                        break;
                    }
                    break;
                case -133587431:
                    if (str.equals("minHeight")) {
                        c = 26;
                        break;
                    }
                    break;
                case 3355:
                    if (str.equals("id")) {
                        c = 27;
                        break;
                    }
                    break;
                case 3176990:
                    if (str.equals("i18n")) {
                        c = 28;
                        break;
                    }
                    break;
                case 3373707:
                    if (str.equals("name")) {
                        c = 29;
                        break;
                    }
                    break;
                case 87811796:
                    if (str.equals("backgroundImageBlur")) {
                        c = 30;
                        break;
                    }
                    break;
                case 90130308:
                    if (str.equals("paddingTop")) {
                        c = 31;
                        break;
                    }
                    break;
                case 94750088:
                    if (str.equals("click")) {
                        c = ' ';
                        break;
                    }
                    break;
                case 105871684:
                    if (str.equals("onTap")) {
                        c = '!';
                        break;
                    }
                    break;
                case 108285963:
                    if (str.equals("ratio")) {
                        c = '\"';
                        break;
                    }
                    break;
                case 109250890:
                    if (str.equals("scale")) {
                        c = '#';
                        break;
                    }
                    break;
                case 113126854:
                    if (str.equals("width")) {
                        c = '$';
                        break;
                    }
                    break;
                case 202355100:
                    if (str.equals("paddingBottom")) {
                        c = '%';
                        break;
                    }
                    break;
                case 314070383:
                    if (str.equals("animations")) {
                        c = '&';
                        break;
                    }
                    break;
                case 320386138:
                    if (str.equals("onLoadMore")) {
                        c = '\'';
                        break;
                    }
                    break;
                case 333432965:
                    if (str.equals("borderTopRightRadius")) {
                        c = '(';
                        break;
                    }
                    break;
                case 529642498:
                    if (str.equals("overflow")) {
                        c = ')';
                        break;
                    }
                    break;
                case 581268560:
                    if (str.equals("borderBottomLeftRadius")) {
                        c = '*';
                        break;
                    }
                    break;
                case 588239831:
                    if (str.equals("borderBottomRightRadius")) {
                        c = '+';
                        break;
                    }
                    break;
                case 713848971:
                    if (str.equals("paddingRight")) {
                        c = ',';
                        break;
                    }
                    break;
                case 722830999:
                    if (str.equals("borderColor")) {
                        c = '-';
                        break;
                    }
                    break;
                case 737768677:
                    if (str.equals("borderStyle")) {
                        c = '.';
                        break;
                    }
                    break;
                case 741115130:
                    if (str.equals("borderWidth")) {
                        c = '/';
                        break;
                    }
                    break;
                case 843948038:
                    if (str.equals("onExposure")) {
                        c = '0';
                        break;
                    }
                    break;
                case 975087886:
                    if (str.equals("marginRight")) {
                        c = '1';
                        break;
                    }
                    break;
                case 1052832078:
                    if (str.equals("translate")) {
                        c = '2';
                        break;
                    }
                    break;
                case 1087723621:
                    if (str.equals("onAnimation")) {
                        c = '3';
                        break;
                    }
                    break;
                case 1118509956:
                    if (str.equals("animation")) {
                        c = '4';
                        break;
                    }
                    break;
                case 1151851515:
                    if (str.equals("animatorSet")) {
                        c = '5';
                        break;
                    }
                    break;
                case 1158381436:
                    if (str.equals("onPullToRefresh")) {
                        c = '6';
                        break;
                    }
                    break;
                case 1287124693:
                    if (str.equals(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                        c = '7';
                        break;
                    }
                    break;
                case 1292595405:
                    if (str.equals("backgroundImage")) {
                        c = '8';
                        break;
                    }
                    break;
                case 1301532860:
                    if (str.equals("backgroundScale")) {
                        c = '9';
                        break;
                    }
                    break;
                case 1349188574:
                    if (str.equals("borderRadius")) {
                        c = ':';
                        break;
                    }
                    break;
                case 1384173149:
                    if (str.equals("rotateX")) {
                        c = ';';
                        break;
                    }
                    break;
                case 1384173150:
                    if (str.equals("rotateY")) {
                        c = '<';
                        break;
                    }
                    break;
                case 1384173151:
                    if (str.equals("rotateZ")) {
                        c = dc.T;
                        break;
                    }
                    break;
                case 1490730380:
                    if (str.equals("onScroll")) {
                        c = '>';
                        break;
                    }
                    break;
                case 1671308008:
                    if (str.equals("disable")) {
                        c = '?';
                        break;
                    }
                    break;
                case 1685004456:
                    if (str.equals("onLongTap")) {
                        c = '@';
                        break;
                    }
                    break;
                case 1941332754:
                    if (str.equals(ViewHierarchyConstants.DIMENSION_VISIBILITY_KEY)) {
                        c = 'A';
                        break;
                    }
                    break;
                case 1970934485:
                    if (str.equals("marginLeft")) {
                        c = 'B';
                        break;
                    }
                    break;
                case 1997542747:
                    if (str.equals("availability")) {
                        c = 'C';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.Ucx = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, true);
                    return;
                case 1:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 18:
                case '!':
                case '\'':
                case '0':
                case '3':
                case '6':
                case '>':
                case '@':
                    vDE(str, str2);
                    return;
                case 2:
                    this.Is = true;
                    this.AE = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f));
                    return;
                case 3:
                    this.YOp = true;
                    this.LD = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f));
                    return;
                case 4:
                    this.hi = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.Tf = true;
                    return;
                case 5:
                    this.ySz = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case 11:
                case '7':
                    if (com.bytedance.adsdk.ugeno.bTR.Is.Eq(str2)) {
                        this.RP = true;
                        this.Gj = com.bytedance.adsdk.ugeno.bTR.Is.vDE(str2);
                        return;
                    }
                    this.sp = com.bytedance.adsdk.ugeno.bTR.Is.Is(str2, 0);
                    this.RP = false;
                    return;
                case 12:
                    this.oS = VH.Is(this, str2);
                    return;
                case 13:
                    this.tm = true;
                    this.cq = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 1.0f);
                    return;
                case 14:
                    this.UYW = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.Dr = true;
                    return;
                case 15:
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.Bm = -1.0f;
                    } else if (TextUtils.equals(str2, "wrap_content")) {
                        this.Bm = -2.0f;
                    } else {
                        this.Bm = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    }
                    this.sLi = true;
                    return;
                case 16:
                    this.sWS = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    return;
                case 17:
                    this.ID = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.Xfp = true;
                    return;
                case 19:
                case '8':
                    this.Ayh = str2;
                    return;
                case 20:
                    this.Zs = true;
                    this.sY = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case 21:
                    this.qd = true;
                    this.Jx = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case 22:
                    this.rQ = true;
                    this.Pal = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case 23:
                    this.SSI = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.by = true;
                    return;
                case 24:
                    this.JSb = str2;
                    return;
                case 25:
                    this.Dv = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.DaZ = true;
                    return;
                case 26:
                    this.feP = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case 27:
                    this.PLq = str2;
                    return;
                case 28:
                    this.iek = com.bytedance.adsdk.ugeno.bTR.vDE.Is(str2, (JSONObject) null);
                    return;
                case 29:
                    this.eAq = str2;
                    return;
                case 30:
                    float Is2 = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    this.Ki = Is2;
                    if (Is2 > 0.0f) {
                        this.oGK = true;
                        return;
                    }
                    return;
                case 31:
                    this.aW = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.jT = true;
                    return;
                case ' ':
                    this.sBS = str2;
                    return;
                case '\"':
                    this.Hnc = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case '#':
                    this.qd = true;
                    this.rQ = true;
                    float[] Eq2 = com.bytedance.adsdk.ugeno.Is.EM.Eq(str2);
                    this.Jx = Eq2[0];
                    this.Pal = Eq2[1];
                    return;
                case '$':
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.vZ = -1.0f;
                    } else if (TextUtils.equals(str2, "wrap_content")) {
                        this.vZ = -2.0f;
                    } else {
                        this.vZ = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    }
                    this.TO = true;
                    return;
                case '%':
                    this.vW = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.Zgl = true;
                    return;
                case '&':
                    List<com.bytedance.adsdk.ugeno.Is.Eq> Is3 = com.bytedance.adsdk.ugeno.Is.EM.Is(str2, this.EM);
                    if (Is3 != null && !Is3.isEmpty()) {
                        this.zcA = new com.bytedance.adsdk.ugeno.Is.rJU(this.vDE, this, Is3);
                        return;
                    }
                    return;
                case '(':
                    this.vNj = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.SFV = true;
                    return;
                case ')':
                    this.nr = eAq(str2);
                    return;
                case '*':
                    this.sO = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.Zc = true;
                    return;
                case '+':
                    this.qeX = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.sIi = true;
                    return;
                case ',':
                    this.zN = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.JB = true;
                    return;
                case '-':
                    this.pM = com.bytedance.adsdk.ugeno.bTR.Is.Is(str2);
                    return;
                case '.':
                    this.lc = str2;
                    return;
                case '/':
                    this.UJ = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    return;
                case '1':
                    this.uQ = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.iEF = true;
                    return;
                case '2':
                    this.Is = true;
                    this.YOp = true;
                    float[] Eq3 = com.bytedance.adsdk.ugeno.Is.EM.Eq(str2);
                    this.AE = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, Eq3[0]);
                    this.LD = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, Eq3[1]);
                    return;
                case '4':
                    try {
                        this.fbV = new com.bytedance.adsdk.ugeno.Is.Is(this.vDE, this, com.bytedance.adsdk.ugeno.Is.EM.Is(new JSONObject(str2), this.EM));
                        return;
                    } catch (JSONException unused) {
                        return;
                    }
                case '5':
                    this.zA = com.bytedance.adsdk.ugeno.core.Is.Is(str2, this);
                    return;
                case '9':
                    this.qE = true;
                    this.Vf = PLq(str2);
                    return;
                case ':':
                    this.OD = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    return;
                case R.styleable.AppCompatTheme_dialogCornerRadius:
                    this.ob = true;
                    this.yy = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case '<':
                    this.eC = true;
                    this.NGr = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case R.styleable.AppCompatTheme_dialogTheme:
                    this.sJ = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case R.styleable.AppCompatTheme_dividerVertical:
                    this.wt = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, false);
                    return;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
                    if (TextUtils.equals("visible", str2)) {
                        this.Lv = 0;
                    } else if (TextUtils.equals("invisible", str2)) {
                        this.Lv = 4;
                    } else if (TextUtils.equals("gone", str2) || TextUtils.equals("hidden", str2)) {
                        this.Lv = 8;
                    }
                    this.eV.setVisibility(this.Lv);
                    return;
                case R.styleable.AppCompatTheme_editTextBackground:
                    this.YWK = com.bytedance.adsdk.ugeno.bTR.Da.Is(this.vDE, str2);
                    this.HO = true;
                    return;
                case R.styleable.AppCompatTheme_editTextColor:
                    this.vH = !TextUtils.equals(str2, "unavailable");
                    return;
                default:
                    return;
            }
        }
    }

    public Eq vDE(Eq eq) {
        if (eq.by() != null || !(eq instanceof Is)) {
            return vDE((Eq) eq.by());
        }
        return eq;
    }

    @Deprecated
    public void Is(int i, JSONObject jSONObject, vZ vZVar) {
        JSONObject optJSONObject = jSONObject.optJSONObject("success");
        if (optJSONObject != null) {
            vZ vZVar2 = new vZ();
            vZVar2.Is(optJSONObject);
            vZVar2.Is(this);
            vZVar.Is(vZVar2);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject(d9.f.e);
        if (optJSONObject2 != null) {
            vZ vZVar3 = new vZ();
            vZVar3.Is(optJSONObject2);
            vZVar3.Is(this);
            vZVar.vDE(vZVar3);
        }
        vZVar.Is(jSONObject);
        this.CM.put(Integer.valueOf(i), vZVar);
    }

    public int[] Is(int i, int i2) {
        if (this.Hnc > 0.0f) {
            if (this.TO) {
                int size = View.MeasureSpec.getSize(i);
                float f = this.Hnc;
                if (f != 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (((float) size) / f), 1073741824);
                }
            } else if (this.sLi) {
                int size2 = View.MeasureSpec.getSize(i2);
                float f2 = this.Hnc;
                if (f2 != 0.0f) {
                    i = View.MeasureSpec.makeMeasureSpec((int) (((float) size2) * f2), 1073741824);
                }
            }
        }
        if (this.Io != null && !this.Tg) {
            this.Tg = true;
        }
        return new int[]{i, i2};
    }

    public void Is(int i, int i2, int i3, int i4) {
        if (this.Io != null && !this.mE) {
            this.mE = true;
        }
    }

    public void Is(Canvas canvas, IAnimation iAnimation) {
        nO nOVar = this.rU;
        if (nOVar != null) {
            nOVar.Is(canvas, iAnimation);
        }
    }

    public void Is(Canvas canvas) {
        if (!(this instanceof Is)) {
            com.bytedance.adsdk.ugeno.Is.Is is = this.fbV;
            if (is != null) {
                is.Is(canvas);
            }
            com.bytedance.adsdk.ugeno.Is.rJU rju = this.zcA;
            if (rju != null) {
                rju.Is(canvas);
            }
        }
    }

    public void Is(vZ vZVar) {
        Is<ViewGroup> is;
        Eq<T> EM2;
        if (vZVar != null && vZVar.Eq() != null && TextUtils.equals(vZVar.Eq().optString("type"), "onDismiss")) {
            String optString = vZVar.Eq().optString("nodeId");
            Eq(8);
            this.bTR = (Is) vDE(this);
            if (!TextUtils.isEmpty(optString) && (is = this.bTR) != null && (EM2 = is.EM(optString)) != null) {
                EM2.Eq(8);
            }
        }
    }

    public void Is(com.bytedance.adsdk.ugeno.EM.Is.Is is) {
        this.bx = is;
    }

    public void Is(String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.EM.EM.Eq> VH2 = VH(str);
        if (VH2 != null && !VH2.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.EM.EM.Eq next : VH2) {
                next.Is((com.bytedance.adsdk.ugeno.EM.PLq) this.oS);
                next.Is(objArr);
            }
        }
    }

    public void Is(com.bytedance.adsdk.ugeno.core.eV eVVar) {
        VH vh = this.oS;
        if (vh != null) {
            vh.Is(eVVar);
        }
    }

    public void Is(com.bytedance.adsdk.ugeno.core.rJU rju) {
        this.uiI = rju;
    }
}
