package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import com.facebook.login.LoginLogger;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.internal.client_metrics_data.d;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7026OooOOo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2", f = "TemplateWebView.kt", l = {139}, m = "invokeSuspend")
public final class b$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f6533b;
    public final /* synthetic */ DxDJysLV5r c;
    public final /* synthetic */ String d;
    public final /* synthetic */ long e;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2$isLoadOperationTimedOut$1", f = "TemplateWebView.kt", l = {145}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Pair<? extends Boolean, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a>>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ DxDJysLV5r f6534b;

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2$isLoadOperationTimedOut$1$1", f = "TemplateWebView.kt", l = {}, m = "invokeSuspend")
        /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$b$a$a  reason: collision with other inner class name */
        public static final class C0270a extends SuspendLambda implements Function3<Boolean, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a, C9872eyd3OXAZgV<? super Pair<? extends Boolean, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a>>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public /* synthetic */ boolean f6535b;
            public /* synthetic */ Object c;

            public C0270a(C9872eyd3OXAZgV<? super C0270a> eyd3oxazgv) {
                super(3, eyd3oxazgv);
            }

            @Nullable
            public final Object a(boolean z, @Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a aVar, @Nullable C9872eyd3OXAZgV<? super Pair<Boolean, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a>> eyd3oxazgv) {
                C0270a aVar2 = new C0270a(eyd3oxazgv);
                aVar2.f6535b = z;
                aVar2.c = aVar;
                return aVar2.invokeSuspend(Unit.INSTANCE);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a(((Boolean) obj).booleanValue(), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a) obj2, (C9872eyd3OXAZgV) obj3);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.a == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    return new Pair(Boolean.valueOf(this.f6535b), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a) this.c);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2$isLoadOperationTimedOut$1$2", f = "TemplateWebView.kt", l = {}, m = "invokeSuspend")
        public static final class b extends SuspendLambda implements Function2<Pair<? extends Boolean, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a>, C9872eyd3OXAZgV<? super Boolean>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public /* synthetic */ Object f6536b;

            public b(C9872eyd3OXAZgV<? super b> eyd3oxazgv) {
                super(2, eyd3oxazgv);
            }

            @Nullable
            /* renamed from: a */
            public final Object invoke(@NotNull Pair<Boolean, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a> pair, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
                return ((b) create(pair, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                b bVar = new b(eyd3oxazgv);
                bVar.f6536b = obj;
                return bVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.a == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    Pair pair = (Pair) this.f6536b;
                    return Boolean.valueOf(((Boolean) pair.component1()).booleanValue() || ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a) pair.component2()) != null);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6534b = dxDJysLV5r;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Pair<Boolean, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a>> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6534b, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                OyIbF7L6XB oyIbF7L6XB = this.f6534b.o0000OO;
                C7026OooOOo oooOOo = new C7026OooOOo(oyIbF7L6XB.o0000OOo, oyIbF7L6XB.o0000o0, new C0270a((C9872eyd3OXAZgV<? super C0270a>) null));
                b bVar = new b((C9872eyd3OXAZgV<? super b>) null);
                this.a = 1;
                obj = BsUTWEAMAI.OooO00o(oooOOo, bVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$b(DxDJysLV5r dxDJysLV5r, String str, long j, C9872eyd3OXAZgV<? super b$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = dxDJysLV5r;
        this.d = str;
        this.e = j;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
        return ((b$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new b$b(this.c, this.d, this.e, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        SJowARcXwM sJowARcXwM;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.f6533b;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
            SJowARcXwM OooO = HISPj7KHQ7.OooO(d.WebviewLoadAd.b());
            try {
                this.c.loadDataWithBaseURL((String) null, this.d, "text/html", C.UTF8_NAME, (String) null);
                long j = this.e;
                a aVar = new a(this.c, (C9872eyd3OXAZgV<? super a>) null);
                this.a = OooO;
                this.f6533b = 1;
                Object OooO0oO = kotlinx.coroutines.HISPj7KHQ7.OooO0oO(j, aVar, this);
                if (OooO0oO == coroutineSingletons) {
                    return coroutineSingletons;
                }
                sJowARcXwM = OooO;
                obj = OooO0oO;
            } catch (Exception e2) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateWebView", "loadHtml failed to load the provided html", e2, false, 8, (Object) null);
                HISPj7KHQ7 hISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7;
                DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(com.moloco.sdk.internal.client_metrics_data.a.WebviewLoadAd.b());
                c cVar = c.Result;
                dxDJysLV5r.BsUTWEAMAI(cVar.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
                c cVar2 = c.Reason;
                dxDJysLV5r.BsUTWEAMAI(cVar2.b(), "invalid_url");
                HISPj7KHQ7.OooO0oO(dxDJysLV5r);
                OooO.R7N8DF4OVS(cVar.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
                OooO.R7N8DF4OVS(cVar2.b(), "invalid_url");
                HISPj7KHQ7.OooO0oo(OooO);
                return new OooOO0O(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a.WEBVIEW_DATA_WITH_DEFAULT_BASE_URL_ERROR);
            }
        } else if (i == 1) {
            sJowARcXwM = (SJowARcXwM) this.a;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (obj == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateWebView", "Ad failed to load due to timeout", (Throwable) null, false, 12, (Object) null);
            HISPj7KHQ7 hISPj7KHQ73 = HISPj7KHQ7.HISPj7KHQ7;
            DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(com.moloco.sdk.internal.client_metrics_data.a.WebviewLoadAd.b());
            c cVar3 = c.Result;
            dxDJysLV5r2.BsUTWEAMAI(cVar3.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            c cVar4 = c.Reason;
            dxDJysLV5r2.BsUTWEAMAI(cVar4.b(), "timeout_error");
            HISPj7KHQ7.OooO0oO(dxDJysLV5r2);
            sJowARcXwM.R7N8DF4OVS(cVar3.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            sJowARcXwM.R7N8DF4OVS(cVar4.b(), "timeout_error");
            HISPj7KHQ7.OooO0oo(sJowARcXwM);
            return new OooOO0O(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a.WEBVIEW_TIMEOUT_ERROR);
        }
        boolean booleanValue = ((Boolean) this.c.o0000OO.o0000OOo.getValue()).booleanValue();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a aVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a) this.c.o0000OO.o0000o0.getValue();
        if (aVar2 != null) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.error$default(molocoLogger, "TemplateWebView", "Ad failed to load due to unrecoverable error: " + aVar2.name(), (Throwable) null, false, 12, (Object) null);
            HISPj7KHQ7 hISPj7KHQ74 = HISPj7KHQ7.HISPj7KHQ7;
            DxDJysLV5r dxDJysLV5r3 = new DxDJysLV5r(com.moloco.sdk.internal.client_metrics_data.a.WebviewLoadAd.b());
            c cVar5 = c.Result;
            dxDJysLV5r3.BsUTWEAMAI(cVar5.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            c cVar6 = c.Reason;
            dxDJysLV5r3.BsUTWEAMAI(cVar6.b(), aVar2.name());
            HISPj7KHQ7.OooO0oO(dxDJysLV5r3);
            sJowARcXwM.R7N8DF4OVS(cVar5.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            sJowARcXwM.R7N8DF4OVS(cVar6.b(), aVar2.name());
            HISPj7KHQ7.OooO0oo(sJowARcXwM);
            return new OooOO0O(aVar2);
        } else if (booleanValue) {
            HISPj7KHQ7 hISPj7KHQ75 = HISPj7KHQ7.HISPj7KHQ7;
            DxDJysLV5r dxDJysLV5r4 = new DxDJysLV5r(com.moloco.sdk.internal.client_metrics_data.a.WebviewLoadAd.b());
            c cVar7 = c.Result;
            dxDJysLV5r4.BsUTWEAMAI(cVar7.b(), "success");
            HISPj7KHQ7.OooO0oO(dxDJysLV5r4);
            sJowARcXwM.R7N8DF4OVS(cVar7.b(), "success");
            HISPj7KHQ7.OooO0oo(sJowARcXwM);
            return new C6861OooOO0o(Unit.INSTANCE);
        } else {
            HISPj7KHQ7 hISPj7KHQ76 = HISPj7KHQ7.HISPj7KHQ7;
            DxDJysLV5r dxDJysLV5r5 = new DxDJysLV5r(com.moloco.sdk.internal.client_metrics_data.a.WebviewLoadAd.b());
            c cVar8 = c.Result;
            dxDJysLV5r5.BsUTWEAMAI(cVar8.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            c cVar9 = c.Reason;
            dxDJysLV5r5.BsUTWEAMAI(cVar9.b(), "unknown_error");
            HISPj7KHQ7.OooO0oO(dxDJysLV5r5);
            sJowARcXwM.R7N8DF4OVS(cVar8.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            sJowARcXwM.R7N8DF4OVS(cVar9.b(), "unknown_error");
            HISPj7KHQ7.OooO0oo(sJowARcXwM);
            return new OooOO0O(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a.UNKNOWN_ERROR);
        }
    }
}
