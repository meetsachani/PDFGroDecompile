package oOOO0O0O.o0OOo0O;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o0OOo0Oo.C4263OyIbF7L6XB;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4199cWbN6pumKk {
    private static final int AUDIOFOCUS_GAIN = 1;
    private static final int AUDIOFOCUS_GAIN_TRANSIENT = 2;
    private static final int AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE = 4;
    private static final int AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK = 3;
    private static final int AUDIOFOCUS_NONE = 0;
    private static final int AUDIO_FOCUS_STATE_HAVE_FOCUS = 1;
    private static final int AUDIO_FOCUS_STATE_LOSS_TRANSIENT = 2;
    private static final int AUDIO_FOCUS_STATE_LOSS_TRANSIENT_DUCK = 3;
    private static final int AUDIO_FOCUS_STATE_NO_FOCUS = 0;
    private static final String TAG = "AudioFocusManager";
    private static final float VOLUME_MULTIPLIER_DEFAULT = 1.0f;
    private static final float VOLUME_MULTIPLIER_DUCK = 0.2f;
    @Nullable
    private C4263OyIbF7L6XB audioAttributes;
    private AudioFocusRequest audioFocusRequest;
    private int audioFocusState;
    private final AudioManager audioManager;
    private int focusGainToRequest;
    private final C4138BsUTWEAMAI focusListener;
    @Nullable
    private C4196R7N8DF4OVS playerControl;
    private boolean rebuildAudioFocusRequest;
    private float volumeMultiplier = 1.0f;

    public C4199cWbN6pumKk(Context context, Handler handler, OooOo00 oooOo00) {
        AudioManager audioManager2 = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        audioManager2.getClass();
        this.audioManager = audioManager2;
        this.playerControl = oooOo00;
        this.focusListener = new C4138BsUTWEAMAI(this, handler);
        this.audioFocusState = 0;
    }

    public final void BsUTWEAMAI() {
        if (!C4650Oooo0o0.HISPj7KHQ7(this.audioAttributes, (Object) null)) {
            this.audioAttributes = null;
            this.focusGainToRequest = 0;
        }
    }

    public final void DxDJysLV5r() {
        this.playerControl = null;
        HISPj7KHQ7();
    }

    public final void HISPj7KHQ7() {
        if (this.audioFocusState != 0) {
            if (C4650Oooo0o0.HISPj7KHQ7 >= 26) {
                AudioFocusRequest audioFocusRequest2 = this.audioFocusRequest;
                if (audioFocusRequest2 != null) {
                    this.audioManager.abandonAudioFocusRequest(audioFocusRequest2);
                }
            } else {
                this.audioManager.abandonAudioFocus(this.focusListener);
            }
            R7N8DF4OVS(0);
        }
    }

    public final void R7N8DF4OVS(int i) {
        if (this.audioFocusState != i) {
            this.audioFocusState = i;
            float f = i == 3 ? VOLUME_MULTIPLIER_DUCK : 1.0f;
            if (this.volumeMultiplier != f) {
                this.volumeMultiplier = f;
                C4196R7N8DF4OVS r7n8df4ovs = this.playerControl;
                if (r7n8df4ovs != null) {
                    ((OooOo00) r7n8df4ovs).o0000OO0.o00000Oo();
                }
            }
        }
    }

    public final boolean SJowARcXwM() {
        C4263OyIbF7L6XB oyIbF7L6XB = this.audioAttributes;
        return oyIbF7L6XB != null && oyIbF7L6XB.o0000OO0 == 1;
    }

    public final void Wja3o2vx62(int i) {
        C4196R7N8DF4OVS r7n8df4ovs = this.playerControl;
        if (r7n8df4ovs != null) {
            C4159OooOo0o oooOo0o = ((OooOo00) r7n8df4ovs).o0000OO0;
            boolean o00O0O = oooOo0o.o00O0O();
            int i2 = 1;
            if (o00O0O && i != 1) {
                i2 = 2;
            }
            oooOo0o.o0000OOO(i, i2, o00O0O);
        }
    }

    public final int cWbN6pumKk(int i, boolean z) {
        int i2;
        if (i == 1 || this.focusGainToRequest != 1) {
            HISPj7KHQ7();
            return z ? 1 : -1;
        } else if (!z) {
            return -1;
        } else {
            if (this.audioFocusState != 1) {
                if (C4650Oooo0o0.HISPj7KHQ7 >= 26) {
                    AudioFocusRequest audioFocusRequest2 = this.audioFocusRequest;
                    if (audioFocusRequest2 == null || this.rebuildAudioFocusRequest) {
                        AudioFocusRequest.Builder builder = audioFocusRequest2 == null ? new AudioFocusRequest.Builder(this.focusGainToRequest) : new AudioFocusRequest.Builder(this.audioFocusRequest);
                        boolean SJowARcXwM = SJowARcXwM();
                        C4263OyIbF7L6XB oyIbF7L6XB = this.audioAttributes;
                        oyIbF7L6XB.getClass();
                        this.audioFocusRequest = builder.setAudioAttributes(oyIbF7L6XB.HISPj7KHQ7().HISPj7KHQ7).setWillPauseWhenDucked(SJowARcXwM).setOnAudioFocusChangeListener(this.focusListener).build();
                        this.rebuildAudioFocusRequest = false;
                    }
                    i2 = this.audioManager.requestAudioFocus(this.audioFocusRequest);
                } else {
                    AudioManager audioManager2 = this.audioManager;
                    C4138BsUTWEAMAI bsUTWEAMAI = this.focusListener;
                    C4263OyIbF7L6XB oyIbF7L6XB2 = this.audioAttributes;
                    oyIbF7L6XB2.getClass();
                    i2 = audioManager2.requestAudioFocus(bsUTWEAMAI, C4650Oooo0o0.OooOO0O(oyIbF7L6XB2.o0000OOO), this.focusGainToRequest);
                }
                if (i2 == 1) {
                    R7N8DF4OVS(1);
                } else {
                    R7N8DF4OVS(0);
                    return -1;
                }
            }
            return 1;
        }
    }

    public final float eyd3OXAZgV() {
        return this.volumeMultiplier;
    }
}
