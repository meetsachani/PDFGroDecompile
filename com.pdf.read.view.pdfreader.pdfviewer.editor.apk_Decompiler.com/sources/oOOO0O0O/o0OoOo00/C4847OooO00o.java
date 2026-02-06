package oOOO0O0O.o0oOoo00;

import android.media.AudioFormat;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o00O00oO.C2045Oooo0OO;
import oOOO0O0O.o00O0OOo.OooO0OO;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0Oo.C4263OyIbF7L6XB;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0oOoo00.OooO00o  reason: case insensitive filesystem */
public final class C4847OooO00o {
    @Nullable
    private Handler handler;
    @Nullable
    private Spatializer$OnSpatializerStateChangedListener listener;
    private final boolean spatializationSupported;
    private final Spatializer spatializer;

    public C4847OooO00o(Spatializer spatializer2) {
        this.spatializer = spatializer2;
        this.spatializationSupported = spatializer2.getImmersiveAudioLevel() != 0;
    }

    public final boolean BsUTWEAMAI() {
        return this.spatializationSupported;
    }

    public final boolean DxDJysLV5r() {
        return this.spatializer.isEnabled();
    }

    public final boolean HISPj7KHQ7(Oooo000 oooo000, C4263OyIbF7L6XB oyIbF7L6XB) {
        boolean equals = MimeTypes.AUDIO_E_AC3_JOC.equals(oooo000.o0000oO0);
        int i = oooo000.o000O00O;
        if (equals && i == 16) {
            i = 12;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(C4650Oooo0o0.OooO0o0(i));
        int i2 = oooo000.o000O0;
        if (i2 != -1) {
            channelMask.setSampleRate(i2);
        }
        return this.spatializer.canBeSpatialized(oyIbF7L6XB.HISPj7KHQ7().HISPj7KHQ7, channelMask.build());
    }

    public final void R7N8DF4OVS() {
        Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener = this.listener;
        if (spatializer$OnSpatializerStateChangedListener != null && this.handler != null) {
            this.spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            Handler handler2 = this.handler;
            int i = C4650Oooo0o0.HISPj7KHQ7;
            handler2.removeCallbacksAndMessages((Object) null);
            this.handler = null;
            this.listener = null;
        }
    }

    public final void Wja3o2vx62(OooO0o oooO0o, Looper looper) {
        if (this.listener == null && this.handler == null) {
            this.listener = new OooO0OO(oooO0o, 1);
            Handler handler2 = new Handler(looper);
            this.handler = handler2;
            this.spatializer.addOnSpatializerStateChangedListener(new C2045Oooo0OO(handler2, 0), this.listener);
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.spatializer.isAvailable();
    }
}
