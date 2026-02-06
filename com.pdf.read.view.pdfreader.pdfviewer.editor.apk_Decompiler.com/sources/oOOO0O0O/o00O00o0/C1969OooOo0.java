package oOOO0O0O.o00O00o0;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Handler;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O00o0.OooOo0  reason: case insensitive filesystem */
public abstract class C1969OooOo0 {
    public static boolean HISPj7KHQ7(Context context, AudioDeviceInfo[] audioDeviceInfoArr) {
        if (C1919OooOo0o.HISPj7KHQ7 < 20 || !context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return true;
        }
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                return true;
            }
            int i = C1919OooOo0o.HISPj7KHQ7;
            if (i >= 26 && audioDeviceInfo.getType() == 22) {
                return true;
            }
            if (i >= 28 && audioDeviceInfo.getType() == 23) {
                return true;
            }
            if (i >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                return true;
            }
            if (i >= 33 && audioDeviceInfo.getType() == 30) {
                return true;
            }
        }
        return false;
    }

    public static void Wja3o2vx62(AudioManager audioManager, AudioDeviceCallback audioDeviceCallback, Handler handler) {
        audioManager.registerAudioDeviceCallback(audioDeviceCallback, handler);
    }
}
