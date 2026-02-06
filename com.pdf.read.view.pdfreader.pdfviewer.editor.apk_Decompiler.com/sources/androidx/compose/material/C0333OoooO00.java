package androidx.compose.material;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.Wja3o2vx62;
import androidx.compose.runtime.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OyIbF7L6XB;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.C7023OooO0oo;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.OooooO0.C0910OooO0O0;
import oOOO0O0O.o00Ooo.C2589OoooOOO;
import oOOO0O0O.o00Ooo.C2599Oooooo;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: androidx.compose.material.OoooO00  reason: case insensitive filesystem */
public class C0333OoooO00 {
    /* access modifiers changed from: private */
    public final C3036Oooo0oO absoluteOffset;
    private final C3036Oooo0oO anchors$delegate;
    private final C0832DxDJysLV5r animationSpec;
    /* access modifiers changed from: private */
    public final C3036Oooo0oO animationTarget;
    private final Function1<Object, Boolean> confirmStateChange;
    private final C3036Oooo0oO currentValue$delegate;
    private final C0910OooO0O0 draggableState;
    private final C3036Oooo0oO isAnimationRunning$delegate;
    private final C8507R7N8DF4OVS latestNonEmptyAnchorsFlow = new C7023OooO0oo(new OyIbF7L6XB(BsUTWEAMAI.OooO0O0(new SwipeableState$latestNonEmptyAnchorsFlow$1(this)), 6));
    private float maxBound = Float.POSITIVE_INFINITY;
    private float minBound = Float.NEGATIVE_INFINITY;
    /* access modifiers changed from: private */
    public final C3036Oooo0oO offsetState;
    /* access modifiers changed from: private */
    public final C3036Oooo0oO overflowState;
    private final C3036Oooo0oO resistance$delegate;
    private final C3036Oooo0oO thresholds$delegate;
    private final C3036Oooo0oO velocityThreshold$delegate;

