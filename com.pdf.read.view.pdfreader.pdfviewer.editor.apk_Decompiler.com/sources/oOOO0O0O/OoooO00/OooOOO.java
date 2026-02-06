package oOOO0O0O.OoooO00;

import android.content.Context;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;
import android.widget.PopupWindow;

public class OooOOO {
    private static final int TOUCH_EPICENTER_SIZE_DP = 48;
    private View mAnchorView;
    private final Context mContext;
    private int mDropDownGravity = 8388611;
    private boolean mForceShowIcon;
    private final PopupWindow.OnDismissListener mInternalOnDismissListener = new OooOOO0(this);
    private final C0744OooO0Oo mMenu;
    private PopupWindow.OnDismissListener mOnDismissListener;
    private final boolean mOverflowOnly;
    private C0748OooOO0o mPopup;
    private final int mPopupStyleAttr;
    private final int mPopupStyleRes;
    private OooOOOO mPresenterCallback;

    public OooOOO(int i, int i2, Context context, View view, C0744OooO0Oo oooO0Oo, boolean z) {
        this.mContext = context;
        this.mMenu = oooO0Oo;
        this.mAnchorView = view;
        this.mOverflowOnly = z;
        this.mPopupStyleAttr = i;
        this.mPopupStyleRes = i2;
    }

    public final void BsUTWEAMAI(View view) {
        this.mAnchorView = view;
    }

    public void DxDJysLV5r() {
        this.mPopup = null;
        PopupWindow.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void HISPj7KHQ7() {
        if (eyd3OXAZgV()) {
            this.mPopup.dismiss();
        }
    }

    public final void OooO00o(int i, int i2, boolean z, boolean z2) {
        C0748OooOO0o Wja3o2vx62 = Wja3o2vx62();
        Wja3o2vx62.OooOOO0(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.mDropDownGravity, this.mAnchorView.getLayoutDirection()) & 7) == 5) {
                i -= this.mAnchorView.getWidth();
            }
            Wja3o2vx62.OooOO0O(i);
            Wja3o2vx62.OooOOO(i2);
            int i3 = (int) ((this.mContext.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            Wja3o2vx62.OooO0oo(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        Wja3o2vx62.show();
    }

    public final boolean OooO0O0() {
        if (eyd3OXAZgV()) {
            return true;
        }
        if (this.mAnchorView == null) {
            return false;
        }
        OooO00o(0, 0, false, false);
        return true;
    }

    public final boolean OooO0OO(int i, int i2) {
        if (eyd3OXAZgV()) {
            return true;
        }
        if (this.mAnchorView == null) {
            return false;
        }
        OooO00o(i, i2, true, true);
        return true;
    }

    public final void OyIbF7L6XB(OooOOOO oooOOOO) {
        this.mPresenterCallback = oooOOOO;
        C0748OooOO0o oooOO0o = this.mPopup;
        if (oooOO0o != null) {
            oooOO0o.R7N8DF4OVS(oooOOOO);
        }
    }

    public final void R7N8DF4OVS(boolean z) {
        this.mForceShowIcon = z;
        C0748OooOO0o oooOO0o = this.mPopup;
        if (oooOO0o != null) {
            oooOO0o.OooO(z);
        }
    }

    public final void SJowARcXwM(PopupWindow.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [oOOO0O0O.OoooO00.OooOO0o, oOOO0O0O.OoooO00.OooOOOo] */
    /* JADX WARNING: type inference failed for: r8v1, types: [oOOO0O0O.OoooO00.OooOo0] */
    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.OoooO00.cWbN6pumKk] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.OoooO00.C0748OooOO0o Wja3o2vx62() {
        /*
            r15 = this;
            oOOO0O0O.OoooO00.OooOO0o r0 = r15.mPopup
            if (r0 != 0) goto L_0x0074
            android.content.Context r0 = r15.mContext
            java.lang.String r1 = "window"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r0 = r0.getDefaultDisplay()
            android.graphics.Point r1 = new android.graphics.Point
            r1.<init>()
            r0.getRealSize(r1)
            int r0 = r1.x
            int r1 = r1.y
            int r0 = java.lang.Math.min(r0, r1)
            android.content.Context r1 = r15.mContext
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165966(0x7f07030e, float:1.7946164E38)
            int r1 = r1.getDimensionPixelSize(r2)
            if (r0 < r1) goto L_0x0042
            oOOO0O0O.OoooO00.cWbN6pumKk r0 = new oOOO0O0O.OoooO00.cWbN6pumKk
            android.content.Context r3 = r15.mContext
            android.view.View r4 = r15.mAnchorView
            int r5 = r15.mPopupStyleAttr
            int r6 = r15.mPopupStyleRes
            boolean r7 = r15.mOverflowOnly
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            goto L_0x0054
        L_0x0042:
            oOOO0O0O.OoooO00.OooOo0 r0 = new oOOO0O0O.OoooO00.OooOo0
            android.content.Context r11 = r15.mContext
            oOOO0O0O.OoooO00.OooO0Oo r13 = r15.mMenu
            android.view.View r12 = r15.mAnchorView
            int r9 = r15.mPopupStyleAttr
            int r10 = r15.mPopupStyleRes
            boolean r14 = r15.mOverflowOnly
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14)
        L_0x0054:
            oOOO0O0O.OoooO00.OooO0Oo r1 = r15.mMenu
            r0.OooO0Oo(r1)
            android.widget.PopupWindow$OnDismissListener r1 = r15.mInternalOnDismissListener
            r0.OooOO0o(r1)
            android.view.View r1 = r15.mAnchorView
            r0.OooO0oO(r1)
            oOOO0O0O.OoooO00.OooOOOO r1 = r15.mPresenterCallback
            r0.R7N8DF4OVS(r1)
            boolean r1 = r15.mForceShowIcon
            r0.OooO(r1)
            int r1 = r15.mDropDownGravity
            r0.OooOO0(r1)
            r15.mPopup = r0
        L_0x0074:
            oOOO0O0O.OoooO00.OooOO0o r0 = r15.mPopup
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO00.OooOOO.Wja3o2vx62():oOOO0O0O.OoooO00.OooOO0o");
    }

    public final void cWbN6pumKk() {
        this.mDropDownGravity = 8388613;
    }

    public final boolean eyd3OXAZgV() {
        C0748OooOO0o oooOO0o = this.mPopup;
        return oooOO0o != null && oooOO0o.HISPj7KHQ7();
    }
}
