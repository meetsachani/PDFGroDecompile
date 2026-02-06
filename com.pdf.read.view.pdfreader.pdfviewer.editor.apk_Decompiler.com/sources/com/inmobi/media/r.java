package com.inmobi.media;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00ooOO.C3400OooOooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class r extends Lambda implements Function0 {
    public final /* synthetic */ C5810f5 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f4561b;
    public final /* synthetic */ long c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r(C5810f5 f5Var, Context context, long j) {
        super(0);
        this.a = f5Var;
        this.f4561b = context;
        this.c = j;
    }

    /* renamed from: a */
    public final Unit invoke() {
        if (C5996s.d.compareAndSet(false, true)) {
            ((ScheduledThreadPoolExecutor) C5914m4.c.getValue()).execute(new C3400OooOooo(this.a, this.f4561b, this.c, 4));
            return Unit.INSTANCE;
        }
        C5810f5 f5Var = this.a;
        if (f5Var == null) {
            return null;
        }
        ((C5825g5) f5Var).c("AdAudioTracker", "Audio volume tracking is already started");
        return Unit.INSTANCE;
    }

    public static final void a(C5810f5 f5Var, Context context, long j) {
        if (f5Var != null) {
            ((C5825g5) f5Var).c("AdAudioTracker", "Starting audio volume tracking");
        }
        if (C5996s.f4565b == null) {
            Object systemService = context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            C5996s.f4565b = (AudioManager) systemService;
        }
        C5996s sVar = C5996s.a;
        C5996s.a(j);
        C5969q qVar = new C5969q(j);
        C5996s.h = qVar;
        Kb.f().a(new int[]{102, 101}, (Function1) qVar);
        C5996s.c = new C5924n();
        context.registerReceiver(C5996s.c, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
        C5996s.a(Float.valueOf(sVar.a()));
    }
}
