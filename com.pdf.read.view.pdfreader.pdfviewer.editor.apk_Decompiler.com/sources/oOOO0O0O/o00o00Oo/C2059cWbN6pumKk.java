package oOOO0O0O.o00O00oO;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O00oO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2059cWbN6pumKk extends AudioDeviceCallback {
    public final /* synthetic */ C2014OooO00o HISPj7KHQ7;

    public C2059cWbN6pumKk(C2014OooO00o oooO00o) {
        this.HISPj7KHQ7 = oooO00o;
    }

    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        C2014OooO00o oooO00o = this.HISPj7KHQ7;
        oooO00o.BsUTWEAMAI(C2010BsUTWEAMAI.eyd3OXAZgV(oooO00o.context, oooO00o.audioAttributes, oooO00o.routedDevice));
    }

    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        C2014OooO00o oooO00o = this.HISPj7KHQ7;
        C2015OooO0O0 Wja3o2vx62 = oooO00o.routedDevice;
        int i = C1919OooOo0o.HISPj7KHQ7;
        int length = audioDeviceInfoArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            } else if (C1919OooOo0o.HISPj7KHQ7(audioDeviceInfoArr[i2], Wja3o2vx62)) {
                oooO00o.routedDevice = null;
                break;
            } else {
                i2++;
            }
        }
        oooO00o.BsUTWEAMAI(C2010BsUTWEAMAI.eyd3OXAZgV(oooO00o.context, oooO00o.audioAttributes, oooO00o.routedDevice));
    }
}