    public C0333OoooO00(Object obj, C0832DxDJysLV5r dxDJysLV5r, Function1 function1) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "animationSpec");
        C8255OooO0o0.OooOOO0(function1, "confirmStateChange");
        this.animationSpec = dxDJysLV5r;
        this.confirmStateChange = function1;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.currentValue$delegate = BsUTWEAMAI.cWbN6pumKk(obj, oooo00o);
        this.isAnimationRunning$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.FALSE, oooo00o);
        Float valueOf = Float.valueOf(0.0f);
        this.offsetState = BsUTWEAMAI.cWbN6pumKk(valueOf, oooo00o);
        this.overflowState = BsUTWEAMAI.cWbN6pumKk(valueOf, oooo00o);
        this.absoluteOffset = BsUTWEAMAI.cWbN6pumKk(valueOf, oooo00o);
        this.animationTarget = BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.anchors$delegate = BsUTWEAMAI.cWbN6pumKk(HISPj7KHQ7.BsUTWEAMAI(), oooo00o);
        this.thresholds$delegate = BsUTWEAMAI.cWbN6pumKk(SwipeableState$thresholds$2.INSTANCE, oooo00o);
        this.velocityThreshold$delegate = BsUTWEAMAI.cWbN6pumKk(valueOf, oooo00o);
        this.resistance$delegate = BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.draggableState = new Wja3o2vx62(new SwipeableState$draggableState$1(this));
    }

    public static final void BsUTWEAMAI(C0333OoooO00 ooooO00, boolean z) {
        ooooO00.isAnimationRunning$delegate.setValue(Boolean.valueOf(z));
    }

    public final C2589OoooOOO OooO() {
        return (C2589OoooOOO) this.resistance$delegate.getValue();
    }

    public final Map OooO00o() {
        return (Map) this.anchors$delegate.getValue();
    }

    public final C0832DxDJysLV5r OooO0O0() {
        return this.animationSpec;
    }

    public final Function1 OooO0OO() {
        return this.confirmStateChange;
    }

    public final Object OooO0Oo() {
        return this.currentValue$delegate.getValue();
    }

    public final float OooO0o() {
        return this.maxBound;
    }

    public final C0910OooO0O0 OooO0o0() {
        return this.draggableState;
    }

    public final float OooO0oO() {
        return this.minBound;
    }

    public final C3036Oooo0oO OooO0oo() {
        return this.offsetState;
    }

    public final Object OooOO0() {
        float f;
        Float f2 = (Float) this.animationTarget.getValue();
        if (f2 != null) {
            f = f2.floatValue();
        } else {
            float floatValue = ((Number) this.offsetState.getValue()).floatValue();
            Float OooO0Oo = DxDJysLV5r.OooO0Oo(this.currentValue$delegate.getValue(), OooO00o());
            f = DxDJysLV5r.OooO0OO(floatValue, OooO0Oo != null ? OooO0Oo.floatValue() : ((Number) this.offsetState.getValue()).floatValue(), OooO00o().keySet(), OooOO0O(), 0.0f, Float.POSITIVE_INFINITY);
        }
        Object obj = OooO00o().get(Float.valueOf(f));
        return obj == null ? this.currentValue$delegate.getValue() : obj;
    }

    public final Function2 OooOO0O() {
        return (Function2) this.thresholds$delegate.getValue();
    }

    public final float OooOO0o() {
        return ((Number) this.velocityThreshold$delegate.getValue()).floatValue();
    }

    public final float OooOOO(float f) {
        float Oooo = C6676OooO0o.Oooo(((Number) this.absoluteOffset.getValue()).floatValue() + f, this.minBound, this.maxBound) - ((Number) this.absoluteOffset.getValue()).floatValue();
        if (Math.abs(Oooo) > 0.0f) {
            this.draggableState.Wja3o2vx62(Oooo);
        }
        return Oooo;
    }

    public final boolean OooOOO0() {
        return ((Boolean) this.isAnimationRunning$delegate.getValue()).booleanValue();
    }

    public final Object OooOOOO(float f, C9872eyd3OXAZgV eyd3oxazgv) {
        Object collect = this.latestNonEmptyAnchorsFlow.collect(new C2599Oooooo(this, f), eyd3oxazgv);
        return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:17|18|19|83|84|(1:86)(1:87)|(1:89)(4:90|91|94|95)) */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0053, code lost:
        r13 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0054, code lost:
        r0 = r2;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:83:0x021b */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0234 A[Catch:{ all -> 0x0053 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0235 A[Catch:{ all -> 0x0053 }] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0239 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x023a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOOOo(java.util.Map r11, java.util.Map r12, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof androidx.compose.material.SwipeableState$processNewAnchors$1
            if (r0 == 0) goto L_0x0013
            r0 = r13
            androidx.compose.material.SwipeableState$processNewAnchors$1 r0 = (androidx.compose.material.SwipeableState$processNewAnchors$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.material.SwipeableState$processNewAnchors$1 r0 = new androidx.compose.material.SwipeableState$processNewAnchors$1
            r0.<init>(r10, r13)
        L_0x0018:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x005b
            if (r2 == r6) goto L_0x0057
            if (r2 == r5) goto L_0x0044
            if (r2 != r4) goto L_0x003c
            float r11 = r0.F$0
            java.lang.Object r12 = r0.L$1
            java.util.Map r12 = (java.util.Map) r12
            java.lang.Object r0 = r0.L$0
            androidx.compose.material.OoooO00 r0 = (androidx.compose.material.C0333OoooO00) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)     // Catch:{ all -> 0x0039 }
            goto L_0x023b
        L_0x0039:
            r13 = move-exception
            goto L_0x026e
        L_0x003c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0044:
            float r11 = r0.F$0
            java.lang.Object r12 = r0.L$1
            java.util.Map r12 = (java.util.Map) r12
            java.lang.Object r2 = r0.L$0
            androidx.compose.material.OoooO00 r2 = (androidx.compose.material.C0333OoooO00) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)     // Catch:{ CancellationException -> 0x021b }
            goto L_0x01e3
        L_0x0053:
            r13 = move-exception
            r0 = r2
            goto L_0x026e
        L_0x0057:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x00b1
        L_0x005b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            boolean r13 = r11.isEmpty()
            if (r13 == 0) goto L_0x00c0
            java.util.Set r11 = r12.keySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.lang.Float r11 = oOOO0O0O.oO0oO0.OooOO0.o0000OOO(r11)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)
            float r11 = r11.floatValue()
            r10.minBound = r11
            java.util.Set r11 = r12.keySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.lang.Float r11 = oOOO0O0O.oO0oO0.OooOO0.o0000OO(r11)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)
            float r11 = r11.floatValue()
            r10.maxBound = r11
            oOOO0O0O.o00oO0o.Oooo0oO r11 = r10.currentValue$delegate
            java.lang.Object r11 = r11.getValue()
            java.lang.Float r11 = androidx.compose.material.DxDJysLV5r.OooO0Oo(r11, r12)
            if (r11 == 0) goto L_0x00b4
            float r11 = r11.floatValue()
            r0.label = r6
            oOOO0O0O.OooooO0.OooO0O0 r12 = r10.draggableState
            androidx.compose.material.SwipeableState$snapInternalToOffset$2 r13 = new androidx.compose.material.SwipeableState$snapInternalToOffset$2
            r13.<init>(r11, r10, r3)
            androidx.compose.foundation.MutatePriority r11 = androidx.compose.foundation.MutatePriority.Default
            java.lang.Object r11 = r12.HISPj7KHQ7(r11, r13, r0)
            if (r11 != r1) goto L_0x00ac
            goto L_0x00ae
        L_0x00ac:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        L_0x00ae:
            if (r11 != r1) goto L_0x00b1
            return r1
        L_0x00b1:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x00b4:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "The initial value must have an associated anchor."
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L_0x00c0:
            boolean r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r12, r11)
            if (r13 != 0) goto L_0x02a1
            r13 = -8388608(0xffffffffff800000, float:-Infinity)
            r10.minBound = r13
            r13 = 2139095040(0x7f800000, float:Infinity)
            r10.maxBound = r13
            oOOO0O0O.o00oO0o.Oooo0oO r13 = r10.animationTarget
            java.lang.Object r13 = r13.getValue()
            java.lang.Float r13 = (java.lang.Float) r13
            if (r13 == 0) goto L_0x0142
            java.lang.Object r11 = r11.get(r13)
            java.lang.Float r11 = androidx.compose.material.DxDJysLV5r.OooO0Oo(r11, r12)
            if (r11 == 0) goto L_0x00e8
            float r11 = r11.floatValue()
            goto L_0x01d1
        L_0x00e8:
            java.util.Set r11 = r12.keySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r2 = r11.iterator()
            boolean r11 = r2.hasNext()
            if (r11 != 0) goto L_0x00fa
            r11 = r3
            goto L_0x0137
        L_0x00fa:
            java.lang.Object r11 = r2.next()
            boolean r6 = r2.hasNext()
            if (r6 != 0) goto L_0x0105
            goto L_0x0137
        L_0x0105:
            r6 = r11
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            float r7 = r13.floatValue()
            float r6 = r6 - r7
            float r6 = java.lang.Math.abs(r6)
        L_0x0115:
            java.lang.Object r7 = r2.next()
            r8 = r7
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            float r9 = r13.floatValue()
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            int r9 = java.lang.Float.compare(r6, r8)
            if (r9 <= 0) goto L_0x0131
            r11 = r7
            r6 = r8
        L_0x0131:
            boolean r7 = r2.hasNext()
            if (r7 != 0) goto L_0x0115
        L_0x0137:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)
            java.lang.Number r11 = (java.lang.Number) r11
            float r11 = r11.floatValue()
            goto L_0x01d1
        L_0x0142:
            oOOO0O0O.o00oO0o.Oooo0oO r13 = r10.offsetState
            java.lang.Object r13 = r13.getValue()
            java.lang.Object r11 = r11.get(r13)
            oOOO0O0O.o00oO0o.Oooo0oO r13 = r10.currentValue$delegate
            java.lang.Object r13 = r13.getValue()
            boolean r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r13)
            if (r13 == 0) goto L_0x015e
            oOOO0O0O.o00oO0o.Oooo0oO r11 = r10.currentValue$delegate
            java.lang.Object r11 = r11.getValue()
        L_0x015e:
            java.lang.Float r11 = androidx.compose.material.DxDJysLV5r.OooO0Oo(r11, r12)
            if (r11 == 0) goto L_0x0169
            float r11 = r11.floatValue()
            goto L_0x01d1
        L_0x0169:
            java.util.Set r11 = r12.keySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            boolean r13 = r11.hasNext()
            if (r13 != 0) goto L_0x017b
            r13 = r3
            goto L_0x01c8
        L_0x017b:
            java.lang.Object r13 = r11.next()
            boolean r2 = r11.hasNext()
            if (r2 != 0) goto L_0x0186
            goto L_0x01c8
        L_0x0186:
            r2 = r13
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            oOOO0O0O.o00oO0o.Oooo0oO r6 = r10.offsetState
            java.lang.Object r6 = r6.getValue()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            float r2 = r2 - r6
            float r2 = java.lang.Math.abs(r2)
        L_0x019e:
            java.lang.Object r6 = r11.next()
            r7 = r6
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            oOOO0O0O.o00oO0o.Oooo0oO r8 = r10.offsetState
            java.lang.Object r8 = r8.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            float r7 = r7 - r8
            float r7 = java.lang.Math.abs(r7)
            int r8 = java.lang.Float.compare(r2, r7)
            if (r8 <= 0) goto L_0x01c2
            r13 = r6
            r2 = r7
        L_0x01c2:
            boolean r6 = r11.hasNext()
            if (r6 != 0) goto L_0x019e
        L_0x01c8:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r13)
            java.lang.Number r13 = (java.lang.Number) r13
            float r11 = r13.floatValue()
        L_0x01d1:
            oOOO0O0O.Ooooo00.DxDJysLV5r r13 = r10.animationSpec     // Catch:{ CancellationException -> 0x021a, all -> 0x0217 }
            r0.L$0 = r10     // Catch:{ CancellationException -> 0x021a, all -> 0x0217 }
            r0.L$1 = r12     // Catch:{ CancellationException -> 0x021a, all -> 0x0217 }
            r0.F$0 = r11     // Catch:{ CancellationException -> 0x021a, all -> 0x0217 }
            r0.label = r5     // Catch:{ CancellationException -> 0x021a, all -> 0x0217 }
            java.lang.Object r13 = r10.R7N8DF4OVS(r11, r13, r0)     // Catch:{ CancellationException -> 0x021a, all -> 0x0217 }
            if (r13 != r1) goto L_0x01e2
            return r1
        L_0x01e2:
            r2 = r10
        L_0x01e3:
            java.lang.Float r13 = new java.lang.Float
            r13.<init>(r11)
            java.lang.Object r11 = kotlin.collections.HISPj7KHQ7.R7N8DF4OVS(r13, r12)
            r2.OooOOo(r11)
            java.util.Set r11 = r12.keySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.lang.Float r11 = oOOO0O0O.oO0oO0.OooOO0.o0000OOO(r11)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)
            float r11 = r11.floatValue()
            r2.minBound = r11
            java.util.Set r11 = r12.keySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.lang.Float r11 = oOOO0O0O.oO0oO0.OooOO0.o0000OO(r11)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)
            float r11 = r11.floatValue()
            r2.maxBound = r11
            goto L_0x02a1
        L_0x0217:
            r13 = move-exception
            r0 = r10
            goto L_0x026e
        L_0x021a:
            r2 = r10
        L_0x021b:
            r0.L$0 = r2     // Catch:{ all -> 0x0053 }
            r0.L$1 = r12     // Catch:{ all -> 0x0053 }
            r0.F$0 = r11     // Catch:{ all -> 0x0053 }
            r0.label = r4     // Catch:{ all -> 0x0053 }
            oOOO0O0O.OooooO0.OooO0O0 r13 = r2.draggableState     // Catch:{ all -> 0x0053 }
            androidx.compose.material.SwipeableState$snapInternalToOffset$2 r4 = new androidx.compose.material.SwipeableState$snapInternalToOffset$2     // Catch:{ all -> 0x0053 }
            r4.<init>(r11, r2, r3)     // Catch:{ all -> 0x0053 }
            androidx.compose.foundation.MutatePriority r3 = androidx.compose.foundation.MutatePriority.Default     // Catch:{ all -> 0x0053 }
            java.lang.Object r13 = r13.HISPj7KHQ7(r3, r4, r0)     // Catch:{ all -> 0x0053 }
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED     // Catch:{ all -> 0x0053 }
            if (r13 != r0) goto L_0x0235
            goto L_0x0237
        L_0x0235:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0053 }
        L_0x0237:
            if (r13 != r1) goto L_0x023a
            return r1
        L_0x023a:
            r0 = r2
        L_0x023b:
            java.lang.Float r13 = new java.lang.Float
            r13.<init>(r11)
            java.lang.Object r11 = kotlin.collections.HISPj7KHQ7.R7N8DF4OVS(r13, r12)
            r0.OooOOo(r11)
            java.util.Set r11 = r12.keySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.lang.Float r11 = oOOO0O0O.oO0oO0.OooOO0.o0000OOO(r11)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)
            float r11 = r11.floatValue()
            r0.minBound = r11
            java.util.Set r11 = r12.keySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.lang.Float r11 = oOOO0O0O.oO0oO0.OooOO0.o0000OO(r11)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)
            float r11 = r11.floatValue()
            r0.maxBound = r11
            goto L_0x02a1
        L_0x026e:
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r11)
            java.lang.Object r11 = kotlin.collections.HISPj7KHQ7.R7N8DF4OVS(r1, r12)
            r0.OooOOo(r11)
            java.util.Set r11 = r12.keySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.lang.Float r11 = oOOO0O0O.oO0oO0.OooOO0.o0000OOO(r11)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)
            float r11 = r11.floatValue()
            r0.minBound = r11
            java.util.Set r11 = r12.keySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.lang.Float r11 = oOOO0O0O.oO0oO0.OooOO0.o0000OO(r11)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)
            float r11 = r11.floatValue()
            r0.maxBound = r11
            throw r13
        L_0x02a1:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0333OoooO00.OooOOOo(java.util.Map, java.util.Map, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void OooOOo(Object obj) {
        this.currentValue$delegate.setValue(obj);
    }

    public final void OooOOo0(Map map) {
        C8255OooO0o0.OooOOO0(map, "<set-?>");
        this.anchors$delegate.setValue(map);
    }

    public final void OooOOoo(C2589OoooOOO ooooOOO) {
        this.resistance$delegate.setValue(ooooOOO);
    }

    public final void OooOo0(float f) {
        this.velocityThreshold$delegate.setValue(Float.valueOf(f));
    }

    public final void OooOo00(Function2 function2) {
        this.thresholds$delegate.setValue(function2);
    }

    public final void OyIbF7L6XB(Map map) {
        C8255OooO0o0.OooOOO0(map, "newAnchors");
        if (OooO00o().isEmpty()) {
            Float OooO0Oo = DxDJysLV5r.OooO0Oo(this.currentValue$delegate.getValue(), map);
            if (OooO0Oo != null) {
                this.offsetState.setValue(OooO0Oo);
                this.absoluteOffset.setValue(OooO0Oo);
                return;
            }
            throw new IllegalArgumentException("The initial value must have an associated anchor.".toString());
        }
    }

    public final Object R7N8DF4OVS(float f, C0832DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV eyd3oxazgv) {
        Object HISPj7KHQ7 = this.draggableState.HISPj7KHQ7(MutatePriority.Default, new SwipeableState$animateInternalToOffset$2(this, f, dxDJysLV5r, (C9872eyd3OXAZgV<? super SwipeableState$animateInternalToOffset$2>) null), eyd3oxazgv);
        return HISPj7KHQ7 == CoroutineSingletons.COROUTINE_SUSPENDED ? HISPj7KHQ7 : Unit.INSTANCE;
    }

    public final Object cWbN6pumKk(Object obj, C0832DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV eyd3oxazgv) {
        Object collect = this.latestNonEmptyAnchorsFlow.collect(new C0330Oooo0oo(obj, this, dxDJysLV5r), eyd3oxazgv);
        return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
    }
}
