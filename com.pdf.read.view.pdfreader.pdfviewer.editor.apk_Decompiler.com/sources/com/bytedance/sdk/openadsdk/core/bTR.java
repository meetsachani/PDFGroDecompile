package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.component.utils.vZ;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class bTR extends View implements zN.Is {
    private final Runnable Bm = new Runnable() {
        public void run() {
            if (bTR.this.Eq != null) {
                bTR.this.Eq.Is(bTR.this.EM);
            }
        }
    };
    private int Da;
    /* access modifiers changed from: private */
    public View EM;
    /* access modifiers changed from: private */
    public Is Eq;
    private boolean Is;
    /* access modifiers changed from: private */
    public ViewTreeObserver.OnGlobalLayoutListener PLq;
    private final Handler VH = new zN(Bm.vDE().getLooper(), this);
    private boolean bTR;
    private boolean eAq;
    private List<View> eV;
    private final AtomicBoolean nO = new AtomicBoolean(true);
    @Nullable
    private List<View> rJU;
    private boolean vDE;
    /* access modifiers changed from: private */
    public boolean vZ = false;

    public interface Is {
        void Is();

        void Is(View view);

        void Is(boolean z);

        void vDE();
    }

    public bTR(Context context, View view, boolean z) {
        super(uQ.Is());
        this.eAq = z;
        this.EM = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.PLq = new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                if (!bTR.this.vZ) {
                    bTR.this.eV();
                    bTR.this.EM();
                }
            }
        };
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.bTR = false;
        vDE();
        if (this.PLq != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.PLq);
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        eV();
        this.bTR = true;
        Eq();
        Is(false);
    }

    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        vDE();
    }

    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        Eq();
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        Is is = this.Eq;
        if (is != null) {
            is.Is(z);
        }
    }

    public void setAdType(int i) {
        this.Da = i;
    }

    public void setCallback(Is is) {
        this.Eq = is;
    }

    public void setNeedCheckingShow(boolean z) {
        this.vDE = z;
        if (!z && this.Is) {
            eV();
        } else if (z && !this.Is) {
            EM();
        }
    }

    public void setRefClickViews(List<View> list) {
        this.eV = list;
    }

    public void setRefCreativeViews(@Nullable List<View> list) {
        this.rJU = list;
    }

    /* access modifiers changed from: private */
    public void EM() {
        if (this.vDE && !this.Is) {
            this.Is = true;
            this.VH.sendEmptyMessage(1);
        }
    }

    private void Eq() {
        Is is;
        if (!this.nO.getAndSet(true) && (is = this.Eq) != null) {
            is.vDE();
        }
    }

    /* access modifiers changed from: private */
    public void eV() {
        if (this.Is) {
            this.VH.removeCallbacksAndMessages((Object) null);
            this.Is = false;
        }
    }

    private boolean rJU() {
        View view = this.EM;
        if (view instanceof ySz) {
            return ((ySz) view).iEF();
        }
        return true;
    }

    private void vDE() {
        Is is;
        if (this.nO.getAndSet(false) && (is = this.Eq) != null) {
            is.Is();
        }
    }

    public void Is() {
        Is(this.eV, (Eq) null);
        Is(this.rJU, (Eq) null);
    }

    public void Is(List<View> list, Eq eq) {
        if (vZ.vDE(list)) {
            for (View next : list) {
                if (next != null) {
                    next.setOnClickListener(eq);
                    next.setOnTouchListener(eq);
                }
            }
        }
    }

    public void Is(Message message) {
        if (message.what == 1 && this.Is) {
            if (!rJU() || !by.Is(this.EM, 20, this.Da, this.eAq)) {
                this.VH.sendEmptyMessageDelayed(1, 1000);
                return;
            }
            eV();
            this.vZ = true;
            Bm.Eq().post(this.Bm);
            Is(true);
        }
    }

    private void Is(final boolean z) {
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        VH.vDE().post(new Runnable() {
            public void run() {
                ViewTreeObserver viewTreeObserver;
                if (!(bTR.this.PLq == null || (viewTreeObserver = viewTreeObserver) == null)) {
                    try {
                        viewTreeObserver.removeOnGlobalLayoutListener(bTR.this.PLq);
                    } catch (Exception unused) {
                    }
                }
                if (z) {
                    ViewTreeObserver.OnGlobalLayoutListener unused2 = bTR.this.PLq = null;
                }
            }
        });
    }
}
