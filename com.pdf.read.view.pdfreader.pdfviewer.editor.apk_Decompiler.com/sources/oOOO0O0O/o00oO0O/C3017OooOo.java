package oOOO0O0O.o00oO0o;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.OooO00o;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8358OooOOO0;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

/* renamed from: oOOO0O0O.o00oO0o.OooOo  reason: case insensitive filesystem */
public abstract class C3017OooOo {
    private static final String DisposableEffectNoParamError = "DisposableEffect must provide one or more 'key' parameters that define the identity of the DisposableEffect and determine when its previous effect should be disposed and a new effect started for the new key.";
    /* access modifiers changed from: private */
    public static final C3018OooOo0 InternalDisposableEffectScope = new Object();
    private static final String LaunchedEffectNoParamError = "LaunchedEffect must provide one or more 'key' parameters that define the identity of the LaunchedEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    public static final void BsUTWEAMAI(Object obj, Function2 function2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        C9869SJowARcXwM Oooo00o = dxDJysLV5r.Oooo00o();
        boolean OooO0oO = dxDJysLV5r.OooO0oO(obj);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new OooO00o(Oooo00o, function2);
            dxDJysLV5r.o000000(OooooOo);
        }
        OooO00o oooO00o = (OooO00o) OooooOo;
    }

    public static final void DxDJysLV5r(Object obj, Object obj2, Function2 function2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        C9869SJowARcXwM Oooo00o = dxDJysLV5r.Oooo00o();
        boolean OooO0oO = dxDJysLV5r.OooO0oO(obj) | dxDJysLV5r.OooO0oO(obj2);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new OooO00o(Oooo00o, function2);
            dxDJysLV5r.o000000(OooooOo);
        }
        OooO00o oooO00o = (OooO00o) OooooOo;
    }

    public static final void HISPj7KHQ7(Object obj, Object obj2, Function1 function1, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        boolean OooO0oO = dxDJysLV5r.OooO0oO(obj) | dxDJysLV5r.OooO0oO(obj2);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new C3016OooOOoo(function1);
            dxDJysLV5r.o000000(OooooOo);
        }
        C3016OooOOoo oooOOoo = (C3016OooOOoo) OooooOo;
    }

    public static final void R7N8DF4OVS(Object[] objArr, Function2 function2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        C9869SJowARcXwM Oooo00o = dxDJysLV5r.Oooo00o();
        boolean z = false;
        for (Object OooO0oO : Arrays.copyOf(objArr, objArr.length)) {
            z |= dxDJysLV5r.OooO0oO(OooO0oO);
        }
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (z || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            dxDJysLV5r.o000000(new OooO00o(Oooo00o, function2));
        }
    }

    public static final C8577R7N8DF4OVS SJowARcXwM(C9869SJowARcXwM sJowARcXwM, C3061cWbN6pumKk cwbn6pumkk) {
        C8362OooOOo0 oooOOo0 = C8362OooOOo0.o0000OO;
        if (sJowARcXwM.get(oooOOo0) != null) {
            C8397Ooooo00 eyd3OXAZgV = SJowARcXwM.eyd3OXAZgV();
            eyd3OXAZgV.OoooOOO(new C8358OooOOO0(false, new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job")));
            return C6887OooO0oo.HISPj7KHQ7(eyd3OXAZgV);
        }
        C9869SJowARcXwM Oooo00o = ((DxDJysLV5r) cwbn6pumkk).Oooo00o();
        return C6887OooO0oo.HISPj7KHQ7(Oooo00o.plus(new C8397Ooooo00((C8395OoooOoO) Oooo00o.get(oooOOo0))).plus(sJowARcXwM));
    }

    public static final void Wja3o2vx62(Object obj, Function1 function1, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        boolean OooO0oO = dxDJysLV5r.OooO0oO(obj);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new C3016OooOOoo(function1);
            dxDJysLV5r.o000000(OooooOo);
        }
        C3016OooOOoo oooOOoo = (C3016OooOOoo) OooooOo;
    }

    public static final void eyd3OXAZgV(Object obj, Object obj2, Object obj3, Function2 function2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        C9869SJowARcXwM Oooo00o = dxDJysLV5r.Oooo00o();
        boolean OooO0oO = dxDJysLV5r.OooO0oO(obj) | dxDJysLV5r.OooO0oO(obj2) | dxDJysLV5r.OooO0oO(obj3);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new OooO00o(Oooo00o, function2);
            dxDJysLV5r.o000000(OooooOo);
        }
        OooO00o oooO00o = (OooO00o) OooooOo;
    }
}
