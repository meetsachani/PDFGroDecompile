package androidx.compose.animation.core;

import androidx.compose.runtime.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.Ooooo00.C0857OooOoO;
import oOOO0O0O.Ooooo00.C0859OooOoOO;
import oOOO0O0O.Ooooo00.C0867Oooo0O0;
import oOOO0O0O.Ooooo00.C0880OyIbF7L6XB;
import oOOO0O0O.Ooooo00.Oooo0;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 {
    private final C0857OooOoO defaultSpringSpec;
    private final C0831BsUTWEAMAI internalState;
    private final C3036Oooo0oO isRunning$delegate;
    private Object lowerBound;
    private C0880OyIbF7L6XB lowerBoundVector;
    private final R7N8DF4OVS mutatorMutex = new R7N8DF4OVS();
    private final C0880OyIbF7L6XB negativeInfinityBounds;
    private final C0880OyIbF7L6XB positiveInfinityBounds;
    private final C3036Oooo0oO targetValue$delegate;
    private final Oooo0 typeConverter;
    private Object upperBound;
    private C0880OyIbF7L6XB upperBoundVector;
    private final Object visibilityThreshold;

    public HISPj7KHQ7(Object obj, Oooo0 oooo0, Object obj2) {
        C8255OooO0o0.OooOOO0(oooo0, "typeConverter");
        this.typeConverter = oooo0;
        this.visibilityThreshold = obj2;
        this.internalState = new C0831BsUTWEAMAI(oooo0, obj, (C0880OyIbF7L6XB) null, 60);
        Boolean bool = Boolean.FALSE;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.isRunning$delegate = BsUTWEAMAI.cWbN6pumKk(bool, oooo00o);
        this.targetValue$delegate = BsUTWEAMAI.cWbN6pumKk(obj, oooo00o);
        this.defaultSpringSpec = new C0857OooOoO(obj2, 3);
        C0880OyIbF7L6XB oyIbF7L6XB = (C0880OyIbF7L6XB) ((C0867Oooo0O0) oooo0).Wja3o2vx62().invoke(obj);
        int Wja3o2vx62 = oyIbF7L6XB.Wja3o2vx62();
        for (int i = 0; i < Wja3o2vx62; i++) {
            oyIbF7L6XB.BsUTWEAMAI(Float.NEGATIVE_INFINITY, i);
        }
        this.negativeInfinityBounds = oyIbF7L6XB;
        C0880OyIbF7L6XB oyIbF7L6XB2 = (C0880OyIbF7L6XB) ((C0867Oooo0O0) this.typeConverter).Wja3o2vx62().invoke(obj);
        int Wja3o2vx622 = oyIbF7L6XB2.Wja3o2vx62();
        for (int i2 = 0; i2 < Wja3o2vx622; i2++) {
            oyIbF7L6XB2.BsUTWEAMAI(Float.POSITIVE_INFINITY, i2);
        }
        this.positiveInfinityBounds = oyIbF7L6XB2;
        this.lowerBoundVector = oyIbF7L6XB;
        this.upperBoundVector = oyIbF7L6XB2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.Float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: java.lang.Float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.Float} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object BsUTWEAMAI(androidx.compose.animation.core.HISPj7KHQ7 r6, java.lang.Object r7, oOOO0O0O.Ooooo00.C0832DxDJysLV5r r8, java.lang.Float r9, kotlin.jvm.functions.Function1 r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11, int r12) {
        /*
            r0 = r12 & 2
            if (r0 == 0) goto L_0x0006
            oOOO0O0O.Ooooo00.OooOoO r8 = r6.defaultSpringSpec
        L_0x0006:
            r2 = r8
            r8 = r12 & 4
            if (r8 == 0) goto L_0x001d
            oOOO0O0O.Ooooo00.Oooo0 r8 = r6.typeConverter
            oOOO0O0O.Ooooo00.Oooo0O0 r8 = (oOOO0O0O.Ooooo00.C0867Oooo0O0) r8
            kotlin.jvm.functions.Function1 r8 = r8.HISPj7KHQ7()
            oOOO0O0O.Ooooo00.BsUTWEAMAI r9 = r6.internalState
            oOOO0O0O.Ooooo00.OyIbF7L6XB r9 = r9.R7N8DF4OVS()
            java.lang.Object r9 = r8.invoke(r9)
        L_0x001d:
            r3 = r9
            r8 = r12 & 8
            if (r8 == 0) goto L_0x0023
            r10 = 0
        L_0x0023:
            r4 = r10
            r0 = r6
            r1 = r7
            r5 = r11
            java.lang.Object r6 = r0.DxDJysLV5r(r1, r2, r3, r4, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.HISPj7KHQ7.BsUTWEAMAI(androidx.compose.animation.core.HISPj7KHQ7, java.lang.Object, oOOO0O0O.Ooooo00.DxDJysLV5r, java.lang.Float, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV, int):java.lang.Object");
    }

    public static final Object HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, Object obj) {
        if (C8255OooO0o0.OooO0o(hISPj7KHQ7.lowerBoundVector, hISPj7KHQ7.negativeInfinityBounds) && C8255OooO0o0.OooO0o(hISPj7KHQ7.upperBoundVector, hISPj7KHQ7.positiveInfinityBounds)) {
            return obj;
        }
        C0880OyIbF7L6XB oyIbF7L6XB = (C0880OyIbF7L6XB) ((C0867Oooo0O0) hISPj7KHQ7.typeConverter).Wja3o2vx62().invoke(obj);
        int Wja3o2vx62 = oyIbF7L6XB.Wja3o2vx62();
        boolean z = false;
        for (int i = 0; i < Wja3o2vx62; i++) {
            if (oyIbF7L6XB.HISPj7KHQ7(i) < hISPj7KHQ7.lowerBoundVector.HISPj7KHQ7(i) || oyIbF7L6XB.HISPj7KHQ7(i) > hISPj7KHQ7.upperBoundVector.HISPj7KHQ7(i)) {
                oyIbF7L6XB.BsUTWEAMAI(C6676OooO0o.Oooo(oyIbF7L6XB.HISPj7KHQ7(i), hISPj7KHQ7.lowerBoundVector.HISPj7KHQ7(i), hISPj7KHQ7.upperBoundVector.HISPj7KHQ7(i)), i);
                z = true;
            }
        }
        return z ? ((C0867Oooo0O0) hISPj7KHQ7.typeConverter).HISPj7KHQ7().invoke(oyIbF7L6XB) : obj;
    }

    public static final void Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7) {
        C0831BsUTWEAMAI bsUTWEAMAI = hISPj7KHQ7.internalState;
        bsUTWEAMAI.R7N8DF4OVS().DxDJysLV5r();
        bsUTWEAMAI.OooO00o(Long.MIN_VALUE);
        hISPj7KHQ7.OooO0OO(false);
    }

    public static final void eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, Object obj) {
        hISPj7KHQ7.targetValue$delegate.setValue(obj);
    }

    public final Object DxDJysLV5r(Object obj, C0832DxDJysLV5r dxDJysLV5r, Object obj2, Function1 function1, C9872eyd3OXAZgV eyd3oxazgv) {
        Object value = this.internalState.getValue();
        Oooo0 oooo0 = this.typeConverter;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "animationSpec");
        C8255OooO0o0.OooOOO0(oooo0, "typeConverter");
        return R7N8DF4OVS.DxDJysLV5r(this.mutatorMutex, new Animatable$runAnimation$2(this, obj2, new C0859OooOoOO(dxDJysLV5r, oooo0, value, obj, (C0880OyIbF7L6XB) ((C0867Oooo0O0) oooo0).Wja3o2vx62().invoke(obj2)), this.internalState.eyd3OXAZgV(), function1, (C9872eyd3OXAZgV<? super Animatable$runAnimation$2>) null), eyd3oxazgv);
    }

    public final Object OooO00o() {
        return this.internalState.getValue();
    }

    public final boolean OooO0O0() {
        return ((Boolean) this.isRunning$delegate.getValue()).booleanValue();
    }

    public final void OooO0OO(boolean z) {
        this.isRunning$delegate.setValue(Boolean.valueOf(z));
    }

    public final Object OooO0Oo(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        Object DxDJysLV5r = R7N8DF4OVS.DxDJysLV5r(this.mutatorMutex, new Animatable$snapTo$2(this, obj, (C9872eyd3OXAZgV<? super Animatable$snapTo$2>) null), eyd3oxazgv);
        return DxDJysLV5r == CoroutineSingletons.COROUTINE_SUSPENDED ? DxDJysLV5r : Unit.INSTANCE;
    }

    public final Object OooO0o0(C9872eyd3OXAZgV eyd3oxazgv) {
        Object DxDJysLV5r = R7N8DF4OVS.DxDJysLV5r(this.mutatorMutex, new Animatable$stop$2(this, (C9872eyd3OXAZgV<? super Animatable$stop$2>) null), eyd3oxazgv);
        return DxDJysLV5r == CoroutineSingletons.COROUTINE_SUSPENDED ? DxDJysLV5r : Unit.INSTANCE;
    }

    public final Oooo0 OyIbF7L6XB() {
        return this.typeConverter;
    }

    public final C0831BsUTWEAMAI R7N8DF4OVS() {
        return this.internalState;
    }

    public final Object SJowARcXwM() {
        return this.targetValue$delegate.getValue();
    }

    public final C0831BsUTWEAMAI cWbN6pumKk() {
        return this.internalState;
    }
}
