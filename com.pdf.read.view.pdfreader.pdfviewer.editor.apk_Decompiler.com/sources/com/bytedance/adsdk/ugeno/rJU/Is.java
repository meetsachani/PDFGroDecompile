package com.bytedance.adsdk.ugeno.rJU;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.bytedance.adsdk.ugeno.Da.Eq;
import com.bytedance.adsdk.ugeno.rJU.Is.vDE;
import com.bytedance.adsdk.ugeno.rJU.vDE.EM;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class Is<T> extends FrameLayout implements Eq.EM {
    private static final Interpolator hi = new Interpolator() {
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    /* access modifiers changed from: private */
    public boolean Bm = true;
    private int Da = -1;
    private Eq DaZ;
    private int Dv = 0;
    /* access modifiers changed from: private */
    public int EM = 2000;
    protected Context Eq;
    private FrameLayout HO;
    private int ID = 0;
    protected List<T> Is = new CopyOnWriteArrayList();
    /* access modifiers changed from: private */
    public float PLq = 1.0f;
    private Scroller SSI;
    private int VH = -1;
    private C0039Is Xfp;
    private boolean YWK;
    /* access modifiers changed from: private */
    public final Runnable aW = new Runnable() {
        public void run() {
            if (Is.this.vZ) {
                int currentItem = Is.this.vDE.getCurrentItem() + 1;
                if (Is.this.Bm) {
                    if (currentItem >= 1024) {
                        Is.this.vDE.Is(512, false);
                    } else {
                        Is.this.vDE.Is(currentItem, true);
                    }
                    Is is = Is.this;
                    is.postDelayed(is.aW, (long) Is.this.EM);
                    return;
                }
                com.bytedance.adsdk.ugeno.Da.vDE adapter = Is.this.vDE.getAdapter();
                if (adapter == null) {
                    return;
                }
                if (currentItem >= adapter.Is()) {
                    Is.this.vDE.Is(0, false);
                    Is is2 = Is.this;
                    is2.postDelayed(is2.aW, (long) Is.this.EM);
                    return;
                }
                Is.this.vDE.Is(currentItem, true);
                Is is3 = Is.this;
                is3.postDelayed(is3.aW, (long) Is.this.EM);
            }
        }
    };
    private int bTR = 0;
    private boolean eAq = true;
    private int eV = 500;
    /* access modifiers changed from: private */
    public int feP = 0;
    private com.bytedance.adsdk.ugeno.rJU.Is.Is iEF;
    private String nO = "normal";
    /* access modifiers changed from: private */
    public int rJU = 500;
    /* access modifiers changed from: private */
    public boolean sWS = true;
    private boolean uQ;
    protected com.bytedance.adsdk.ugeno.Da.Eq vDE;
    /* access modifiers changed from: private */
    public boolean vZ = true;
    private int ySz = 0;
    private final Runnable zN = new Runnable() {
        public void run() {
            int currentItem = Is.this.vDE.getCurrentItem() + 1;
            if (!Is.this.Bm) {
                com.bytedance.adsdk.ugeno.Da.vDE adapter = Is.this.vDE.getAdapter();
                if (adapter == null) {
                    return;
                }
                if (currentItem >= adapter.Is()) {
                    Is.this.vDE.Is(0, false);
                } else {
                    Is.this.vDE.Is(currentItem, true);
                }
            } else if (currentItem >= 1024) {
                Is.this.vDE.Is(512, false);
            } else {
                Is.this.vDE.Is(currentItem, true);
            }
        }
    };

    public class Eq extends com.bytedance.adsdk.ugeno.Da.Eq {
        public Eq(Context context) {
            super(context);
        }

        private MotionEvent Is(MotionEvent motionEvent) {
            float width = (float) getWidth();
            float height = (float) getHeight();
            motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
            return motionEvent;
        }

        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (!Is.this.sWS) {
                return false;
            }
            try {
                if (Is.this.feP != 1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean onInterceptTouchEvent = super.onInterceptTouchEvent(Is(motionEvent));
                Is(motionEvent);
                return onInterceptTouchEvent;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!Is.this.sWS) {
                return false;
            }
            try {
                return Is.this.feP == 1 ? super.onTouchEvent(Is(motionEvent)) : super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
    }

    /* renamed from: com.bytedance.adsdk.ugeno.rJU.Is$Is  reason: collision with other inner class name */
    public class C0039Is extends com.bytedance.adsdk.ugeno.Da.vDE {
        public C0039Is() {
        }

        public int Is(Object obj) {
            return -2;
        }

        public boolean Is(View view, Object obj) {
            return view == obj;
        }

        public int Is() {
            if (Is.this.Bm) {
                return 1024;
            }
            return Is.this.Is.size();
        }

        public Object Is(ViewGroup viewGroup, int i) {
            View Is2 = Is.this.Is(i, EM.Is(Is.this.Bm, i, Is.this.Is.size()));
            viewGroup.addView(Is2);
            return Is2;
        }

        public void Is(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        public float Is(int i) {
            if (Is.this.PLq <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / Is.this.PLq;
        }
    }

    public class vDE extends Scroller {
        public vDE(Context context, Interpolator interpolator) {
            super(context, interpolator);
        }

        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, Is.this.rJU);
        }

        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, Is.this.rJU);
        }
    }

    public Is(Context context) {
        super(context);
        this.Eq = context;
        this.HO = new FrameLayout(context);
        this.vDE = Is();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.HO.addView(this.vDE, layoutParams);
        addView(this.HO);
    }

    public void PLq(int i) {
        if (this.DaZ != null) {
            int Is2 = EM.Is(this.Bm, i, this.Is.size());
            this.DaZ.Is(this.Bm, Is2, i, Is2 == 0, Is2 == this.Is.size() - 1);
        }
        if (this.eAq) {
            this.iEF.Is(i);
        }
    }

    public Is VH(int i) {
        this.VH = i;
        Is(this.nO, this.bTR, this.Da, i, true);
        return this;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.vZ) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                if (!this.YWK) {
                    eV();
                }
            } else if (action == 0) {
                rJU();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void eAq(int i) {
        if (i == 1 && this.YWK) {
            rJU();
        }
        Eq eq = this.DaZ;
        if (eq != null) {
            eq.Is(this.Bm, i);
        }
    }

    public com.bytedance.adsdk.ugeno.Da.vDE getAdapter() {
        return this.vDE.getAdapter();
    }

    public int getCurrentItem() {
        return this.vDE.getCurrentItem();
    }

    public com.bytedance.adsdk.ugeno.Da.Eq getViewPager() {
        return this.vDE;
    }

    public abstract View nO(int i);

    public void setOnPageChangeListener(Eq eq) {
        this.DaZ = eq;
    }

    public void setTwoItems(boolean z) {
        this.uQ = z;
    }

    public void vZ(int i) {
        Is(this.nO, this.bTR, this.Da, this.VH, true);
        if (this.Xfp == null) {
            this.Xfp = new C0039Is();
            this.vDE.Is((Eq.EM) this);
            this.vDE.setAdapter(this.Xfp);
        }
        if (this.Bm) {
            if (i >= 1024) {
                this.vDE.Is(512, false);
            } else {
                this.vDE.Is(i, true);
            }
        } else if (i >= 0 && i < this.Is.size()) {
            this.vDE.Is(i, true);
        }
    }

    public Is<T> Da(int i) {
        this.Da = i;
        Is(this.nO, this.bTR, i, this.VH, true);
        return this;
    }

    public Is EM(float f) {
        this.iEF.setIndicatorY(f);
        return this;
    }

    public Is Eq(float f) {
        this.iEF.setIndicatorX(f);
        return this;
    }

    public com.bytedance.adsdk.ugeno.Da.Eq Is() {
        return new Eq(getContext());
    }

    public Is bTR(int i) {
        this.bTR = i;
        Is(this.nO, i, this.Da, this.VH, true);
        return this;
    }

    public Is eV(int i) {
        this.iEF.setSelectedColor(i);
        return this;
    }

    public Is rJU(int i) {
        this.iEF.setUnSelectedColor(i);
        return this;
    }

    public Is vDE(float f) {
        this.iEF.setIndicatorHeight((int) f);
        return this;
    }

    public Is EM(int i) {
        this.EM = i;
        eV();
        return this;
    }

    public Is Eq(int i) {
        this.rJU = i;
        if (this.SSI == null) {
            this.SSI = new vDE(this.Eq, hi);
        }
        this.vDE.setScroller(this.SSI);
        return this;
    }

    public Is Is(String str) {
        if (TextUtils.equals(str, "rectangle")) {
            this.iEF = new com.bytedance.adsdk.ugeno.rJU.Is.Eq(this.Eq);
        } else {
            this.iEF = new vDE(this.Eq);
        }
        addView(this.iEF, new FrameLayout.LayoutParams(-2, -2));
        return this;
    }

    public Is eV(float f) {
        this.PLq = f;
        return this;
    }

    public void rJU() {
        removeCallbacks(this.aW);
    }

    public Is vDE() {
        this.iEF.Is();
        return this;
    }

    private boolean bTR() {
        return this.Is.size() <= 2 && this.Bm;
    }

    public Is eV(boolean z) {
        this.YWK = z;
        return this;
    }

    public Is vDE(String str) {
        this.iEF.setIndicatorDirection(str);
        return this;
    }

    public Is EM(boolean z) {
        this.iEF.setLoop(z);
        if (this.Bm != z) {
            int Is2 = EM.Is(z, this.vDE.getCurrentItem(), this.Is.size());
            this.Bm = z;
            C0039Is is = this.Xfp;
            if (is != null) {
                is.Eq();
                this.vDE.setCurrentItem(Is2);
            }
        }
        return this;
    }

    public void eV() {
        removeCallbacks(this.aW);
        postDelayed(this.aW, (long) this.EM);
    }

    public Is vDE(int i) {
        this.eV = i;
        return this;
    }

    public Is vDE(boolean z) {
        this.sWS = z;
        return this;
    }

    public Is Eq(boolean z) {
        this.eAq = z;
        return this;
    }

    public Is Is(float f) {
        this.iEF.setIndicatorWidth((int) f);
        return this;
    }

    public Is Eq(String str) {
        this.nO = str;
        Is(str, this.bTR, this.Da, this.VH, true);
        return this;
    }

    public Is Is(int i) {
        this.feP = i;
        return this;
    }

    public Is Is(boolean z) {
        this.vZ = z;
        eV();
        return this;
    }

    public void Eq() {
        int i;
        Is(this.nO, this.bTR, this.Da, this.VH, true);
        if (this.Xfp == null) {
            this.Xfp = new C0039Is();
            this.vDE.Is((Eq.EM) this);
            this.vDE.setAdapter(this.Xfp);
        }
        int i2 = this.ID;
        if (i2 < 0 || i2 >= this.Is.size()) {
            this.ID = 0;
        }
        if (this.Bm) {
            i = this.ID + 512;
        } else {
            i = this.ID;
        }
        this.vDE.Is(i, true);
        if (!this.Bm) {
            PLq(i);
        }
        if (this.vZ) {
            eV();
        }
    }

    public void Is(String str, int i, int i2, int i3, boolean z) {
        C0039Is is = this.Xfp;
        if (is != null) {
            is.Eq();
        }
        this.vDE.setPageMargin(i);
        if (i2 > 0 || i3 > 0) {
            if (this.feP == 1) {
                this.vDE.setPadding(0, i2 + i, 0, i3 + i);
            } else {
                this.vDE.setPadding(i2 + i, 0, i3 + i, 0);
            }
            this.HO.setClipChildren(false);
            this.vDE.setClipChildren(false);
            this.vDE.setClipToPadding(false);
        }
        if (this.feP == 1) {
            EM em = new EM();
            em.Is(str);
            this.vDE.Is(true, (Eq.eV) em);
            this.vDE.setOverScrollMode(2);
        } else if (TextUtils.equals(str, "linear")) {
            this.vDE.Is(false, (Eq.eV) new com.bytedance.adsdk.ugeno.rJU.vDE.Eq());
        } else if (TextUtils.equals(str, "cube")) {
            this.vDE.Is(false, (Eq.eV) new com.bytedance.adsdk.ugeno.rJU.vDE.Is());
        } else if (TextUtils.equals(str, "fade")) {
            this.vDE.Is(false, (Eq.eV) new com.bytedance.adsdk.ugeno.rJU.vDE.vDE());
        } else {
            this.vDE.Is(false, (Eq.eV) null);
        }
        this.vDE.setOffscreenPageLimit((int) this.PLq);
    }

    public void EM() {
        rJU();
        if (this.Xfp != null) {
            this.vDE.vDE((Eq.EM) this);
            this.vDE.setAdapter((com.bytedance.adsdk.ugeno.Da.vDE) null);
            this.Xfp = null;
            this.vDE.removeAllViews();
            this.Is.clear();
            this.iEF.Eq();
        }
    }

    public View Is(int i, int i2) {
        if (this.Is.size() == 0) {
            return new View(getContext());
        }
        View nO2 = nO(i2);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (nO2 instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (bTR()) {
            nO2.setTag("two_items_tag");
        }
        if (nO2.getParent() instanceof ViewGroup) {
            ((ViewGroup) nO2.getParent()).removeView(nO2);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(nO2, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        if (bTR()) {
            frameLayout.setTag(Integer.valueOf(i));
        }
        return frameLayout;
    }

    public Is<T> Is(T t) {
        if (t != null) {
            this.Is.add(t);
            if (this.eAq) {
                this.iEF.vDE();
            }
        }
        C0039Is is = this.Xfp;
        if (is != null) {
            is.Eq();
            this.iEF.Is(this.ID, this.vDE.getCurrentItem());
        }
        return this;
    }

    public void Is(int i, float f, int i2) {
        Eq eq = this.DaZ;
        if (eq != null) {
            boolean z = this.Bm;
            eq.Is(z, EM.Is(z, i, this.Is.size()), f, i2);
        }
        if (bTR()) {
            Is(i, findViewWithTag(Integer.valueOf(i)));
            if (f > 0.0f) {
                int i3 = i + 1;
                Is(i3, findViewWithTag(Integer.valueOf(i3)));
            }
        }
    }

    private void Is(int i, View view) {
        View findViewWithTag;
        T t;
        if ((view instanceof ViewGroup) && (findViewWithTag = view.findViewWithTag("two_items_tag")) == null && (t = this.Is.get(EM.Is(true, i, this.Is.size()))) != null) {
            if (t instanceof com.bytedance.adsdk.ugeno.vDE.Eq) {
                findViewWithTag = ((com.bytedance.adsdk.ugeno.vDE.Eq) t).PLq();
            } else if (t instanceof View) {
                findViewWithTag = (View) t;
            }
            if (findViewWithTag != null) {
                if (findViewWithTag.getParent() instanceof ViewGroup) {
                    ((ViewGroup) findViewWithTag.getParent()).removeView(findViewWithTag);
                }
                ((ViewGroup) view).addView(findViewWithTag);
            }
        }
    }
}
