package io.ktor.util.cio;

import io.ktor.utils.io.jvm.nio.HISPj7KHQ7;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O0oo0.C7735OooO0oo;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.OooO00o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.util.cio.FileChannelsKt$writeChannel$1", f = "FileChannels.kt", l = {96}, m = "invokeSuspend")
final class FileChannelsKt$writeChannel$1 extends SuspendLambda implements Function2<C7735OooO0oo, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ File $this_writeChannel;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FileChannelsKt$writeChannel$1(File file, C9872eyd3OXAZgV<? super FileChannelsKt$writeChannel$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_writeChannel = file;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FileChannelsKt$writeChannel$1 fileChannelsKt$writeChannel$1 = new FileChannelsKt$writeChannel$1(this.$this_writeChannel, eyd3oxazgv);
        fileChannelsKt$writeChannel$1.L$0 = obj;
        return fileChannelsKt$writeChannel$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        RandomAccessFile randomAccessFile3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7735OooO0oo oooO0oo = (C7735OooO0oo) this.L$0;
            RandomAccessFile randomAccessFile4 = new RandomAccessFile(this.$this_writeChannel, "rw");
            randomAccessFile3 = randomAccessFile4;
            C7736Wja3o2vx62 Wja3o2vx62 = ((OooO00o) oooO0oo).Wja3o2vx62();
            FileChannel channel = randomAccessFile4.getChannel();
            C8255OooO0o0.OooOO0o(channel, "file.channel");
            this.L$0 = randomAccessFile4;
            this.L$1 = randomAccessFile4;
            this.I$0 = 0;
            this.label = 1;
            obj = HISPj7KHQ7.HISPj7KHQ7(Wja3o2vx62, channel, Long.MAX_VALUE, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            randomAccessFile2 = randomAccessFile4;
            randomAccessFile = randomAccessFile4;
        } else if (i == 1) {
            randomAccessFile2 = (RandomAccessFile) this.L$1;
            Closeable closeable = (Closeable) this.L$0;
            try {
                randomAccessFile3 = closeable;
                Wja3o2vx62.Wja3o2vx62(obj);
                randomAccessFile3 = closeable;
                randomAccessFile = closeable;
            } catch (Throwable th) {
                io.ktor.utils.io.core.HISPj7KHQ7.HISPj7KHQ7(th, th);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        randomAccessFile2.setLength(((Number) obj).longValue());
        Unit unit = Unit.INSTANCE;
        randomAccessFile.close();
        return Unit.INSTANCE;
        throw th;
    }

    @Nullable
    public final Object invoke(@NotNull C7735OooO0oo oooO0oo, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FileChannelsKt$writeChannel$1) create(oooO0oo, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
