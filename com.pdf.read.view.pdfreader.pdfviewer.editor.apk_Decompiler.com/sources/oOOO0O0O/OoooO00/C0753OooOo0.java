package oOOO0O0O.OoooO00;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooOooo.C0522OooOo0O;
import oOOO0O0O.OoooO0.C0718Oooooo;
import oOOO0O0O.OoooO0.C0738o00oO0o;
import oOOO0O0O.OoooO0.o0OOO0o;

/* renamed from: oOOO0O0O.OoooO00.OooOo0  reason: case insensitive filesystem */
public final class C0753OooOo0 extends C0748OooOO0o implements PopupWindow.OnDismissListener, View.OnKeyListener {
    private static final int ITEM_LAYOUT = 2131558419;
    private final OooO00o mAdapter;
    private View mAnchorView;
    private final View.OnAttachStateChangeListener mAttachStateChangeListener = new DxDJysLV5r(this, 1);
    private int mContentWidth;
    private final Context mContext;
    private int mDropDownGravity = 0;
    private boolean mHasContentWidth;
    private final C0744OooO0Oo mMenu;
    private PopupWindow.OnDismissListener mOnDismissListener;
    private final boolean mOverflowOnly;
    private final int mPopupMaxWidth;
    private final int mPopupStyleAttr;
    private final int mPopupStyleRes;
    private OooOOOO mPresenterCallback;
    private boolean mShowTitle;
    private boolean mWasDismissed;
    public final C0522OooOo0O o0000OO = new C0522OooOo0O(this, 4);
    public final o0OOO0o o0000OO0;
    public View o0000OOO;
    public ViewTreeObserver o0000OOo;

    /* JADX WARNING: type inference failed for: r7v1, types: [oOOO0O0O.OoooO0.o00oO0o, oOOO0O0O.OoooO0.o0OOO0o] */
    public C0753OooOo0(int i, int i2, Context context, View view, C0744OooO0Oo oooO0Oo, boolean z) {
        this.mContext = context;
        this.mMenu = oooO0Oo;
        this.mOverflowOnly = z;
        this.mAdapter = new OooO00o(oooO0Oo, LayoutInflater.from(context), z, ITEM_LAYOUT);
        this.mPopupStyleAttr = i;
        this.mPopupStyleRes = i2;
        Resources resources = context.getResources();
        this.mPopupMaxWidth = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.mAnchorView = view;
        this.o0000OO0 = new C0738o00oO0o(context, (AttributeSet) null, i, i2);
        oooO0Oo.eyd3OXAZgV(this, context);
    }

    public final C0718Oooooo BsUTWEAMAI() {
        return this.o0000OO0.o0000OO0;
    }

    public final boolean DxDJysLV5r() {
        return false;
    }

    public final boolean HISPj7KHQ7() {
        return !this.mWasDismissed && this.o0000OO0.o0000Oo0.isShowing();
    }

    public final void OooO(boolean z) {
        this.mAdapter.eyd3OXAZgV(z);
    }

    public final boolean OooO0O0(C0754OooOo0O oooOo0O) {
        boolean z;
        if (oooOo0O.hasVisibleItems()) {
            OooOOO oooOOO = new OooOOO(this.mPopupStyleAttr, this.mPopupStyleRes, this.mContext, this.o0000OOO, oooOo0O, this.mOverflowOnly);
            oooOOO.OyIbF7L6XB(this.mPresenterCallback);
            int size = oooOo0O.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = oooOo0O.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            oooOOO.R7N8DF4OVS(z);
            oooOOO.SJowARcXwM(this.mOnDismissListener);
            this.mOnDismissListener = null;
            this.mMenu.BsUTWEAMAI(false);
            o0OOO0o o0ooo0o = this.o0000OO0;
            int Wja3o2vx62 = o0ooo0o.Wja3o2vx62();
            int OooO0OO = o0ooo0o.OooO0OO();
            if ((Gravity.getAbsoluteGravity(this.mDropDownGravity, this.mAnchorView.getLayoutDirection()) & 7) == 5) {
                Wja3o2vx62 += this.mAnchorView.getWidth();
            }
            if (oooOOO.OooO0OO(Wja3o2vx62, OooO0OO)) {
                OooOOOO oooOOOO = this.mPresenterCallback;
                if (oooOOOO != null) {
                    oooOOOO.BsUTWEAMAI(oooOo0O);
                }
                return true;
            }
        }
        return false;
    }

