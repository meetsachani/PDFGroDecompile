package com.moloco.sdk.internal.android_context;

import android.content.Context;
import androidx.startup.Initializer;
import com.moloco.sdk.internal.MolocoLogger;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class StartupComponentInitialization implements Initializer<Unit> {
    public final Object create(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        DxDJysLV5r.eyd3OXAZgV(context);
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "StartupComponentInitialization", "initialized", (Throwable) null, false, 12, (Object) null);
        return Unit.INSTANCE;
    }

    public final List dependencies() {
        return EmptyList.INSTANCE;
    }
}
