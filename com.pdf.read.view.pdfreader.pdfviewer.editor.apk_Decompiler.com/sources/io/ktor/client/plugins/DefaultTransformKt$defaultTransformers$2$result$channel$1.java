package io.ktor.client.plugins;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import io.ktor.client.statement.HISPj7KHQ7;
import io.ktor.utils.io.DxDJysLV5r;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.OooO00o;
import oOOO0O0O.oO0O0oo0.OooOO0;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2$result$channel$1", f = "DefaultTransform.kt", l = {100}, m = "invokeSuspend")
public final class DefaultTransformKt$defaultTransformers$2$result$channel$1 extends SuspendLambda implements Function2<OooOO0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Object $body;
    final /* synthetic */ C9972eyd3OXAZgV $response;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultTransformKt$defaultTransformers$2$result$channel$1(Object obj, C9972eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super DefaultTransformKt$defaultTransformers$2$result$channel$1> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.$body = obj;
        this.$response = eyd3oxazgv;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DefaultTransformKt$defaultTransformers$2$result$channel$1 defaultTransformKt$defaultTransformers$2$result$channel$1 = new DefaultTransformKt$defaultTransformers$2$result$channel$1(this.$body, this.$response, eyd3oxazgv);
        defaultTransformKt$defaultTransformers$2$result$channel$1.L$0 = obj;
        return defaultTransformKt$defaultTransformers$2$result$channel$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7736Wja3o2vx62 HISPj7KHQ7 = ((OooO00o) ((OooOO0) this.L$0)).HISPj7KHQ7();
            this.label = 1;
            if (DxDJysLV5r.BsUTWEAMAI((R7N8DF4OVS) this.$body, HISPj7KHQ7, Long.MAX_VALUE, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (CancellationException e) {
                C6887OooO0oo.OooO0oo(this.$response, e);
                throw e;
            } catch (Throwable th) {
                HISPj7KHQ7.eyd3OXAZgV(this.$response);
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        HISPj7KHQ7.eyd3OXAZgV(this.$response);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull OooOO0 oooOO0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DefaultTransformKt$defaultTransformers$2$result$channel$1) create(oooOO0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
