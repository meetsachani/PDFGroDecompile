package oOOO0O0O.oO0OOo0o;

import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO0OO0oo.C7771BsUTWEAMAI;
import oOOO0O0O.oO0OO0oo.C7772DxDJysLV5r;
import oOOO0O0O.oO0OO0oo.C7774R7N8DF4OVS;
import oOOO0O0O.oO0OO0oo.C7776cWbN6pumKk;
import oOOO0O0O.oO0OOooO.C7892Wja3o2vx62;
import oOOO0O0O.oO0Oo0oo.C7938cWbN6pumKk;
import oOOO0O0O.ooOOOOoo.C9952Wja3o2vx62;
import oOOO0O0O.ooOOOOoo.C9953eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0OOo0o.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C7877Wja3o2vx62 extends RelativeLayout implements C7774R7N8DF4OVS {
    public C7892Wja3o2vx62 o0000OO;
    public final View o0000OO0;
    public final C7774R7N8DF4OVS o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7877Wja3o2vx62(View view) {
        super(view.getContext(), (AttributeSet) null, 0);
        C7774R7N8DF4OVS r7n8df4ovs = view instanceof C7774R7N8DF4OVS ? (C7774R7N8DF4OVS) view : null;
        this.o0000OO0 = view;
        this.o0000OOO = r7n8df4ovs;
        boolean z = this instanceof C9952Wja3o2vx62;
        C7892Wja3o2vx62 wja3o2vx62 = C7892Wja3o2vx62.cWbN6pumKk;
        if (z && (r7n8df4ovs instanceof C7771BsUTWEAMAI)) {
            C7877Wja3o2vx62 wja3o2vx622 = (C7877Wja3o2vx62) r7n8df4ovs;
            if (wja3o2vx622.getSpinnerStyle() == wja3o2vx62) {
                wja3o2vx622.getView().setScaleY(-1.0f);
                return;
            }
        }
        if ((this instanceof C9953eyd3OXAZgV) && (r7n8df4ovs instanceof C7772DxDJysLV5r)) {
            C7877Wja3o2vx62 wja3o2vx623 = (C7877Wja3o2vx62) r7n8df4ovs;
            if (wja3o2vx623.getSpinnerStyle() == wja3o2vx62) {
                wja3o2vx623.getView().setScaleY(-1.0f);
            }
        }
    }

    public int BsUTWEAMAI(C7776cWbN6pumKk cwbn6pumkk, boolean z) {
        C7774R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
        if (r7n8df4ovs == null || r7n8df4ovs == this) {
            return 0;
        }
        return r7n8df4ovs.BsUTWEAMAI(cwbn6pumkk, z);
    }

    public boolean DxDJysLV5r() {
        C7774R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
        return (r7n8df4ovs == null || r7n8df4ovs == this || !r7n8df4ovs.DxDJysLV5r()) ? false : true;
    }

    public void HISPj7KHQ7(C7776cWbN6pumKk cwbn6pumkk, int i, int i2) {
        C7774R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
        if (r7n8df4ovs != null && r7n8df4ovs != this) {
            r7n8df4ovs.HISPj7KHQ7(cwbn6pumkk, i, i2);
        }
    }

    public final boolean OyIbF7L6XB(boolean z) {
        C7774R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
        return (r7n8df4ovs instanceof C7772DxDJysLV5r) && ((C7877Wja3o2vx62) ((C7772DxDJysLV5r) r7n8df4ovs)).OyIbF7L6XB(z);
    }

    public void R7N8DF4OVS(C3471R7N8DF4OVS r7n8df4ovs, int i, int i2) {
        C7774R7N8DF4OVS r7n8df4ovs2 = this.o0000OOO;
        if (r7n8df4ovs2 == null || r7n8df4ovs2 == this) {
            View view = this.o0000OO0;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof C7938cWbN6pumKk) {
                    r7n8df4ovs.OooOOOo(this, ((C7938cWbN6pumKk) layoutParams).HISPj7KHQ7);
                    return;
                }
                return;
            }
            return;
        }
        r7n8df4ovs2.R7N8DF4OVS(r7n8df4ovs, i, i2);
    }

    public void SJowARcXwM(C7776cWbN6pumKk cwbn6pumkk, RefreshState refreshState, RefreshState refreshState2) {
        C7774R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
        if (r7n8df4ovs != null && r7n8df4ovs != this) {
            if ((this instanceof C9952Wja3o2vx62) && (r7n8df4ovs instanceof C7771BsUTWEAMAI)) {
                if (refreshState.isFooter) {
                    refreshState = refreshState.toHeader();
                }
                if (refreshState2.isFooter) {
                    refreshState2 = refreshState2.toHeader();
                }
            } else if ((this instanceof C9953eyd3OXAZgV) && (r7n8df4ovs instanceof C7772DxDJysLV5r)) {
                if (refreshState.isHeader) {
                    refreshState = refreshState.toFooter();
                }
                if (refreshState2.isHeader) {
                    refreshState2 = refreshState2.toFooter();
                }
            }
            if (r7n8df4ovs != null) {
                r7n8df4ovs.SJowARcXwM(cwbn6pumkk, refreshState, refreshState2);
            }
        }
    }

    public void Wja3o2vx62(C7776cWbN6pumKk cwbn6pumkk, int i, int i2) {
        C7774R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
        if (r7n8df4ovs != null && r7n8df4ovs != this) {
            r7n8df4ovs.Wja3o2vx62(cwbn6pumkk, i, i2);
        }
    }

    public void cWbN6pumKk(boolean z, float f, int i, int i2, int i3) {
        C7774R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
        if (r7n8df4ovs != null && r7n8df4ovs != this) {
            r7n8df4ovs.cWbN6pumKk(z, f, i, i2, i3);
        }
    }

    public final boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (obj instanceof C7774R7N8DF4OVS) {
            return getView() == ((C7877Wja3o2vx62) ((C7774R7N8DF4OVS) obj)).getView();
        }
        return false;
    }

    public void eyd3OXAZgV(float f, int i, int i2) {
        C7774R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
        if (r7n8df4ovs != null && r7n8df4ovs != this) {
            r7n8df4ovs.eyd3OXAZgV(f, i, i2);
        }
    }

    @NonNull
    public C7892Wja3o2vx62 getSpinnerStyle() {
        int i;
        C7892Wja3o2vx62 wja3o2vx62 = this.o0000OO;
        if (wja3o2vx62 != null) {
            return wja3o2vx62;
        }
        C7774R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
        if (r7n8df4ovs != null && r7n8df4ovs != this) {
            return ((C7877Wja3o2vx62) r7n8df4ovs).getSpinnerStyle();
        }
        View view = this.o0000OO0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof C7938cWbN6pumKk) {
                C7892Wja3o2vx62 wja3o2vx622 = ((C7938cWbN6pumKk) layoutParams).Wja3o2vx62;
                this.o0000OO = wja3o2vx622;
                if (wja3o2vx622 != null) {
                    return wja3o2vx622;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                C7892Wja3o2vx62[] wja3o2vx62Arr = C7892Wja3o2vx62.SJowARcXwM;
                for (int i2 = 0; i2 < 5; i2++) {
                    C7892Wja3o2vx62 wja3o2vx623 = wja3o2vx62Arr[i2];
                    if (wja3o2vx623.eyd3OXAZgV) {
                        this.o0000OO = wja3o2vx623;
                        return wja3o2vx623;
                    }
                }
            }
        }
        C7892Wja3o2vx62 wja3o2vx624 = C7892Wja3o2vx62.DxDJysLV5r;
        this.o0000OO = wja3o2vx624;
        return wja3o2vx624;
    }

    @NonNull
    public View getView() {
        View view = this.o0000OO0;
        return view == null ? this : view;
    }

    public void setPrimaryColors(int... iArr) {
        C7774R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
        if (r7n8df4ovs != null && r7n8df4ovs != this) {
            r7n8df4ovs.setPrimaryColors(iArr);
        }
    }
}
