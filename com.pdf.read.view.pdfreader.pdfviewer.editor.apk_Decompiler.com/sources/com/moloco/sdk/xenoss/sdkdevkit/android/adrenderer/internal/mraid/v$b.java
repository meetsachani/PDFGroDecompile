package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import com.moloco.sdk.acm.db.HISPj7KHQ7;
import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.eyd3OXAZgV;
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
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o00O0O;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidWebView$loadHtml$2", f = "MraidWebView.kt", l = {65}, m = "invokeSuspend")
public final class v$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f6506b;
    public final /* synthetic */ OooOOOO c;
    public final /* synthetic */ String d;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidWebView$loadHtml$2$1", f = "MraidWebView.kt", l = {90}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f6507b;
        public final /* synthetic */ OooOOOO c;
        public final /* synthetic */ String d;

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidWebView$loadHtml$2$1$1", f = "MraidWebView.kt", l = {}, m = "invokeSuspend")
        /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.v$b$a$a  reason: collision with other inner class name */
        public static final class C0266a extends SuspendLambda implements Function3<Boolean, d, C9872eyd3OXAZgV<? super Pair<? extends Boolean, ? extends d>>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public /* synthetic */ boolean f6508b;
            public /* synthetic */ Object c;

            public C0266a(C9872eyd3OXAZgV<? super C0266a> eyd3oxazgv) {
                super(3, eyd3oxazgv);
            }

            @Nullable
            public final Object a(boolean z, @Nullable d dVar, @Nullable C9872eyd3OXAZgV<? super Pair<Boolean, ? extends d>> eyd3oxazgv) {
                C0266a aVar = new C0266a(eyd3oxazgv);
                aVar.f6508b = z;
                aVar.c = dVar;
                return aVar.invokeSuspend(Unit.INSTANCE);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a(((Boolean) obj).booleanValue(), (d) obj2, (C9872eyd3OXAZgV) obj3);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.a == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    return new Pair(Boolean.valueOf(this.f6508b), (d) this.c);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidWebView$loadHtml$2$1$2", f = "MraidWebView.kt", l = {}, m = "invokeSuspend")
        public static final class b extends SuspendLambda implements Function2<Pair<? extends Boolean, ? extends d>, C9872eyd3OXAZgV<? super Boolean>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public /* synthetic */ Object f6509b;

            public b(C9872eyd3OXAZgV<? super b> eyd3oxazgv) {
                super(2, eyd3oxazgv);
            }

            @Nullable
            /* renamed from: a */
            public final Object invoke(@NotNull Pair<Boolean, ? extends d> pair, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
                return ((b) create(pair, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                b bVar = new b(eyd3oxazgv);
                bVar.f6509b = obj;
                return bVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.a == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    Pair pair = (Pair) this.f6509b;
                    return Boolean.valueOf(((Boolean) pair.component1()).booleanValue() || ((d) pair.component2()) != null);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(boolean z, OooOOOO oooOOOO, String str, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6507b = z;
            this.c = oooOOOO;
            this.d = str;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6507b, this.c, this.d, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                try {
                    if (this.f6507b) {
                        Context context = this.c.getContext();
                        C8255OooO0o0.OooOO0o(context, "context");
                        C6887OooO0oo.R7N8DF4OVS(this.c, new R7N8DF4OVS(new eyd3OXAZgV(context, false), new HISPj7KHQ7(13)).eyd3OXAZgV(this.d));
                    } else {
                        C6887OooO0oo.R7N8DF4OVS(this.c, this.d);
                    }
                    C6932OooOOOo oooOOOo = this.c.o0000OO;
                    C7026OooOOo oooOOo = new C7026OooOOo(oooOOOo.o0000OOo, oooOOOo.o0000Oo, new C0266a((C9872eyd3OXAZgV<? super C0266a>) null));
                    b bVar = new b((C9872eyd3OXAZgV<? super b>) null);
                    this.a = 1;
                    obj = BsUTWEAMAI.OooO00o(oooOOo, bVar, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (Exception e) {
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidWebView", e.toString(), (Throwable) null, false, 12, (Object) null);
                    return new OooOO0O(d.MRAID_WEBVIEW_LOAD_DATA_WITH_BASE_URL_ERROR);
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Pair pair = (Pair) obj;
            boolean booleanValue = ((Boolean) pair.component1()).booleanValue();
            d dVar = (d) pair.component2();
            return dVar != null ? new OooOO0O(dVar) : booleanValue ? new C6861OooOO0o(new eyd3OXAZgV((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O) null)) : new OooOO0O(d.MRAID_WEBVIEW_PAGE_DIDNT_LOAD_ERROR);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public v$b(boolean z, OooOOOO oooOOOO, String str, C9872eyd3OXAZgV<? super v$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6506b = z;
        this.c = oooOOOO;
        this.d = str;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
        return ((v$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new v$b(this.f6506b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            int i2 = C8374OooOooO.HISPj7KHQ7;
            o00O0O o00o0o = C8562OooO0oo.HISPj7KHQ7;
            a aVar = new a(this.f6506b, this.c, this.d, (C9872eyd3OXAZgV<? super a>) null);
            this.a = 1;
            obj = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(o00o0o, aVar, this);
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
