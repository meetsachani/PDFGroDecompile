package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.internal.MolocoLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0O.C7702OooO0oo;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class b$d extends Lambda implements Function1<C7702OooO0oo, Unit> {
    public final /* synthetic */ long a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HISPj7KHQ7 f6479b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$d(long j, HISPj7KHQ7 hISPj7KHQ7, int i, String str) {
        super(1);
        this.a = j;
        this.f6479b = hISPj7KHQ7;
        this.c = i;
        this.d = str;
    }

    public final void a(@NotNull C7702OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(oooO0oo, "$this$headers");
        String str = "bytes=" + this.a + '-' + Math.min(this.a + ((long) this.f6479b.HISPj7KHQ7.HISPj7KHQ7), (long) this.c);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        this.f6479b.getClass();
        MolocoLogger.info$default(molocoLogger, "ChunkedMediaDownloader", "Adding " + OooOO0.OooOO0O() + " header: " + str, (Throwable) null, false, 12, (Object) null);
        oooO0oo.DxDJysLV5r(OooOO0.OooOO0O(), str);
        if (this.d != null) {
            this.f6479b.getClass();
            MolocoLogger.info$default(molocoLogger, "ChunkedMediaDownloader", "Adding " + OooOO0.OooO0oO() + " header: " + this.d, (Throwable) null, false, 12, (Object) null);
            oooO0oo.DxDJysLV5r(OooOO0.OooO0oO(), this.d);
            this.f6479b.getClass();
            MolocoLogger.info$default(molocoLogger, "ChunkedMediaDownloader", "Adding " + OooOO0.OooO0OO() + " header: " + this.d, (Throwable) null, false, 12, (Object) null);
            oooO0oo.DxDJysLV5r(OooOO0.OooO0OO(), this.d);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((C7702OooO0oo) obj);
        return Unit.INSTANCE;
    }
}
