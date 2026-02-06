package oOOO0O0O.o00O00o0;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class cWbN6pumKk {
    private static final int AUDIOFOCUS_GAIN = 1;
    private static final int AUDIOFOCUS_GAIN_TRANSIENT = 2;
    private static final int AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE = 4;
    private static final int AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK = 3;
    private static final int AUDIOFOCUS_NONE = 0;
    private static final int AUDIO_FOCUS_STATE_HAVE_FOCUS = 2;
    private static final int AUDIO_FOCUS_STATE_LOSS_TRANSIENT = 3;
    private static final int AUDIO_FOCUS_STATE_LOSS_TRANSIENT_DUCK = 4;
    private static final int AUDIO_FOCUS_STATE_NOT_REQUESTED = 0;
    private static final int AUDIO_FOCUS_STATE_NO_FOCUS = 1;
    private static final String TAG = "AudioFocusManager";
    private static final float VOLUME_MULTIPLIER_DEFAULT = 1.0f;
    private static final float VOLUME_MULTIPLIER_DUCK = 0.2f;
    private SJowARcXwM audioAttributes;
    private AudioFocusRequest audioFocusRequest;
    private int audioFocusState;
    private final AudioManager audioManager;
    private int focusGainToRequest;
    private final BsUTWEAMAI focusListener;
    private R7N8DF4OVS playerControl;
    private boolean rebuildAudioFocusRequest;
    private float volumeMultiplier = 1.0f;

    public cWbN6pumKk(Context context, Handler handler, OooOo oooOo) {
        AudioManager audioManager2 = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        audioManager2.getClass();
        this.audioManager = audioManager2;
        this.playerControl = oooOo;
        this.focusListener = new BsUTWEAMAI(this, handler);
        this.audioFocusState = 0;
    }

    public final void BsUTWEAMAI() {
        if (!C1919OooOo0o.HISPj7KHQ7(this.audioAttributes, (Object) null)) {
            this.audioAttributes = null;
            this.focusGainToRequest = 0;
        }
    }

    public final void DxDJysLV5r() {
        this.playerControl = null;
        HISPj7KHQ7();
        R7N8DF4OVS(0);
    }

    public final void HISPj7KHQ7() {
        int i = this.audioFocusState;
        if (i != 1 && i != 0) {
            if (C1919OooOo0o.HISPj7KHQ7 >= 26) {
                AudioFocusRequest audioFocusRequest2 = this.audioFocusRequest;
                if (audioFocusRequest2 != null) {
                    this.audioManager.abandonAudioFocusRequest(audioFocusRequest2);
                    return;
                }
                return;
            }
            this.audioManager.abandonAudioFocus(this.focusListener);
        }
    }

    public final void R7N8DF4OVS(int i) {
        if (this.audioFocusState != i) {
            this.audioFocusState = i;
            float f = i == 4 ? VOLUME_MULTIPLIER_DUCK : 1.0f;
            if (this.volumeMultiplier != f) {
                this.volumeMultiplier = f;
                R7N8DF4OVS r7n8df4ovs = this.playerControl;
                if (r7n8df4ovs != null) {
                    ((OooOo) r7n8df4ovs).o0000OO0.o00ooo();
                }
            }
        }
    }

    public final boolean SJowARcXwM() {
        SJowARcXwM sJowARcXwM = this.audioAttributes;
        return sJowARcXwM != null && sJowARcXwM.HISPj7KHQ7 == 1;
    }

    public final void Wja3o2vx62(int i) {
        R7N8DF4OVS r7n8df4ovs = this.playerControl;
        if (r7n8df4ovs != null) {
            C1974OooOoOO oooOoOO = ((OooOo) r7n8df4ovs).o0000OO0;
            oooOoOO.o0OOO0o(i, i == -1 ? 2 : 1, oooOoOO.OoooOoo());
        }
    }

    public final int cWbN6pumKk(int i, boolean z) {
        int i2;
        int i3 = 0;
        if (i == 1 || this.focusGainToRequest != 1) {
            HISPj7KHQ7();
            R7N8DF4OVS(0);
            return 1;
        } else if (!z) {
            int i4 = this.audioFocusState;
            if (i4 != 1) {
                return i4 != 3 ? 1 : 0;
            }
            return -1;
        } else if (this.audioFocusState == 2) {
            return 1;
        } else {
            if (C1919OooOo0o.HISPj7KHQ7 >= 26) {
                AudioFocusRequest audioFocusRequest2 = this.audioFocusRequest;
                if (audioFocusRequest2 == null || this.rebuildAudioFocusRequest) {
                    AudioFocusRequest.Builder builder = audioFocusRequest2 == null ? new AudioFocusRequest.Builder(this.focusGainToRequest) : new AudioFocusRequest.Builder(this.audioFocusRequest);
                    boolean SJowARcXwM = SJowARcXwM();
                    SJowARcXwM sJowARcXwM = this.audioAttributes;
                    sJowARcXwM.getClass();
                    this.audioFocusRequest = builder.setAudioAttributes(sJowARcXwM.HISPj7KHQ7().HISPj7KHQ7).setWillPauseWhenDucked(SJowARcXwM).setOnAudioFocusChangeListener(this.focusListener).build();
                    this.rebuildAudioFocusRequest = false;
                }
                i2 = this.audioManager.requestAudioFocus(this.audioFocusRequest);
            } else {
                AudioManager audioManager2 = this.audioManager;
                BsUTWEAMAI bsUTWEAMAI = this.focusListener;
                SJowARcXwM sJowARcXwM2 = this.audioAttributes;
                sJowARcXwM2.getClass();
                int i5 = sJowARcXwM2.eyd3OXAZgV;
                if (i5 != 13) {
                    switch (i5) {
                        case 2:
                            break;
                        case 3:
                            i3 = 8;
                            break;
                        case 4:
                            i3 = 4;
                            break;
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            i3 = 5;
                            break;
                        case 6:
                            i3 = 2;
                            break;
                        default:
                            i3 = 3;
                            break;
                    }
                } else {
                    i3 = 1;
                }
                i2 = audioManager2.requestAudioFocus(bsUTWEAMAI, i3, this.focusGainToRequest);
            }
            if (i2 == 1) {
                R7N8DF4OVS(2);
                return 1;
            }
            R7N8DF4OVS(1);
            return -1;
        }
    }

    public final float eyd3OXAZgV() {
        return this.volumeMultiplier;
    }
}
