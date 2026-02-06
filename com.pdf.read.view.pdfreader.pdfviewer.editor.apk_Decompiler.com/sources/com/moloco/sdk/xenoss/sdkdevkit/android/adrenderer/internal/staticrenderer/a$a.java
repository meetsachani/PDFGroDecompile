package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer;

import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.g;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7026OooOOo;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticWebView$loadHtml$2", f = "StaticWebView.kt", l = {113}, m = "invokeSuspend")
public final class a$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Wja3o2vx62 f6518b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticWebView$loadHtml$2$isLoadOperationTimedOut$1", f = "StaticWebView.kt", l = {119}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Pair<? extends Boolean, ? extends g>>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Wja3o2vx62 f6519b;

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticWebView$loadHtml$2$isLoadOperationTimedOut$1$1", f = "StaticWebView.kt", l = {}, m = "invokeSuspend")
        /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a$a$a$a  reason: collision with other inner class name */
        public static final class C0269a extends SuspendLambda implements Function3<Boolean, g, C9872eyd3OXAZgV<? super Pair<? extends Boolean, ? extends g>>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public /* synthetic */ boolean f6520b;
            public /* synthetic */ Object c;

            public C0269a(C9872eyd3OXAZgV<? super C0269a> eyd3oxazgv) {
                super(3, eyd3oxazgv);
            }

            @Nullable
            public final Object a(boolean z, @Nullable g gVar, @Nullable C9872eyd3OXAZgV<? super Pair<Boolean, ? extends g>> eyd3oxazgv) {
                C0269a aVar = new C0269a(eyd3oxazgv);
                aVar.f6520b = z;
                aVar.c = gVar;
                return aVar.invokeSuspend(Unit.INSTANCE);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a(((Boolean) obj).booleanValue(), (g) obj2, (C9872eyd3OXAZgV) obj3);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.a == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    return new Pair(Boolean.valueOf(this.f6520b), (g) this.c);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticWebView$loadHtml$2$isLoadOperationTimedOut$1$2", f = "StaticWebView.kt", l = {}, m = "invokeSuspend")
        public static final class b extends SuspendLambda implements Function2<Pair<? extends Boolean, ? extends g>, C9872eyd3OXAZgV<? super Boolean>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public /* synthetic */ Object f6521b;

            public b(C9872eyd3OXAZgV<? super b> eyd3oxazgv) {
                super(2, eyd3oxazgv);
            }

            @Nullable
            /* renamed from: a */
            public final Object invoke(@NotNull Pair<Boolean, ? extends g> pair, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
                return ((b) create(pair, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                b bVar = new b(eyd3oxazgv);
                bVar.f6521b = obj;
                return bVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.a == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    Pair pair = (Pair) this.f6521b;
                    return Boolean.valueOf(((Boolean) pair.component1()).booleanValue() || ((g) pair.component2()) != null);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6519b = wja3o2vx62;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Pair<Boolean, ? extends g>> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6519b, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                eyd3OXAZgV eyd3oxazgv = this.f6519b.o0000OOo;
                C7026OooOOo oooOOo = new C7026OooOOo(eyd3oxazgv.o0000Oo0, eyd3oxazgv.o0000o0O, new C0269a((C9872eyd3OXAZgV<? super C0269a>) null));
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
    public a$a(Wja3o2vx62 wja3o2vx62, String str, long j, C9872eyd3OXAZgV<? super a$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6518b = wja3o2vx62;
        this.c = str;
        this.d = j;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
        return ((a$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new a$a(this.f6518b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            try {
                Wja3o2vx62 wja3o2vx62 = this.f6518b;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.Wja3o2vx62 htmlCssFixer = wja3o2vx62.getHtmlCssFixer();
                String str = this.c;
                htmlCssFixer.getClass();
                C8255OooO0o0.OooOOO0(str, "toHtml");
                C6887OooO0oo.R7N8DF4OVS(wja3o2vx62, "\n        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no\"> \n        <style> body { margin:0; padding:0; overflow:hidden; } </style>\n        ".concat(str));
                long j = this.d;
                a aVar = new a(this.f6518b, (C9872eyd3OXAZgV<? super a>) null);
                this.a = 1;
                obj = HISPj7KHQ7.OooO0oO(j, aVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "StaticWebView", "loadHtml", e, false, 8, (Object) null);
                return new OooOO0O(g.STATIC_AD_WEBVIEW_DATA_WITH_DEFAULT_BASE_URL_ERROR);
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (obj == null) {
            C7031OooOo0o oooOo0o = this.f6518b.o0000OOo.o0000OOo;
            Boolean bool = Boolean.TRUE;
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, bool);
        }
        boolean booleanValue = ((Boolean) this.f6518b.o0000OOo.o0000Oo0.getValue()).booleanValue();
        g gVar = (g) this.f6518b.o0000OOo.o0000o0O.getValue();
        return gVar != null ? new OooOO0O(gVar) : booleanValue ? new C6861OooOO0o(Unit.INSTANCE) : new OooOO0O(g.STATIC_AD_UNKNOWN_ERROR);
    }
}
