package oOOO0O0O.o00O00oO;

import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;

public final class Oooo0 {
    private final AudioTrack audioTrack;
    private final C2014OooO00o capabilitiesReceiver;
    private AudioRouting.OnRoutingChangedListener listener = new C2043Oooo00o(this);

    public Oooo0(AudioTrack audioTrack2, C2014OooO00o oooO00o) {
        this.audioTrack = audioTrack2;
        this.capabilitiesReceiver = oooO00o;
        audioTrack2.addOnRoutingChangedListener(this.listener, new Handler(Looper.myLooper()));
    }

    /* access modifiers changed from: private */
    public void Wja3o2vx62(AudioRouting audioRouting) {
        if (this.listener != null && audioRouting.getRoutedDevice() != null) {
            this.capabilitiesReceiver.SJowARcXwM(audioRouting.getRoutedDevice());
        }
    }

    public void eyd3OXAZgV() {
        AudioTrack audioTrack2 = this.audioTrack;
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = this.listener;
        onRoutingChangedListener.getClass();
        audioTrack2.removeOnRoutingChangedListener(onRoutingChangedListener);
        this.listener = null;
    }
}
