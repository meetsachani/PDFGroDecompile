package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEventPass;
import java.util.List;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$LongRef;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o000OO.OooO0O0;
import oOOO0O0O.o000OO.OooO0o;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {823}, m = "awaitHorizontalDragOrCancellation-rnUCldI")
final class DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1(C9872eyd3OXAZgV<? super DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        int i2 = BsUTWEAMAI.HISPj7KHQ7;
        int i3 = i - Integer.MIN_VALUE;
        this.label = i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i3 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            throw null;
        } else if (i3 == 1) {
            Ref$LongRef ref$LongRef = (Ref$LongRef) this.L$1;
            oOOO0O0O.o000OO.Wja3o2vx62 wja3o2vx62 = (oOOO0O0O.o000OO.Wja3o2vx62) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            do {
                OooO0O0 oooO0O0 = (OooO0O0) obj;
                List Wja3o2vx62 = oooO0O0.Wja3o2vx62();
                int size = Wja3o2vx62.size();
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        obj2 = null;
                        break;
                    }
                    obj2 = Wja3o2vx62.get(i5);
                    if (OooO0o.HISPj7KHQ7(((C1415OooO0oO) obj2).DxDJysLV5r(), ref$LongRef.element)) {
                        break;
                    }
                    i5++;
                }
                C1415OooO0oO oooO0oO = (C1415OooO0oO) obj2;
                if (oooO0oO == null) {
                    oooO0oO = null;
                } else {
                    if (C4651Wja3o2vx62.OooO(oooO0oO)) {
                        List Wja3o2vx622 = oooO0O0.Wja3o2vx62();
                        int size2 = Wja3o2vx622.size();
                        while (true) {
                            if (i4 >= size2) {
                                obj3 = null;
                                break;
                            }
                            obj3 = Wja3o2vx622.get(i4);
                            if (((C1415OooO0oO) obj3).R7N8DF4OVS()) {
                                break;
                            }
                            i4++;
                        }
                        C1415OooO0oO oooO0oO2 = (C1415OooO0oO) obj3;
                        if (oooO0oO2 != null) {
                            ref$LongRef.element = oooO0oO2.DxDJysLV5r();
                        }
                    } else {
                        if (eyd3OXAZgV.R7N8DF4OVS(C4651Wja3o2vx62.OoooO0O(oooO0oO, true)) == 0.0f) {
                            i4 = 1;
                        }
                        if ((i4 ^ 1) != 0) {
                        }
                    }
                    this.L$0 = wja3o2vx62;
                    this.L$1 = ref$LongRef;
                    this.label = 1;
                    obj = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) wja3o2vx62).Wja3o2vx62(PointerEventPass.Main, this);
                }
                if (oooO0oO == null || oooO0oO.OooO0OO()) {
                    return null;
                }
                return oooO0oO;
            } while (obj != coroutineSingletons);
            return coroutineSingletons;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
