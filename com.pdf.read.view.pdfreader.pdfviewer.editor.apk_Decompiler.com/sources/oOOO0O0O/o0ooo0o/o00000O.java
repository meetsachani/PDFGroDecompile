package oOOO0O0O.o0OOo0O;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class o00000O {
    private static final String TAG = "StreamVolumeManager";
    private static final String VOLUME_CHANGED_ACTION = "android.media.VOLUME_CHANGED_ACTION";
    private static final int VOLUME_FLAGS = 1;
    private final Context applicationContext;
    private final AudioManager audioManager;
    /* access modifiers changed from: private */
    public final Handler eventHandler;
    private final o00000 listener;
    private boolean muted;
    @Nullable
    private o00000O0 receiver;
    private int streamType = 3;
    private int volume;

    public o00000O(Context context, Handler handler, OooOo00 oooOo00) {
        Context applicationContext2 = context.getApplicationContext();
        this.applicationContext = applicationContext2;
        this.eventHandler = handler;
        this.listener = oooOo00;
        AudioManager audioManager2 = (AudioManager) applicationContext2.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        C3607eyd3OXAZgV.OooO0o0(audioManager2);
        this.audioManager = audioManager2;
        this.volume = DxDJysLV5r(audioManager2, 3);
        int i = this.streamType;
        this.muted = C4650Oooo0o0.HISPj7KHQ7 >= 23 ? audioManager2.isStreamMute(i) : DxDJysLV5r(audioManager2, i) == 0;
        o00000O0 o00000o0 = new o00000O0(this);
        try {
            C4650Oooo0o0.OooOo(applicationContext2, o00000o0, new IntentFilter(VOLUME_CHANGED_ACTION));
            this.receiver = o00000o0;
        } catch (RuntimeException e) {
            C4632OooOOOo.cWbN6pumKk(TAG, "Error registering stream volume receiver", e);
        }
    }

    public static int DxDJysLV5r(AudioManager audioManager2, int i) {
        try {
            return audioManager2.getStreamVolume(i);
        } catch (RuntimeException e) {
            C4632OooOOOo.cWbN6pumKk(TAG, "Could not retrieve stream volume for stream type " + i, e);
            return audioManager2.getStreamMaxVolume(i);
        }
    }

    public final void BsUTWEAMAI() {
        o00000O0 o00000o0 = this.receiver;
        if (o00000o0 != null) {
            try {
                this.applicationContext.unregisterReceiver(o00000o0);
            } catch (RuntimeException e) {
                C4632OooOOOo.cWbN6pumKk(TAG, "Error unregistering stream volume receiver", e);
            }
            this.receiver = null;
        }
    }

    public final void R7N8DF4OVS(int i) {
        if (this.streamType != i) {
            this.streamType = i;
            cWbN6pumKk();
            C4159OooOo0o oooOo0o = ((OooOo00) this.listener).o0000OO0;
            o00000O Oooo000 = oooOo0o.streamVolumeManager;
            C4150OooOO0 oooOO0 = new C4150OooOO0(0, Oooo000.eyd3OXAZgV(), Oooo000.Wja3o2vx62());
            if (!oooOO0.equals(oooOo0o.deviceInfo)) {
                oooOo0o.deviceInfo = oooOO0;
                oooOo0o.listeners.SJowARcXwM(29, new R7N8DF4OVS(oooOO0, 19));
            }
        }
    }

    public final int Wja3o2vx62() {
        return this.audioManager.getStreamMaxVolume(this.streamType);
    }

    public final void cWbN6pumKk() {
        int DxDJysLV5r = DxDJysLV5r(this.audioManager, this.streamType);
        AudioManager audioManager2 = this.audioManager;
        int i = this.streamType;
        boolean isStreamMute = C4650Oooo0o0.HISPj7KHQ7 >= 23 ? audioManager2.isStreamMute(i) : DxDJysLV5r(audioManager2, i) == 0;
        if (this.volume != DxDJysLV5r || this.muted != isStreamMute) {
            this.volume = DxDJysLV5r;
            this.muted = isStreamMute;
            ((OooOo00) this.listener).o0000OO0.listeners.SJowARcXwM(30, new C4154OooOOo(DxDJysLV5r, isStreamMute));
        }
    }

    public final int eyd3OXAZgV() {
        if (C4650Oooo0o0.HISPj7KHQ7 >= 28) {
            return this.audioManager.getStreamMinVolume(this.streamType);
        }
        return 0;
    }
}
