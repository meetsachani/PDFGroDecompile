package com.inmobi.media;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import oOOO0O0O.o00o0Oo.C2815SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.d7  reason: case insensitive filesystem */
public final class C5782d7 extends ContentObserver implements R6 {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f4480b;
    public int c = -1;
    public final /* synthetic */ C5812f7 d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5782d7(C5812f7 f7Var, String str, Context context, Handler handler) {
        super(handler);
        C8255OooO0o0.OooOOO0(str, "mJsCallbackNamespace");
        this.d = f7Var;
        this.a = str;
        this.f4480b = context;
    }

    public static final void a(C5782d7 d7Var, C5812f7 f7Var, boolean z) {
        C8255OooO0o0.OooOOO0(d7Var, "this$0");
        C8255OooO0o0.OooOOO0(f7Var, "this$1");
        Context context = d7Var.f4480b;
        if (context != null) {
            Object systemService = context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                try {
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume != d7Var.c) {
                        d7Var.c = streamVolume;
                        C5810f5 f5Var = f7Var.f4492b;
                        if (f5Var != null) {
                            ((C5825g5) f5Var).a("MraidMediaProcessor", "volume change detected - " + z);
                        }
                        String str = d7Var.a;
                        C5810f5 f5Var2 = f7Var.f4492b;
                        if (f5Var2 != null) {
                            ((C5825g5) f5Var2).c("MraidMediaProcessor", "fireDeviceVolumeChangeEvent");
                        }
                        Ya ya = f7Var.a;
                        if (ya != null) {
                            ya.a(str, "fireDeviceVolumeChangeEvent(" + streamVolume + ");");
                        }
                    }
                } catch (Exception e) {
                    C5810f5 f5Var3 = f7Var.f4492b;
                    if (f5Var3 != null) {
                        ((C5825g5) f5Var3).a("MraidMediaProcessor", "Unexpected error in volume listener", e);
                    }
                }
            }
        }
    }

    public final void b() {
        Context d2 = Kb.d();
        if (d2 != null) {
            d2.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
        }
    }

    public final void onChange(boolean z) {
        super.onChange(z);
        ((ScheduledThreadPoolExecutor) C5914m4.f4532b.getValue()).execute(new C2815SJowARcXwM(this, this.d, z));
    }

    public final void a() {
        Context d2 = Kb.d();
        if (d2 != null) {
            d2.getContentResolver().unregisterContentObserver(this);
        }
    }
}
