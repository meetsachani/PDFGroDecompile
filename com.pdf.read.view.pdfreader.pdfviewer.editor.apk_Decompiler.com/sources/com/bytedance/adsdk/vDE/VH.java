package com.bytedance.adsdk.vDE;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.adsdk.vDE.Eq.rJU;
import com.bytedance.adsdk.vDE.eV.HO;
import com.bytedance.adsdk.vDE.rJU.Eq;
import com.bytedance.adsdk.vDE.rJU.eV;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;

public class VH extends Drawable implements Animatable, Drawable.Callback {
    private Matrix Ayh;
    private EM Bm;
    private boolean Da = false;
    private Dv DaZ;
    private boolean Dv;
    private bTR EM;
    ySz Eq;
    private boolean HO;
    private boolean ID;
    String Is;
    private Rect JB;
    private View Ki;
    private final ValueAnimator.AnimatorUpdateListener PLq;
    private boolean SSI;
    private Paint Tf;
    private vDE VH = vDE.NONE;
    private Matrix Vf;
    private boolean Xfp;
    private Map<String, Typeface> YWK;
    private RectF Zgl;
    private Canvas aW;
    private boolean bTR = false;
    private RectF by;
    private com.bytedance.adsdk.vDE.vDE.vDE eAq;
    /* access modifiers changed from: private */
    public final Eq eV;
    private int feP;
    private final Matrix hi;
    private boolean iEF;
    private Rect jT;
    private final ArrayList<Is> nO = new ArrayList<>();
    private boolean oGK;
    private boolean rJU = true;
    private com.bytedance.adsdk.vDE.vDE.Is sWS;
    private RectF sp;
    private boolean uQ;
    Eq vDE;
    private Rect vW;
    private String vZ;
    /* access modifiers changed from: private */
    public com.bytedance.adsdk.vDE.Eq.Eq.vDE ySz;
    private Bitmap zN;

    public interface Is {
        void Is(bTR btr);
    }

    public enum vDE {
        NONE,
        PLAY,
        RESUME
    }

