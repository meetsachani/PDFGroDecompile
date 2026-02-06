package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import android.content.Context;
import android.content.Intent;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2", f = "VastActivity.kt", l = {166}, m = "invokeSuspend")
public final class VastActivity$a$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super C8395OoooOoO>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HISPj7KHQ7 f6598b;
    public final /* synthetic */ OooO0o c;
    public final /* synthetic */ Function1<DxDJysLV5r, Unit> d;
    public final /* synthetic */ Context e;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1", f = "VastActivity.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super C8395OoooOoO>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f6599b;
        public final /* synthetic */ Function1<DxDJysLV5r, Unit> c;
        public final /* synthetic */ Context d;
        public final /* synthetic */ OooO0o e;

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1$1", f = "VastActivity.kt", l = {173}, m = "invokeSuspend")
        /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a$a$a  reason: collision with other inner class name */
        public static final class C0273a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ Function1<DxDJysLV5r, Unit> f6600b;

            @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1$1$1", f = "VastActivity.kt", l = {}, m = "invokeSuspend")
            /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a$a$a$a  reason: collision with other inner class name */
            public static final class C0274a extends SuspendLambda implements Function2<DxDJysLV5r, C9872eyd3OXAZgV<? super Unit>, Object> {
                public int a;

                /* renamed from: b  reason: collision with root package name */
                public /* synthetic */ Object f6601b;
                public final /* synthetic */ Function1<DxDJysLV5r, Unit> c;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                public C0274a(Function1<? super DxDJysLV5r, Unit> function1, C9872eyd3OXAZgV<? super C0274a> eyd3oxazgv) {
                    super(2, eyd3oxazgv);
                    this.c = function1;
                }

                @Nullable
                /* renamed from: a */
                public final Object invoke(@NotNull DxDJysLV5r dxDJysLV5r, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
                    return ((C0274a) create(dxDJysLV5r, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
                }

                @NotNull
                public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                    C0274a aVar = new C0274a(this.c, eyd3oxazgv);
                    aVar.f6601b = obj;
                    return aVar;
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.a == 0) {
                        Wja3o2vx62.Wja3o2vx62(obj);
                        this.c.invoke((DxDJysLV5r) this.f6601b);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1$1$2", f = "VastActivity.kt", l = {}, m = "invokeSuspend")
            /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a$a$a$b */
            public static final class b extends SuspendLambda implements Function2<DxDJysLV5r, C9872eyd3OXAZgV<? super Boolean>, Object> {
                public int a;

                /* renamed from: b  reason: collision with root package name */
                public /* synthetic */ Object f6602b;

                public b(C9872eyd3OXAZgV<? super b> eyd3oxazgv) {
                    super(2, eyd3oxazgv);
                }

                @Nullable
                /* renamed from: a */
                public final Object invoke(@NotNull DxDJysLV5r dxDJysLV5r, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
                    return ((b) create(dxDJysLV5r, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
                }

                @NotNull
                public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                    b bVar = new b(eyd3oxazgv);
                    bVar.f6602b = obj;
                    return bVar;
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.a == 0) {
                        Wja3o2vx62.Wja3o2vx62(obj);
                        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) this.f6602b;
                        C7028OooOOoo oooOOoo = VastActivity.o0000OOo;
                        return Boolean.valueOf((dxDJysLV5r instanceof eyd3OXAZgV) || C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.Wja3o2vx62.BsUTWEAMAI));
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0273a(Function1<? super DxDJysLV5r, Unit> function1, C9872eyd3OXAZgV<? super C0273a> eyd3oxazgv) {
                super(2, eyd3oxazgv);
                this.f6600b = function1;
            }

            @Nullable
            /* renamed from: a */
            public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
                return ((C0273a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                return new C0273a(this.f6600b, eyd3oxazgv);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.a;
                if (i == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    C8462OooOOo0 oooOOo0 = new C8462OooOOo0(VastActivity.o0000OOo, new C0274a(this.f6600b, (C9872eyd3OXAZgV<? super C0274a>) null), 1);
                    b bVar = new b((C9872eyd3OXAZgV<? super b>) null);
                    this.a = 1;
                    if (BsUTWEAMAI.OooO0OO(oooOOo0, bVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i == 1) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }
        }

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1$2", f = "VastActivity.kt", l = {}, m = "invokeSuspend")
        public static final class b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ Context f6603b;
            public final /* synthetic */ OooO0o c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public b(Context context, OooO0o oooO0o, C9872eyd3OXAZgV<? super b> eyd3oxazgv) {
                super(2, eyd3oxazgv);
                this.f6603b = context;
                this.c = oooO0o;
            }

            @Nullable
            /* renamed from: a */
            public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
                return ((b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                return new b(this.f6603b, this.c, eyd3oxazgv);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.a == 0) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    Context context = this.f6603b;
                    Intent intent = new Intent(this.f6603b, VastActivity.class);
                    OooO0o oooO0o = this.c;
                    intent.putExtra("START_MUTED", oooO0o.HISPj7KHQ7);
                    intent.putExtra("CLOSE_DELAY_SECONDS", oooO0o.DxDJysLV5r);
                    intent.putExtra("DEC_DELAY_SECONDS", oooO0o.BsUTWEAMAI);
                    Boolean bool = oooO0o.Wja3o2vx62;
                    if (bool != null) {
                        intent.putExtra("SKIP_ENABLED", bool.booleanValue());
                    }
                    intent.putExtra("SKIP_DELAY_SECONDS", oooO0o.eyd3OXAZgV);
                    intent.putExtra("AUTO_STORE_ON_SKIP", oooO0o.R7N8DF4OVS);
                    intent.putExtra("AUTO_STORE_ON_COMPLETE", oooO0o.cWbN6pumKk);
                    intent.setFlags(268435456);
                    context.startActivity(intent);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Function1<? super DxDJysLV5r, Unit> function1, Context context, OooO0o oooO0o, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.c = function1;
            this.d = context;
            this.e = oooO0o;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super C8395OoooOoO> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            a aVar = new a(this.c, this.d, this.e, eyd3oxazgv);
            aVar.f6599b = obj;
            return aVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C8365OooOo0 oooOo0 = (C8365OooOo0) this.f6599b;
                C7028OooOOoo oooOOoo = VastActivity.o0000OOo;
                VastActivity.o0000o0O = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new C0273a(this.c, (C9872eyd3OXAZgV<? super C0273a>) null), 3);
                return kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new b(this.d, this.e, (C9872eyd3OXAZgV<? super b>) null), 3);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VastActivity$a$a(HISPj7KHQ7 hISPj7KHQ7, OooO0o oooO0o, Function1<? super DxDJysLV5r, Unit> function1, Context context, C9872eyd3OXAZgV<? super VastActivity$a$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6598b = hISPj7KHQ7;
        this.c = oooO0o;
        this.d = function1;
        this.e = context;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super C8395OoooOoO> eyd3oxazgv) {
        return ((VastActivity$a$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new VastActivity$a$a(this.f6598b, this.c, this.d, this.e, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7028OooOOoo oooOOoo = VastActivity.o0000OOo;
            VastActivity.o0000Oo = this.f6598b;
            OooO0o oooO0o = this.c;
            VastActivity.o0000OoO = oooO0o.SJowARcXwM;
            a aVar = new a(this.d, this.e, oooO0o, (C9872eyd3OXAZgV<? super a>) null);
            this.a = 1;
            obj = C6887OooO0oo.OooOo0O(aVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th) {
                C7028OooOOoo oooOOoo2 = VastActivity.o0000OOo;
                VastActivity vastActivity = (VastActivity) VastActivity.o0000Oo0.get();
                if (vastActivity != null) {
                    vastActivity.finish();
                }
                VastActivity.o0000o0 = null;
                VastActivity.o0000Oo = null;
                VastActivity.o0000OoO = null;
                com.moloco.sdk.acm.db.HISPj7KHQ7.OyIbF7L6XB();
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8395OoooOoO ooooOoO = (C8395OoooOoO) obj;
        C7028OooOOoo oooOOoo3 = VastActivity.o0000OOo;
        VastActivity vastActivity2 = (VastActivity) VastActivity.o0000Oo0.get();
        if (vastActivity2 != null) {
            vastActivity2.finish();
        }
        VastActivity.o0000o0 = null;
        VastActivity.o0000Oo = null;
        VastActivity.o0000OoO = null;
        com.moloco.sdk.acm.db.HISPj7KHQ7.OyIbF7L6XB();
        return ooooOoO;
    }
}
