package io.ktor.util.cio;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.io.HISPj7KHQ7;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.OooO00o;
import oOOO0O0O.oO0O0oo0.OooOO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.util.cio.FileChannelsKt$readChannel$1", f = "FileChannels.kt", l = {44, 63}, m = "invokeSuspend")
final class FileChannelsKt$readChannel$1 extends SuspendLambda implements Function2<OooOO0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ long $endInclusive;
    final /* synthetic */ long $fileLength;
    final /* synthetic */ long $start;
    final /* synthetic */ File $this_readChannel;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FileChannelsKt$readChannel$1(long j, long j2, long j3, File file, C9872eyd3OXAZgV<? super FileChannelsKt$readChannel$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$start = j;
        this.$endInclusive = j2;
        this.$fileLength = j3;
        this.$this_readChannel = file;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FileChannelsKt$readChannel$1 fileChannelsKt$readChannel$1 = new FileChannelsKt$readChannel$1(this.$start, this.$endInclusive, this.$fileLength, this.$this_readChannel, eyd3oxazgv);
        fileChannelsKt$readChannel$1.L$0 = obj;
        return fileChannelsKt$readChannel$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        RandomAccessFile randomAccessFile;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                randomAccessFile = (Closeable) this.L$0;
            } else if (i == 2) {
                randomAccessFile = (Closeable) this.L$0;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th) {
                th = th;
            }
        } else {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooOO0 oooOO0 = (OooOO0) this.L$0;
            long j = this.$start;
            if (j >= 0) {
                long j2 = this.$endInclusive;
                long j3 = this.$fileLength;
                if (j2 <= j3 - 1) {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.$this_readChannel, CampaignEx.JSON_KEY_AD_R);
                    long j4 = this.$start;
                    long j5 = this.$endInclusive;
                    try {
                        FileChannel channel = randomAccessFile2.getChannel();
                        C8255OooO0o0.OooOO0o(channel, "file.channel");
                        if (j4 > 0) {
                            channel.position(j4);
                        }
                        if (j5 == -1) {
                            OooO00o oooO00o = (OooO00o) oooOO0;
                            C7736Wja3o2vx62 HISPj7KHQ7 = oooO00o.HISPj7KHQ7();
                            FileChannelsKt$readChannel$1$3$1 fileChannelsKt$readChannel$1$3$1 = new FileChannelsKt$readChannel$1$3$1(oooO00o, channel, (C9872eyd3OXAZgV<? super FileChannelsKt$readChannel$1$3$1>) null);
                            this.L$0 = randomAccessFile2;
                            this.I$0 = 0;
                            this.label = 1;
                            if (HISPj7KHQ7.OooOOo0(fileChannelsKt$readChannel$1$3$1, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            Ref$LongRef ref$LongRef = new Ref$LongRef();
                            ref$LongRef.element = j4;
                            C7736Wja3o2vx62 HISPj7KHQ72 = ((OooO00o) oooOO0).HISPj7KHQ7();
                            FileChannelsKt$readChannel$1$3$2 fileChannelsKt$readChannel$1$3$2 = new FileChannelsKt$readChannel$1$3$2(j5, ref$LongRef, channel);
                            this.L$0 = randomAccessFile2;
                            this.I$0 = 0;
                            this.label = 2;
                            if (((HISPj7KHQ7) HISPj7KHQ72).o0000OOo(fileChannelsKt$readChannel$1$3$2, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                        randomAccessFile = randomAccessFile2;
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile = randomAccessFile2;
                        try {
                            randomAccessFile.close();
                        } catch (Throwable th3) {
                            io.ktor.utils.io.core.HISPj7KHQ7.HISPj7KHQ7(th, th3);
                        }
                        throw th;
                    }
                } else {
                    StringBuilder OooOO0o = C0810OooO0o.OooOO0o("endInclusive points to the position out of the file: file size = ", ", endInclusive = ", j3);
                    OooOO0o.append(j2);
                    throw new IllegalArgumentException(OooOO0o.toString().toString());
                }
            } else {
                throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "start position shouldn't be negative but it is ").toString());
            }
        }
        Unit unit = Unit.INSTANCE;
        randomAccessFile.close();
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull OooOO0 oooOO0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FileChannelsKt$readChannel$1) create(oooOO0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
