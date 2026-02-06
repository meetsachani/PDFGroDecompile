package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.content.Context;
import android.os.Looper;
import android.view.InflateException;
import androidx.lifecycle.Lifecycle;
import com.google.common.collect.ImmutableList;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6953OooO0Oo;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4173Oooo0o0;
import oOOO0O0O.o0OOo0O.C4184OoooOoO;
import oOOO0O0O.o0OOo0O.C4209o0ooOO0;
import oOOO0O0O.o0OOo0oO.C4315OooO0Oo;
import oOOO0O0O.o0Oo0.C4516OooOo0O;
import oOOO0O0O.o0Oo0.OooO0o;
import oOOO0O0O.o0Oo0OOo.C4611OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class cWbN6pumKk implements SJowARcXwM {
    public boolean o000;
    public final boolean o0000OO;
    public final Context o0000OO0;
    public final SJowARcXwM o0000OOO;
    public final C8577R7N8DF4OVS o0000OOo = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
    public final C7031OooOo0o o0000Oo;
    public final C7031OooOo0o o0000Oo0;
    public final C7031OooOo0o o0000OoO;
    public final C4611OooOoO0 o0000o;
    public final C7031OooOo0o o0000o0;
    public final C7031OooOo0o o0000o0O;
    public final C7031OooOo0o o0000o0o;
    public String o0000oO0;
    public boolean o0000oOO;
    public final Looper o0000oOo;
    public C4159OooOo0o o0000oo0;
    public DxDJysLV5r o0000ooO;
    public final R7N8DF4OVS o000O000;
    public long o000O0o;
    public final Wja3o2vx62 o000OoO;
    public o0ooOOo o000Ooo;

    public cWbN6pumKk(Context context, boolean z, SJowARcXwM sJowARcXwM, Lifecycle lifecycle) {
        C4611OooOoO0 oooOoO0;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "mediaCacheRepository");
        C8255OooO0o0.OooOOO0(lifecycle, "lifecycle");
        this.o0000OO0 = context;
        this.o0000OO = z;
        this.o0000OOO = sJowARcXwM;
        int i = C8374OooOooO.HISPj7KHQ7;
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(C6953OooO0Oo.HISPj7KHQ7);
        this.o0000Oo0 = HISPj7KHQ7;
        this.o0000Oo = HISPj7KHQ7;
        C7031OooOo0o HISPj7KHQ72 = C8503Oooooo0.HISPj7KHQ7(new eyd3OXAZgV(false, true, true));
        this.o0000OoO = HISPj7KHQ72;
        this.o0000o0 = HISPj7KHQ72;
        C7031OooOo0o HISPj7KHQ73 = C8503Oooooo0.HISPj7KHQ7((Object) null);
        this.o0000o0O = HISPj7KHQ73;
        this.o0000o0o = HISPj7KHQ73;
        try {
            oooOoO0 = new C4611OooOoO0(context);
            oooOoO0.setUseController(false);
        } catch (InflateException e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "ExoPlayerView could not be instantiated.", e, false, 8, (Object) null);
            this.o0000o0O.OooO0Oo(l.VAST_AD_EXOPLAYER_STYLED_PLAYER_VIEW_INFLATE_EXCEPTION_ERROR);
            oooOoO0 = null;
        }
        this.o0000o = oooOoO0;
        this.o0000oOo = Looper.getMainLooper();
        BsUTWEAMAI.OooO0o(new C8462OooOOo0(this.o0000o0, new c$a(this, (C9872eyd3OXAZgV<? super c$a>) null), 1), this.o0000OOo);
        this.o000O000 = new R7N8DF4OVS(this);
        this.o000OoO = new Wja3o2vx62(lifecycle, new c$e(this), new c$f(this));
    }

    public final C4611OooOoO0 BsUTWEAMAI() {
        return this.o0000o;
    }

    public final void HISPj7KHQ7(C4159OooOo0o oooOo0o, String str) {
        if (str == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "URI Source is empty", (Throwable) null, false, 12, (Object) null);
            return;
        }
        try {
            if (this.o0000OO) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "Streaming is enabled", (Throwable) null, false, 12, (Object) null);
                OooO0o oooO0o = new OooO0o(new com.facebook.login.BsUTWEAMAI(2, str, this), new C4315OooO0Oo());
                C3962HISPj7KHQ7 hISPj7KHQ7 = C4184OoooOoO.o0000OoO;
                C4173Oooo0o0 oooo0o0 = new C4173Oooo0o0();
                oooo0o0.SJowARcXwM(str);
                C4516OooOo0O HISPj7KHQ7 = oooO0o.HISPj7KHQ7(oooo0o0.HISPj7KHQ7());
                oooOo0o.o0000Oo();
                List singletonList = Collections.singletonList(HISPj7KHQ7);
                oooOo0o.o0000Oo();
                oooOo0o.o0000Ooo(singletonList);
            } else {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "Streaming is disabled", (Throwable) null, false, 12, (Object) null);
                C3962HISPj7KHQ7 hISPj7KHQ72 = C4184OoooOoO.o0000OoO;
                C4173Oooo0o0 oooo0o02 = new C4173Oooo0o0();
                oooo0o02.SJowARcXwM(str);
                C4184OoooOoO HISPj7KHQ72 = oooo0o02.HISPj7KHQ7();
                oooOo0o.getClass();
                oooOo0o.o00000o0(ImmutableList.of(HISPj7KHQ72));
            }
            oooOo0o.o000000O();
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "ExoPlayer setMediaItem exception", e, false, 8, (Object) null);
            this.o0000o0O.OooO0Oo(l.VAST_AD_EXOPLAYER_SET_MEDIA_ITEM_EXCEPTION_ERROR);
        }
    }

    public final Object R7N8DF4OVS(C9872eyd3OXAZgV eyd3oxazgv) {
        C4159OooOo0o oooOo0o = this.o0000oo0;
        if (oooOo0o != null) {
            C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
            oooO0O0.OooOO0();
            BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(oooOo0o, oooO0O0);
            oooOo0o.OoooO00(bsUTWEAMAI);
            oooO0O0.cWbN6pumKk(new c$b(oooOo0o, bsUTWEAMAI));
            Object OooO = oooO0O0.OooO();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (OooO != coroutineSingletons) {
                OooO = Unit.INSTANCE;
            }
            if (OooO == coroutineSingletons) {
                return OooO;
            }
        }
        return Unit.INSTANCE;
    }

    public final void Wja3o2vx62() {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "Disposing exo player", (Throwable) null, false, 12, (Object) null);
        C4611OooOoO0 oooOoO0 = this.o0000o;
        if (oooOoO0 != null) {
            oooOoO0.OooO0O0();
            oooOoO0.setPlayer((C4209o0ooOO0) null);
        }
        C4159OooOo0o oooOo0o = this.o0000oo0;
        long o0OoOo0 = oooOo0o != null ? oooOo0o.o0OoOo0() : 0;
        C4159OooOo0o oooOo0o2 = this.o0000oo0;
        boolean z = o0OoOo0 - (oooOo0o2 != null ? oooOo0o2.OooooOo() : 0) > 0;
        C4159OooOo0o oooOo0o3 = this.o0000oo0;
        if (oooOo0o3 != null) {
            this.o000O0o = oooOo0o3.OooooOo();
            oooOo0o3.o00000(this.o000O000);
            oooOo0o3.o000000o();
        }
        this.o0000oo0 = null;
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(false, false, z);
        C7031OooOo0o oooOo0o4 = this.o0000OoO;
        oooOo0o4.getClass();
        oooOo0o4.OooO0o0((Object) null, eyd3oxazgv);
    }

    public final void a(String str) {
        this.o0000oO0 = str;
        C4159OooOo0o oooOo0o = this.o0000oo0;
        if (oooOo0o != null) {
            HISPj7KHQ7(oooOo0o, str);
        }
        this.o000 = false;
        this.o000O0o = 0;
    }

    public final void b(boolean z) {
        this.o0000oOO = z;
        C4159OooOo0o oooOo0o = this.o0000oo0;
        if (oooOo0o != null) {
            oooOo0o.o0000OO0(z ? 0.0f : 1.0f);
        }
    }

    public final void destroy() {
        C6887OooO0oo.OooO0oo(this.o0000OOo, (CancellationException) null);
        this.o000OoO.destroy();
        Wja3o2vx62();
    }

    public final C7031OooOo0o f() {
        return this.o0000o0o;
    }

    public final C8501OooooOo isPlaying() {
        return this.o0000o0;
    }

    public final C8501OooooOo p() {
        return this.o0000Oo;
    }

    public final void pause() {
        this.o000 = false;
        C4159OooOo0o oooOo0o = this.o0000oo0;
        if (oooOo0o != null) {
            oooOo0o.o00000oo(false);
        }
    }

    public final void play() {
        this.o000 = true;
        C4159OooOo0o oooOo0o = this.o0000oo0;
        if (oooOo0o != null) {
            oooOo0o.o00000oo(true);
        }
    }

    public final void seekTo(long j) {
        this.o000O0o = j;
        C4159OooOo0o oooOo0o = this.o0000oo0;
        if (oooOo0o != null) {
            int OooooO0 = oooOo0o.OooooO0();
            oooOo0o.o0000Oo();
            oooOo0o.o00000O(j, OooooO0, false);
        }
    }
}
