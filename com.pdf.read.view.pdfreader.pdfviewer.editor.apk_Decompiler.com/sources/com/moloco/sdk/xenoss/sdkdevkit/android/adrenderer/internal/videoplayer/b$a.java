package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.eyd3OXAZgV;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.ProgressiveMediaFileDataSource$open$1", f = "ProgressiveMediaFileDataSource.kt", l = {}, m = "invokeSuspend")
public final class b$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Long>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DxDJysLV5r f6779b;
    public final /* synthetic */ C4658OooO0oO c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$a(DxDJysLV5r dxDJysLV5r, C4658OooO0oO oooO0oO, C9872eyd3OXAZgV<? super b$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6779b = dxDJysLV5r;
        this.c = oooO0oO;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Long> eyd3oxazgv) {
        return ((b$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new b$a(this.f6779b, this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        File file;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            try {
                DxDJysLV5r dxDJysLV5r = this.f6779b;
                cWbN6pumKk DxDJysLV5r = dxDJysLV5r.DxDJysLV5r(dxDJysLV5r.HISPj7KHQ7);
                if (DxDJysLV5r instanceof eyd3OXAZgV) {
                    file = ((eyd3OXAZgV) DxDJysLV5r).HISPj7KHQ7;
                } else if (DxDJysLV5r instanceof BsUTWEAMAI) {
                    file = ((BsUTWEAMAI) DxDJysLV5r).HISPj7KHQ7;
                } else {
                    this.f6779b.R7N8DF4OVS = true;
                    MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                    MolocoLogger.error$default(molocoLogger, "ProgressiveMediaFileDataSource", "Failed to download file: " + this.f6779b.HISPj7KHQ7, (Throwable) null, false, 12, (Object) null);
                    throw new IOException("Cannot read file: " + this.f6779b.HISPj7KHQ7);
                }
                if (file.exists()) {
                    DxDJysLV5r dxDJysLV5r2 = this.f6779b;
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, CampaignEx.JSON_KEY_AD_R);
                    randomAccessFile.seek(this.c.R7N8DF4OVS);
                    dxDJysLV5r2.eyd3OXAZgV = randomAccessFile;
                    DxDJysLV5r dxDJysLV5r3 = this.f6779b;
                    long j = this.c.cWbN6pumKk;
                    if (j == -1) {
                        j = file.length() - this.c.R7N8DF4OVS;
                    }
                    dxDJysLV5r3.DxDJysLV5r = j;
                    DxDJysLV5r dxDJysLV5r4 = this.f6779b;
                    if (dxDJysLV5r4.DxDJysLV5r == 0 && dxDJysLV5r4.BsUTWEAMAI && (DxDJysLV5r instanceof BsUTWEAMAI) && C8255OooO0o0.OooO0o(((BsUTWEAMAI) DxDJysLV5r).Wja3o2vx62, SJowARcXwM.HISPj7KHQ7)) {
                        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                        this.f6779b.getClass();
                        MolocoLogger.info$default(molocoLogger2, "ProgressiveMediaFileDataSource", "Streaming error likely detected", (Throwable) null, false, 12, (Object) null);
                        this.f6779b.R7N8DF4OVS = true;
                    }
                    return new Long(this.f6779b.DxDJysLV5r);
                }
                throw new IOException("Cannot read file, does not exist yet: " + this.f6779b.HISPj7KHQ7);
            } catch (IOException e) {
                MolocoLogger molocoLogger3 = MolocoLogger.INSTANCE;
                this.f6779b.getClass();
                MolocoLogger.error$default(molocoLogger3, "ProgressiveMediaFileDataSource", "Failed to open file: " + this.f6779b.HISPj7KHQ7, e, false, 8, (Object) null);
                throw e;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
