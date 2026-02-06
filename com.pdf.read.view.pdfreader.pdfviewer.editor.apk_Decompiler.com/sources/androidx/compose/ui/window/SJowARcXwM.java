package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.node.R7N8DF4OVS;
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
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o000O00.OooO00o;
import oOOO0O0O.o000O00.OooO0O0;
import oOOO0O0O.o000O00.OooO0OO;
import oOOO0O0O.o000O00.cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1490SJowARcXwM;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3057OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class SJowARcXwM extends HISPj7KHQ7 {
    private final o00000O canCalculatePosition$delegate;
    private final View composeView;
    private final C3036Oooo0oO content$delegate;
    private final int[] locationOnScreen;
    private final float maxSupportedElevation;
    private Function0<Unit> onDismissRequest;
    private final WindowManager.LayoutParams params;
    private C1490SJowARcXwM parentBounds;
    private final C3036Oooo0oO parentLayoutCoordinates$delegate;
    private LayoutDirection parentLayoutDirection;
    private final C3036Oooo0oO popupContentSize$delegate;
    private final oOOO0O0O.o000O00.SJowARcXwM popupLayoutHelper;
    private OooO0O0 positionProvider;
    private final Rect previousWindowVisibleFrame;
    private OooO0OO properties;
    private boolean shouldCreateCompositionOnAttachedToWindow;
    private String testTag;
    private final WindowManager windowManager;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: oOOO0O0O.o000O00.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: oOOO0O0O.o000O00.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: oOOO0O0O.o000O00.SJowARcXwM} */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SJowARcXwM(kotlin.jvm.functions.Function0 r5, oOOO0O0O.o000O00.OooO0OO r6, java.lang.String r7, android.view.View r8, oOOO0O0O.o000Ooo.C1491Wja3o2vx62 r9, oOOO0O0O.o000O00.OooO0O0 r10, java.util.UUID r11) {
        /*
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L_0x000c
            oOOO0O0O.o000O00.OyIbF7L6XB r0 = new oOOO0O0O.o000O00.OyIbF7L6XB
            r0.<init>()
            goto L_0x0011
        L_0x000c:
            oOOO0O0O.o000O00.OooO00o r0 = new oOOO0O0O.o000O00.OooO00o
            r0.<init>()
        L_0x0011:
            java.lang.String r1 = "properties"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r1)
            java.lang.String r1 = "testTag"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r1)
            java.lang.String r1 = "composeView"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r1)
            java.lang.String r1 = "density"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r1)
            java.lang.String r1 = "initialPositionProvider"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r1)
            android.content.Context r1 = r8.getContext()
            java.lang.String r2 = "composeView.context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            r2 = 0
            r3 = 0
            r4.<init>(r1, r2, r3)
            r4.onDismissRequest = r5
            r4.properties = r6
            r4.testTag = r7
            r4.composeView = r8
            r4.popupLayoutHelper = r0
            android.content.Context r5 = r8.getContext()
            java.lang.String r6 = "window"
            java.lang.Object r5 = r5.getSystemService(r6)
            if (r5 == 0) goto L_0x0108
            android.view.WindowManager r5 = (android.view.WindowManager) r5
            r4.windowManager = r5
            android.view.WindowManager$LayoutParams r5 = new android.view.WindowManager$LayoutParams
            r5.<init>()
            r6 = 8388659(0x800033, float:1.1755015E-38)
            r5.gravity = r6
            int r6 = r5.flags
            r7 = -8552473(0xffffffffff7d7fe7, float:-3.369588E38)
            r6 = r6 & r7
            r7 = 262144(0x40000, float:3.67342E-40)
            r6 = r6 | r7
            r5.flags = r6
            r6 = 1002(0x3ea, float:1.404E-42)
            r5.type = r6
            android.os.IBinder r6 = r8.getApplicationWindowToken()
            r5.token = r6
            r6 = -2
            r5.width = r6
            r5.height = r6
            r6 = -3
            r5.format = r6
            android.content.Context r6 = r8.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2131952077(0x7f1301cd, float:1.9540587E38)
            java.lang.String r6 = r6.getString(r7)
            r5.setTitle(r6)
            r4.params = r5
            r4.positionProvider = r10
            androidx.compose.ui.unit.LayoutDirection r5 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r4.parentLayoutDirection = r5
            oOOO0O0O.o00oO0o.Oooo00o r5 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r6 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r2, r5)
            r4.popupContentSize$delegate = r6
            androidx.compose.runtime.ParcelableSnapshotMutableState r6 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r2, r5)
            r4.parentLayoutCoordinates$delegate = r6
            androidx.compose.ui.window.PopupLayout$canCalculatePosition$2 r6 = new androidx.compose.ui.window.PopupLayout$canCalculatePosition$2
            r6.<init>(r4)
            androidx.compose.runtime.SJowARcXwM r6 = androidx.compose.runtime.BsUTWEAMAI.BsUTWEAMAI(r6)
            r4.canCalculatePosition$delegate = r6
            r6 = 30
            float r6 = (float) r6
            r4.maxSupportedElevation = r6
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            r4.previousWindowVisibleFrame = r7
            r7 = 16908290(0x1020002, float:2.3877235E-38)
            r4.setId(r7)
            androidx.lifecycle.LifecycleOwner r7 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r8)
            androidx.lifecycle.ViewTreeLifecycleOwner.set(r4, r7)
            androidx.lifecycle.ViewModelStoreOwner r7 = androidx.lifecycle.ViewTreeViewModelStoreOwner.get(r8)
            androidx.lifecycle.ViewTreeViewModelStoreOwner.set(r4, r7)
            oOOO0O0O.o00Ooo00.SJowARcXwM r7 = androidx.savedstate.HISPj7KHQ7.HISPj7KHQ7(r8)
            androidx.savedstate.HISPj7KHQ7.Wja3o2vx62(r4, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Popup:"
            r7.<init>(r8)
            r7.append(r11)
            java.lang.String r7 = r7.toString()
            r8 = 2131362232(0x7f0a01b8, float:1.8344239E38)
            r4.setTag(r8, r7)
            r4.setClipChildren(r3)
            float r6 = r9.Oooo(r6)
            r4.setElevation(r6)
            oOOO0O0O.o0000Oo0.o00Oo0 r6 = new oOOO0O0O.o0000Oo0.o00Oo0
            r7 = 2
            r6.<init>(r7)
            r4.setOutlineProvider(r6)
            androidx.compose.runtime.internal.HISPj7KHQ7 r6 = androidx.compose.ui.window.R7N8DF4OVS.HISPj7KHQ7
            androidx.compose.runtime.ParcelableSnapshotMutableState r5 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r6, r5)
            r4.content$delegate = r5
            r5 = 2
            int[] r5 = new int[r5]
            r4.locationOnScreen = r5
            return
        L_0x0108:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "null cannot be cast to non-null type android.view.WindowManager"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.SJowARcXwM.<init>(kotlin.jvm.functions.Function0, oOOO0O0O.o000O00.OooO0OO, java.lang.String, android.view.View, oOOO0O0O.o000Ooo.Wja3o2vx62, oOOO0O0O.o000O00.OooO0O0, java.util.UUID):void");
    }

    private final Function2<C3061cWbN6pumKk, Integer, Unit> getContent() {
        return (Function2) this.content$delegate.getValue();
    }

    private final int getDisplayHeight() {
        return C8275HISPj7KHQ7.OoooOO0(((float) getContext().getResources().getConfiguration().screenHeightDp) * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return C8275HISPj7KHQ7.OoooOO0(((float) getContext().getResources().getConfiguration().screenWidthDp) * getContext().getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    /* access modifiers changed from: private */
    public final C1174OooO0Oo getParentLayoutCoordinates() {
        return (C1174OooO0Oo) this.parentLayoutCoordinates$delegate.getValue();
    }

    private final void setClippingEnabled(boolean z) {
        int i = z ? this.params.flags & -513 : this.params.flags | 512;
        WindowManager.LayoutParams layoutParams = this.params;
        layoutParams.flags = i;
        ((OooO00o) this.popupLayoutHelper).Wja3o2vx62(this.windowManager, this, layoutParams);
    }

    private final void setContent(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2) {
        this.content$delegate.setValue(function2);
    }

    private final void setIsFocusable(boolean z) {
        int i = !z ? this.params.flags | 8 : this.params.flags & -9;
        WindowManager.LayoutParams layoutParams = this.params;
        layoutParams.flags = i;
        ((OooO00o) this.popupLayoutHelper).Wja3o2vx62(this.windowManager, this, layoutParams);
    }

    private final void setParentLayoutCoordinates(C1174OooO0Oo oooO0Oo) {
        this.parentLayoutCoordinates$delegate.setValue(oooO0Oo);
    }

    private final void setSecurePolicy(SecureFlagPolicy secureFlagPolicy) {
        int i = oOOO0O0O.o00oo000.OooO0O0.OooOoo0(secureFlagPolicy, DxDJysLV5r.eyd3OXAZgV(this.composeView)) ? this.params.flags | 8192 : this.params.flags & -8193;
        WindowManager.LayoutParams layoutParams = this.params;
        layoutParams.flags = i;
        ((OooO00o) this.popupLayoutHelper).Wja3o2vx62(this.windowManager, this, layoutParams);
    }

    public final void HISPj7KHQ7(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-857613600);
        getContent().invoke(dxDJysLV5r, 0);
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new PopupLayout$Content$4(this, i));
        }
    }

    public final void OooO() {
        C1488OyIbF7L6XB r0;
        C1490SJowARcXwM sJowARcXwM = this.parentBounds;
        if (sJowARcXwM != null && (r0 = m214getPopupContentSizebOM6tXw()) != null) {
            long DxDJysLV5r = r0.DxDJysLV5r();
            Rect rect = this.previousWindowVisibleFrame;
            oOOO0O0O.o000O00.SJowARcXwM sJowARcXwM2 = this.popupLayoutHelper;
            View view = this.composeView;
            ((OooO00o) sJowARcXwM2).getClass();
            C8255OooO0o0.OooOOO0(view, "composeView");
            C8255OooO0o0.OooOOO0(rect, "outRect");
            view.getWindowVisibleDisplayFrame(rect);
            C1490SJowARcXwM sJowARcXwM3 = new C1490SJowARcXwM(rect.left, rect.top, rect.right, rect.bottom);
            long eyd3OXAZgV = C9591OooOO0o.eyd3OXAZgV(sJowARcXwM3.R7N8DF4OVS(), sJowARcXwM3.Wja3o2vx62());
            long HISPj7KHQ7 = this.positionProvider.HISPj7KHQ7(sJowARcXwM, eyd3OXAZgV, this.parentLayoutDirection, DxDJysLV5r);
            WindowManager.LayoutParams layoutParams = this.params;
            int i = C1492cWbN6pumKk.HISPj7KHQ7;
            layoutParams.x = (int) (HISPj7KHQ7 >> 32);
            layoutParams.y = (int) (HISPj7KHQ7 & 4294967295L);
            if (this.properties.DxDJysLV5r()) {
                this.popupLayoutHelper.HISPj7KHQ7((int) (eyd3OXAZgV >> 32), this, (int) (eyd3OXAZgV & 4294967295L));
            }
            ((OooO00o) this.popupLayoutHelper).Wja3o2vx62(this.windowManager, this, this.params);
        }
    }

    public final void OooO0O0() {
        ViewTreeLifecycleOwner.set(this, (LifecycleOwner) null);
        this.windowManager.removeViewImmediate(this);
    }

    public final void OooO0OO() {
        int[] iArr = this.locationOnScreen;
        int i = iArr[0];
        int i2 = iArr[1];
        this.composeView.getLocationOnScreen(iArr);
        int[] iArr2 = this.locationOnScreen;
        if (i != iArr2[0] || i2 != iArr2[1]) {
            OooO0oO();
        }
    }

    public final void OooO0Oo(C3057OyIbF7L6XB oyIbF7L6XB, androidx.compose.runtime.internal.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "parent");
        setParentCompositionContext(oyIbF7L6XB);
        setContent(hISPj7KHQ7);
        this.shouldCreateCompositionOnAttachedToWindow = true;
    }

    public final void OooO0o(Function0 function0, OooO0OO oooO0OO, String str, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(oooO0OO, "properties");
        C8255OooO0o0.OooOOO0(str, "testTag");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        this.onDismissRequest = function0;
        this.properties = oooO0OO;
        this.testTag = str;
        setIsFocusable(oooO0OO.BsUTWEAMAI());
        setSecurePolicy(oooO0OO.R7N8DF4OVS());
        setClippingEnabled(oooO0OO.HISPj7KHQ7());
        int i = cWbN6pumKk.HISPj7KHQ7[layoutDirection.ordinal()];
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
        C1174OooO0Oo parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            long OooOO0O = ((R7N8DF4OVS) parentLayoutCoordinates).OooOO0O();
            long Oooo0o0 = Wja3o2vx62.Oooo0o0(parentLayoutCoordinates);
            long HISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7(C8275HISPj7KHQ7.OoooOO0(eyd3OXAZgV.R7N8DF4OVS(Oooo0o0)), C8275HISPj7KHQ7.OoooOO0(eyd3OXAZgV.cWbN6pumKk(Oooo0o0)));
            int i = C1492cWbN6pumKk.HISPj7KHQ7;
            int i2 = (int) (HISPj7KHQ7 >> 32);
            int i3 = (int) (HISPj7KHQ7 & 4294967295L);
            C1490SJowARcXwM sJowARcXwM = new C1490SJowARcXwM(i2, i3, ((int) (OooOO0O >> 32)) + i2, ((int) (OooOO0O & 4294967295L)) + i3);
            if (!sJowARcXwM.equals(this.parentBounds)) {
                this.parentBounds = sJowARcXwM;
                OooO();
            }
        }
    }

    public final void OooO0oo(R7N8DF4OVS r7n8df4ovs) {
        setParentLayoutCoordinates(r7n8df4ovs);
        OooO0oO();
    }

    public final void R7N8DF4OVS(int i, int i2, int i3, int i4, boolean z) {
        super.R7N8DF4OVS(i, i2, i3, i4, z);
        View childAt = getChildAt(0);
        if (childAt != null) {
            this.params.width = childAt.getMeasuredWidth();
            this.params.height = childAt.getMeasuredHeight();
            ((OooO00o) this.popupLayoutHelper).Wja3o2vx62(this.windowManager, this, this.params);
        }
    }

    public final void cWbN6pumKk(int i, int i2) {
        if (this.properties.cWbN6pumKk()) {
            super.cWbN6pumKk(i, i2);
        } else {
            super.cWbN6pumKk(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
        }
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        C8255OooO0o0.OooOOO0(keyEvent, NotificationCompat.CATEGORY_EVENT);
        if (keyEvent.getKeyCode() == 4 && this.properties.Wja3o2vx62()) {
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

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.params;
    }

    public final LayoutDirection getParentLayoutDirection() {
        return this.parentLayoutDirection;
    }

    /* renamed from: getPopupContentSize-bOM6tXw  reason: not valid java name */
    public final C1488OyIbF7L6XB m214getPopupContentSizebOM6tXw() {
        return (C1488OyIbF7L6XB) this.popupContentSize$delegate.getValue();
    }

    public final OooO0O0 getPositionProvider() {
        return this.positionProvider;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    public HISPj7KHQ7 getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.testTag;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.properties.eyd3OXAZgV()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= ((float) getWidth()) || motionEvent.getY() < 0.0f || motionEvent.getY() >= ((float) getHeight()))) {
            Function0<Unit> function0 = this.onDismissRequest;
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        } else if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        } else {
            Function0<Unit> function02 = this.onDismissRequest;
            if (function02 != null) {
                function02.invoke();
            }
            return true;
        }
    }

    public void setLayoutDirection(int i) {
    }

    public final void setParentLayoutDirection(LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "<set-?>");
        this.parentLayoutDirection = layoutDirection;
    }

    /* renamed from: setPopupContentSize-fhxjrPA  reason: not valid java name */
    public final void m215setPopupContentSizefhxjrPA(C1488OyIbF7L6XB oyIbF7L6XB) {
        this.popupContentSize$delegate.setValue(oyIbF7L6XB);
    }

    public final void setPositionProvider(OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<set-?>");
        this.positionProvider = oooO0O0;
    }

    public final void setTestTag(String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.testTag = str;
    }
}