    public VH() {
        Eq eq = new Eq();
        this.eV = eq;
        AnonymousClass1 r3 = new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (VH.this.ySz != null) {
                    VH.this.ySz.Is(VH.this.eV.rJU());
                }
            }
        };
        this.PLq = r3;
        this.ID = false;
        this.Dv = true;
        this.feP = 255;
        this.DaZ = Dv.AUTOMATIC;
        this.SSI = false;
        this.hi = new Matrix();
        this.oGK = false;
        eq.addUpdateListener(r3);
    }

    private boolean Ayh() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        return (parent instanceof ViewGroup) && !((ViewGroup) parent).getClipChildren();
    }

    private com.bytedance.adsdk.vDE.vDE.vDE JB() {
        com.bytedance.adsdk.vDE.vDE.vDE vde = this.eAq;
        if (vde != null && !vde.Is(Zgl())) {
            this.eAq = null;
        }
        if (this.eAq == null) {
            this.eAq = new com.bytedance.adsdk.vDE.vDE.vDE(getCallback(), this.vZ, this.Bm, this.EM.YWK());
        }
        return this.eAq;
    }

    private boolean Tf() {
        return this.rJU || this.bTR;
    }

    private Context Zgl() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private void by() {
        bTR btr = this.EM;
        if (btr != null) {
            this.SSI = this.DaZ.Is(Build.VERSION.SDK_INT, btr.Is(), btr.vDE());
        }
    }

    private com.bytedance.adsdk.vDE.vDE.Is jT() {
        if (getCallback() == null) {
            return null;
        }
        if (this.sWS == null) {
            com.bytedance.adsdk.vDE.vDE.Is is = new com.bytedance.adsdk.vDE.vDE.Is(getCallback(), this.vDE);
            this.sWS = is;
            String str = this.Is;
            if (str != null) {
                is.Is(str);
            }
        }
        return this.sWS;
    }

    private void sp() {
        if (this.aW == null) {
            this.aW = new Canvas();
            this.sp = new RectF();
            this.Ayh = new Matrix();
            this.Vf = new Matrix();
            this.vW = new Rect();
            this.by = new RectF();
            this.Tf = new com.bytedance.adsdk.vDE.Is.Is();
            this.JB = new Rect();
            this.jT = new Rect();
            this.Zgl = new RectF();
        }
    }

    public float Bm() {
        return this.eV.sWS();
    }

    public ID Da() {
        bTR btr = this.EM;
        if (btr != null) {
            return btr.Eq();
        }
        return null;
    }

    public boolean DaZ() {
        return this.YWK == null && this.Eq == null && this.EM.Bm().size() > 0;
    }

    public int Dv() {
        return (int) this.eV.bTR();
    }

    public String EM() {
        return this.vZ;
    }

    public boolean Eq() {
        return this.Dv;
    }

    public boolean HO() {
        Eq eq = this.eV;
        if (eq == null) {
            return false;
        }
        return eq.isRunning();
    }

    public void ID() {
        this.eV.removeAllListeners();
    }

    public void PLq() {
        if (this.ySz == null) {
            this.nO.add(new Is() {
                public void Is(bTR btr) {
                    VH.this.PLq();
                }
            });
            return;
        }
        by();
        if (Tf() || feP() == 0) {
            if (isVisible()) {
                this.eV.PLq();
                this.VH = vDE.NONE;
            } else {
                this.VH = vDE.PLAY;
            }
        }
        if (!Tf()) {
            Eq((int) (YWK() < 0.0f ? Bm() : sWS()));
            this.eV.eAq();
            if (!isVisible()) {
                this.VH = vDE.NONE;
            }
        }
    }

    public bTR SSI() {
        return this.EM;
    }

    public boolean VH() {
        return this.Xfp;
    }

    public ySz Xfp() {
        return this.Eq;
    }

    public float YWK() {
        return this.eV.nO();
    }

    public float aW() {
        return this.eV.rJU();
    }

    public boolean bTR() {
        return this.SSI;
    }

    public void draw(Canvas canvas) {
        eV.Is("Drawable#draw");
        try {
            if (this.SSI) {
                Is(canvas, this.ySz);
            } else {
                Is(canvas);
            }
        } catch (Throwable unused) {
        }
        this.oGK = false;
        eV.vDE("Drawable#draw");
    }

    public void eAq() {
        this.nO.clear();
        this.eV.eAq();
        if (!isVisible()) {
            this.VH = vDE.NONE;
        }
    }

    public boolean eV() {
        return this.ID;
    }

    public int feP() {
        return this.eV.getRepeatCount();
    }

    public int getAlpha() {
        return this.feP;
    }

    public int getIntrinsicHeight() {
        bTR btr = this.EM;
        if (btr == null) {
            return -1;
        }
        return btr.EM().height();
    }

    public int getIntrinsicWidth() {
        bTR btr = this.EM;
        if (btr == null) {
            return -1;
        }
        return btr.EM().width();
    }

    public int getOpacity() {
        return -3;
    }

    public void hi() {
        this.nO.clear();
        this.eV.cancel();
        if (!isVisible()) {
            this.VH = vDE.NONE;
        }
    }

    public boolean iEF() {
        if (isVisible()) {
            return this.eV.isRunning();
        }
        vDE vde = this.VH;
        return vde == vDE.PLAY || vde == vDE.RESUME;
    }

    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public void invalidateSelf() {
        if (!this.oGK) {
            this.oGK = true;
            Drawable.Callback callback = getCallback();
            if (callback != null) {
                callback.invalidateDrawable(this);
            }
        }
    }

    public boolean isRunning() {
        return HO();
    }

    public void nO() {
        if (this.eV.isRunning()) {
            this.eV.cancel();
            if (!isVisible()) {
                this.VH = vDE.NONE;
            }
        }
        this.EM = null;
        this.ySz = null;
        this.eAq = null;
        this.eV.Da();
        invalidateSelf();
    }

    public Dv rJU() {
        return this.SSI ? Dv.SOFTWARE : Dv.HARDWARE;
    }

    public float sWS() {
        return this.eV.YWK();
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    public void setAlpha(int i) {
        this.feP = i;
        invalidateSelf();
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }

    public boolean setVisible(boolean z, boolean z2) {
        boolean z3 = !isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            vDE vde = this.VH;
            if (vde == vDE.PLAY) {
                PLq();
            } else if (vde == vDE.RESUME) {
                vZ();
            }
        } else if (this.eV.isRunning()) {
            zN();
            this.VH = vDE.RESUME;
        } else if (!z3) {
            this.VH = vDE.NONE;
        }
        return visible;
    }

    public void start() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View) || !((View) callback).isInEditMode()) {
            PLq();
        }
    }

    public void stop() {
        eAq();
    }

    public void uQ() {
        this.eV.removeAllUpdateListeners();
        this.eV.addUpdateListener(this.PLq);
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public RectF vW() {
        return this.sp;
    }

    public void vZ() {
        if (this.ySz == null) {
            this.nO.add(new Is() {
                public void Is(bTR btr) {
                    VH.this.vZ();
                }
            });
            return;
        }
        by();
        if (Tf() || feP() == 0) {
            if (isVisible()) {
                this.eV.Bm();
                this.VH = vDE.NONE;
            } else {
                this.VH = vDE.RESUME;
            }
        }
        if (!Tf()) {
            Eq((int) (YWK() < 0.0f ? Bm() : sWS()));
            this.eV.eAq();
            if (!isVisible()) {
                this.VH = vDE.NONE;
            }
        }
    }

    public int ySz() {
        return this.eV.getRepeatMode();
    }

    public void zN() {
        this.nO.clear();
        this.eV.vZ();
        if (!isVisible()) {
            this.VH = vDE.NONE;
        }
    }

    public void EM(boolean z) {
        if (this.iEF != z) {
            this.iEF = z;
            com.bytedance.adsdk.vDE.Eq.Eq.vDE vde = this.ySz;
            if (vde != null) {
                vde.Is(z);
            }
        }
    }

    public void Eq(boolean z) {
        this.HO = z;
        bTR btr = this.EM;
        if (btr != null) {
            btr.vDE(z);
        }
    }

    public void Is(View view) {
        this.Ki = view;
    }

    public void bTR(boolean z) {
        this.bTR = z;
    }

    public void eV(boolean z) {
        this.Xfp = z;
    }

    public void rJU(boolean z) {
        this.Da = z;
    }

    public com.bytedance.adsdk.vDE.Eq.Eq.vDE vDE() {
        return this.ySz;
    }

    public void Da(boolean z) {
        this.eV.Eq(z);
    }

    public View Is() {
        return this.Ki;
    }

    public void bTR(String str) {
        this.Is = str;
        com.bytedance.adsdk.vDE.vDE.Is jT2 = jT();
        if (jT2 != null) {
            jT2.Is(str);
        }
    }

    public void eV(int i) {
        this.eV.setRepeatCount(i);
    }

    public nO rJU(String str) {
        bTR btr = this.EM;
        if (btr == null) {
            return null;
        }
        return btr.YWK().get(str);
    }

    public void vDE(boolean z) {
        this.ID = z;
    }

    public void Is(boolean z, Context context) {
        if (this.uQ != z) {
            this.uQ = z;
            if (this.EM != null) {
                Is(context);
            }
        }
    }

    public Bitmap eV(String str) {
        com.bytedance.adsdk.vDE.vDE.vDE JB2 = JB();
        if (JB2 != null) {
            return JB2.Is(str);
        }
        return null;
    }

    public void vDE(final int i) {
        if (this.EM == null) {
            this.nO.add(new Is() {
                public void Is(bTR btr) {
                    VH.this.vDE(i);
                }
            });
        } else {
            this.eV.vDE(((float) i) + 0.99f);
        }
    }

    public void Eq(final String str) {
        bTR btr = this.EM;
        if (btr == null) {
            this.nO.add(new Is() {
                public void Is(bTR btr) {
                    VH.this.Eq(str);
                }
            });
            return;
        }
        rJU Eq2 = btr.Eq(str);
        if (Eq2 != null) {
            vDE((int) (Eq2.Is + Eq2.vDE));
            return;
        }
        throw new IllegalArgumentException(OooOOO0.OooO00o("Cannot find marker with name ", str, "."));
    }

    public void EM(final String str) {
        bTR btr = this.EM;
        if (btr == null) {
            this.nO.add(new Is() {
                public void Is(bTR btr) {
                    VH.this.EM(str);
                }
            });
            return;
        }
        rJU Eq2 = btr.Eq(str);
        if (Eq2 != null) {
            int i = (int) Eq2.Is;
            Is(i, ((int) Eq2.vDE) + i);
            return;
        }
        throw new IllegalArgumentException(OooOOO0.OooO00o("Cannot find marker with name ", str, "."));
    }

    public void vDE(final float f) {
        bTR btr = this.EM;
        if (btr == null) {
            this.nO.add(new Is() {
                public void Is(bTR btr) {
                    VH.this.vDE(f);
                }
            });
        } else {
            this.eV.vDE(eV.Is(btr.rJU(), this.EM.bTR(), f));
        }
    }

    public void Is(boolean z) {
        if (z != this.Dv) {
            this.Dv = z;
            com.bytedance.adsdk.vDE.Eq.Eq.vDE vde = this.ySz;
            if (vde != null) {
                vde.vDE(z);
            }
            invalidateSelf();
        }
    }

    public void vDE(final String str) {
        bTR btr = this.EM;
        if (btr == null) {
            this.nO.add(new Is() {
                public void Is(bTR btr) {
                    VH.this.vDE(str);
                }
            });
            return;
        }
        rJU Eq2 = btr.Eq(str);
        if (Eq2 != null) {
            Is((int) Eq2.Is);
            return;
        }
        throw new IllegalArgumentException(OooOOO0.OooO00o("Cannot find marker with name ", str, "."));
    }

    public void Is(String str) {
        this.vZ = str;
    }

    public boolean Is(bTR btr, Context context) {
        if (this.EM == btr) {
            return false;
        }
        this.oGK = true;
        nO();
        this.EM = btr;
        Is(context);
        this.eV.Is(btr);
        EM(this.eV.getAnimatedFraction());
        Iterator it2 = new ArrayList(this.nO).iterator();
        while (it2.hasNext()) {
            Is is = (Is) it2.next();
            if (is != null) {
                is.Is(btr);
            }
            it2.remove();
        }
        this.nO.clear();
        btr.vDE(this.HO);
        by();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable((Drawable) null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void Eq(float f) {
        this.eV.Eq(f);
    }

    public void Eq(final int i) {
        if (this.EM == null) {
            this.nO.add(new Is() {
                public void Is(bTR btr) {
                    VH.this.Eq(i);
                }
            });
        } else {
            this.eV.Is((float) i);
        }
    }

    public void EM(final float f) {
        if (this.EM == null) {
            this.nO.add(new Is() {
                public void Is(bTR btr) {
                    VH.this.EM(f);
                }
            });
            return;
        }
        eV.Is("Drawable#setProgress");
        this.eV.Is(this.EM.Is(f));
        eV.vDE("Drawable#setProgress");
    }

    public void vDE(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.eV.removeUpdateListener(animatorUpdateListener);
    }

    public void vDE(Animator.AnimatorListener animatorListener) {
        this.eV.removeListener(animatorListener);
    }

    private void vDE(int i, int i2) {
        Bitmap bitmap = this.zN;
        if (bitmap == null || bitmap.getWidth() < i || this.zN.getHeight() < i2) {
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.zN = createBitmap;
            this.aW.setBitmap(createBitmap);
            this.oGK = true;
        } else if (this.zN.getWidth() > i || this.zN.getHeight() > i2) {
            Bitmap createBitmap2 = Bitmap.createBitmap(this.zN, 0, 0, i, i2);
            this.zN = createBitmap2;
            this.aW.setBitmap(createBitmap2);
            this.oGK = true;
        }
    }

    public void EM(int i) {
        this.eV.setRepeatMode(i);
    }

    public void Is(Dv dv) {
        this.DaZ = dv;
        by();
    }

    private void Is(Context context) {
        bTR btr = this.EM;
        if (btr != null) {
            com.bytedance.adsdk.vDE.Eq.Eq.vDE vde = new com.bytedance.adsdk.vDE.Eq.Eq.vDE(this, HO.Is(btr), btr.vZ(), btr, context);
            this.ySz = vde;
            if (this.iEF) {
                vde.Is(true);
            }
            this.ySz.vDE(this.Dv);
        }
    }

    public void Is(final int i) {
        if (this.EM == null) {
            this.nO.add(new Is() {
                public void Is(bTR btr) {
                    VH.this.Is(i);
                }
            });
        } else {
            this.eV.Is(i);
        }
    }

    public void Is(final float f) {
        bTR btr = this.EM;
        if (btr == null) {
            this.nO.add(new Is() {
                public void Is(bTR btr) {
                    VH.this.Is(f);
                }
            });
        } else {
            Is((int) eV.Is(btr.rJU(), this.EM.bTR(), f));
        }
    }

    public void Is(final int i, final int i2) {
        if (this.EM == null) {
            this.nO.add(new Is() {
                public void Is(bTR btr) {
                    VH.this.Is(i, i2);
                }
            });
        } else {
            this.eV.Is((float) i, ((float) i2) + 0.99f);
        }
    }

    public void Is(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.eV.addUpdateListener(animatorUpdateListener);
    }

    public void Is(Animator.AnimatorListener animatorListener) {
        this.eV.addListener(animatorListener);
    }

    public void Is(Boolean bool) {
        this.rJU = bool.booleanValue();
    }

    public void Is(EM em) {
        this.Bm = em;
        com.bytedance.adsdk.vDE.vDE.vDE vde = this.eAq;
        if (vde != null) {
            vde.Is(em);
        }
    }

    public void Is(Eq eq) {
        this.vDE = eq;
        com.bytedance.adsdk.vDE.vDE.Is is = this.sWS;
        if (is != null) {
            is.Is(eq);
        }
    }

    public void Is(Map<String, Typeface> map) {
        if (map != this.YWK) {
            this.YWK = map;
            invalidateSelf();
        }
    }

    public void Is(ySz ysz) {
        this.Eq = ysz;
    }

    public Bitmap Is(String str, Bitmap bitmap) {
        com.bytedance.adsdk.vDE.vDE.vDE JB2 = JB();
        if (JB2 == null) {
            return null;
        }
        Bitmap Is2 = JB2.Is(str, bitmap);
        invalidateSelf();
        return Is2;
    }

    public Typeface Is(com.bytedance.adsdk.vDE.Eq.Eq eq) {
        Map<String, Typeface> map = this.YWK;
        if (map != null) {
            String Is2 = eq.Is();
            if (map.containsKey(Is2)) {
                return map.get(Is2);
            }
            String vDE2 = eq.vDE();
            if (map.containsKey(vDE2)) {
                return map.get(vDE2);
            }
            String str = eq.Is() + "-" + eq.Eq();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.bytedance.adsdk.vDE.vDE.Is jT2 = jT();
        if (jT2 != null) {
            return jT2.Is(eq);
        }
        return null;
    }

    private void Is(Canvas canvas) {
        com.bytedance.adsdk.vDE.Eq.Eq.vDE vde = this.ySz;
        bTR btr = this.EM;
        if (vde != null && btr != null) {
            this.hi.reset();
            Rect bounds = getBounds();
            if (!bounds.isEmpty()) {
                this.hi.preScale(((float) bounds.width()) / ((float) btr.EM().width()), ((float) bounds.height()) / ((float) btr.EM().height()));
                this.hi.preTranslate((float) bounds.left, (float) bounds.top);
            }
            vde.Is(canvas, this.hi, this.feP);
        }
    }

    private void Is(Canvas canvas, com.bytedance.adsdk.vDE.Eq.Eq.vDE vde) {
        if (this.EM != null && vde != null) {
            sp();
            canvas.getMatrix(this.Ayh);
            canvas.getClipBounds(this.vW);
            Is(this.vW, this.by);
            this.Ayh.mapRect(this.by);
            Is(this.by, this.vW);
            if (this.Dv) {
                this.sp.set(0.0f, 0.0f, (float) getIntrinsicWidth(), (float) getIntrinsicHeight());
            } else {
                vde.Is(this.sp, (Matrix) null, false);
            }
            this.Ayh.mapRect(this.sp);
            Rect bounds = getBounds();
            float width = ((float) bounds.width()) / ((float) getIntrinsicWidth());
            float height = ((float) bounds.height()) / ((float) getIntrinsicHeight());
            Is(this.sp, width, height);
            if (!Ayh()) {
                RectF rectF = this.sp;
                Rect rect = this.vW;
                rectF.intersect((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
            }
            int ceil = (int) Math.ceil((double) this.sp.width());
            int ceil2 = (int) Math.ceil((double) this.sp.height());
            if (ceil != 0 && ceil2 != 0) {
                vDE(ceil, ceil2);
                if (this.oGK) {
                    this.hi.set(this.Ayh);
                    this.hi.preScale(width, height);
                    Matrix matrix = this.hi;
                    RectF rectF2 = this.sp;
                    matrix.postTranslate(-rectF2.left, -rectF2.top);
                    this.zN.eraseColor(0);
                    vde.Is(this.aW, this.hi, this.feP);
                    this.Ayh.invert(this.Vf);
                    this.Vf.mapRect(this.Zgl, this.sp);
                    Is(this.Zgl, this.jT);
                }
                this.JB.set(0, 0, ceil, ceil2);
                canvas.drawBitmap(this.zN, this.JB, this.jT, this.Tf);
            }
        }
    }

    private void Is(RectF rectF, Rect rect) {
        rect.set((int) Math.floor((double) rectF.left), (int) Math.floor((double) rectF.top), (int) Math.ceil((double) rectF.right), (int) Math.ceil((double) rectF.bottom));
    }

    private void Is(Rect rect, RectF rectF) {
        rectF.set((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
    }

    private void Is(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }
}
