package coil.intercept;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oOOOo.C3113HISPj7KHQ7;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o0oOOo.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "coil.intercept.EngineInterceptor$transform$3", f = "EngineInterceptor.kt", l = {242}, m = "invokeSuspend")
final class EngineInterceptor$transform$3 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super C3113HISPj7KHQ7>, Object> {
    final /* synthetic */ R7N8DF4OVS $eventListener;
    final /* synthetic */ OooO0OO $options;
    final /* synthetic */ C3139OyIbF7L6XB $request;
    final /* synthetic */ C3113HISPj7KHQ7 $result;
    final /* synthetic */ List<Object> $transformations;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$transform$3(HISPj7KHQ7 hISPj7KHQ7, C3113HISPj7KHQ7 hISPj7KHQ72, OooO0OO oooO0OO, List<Object> list, R7N8DF4OVS r7n8df4ovs, C3139OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super EngineInterceptor$transform$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
        this.$result = hISPj7KHQ72;
        this.$options = oooO0OO;
        this.$transformations = list;
        this.$eventListener = r7n8df4ovs;
        this.$request = oyIbF7L6XB;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        EngineInterceptor$transform$3 engineInterceptor$transform$3 = new EngineInterceptor$transform$3(this.this$0, this.$result, this.$options, this.$transformations, this.$eventListener, this.$request, eyd3oxazgv);
        engineInterceptor$transform$3.L$0 = obj;
        return engineInterceptor$transform$3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x005b, code lost:
        if (oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo00(oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.DxDJysLV5r(), r3) != false) goto L_0x0072;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r6.label
            r1 = 1
            if (r0 == 0) goto L_0x002b
            if (r0 != r1) goto L_0x0023
            int r0 = r6.I$1
            int r2 = r6.I$0
            java.lang.Object r3 = r6.L$2
            oOOO0O0O.o00oOo0O.OooO0OO r3 = (oOOO0O0O.o00oOo0O.OooO0OO) r3
            java.lang.Object r4 = r6.L$1
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r6.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r5 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r5)
            int r2 = r2 + r1
            goto L_0x0080
        L_0x0023:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x002b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r7 = r6.L$0
            r5 = r7
            oOOO0O0O.oO0oOoO0.OooOo0 r5 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r5
            coil.intercept.HISPj7KHQ7 r7 = r6.this$0
            oOOO0O0O.o00oOOOo.HISPj7KHQ7 r0 = r6.$result
            android.graphics.drawable.Drawable r0 = r0.DxDJysLV5r()
            oOOO0O0O.o00oOo0O.OooO0OO r2 = r6.$options
            r7.getClass()
            boolean r7 = r0 instanceof android.graphics.drawable.BitmapDrawable
            if (r7 == 0) goto L_0x005e
            r7 = r0
            android.graphics.drawable.BitmapDrawable r7 = (android.graphics.drawable.BitmapDrawable) r7
            android.graphics.Bitmap r7 = r7.getBitmap()
            android.graphics.Bitmap$Config r3 = r7.getConfig()
            if (r3 != 0) goto L_0x0053
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
        L_0x0053:
            android.graphics.Bitmap$Config[] r4 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.DxDJysLV5r()
            boolean r3 = oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo00(r4, r3)
            if (r3 == 0) goto L_0x005e
            goto L_0x0072
        L_0x005e:
            android.graphics.Bitmap$Config r7 = r2.BsUTWEAMAI()
            oOOO0O0O.o00oOo0o.cWbN6pumKk r3 = r2.OooO0Oo()
            coil.size.Scale r4 = r2.OooO0OO()
            boolean r2 = r2.Wja3o2vx62()
            android.graphics.Bitmap r7 = oOOO0O0O.o00oOoOO.C3168SJowARcXwM.HISPj7KHQ7(r0, r7, r3, r4, r2)
        L_0x0072:
            oOOO0O0O.o0oOOo.R7N8DF4OVS r0 = r6.$eventListener
            r0.getClass()
            java.util.List<java.lang.Object> r4 = r6.$transformations
            oOOO0O0O.o00oOo0O.OooO0OO r3 = r6.$options
            int r0 = r4.size()
            r2 = 0
        L_0x0080:
            if (r2 < r0) goto L_0x009d
            oOOO0O0O.o0oOOo.R7N8DF4OVS r0 = r6.$eventListener
            r0.getClass()
            oOOO0O0O.o00oOOOo.HISPj7KHQ7 r0 = r6.$result
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r1 = r6.$request
            android.content.Context r1 = r1.OooO0OO()
            android.content.res.Resources r1 = r1.getResources()
            android.graphics.drawable.BitmapDrawable r2 = new android.graphics.drawable.BitmapDrawable
            r2.<init>(r1, r7)
            oOOO0O0O.o00oOOOo.HISPj7KHQ7 r7 = oOOO0O0O.o00oOOOo.C3113HISPj7KHQ7.HISPj7KHQ7(r0, r2)
            return r7
        L_0x009d:
            java.lang.Object r7 = r4.get(r2)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r7)
            r3.getClass()
            r6.L$0 = r5
            r6.L$1 = r4
            r6.L$2 = r3
            r6.I$0 = r2
            r6.I$1 = r0
            r6.label = r1
            r7 = 0
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.EngineInterceptor$transform$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super C3113HISPj7KHQ7> eyd3oxazgv) {
        return ((EngineInterceptor$transform$3) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
