package com.moloco.sdk.internal.publisher.nativead.parser;

import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.publisher.nativead.model.BsUTWEAMAI;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedOptionalAssets$1", f = "PrepareNativeAssets.kt", l = {61}, m = "invokeSuspend")
public final class c$d extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super List<? extends Pair<? extends BsUTWEAMAI, ? extends OooOOO0>>>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6337b;
    public final /* synthetic */ List<BsUTWEAMAI> c;
    public final /* synthetic */ C8218SJowARcXwM d;
    public final /* synthetic */ long e;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedOptionalAssets$1$1$1", f = "PrepareNativeAssets.kt", l = {60}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Pair<? extends BsUTWEAMAI, ? extends OooOOO0>>, Object> {
        public Object a;

        /* renamed from: b  reason: collision with root package name */
        public int f6338b;
        public final /* synthetic */ BsUTWEAMAI c;
        public final /* synthetic */ C8218SJowARcXwM d;
        public final /* synthetic */ long e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(BsUTWEAMAI bsUTWEAMAI, C8218SJowARcXwM sJowARcXwM, long j, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.c = bsUTWEAMAI;
            this.d = sJowARcXwM;
            this.e = j;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Pair<? extends BsUTWEAMAI, ? extends OooOOO0>> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.c, this.d, this.e, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            BsUTWEAMAI bsUTWEAMAI;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.f6338b;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                BsUTWEAMAI bsUTWEAMAI2 = this.c;
                C8218SJowARcXwM sJowARcXwM = this.d;
                long j = this.e;
                this.a = bsUTWEAMAI2;
                this.f6338b = 1;
                Object OooOoO = C5505OooOOO0.OooOoO(bsUTWEAMAI2, sJowARcXwM, j, this);
                if (OooOoO == coroutineSingletons) {
                    return coroutineSingletons;
                }
                bsUTWEAMAI = bsUTWEAMAI2;
                obj = OooOoO;
            } else if (i == 1) {
                bsUTWEAMAI = (BsUTWEAMAI) this.a;
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return new Pair(bsUTWEAMAI, obj);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$d(List<? extends BsUTWEAMAI> list, C8218SJowARcXwM sJowARcXwM, long j, C9872eyd3OXAZgV<? super c$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = list;
        this.d = sJowARcXwM;
        this.e = j;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super List<? extends Pair<? extends BsUTWEAMAI, ? extends OooOOO0>>> eyd3oxazgv) {
        return ((c$d) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        c$d c_d = new c$d(this.c, this.d, this.e, eyd3oxazgv);
        c_d.f6337b = obj;
        return c_d;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8365OooOo0 oooOo0 = (C8365OooOo0) this.f6337b;
            List<BsUTWEAMAI> list = this.c;
            C8218SJowARcXwM sJowARcXwM = this.d;
            long j = this.e;
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(list, 10));
            for (BsUTWEAMAI aVar : list) {
                arrayList.add(HISPj7KHQ7.HISPj7KHQ7(oooOo0, (C9869SJowARcXwM) null, new a(aVar, sJowARcXwM, j, (C9872eyd3OXAZgV<? super a>) null), 3));
            }
            this.a = 1;
            obj = HISPj7KHQ7.Wja3o2vx62(arrayList, this);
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
