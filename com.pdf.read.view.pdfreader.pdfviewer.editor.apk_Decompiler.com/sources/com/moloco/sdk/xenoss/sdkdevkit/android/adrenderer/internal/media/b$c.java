package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.internal.MolocoLogger;
import io.ktor.client.plugins.cWbN6pumKk;
import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00o0.OooOOO;
import oOOO0O0O.oO0O00o0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class b$c extends Lambda implements Function1<cWbN6pumKk, Unit> {
    public final /* synthetic */ HISPj7KHQ7 a;

    public static final class a extends Lambda implements Function2<OooOOO0, Integer, Long> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @NotNull
        public final Long a(@NotNull OooOOO0 oooOOO0, int i) {
            C8255OooO0o0.OooOOO0(oooOOO0, "$this$delayMillis");
            return 100L;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((OooOOO0) obj, ((Number) obj2).intValue());
        }
    }

    public static final class b extends Lambda implements Function2<OooOOO, Wja3o2vx62, Unit> {
        public final /* synthetic */ HISPj7KHQ7 a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(HISPj7KHQ7 hISPj7KHQ7) {
            super(2);
            this.a = hISPj7KHQ7;
        }

        public final void a(@NotNull OooOOO oooOOO, @NotNull Wja3o2vx62 wja3o2vx62) {
            C8255OooO0o0.OooOOO0(oooOOO, "$this$modifyRequest");
            C8255OooO0o0.OooOOO0(wja3o2vx62, "it");
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            this.a.getClass();
            MolocoLogger.info$default(molocoLogger, "ChunkedMediaDownloader", "Retry attempt #" + oooOOO.Wja3o2vx62() + " for " + oooOOO.HISPj7KHQ7().OyIbF7L6XB(), (Throwable) null, false, 12, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((OooOOO) obj, (Wja3o2vx62) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$c(HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.a = hISPj7KHQ7;
    }

    public final void a(@NotNull cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "$this$retry");
        cwbn6pumkk.SJowARcXwM();
        cWbN6pumKk.HISPj7KHQ7(cwbn6pumkk, a.a);
        cwbn6pumkk.R7N8DF4OVS(10, true);
        cwbn6pumkk.cWbN6pumKk(10);
        cwbn6pumkk.BsUTWEAMAI(new b(this.a));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((cWbN6pumKk) obj);
        return Unit.INSTANCE;
    }
}
