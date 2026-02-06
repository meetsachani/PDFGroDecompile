package coil.intercept;

import java.util.List;
import oOOO0O0O.o00oOOOo.C3114Wja3o2vx62;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.o00oOo0O.OooO0O0;
import oOOO0O0O.o00oOo0o.C3153cWbN6pumKk;
import oOOO0O0O.o0oOOo.R7N8DF4OVS;

public final class Wja3o2vx62 implements C3114Wja3o2vx62 {
    private final R7N8DF4OVS eventListener;
    private final int index;
    private final C3139OyIbF7L6XB initialRequest;
    private final List<HISPj7KHQ7> interceptors;
    private final boolean isPlaceholderCached;
    private final C3139OyIbF7L6XB request;
    private final C3153cWbN6pumKk size;

    public Wja3o2vx62(C3139OyIbF7L6XB oyIbF7L6XB, List list, int i, C3139OyIbF7L6XB oyIbF7L6XB2, C3153cWbN6pumKk cwbn6pumkk, R7N8DF4OVS r7n8df4ovs, boolean z) {
        this.initialRequest = oyIbF7L6XB;
        this.interceptors = list;
        this.index = i;
        this.request = oyIbF7L6XB2;
        this.size = cwbn6pumkk;
        this.eventListener = r7n8df4ovs;
        this.isPlaceholderCached = z;
    }

    public final boolean BsUTWEAMAI() {
        return this.isPlaceholderCached;
    }

    public final C3153cWbN6pumKk DxDJysLV5r() {
        return this.size;
    }

    public final void HISPj7KHQ7(C3139OyIbF7L6XB oyIbF7L6XB, HISPj7KHQ7 hISPj7KHQ7) {
        if (oyIbF7L6XB.OooO0OO() != this.initialRequest.OooO0OO()) {
            throw new IllegalStateException(("Interceptor '" + hISPj7KHQ7 + "' cannot modify the request's context.").toString());
        } else if (oyIbF7L6XB.OooO0Oo() == OooO0O0.HISPj7KHQ7) {
            throw new IllegalStateException(("Interceptor '" + hISPj7KHQ7 + "' cannot set the request's data to null.").toString());
        } else if (oyIbF7L6XB.OooOooO() != this.initialRequest.OooOooO()) {
            throw new IllegalStateException(("Interceptor '" + hISPj7KHQ7 + "' cannot modify the request's target.").toString());
        } else if (oyIbF7L6XB.OooOOo0() != this.initialRequest.OooOOo0()) {
            throw new IllegalStateException(("Interceptor '" + hISPj7KHQ7 + "' cannot modify the request's lifecycle.").toString());
        } else if (oyIbF7L6XB.OooOoo0() != this.initialRequest.OooOoo0()) {
            throw new IllegalStateException(("Interceptor '" + hISPj7KHQ7 + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object R7N8DF4OVS(oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB r14, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof coil.intercept.RealInterceptorChain$proceed$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            coil.intercept.RealInterceptorChain$proceed$1 r0 = (coil.intercept.RealInterceptorChain$proceed$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            coil.intercept.RealInterceptorChain$proceed$1 r0 = new coil.intercept.RealInterceptorChain$proceed$1
            r0.<init>(r13, r15)
        L_0x0018:
            java.lang.Object r15 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r14 = r0.L$1
            coil.intercept.HISPj7KHQ7 r14 = (coil.intercept.HISPj7KHQ7) r14
            java.lang.Object r0 = r0.L$0
            coil.intercept.Wja3o2vx62 r0 = (coil.intercept.Wja3o2vx62) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            goto L_0x007a
        L_0x002f:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            int r15 = r13.index
            if (r15 <= 0) goto L_0x004a
            java.util.List<coil.intercept.HISPj7KHQ7> r2 = r13.interceptors
            int r15 = r15 - r3
            java.lang.Object r15 = r2.get(r15)
            coil.intercept.HISPj7KHQ7 r15 = (coil.intercept.HISPj7KHQ7) r15
            r13.HISPj7KHQ7(r14, r15)
        L_0x004a:
            java.util.List<coil.intercept.HISPj7KHQ7> r15 = r13.interceptors
            int r2 = r13.index
            java.lang.Object r15 = r15.get(r2)
            coil.intercept.HISPj7KHQ7 r15 = (coil.intercept.HISPj7KHQ7) r15
            int r2 = r13.index
            int r7 = r2 + 1
            oOOO0O0O.o00oOo0o.cWbN6pumKk r9 = r13.size
            coil.intercept.Wja3o2vx62 r2 = new coil.intercept.Wja3o2vx62
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r5 = r13.initialRequest
            java.util.List<coil.intercept.HISPj7KHQ7> r6 = r13.interceptors
            oOOO0O0O.o0oOOo.R7N8DF4OVS r10 = r13.eventListener
            boolean r11 = r13.isPlaceholderCached
            r4 = r2
            r8 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r0.L$0 = r13
            r0.L$1 = r15
            r0.label = r3
            java.lang.Object r14 = r15.BsUTWEAMAI(r2, r0)
            if (r14 != r1) goto L_0x0076
            return r1
        L_0x0076:
            r0 = r13
            r12 = r15
            r15 = r14
            r14 = r12
        L_0x007a:
            oOOO0O0O.o00oOo0O.OooO00o r15 = (oOOO0O0O.o00oOo0O.C3134OooO00o) r15
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r1 = r15.Wja3o2vx62()
            r0.HISPj7KHQ7(r1, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.Wja3o2vx62.R7N8DF4OVS(oOOO0O0O.o00oOo0O.OyIbF7L6XB, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final R7N8DF4OVS Wja3o2vx62() {
        return this.eventListener;
    }

    public final C3139OyIbF7L6XB eyd3OXAZgV() {
        return this.request;
    }
}