    public final void OooO0Oo(C0744OooO0Oo oooO0Oo) {
    }

    public final void OooO0oO(View view) {
        this.mAnchorView = view;
    }

    public final void OooOO0(int i) {
        this.mDropDownGravity = i;
    }

    public final void OooOO0O(int i) {
        this.o0000OO0.eyd3OXAZgV(i);
    }

    public final void OooOO0o(PopupWindow.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public final void OooOOO(int i) {
        this.o0000OO0.SJowARcXwM(i);
    }

    public final void OooOOO0(boolean z) {
        this.mShowTitle = z;
    }

    public final Parcelable OyIbF7L6XB() {
        return null;
    }

    public final void R7N8DF4OVS(OooOOOO oooOOOO) {
        this.mPresenterCallback = oooOOOO;
    }

    public final void SJowARcXwM(Parcelable parcelable) {
    }

    public final void Wja3o2vx62() {
        this.mHasContentWidth = false;
        OooO00o oooO00o = this.mAdapter;
        if (oooO00o != null) {
            oooO00o.notifyDataSetChanged();
        }
    }

    public final void dismiss() {
        if (HISPj7KHQ7()) {
            this.o0000OO0.dismiss();
        }
    }

    public final void eyd3OXAZgV(C0744OooO0Oo oooO0Oo, boolean z) {
        if (oooO0Oo == this.mMenu) {
            dismiss();
            OooOOOO oooOOOO = this.mPresenterCallback;
            if (oooOOOO != null) {
                oooOOOO.eyd3OXAZgV(oooO0Oo, z);
            }
        }
    }

    public final void onDismiss() {
        this.mWasDismissed = true;
        this.mMenu.BsUTWEAMAI(true);
        ViewTreeObserver viewTreeObserver = this.o0000OOo;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.o0000OOo = this.o0000OOO.getViewTreeObserver();
            }
            this.o0000OOo.removeGlobalOnLayoutListener(this.o0000OO);
            this.o0000OOo = null;
        }
        this.o0000OOO.removeOnAttachStateChangeListener(this.mAttachStateChangeListener);
        PopupWindow.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    public final void show() {
        View view;
        if (!HISPj7KHQ7()) {
            if (this.mWasDismissed || (view = this.mAnchorView) == null) {
                throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
            }
            this.o0000OOO = view;
            o0OOO0o o0ooo0o = this.o0000OO0;
            o0ooo0o.o0000Oo0.setOnDismissListener(this);
            o0ooo0o.OooOOOo(this);
            o0ooo0o.OooOOOO();
            View view2 = this.o0000OOO;
            boolean z = this.o0000OOo == null;
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.o0000OOo = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.o0000OO);
            }
            view2.addOnAttachStateChangeListener(this.mAttachStateChangeListener);
            o0ooo0o.OooOO0O(view2);
            o0ooo0o.OooOOO0(this.mDropDownGravity);
            if (!this.mHasContentWidth) {
                this.mContentWidth = C0748OooOO0o.OooO0o(this.mAdapter, this.mContext, this.mPopupMaxWidth);
                this.mHasContentWidth = true;
            }
            o0ooo0o.OooOO0o(this.mContentWidth);
            o0ooo0o.o0000Oo0.setInputMethodMode(2);
            o0ooo0o.OooOOO(OooO0o0());
            o0ooo0o.show();
            C0718Oooooo oooooo = o0ooo0o.o0000OO0;
            oooooo.setOnKeyListener(this);
            if (this.mShowTitle && this.mMenu.o0000OO0 != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.mContext).inflate(R.layout.abc_popup_menu_header_item_layout, oooooo, false);
                TextView textView = (TextView) frameLayout.findViewById(16908310);
                if (textView != null) {
                    textView.setText(this.mMenu.o0000OO0);
                }
                frameLayout.setEnabled(false);
                oooooo.addHeaderView(frameLayout, (Object) null, false);
            }
            o0ooo0o.OooO0o0(this.mAdapter);
            o0ooo0o.show();
        }
    }
}
