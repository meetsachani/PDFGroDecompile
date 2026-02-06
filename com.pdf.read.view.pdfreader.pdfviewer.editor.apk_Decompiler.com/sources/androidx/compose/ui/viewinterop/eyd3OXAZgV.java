package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.input.nestedscroll.HISPj7KHQ7;
import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.compose.ui.platform.OooOO0O;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000O0O.Wja3o2vx62;
import oOOO0O0O.o0000Oo0.C1248OoooO;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1493eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1525OooOo0O;
import oOOO0O0O.o000Oooo.OooOo00;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3002OooO0Oo;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class eyd3OXAZgV extends ViewGroup implements OooOo00 {
    private C1491Wja3o2vx62 density;
    /* access modifiers changed from: private */
    public final HISPj7KHQ7 dispatcher;
    /* access modifiers changed from: private */
    public boolean hasUpdateBlock;
    private int lastHeightMeasureSpec;
    private int lastWidthMeasureSpec;
    private final BsUTWEAMAI layoutNode;
    private LifecycleOwner lifecycleOwner;
    private final int[] location;
    private OooO0O0 modifier;
    private final C1525OooOo0O nestedScrollingParentHelper;
    /* access modifiers changed from: private */
    public final Function1<eyd3OXAZgV, Unit> onCommitAffectingUpdate;
    private Function1<? super C1491Wja3o2vx62, Unit> onDensityChanged;
    private Function1<? super OooO0O0, Unit> onModifierChanged;
    private Function1<? super Boolean, Unit> onRequestDisallowInterceptTouchEvent;
    /* access modifiers changed from: private */
    public final Function0<Unit> runUpdate;
    private SJowARcXwM savedStateRegistryOwner;
    /* access modifiers changed from: private */
    public final androidx.compose.runtime.snapshots.BsUTWEAMAI snapshotObserver;
    private Function0<Unit> update;
    private View view;

    /* JADX WARNING: type inference failed for: r3v10, types: [oOOO0O0O.o000Oooo.OooOo0O, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(Context context, C3002OooO0Oo oooO0Oo, HISPj7KHQ7 hISPj7KHQ7) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "dispatcher");
        this.dispatcher = hISPj7KHQ7;
        if (oooO0Oo != null) {
            int i = OooOO0O.HISPj7KHQ7;
            setTag(R.id.androidx_compose_ui_view_composition_context, oooO0Oo);
        }
        setSaveFromParentEnabled(false);
        this.update = AndroidViewHolder$update$1.INSTANCE;
        this.modifier = OyIbF7L6XB.o0000OO0;
        this.density = new C1493eyd3OXAZgV(1.0f, 1.0f);
        this.snapshotObserver = new androidx.compose.runtime.snapshots.BsUTWEAMAI(new AndroidViewHolder$snapshotObserver$1(this));
        this.onCommitAffectingUpdate = new AndroidViewHolder$onCommitAffectingUpdate$1(this);
        this.runUpdate = new AndroidViewHolder$runUpdate$1(this);
        this.location = new int[2];
        this.lastWidthMeasureSpec = Integer.MIN_VALUE;
        this.lastHeightMeasureSpec = Integer.MIN_VALUE;
        this.nestedScrollingParentHelper = new Object();
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(false);
        OooO0O0 OooOOo = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOo(androidx.compose.ui.draw.HISPj7KHQ7.HISPj7KHQ7(androidx.compose.ui.input.pointer.HISPj7KHQ7.Wja3o2vx62(this), new AndroidViewHolder$layoutNode$1$coreModifier$1(bsUTWEAMAI, this)), new AndroidViewHolder$layoutNode$1$coreModifier$2(this, bsUTWEAMAI));
        bsUTWEAMAI.o00000O0(this.modifier.OoooO0O(OooOOo));
        this.onModifierChanged = new AndroidViewHolder$layoutNode$1$1(bsUTWEAMAI, OooOOo);
        bsUTWEAMAI.o0O0O00(this.density);
        this.onDensityChanged = new AndroidViewHolder$layoutNode$1$2(bsUTWEAMAI);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        bsUTWEAMAI.o00000OO(new AndroidViewHolder$layoutNode$1$3(this, bsUTWEAMAI, ref$ObjectRef));
        bsUTWEAMAI.o00000Oo(new AndroidViewHolder$layoutNode$1$4(this, ref$ObjectRef));
        bsUTWEAMAI.o000000o(new HISPj7KHQ7(this, bsUTWEAMAI));
        this.layoutNode = bsUTWEAMAI;
    }

    public static final int OooO0OO(eyd3OXAZgV eyd3oxazgv, int i, int i2, int i3) {
        eyd3oxazgv.getClass();
        return (i3 >= 0 || i == i2) ? View.MeasureSpec.makeMeasureSpec(C6676OooO0o.OoooO00(i3, i, i2), 1073741824) : (i3 != -2 || i2 == Integer.MAX_VALUE) ? (i3 != -1 || i2 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i2, 1073741824) : View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
    }

    public final void BsUTWEAMAI(View view2, int i, int i2, int i3, int i4, int i5) {
        C8255OooO0o0.OooOOO0(view2, "target");
        if (isNestedScrollingEnabled()) {
            float f = (float) i;
            float f2 = (float) -1;
            this.dispatcher.Wja3o2vx62(i5 == 0 ? Wja3o2vx62.Drag : Wja3o2vx62.Fling, oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(f * f2, ((float) i2) * f2), oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(((float) i3) * f2, ((float) i4) * f2));
        }
    }

    public final void DxDJysLV5r(View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        C8255OooO0o0.OooOOO0(view2, "target");
        C8255OooO0o0.OooOOO0(iArr, "consumed");
        if (isNestedScrollingEnabled()) {
            float f = (float) i;
            float f2 = (float) -1;
            long Wja3o2vx62 = this.dispatcher.Wja3o2vx62(i5 == 0 ? Wja3o2vx62.Drag : Wja3o2vx62.Fling, oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(f * f2, ((float) i2) * f2), oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(((float) i3) * f2, ((float) i4) * f2));
            iArr[0] = C1248OoooO.HISPj7KHQ7(oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx62));
            iArr[1] = C1248OoooO.HISPj7KHQ7(oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(Wja3o2vx62));
        }
    }

    public final void HISPj7KHQ7(int i, View view2) {
        C8255OooO0o0.OooOOO0(view2, "target");
        this.nestedScrollingParentHelper.BsUTWEAMAI(i);
    }

    public final void OooO0Oo() {
        int i;
        int i2 = this.lastWidthMeasureSpec;
        if (i2 != Integer.MIN_VALUE && (i = this.lastHeightMeasureSpec) != Integer.MIN_VALUE) {
            measure(i2, i);
        }
    }

    public final boolean R7N8DF4OVS(View view2, View view3, int i, int i2) {
        C8255OooO0o0.OooOOO0(view2, "child");
        C8255OooO0o0.OooOOO0(view3, "target");
        return ((i & 2) == 0 && (i & 1) == 0) ? false : true;
    }

    public final void Wja3o2vx62(View view2, View view3, int i, int i2) {
        C8255OooO0o0.OooOOO0(view2, "child");
        C8255OooO0o0.OooOOO0(view3, "target");
        this.nestedScrollingParentHelper.eyd3OXAZgV(i, i2);
    }

    public final void eyd3OXAZgV(View view2, int i, int i2, int[] iArr, int i3) {
        C8255OooO0o0.OooOOO0(view2, "target");
        C8255OooO0o0.OooOOO0(iArr, "consumed");
        if (isNestedScrollingEnabled()) {
            float f = (float) -1;
            long DxDJysLV5r = this.dispatcher.DxDJysLV5r(i3 == 0 ? Wja3o2vx62.Drag : Wja3o2vx62.Fling, oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(((float) i) * f, ((float) i2) * f));
            iArr[0] = C1248OoooO.HISPj7KHQ7(oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(DxDJysLV5r));
            iArr[1] = C1248OoooO.HISPj7KHQ7(oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(DxDJysLV5r));
        }
    }

    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        getLocationInWindow(this.location);
        int[] iArr = this.location;
        int i = iArr[0];
        Region region2 = region;
        region2.op(i, iArr[1], getWidth() + i, getHeight() + this.location[1], Region.Op.DIFFERENCE);
        return true;
    }

    public final C1491Wja3o2vx62 getDensity() {
        return this.density;
    }

    public final BsUTWEAMAI getLayoutNode() {
        return this.layoutNode;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getLayoutParams();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.ViewGroup.LayoutParams getLayoutParams() {
        /*
            r2 = this;
            android.view.View r0 = r2.view
            if (r0 == 0) goto L_0x000a
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            if (r0 != 0) goto L_0x0010
        L_0x000a:
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -1
            r0.<init>(r1, r1)
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.viewinterop.eyd3OXAZgV.getLayoutParams():android.view.ViewGroup$LayoutParams");
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final OooO0O0 getModifier() {
        return this.modifier;
    }

    public int getNestedScrollAxes() {
        return this.nestedScrollingParentHelper.HISPj7KHQ7();
    }

    public final Function1<C1491Wja3o2vx62, Unit> getOnDensityChanged$ui_release() {
        return this.onDensityChanged;
    }

    public final Function1<OooO0O0, Unit> getOnModifierChanged$ui_release() {
        return this.onModifierChanged;
    }

    public final Function1<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.onRequestDisallowInterceptTouchEvent;
    }

    public final SJowARcXwM getSavedStateRegistryOwner() {
        return this.savedStateRegistryOwner;
    }

    public final Function0<Unit> getUpdate() {
        return this.update;
    }

    public final View getView() {
        return this.view;
    }

    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        this.layoutNode.OoooOoo();
        return null;
    }

    public final boolean isNestedScrollingEnabled() {
        View view2 = this.view;
        return view2 != null ? view2.isNestedScrollingEnabled() : super.isNestedScrollingEnabled();
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.snapshotObserver.OooO0o0();
    }

    public final void onDescendantInvalidated(View view2, View view3) {
        C8255OooO0o0.OooOOO0(view2, "child");
        C8255OooO0o0.OooOOO0(view3, "target");
        super.onDescendantInvalidated(view2, view3);
        this.layoutNode.OoooOoo();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.snapshotObserver.OooO0o();
        this.snapshotObserver.OyIbF7L6XB();
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view2 = this.view;
        if (view2 != null) {
            view2.layout(0, 0, i3 - i, i4 - i2);
        }
    }

    public final void onMeasure(int i, int i2) {
        View view2 = this.view;
        if (view2 != null) {
            view2.measure(i, i2);
        }
        View view3 = this.view;
        int i3 = 0;
        int measuredWidth = view3 != null ? view3.getMeasuredWidth() : 0;
        View view4 = this.view;
        if (view4 != null) {
            i3 = view4.getMeasuredHeight();
        }
        setMeasuredDimension(measuredWidth, i3);
        this.lastWidthMeasureSpec = i;
        this.lastHeightMeasureSpec = i2;
    }

    public final boolean onNestedFling(View view2, float f, float f2, boolean z) {
        C8255OooO0o0.OooOOO0(view2, "target");
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.dispatcher.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new AndroidViewHolder$onNestedFling$1(z, this, C6887OooO0oo.eyd3OXAZgV(f * -1.0f, f2 * -1.0f), (C9872eyd3OXAZgV<? super AndroidViewHolder$onNestedFling$1>) null), 3);
        return false;
    }

    public final boolean onNestedPreFling(View view2, float f, float f2) {
        C8255OooO0o0.OooOOO0(view2, "target");
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.dispatcher.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new AndroidViewHolder$onNestedPreFling$1(this, C6887OooO0oo.eyd3OXAZgV(f * -1.0f, f2 * -1.0f), (C9872eyd3OXAZgV<? super AndroidViewHolder$onNestedPreFling$1>) null), 3);
        return false;
    }

    public final void requestDisallowInterceptTouchEvent(boolean z) {
        Function1<? super Boolean, Unit> function1 = this.onRequestDisallowInterceptTouchEvent;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
        if (wja3o2vx62 != this.density) {
            this.density = wja3o2vx62;
            Function1<? super C1491Wja3o2vx62, Unit> function1 = this.onDensityChanged;
            if (function1 != null) {
                function1.invoke(wja3o2vx62);
            }
        }
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner2) {
        if (lifecycleOwner2 != this.lifecycleOwner) {
            this.lifecycleOwner = lifecycleOwner2;
            ViewTreeLifecycleOwner.set(this, lifecycleOwner2);
        }
    }

    public final void setModifier(OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "value");
        if (oooO0O0 != this.modifier) {
            this.modifier = oooO0O0;
            Function1<? super OooO0O0, Unit> function1 = this.onModifierChanged;
            if (function1 != null) {
                function1.invoke(oooO0O0);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(Function1<? super C1491Wja3o2vx62, Unit> function1) {
        this.onDensityChanged = function1;
    }

    public final void setOnModifierChanged$ui_release(Function1<? super OooO0O0, Unit> function1) {
        this.onModifierChanged = function1;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(Function1<? super Boolean, Unit> function1) {
        this.onRequestDisallowInterceptTouchEvent = function1;
    }

    public final void setSavedStateRegistryOwner(SJowARcXwM sJowARcXwM) {
        if (sJowARcXwM != this.savedStateRegistryOwner) {
            this.savedStateRegistryOwner = sJowARcXwM;
            androidx.savedstate.HISPj7KHQ7.Wja3o2vx62(this, sJowARcXwM);
        }
    }

    public final void setUpdate(Function0<Unit> function0) {
        C8255OooO0o0.OooOOO0(function0, "value");
        this.update = function0;
        this.hasUpdateBlock = true;
        this.runUpdate.invoke();
    }

    public final void setView$ui_release(View view2) {
        if (view2 != this.view) {
            this.view = view2;
            removeAllViews();
            if (view2 != null) {
                addView(view2);
                this.runUpdate.invoke();
            }
        }
    }

    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
