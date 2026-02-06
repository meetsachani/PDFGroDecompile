package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.customview.view.AbsSavedState;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.OooOoO0.C0463HISPj7KHQ7;
import oOOO0O0O.Oooo.C0574OooO00o;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.OoooO0.C0670OooO0oO;
import oOOO0O0O.OoooO0.C0681OooOOoo;
import oOOO0O0O.OoooO0.C0710OoooOo0;
import oOOO0O0O.OoooO0.C0731o00000oO;
import oOOO0O0O.OoooO0.C0732o00000oo;
import oOOO0O0O.OoooO0.C0734o0000Ooo;
import oOOO0O0O.OoooO0.C0735o0000oO;
import oOOO0O0O.OoooO0.C0736o0000oo;
import oOOO0O0O.OoooO0.o0000;
import oOOO0O0O.OoooO0.o000000;
import oOOO0O0O.OoooO0.o0000O;
import oOOO0O0O.OoooO0.o0000O00;
import oOOO0O0O.OoooO0.o000OO;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.OooO0O0;
import oOOO0O0O.OoooO00.OooO0o;
import oOOO0O0O.OoooO00.OooOOOO;
import oOOO0O0O.o000Oooo.C1519OooOO0o;
import oOOO0O0O.o000Oooo.C1520OooOOOo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

