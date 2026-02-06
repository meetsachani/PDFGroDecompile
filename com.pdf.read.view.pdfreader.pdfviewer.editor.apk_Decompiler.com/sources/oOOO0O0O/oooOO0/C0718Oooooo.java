package oOOO0O0O.OoooO0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.o000Oooo.C1552OoooOoo;
import oOOO0O0O.o000o00O.C1589R7N8DF4OVS;

/* renamed from: oOOO0O0O.OoooO0.Oooooo  reason: case insensitive filesystem */
public class C0718Oooooo extends ListView {
    private C1552OoooOoo mClickAnimation;
    private boolean mDrawsInPressedState;
    private boolean mHijackFocus;
    private boolean mListSelectionHidden;
    private int mMotionPosition;
    private C1589R7N8DF4OVS mScrollHelper;
    private int mSelectionBottomPadding = 0;
    private int mSelectionLeftPadding = 0;
    private int mSelectionRightPadding = 0;
    private int mSelectionTopPadding = 0;
    private C0717OooooOo mSelector;
    private final Rect mSelectorRect = new Rect();
    public C0404OooO0Oo o0000OO0;

    public C0718Oooooo(Context context, boolean z) {
        super(context, (AttributeSet) null, R.attr.dropDownListViewStyle);
        this.mHijackFocus = z;
        setCacheColorHint(0);
    }

