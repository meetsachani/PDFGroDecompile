package oOOO0O0O.OooOooo;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.OooOo.DxDJysLV5r;
import oOOO0O0O.OooOo0O.cWbN6pumKk;

/* renamed from: oOOO0O0O.OooOooo.Oooo0O0  reason: case insensitive filesystem */
public class C0534Oooo0O0 extends ListView {
    private cWbN6pumKk mClickAnimation;
    private boolean mDrawsInPressedState;
    private boolean mHijackFocus;
    private Field mIsChildViewEnabled;
    private boolean mListSelectionHidden;
    private int mMotionPosition;
    private DxDJysLV5r mScrollHelper;
    private int mSelectionBottomPadding = 0;
    private int mSelectionLeftPadding = 0;
    private int mSelectionRightPadding = 0;
    private int mSelectionTopPadding = 0;
    private Oooo0 mSelector;
    private final Rect mSelectorRect = new Rect();
    public C0404OooO0Oo o0000OO0;

    public C0534Oooo0O0(Context context, boolean z) {
        super(context, (AttributeSet) null, R.attr.dropDownListViewStyle);
        this.mHijackFocus = z;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.mIsChildViewEnabled = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    public final int HISPj7KHQ7(int i, int i2) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        getListPaddingLeft();
        getListPaddingRight();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i3 = listPaddingTop + listPaddingBottom;
        View view = null;
        int i4 = 0;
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

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0010, code lost:
        if (r3 != 3) goto L_0x0124;
     */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0165  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Wja3o2vx62(android.view.MotionEvent r17, int r18) {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            int r3 = r17.getActionMasked()
            r4 = 0
            r5 = 1
            if (r3 == r5) goto L_0x0016
            r0 = 2
            if (r3 == r0) goto L_0x0014
            r0 = 3
            if (r3 == r0) goto L_0x001d
            goto L_0x0124
        L_0x0014:
            r0 = r5
            goto L_0x0017
        L_0x0016:
            r0 = r4
        L_0x0017:
            int r6 = r17.findPointerIndex(r18)
            if (r6 >= 0) goto L_0x0020
        L_0x001d:
            r0 = r4
            goto L_0x0126
        L_0x0020:
            float r7 = r2.getX(r6)
            int r7 = (int) r7
            float r6 = r2.getY(r6)
            int r6 = (int) r6
            int r8 = r1.pointToPosition(r7, r6)
            r9 = -1
            if (r8 != r9) goto L_0x0034
            r4 = r5
            goto L_0x0126
        L_0x0034:
            int r0 = r16.getFirstVisiblePosition()
            int r0 = r8 - r0
            android.view.View r10 = r1.getChildAt(r0)
            float r7 = (float) r7
            float r6 = (float) r6
            r1.mDrawsInPressedState = r5
            r1.drawableHotspotChanged(r7, r6)
            boolean r0 = r16.isPressed()
            if (r0 != 0) goto L_0x004e
            r1.setPressed(r5)
        L_0x004e:
            r16.layoutChildren()
            int r0 = r1.mMotionPosition
            if (r0 == r9) goto L_0x006b
            int r11 = r16.getFirstVisiblePosition()
            int r0 = r0 - r11
            android.view.View r0 = r1.getChildAt(r0)
            if (r0 == 0) goto L_0x006b
            if (r0 == r10) goto L_0x006b
            boolean r11 = r0.isPressed()
            if (r11 == 0) goto L_0x006b
            r0.setPressed(r4)
        L_0x006b:
            r1.mMotionPosition = r8
            int r0 = r10.getLeft()
            float r0 = (float) r0
            int r11 = r10.getTop()
            float r11 = (float) r11
            float r0 = r7 - r0
            float r11 = r6 - r11
            r10.drawableHotspotChanged(r0, r11)
            boolean r0 = r10.isPressed()
            if (r0 != 0) goto L_0x0087
            r10.setPressed(r5)
        L_0x0087:
            android.graphics.drawable.Drawable r11 = r16.getSelector()
            if (r11 == 0) goto L_0x0091
            if (r8 == r9) goto L_0x0091
            r12 = r5
            goto L_0x0092
        L_0x0091:
            r12 = r4
        L_0x0092:
            if (r12 == 0) goto L_0x0097
            r11.setVisible(r4, r4)
        L_0x0097:
            android.graphics.Rect r0 = r1.mSelectorRect
            int r13 = r10.getLeft()
            int r14 = r10.getTop()
            int r15 = r10.getRight()
            int r4 = r10.getBottom()
            r0.set(r13, r14, r15, r4)
            int r4 = r0.left
            int r13 = r1.mSelectionLeftPadding
            int r4 = r4 - r13
            r0.left = r4
            int r4 = r0.top
            int r13 = r1.mSelectionTopPadding
            int r4 = r4 - r13
            r0.top = r4
            int r4 = r0.right
            int r13 = r1.mSelectionRightPadding
            int r4 = r4 + r13
            r0.right = r4
            int r4 = r0.bottom
            int r13 = r1.mSelectionBottomPadding
            int r4 = r4 + r13
            r0.bottom = r4
            java.lang.reflect.Field r0 = r1.mIsChildViewEnabled     // Catch:{ IllegalAccessException -> 0x00e4 }
            boolean r0 = r0.getBoolean(r1)     // Catch:{ IllegalAccessException -> 0x00e4 }
            boolean r4 = r10.isEnabled()     // Catch:{ IllegalAccessException -> 0x00e4 }
            if (r4 == r0) goto L_0x00e8
            java.lang.reflect.Field r4 = r1.mIsChildViewEnabled     // Catch:{ IllegalAccessException -> 0x00e4 }
            r0 = r0 ^ r5
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ IllegalAccessException -> 0x00e4 }
            r4.set(r1, r0)     // Catch:{ IllegalAccessException -> 0x00e4 }
            if (r8 == r9) goto L_0x00e8
            r16.refreshDrawableState()     // Catch:{ IllegalAccessException -> 0x00e4 }
            goto L_0x00e8
        L_0x00e4:
            r0 = move-exception
            r0.printStackTrace()
        L_0x00e8:
            if (r12 == 0) goto L_0x0105
            android.graphics.Rect r0 = r1.mSelectorRect
            float r4 = r0.exactCenterX()
            float r0 = r0.exactCenterY()
            int r12 = r16.getVisibility()
            if (r12 != 0) goto L_0x00fd
            r12 = r5
        L_0x00fb:
            r13 = 0
            goto L_0x00ff
        L_0x00fd:
            r12 = 0
            goto L_0x00fb
        L_0x00ff:
            r11.setVisible(r12, r13)
            r11.setHotspot(r4, r0)
        L_0x0105:
            android.graphics.drawable.Drawable r0 = r16.getSelector()
            if (r0 == 0) goto L_0x0110
            if (r8 == r9) goto L_0x0110
            r0.setHotspot(r7, r6)
        L_0x0110:
            oOOO0O0O.OooOooo.Oooo0 r0 = r1.mSelector
            if (r0 == 0) goto L_0x0118
            r4 = 0
            r0.Wja3o2vx62(r4)
        L_0x0118:
            r16.refreshDrawableState()
            if (r3 != r5) goto L_0x0124
            long r3 = r1.getItemIdAtPosition(r8)
            r1.performItemClick(r10, r8, r3)
        L_0x0124:
            r0 = r5
            r4 = 0
        L_0x0126:
            if (r0 == 0) goto L_0x012a
            if (r4 == 0) goto L_0x014d
        L_0x012a:
            r3 = 0
            r1.mDrawsInPressedState = r3
            r1.setPressed(r3)
            r16.drawableStateChanged()
            int r4 = r1.mMotionPosition
            int r6 = r16.getFirstVisiblePosition()
            int r4 = r4 - r6
            android.view.View r4 = r1.getChildAt(r4)
            if (r4 == 0) goto L_0x0143
            r4.setPressed(r3)
        L_0x0143:
            oOOO0O0O.OooOo0O.cWbN6pumKk r3 = r1.mClickAnimation
            if (r3 == 0) goto L_0x014d
            r3.Wja3o2vx62()
            r3 = 0
            r1.mClickAnimation = r3
        L_0x014d:
            if (r0 == 0) goto L_0x0165
            oOOO0O0O.OooOo.DxDJysLV5r r3 = r1.mScrollHelper
            if (r3 != 0) goto L_0x015a
            oOOO0O0O.OooOo.DxDJysLV5r r3 = new oOOO0O0O.OooOo.DxDJysLV5r
            r3.<init>(r1)
            r1.mScrollHelper = r3
        L_0x015a:
            oOOO0O0O.OooOo.DxDJysLV5r r3 = r1.mScrollHelper
            r3.R7N8DF4OVS(r5)
            oOOO0O0O.OooOo.DxDJysLV5r r3 = r1.mScrollHelper
            r3.onTouch(r1, r2)
            goto L_0x016d
        L_0x0165:
            oOOO0O0O.OooOo.DxDJysLV5r r2 = r1.mScrollHelper
            if (r2 == 0) goto L_0x016d
            r3 = 0
            r2.R7N8DF4OVS(r3)
        L_0x016d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0534Oooo0O0.Wja3o2vx62(android.view.MotionEvent, int):boolean");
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
            Oooo0 oooo0 = this.mSelector;
            if (oooo0 != null) {
                oooo0.Wja3o2vx62(true);
            }
            Drawable selector = getSelector();
            if (selector != null && this.mDrawsInPressedState && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
    }

    public void eyd3OXAZgV(boolean z) {
        this.mListSelectionHidden = z;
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
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.o0000OO0 == null) {
            C0404OooO0Oo oooO0Oo = new C0404OooO0Oo((Object) this, 5);
            this.o0000OO0 = oooO0Oo;
            post(oooO0Oo);
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (!(pointToPosition == -1 || pointToPosition == getSelectedItemPosition())) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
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
            C0534Oooo0O0 oooo0O0 = (C0534Oooo0O0) oooO0Oo.o0000OO;
            oooo0O0.o0000OO0 = null;
            oooo0O0.removeCallbacks(oooO0Oo);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setSelector(Drawable drawable) {
        Oooo0 oooo0 = drawable != null ? new Oooo0(drawable) : null;
        this.mSelector = oooo0;
        super.setSelector(oooo0);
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
