package oOOO0O0O.Oooo0o0;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooOoO0.C0463HISPj7KHQ7;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;

/* renamed from: oOOO0O0O.Oooo0o0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C0647R7N8DF4OVS {
    public Button BsUTWEAMAI;
    public Message DxDJysLV5r;
    public final C0631OooOoO HISPj7KHQ7;
    public ListAdapter OooO00o;
    public int OooO0O0 = -1;
    public final int OooO0OO;
    public final int OooO0Oo;
    public final C0616BsUTWEAMAI OooO0o;
    public final int OooO0o0;
    public NestedScrollView OyIbF7L6XB;
    public Message R7N8DF4OVS;
    public Message SJowARcXwM;
    public AlertController$RecycleListView Wja3o2vx62;
    public Button cWbN6pumKk;
    public Button eyd3OXAZgV;
    private int mAlertDialogLayout;
    private final View.OnClickListener mButtonHandler = new C0463HISPj7KHQ7(this, 2);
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

    public C0647R7N8DF4OVS(Context context, C0631OooOoO oooOoO, Window window) {
        this.mContext = context;
        this.HISPj7KHQ7 = oooOoO;
        this.mWindow = window;
        this.OooO0o = new C0616BsUTWEAMAI(oooOoO);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, C0615HISPj7KHQ7.BsUTWEAMAI, R.attr.alertDialogStyle, 0);
        this.mAlertDialogLayout = obtainStyledAttributes.getResourceId(0, 0);
        this.mButtonPanelSideLayout = obtainStyledAttributes.getResourceId(2, 0);
        this.OooO0OO = obtainStyledAttributes.getResourceId(4, 0);
        obtainStyledAttributes.getResourceId(5, 0);
        this.OooO0Oo = obtainStyledAttributes.getResourceId(7, 0);
        this.OooO0o0 = obtainStyledAttributes.getResourceId(3, 0);
        this.mShowTitle = obtainStyledAttributes.getBoolean(6, true);
        this.mButtonIconDimen = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        oooOoO.DxDJysLV5r().OooOO0(1);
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
        Message obtainMessage = onClickListener != null ? this.OooO0o.obtainMessage(i, onClickListener) : null;
        if (i == -3) {
            this.mButtonNeutralText = charSequence;
            this.SJowARcXwM = obtainMessage;
            this.mButtonNeutralIcon = null;
        } else if (i == -2) {
            this.mButtonNegativeText = charSequence;
            this.R7N8DF4OVS = obtainMessage;
            this.mButtonNegativeIcon = null;
        } else if (i == -1) {
            this.mButtonPositiveText = charSequence;
            this.DxDJysLV5r = obtainMessage;
            this.mButtonPositiveIcon = null;
        } else {
            throw new IllegalArgumentException("Button does not exist");
        }
    }

    public final void OyIbF7L6XB(View view) {
        this.mView = view;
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

    /* JADX WARNING: Removed duplicated region for block: B:101:0x02d0  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x02d2  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x02d9  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x02db  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02ec  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x030c  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x031e  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x0323  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x035b  */
    /* JADX WARNING: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x022a  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0234  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x024a  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x02c5  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02c7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62() {
        /*
            r16 = this;
            r0 = r16
            int r3 = r0.mButtonPanelSideLayout
            r4 = 1
            if (r3 != 0) goto L_0x000a
            int r3 = r0.mAlertDialogLayout
            goto L_0x0011
        L_0x000a:
            int r5 = r0.mButtonPanelLayoutHint
            if (r5 != r4) goto L_0x000f
            goto L_0x0011
        L_0x000f:
            int r3 = r0.mAlertDialogLayout
        L_0x0011:
            oOOO0O0O.Oooo0o0.OooOoO r5 = r0.HISPj7KHQ7
            r5.setContentView((int) r3)
            android.view.Window r3 = r0.mWindow
            r5 = 2131363231(0x7f0a059f, float:1.8346265E38)
            android.view.View r3 = r3.findViewById(r5)
            r5 = 2131363555(0x7f0a06e3, float:1.8346922E38)
            android.view.View r6 = r3.findViewById(r5)
            r7 = 2131362286(0x7f0a01ee, float:1.8344348E38)
            android.view.View r8 = r3.findViewById(r7)
            r9 = 2131362138(0x7f0a015a, float:1.8344048E38)
            android.view.View r10 = r3.findViewById(r9)
            r11 = 2131362309(0x7f0a0205, float:1.8344395E38)
            android.view.View r3 = r3.findViewById(r11)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            android.view.View r11 = r0.mView
            r13 = 0
            if (r11 == 0) goto L_0x0043
            goto L_0x0055
        L_0x0043:
            int r11 = r0.mViewLayoutResId
            if (r11 == 0) goto L_0x0054
            android.content.Context r11 = r0.mContext
            android.view.LayoutInflater r11 = android.view.LayoutInflater.from(r11)
            int r14 = r0.mViewLayoutResId
            android.view.View r11 = r11.inflate(r14, r3, r13)
            goto L_0x0055
        L_0x0054:
            r11 = 0
        L_0x0055:
            if (r11 == 0) goto L_0x0059
            r14 = r4
            goto L_0x005a
        L_0x0059:
            r14 = r13
        L_0x005a:
            if (r14 == 0) goto L_0x0062
            boolean r15 = HISPj7KHQ7(r11)
            if (r15 != 0) goto L_0x0069
        L_0x0062:
            android.view.Window r15 = r0.mWindow
            r4 = 131072(0x20000, float:1.83671E-40)
            r15.setFlags(r4, r4)
        L_0x0069:
            r4 = -1
            r15 = 8
            if (r14 == 0) goto L_0x009e
            android.view.Window r14 = r0.mWindow
            r1 = 2131362308(0x7f0a0204, float:1.8344393E38)
            android.view.View r1 = r14.findViewById(r1)
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            android.view.ViewGroup$LayoutParams r14 = new android.view.ViewGroup$LayoutParams
            r14.<init>(r4, r4)
            r1.addView(r11, r14)
            boolean r11 = r0.mViewSpacingSpecified
            if (r11 == 0) goto L_0x0090
            int r11 = r0.mViewSpacingLeft
            int r14 = r0.mViewSpacingTop
            int r2 = r0.mViewSpacingRight
            int r12 = r0.mViewSpacingBottom
            r1.setPadding(r11, r14, r2, r12)
        L_0x0090:
            androidx.appcompat.app.AlertController$RecycleListView r1 = r0.Wja3o2vx62
            if (r1 == 0) goto L_0x00a1
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            oOOO0O0O.OoooO0.ooOO r1 = (oOOO0O0O.OoooO0.C0742ooOO) r1
            r2 = 0
            r1.weight = r2
            goto L_0x00a1
        L_0x009e:
            r3.setVisibility(r15)
        L_0x00a1:
            android.view.View r1 = r3.findViewById(r5)
            android.view.View r2 = r3.findViewById(r7)
            android.view.View r5 = r3.findViewById(r9)
            android.view.ViewGroup r1 = eyd3OXAZgV(r1, r6)
            android.view.ViewGroup r2 = eyd3OXAZgV(r2, r8)
            android.view.ViewGroup r5 = eyd3OXAZgV(r5, r10)
            android.view.Window r6 = r0.mWindow
            r7 = 2131363348(0x7f0a0614, float:1.8346502E38)
            android.view.View r6 = r6.findViewById(r7)
            androidx.core.widget.NestedScrollView r6 = (androidx.core.widget.NestedScrollView) r6
            r0.OyIbF7L6XB = r6
            r6.setFocusable(r13)
            androidx.core.widget.NestedScrollView r6 = r0.OyIbF7L6XB
            r6.setNestedScrollingEnabled(r13)
            r6 = 16908299(0x102000b, float:2.387726E-38)
            android.view.View r6 = r2.findViewById(r6)
            android.widget.TextView r6 = (android.widget.TextView) r6
            r0.mMessageView = r6
            if (r6 != 0) goto L_0x00dc
            goto L_0x0111
        L_0x00dc:
            java.lang.CharSequence r7 = r0.mMessage
            if (r7 == 0) goto L_0x00e4
            r6.setText(r7)
            goto L_0x0111
        L_0x00e4:
            r6.setVisibility(r15)
            androidx.core.widget.NestedScrollView r6 = r0.OyIbF7L6XB
            android.widget.TextView r7 = r0.mMessageView
            r6.removeView(r7)
            androidx.appcompat.app.AlertController$RecycleListView r6 = r0.Wja3o2vx62
            if (r6 == 0) goto L_0x010e
            androidx.core.widget.NestedScrollView r6 = r0.OyIbF7L6XB
            android.view.ViewParent r6 = r6.getParent()
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            androidx.core.widget.NestedScrollView r7 = r0.OyIbF7L6XB
            int r7 = r6.indexOfChild(r7)
            r6.removeViewAt(r7)
            androidx.appcompat.app.AlertController$RecycleListView r8 = r0.Wja3o2vx62
            android.view.ViewGroup$LayoutParams r9 = new android.view.ViewGroup$LayoutParams
            r9.<init>(r4, r4)
            r6.addView(r8, r7, r9)
            goto L_0x0111
        L_0x010e:
            r2.setVisibility(r15)
        L_0x0111:
            r6 = 16908313(0x1020019, float:2.38773E-38)
            android.view.View r6 = r5.findViewById(r6)
            android.widget.Button r6 = (android.widget.Button) r6
            r0.eyd3OXAZgV = r6
            android.view.View$OnClickListener r7 = r0.mButtonHandler
            r6.setOnClickListener(r7)
            java.lang.CharSequence r6 = r0.mButtonPositiveText
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L_0x0134
            android.graphics.drawable.Drawable r6 = r0.mButtonPositiveIcon
            if (r6 != 0) goto L_0x0134
            android.widget.Button r6 = r0.eyd3OXAZgV
            r6.setVisibility(r15)
            r6 = r13
            goto L_0x0152
        L_0x0134:
            android.widget.Button r6 = r0.eyd3OXAZgV
            java.lang.CharSequence r7 = r0.mButtonPositiveText
            r6.setText(r7)
            android.graphics.drawable.Drawable r6 = r0.mButtonPositiveIcon
            if (r6 == 0) goto L_0x014c
            int r7 = r0.mButtonIconDimen
            r6.setBounds(r13, r13, r7, r7)
            android.widget.Button r6 = r0.eyd3OXAZgV
            android.graphics.drawable.Drawable r7 = r0.mButtonPositiveIcon
            r8 = 0
            r6.setCompoundDrawables(r7, r8, r8, r8)
        L_0x014c:
            android.widget.Button r6 = r0.eyd3OXAZgV
            r6.setVisibility(r13)
            r6 = 1
        L_0x0152:
            r7 = 16908314(0x102001a, float:2.3877302E-38)
            android.view.View r7 = r5.findViewById(r7)
            android.widget.Button r7 = (android.widget.Button) r7
            r0.BsUTWEAMAI = r7
            android.view.View$OnClickListener r8 = r0.mButtonHandler
            r7.setOnClickListener(r8)
            java.lang.CharSequence r7 = r0.mButtonNegativeText
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L_0x0174
            android.graphics.drawable.Drawable r7 = r0.mButtonNegativeIcon
            if (r7 != 0) goto L_0x0174
            android.widget.Button r7 = r0.BsUTWEAMAI
            r7.setVisibility(r15)
            goto L_0x0193
        L_0x0174:
            android.widget.Button r7 = r0.BsUTWEAMAI
            java.lang.CharSequence r8 = r0.mButtonNegativeText
            r7.setText(r8)
            android.graphics.drawable.Drawable r7 = r0.mButtonNegativeIcon
            if (r7 == 0) goto L_0x018c
            int r8 = r0.mButtonIconDimen
            r7.setBounds(r13, r13, r8, r8)
            android.widget.Button r7 = r0.BsUTWEAMAI
            android.graphics.drawable.Drawable r8 = r0.mButtonNegativeIcon
            r9 = 0
            r7.setCompoundDrawables(r8, r9, r9, r9)
        L_0x018c:
            android.widget.Button r7 = r0.BsUTWEAMAI
            r7.setVisibility(r13)
            r7 = 2
            r6 = r6 | r7
        L_0x0193:
            r7 = 16908315(0x102001b, float:2.3877305E-38)
            android.view.View r7 = r5.findViewById(r7)
            android.widget.Button r7 = (android.widget.Button) r7
            r0.cWbN6pumKk = r7
            android.view.View$OnClickListener r8 = r0.mButtonHandler
            r7.setOnClickListener(r8)
            java.lang.CharSequence r7 = r0.mButtonNeutralText
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L_0x01b6
            android.graphics.drawable.Drawable r7 = r0.mButtonNeutralIcon
            if (r7 != 0) goto L_0x01b6
            android.widget.Button r7 = r0.cWbN6pumKk
            r7.setVisibility(r15)
            r9 = 0
            goto L_0x01d7
        L_0x01b6:
            android.widget.Button r7 = r0.cWbN6pumKk
            java.lang.CharSequence r8 = r0.mButtonNeutralText
            r7.setText(r8)
            android.graphics.drawable.Drawable r7 = r0.mButtonNeutralIcon
            if (r7 == 0) goto L_0x01cf
            int r8 = r0.mButtonIconDimen
            r7.setBounds(r13, r13, r8, r8)
            android.widget.Button r7 = r0.cWbN6pumKk
            android.graphics.drawable.Drawable r8 = r0.mButtonNeutralIcon
            r9 = 0
            r7.setCompoundDrawables(r8, r9, r9, r9)
            goto L_0x01d0
        L_0x01cf:
            r9 = 0
        L_0x01d0:
            android.widget.Button r7 = r0.cWbN6pumKk
            r7.setVisibility(r13)
            r7 = 4
            r6 = r6 | r7
        L_0x01d7:
            android.content.Context r7 = r0.mContext
            android.util.TypedValue r8 = new android.util.TypedValue
            r8.<init>()
            android.content.res.Resources$Theme r7 = r7.getTheme()
            r10 = 2130968655(0x7f04004f, float:1.754597E38)
            r11 = 1
            r7.resolveAttribute(r10, r8, r11)
            int r7 = r8.data
            if (r7 == 0) goto L_0x0200
            r7 = 1056964608(0x3f000000, float:0.5)
            if (r6 != r11) goto L_0x0202
            android.widget.Button r8 = r0.eyd3OXAZgV
            android.view.ViewGroup$LayoutParams r10 = r8.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r10 = (android.widget.LinearLayout.LayoutParams) r10
            r10.gravity = r11
            r10.weight = r7
            r8.setLayoutParams(r10)
        L_0x0200:
            r8 = 2
            goto L_0x0227
        L_0x0202:
            r8 = 2
            if (r6 != r8) goto L_0x0215
            android.widget.Button r10 = r0.BsUTWEAMAI
            android.view.ViewGroup$LayoutParams r12 = r10.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r12 = (android.widget.LinearLayout.LayoutParams) r12
            r12.gravity = r11
            r12.weight = r7
            r10.setLayoutParams(r12)
            goto L_0x0227
        L_0x0215:
            r10 = 4
            if (r6 != r10) goto L_0x0227
            android.widget.Button r10 = r0.cWbN6pumKk
            android.view.ViewGroup$LayoutParams r12 = r10.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r12 = (android.widget.LinearLayout.LayoutParams) r12
            r12.gravity = r11
            r12.weight = r7
            r10.setLayoutParams(r12)
        L_0x0227:
            if (r6 == 0) goto L_0x022a
            goto L_0x022d
        L_0x022a:
            r5.setVisibility(r15)
        L_0x022d:
            android.view.View r6 = r0.mCustomTitleView
            r7 = 2131363537(0x7f0a06d1, float:1.8346886E38)
            if (r6 == 0) goto L_0x024a
            android.view.ViewGroup$LayoutParams r6 = new android.view.ViewGroup$LayoutParams
            r10 = -2
            r6.<init>(r4, r10)
            android.view.View r10 = r0.mCustomTitleView
            r1.addView(r10, r13, r6)
            android.view.Window r6 = r0.mWindow
            android.view.View r6 = r6.findViewById(r7)
            r6.setVisibility(r15)
            goto L_0x02bf
        L_0x024a:
            android.view.Window r6 = r0.mWindow
            r10 = 16908294(0x1020006, float:2.3877246E-38)
            android.view.View r6 = r6.findViewById(r10)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r0.mIconView = r6
            java.lang.CharSequence r6 = r0.mTitle
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            r10 = 1
            r6 = r6 ^ r10
            if (r6 == 0) goto L_0x02ae
            boolean r6 = r0.mShowTitle
            if (r6 == 0) goto L_0x02ae
            android.view.Window r6 = r0.mWindow
            r7 = 2131361920(0x7f0a0080, float:1.8343606E38)
            android.view.View r6 = r6.findViewById(r7)
            android.widget.TextView r6 = (android.widget.TextView) r6
            r0.mTitleView = r6
            java.lang.CharSequence r7 = r0.mTitle
            r6.setText(r7)
            int r6 = r0.mIconId
            if (r6 == 0) goto L_0x0281
            android.widget.ImageView r7 = r0.mIconView
            r7.setImageResource(r6)
            goto L_0x02bf
        L_0x0281:
            android.graphics.drawable.Drawable r6 = r0.mIcon
            if (r6 == 0) goto L_0x028b
            android.widget.ImageView r7 = r0.mIconView
            r7.setImageDrawable(r6)
            goto L_0x02bf
        L_0x028b:
            android.widget.TextView r6 = r0.mTitleView
            android.widget.ImageView r7 = r0.mIconView
            int r7 = r7.getPaddingLeft()
            android.widget.ImageView r10 = r0.mIconView
            int r10 = r10.getPaddingTop()
            android.widget.ImageView r11 = r0.mIconView
            int r11 = r11.getPaddingRight()
            android.widget.ImageView r12 = r0.mIconView
            int r12 = r12.getPaddingBottom()
            r6.setPadding(r7, r10, r11, r12)
            android.widget.ImageView r6 = r0.mIconView
            r6.setVisibility(r15)
            goto L_0x02bf
        L_0x02ae:
            android.view.Window r6 = r0.mWindow
            android.view.View r6 = r6.findViewById(r7)
            r6.setVisibility(r15)
            android.widget.ImageView r6 = r0.mIconView
            r6.setVisibility(r15)
            r1.setVisibility(r15)
        L_0x02bf:
            int r3 = r3.getVisibility()
            if (r3 == r15) goto L_0x02c7
            r11 = 1
            goto L_0x02c8
        L_0x02c7:
            r11 = r13
        L_0x02c8:
            if (r1 == 0) goto L_0x02d2
            int r3 = r1.getVisibility()
            if (r3 == r15) goto L_0x02d2
            r3 = 1
            goto L_0x02d3
        L_0x02d2:
            r3 = r13
        L_0x02d3:
            int r5 = r5.getVisibility()
            if (r5 == r15) goto L_0x02db
            r5 = 1
            goto L_0x02dc
        L_0x02db:
            r5 = r13
        L_0x02dc:
            if (r5 != 0) goto L_0x02ea
            r6 = 2131363504(0x7f0a06b0, float:1.8346819E38)
            android.view.View r6 = r2.findViewById(r6)
            if (r6 == 0) goto L_0x02ea
            r6.setVisibility(r13)
        L_0x02ea:
            if (r3 == 0) goto L_0x030c
            androidx.core.widget.NestedScrollView r6 = r0.OyIbF7L6XB
            if (r6 == 0) goto L_0x02f4
            r7 = 1
            r6.setClipToPadding(r7)
        L_0x02f4:
            java.lang.CharSequence r6 = r0.mMessage
            if (r6 != 0) goto L_0x02ff
            androidx.appcompat.app.AlertController$RecycleListView r6 = r0.Wja3o2vx62
            if (r6 == 0) goto L_0x02fd
            goto L_0x02ff
        L_0x02fd:
            r12 = r9
            goto L_0x0306
        L_0x02ff:
            r6 = 2131363534(0x7f0a06ce, float:1.834688E38)
            android.view.View r12 = r1.findViewById(r6)
        L_0x0306:
            if (r12 == 0) goto L_0x0318
            r12.setVisibility(r13)
            goto L_0x0318
        L_0x030c:
            r1 = 2131363505(0x7f0a06b1, float:1.834682E38)
            android.view.View r1 = r2.findViewById(r1)
            if (r1 == 0) goto L_0x0318
            r1.setVisibility(r13)
        L_0x0318:
            androidx.appcompat.app.AlertController$RecycleListView r1 = r0.Wja3o2vx62
            boolean r6 = r1 instanceof androidx.appcompat.app.AlertController$RecycleListView
            if (r6 == 0) goto L_0x0321
            r1.HISPj7KHQ7(r3, r5)
        L_0x0321:
            if (r11 != 0) goto L_0x0353
            androidx.appcompat.app.AlertController$RecycleListView r1 = r0.Wja3o2vx62
            if (r1 == 0) goto L_0x0328
            goto L_0x032a
        L_0x0328:
            androidx.core.widget.NestedScrollView r1 = r0.OyIbF7L6XB
        L_0x032a:
            if (r1 == 0) goto L_0x0353
            if (r5 == 0) goto L_0x032f
            goto L_0x0330
        L_0x032f:
            r8 = r13
        L_0x0330:
            r3 = r3 | r8
            android.view.Window r5 = r0.mWindow
            r6 = 2131363347(0x7f0a0613, float:1.83465E38)
            android.view.View r5 = r5.findViewById(r6)
            android.view.Window r6 = r0.mWindow
            r7 = 2131363346(0x7f0a0612, float:1.8346498E38)
            android.view.View r6 = r6.findViewById(r7)
            int r7 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r7 = 3
            oOOO0O0O.o000Oooo.C1544OoooO0.Wja3o2vx62(r1, r3, r7)
            if (r5 == 0) goto L_0x034e
            r2.removeView(r5)
        L_0x034e:
            if (r6 == 0) goto L_0x0353
            r2.removeView(r6)
        L_0x0353:
            androidx.appcompat.app.AlertController$RecycleListView r1 = r0.Wja3o2vx62
            if (r1 == 0) goto L_0x0369
            android.widget.ListAdapter r2 = r0.OooO00o
            if (r2 == 0) goto L_0x0369
            r1.setAdapter(r2)
            int r2 = r0.OooO0O0
            if (r2 <= r4) goto L_0x0369
            r3 = 1
            r1.setItemChecked(r2, r3)
            r1.setSelection(r2)
        L_0x0369:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0o0.C0647R7N8DF4OVS.Wja3o2vx62():void");
    }

    public final void cWbN6pumKk(String str) {
        this.mMessage = str;
        TextView textView = this.mMessageView;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
