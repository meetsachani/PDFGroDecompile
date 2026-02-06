package androidx.lifecycle.compose;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.coroutines.EmptyCoroutineContext;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

public final class FlowExtKt {
    public static final <T> o00000O collectAsStateWithLifecycle(C8501OooooOo oooooOo, LifecycleOwner lifecycleOwner, Lifecycle.State state, C9869SJowARcXwM sJowARcXwM, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(743249048);
        if ((i2 & 1) != 0) {
            lifecycleOwner = (LifecycleOwner) dxDJysLV5r.OooOOOO(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
        }
        if ((i2 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        Lifecycle.State state2 = state;
        if ((i2 & 4) != 0) {
            sJowARcXwM = EmptyCoroutineContext.INSTANCE;
        }
        int i3 = i << 3;
        C8501OooooOo oooooOo2 = oooooOo;
        o00000O collectAsStateWithLifecycle = collectAsStateWithLifecycle((C8507R7N8DF4OVS) oooooOo2, oooooOo.getValue(), lifecycleOwner.getLifecycle(), state2, sJowARcXwM, (C3061cWbN6pumKk) dxDJysLV5r, (i & 14) | (i3 & 7168) | (i3 & 57344), 0);
        dxDJysLV5r.OooOo(false);
        return collectAsStateWithLifecycle;
    }

    public static final <T> o00000O collectAsStateWithLifecycle(C8501OooooOo oooooOo, Lifecycle lifecycle, Lifecycle.State state, C9869SJowARcXwM sJowARcXwM, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1858162195);
        if ((i2 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        Lifecycle.State state2 = state;
        if ((i2 & 4) != 0) {
            sJowARcXwM = EmptyCoroutineContext.INSTANCE;
        }
        C9869SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        int i3 = i << 3;
        o00000O collectAsStateWithLifecycle = collectAsStateWithLifecycle((C8507R7N8DF4OVS) oooooOo, oooooOo.getValue(), lifecycle, state2, sJowARcXwM2, (C3061cWbN6pumKk) dxDJysLV5r, (i & 14) | (i3 & 896) | (i3 & 7168) | (i3 & 57344), 0);
        dxDJysLV5r.OooOo(false);
        return collectAsStateWithLifecycle;
    }

    public static final <T> o00000O collectAsStateWithLifecycle(C8507R7N8DF4OVS r7n8df4ovs, T t, LifecycleOwner lifecycleOwner, Lifecycle.State state, C9869SJowARcXwM sJowARcXwM, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1485997211);
        if ((i2 & 2) != 0) {
            lifecycleOwner = (LifecycleOwner) dxDJysLV5r.OooOOOO(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
        }
        if ((i2 & 4) != 0) {
            state = Lifecycle.State.STARTED;
        }
        Lifecycle.State state2 = state;
        if ((i2 & 8) != 0) {
            sJowARcXwM = EmptyCoroutineContext.INSTANCE;
        }
        C8507R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        T t2 = t;
        o00000O collectAsStateWithLifecycle = collectAsStateWithLifecycle(r7n8df4ovs2, t2, lifecycleOwner.getLifecycle(), state2, sJowARcXwM, (C3061cWbN6pumKk) dxDJysLV5r, (i & 14) | (((i >> 3) & 8) << 3) | (i & 112) | (i & 7168) | (57344 & i), 0);
        dxDJysLV5r.OooOo(false);
        return collectAsStateWithLifecycle;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v11, resolved type: androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1} */
    /* JADX WARNING: type inference failed for: r13v5 */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004f, code lost:
        if (r13 == oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()) goto L_0x0051;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> oOOO0O0O.o00oO0o.o00000O collectAsStateWithLifecycle(oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS r7, T r8, androidx.lifecycle.Lifecycle r9, androidx.lifecycle.Lifecycle.State r10, oOOO0O0O.oOo00OoO.C9869SJowARcXwM r11, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r12, int r13, int r14) {
        /*
            androidx.compose.runtime.DxDJysLV5r r12 = (androidx.compose.runtime.DxDJysLV5r) r12
            r0 = 1977777920(0x75e27f00, float:5.742358E32)
            r12.o0ooOO0(r0)
            r0 = r14 & 4
            if (r0 == 0) goto L_0x000e
            androidx.lifecycle.Lifecycle$State r10 = androidx.lifecycle.Lifecycle.State.STARTED
        L_0x000e:
            r2 = r10
            r10 = r14 & 8
            if (r10 == 0) goto L_0x0015
            kotlin.coroutines.EmptyCoroutineContext r11 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
        L_0x0015:
            r3 = r11
            java.lang.Object[] r10 = new java.lang.Object[]{r7, r9, r2, r3}
            r11 = 710004817(0x2a51d051, float:1.8635203E-13)
            r12.o0ooOO0(r11)
            boolean r11 = r12.OooO(r9)
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r14 = r14 ^ 3072(0xc00, float:4.305E-42)
            r0 = 2048(0x800, float:2.87E-42)
            r6 = 0
            if (r14 <= r0) goto L_0x0033
            boolean r14 = r12.OooO0oO(r2)
            if (r14 != 0) goto L_0x0037
        L_0x0033:
            r13 = r13 & 3072(0xc00, float:4.305E-42)
            if (r13 != r0) goto L_0x0039
        L_0x0037:
            r13 = 1
            goto L_0x003a
        L_0x0039:
            r13 = r6
        L_0x003a:
            r11 = r11 | r13
            boolean r13 = r12.OooO(r3)
            r11 = r11 | r13
            boolean r13 = r12.OooO(r7)
            r11 = r11 | r13
            java.lang.Object r13 = r12.OooooOo()
            if (r11 != 0) goto L_0x0051
            java.lang.Object r11 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r13 != r11) goto L_0x005d
        L_0x0051:
            androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1 r13 = new androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1
            r5 = 0
            r0 = r13
            r1 = r9
            r4 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r12.o000000(r13)
        L_0x005d:
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.OooOo(r6)
            oOOO0O0O.o00oO0o.Oooo0oO r7 = androidx.compose.runtime.BsUTWEAMAI.SJowARcXwM(r8, r10, r13, r12)
            r12.OooOo(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(oOOO0O0O.oO0oOoo0.R7N8DF4OVS, java.lang.Object, androidx.lifecycle.Lifecycle, androidx.lifecycle.Lifecycle$State, oOOO0O0O.oOo00OoO.SJowARcXwM, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):oOOO0O0O.o00oO0o.o00000O");
    }
}