    public final int HISPj7KHQ7(int i, int i2) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i3 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i4 = 0;
        View view = null;
        for (int i5 = 0; i5 < count; i5++) {
            int itemViewType = adapter.getItemViewType(i5);
            if (itemViewType != i4) {
                view = null;
                i4 = itemViewType;
            }
            view = adapter.getView(i5, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i6 = layoutParams.height;
            view.measure(i, i6 > 0 ? View.MeasureSpec.makeMeasureSpec(i6, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i5 > 0) {
                i3 += dividerHeight;
            }
            i3 += view.getMeasuredHeight();
            if (i3 >= i2) {
                return i2;
            }
        }
        return i3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x016e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Wja3o2vx62(android.view.MotionEvent r17, int r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            int r2 = r17.getActionMasked()
            r3 = 1
            r4 = 0
            if (r2 == r3) goto L_0x001a
            r5 = 2
            if (r2 == r5) goto L_0x0018
            r5 = 3
            if (r2 == r5) goto L_0x0015
            r5 = r3
            goto L_0x012f
        L_0x0015:
            r5 = r4
            goto L_0x012f
        L_0x0018:
            r5 = r3
            goto L_0x001b
        L_0x001a:
            r5 = r4
        L_0x001b:
            int r6 = r17.findPointerIndex(r18)
            if (r6 >= 0) goto L_0x0022
            goto L_0x0015
        L_0x0022:
            float r7 = r1.getX(r6)
            int r7 = (int) r7
            float r6 = r1.getY(r6)
            int r6 = (int) r6
            int r8 = r0.pointToPosition(r7, r6)
            r9 = -1
            if (r8 != r9) goto L_0x0036
            r4 = r3
            goto L_0x012f
        L_0x0036:
            int r5 = r16.getFirstVisiblePosition()
            int r5 = r8 - r5
            android.view.View r5 = r0.getChildAt(r5)
            float r7 = (float) r7
            float r6 = (float) r6
            r0.mDrawsInPressedState = r3
            int r10 = android.os.Build.VERSION.SDK_INT
            oOOO0O0O.OoooO0.C0714Ooooo0o.HISPj7KHQ7(r0, r7, r6)
            boolean r11 = r16.isPressed()
            if (r11 != 0) goto L_0x0052
            r0.setPressed(r3)
        L_0x0052:
            r16.layoutChildren()
            int r11 = r0.mMotionPosition
            if (r11 == r9) goto L_0x006f
            int r12 = r16.getFirstVisiblePosition()
            int r11 = r11 - r12
            android.view.View r11 = r0.getChildAt(r11)
            if (r11 == 0) goto L_0x006f
            if (r11 == r5) goto L_0x006f
            boolean r12 = r11.isPressed()
            if (r12 == 0) goto L_0x006f
            r11.setPressed(r4)
        L_0x006f:
            r0.mMotionPosition = r8
            int r11 = r5.getLeft()
            float r11 = (float) r11
            float r11 = r7 - r11
            int r12 = r5.getTop()
            float r12 = (float) r12
            float r12 = r6 - r12
            oOOO0O0O.OoooO0.C0714Ooooo0o.HISPj7KHQ7(r5, r11, r12)
            boolean r11 = r5.isPressed()
            if (r11 != 0) goto L_0x008b
            r5.setPressed(r3)
        L_0x008b:
            android.graphics.drawable.Drawable r11 = r16.getSelector()
            if (r11 == 0) goto L_0x0095
            if (r8 == r9) goto L_0x0095
            r12 = r3
            goto L_0x0096
        L_0x0095:
            r12 = r4
        L_0x0096:
            if (r12 == 0) goto L_0x009b
            r11.setVisible(r4, r4)
        L_0x009b:
            android.graphics.Rect r13 = r0.mSelectorRect
            int r14 = r5.getLeft()
            int r15 = r5.getTop()
            int r4 = r5.getRight()
            int r9 = r5.getBottom()
            r13.set(r14, r15, r4, r9)
            int r4 = r13.left
            int r9 = r0.mSelectionLeftPadding
            int r4 = r4 - r9
            r13.left = r4
            int r4 = r13.top
            int r9 = r0.mSelectionTopPadding
            int r4 = r4 - r9
            r13.top = r4
            int r4 = r13.right
            int r9 = r0.mSelectionRightPadding
            int r4 = r4 + r9
            r13.right = r4
            int r4 = r13.bottom
            int r9 = r0.mSelectionBottomPadding
            int r4 = r4 + r9
            r13.bottom = r4
            r4 = 33
            if (r10 < r4) goto L_0x00d5
            boolean r9 = oOOO0O0O.OoooO0.C0716OooooOO.HISPj7KHQ7(r16)
            goto L_0x00d9
        L_0x00d5:
            boolean r9 = oOOO0O0O.OoooO0.C0719Oooooo0.HISPj7KHQ7(r16)
        L_0x00d9:
            boolean r13 = r5.isEnabled()
            if (r13 == r9) goto L_0x00f0
            r9 = r9 ^ r3
            if (r10 < r4) goto L_0x00e7
            oOOO0O0O.OoooO0.C0716OooooOO.Wja3o2vx62(r0, r9)
        L_0x00e5:
            r4 = -1
            goto L_0x00eb
        L_0x00e7:
            oOOO0O0O.OoooO0.C0719Oooooo0.Wja3o2vx62(r0, r9)
            goto L_0x00e5
        L_0x00eb:
            if (r8 == r4) goto L_0x00f0
            r16.refreshDrawableState()
        L_0x00f0:
            if (r12 == 0) goto L_0x010d
            android.graphics.Rect r4 = r0.mSelectorRect
            float r9 = r4.exactCenterX()
            float r4 = r4.exactCenterY()
            int r10 = r16.getVisibility()
            if (r10 != 0) goto L_0x0105
            r10 = r3
        L_0x0103:
            r12 = 0
            goto L_0x0107
        L_0x0105:
            r10 = 0
            goto L_0x0103
        L_0x0107:
            r11.setVisible(r10, r12)
            r11.setHotspot(r9, r4)
        L_0x010d:
            android.graphics.drawable.Drawable r4 = r16.getSelector()
            if (r4 == 0) goto L_0x0119
            r9 = -1
            if (r8 == r9) goto L_0x0119
            r4.setHotspot(r7, r6)
        L_0x0119:
            oOOO0O0O.OoooO0.OooooOo r4 = r0.mSelector
            if (r4 == 0) goto L_0x0121
            r6 = 0
            r4.HISPj7KHQ7(r6)
        L_0x0121:
            r16.refreshDrawableState()
            if (r2 != r3) goto L_0x012d
            long r6 = r0.getItemIdAtPosition(r8)
            r0.performItemClick(r5, r8, r6)
        L_0x012d:
            r5 = r3
            r4 = 0
        L_0x012f:
            if (r5 == 0) goto L_0x0133
            if (r4 == 0) goto L_0x0156
        L_0x0133:
            r2 = 0
            r0.mDrawsInPressedState = r2
            r0.setPressed(r2)
            r16.drawableStateChanged()
            int r4 = r0.mMotionPosition
            int r6 = r16.getFirstVisiblePosition()
            int r4 = r4 - r6
            android.view.View r4 = r0.getChildAt(r4)
            if (r4 == 0) goto L_0x014c
            r4.setPressed(r2)
        L_0x014c:
            oOOO0O0O.o000Oooo.OoooOoo r2 = r0.mClickAnimation
            if (r2 == 0) goto L_0x0156
            r2.Wja3o2vx62()
            r2 = 0
            r0.mClickAnimation = r2
        L_0x0156:
            if (r5 == 0) goto L_0x016e
            oOOO0O0O.o000o00O.R7N8DF4OVS r2 = r0.mScrollHelper
            if (r2 != 0) goto L_0x0163
            oOOO0O0O.o000o00O.R7N8DF4OVS r2 = new oOOO0O0O.o000o00O.R7N8DF4OVS
            r2.<init>(r0)
            r0.mScrollHelper = r2
        L_0x0163:
            oOOO0O0O.o000o00O.R7N8DF4OVS r2 = r0.mScrollHelper
            r2.R7N8DF4OVS(r3)
            oOOO0O0O.o000o00O.R7N8DF4OVS r2 = r0.mScrollHelper
            r2.onTouch(r0, r1)
            goto L_0x0176
        L_0x016e:
            oOOO0O0O.o000o00O.R7N8DF4OVS r1 = r0.mScrollHelper
            if (r1 == 0) goto L_0x0176
            r2 = 0
            r1.R7N8DF4OVS(r2)
        L_0x0176:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO0.C0718Oooooo.Wja3o2vx62(android.view.MotionEvent, int):boolean");
    }

    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        if (!this.mSelectorRect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(this.mSelectorRect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    public final void drawableStateChanged() {
        if (this.o0000OO0 == null) {
            super.drawableStateChanged();
            C0717OooooOo oooooOo = this.mSelector;
            if (oooooOo != null) {
                oooooOo.HISPj7KHQ7(true);
            }
            Drawable selector = getSelector();
            if (selector != null && this.mDrawsInPressedState && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
    }

    public final boolean hasFocus() {
        return this.mHijackFocus || super.hasFocus();
    }

    public final boolean hasWindowFocus() {
        return this.mHijackFocus || super.hasWindowFocus();
    }

    public final boolean isFocused() {
        return this.mHijackFocus || super.isFocused();
    }

    public final boolean isInTouchMode() {
        return (this.mHijackFocus && this.mListSelectionHidden) || super.isInTouchMode();
    }

    public final void onDetachedFromWindow() {
        this.o0000OO0 = null;
        super.onDetachedFromWindow();
    }

    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.o0000OO0 == null) {
            C0404OooO0Oo oooO0Oo = new C0404OooO0Oo((Object) this, 7);
            this.o0000OO0 = oooO0Oo;
            post(oooO0Oo);
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (!(pointToPosition == -1 || pointToPosition == getSelectedItemPosition())) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i < 30 || !C0715OooooO0.HISPj7KHQ7()) {
                        setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                    } else {
                        C0715OooooO0.Wja3o2vx62(this, pointToPosition, childAt);
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.mDrawsInPressedState && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return onHoverEvent;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.mMotionPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        C0404OooO0Oo oooO0Oo = this.o0000OO0;
        if (oooO0Oo != null) {
            C0718Oooooo oooooo = (C0718Oooooo) oooO0Oo.o0000OO;
            oooooo.o0000OO0 = null;
            oooooo.removeCallbacks(oooO0Oo);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.mListSelectionHidden = z;
    }

    public void setSelector(Drawable drawable) {
        C0717OooooOo oooooOo = drawable != null ? new C0717OooooOo(drawable) : null;
        this.mSelector = oooooOo;
        super.setSelector(oooooOo);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.mSelectionLeftPadding = rect.left;
        this.mSelectionTopPadding = rect.top;
        this.mSelectionRightPadding = rect.right;
        this.mSelectionBottomPadding = rect.bottom;
    }
}
