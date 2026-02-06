package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.content.res.Resources;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6938OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6940OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.DECKt$DEC$2$1", f = "DEC.kt", l = {35}, m = "invokeSuspend")
public final class f$b extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6705b;
    public final /* synthetic */ Function0<Unit> c;
    public final /* synthetic */ eyd3OXAZgV d;

    public static final class a extends Lambda implements Function2<oOOO0O0O.o00000OO.eyd3OXAZgV, oOOO0O0O.o00000OO.eyd3OXAZgV, Unit> {
        public final /* synthetic */ Function0<Unit> a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ eyd3OXAZgV f6706b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, eyd3OXAZgV eyd3oxazgv) {
            super(2);
            this.a = function0;
            this.f6706b = eyd3oxazgv;
        }

        public final void a(long j, long j2) {
            Unit unit;
            Function0<Unit> function0 = this.a;
            if (function0 != null) {
                function0.invoke();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                eyd3OXAZgV eyd3oxazgv = this.f6706b;
                R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(((float) ((int) oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(j))) / Resources.getSystem().getDisplayMetrics().density, ((float) ((int) oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(j))) / Resources.getSystem().getDisplayMetrics().density);
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) eyd3oxazgv;
                String str = hISPj7KHQ7.o0000OO0.DxDJysLV5r;
                if (str != null) {
                    Wja3o2vx62 wja3o2vx62 = hISPj7KHQ7.o0000Oo0;
                    wja3o2vx62.getClass();
                    List list = (List) wja3o2vx62.Wja3o2vx62;
                    if (list != null) {
                        C6938OooO0o0.SJowARcXwM((C6940OooO0oo) wja3o2vx62.R7N8DF4OVS, list, ((SJowARcXwM) ((cWbN6pumKk) wja3o2vx62.BsUTWEAMAI)).eyd3OXAZgV(), (OyIbF7L6XB) wja3o2vx62.HISPj7KHQ7, r7n8df4ovs);
                        wja3o2vx62.Wja3o2vx62 = null;
                    }
                    ((C6920OooOOOo) hISPj7KHQ7.o0000OO).HISPj7KHQ7(str);
                    kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(hISPj7KHQ7.o0000OOO, (C9869SJowARcXwM) null, (CoroutineStart) null, new c$a(hISPj7KHQ7, b.ClickThrough, (C9872eyd3OXAZgV<? super c$a>) null), 3);
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((oOOO0O0O.o00000OO.eyd3OXAZgV) obj).OooO0OO(), ((oOOO0O0O.o00000OO.eyd3OXAZgV) obj2).OooO0OO());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f$b(Function0<Unit> function0, eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super f$b> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.c = function0;
        this.d = eyd3oxazgv;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull OooOOOO oooOOOO, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((f$b) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        f$b f_b = new f$b(this.c, this.d, eyd3oxazgv);
        f_b.f6705b = obj;
        return f_b;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            a aVar = new a(this.c, this.d);
            this.a = 1;
            if (oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0O0((OooOOOO) this.f6705b, aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
