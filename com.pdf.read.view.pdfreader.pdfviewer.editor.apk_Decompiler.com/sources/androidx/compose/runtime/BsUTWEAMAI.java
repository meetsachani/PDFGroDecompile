package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3020OooOo0O;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0O0O00;
import oOOO0O0O.o00oO0o.o0OO00O;
import oOOO0O0O.o00oO0o.oo0o0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8493OoooOOo;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class BsUTWEAMAI {
    public static final SJowARcXwM BsUTWEAMAI(Function0 function0) {
        int i = o0O0O00.HISPj7KHQ7;
        return new SJowARcXwM(function0);
    }

    public static C3020OooOo0O DxDJysLV5r(Function0 function0) {
        return new C3020OooOo0O(C3031Oooo00o.o0000Oo, function0);
    }

    public static final void HISPj7KHQ7(C3046OoooOoO ooooOoO, Function2 function2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-1350970552);
        dxDJysLV5r.o00ooo(ooooOoO);
        function2.invoke(dxDJysLV5r, Integer.valueOf((i >> 3) & 14));
        dxDJysLV5r.OooOoO();
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new CompositionLocalKt$CompositionLocalProvider$2(ooooOoO, function2, i));
        }
    }

    public static final void OooO00o(Object obj, Function2 function2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        if (dxDJysLV5r.Oooo() || !C8255OooO0o0.OooO0o(dxDJysLV5r.OooooOo(), obj)) {
            dxDJysLV5r.o000000(obj);
            dxDJysLV5r.OooO0O0(obj, function2);
        }
    }

    public static final C8493OoooOOo OooO0O0(Function0 function0) {
        return new C8493OoooOOo(new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(function0, (C9872eyd3OXAZgV<? super SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1>) null));
    }

    public static final C3036Oooo0oO OyIbF7L6XB(Object obj, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = cWbN6pumKk(obj, C3031Oooo00o.o0000Oo);
            dxDJysLV5r.o000000(OooooOo);
        }
        C3036Oooo0oO oooo0oO = (C3036Oooo0oO) OooooOo;
        oooo0oO.setValue(obj);
        return oooo0oO;
    }

    public static final void R7N8DF4OVS(Function1 function1, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        if (dxDJysLV5r.Oooo()) {
            dxDJysLV5r.OooO0O0(Unit.INSTANCE, new Updater$init$1(function1));
        }
    }

    public static final C3036Oooo0oO SJowARcXwM(Object obj, Object[] objArr, Function2 function2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = cWbN6pumKk(obj, C3031Oooo00o.o0000Oo);
            dxDJysLV5r.o000000(OooooOo);
        }
        C3036Oooo0oO oooo0oO = (C3036Oooo0oO) OooooOo;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        boolean OooO = dxDJysLV5r.OooO(function2);
        Object OooooOo2 = dxDJysLV5r.OooooOo();
        if (OooO || OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo2 = new SnapshotStateKt__ProduceStateKt$produceState$5$1(function2, oooo0oO, (C9872eyd3OXAZgV<? super SnapshotStateKt__ProduceStateKt$produceState$5$1>) null);
            dxDJysLV5r.o000000(OooooOo2);
        }
        C3017OooOo.R7N8DF4OVS(copyOf, (Function2) OooooOo2, dxDJysLV5r);
        return oooo0oO;
    }

    public static final void Wja3o2vx62(C3046OoooOoO[] ooooOoOArr, Function2 function2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-1390796515);
        dxDJysLV5r.oo000o(ooooOoOArr);
        function2.invoke(dxDJysLV5r, Integer.valueOf((i >> 3) & 14));
        dxDJysLV5r.OooOoOO();
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new CompositionLocalKt$CompositionLocalProvider$1(ooooOoOArr, function2, i));
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.compose.runtime.ParcelableSnapshotMutableState, oOOO0O0O.o00oO0o.o0OO00O] */
    public static final ParcelableSnapshotMutableState cWbN6pumKk(Object obj, oo0o0Oo oo0o0oo) {
        int i = HISPj7KHQ7.HISPj7KHQ7;
        return new o0OO00O(obj, oo0o0oo);
    }

    public static final C3036Oooo0oO eyd3OXAZgV(C8501OooooOo oooooOo, C3061cWbN6pumKk cwbn6pumkk, int i) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        Object value = oooooOo.getValue();
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        boolean OooO = dxDJysLV5r.OooO(emptyCoroutineContext) | dxDJysLV5r.OooO(oooooOo);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1(emptyCoroutineContext, oooooOo, (C9872eyd3OXAZgV<? super SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1>) null);
            dxDJysLV5r.o000000(OooooOo);
        }
        Function2 function2 = (Function2) OooooOo;
        Object OooooOo2 = dxDJysLV5r.OooooOo();
        if (OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo2 = cWbN6pumKk(value, C3031Oooo00o.o0000Oo);
            dxDJysLV5r.o000000(OooooOo2);
        }
        C3036Oooo0oO oooo0oO = (C3036Oooo0oO) OooooOo2;
        boolean OooO2 = dxDJysLV5r.OooO(function2);
        Object OooooOo3 = dxDJysLV5r.OooooOo();
        if (OooO2 || OooooOo3 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo3 = new SnapshotStateKt__ProduceStateKt$produceState$3$1(function2, oooo0oO, (C9872eyd3OXAZgV<? super SnapshotStateKt__ProduceStateKt$produceState$3$1>) null);
            dxDJysLV5r.o000000(OooooOo3);
        }
        C3017OooOo.DxDJysLV5r(oooooOo, emptyCoroutineContext, (Function2) OooooOo3, dxDJysLV5r);
        return oooo0oO;
    }
}
