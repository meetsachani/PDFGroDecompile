package oOOO0O0O.OooOoO0;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.artifex.sonui.editor.SOEditText;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOoO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C0461BsUTWEAMAI {
    public final C0477eyd3OXAZgV BsUTWEAMAI;
    public final OooOOO0 DxDJysLV5r;
    public Message HISPj7KHQ7;
    public final int R7N8DF4OVS;
    public Message Wja3o2vx62;
    public final int cWbN6pumKk;
    public Message eyd3OXAZgV;
    private int mAlertDialogLayout;
    private final View.OnClickListener mButtonHandler = new C0463HISPj7KHQ7(this, 0);
    private final int mButtonIconDimen;
    private Drawable mButtonNegativeIcon;
    private CharSequence mButtonNegativeText;
    private Drawable mButtonNeutralIcon;
    private CharSequence mButtonNeutralText;
    private int mButtonPanelLayoutHint = 0;
    private int mButtonPanelSideLayout;
    private Drawable mButtonPositiveIcon;
    private CharSequence mButtonPositiveText;
    private final Context mContext;
    private View mCustomTitleView;
    private Drawable mIcon;
    private int mIconId = 0;
    private ImageView mIconView;
    private CharSequence mMessage;
    private TextView mMessageView;
    private boolean mShowTitle;
    private CharSequence mTitle;
    private TextView mTitleView;
    private View mView;
    private int mViewLayoutResId;
    private int mViewSpacingBottom;
    private int mViewSpacingLeft;
    private int mViewSpacingRight;
    private boolean mViewSpacingSpecified = false;
    private int mViewSpacingTop;
    private final Window mWindow;

    public C0461BsUTWEAMAI(Context context, OooOOO0 oooOOO0, Window window) {
        this.mContext = context;
        this.DxDJysLV5r = oooOOO0;
        this.mWindow = window;
        this.BsUTWEAMAI = new C0477eyd3OXAZgV(oooOOO0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, R.styleable.AlertDialog, R.attr.alertDialogStyle, 0);
        this.mAlertDialogLayout = obtainStyledAttributes.getResourceId(R.styleable.AlertDialog_android_layout, 0);
        this.mButtonPanelSideLayout = obtainStyledAttributes.getResourceId(R.styleable.AlertDialog_buttonPanelSideLayout, 0);
        this.cWbN6pumKk = obtainStyledAttributes.getResourceId(R.styleable.AlertDialog_listLayout, 0);
        obtainStyledAttributes.getResourceId(R.styleable.AlertDialog_multiChoiceItemLayout, 0);
        obtainStyledAttributes.getResourceId(R.styleable.AlertDialog_singleChoiceItemLayout, 0);
        this.R7N8DF4OVS = obtainStyledAttributes.getResourceId(R.styleable.AlertDialog_listItemLayout, 0);
        this.mShowTitle = obtainStyledAttributes.getBoolean(R.styleable.AlertDialog_showTitle, true);
        this.mButtonIconDimen = obtainStyledAttributes.getDimensionPixelSize(R.styleable.AlertDialog_buttonIconDimen, 0);
        obtainStyledAttributes.recycle();
        oooOOO0.DxDJysLV5r();
    }

    public static boolean HISPj7KHQ7(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (HISPj7KHQ7(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static ViewGroup eyd3OXAZgV(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void BsUTWEAMAI(View view) {
        this.mCustomTitleView = view;
    }

    public final void DxDJysLV5r(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message obtainMessage = onClickListener != null ? this.BsUTWEAMAI.obtainMessage(i, onClickListener) : null;
        if (i == -3) {
            this.mButtonNeutralText = charSequence;
            this.Wja3o2vx62 = obtainMessage;
            this.mButtonNeutralIcon = null;
        } else if (i == -2) {
            this.mButtonNegativeText = charSequence;
            this.HISPj7KHQ7 = obtainMessage;
            this.mButtonNegativeIcon = null;
        } else if (i == -1) {
            this.mButtonPositiveText = charSequence;
            this.eyd3OXAZgV = obtainMessage;
            this.mButtonPositiveIcon = null;
        } else {
            throw new IllegalArgumentException("Button does not exist");
        }
    }

    public final void OooO00o() {
        C2371HISPj7KHQ7.OooOOo(this.mWindow.findViewById(R.id.scrollView));
        throw null;
    }

    public final void OooO0O0(ViewGroup viewGroup) {
        View view = this.mView;
        boolean z = false;
        if (view == null) {
            view = this.mViewLayoutResId != 0 ? LayoutInflater.from(this.mContext).inflate(this.mViewLayoutResId, viewGroup, false) : null;
        }
        if (view != null) {
            z = true;
        }
        if (!z || !HISPj7KHQ7(view)) {
            this.mWindow.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) this.mWindow.findViewById(R.id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (this.mViewSpacingSpecified) {
                frameLayout.setPadding(this.mViewSpacingLeft, this.mViewSpacingTop, this.mViewSpacingRight, this.mViewSpacingBottom);
                return;
            }
            return;
        }
        viewGroup.setVisibility(8);
    }

    public final void OooO0OO() {
        View findViewById = this.mWindow.findViewById(R.id.parentPanel);
        View findViewById2 = findViewById.findViewById(R.id.topPanel);
        View findViewById3 = findViewById.findViewById(R.id.contentPanel);
        View findViewById4 = findViewById.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById.findViewById(R.id.customPanel);
        OooO0O0(viewGroup);
        View findViewById5 = viewGroup.findViewById(R.id.topPanel);
        View findViewById6 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById7 = viewGroup.findViewById(R.id.buttonPanel);
        eyd3OXAZgV(findViewById5, findViewById2);
        eyd3OXAZgV(findViewById6, findViewById3);
        eyd3OXAZgV(findViewById7, findViewById4);
        OooO00o();
        throw null;
    }

    public final void OyIbF7L6XB(SOEditText sOEditText) {
        this.mView = sOEditText;
        this.mViewLayoutResId = 0;
        this.mViewSpacingSpecified = false;
    }

    public final void R7N8DF4OVS(Drawable drawable) {
        this.mIcon = drawable;
        this.mIconId = 0;
        ImageView imageView = this.mIconView;
        if (imageView == null) {
            return;
        }
        if (drawable != null) {
            imageView.setVisibility(0);
            this.mIconView.setImageDrawable(drawable);
            return;
        }
        imageView.setVisibility(8);
    }

    public final void SJowARcXwM(CharSequence charSequence) {
        this.mTitle = charSequence;
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void Wja3o2vx62() {
        int i = this.mButtonPanelSideLayout;
        if (i == 0 || this.mButtonPanelLayoutHint != 1) {
            i = this.mAlertDialogLayout;
        }
        this.DxDJysLV5r.setContentView(i);
        OooO0OO();
        throw null;
    }

    public final void cWbN6pumKk(CharSequence charSequence) {
        this.mMessage = charSequence;
        TextView textView = this.mMessageView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
