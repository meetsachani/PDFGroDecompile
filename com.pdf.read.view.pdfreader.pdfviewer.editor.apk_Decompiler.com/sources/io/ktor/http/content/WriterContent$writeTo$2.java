package io.ktor.http.content;

import com.ironsource.dc;
import io.ktor.utils.io.jvm.javaio.eyd3OXAZgV;
import java.io.Closeable;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9933OooO0O0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.http.content.WriterContent$writeTo$2", f = "WriterContent.kt", l = {26}, m = "invokeSuspend")
final class WriterContent$writeTo$2 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ cWbN6pumKk $channel;
    final /* synthetic */ Charset $charset;
    Object L$0;
    int label;
    final /* synthetic */ C9933OooO0O0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WriterContent$writeTo$2(cWbN6pumKk cwbn6pumkk, Charset charset, C9933OooO0O0 oooO0O0, C9872eyd3OXAZgV<? super WriterContent$writeTo$2> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.$channel = cwbn6pumkk;
        this.$charset = charset;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new WriterContent$writeTo$2(this.$channel, this.$charset, (C9933OooO0O0) null, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Closeable closeable;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            cWbN6pumKk cwbn6pumkk = this.$channel;
            Charset charset = this.$charset;
            C8255OooO0o0.OooOOO0(cwbn6pumkk, "<this>");
            C8255OooO0o0.OooOOO0(charset, dc.M);
            int i2 = eyd3OXAZgV.HISPj7KHQ7;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new oOOO0O0O.oO0O.eyd3OXAZgV((C8395OoooOoO) null, cwbn6pumkk), charset);
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
                closeable = outputStreamWriter;
            }
        } else if (i == 1) {
            closeable = (Closeable) this.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
                Unit unit = Unit.INSTANCE;
                C8255OooO0o0.OooOOo0(closeable, (Throwable) null);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    C8255OooO0o0.OooOOo0(closeable, th);
                    throw th3;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Nullable
    public final Object invoke(@Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((WriterContent$writeTo$2) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
