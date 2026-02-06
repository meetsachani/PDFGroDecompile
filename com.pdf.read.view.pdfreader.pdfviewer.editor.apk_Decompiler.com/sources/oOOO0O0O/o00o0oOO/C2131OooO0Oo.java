package oOOO0O0O.o00O0OOo;

import android.media.AudioFormat;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00oO.C2045Oooo0OO;

/* renamed from: oOOO0O0O.o00O0OOo.OooO0Oo  reason: case insensitive filesystem */
public final class C2131OooO0Oo {
    private Handler handler;
    private Spatializer$OnSpatializerStateChangedListener listener;
    private final boolean spatializationSupported;
    private final Spatializer spatializer;

    public C2131OooO0Oo(Spatializer spatializer2) {
        this.spatializer = spatializer2;
        this.spatializationSupported = spatializer2.getImmersiveAudioLevel() != 0;
    }

    public final boolean BsUTWEAMAI() {
        return this.spatializationSupported;
    }

    public final boolean DxDJysLV5r() {
        return this.spatializer.isEnabled();
    }

    public final boolean HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, SJowARcXwM sJowARcXwM) {
        boolean equals = MimeTypes.AUDIO_E_AC3_JOC.equals(wja3o2vx62.OooO0o0);
        int i = wja3o2vx62.OooOOoo;
        if (equals && i == 16) {
            i = 12;
        }
        int OooO0oo = C1919OooOo0o.OooO0oo(i);
        if (OooO0oo == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(OooO0oo);
        int i2 = wja3o2vx62.OooOo00;
        if (i2 != -1) {
            channelMask.setSampleRate(i2);
        }
        return this.spatializer.canBeSpatialized(sJowARcXwM.HISPj7KHQ7().HISPj7KHQ7, channelMask.build());
    }

    public final void R7N8DF4OVS() {
        Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener = this.listener;
        if (spatializer$OnSpatializerStateChangedListener != null && this.handler != null) {
            this.spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            Handler handler2 = this.handler;
            int i = C1919OooOo0o.HISPj7KHQ7;
            handler2.removeCallbacksAndMessages((Object) null);
            this.handler = null;
            this.listener = null;
        }
    }

    public final void Wja3o2vx62(OooO oooO, Looper looper) {
        if (this.listener == null && this.handler == null) {
            this.listener = new OooO0OO(oooO, 0);
            Handler handler2 = new Handler(looper);
            this.handler = handler2;
            this.spatializer.addOnSpatializerStateChangedListener(new C2045Oooo0OO(handler2, 0), this.listener);
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.spatializer.isAvailable();
    }
}
