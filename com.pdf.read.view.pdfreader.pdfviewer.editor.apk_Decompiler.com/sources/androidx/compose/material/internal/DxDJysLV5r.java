package androidx.compose.material.internal;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.ui.platform.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000O00.OooO0O0;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1490SJowARcXwM;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3057OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o00ooo.C3427eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class DxDJysLV5r extends HISPj7KHQ7 implements ViewTreeObserver.OnGlobalLayoutListener {
    private final o00000O canCalculatePosition$delegate;
    private final View composeView;
    private final C3036Oooo0oO content$delegate;
    private final Function2<eyd3OXAZgV, C1490SJowARcXwM, Boolean> dismissOnOutsideClick;
    private final float maxSupportedElevation;
    private Function0<Unit> onDismissRequest;
    private final WindowManager.LayoutParams params;
    private final C3036Oooo0oO parentBounds$delegate;
    private LayoutDirection parentLayoutDirection;
    private final C3036Oooo0oO popupContentSize$delegate;
    private OooO0O0 positionProvider;
    private final Rect previousWindowVisibleFrame;
    private boolean shouldCreateCompositionOnAttachedToWindow;
    private String testTag;
    private final Rect tmpWindowVisibleFrame;
    private final WindowManager windowManager;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DxDJysLV5r(kotlin.jvm.functions.Function0 r4, java.lang.String r5, android.view.View r6, oOOO0O0O.o000Ooo.C1491Wja3o2vx62 r7, oOOO0O0O.o000O00.OooO0O0 r8, java.util.UUID r9) {
        /*
            r3 = this;
            java.lang.String r0 = "testTag"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.String r0 = "composeView"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.lang.String r0 = "density"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            java.lang.String r0 = "initialPositionProvider"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            android.content.Context r0 = r6.getContext()
            java.lang.String r1 = "composeView.context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            r1 = 0
            r2 = 0
            r3.<init>(r0, r1, r2)
            r3.onDismissRequest = r4
            r3.testTag = r5
            r3.composeView = r6
            android.content.Context r4 = r6.getContext()
            java.lang.String r5 = "window"
            java.lang.Object r4 = r4.getSystemService(r5)
            if (r4 == 0) goto L_0x00f8
            android.view.WindowManager r4 = (android.view.WindowManager) r4
            r3.windowManager = r4
            android.view.WindowManager$LayoutParams r4 = new android.view.WindowManager$LayoutParams
            r4.<init>()
            r5 = 8388659(0x800033, float:1.1755015E-38)
            r4.gravity = r5
            r5 = 393248(0x60020, float:5.51058E-40)
            r4.flags = r5
            r5 = 1
            r4.softInputMode = r5
            r5 = 1000(0x3e8, float:1.401E-42)
            r4.type = r5
            android.os.IBinder r5 = r6.getApplicationWindowToken()
            r4.token = r5
            r5 = -2
            r4.width = r5
            r4.height = r5
            r5 = -3
            r4.format = r5
            android.content.Context r5 = r6.getContext()
            android.content.res.Resources r5 = r5.getResources()
            r0 = 2131952077(0x7f1301cd, float:1.9540587E38)
            java.lang.String r5 = r5.getString(r0)
            r4.setTitle(r5)
            r3.params = r4
            r3.positionProvider = r8
            androidx.compose.ui.unit.LayoutDirection r4 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r3.parentLayoutDirection = r4
            oOOO0O0O.o00oO0o.Oooo00o r4 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r5 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r1, r4)
            r3.parentBounds$delegate = r5
            androidx.compose.runtime.ParcelableSnapshotMutableState r5 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r1, r4)
            r3.popupContentSize$delegate = r5
            androidx.compose.material.internal.PopupLayout$canCalculatePosition$2 r5 = new androidx.compose.material.internal.PopupLayout$canCalculatePosition$2
            r5.<init>(r3)
            androidx.compose.runtime.SJowARcXwM r5 = androidx.compose.runtime.BsUTWEAMAI.BsUTWEAMAI(r5)
            r3.canCalculatePosition$delegate = r5
            r5 = 30
            float r5 = (float) r5
            r3.maxSupportedElevation = r5
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            r3.previousWindowVisibleFrame = r8
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            r3.tmpWindowVisibleFrame = r8
            androidx.compose.material.internal.PopupLayout$dismissOnOutsideClick$1 r8 = androidx.compose.material.internal.PopupLayout$dismissOnOutsideClick$1.INSTANCE
            r3.dismissOnOutsideClick = r8
            r8 = 16908290(0x1020002, float:2.3877235E-38)
            r3.setId(r8)
            androidx.lifecycle.LifecycleOwner r8 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r6)
            androidx.lifecycle.ViewTreeLifecycleOwner.set(r3, r8)
            androidx.lifecycle.ViewModelStoreOwner r8 = androidx.lifecycle.ViewTreeViewModelStoreOwner.get(r6)
            androidx.lifecycle.ViewTreeViewModelStoreOwner.set(r3, r8)
            oOOO0O0O.o00Ooo00.SJowARcXwM r8 = androidx.savedstate.HISPj7KHQ7.HISPj7KHQ7(r6)
            androidx.savedstate.HISPj7KHQ7.Wja3o2vx62(r3, r8)
            android.view.ViewTreeObserver r6 = r6.getViewTreeObserver()
            r6.addOnGlobalLayoutListener(r3)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "Popup:"
            r6.<init>(r8)
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            r8 = 2131362232(0x7f0a01b8, float:1.8344239E38)
            r3.setTag(r8, r6)
            r3.setClipChildren(r2)
            float r5 = r7.Oooo(r5)
            r3.setElevation(r5)
            oOOO0O0O.o0000Oo0.o00Oo0 r5 = new oOOO0O0O.o0000Oo0.o00Oo0
            r6 = 3
            r5.<init>(r6)
            r3.setOutlineProvider(r5)
            androidx.compose.runtime.internal.HISPj7KHQ7 r5 = androidx.compose.material.internal.HISPj7KHQ7.HISPj7KHQ7
            androidx.compose.runtime.ParcelableSnapshotMutableState r4 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r5, r4)
            r3.content$delegate = r4
            return
        L_0x00f8:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r5 = "null cannot be cast to non-null type android.view.WindowManager"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.internal.DxDJysLV5r.<init>(kotlin.jvm.functions.Function0, java.lang.String, android.view.View, oOOO0O0O.o000Ooo.Wja3o2vx62, oOOO0O0O.o000O00.OooO0O0, java.util.UUID):void");
    }

    public final void HISPj7KHQ7(C3061cWbN6pumKk cwbn6pumkk, int i) {
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-1288867704);
        ((Function2) this.content$delegate.getValue()).invoke(dxDJysLV5r, 0);
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new PopupLayout$Content$4(this, i));
        }
    }

    public final void OooO00o() {
        ViewTreeLifecycleOwner.set(this, (LifecycleOwner) null);
        this.composeView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.windowManager.removeViewImmediate(this);
    }

    public final C1490SJowARcXwM OooO0O0() {
        return (C1490SJowARcXwM) this.parentBounds$delegate.getValue();
    }

    public final void OooO0OO(C3057OyIbF7L6XB oyIbF7L6XB, androidx.compose.runtime.internal.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "parent");
        setParentCompositionContext(oyIbF7L6XB);
        this.content$delegate.setValue(hISPj7KHQ7);
        this.shouldCreateCompositionOnAttachedToWindow = true;
    }

    public final void OooO0Oo(C1490SJowARcXwM sJowARcXwM) {
        this.parentBounds$delegate.setValue(sJowARcXwM);
    }

    public final void OooO0o(Function0 function0, String str, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(str, "testTag");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        this.onDismissRequest = function0;
        this.testTag = str;
        int i = C3427eyd3OXAZgV.HISPj7KHQ7[layoutDirection.ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        super.setLayoutDirection(i2);
    }

    public final void OooO0o0() {
        this.windowManager.addView(this, this.params);
    }

    public final void OooO0oO() {
        C1488OyIbF7L6XB r0;
        C1490SJowARcXwM OooO0O0 = OooO0O0();
        if (OooO0O0 != null && (r0 = m185getPopupContentSizebOM6tXw()) != null) {
            long DxDJysLV5r = r0.DxDJysLV5r();
            Rect rect = this.previousWindowVisibleFrame;
            this.composeView.getWindowVisibleDisplayFrame(rect);
            C1490SJowARcXwM sJowARcXwM = new C1490SJowARcXwM(rect.left, rect.top, rect.right, rect.bottom);
            long HISPj7KHQ7 = this.positionProvider.HISPj7KHQ7(OooO0O0, C9591OooOO0o.eyd3OXAZgV(sJowARcXwM.R7N8DF4OVS(), sJowARcXwM.Wja3o2vx62()), this.parentLayoutDirection, DxDJysLV5r);
            WindowManager.LayoutParams layoutParams = this.params;
            int i = C1492cWbN6pumKk.HISPj7KHQ7;
            layoutParams.x = (int) (HISPj7KHQ7 >> 32);
            layoutParams.y = (int) (HISPj7KHQ7 & 4294967295L);
            this.windowManager.updateViewLayout(this, layoutParams);
        }
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        C8255OooO0o0.OooOOO0(keyEvent, NotificationCompat.CATEGORY_EVENT);
        if (keyEvent.getKeyCode() == 4) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            } else if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                Function0<Unit> function0 = this.onDismissRequest;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.canCalculatePosition$delegate.getValue()).booleanValue();
    }

    /* renamed from: getPopupContentSize-bOM6tXw  reason: not valid java name */
    public final C1488OyIbF7L6XB m185getPopupContentSizebOM6tXw() {
        return (C1488OyIbF7L6XB) this.popupContentSize$delegate.getValue();
    }

    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    public final void onGlobalLayout() {
        this.composeView.getWindowVisibleDisplayFrame(this.tmpWindowVisibleFrame);
        if (!C8255OooO0o0.OooO0o(this.tmpWindowVisibleFrame, this.previousWindowVisibleFrame)) {
            OooO0oO();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0080, code lost:
        if (r2.invoke(r1, r0).booleanValue() != false) goto L_0x0082;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L_0x0007
            boolean r6 = super.onTouchEvent(r6)
            return r6
        L_0x0007:
            int r0 = r6.getAction()
            r1 = 0
            if (r0 != 0) goto L_0x0038
            float r0 = r6.getX()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L_0x003f
            float r0 = r6.getX()
            int r2 = r5.getWidth()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x003f
            float r0 = r6.getY()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L_0x003f
            float r0 = r6.getY()
            int r2 = r5.getHeight()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x003f
        L_0x0038:
            int r0 = r6.getAction()
            r2 = 4
            if (r0 != r2) goto L_0x008b
        L_0x003f:
            oOOO0O0O.o000Ooo.SJowARcXwM r0 = r5.OooO0O0()
            if (r0 == 0) goto L_0x0082
            kotlin.jvm.functions.Function2<oOOO0O0O.o00000OO.eyd3OXAZgV, oOOO0O0O.o000Ooo.SJowARcXwM, java.lang.Boolean> r2 = r5.dismissOnOutsideClick
            float r3 = r6.getX()
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x0059
            float r3 = r6.getY()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0059
            r1 = 0
            goto L_0x0076
        L_0x0059:
            android.view.WindowManager$LayoutParams r1 = r5.params
            int r1 = r1.x
            float r1 = (float) r1
            float r3 = r6.getX()
            float r3 = r3 + r1
            android.view.WindowManager$LayoutParams r1 = r5.params
            int r1 = r1.y
            float r1 = (float) r1
            float r4 = r6.getY()
            float r4 = r4 + r1
            long r3 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r3, r4)
            oOOO0O0O.o00000OO.eyd3OXAZgV r1 = new oOOO0O0O.o00000OO.eyd3OXAZgV
            r1.<init>(r3)
        L_0x0076:
            java.lang.Object r0 = r2.invoke(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x008b
        L_0x0082:
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r5.onDismissRequest
            if (r6 == 0) goto L_0x0089
            r6.invoke()
        L_0x0089:
            r6 = 1
            return r6
        L_0x008b:
            boolean r6 = super.onTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.internal.DxDJysLV5r.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setLayoutDirection(int i) {
    }

    public final void setParentLayoutDirection(LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "<set-?>");
        this.parentLayoutDirection = layoutDirection;
    }

    /* renamed from: setPopupContentSize-fhxjrPA  reason: not valid java name */
    public final void m186setPopupContentSizefhxjrPA(C1488OyIbF7L6XB oyIbF7L6XB) {
        this.popupContentSize$delegate.setValue(oyIbF7L6XB);
    }

    public final void setPositionProvider(OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<set-?>");
        this.positionProvider = oooO0O0;
    }
}
