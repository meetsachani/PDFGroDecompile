package io.ktor.util.cio;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0O0oo0.OooO00o;
import oOOO0O0O.oO0O0oo0.OooOO0;
import oOOO0O0O.oO0O0oo0.OooOO0O;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.util.cio.FileChannelsKt$readChannel$1$3$1", f = "FileChannels.kt", l = {49}, m = "invokeSuspend")
public final class FileChannelsKt$readChannel$1$3$1 extends SuspendLambda implements Function2<OooOO0O, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ OooOO0 $$this$writer;
    final /* synthetic */ FileChannel $fileChannel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FileChannelsKt$readChannel$1$3$1(OooOO0 oooOO0, FileChannel fileChannel, C9872eyd3OXAZgV<? super FileChannelsKt$readChannel$1$3$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$$this$writer = oooOO0;
        this.$fileChannel = fileChannel;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FileChannelsKt$readChannel$1$3$1 fileChannelsKt$readChannel$1$3$1 = new FileChannelsKt$readChannel$1$3$1(this.$$this$writer, this.$fileChannel, eyd3oxazgv);
        fileChannelsKt$readChannel$1$3$1.L$0 = obj;
        return fileChannelsKt$readChannel$1$3$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        OooOO0O oooOO0O;
        int i;
        int position;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            oooOO0O = (OooOO0O) this.L$0;
        } else if (i2 == 1) {
            oooOO0O = (OooOO0O) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (true) {
            C7750eyd3OXAZgV eyd3OXAZgV = oooOO0O.eyd3OXAZgV(1);
            if (eyd3OXAZgV == null) {
                ((OooO00o) this.$$this$writer).HISPj7KHQ7().flush();
                this.L$0 = oooOO0O;
                this.label = 1;
                if (oooOO0O.HISPj7KHQ7(1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                FileChannel fileChannel = this.$fileChannel;
                C8255OooO0o0.OooOOO0(fileChannel, "<this>");
                if (eyd3OXAZgV.cWbN6pumKk() - eyd3OXAZgV.OooO0O0() == 0) {
                    i = 0;
                } else {
                    int cWbN6pumKk = eyd3OXAZgV.cWbN6pumKk() - eyd3OXAZgV.OooO0O0();
                    if (1 <= cWbN6pumKk) {
                        ByteBuffer duplicate = eyd3OXAZgV.SJowARcXwM().duplicate();
                        C8255OooO0o0.OooOO0(duplicate);
                        int OooO0O0 = eyd3OXAZgV.OooO0O0();
                        duplicate.limit(eyd3OXAZgV.cWbN6pumKk());
                        duplicate.position(OooO0O0);
                        int read = fileChannel.read(duplicate);
                        position = duplicate.position() - OooO0O0;
                        if (position >= 0 && position <= cWbN6pumKk) {
                            eyd3OXAZgV.HISPj7KHQ7(position);
                            i = read;
                        }
                    } else {
                        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(cWbN6pumKk, "size 1 is greater than buffer's remaining capacity ").toString());
                    }
                }
                if (i == -1) {
                    return Unit.INSTANCE;
                }
                oooOO0O.Wja3o2vx62(i);
            }
        }
        throw new IllegalStateException(OooOOO0.SJowARcXwM("Wrong buffer position change: ", position, ". Position should be moved forward only by at most size bytes (size = 1)"));
    }

    @Nullable
    public final Object invoke(@NotNull OooOO0O oooOO0O, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FileChannelsKt$readChannel$1$3$1) create(oooOO0O, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