public class Toolbar extends ViewGroup implements C1519OooOO0o {
    private static final String TAG = "Toolbar";
    private OooOOOO mActionMenuPresenterCallback;
    private OnBackInvokedCallback mBackInvokedCallback;
    private boolean mBackInvokedCallbackEnabled;
    private OnBackInvokedDispatcher mBackInvokedDispatcher;
    private CharSequence mCollapseDescription;
    private Drawable mCollapseIcon;
    private boolean mCollapsible;
    private int mContentInsetEndWithActions;
    private int mContentInsetStartWithNavigation;
    private o000000 mContentInsets;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    private o0000O00 mExpandedMenuPresenter;
    private int mGravity;
    private final ArrayList<View> mHiddenViews;
    private ImageView mLogoView;
    private int mMaxButtonHeight;
    private final C0670OooO0oO mMenuViewItemClickListener;
    private ImageButton mNavButtonView;
    private Wja3o2vx62 mOuterActionMenuPresenter;
    private Context mPopupContext;
    private int mPopupTheme;
    private ArrayList<MenuItem> mProvidedMenuItems;
    private final Runnable mShowOverflowMenuRunnable;
    private CharSequence mSubtitleText;
    private int mSubtitleTextAppearance;
    private ColorStateList mSubtitleTextColor;
    private TextView mSubtitleTextView;
    private final int[] mTempMargins;
    private final ArrayList<View> mTempViews;
    private int mTitleMarginBottom;
    private int mTitleMarginEnd;
    private int mTitleMarginStart;
    private int mTitleMarginTop;
    private CharSequence mTitleText;
    private int mTitleTextAppearance;
    private ColorStateList mTitleTextColor;
    private TextView mTitleTextView;
    private o000OO mWrapper;
    public C0681OooOOoo o0000OO;
    public ActionMenuView o0000OO0;
    public View o0000OOO;
    public final int o0000OOo;
    public C0735o0000oO o0000Oo;
    public final oOOO0O0O.o000Oooo.OooOOOO o0000Oo0;
    public OooO0O0 o0000OoO;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public int o0000OO;
        public boolean o0000OOO;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0000OO = parcel.readInt();
            this.o0000OOO = parcel.readInt() != 0;
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0000OO);
            parcel.writeInt(this.o0000OOO ? 1 : 0);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static C0736o0000oo OooO00o(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof C0736o0000oo;
        if (z) {
            C0736o0000oo o0000oo = (C0736o0000oo) layoutParams;
            C0736o0000oo o0000oo2 = new C0736o0000oo(o0000oo);
            o0000oo2.Wja3o2vx62 = 0;
            o0000oo2.Wja3o2vx62 = o0000oo.Wja3o2vx62;
            return o0000oo2;
        } else if (z) {
            C0736o0000oo o0000oo3 = new C0736o0000oo((C0736o0000oo) layoutParams);
            o0000oo3.Wja3o2vx62 = 0;
            return o0000oo3;
        } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            C0736o0000oo o0000oo4 = new C0736o0000oo((ViewGroup.LayoutParams) marginLayoutParams);
            o0000oo4.Wja3o2vx62 = 0;
            o0000oo4.leftMargin = marginLayoutParams.leftMargin;
            o0000oo4.topMargin = marginLayoutParams.topMargin;
            o0000oo4.rightMargin = marginLayoutParams.rightMargin;
            o0000oo4.bottomMargin = marginLayoutParams.bottomMargin;
            return o0000oo4;
        } else {
            C0736o0000oo o0000oo5 = new C0736o0000oo(layoutParams);
            o0000oo5.Wja3o2vx62 = 0;
            return o0000oo5;
        }
    }

    public static int OooO0OO(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int OooO0Oo(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$MarginLayoutParams, oOOO0O0O.OoooO0.o0000oo] */
    public static C0736o0000oo OyIbF7L6XB() {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.Wja3o2vx62 = 0;
        marginLayoutParams.HISPj7KHQ7 = 8388627;
        return marginLayoutParams;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C0574OooO00o(getContext());
    }

    public final void BsUTWEAMAI() {
        if (this.o0000OO == null) {
            C0681OooOOoo oooOOoo = new C0681OooOOoo(getContext(), (AttributeSet) null, R.attr.toolbarNavigationButtonStyle);
            this.o0000OO = oooOOoo;
            oooOOoo.setImageDrawable(this.mCollapseIcon);
            this.o0000OO.setContentDescription(this.mCollapseDescription);
            C0736o0000oo OyIbF7L6XB = OyIbF7L6XB();
            OyIbF7L6XB.HISPj7KHQ7 = (this.o0000OOo & 112) | 8388611;
            OyIbF7L6XB.Wja3o2vx62 = 2;
            this.o0000OO.setLayoutParams(OyIbF7L6XB);
            this.o0000OO.setOnClickListener(new C0463HISPj7KHQ7(this, 4));
        }
    }

    public final void DxDJysLV5r() {
        o0000O00 o0000o00 = this.mExpandedMenuPresenter;
        OooO0o oooO0o = o0000o00 == null ? null : o0000o00.o0000OO;
        if (oooO0o != null) {
            oooO0o.collapseActionView();
        }
    }

    public final void HISPj7KHQ7() {
        for (int size = this.mHiddenViews.size() - 1; size >= 0; size--) {
            addView(this.mHiddenViews.get(size));
        }
        this.mHiddenViews.clear();
    }

    public final boolean OooO() {
        ActionMenuView actionMenuView = this.o0000OO0;
        return actionMenuView != null && actionMenuView.OooO0oo();
    }

    public final int OooO0O0(int i, View view) {
        C0736o0000oo o0000oo = (C0736o0000oo) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = o0000oo.HISPj7KHQ7 & 112;
        if (!(i3 == 16 || i3 == 48 || i3 == 80)) {
            i3 = this.mGravity & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - o0000oo.bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i4 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i5 = o0000oo.topMargin;
        if (i4 < i5) {
            i4 = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - i4) - paddingTop;
            int i7 = o0000oo.bottomMargin;
            if (i6 < i7) {
                i4 = Math.max(0, i4 - (i7 - i6));
            }
        }
        return paddingTop + i4;
    }

    public void OooO0o(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    public final boolean OooO0o0() {
        o0000O00 o0000o00 = this.mExpandedMenuPresenter;
        return (o0000o00 == null || o0000o00.o0000OO == null) ? false : true;
    }

    public final void OooO0oO() {
        Iterator<MenuItem> it2 = this.mProvidedMenuItems.iterator();
        while (it2.hasNext()) {
            getMenu().removeItem(it2.next().getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.o0000Oo0.BsUTWEAMAI(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.mProvidedMenuItems = currentMenuItems2;
    }

    public final boolean OooO0oo(View view) {
        return view.getParent() == this || this.mHiddenViews.contains(view);
    }

    public final int OooOO0(View view, int i, int i2, int[] iArr) {
        C0736o0000oo o0000oo = (C0736o0000oo) view.getLayoutParams();
        int i3 = o0000oo.leftMargin - iArr[0];
        int max = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int OooO0O0 = OooO0O0(i2, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, OooO0O0, max + measuredWidth, view.getMeasuredHeight() + OooO0O0);
        return measuredWidth + o0000oo.rightMargin + max;
    }

    public final int OooOO0O(View view, int i, int i2, int[] iArr) {
        C0736o0000oo o0000oo = (C0736o0000oo) view.getLayoutParams();
        int i3 = o0000oo.rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int OooO0O0 = OooO0O0(i2, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, OooO0O0, max, view.getMeasuredHeight() + OooO0O0);
        return max - (measuredWidth + o0000oo.leftMargin);
    }

    public final int OooOO0o(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + max + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void OooOOO() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (!(((C0736o0000oo) childAt.getLayoutParams()).Wja3o2vx62 == 2 || childAt == this.o0000OO0)) {
                removeViewAt(childCount);
                this.mHiddenViews.add(childAt);
            }
        }
    }

    public final void OooOOO0(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final void OooOOOO(int i, int i2) {
        if (this.mContentInsets == null) {
            this.mContentInsets = new o000000();
        }
        this.mContentInsets.cWbN6pumKk(i, i2);
    }

    public final void OooOOOo(C0744OooO0Oo oooO0Oo, Wja3o2vx62 wja3o2vx62) {
        if (oooO0Oo != null || this.o0000OO0 != null) {
            cWbN6pumKk();
            C0744OooO0Oo OooOO0O = this.o0000OO0.OooOO0O();
            if (OooOO0O != oooO0Oo) {
                if (OooOO0O != null) {
                    OooOO0O.OooOOoo(this.mOuterActionMenuPresenter);
                    OooOO0O.OooOOoo(this.mExpandedMenuPresenter);
                }
                if (this.mExpandedMenuPresenter == null) {
                    this.mExpandedMenuPresenter = new o0000O00(this);
                }
                wja3o2vx62.OooOO0O(true);
                if (oooO0Oo != null) {
                    oooO0Oo.eyd3OXAZgV(wja3o2vx62, this.mPopupContext);
                    oooO0Oo.eyd3OXAZgV(this.mExpandedMenuPresenter, this.mPopupContext);
                } else {
                    wja3o2vx62.OooO0OO(this.mPopupContext, (C0744OooO0Oo) null);
                    this.mExpandedMenuPresenter.OooO0OO(this.mPopupContext, (C0744OooO0Oo) null);
                    wja3o2vx62.Wja3o2vx62();
                    this.mExpandedMenuPresenter.Wja3o2vx62();
                }
                this.o0000OO0.setPopupTheme(this.mPopupTheme);
                this.o0000OO0.setPresenter(wja3o2vx62);
                this.mOuterActionMenuPresenter = wja3o2vx62;
                OooOo0O();
            }
        }
    }

    public final void OooOOo(int i, Context context) {
        this.mSubtitleTextAppearance = i;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public final void OooOOo0(OooOOOO oooOOOO, OooO0O0 oooO0O0) {
        this.mActionMenuPresenterCallback = oooOOOO;
        this.o0000OoO = oooO0O0;
        ActionMenuView actionMenuView = this.o0000OO0;
        if (actionMenuView != null) {
            actionMenuView.OooOO0o(oooOOOO, oooO0O0);
        }
    }

    public final void OooOOoo(int i, Context context) {
        this.mTitleTextAppearance = i;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public final boolean OooOo0() {
        ActionMenuView actionMenuView = this.o0000OO0;
        return actionMenuView != null && actionMenuView.OooOOO0();
    }

    public final boolean OooOo00(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final void OooOo0O() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher HISPj7KHQ7 = o0000.HISPj7KHQ7(this);
            boolean z = OooO0o0() && HISPj7KHQ7 != null && isAttachedToWindow() && this.mBackInvokedCallbackEnabled;
            if (z && this.mBackInvokedDispatcher == null) {
                if (this.mBackInvokedCallback == null) {
                    this.mBackInvokedCallback = o0000.Wja3o2vx62(new C0731o00000oO(this, 0));
                }
                o0000.eyd3OXAZgV(HISPj7KHQ7, this.mBackInvokedCallback);
                this.mBackInvokedDispatcher = HISPj7KHQ7;
            } else if (!z && (onBackInvokedDispatcher = this.mBackInvokedDispatcher) != null) {
                o0000.DxDJysLV5r(onBackInvokedDispatcher, this.mBackInvokedCallback);
                this.mBackInvokedDispatcher = null;
            }
        }
    }

    public final void R7N8DF4OVS() {
        cWbN6pumKk();
        if (this.o0000OO0.OooOO0O() == null) {
            C0744OooO0Oo oooO0Oo = (C0744OooO0Oo) this.o0000OO0.getMenu();
            if (this.mExpandedMenuPresenter == null) {
                this.mExpandedMenuPresenter = new o0000O00(this);
            }
            this.o0000OO0.setExpandedActionViewsExclusive(true);
            oooO0Oo.eyd3OXAZgV(this.mExpandedMenuPresenter, this.mPopupContext);
            OooOo0O();
        }
    }

    public final void SJowARcXwM() {
        if (this.mNavButtonView == null) {
            this.mNavButtonView = new C0681OooOOoo(getContext(), (AttributeSet) null, R.attr.toolbarNavigationButtonStyle);
            C0736o0000oo OyIbF7L6XB = OyIbF7L6XB();
            OyIbF7L6XB.HISPj7KHQ7 = (this.o0000OOo & 112) | 8388611;
            this.mNavButtonView.setLayoutParams(OyIbF7L6XB);
        }
    }

    public final void Wja3o2vx62(int i, List list) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        list.clear();
        if (z) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                C0736o0000oo o0000oo = (C0736o0000oo) childAt.getLayoutParams();
                if (o0000oo.Wja3o2vx62 == 0 && OooOo00(childAt)) {
                    int i3 = o0000oo.HISPj7KHQ7;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (!(absoluteGravity2 == 1 || absoluteGravity2 == 3 || absoluteGravity2 == 5)) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        list.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt2 = getChildAt(i4);
            C0736o0000oo o0000oo2 = (C0736o0000oo) childAt2.getLayoutParams();
            if (o0000oo2.Wja3o2vx62 == 0 && OooOo00(childAt2)) {
                int i5 = o0000oo2.HISPj7KHQ7;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (!(absoluteGravity3 == 1 || absoluteGravity3 == 3 || absoluteGravity3 == 5)) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    list.add(childAt2);
                }
            }
        }
    }

    public final void addMenuProvider(C1520OooOOOo oooOOOo) {
        this.o0000Oo0.Wja3o2vx62(oooOOOo);
    }

    public final void cWbN6pumKk() {
        if (this.o0000OO0 == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), (AttributeSet) null);
            this.o0000OO0 = actionMenuView;
            actionMenuView.setPopupTheme(this.mPopupTheme);
            this.o0000OO0.setOnMenuItemClickListener(this.mMenuViewItemClickListener);
            this.o0000OO0.OooOO0o(this.mActionMenuPresenterCallback, new C0732o00000oo(this));
            C0736o0000oo OyIbF7L6XB = OyIbF7L6XB();
            OyIbF7L6XB.HISPj7KHQ7 = (this.o0000OOo & 112) | 8388613;
            this.o0000OO0.setLayoutParams(OyIbF7L6XB);
            eyd3OXAZgV(this.o0000OO0, false);
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0736o0000oo);
    }

    public final void eyd3OXAZgV(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C0736o0000oo OyIbF7L6XB = layoutParams == null ? OyIbF7L6XB() : !checkLayoutParams(layoutParams) ? OooO00o(layoutParams) : (C0736o0000oo) layoutParams;
        OyIbF7L6XB.Wja3o2vx62 = 1;
        if (!z || this.o0000OOO == null) {
            addView(view, OyIbF7L6XB);
            return;
        }
        view.setLayoutParams(OyIbF7L6XB);
        this.mHiddenViews.add(view);
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return OyIbF7L6XB();
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return OooO00o(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C0681OooOOoo oooOOoo = this.o0000OO;
        if (oooOOoo != null) {
            return oooOOoo.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C0681OooOOoo oooOOoo = this.o0000OO;
        if (oooOOoo != null) {
            return oooOOoo.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        o000000 o000000 = this.mContentInsets;
        if (o000000 != null) {
            return o000000.HISPj7KHQ7();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.mContentInsetEndWithActions;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        o000000 o000000 = this.mContentInsets;
        if (o000000 != null) {
            return o000000.Wja3o2vx62();
        }
        return 0;
    }

    public int getContentInsetRight() {
        o000000 o000000 = this.mContentInsets;
        if (o000000 != null) {
            return o000000.eyd3OXAZgV();
        }
        return 0;
    }

    public int getContentInsetStart() {
        o000000 o000000 = this.mContentInsets;
        if (o000000 != null) {
            return o000000.DxDJysLV5r();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.mContentInsetStartWithNavigation;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.OooOO0O();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getCurrentContentInsetEnd() {
        /*
            r3 = this;
            androidx.appcompat.widget.ActionMenuView r0 = r3.o0000OO0
            if (r0 == 0) goto L_0x0020
            oOOO0O0O.OoooO00.OooO0Oo r0 = r0.OooOO0O()
            if (r0 == 0) goto L_0x0020
            boolean r0 = r0.hasVisibleItems()
            if (r0 == 0) goto L_0x0020
            int r0 = r3.getContentInsetEnd()
            int r1 = r3.mContentInsetEndWithActions
            r2 = 0
            int r1 = java.lang.Math.max(r1, r2)
            int r0 = java.lang.Math.max(r0, r1)
            goto L_0x0024
        L_0x0020:
            int r0 = r3.getContentInsetEnd()
        L_0x0024:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.getCurrentContentInsetEnd():int");
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.mContentInsetStartWithNavigation, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        R7N8DF4OVS();
        return this.o0000OO0.getMenu();
    }

    public View getNavButtonView() {
        return this.mNavButtonView;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public Wja3o2vx62 getOuterActionMenuPresenter() {
        return this.mOuterActionMenuPresenter;
    }

    public Drawable getOverflowIcon() {
        R7N8DF4OVS();
        return this.o0000OO0.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.mPopupContext;
    }

    public int getPopupTheme() {
        return this.mPopupTheme;
    }

    public CharSequence getSubtitle() {
        return this.mSubtitleText;
    }

    public final TextView getSubtitleTextView() {
        return this.mSubtitleTextView;
    }

    public CharSequence getTitle() {
        return this.mTitleText;
    }

    public int getTitleMarginBottom() {
        return this.mTitleMarginBottom;
    }

    public int getTitleMarginEnd() {
        return this.mTitleMarginEnd;
    }

    public int getTitleMarginStart() {
        return this.mTitleMarginStart;
    }

    public int getTitleMarginTop() {
        return this.mTitleMarginTop;
    }

    public final TextView getTitleTextView() {
        return this.mTitleTextView;
    }

    public C0710OoooOo0 getWrapper() {
        if (this.mWrapper == null) {
            this.mWrapper = new o000OO(this, true);
        }
        return this.mWrapper;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        OooOo0O();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.mShowOverflowMenuRunnable);
        OooOo0O();
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.mEatingHover = false;
        }
        if (!this.mEatingHover) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.mEatingHover = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.mEatingHover = false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:103:0x0299 A[LOOP:0: B:102:0x0297->B:103:0x0299, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x02bb A[LOOP:1: B:105:0x02b9->B:106:0x02bb, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x02e1 A[LOOP:2: B:108:0x02df->B:109:0x02e1, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0322  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0332 A[LOOP:3: B:116:0x0330->B:117:0x0332, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01a2  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01b1  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0221  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r18.getLayoutDirection()
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L_0x000c
            r1 = r3
            goto L_0x000d
        L_0x000c:
            r1 = r2
        L_0x000d:
            int r4 = r18.getWidth()
            int r5 = r18.getHeight()
            int r6 = r18.getPaddingLeft()
            int r7 = r18.getPaddingRight()
            int r8 = r18.getPaddingTop()
            int r9 = r18.getPaddingBottom()
            int r10 = r4 - r7
            int[] r11 = r0.mTempMargins
            r11[r3] = r2
            r11[r2] = r2
            int r12 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r12 = r18.getMinimumHeight()
            if (r12 < 0) goto L_0x003c
            int r13 = r23 - r21
            int r12 = java.lang.Math.min(r12, r13)
            goto L_0x003d
        L_0x003c:
            r12 = r2
        L_0x003d:
            android.widget.ImageButton r13 = r0.mNavButtonView
            boolean r13 = r0.OooOo00(r13)
            if (r13 == 0) goto L_0x0058
            if (r1 == 0) goto L_0x0050
            android.widget.ImageButton r13 = r0.mNavButtonView
            int r13 = r0.OooOO0O(r13, r10, r12, r11)
            r14 = r13
            r13 = r6
            goto L_0x005a
        L_0x0050:
            android.widget.ImageButton r13 = r0.mNavButtonView
            int r13 = r0.OooOO0(r13, r6, r12, r11)
        L_0x0056:
            r14 = r10
            goto L_0x005a
        L_0x0058:
            r13 = r6
            goto L_0x0056
        L_0x005a:
            oOOO0O0O.OoooO0.OooOOoo r15 = r0.o0000OO
            boolean r15 = r0.OooOo00(r15)
            if (r15 == 0) goto L_0x0071
            if (r1 == 0) goto L_0x006b
            oOOO0O0O.OoooO0.OooOOoo r15 = r0.o0000OO
            int r14 = r0.OooOO0O(r15, r14, r12, r11)
            goto L_0x0071
        L_0x006b:
            oOOO0O0O.OoooO0.OooOOoo r15 = r0.o0000OO
            int r13 = r0.OooOO0(r15, r13, r12, r11)
        L_0x0071:
            androidx.appcompat.widget.ActionMenuView r15 = r0.o0000OO0
            boolean r15 = r0.OooOo00(r15)
            if (r15 == 0) goto L_0x0088
            if (r1 == 0) goto L_0x0082
            androidx.appcompat.widget.ActionMenuView r15 = r0.o0000OO0
            int r13 = r0.OooOO0(r15, r13, r12, r11)
            goto L_0x0088
        L_0x0082:
            androidx.appcompat.widget.ActionMenuView r15 = r0.o0000OO0
            int r14 = r0.OooOO0O(r15, r14, r12, r11)
        L_0x0088:
            int r15 = r18.getCurrentContentInsetLeft()
            int r16 = r18.getCurrentContentInsetRight()
            int r3 = r15 - r13
            int r3 = java.lang.Math.max(r2, r3)
            r11[r2] = r3
            int r3 = r10 - r14
            int r3 = r16 - r3
            int r3 = java.lang.Math.max(r2, r3)
            r17 = 1
            r11[r17] = r3
            int r3 = java.lang.Math.max(r13, r15)
            int r10 = r10 - r16
            int r10 = java.lang.Math.min(r14, r10)
            android.view.View r13 = r0.o0000OOO
            boolean r13 = r0.OooOo00(r13)
            if (r13 == 0) goto L_0x00c5
            if (r1 == 0) goto L_0x00bf
            android.view.View r13 = r0.o0000OOO
            int r10 = r0.OooOO0O(r13, r10, r12, r11)
            goto L_0x00c5
        L_0x00bf:
            android.view.View r13 = r0.o0000OOO
            int r3 = r0.OooOO0(r13, r3, r12, r11)
        L_0x00c5:
            android.widget.ImageView r13 = r0.mLogoView
            boolean r13 = r0.OooOo00(r13)
            if (r13 == 0) goto L_0x00dc
            if (r1 == 0) goto L_0x00d6
            android.widget.ImageView r13 = r0.mLogoView
            int r10 = r0.OooOO0O(r13, r10, r12, r11)
            goto L_0x00dc
        L_0x00d6:
            android.widget.ImageView r13 = r0.mLogoView
            int r3 = r0.OooOO0(r13, r3, r12, r11)
        L_0x00dc:
            android.widget.TextView r13 = r0.mTitleTextView
            boolean r13 = r0.OooOo00(r13)
            android.widget.TextView r14 = r0.mSubtitleTextView
            boolean r14 = r0.OooOo00(r14)
            if (r13 == 0) goto L_0x0101
            android.widget.TextView r15 = r0.mTitleTextView
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            oOOO0O0O.OoooO0.o0000oo r15 = (oOOO0O0O.OoooO0.C0736o0000oo) r15
            int r2 = r15.topMargin
            r22 = r7
            android.widget.TextView r7 = r0.mTitleTextView
            int r7 = r7.getMeasuredHeight()
            int r7 = r7 + r2
            int r2 = r15.bottomMargin
            int r2 = r2 + r7
            goto L_0x0104
        L_0x0101:
            r22 = r7
            r2 = 0
        L_0x0104:
            if (r14 == 0) goto L_0x011e
            android.widget.TextView r7 = r0.mSubtitleTextView
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            oOOO0O0O.OoooO0.o0000oo r7 = (oOOO0O0O.OoooO0.C0736o0000oo) r7
            int r15 = r7.topMargin
            r16 = r4
            android.widget.TextView r4 = r0.mSubtitleTextView
            int r4 = r4.getMeasuredHeight()
            int r4 = r4 + r15
            int r7 = r7.bottomMargin
            int r4 = r4 + r7
            int r2 = r2 + r4
            goto L_0x0120
        L_0x011e:
            r16 = r4
        L_0x0120:
            if (r13 != 0) goto L_0x012b
            if (r14 == 0) goto L_0x0125
            goto L_0x012b
        L_0x0125:
            r17 = r6
            r21 = r12
            goto L_0x028a
        L_0x012b:
            if (r13 == 0) goto L_0x0130
            android.widget.TextView r4 = r0.mTitleTextView
            goto L_0x0132
        L_0x0130:
            android.widget.TextView r4 = r0.mSubtitleTextView
        L_0x0132:
            if (r14 == 0) goto L_0x0137
            android.widget.TextView r7 = r0.mSubtitleTextView
            goto L_0x0139
        L_0x0137:
            android.widget.TextView r7 = r0.mTitleTextView
        L_0x0139:
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            oOOO0O0O.OoooO0.o0000oo r4 = (oOOO0O0O.OoooO0.C0736o0000oo) r4
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            oOOO0O0O.OoooO0.o0000oo r7 = (oOOO0O0O.OoooO0.C0736o0000oo) r7
            if (r13 == 0) goto L_0x014f
            android.widget.TextView r15 = r0.mTitleTextView
            int r15 = r15.getMeasuredWidth()
            if (r15 > 0) goto L_0x0159
        L_0x014f:
            if (r14 == 0) goto L_0x015d
            android.widget.TextView r15 = r0.mSubtitleTextView
            int r15 = r15.getMeasuredWidth()
            if (r15 <= 0) goto L_0x015d
        L_0x0159:
            r17 = r6
            r15 = 1
            goto L_0x0160
        L_0x015d:
            r17 = r6
            r15 = 0
        L_0x0160:
            int r6 = r0.mGravity
            r6 = r6 & 112(0x70, float:1.57E-43)
            r21 = r12
            r12 = 48
            if (r6 == r12) goto L_0x01a2
            r12 = 80
            if (r6 == r12) goto L_0x0196
            int r6 = r5 - r8
            int r6 = r6 - r9
            int r6 = r6 - r2
            int r6 = r6 / 2
            int r12 = r4.topMargin
            r23 = r3
            int r3 = r0.mTitleMarginTop
            int r12 = r12 + r3
            if (r6 >= r12) goto L_0x017f
            r6 = r12
            goto L_0x0194
        L_0x017f:
            int r5 = r5 - r9
            int r5 = r5 - r2
            int r5 = r5 - r6
            int r5 = r5 - r8
            int r2 = r4.bottomMargin
            int r3 = r0.mTitleMarginBottom
            int r2 = r2 + r3
            if (r5 >= r2) goto L_0x0194
            int r2 = r7.bottomMargin
            int r2 = r2 + r3
            int r2 = r2 - r5
            int r6 = r6 - r2
            r2 = 0
            int r6 = java.lang.Math.max(r2, r6)
        L_0x0194:
            int r8 = r8 + r6
            goto L_0x01af
        L_0x0196:
            r23 = r3
            int r5 = r5 - r9
            int r3 = r7.bottomMargin
            int r5 = r5 - r3
            int r3 = r0.mTitleMarginBottom
            int r5 = r5 - r3
            int r8 = r5 - r2
            goto L_0x01af
        L_0x01a2:
            r23 = r3
            int r2 = r18.getPaddingTop()
            int r3 = r4.topMargin
            int r2 = r2 + r3
            int r3 = r0.mTitleMarginTop
            int r8 = r2 + r3
        L_0x01af:
            if (r1 == 0) goto L_0x0221
            if (r15 == 0) goto L_0x01b7
            int r1 = r0.mTitleMarginStart
        L_0x01b5:
            r2 = 1
            goto L_0x01b9
        L_0x01b7:
            r1 = 0
            goto L_0x01b5
        L_0x01b9:
            r3 = r11[r2]
            int r1 = r1 - r3
            r3 = 0
            int r4 = java.lang.Math.max(r3, r1)
            int r10 = r10 - r4
            int r1 = -r1
            int r1 = java.lang.Math.max(r3, r1)
            r11[r2] = r1
            if (r13 == 0) goto L_0x01ef
            android.widget.TextView r1 = r0.mTitleTextView
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            oOOO0O0O.OoooO0.o0000oo r1 = (oOOO0O0O.OoooO0.C0736o0000oo) r1
            android.widget.TextView r2 = r0.mTitleTextView
            int r2 = r2.getMeasuredWidth()
            int r2 = r10 - r2
            android.widget.TextView r3 = r0.mTitleTextView
            int r3 = r3.getMeasuredHeight()
            int r3 = r3 + r8
            android.widget.TextView r4 = r0.mTitleTextView
            r4.layout(r2, r8, r10, r3)
            int r4 = r0.mTitleMarginEnd
            int r2 = r2 - r4
            int r1 = r1.bottomMargin
            int r8 = r3 + r1
            goto L_0x01f0
        L_0x01ef:
            r2 = r10
        L_0x01f0:
            if (r14 == 0) goto L_0x0216
            android.widget.TextView r1 = r0.mSubtitleTextView
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            oOOO0O0O.OoooO0.o0000oo r1 = (oOOO0O0O.OoooO0.C0736o0000oo) r1
            int r1 = r1.topMargin
            int r8 = r8 + r1
            android.widget.TextView r1 = r0.mSubtitleTextView
            int r1 = r1.getMeasuredWidth()
            int r1 = r10 - r1
            android.widget.TextView r3 = r0.mSubtitleTextView
            int r3 = r3.getMeasuredHeight()
            int r3 = r3 + r8
            android.widget.TextView r4 = r0.mSubtitleTextView
            r4.layout(r1, r8, r10, r3)
            int r1 = r0.mTitleMarginEnd
            int r1 = r10 - r1
            goto L_0x0217
        L_0x0216:
            r1 = r10
        L_0x0217:
            if (r15 == 0) goto L_0x021e
            int r1 = java.lang.Math.min(r2, r1)
            r10 = r1
        L_0x021e:
            r3 = r23
            goto L_0x028a
        L_0x0221:
            if (r15 == 0) goto L_0x0227
            int r1 = r0.mTitleMarginStart
        L_0x0225:
            r2 = 0
            goto L_0x0229
        L_0x0227:
            r1 = 0
            goto L_0x0225
        L_0x0229:
            r3 = r11[r2]
            int r1 = r1 - r3
            int r3 = java.lang.Math.max(r2, r1)
            int r3 = r3 + r23
            int r1 = -r1
            int r1 = java.lang.Math.max(r2, r1)
            r11[r2] = r1
            if (r13 == 0) goto L_0x025e
            android.widget.TextView r1 = r0.mTitleTextView
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            oOOO0O0O.OoooO0.o0000oo r1 = (oOOO0O0O.OoooO0.C0736o0000oo) r1
            android.widget.TextView r2 = r0.mTitleTextView
            int r2 = r2.getMeasuredWidth()
            int r2 = r2 + r3
            android.widget.TextView r4 = r0.mTitleTextView
            int r4 = r4.getMeasuredHeight()
            int r4 = r4 + r8
            android.widget.TextView r5 = r0.mTitleTextView
            r5.layout(r3, r8, r2, r4)
            int r5 = r0.mTitleMarginEnd
            int r2 = r2 + r5
            int r1 = r1.bottomMargin
            int r8 = r4 + r1
            goto L_0x025f
        L_0x025e:
            r2 = r3
        L_0x025f:
            if (r14 == 0) goto L_0x0283
            android.widget.TextView r1 = r0.mSubtitleTextView
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            oOOO0O0O.OoooO0.o0000oo r1 = (oOOO0O0O.OoooO0.C0736o0000oo) r1
            int r1 = r1.topMargin
            int r8 = r8 + r1
            android.widget.TextView r1 = r0.mSubtitleTextView
            int r1 = r1.getMeasuredWidth()
            int r1 = r1 + r3
            android.widget.TextView r4 = r0.mSubtitleTextView
            int r4 = r4.getMeasuredHeight()
            int r4 = r4 + r8
            android.widget.TextView r5 = r0.mSubtitleTextView
            r5.layout(r3, r8, r1, r4)
            int r4 = r0.mTitleMarginEnd
            int r1 = r1 + r4
            goto L_0x0284
        L_0x0283:
            r1 = r3
        L_0x0284:
            if (r15 == 0) goto L_0x028a
            int r3 = java.lang.Math.max(r2, r1)
        L_0x028a:
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            r2 = 3
            r0.Wja3o2vx62(r2, r1)
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            int r1 = r1.size()
            r2 = 0
        L_0x0297:
            if (r2 >= r1) goto L_0x02aa
            java.util.ArrayList<android.view.View> r4 = r0.mTempViews
            java.lang.Object r4 = r4.get(r2)
            android.view.View r4 = (android.view.View) r4
            r12 = r21
            int r3 = r0.OooOO0(r4, r3, r12, r11)
            r4 = 1
            int r2 = r2 + r4
            goto L_0x0297
        L_0x02aa:
            r12 = r21
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            r2 = 5
            r0.Wja3o2vx62(r2, r1)
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            int r1 = r1.size()
            r2 = 0
        L_0x02b9:
            if (r2 >= r1) goto L_0x02ca
            java.util.ArrayList<android.view.View> r4 = r0.mTempViews
            java.lang.Object r4 = r4.get(r2)
            android.view.View r4 = (android.view.View) r4
            int r10 = r0.OooOO0O(r4, r10, r12, r11)
            r4 = 1
            int r2 = r2 + r4
            goto L_0x02b9
        L_0x02ca:
            r4 = 1
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            r0.Wja3o2vx62(r4, r1)
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            r2 = 0
            r5 = r11[r2]
            r2 = r11[r4]
            int r4 = r1.size()
            r6 = r2
            r7 = r5
            r2 = 0
            r5 = 0
        L_0x02df:
            if (r2 >= r4) goto L_0x0312
            java.lang.Object r8 = r1.get(r2)
            android.view.View r8 = (android.view.View) r8
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            oOOO0O0O.OoooO0.o0000oo r9 = (oOOO0O0O.OoooO0.C0736o0000oo) r9
            int r13 = r9.leftMargin
            int r13 = r13 - r7
            int r7 = r9.rightMargin
            int r7 = r7 - r6
            r6 = 0
            int r9 = java.lang.Math.max(r6, r13)
            int r14 = java.lang.Math.max(r6, r7)
            int r13 = -r13
            int r13 = java.lang.Math.max(r6, r13)
            int r7 = -r7
            int r7 = java.lang.Math.max(r6, r7)
            int r8 = r8.getMeasuredWidth()
            int r8 = r8 + r9
            int r8 = r8 + r14
            int r5 = r5 + r8
            r8 = 1
            int r2 = r2 + r8
            r6 = r7
            r7 = r13
            goto L_0x02df
        L_0x0312:
            r6 = 0
            int r4 = r16 - r17
            int r4 = r4 - r22
            int r4 = r4 / 2
            int r4 = r4 + r17
            int r1 = r5 / 2
            int r4 = r4 - r1
            int r5 = r5 + r4
            if (r4 >= r3) goto L_0x0322
            goto L_0x0329
        L_0x0322:
            if (r5 <= r10) goto L_0x0328
            int r5 = r5 - r10
            int r3 = r4 - r5
            goto L_0x0329
        L_0x0328:
            r3 = r4
        L_0x0329:
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            int r1 = r1.size()
            r2 = r6
        L_0x0330:
            if (r2 >= r1) goto L_0x0341
            java.util.ArrayList<android.view.View> r4 = r0.mTempViews
            java.lang.Object r4 = r4.get(r2)
            android.view.View r4 = (android.view.View) r4
            int r3 = r0.OooOO0(r4, r3, r12, r11)
            r4 = 1
            int r2 = r2 + r4
            goto L_0x0330
        L_0x0341:
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    public final void onMeasure(int i, int i2) {
        char c;
        char c2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr = this.mTempMargins;
        int i10 = 0;
        if (getLayoutDirection() == 1) {
            c2 = 1;
            c = 0;
        } else {
            c = 1;
            c2 = 0;
        }
        if (OooOo00(this.mNavButtonView)) {
            OooOOO0(this.mNavButtonView, i, 0, i2, this.mMaxButtonHeight);
            i5 = OooO0OO(this.mNavButtonView) + this.mNavButtonView.getMeasuredWidth();
            i4 = Math.max(0, OooO0Oo(this.mNavButtonView) + this.mNavButtonView.getMeasuredHeight());
            i3 = View.combineMeasuredStates(0, this.mNavButtonView.getMeasuredState());
        } else {
            i5 = 0;
            i4 = 0;
            i3 = 0;
        }
        if (OooOo00(this.o0000OO)) {
            OooOOO0(this.o0000OO, i, 0, i2, this.mMaxButtonHeight);
            i5 = OooO0OO(this.o0000OO) + this.o0000OO.getMeasuredWidth();
            i4 = Math.max(i4, OooO0Oo(this.o0000OO) + this.o0000OO.getMeasuredHeight());
            i3 = View.combineMeasuredStates(i3, this.o0000OO.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i5);
        iArr[c2] = Math.max(0, currentContentInsetStart - i5);
        if (OooOo00(this.o0000OO0)) {
            OooOOO0(this.o0000OO0, i, max, i2, this.mMaxButtonHeight);
            i6 = OooO0OO(this.o0000OO0) + this.o0000OO0.getMeasuredWidth();
            i4 = Math.max(i4, OooO0Oo(this.o0000OO0) + this.o0000OO0.getMeasuredHeight());
            i3 = View.combineMeasuredStates(i3, this.o0000OO0.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i6);
        iArr[c] = Math.max(0, currentContentInsetEnd - i6);
        if (OooOo00(this.o0000OOO)) {
            max2 += OooOO0o(this.o0000OOO, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, OooO0Oo(this.o0000OOO) + this.o0000OOO.getMeasuredHeight());
            i3 = View.combineMeasuredStates(i3, this.o0000OOO.getMeasuredState());
        }
        if (OooOo00(this.mLogoView)) {
            max2 += OooOO0o(this.mLogoView, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, OooO0Oo(this.mLogoView) + this.mLogoView.getMeasuredHeight());
            i3 = View.combineMeasuredStates(i3, this.mLogoView.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (((C0736o0000oo) childAt.getLayoutParams()).Wja3o2vx62 == 0 && OooOo00(childAt)) {
                max2 += OooOO0o(childAt, i, max2, i2, 0, iArr);
                i4 = Math.max(i4, OooO0Oo(childAt) + childAt.getMeasuredHeight());
                i3 = View.combineMeasuredStates(i3, childAt.getMeasuredState());
            }
        }
        int i12 = this.mTitleMarginTop + this.mTitleMarginBottom;
        int i13 = this.mTitleMarginStart + this.mTitleMarginEnd;
        if (OooOo00(this.mTitleTextView)) {
            OooOO0o(this.mTitleTextView, i, max2 + i13, i2, i12, iArr);
            int OooO0OO = OooO0OO(this.mTitleTextView) + this.mTitleTextView.getMeasuredWidth();
            i7 = OooO0Oo(this.mTitleTextView) + this.mTitleTextView.getMeasuredHeight();
            i9 = View.combineMeasuredStates(i3, this.mTitleTextView.getMeasuredState());
            i8 = OooO0OO;
        } else {
            i7 = 0;
            i9 = i3;
            i8 = 0;
        }
        if (OooOo00(this.mSubtitleTextView)) {
            i8 = Math.max(i8, OooOO0o(this.mSubtitleTextView, i, max2 + i13, i2, i7 + i12, iArr));
            i7 += OooO0Oo(this.mSubtitleTextView) + this.mSubtitleTextView.getMeasuredHeight();
            i9 = View.combineMeasuredStates(i9, this.mSubtitleTextView.getMeasuredState());
        } else {
            int i14 = i9;
        }
        int max3 = Math.max(i4, i7);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max3;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + max2 + i8, getSuggestedMinimumWidth()), i, -16777216 & i9);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, i9 << 16);
        if (this.mCollapsible) {
            int childCount2 = getChildCount();
            int i15 = 0;
            while (true) {
                if (i15 >= childCount2) {
                    break;
                }
                View childAt2 = getChildAt(i15);
                if (OooOo00(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                    break;
                }
                i15++;
            }
        }
        i10 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i10);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.HISPj7KHQ7());
        ActionMenuView actionMenuView = this.o0000OO0;
        C0744OooO0Oo OooOO0O = actionMenuView != null ? actionMenuView.OooOO0O() : null;
        int i = savedState.o0000OO;
        if (!(i == 0 || this.mExpandedMenuPresenter == null || OooOO0O == null || (findItem = OooOO0O.findItem(i)) == null)) {
            findItem.expandActionView();
        }
        if (savedState.o0000OOO) {
            removeCallbacks(this.mShowOverflowMenuRunnable);
            post(this.mShowOverflowMenuRunnable);
        }
    }

    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.mContentInsets == null) {
            this.mContentInsets = new o000000();
        }
        o000000 o000000 = this.mContentInsets;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        o000000.R7N8DF4OVS(z);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, androidx.customview.view.AbsSavedState, androidx.appcompat.widget.Toolbar$SavedState] */
    public final Parcelable onSaveInstanceState() {
        OooO0o oooO0o;
        ? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        o0000O00 o0000o00 = this.mExpandedMenuPresenter;
        if (!(o0000o00 == null || (oooO0o = o0000o00.o0000OO) == null)) {
            absSavedState.o0000OO = oooO0o.getItemId();
        }
        absSavedState.o0000OOO = OooO();
        return absSavedState;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mEatingTouch = false;
        }
        if (!this.mEatingTouch) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.mEatingTouch = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.mEatingTouch = false;
        }
        return true;
    }

    public final void removeMenuProvider(C1520OooOOOo oooOOOo) {
        this.o0000Oo0.OyIbF7L6XB(oooOOOo);
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.mBackInvokedCallbackEnabled != z) {
            this.mBackInvokedCallbackEnabled = z;
            OooOo0O();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(Wja3o2vx62.OooOoo0(getContext(), i));
    }

    public void setCollapsible(boolean z) {
        this.mCollapsible = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.mContentInsetEndWithActions) {
            this.mContentInsetEndWithActions = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.mContentInsetStartWithNavigation) {
            this.mContentInsetStartWithNavigation = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(Wja3o2vx62.OooOoo0(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(Wja3o2vx62.OooOoo0(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        SJowARcXwM();
        this.mNavButtonView.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(C0735o0000oO o0000oo) {
        this.o0000Oo = o0000oo;
    }

    public void setOverflowIcon(Drawable drawable) {
        R7N8DF4OVS();
        this.o0000OO0.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.mPopupTheme != i) {
            this.mPopupTheme = i;
            if (i == 0) {
                this.mPopupContext = getContext();
            } else {
                this.mPopupContext = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.mTitleMarginBottom = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.mTitleMarginEnd = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.mTitleMarginStart = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.mTitleMarginTop = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.mGravity = 8388627;
        this.mTempViews = new ArrayList<>();
        this.mHiddenViews = new ArrayList<>();
        this.mTempMargins = new int[2];
        this.o0000Oo0 = new oOOO0O0O.o000Oooo.OooOOOO(new C0731o00000oO(this, 1));
        this.mProvidedMenuItems = new ArrayList<>();
        this.mMenuViewItemClickListener = new C0732o00000oo(this);
        this.mShowOverflowMenuRunnable = new C0404OooO0Oo((Object) this, 9);
        Context context2 = getContext();
        int[] iArr = C0615HISPj7KHQ7.OooOOOO;
        C0734o0000Ooo OooOO0O = C0734o0000Ooo.OooOO0O(context2, attributeSet, iArr, R.attr.toolbarStyle, 0);
        C1550OoooOo0.OooO0Oo(this, context, iArr, attributeSet, OooOO0O.OooO(), R.attr.toolbarStyle);
        this.mTitleTextAppearance = OooOO0O.OooO0o0(28, 0);
        this.mSubtitleTextAppearance = OooOO0O.OooO0o0(19, 0);
        this.mGravity = OooOO0O.OooO0OO(0, this.mGravity);
        this.o0000OOo = OooOO0O.OooO0OO(2, 48);
        int BsUTWEAMAI = OooOO0O.BsUTWEAMAI(22, 0);
        BsUTWEAMAI = OooOO0O.OooOO0(27) ? OooOO0O.BsUTWEAMAI(27, BsUTWEAMAI) : BsUTWEAMAI;
        this.mTitleMarginBottom = BsUTWEAMAI;
        this.mTitleMarginTop = BsUTWEAMAI;
        this.mTitleMarginEnd = BsUTWEAMAI;
        this.mTitleMarginStart = BsUTWEAMAI;
        int BsUTWEAMAI2 = OooOO0O.BsUTWEAMAI(25, -1);
        if (BsUTWEAMAI2 >= 0) {
            this.mTitleMarginStart = BsUTWEAMAI2;
        }
        int BsUTWEAMAI3 = OooOO0O.BsUTWEAMAI(24, -1);
        if (BsUTWEAMAI3 >= 0) {
            this.mTitleMarginEnd = BsUTWEAMAI3;
        }
        int BsUTWEAMAI4 = OooOO0O.BsUTWEAMAI(26, -1);
        if (BsUTWEAMAI4 >= 0) {
            this.mTitleMarginTop = BsUTWEAMAI4;
        }
        int BsUTWEAMAI5 = OooOO0O.BsUTWEAMAI(23, -1);
        if (BsUTWEAMAI5 >= 0) {
            this.mTitleMarginBottom = BsUTWEAMAI5;
        }
        this.mMaxButtonHeight = OooOO0O.R7N8DF4OVS(13, -1);
        int BsUTWEAMAI6 = OooOO0O.BsUTWEAMAI(9, Integer.MIN_VALUE);
        int BsUTWEAMAI7 = OooOO0O.BsUTWEAMAI(5, Integer.MIN_VALUE);
        int R7N8DF4OVS = OooOO0O.R7N8DF4OVS(7, 0);
        int R7N8DF4OVS2 = OooOO0O.R7N8DF4OVS(8, 0);
        if (this.mContentInsets == null) {
            this.mContentInsets = new o000000();
        }
        this.mContentInsets.BsUTWEAMAI(R7N8DF4OVS, R7N8DF4OVS2);
        if (!(BsUTWEAMAI6 == Integer.MIN_VALUE && BsUTWEAMAI7 == Integer.MIN_VALUE)) {
            this.mContentInsets.cWbN6pumKk(BsUTWEAMAI6, BsUTWEAMAI7);
        }
        this.mContentInsetStartWithNavigation = OooOO0O.BsUTWEAMAI(10, Integer.MIN_VALUE);
        this.mContentInsetEndWithActions = OooOO0O.BsUTWEAMAI(6, Integer.MIN_VALUE);
        this.mCollapseIcon = OooOO0O.cWbN6pumKk(4);
        this.mCollapseDescription = OooOO0O.OooO0oO(3);
        CharSequence OooO0oO = OooOO0O.OooO0oO(21);
        if (!TextUtils.isEmpty(OooO0oO)) {
            setTitle(OooO0oO);
        }
        CharSequence OooO0oO2 = OooOO0O.OooO0oO(18);
        if (!TextUtils.isEmpty(OooO0oO2)) {
            setSubtitle(OooO0oO2);
        }
        this.mPopupContext = getContext();
        setPopupTheme(OooOO0O.OooO0o0(17, 0));
        Drawable cWbN6pumKk = OooOO0O.cWbN6pumKk(16);
        if (cWbN6pumKk != null) {
            setNavigationIcon(cWbN6pumKk);
        }
        CharSequence OooO0oO3 = OooOO0O.OooO0oO(15);
        if (!TextUtils.isEmpty(OooO0oO3)) {
            setNavigationContentDescription(OooO0oO3);
        }
        Drawable cWbN6pumKk2 = OooOO0O.cWbN6pumKk(11);
        if (cWbN6pumKk2 != null) {
            setLogo(cWbN6pumKk2);
        }
        CharSequence OooO0oO4 = OooOO0O.OooO0oO(12);
        if (!TextUtils.isEmpty(OooO0oO4)) {
            setLogoDescription(OooO0oO4);
        }
        if (OooOO0O.OooOO0(29)) {
            setTitleTextColor(OooOO0O.eyd3OXAZgV(29));
        }
        if (OooOO0O.OooOO0(20)) {
            setSubtitleTextColor(OooOO0O.eyd3OXAZgV(20));
        }
        if (OooOO0O.OooOO0(14)) {
            OooO0o(OooOO0O.OooO0o0(14, 0));
        }
        OooOO0O.OooOOO0();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, oOOO0O0O.OoooO0.o0000oo] */
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.HISPj7KHQ7 = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0615HISPj7KHQ7.Wja3o2vx62);
        marginLayoutParams.HISPj7KHQ7 = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        marginLayoutParams.Wja3o2vx62 = 0;
        return marginLayoutParams;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            BsUTWEAMAI();
        }
        C0681OooOOoo oooOOoo = this.o0000OO;
        if (oooOOoo != null) {
            oooOOoo.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            BsUTWEAMAI();
            this.o0000OO.setImageDrawable(drawable);
            return;
        }
        C0681OooOOoo oooOOoo = this.o0000OO;
        if (oooOOoo != null) {
            oooOOoo.setImageDrawable(this.mCollapseIcon);
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.mLogoView == null) {
                this.mLogoView = new AppCompatImageView(getContext());
            }
            if (!OooO0oo(this.mLogoView)) {
                eyd3OXAZgV(this.mLogoView, true);
            }
        } else {
            ImageView imageView = this.mLogoView;
            if (imageView != null && OooO0oo(imageView)) {
                removeView(this.mLogoView);
                this.mHiddenViews.remove(this.mLogoView);
            }
        }
        ImageView imageView2 = this.mLogoView;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.mLogoView == null) {
            this.mLogoView = new AppCompatImageView(getContext());
        }
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            SJowARcXwM();
        }
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            o0000O.HISPj7KHQ7(this.mNavButtonView, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            SJowARcXwM();
            if (!OooO0oo(this.mNavButtonView)) {
                eyd3OXAZgV(this.mNavButtonView, true);
            }
        } else {
            ImageButton imageButton = this.mNavButtonView;
            if (imageButton != null && OooO0oo(imageButton)) {
                removeView(this.mNavButtonView);
                this.mHiddenViews.remove(this.mNavButtonView);
            }
        }
        ImageButton imageButton2 = this.mNavButtonView;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.mSubtitleTextView == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context, (AttributeSet) null);
                this.mSubtitleTextView = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.mSubtitleTextView.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.mSubtitleTextAppearance;
                if (i != 0) {
                    this.mSubtitleTextView.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.mSubtitleTextColor;
                if (colorStateList != null) {
                    this.mSubtitleTextView.setTextColor(colorStateList);
                }
            }
            if (!OooO0oo(this.mSubtitleTextView)) {
                eyd3OXAZgV(this.mSubtitleTextView, true);
            }
        } else {
            TextView textView = this.mSubtitleTextView;
            if (textView != null && OooO0oo(textView)) {
                removeView(this.mSubtitleTextView);
                this.mHiddenViews.remove(this.mSubtitleTextView);
            }
        }
        TextView textView2 = this.mSubtitleTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.mSubtitleText = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.mSubtitleTextColor = colorStateList;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.mTitleTextView == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context, (AttributeSet) null);
                this.mTitleTextView = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.mTitleTextView.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.mTitleTextAppearance;
                if (i != 0) {
                    this.mTitleTextView.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.mTitleTextColor;
                if (colorStateList != null) {
                    this.mTitleTextView.setTextColor(colorStateList);
                }
            }
            if (!OooO0oo(this.mTitleTextView)) {
                eyd3OXAZgV(this.mTitleTextView, true);
            }
        } else {
            TextView textView = this.mTitleTextView;
            if (textView != null && OooO0oo(textView)) {
                removeView(this.mTitleTextView);
                this.mHiddenViews.remove(this.mTitleTextView);
            }
        }
        TextView textView2 = this.mTitleTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.mTitleText = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.mTitleTextColor = colorStateList;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }
}
