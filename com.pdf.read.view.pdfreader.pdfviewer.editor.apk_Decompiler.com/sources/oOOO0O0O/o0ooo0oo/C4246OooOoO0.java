package oOOO0O0O.o0OOo0Oo;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.google.android.exoplayer2.audio.AudioSink$InitializationException;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0Oo.OooOoO0  reason: case insensitive filesystem */
public final class C4246OooOoO0 {
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final Oooo000 HISPj7KHQ7;
    public final C4232OooO0Oo[] OyIbF7L6XB;
    public final int R7N8DF4OVS;
    public final int SJowARcXwM;
    public final int Wja3o2vx62;
    public final int cWbN6pumKk;
    public final int eyd3OXAZgV;

    public C4246OooOoO0(Oooo000 oooo000, int i, int i2, int i3, int i4, int i5, int i6, int i7, C4232OooO0Oo[] oooO0OoArr) {
        this.HISPj7KHQ7 = oooo000;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = i3;
        this.BsUTWEAMAI = i4;
        this.R7N8DF4OVS = i5;
        this.cWbN6pumKk = i6;
        this.SJowARcXwM = i7;
        this.OyIbF7L6XB = oooO0OoArr;
    }

    public static AudioAttributes eyd3OXAZgV(C4263OyIbF7L6XB oyIbF7L6XB, boolean z) {
        return z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : oyIbF7L6XB.HISPj7KHQ7().HISPj7KHQ7;
    }

    public final AudioTrack HISPj7KHQ7(boolean z, C4263OyIbF7L6XB oyIbF7L6XB, int i) {
        int i2 = this.eyd3OXAZgV;
        try {
            AudioTrack Wja3o2vx622 = Wja3o2vx62(z, oyIbF7L6XB, i);
            int state = Wja3o2vx622.getState();
            if (state == 1) {
                return Wja3o2vx622;
            }
            try {
                Wja3o2vx622.release();
            } catch (Exception unused) {
            }
            throw new AudioSink$InitializationException(state, this.BsUTWEAMAI, this.R7N8DF4OVS, this.SJowARcXwM, this.HISPj7KHQ7, i2 == 1, (Exception) null);
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new AudioSink$InitializationException(0, this.BsUTWEAMAI, this.R7N8DF4OVS, this.SJowARcXwM, this.HISPj7KHQ7, i2 == 1, e);
        }
    }

    public final AudioTrack Wja3o2vx62(boolean z, C4263OyIbF7L6XB oyIbF7L6XB, int i) {
        int i2 = C4650Oooo0o0.HISPj7KHQ7;
        int i3 = this.cWbN6pumKk;
        int i4 = this.R7N8DF4OVS;
        int i5 = this.BsUTWEAMAI;
        if (i2 >= 29) {
            AudioFormat OooO0o0 = C4250OooOooO.OooO0o0(i5, i4, i3);
            AudioAttributes eyd3OXAZgV2 = eyd3OXAZgV(oyIbF7L6XB, z);
            boolean z2 = true;
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(eyd3OXAZgV2).setAudioFormat(OooO0o0).setTransferMode(1).setBufferSizeInBytes(this.SJowARcXwM).setSessionId(i);
            if (this.eyd3OXAZgV != 1) {
                z2 = false;
            }
            return sessionId.setOffloadedPlayback(z2).build();
        } else if (i2 >= 21) {
            return new AudioTrack(eyd3OXAZgV(oyIbF7L6XB, z), C4250OooOooO.OooO0o0(i5, i4, i3), this.SJowARcXwM, 1, i);
        } else {
            int OooOO0O = C4650Oooo0o0.OooOO0O(oyIbF7L6XB.o0000OOO);
            if (i == 0) {
                return new AudioTrack(OooOO0O, this.BsUTWEAMAI, this.R7N8DF4OVS, this.cWbN6pumKk, this.SJowARcXwM, 1);
            }
            return new AudioTrack(OooOO0O, this.BsUTWEAMAI, this.R7N8DF4OVS, this.cWbN6pumKk, this.SJowARcXwM, 1, i);
        }
    }
}
