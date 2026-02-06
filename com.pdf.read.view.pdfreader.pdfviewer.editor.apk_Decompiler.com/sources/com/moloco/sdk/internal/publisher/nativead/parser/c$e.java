package com.moloco.sdk.internal.publisher.nativead.parser;

import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.publisher.nativead.model.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedRequiredAssets$1", f = "PrepareNativeAssets.kt", l = {51}, m = "invokeSuspend")
public final class c$e extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super List<? extends Pair<? extends BsUTWEAMAI, ? extends C6861OooOO0o>>>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6339b;
    public final /* synthetic */ List<BsUTWEAMAI> c;
    public final /* synthetic */ C8218SJowARcXwM d;
    public final /* synthetic */ long e;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedRequiredAssets$1$1$1", f = "PrepareNativeAssets.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Pair<? extends BsUTWEAMAI, ? extends C6861OooOO0o>>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ BsUTWEAMAI f6340b;
        public final /* synthetic */ C8218SJowARcXwM c;
        public final /* synthetic */ long d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(BsUTWEAMAI bsUTWEAMAI, C8218SJowARcXwM sJowARcXwM, long j, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6340b = bsUTWEAMAI;
            this.c = sJowARcXwM;
            this.d = j;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Pair<? extends BsUTWEAMAI, C6861OooOO0o>> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6340b, this.c, this.d, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                BsUTWEAMAI bsUTWEAMAI = this.f6340b;
                C8218SJowARcXwM sJowARcXwM = this.c;
                long j = this.d;
                this.a = 1;
                obj = C5505OooOOO0.OooOoO(bsUTWEAMAI, sJowARcXwM, j, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            OooOOO0 oooOOO0 = (OooOOO0) obj;
            if (oooOOO0 instanceof C6861OooOO0o) {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "PrepareNativeAssets", "Successfully prepared native asset: " + this.f6340b.HISPj7KHQ7, (Throwable) null, false, 12, (Object) null);
                return new Pair(this.f6340b, oooOOO0);
            } else if (oooOOO0 instanceof OooOO0O) {
                MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                MolocoLogger.warn$default(molocoLogger2, "PrepareNativeAssets", "Failed to prepare required native asset: " + this.f6340b.HISPj7KHQ7, (Throwable) null, false, 12, (Object) null);
                throw new b(this.f6340b.HISPj7KHQ7, (HISPj7KHQ7) ((OooOO0O) oooOOO0).HISPj7KHQ7);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$e(List<? extends BsUTWEAMAI> list, C8218SJowARcXwM sJowARcXwM, long j, C9872eyd3OXAZgV<? super c$e> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = list;
        this.d = sJowARcXwM;
        this.e = j;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super List<? extends Pair<? extends BsUTWEAMAI, C6861OooOO0o>>> eyd3oxazgv) {
        return ((c$e) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        c$e c_e = new c$e(this.c, this.d, this.e, eyd3oxazgv);
        c_e.f6339b = obj;
        return c_e;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8365OooOo0 oooOo0 = (C8365OooOo0) this.f6339b;
            List<BsUTWEAMAI> list = this.c;
            C8218SJowARcXwM sJowARcXwM = this.d;
            long j = this.e;
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(list, 10));
            for (BsUTWEAMAI aVar : list) {
                arrayList.add(kotlinx.coroutines.HISPj7KHQ7.HISPj7KHQ7(oooOo0, (C9869SJowARcXwM) null, new a(aVar, sJowARcXwM, j, (C9872eyd3OXAZgV<? super a>) null), 3));
            }
            this.a = 1;
            obj = kotlinx.coroutines.HISPj7KHQ7.Wja3o2vx62(arrayList, this);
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
