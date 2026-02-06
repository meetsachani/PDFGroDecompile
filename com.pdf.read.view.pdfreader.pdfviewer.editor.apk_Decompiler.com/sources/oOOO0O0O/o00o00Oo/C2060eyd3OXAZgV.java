package oOOO0O0O.o00O00oO;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioProfile;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.HISPj7KHQ7;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o.C1938OooO;
import oOOO0O0O.o0Ooo.o00O0O;

/* renamed from: oOOO0O0O.o00O00oO.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C2060eyd3OXAZgV {
    public static C2010BsUTWEAMAI HISPj7KHQ7(AudioManager audioManager, SJowARcXwM sJowARcXwM) {
        List OooOOOO = audioManager.getDirectProfilesForAttributes(sJowARcXwM.HISPj7KHQ7().HISPj7KHQ7);
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(HISPj7KHQ7.HISPj7KHQ7(12)));
        for (int i = 0; i < OooOOOO.size(); i++) {
            AudioProfile BsUTWEAMAI = C1938OooO.BsUTWEAMAI(OooOOOO.get(i));
            if (BsUTWEAMAI.getEncapsulationType() != 1) {
                int OooOOoo = BsUTWEAMAI.getFormat();
                if (!C1919OooOo0o.OooOOoo(OooOOoo)) {
                    if (!C2010BsUTWEAMAI.Wja3o2vx62.containsKey(Integer.valueOf(OooOOoo))) {
                    }
                }
                if (hashMap.containsKey(Integer.valueOf(OooOOoo))) {
                    Set set = (Set) hashMap.get(Integer.valueOf(OooOOoo));
                    set.getClass();
                    set.addAll(HISPj7KHQ7.HISPj7KHQ7(BsUTWEAMAI.getChannelMasks()));
                } else {
                    hashMap.put(Integer.valueOf(OooOOoo), new HashSet(HISPj7KHQ7.HISPj7KHQ7(BsUTWEAMAI.getChannelMasks())));
                }
            }
        }
        o00O0O builder = ImmutableList.builder();
        for (Map.Entry entry : hashMap.entrySet()) {
            builder.Ooooo0o(new C2011DxDJysLV5r(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new C2010BsUTWEAMAI(builder.OoooooO());
    }

    public static C2015OooO0O0 Wja3o2vx62(AudioManager audioManager, SJowARcXwM sJowARcXwM) {
        try {
            audioManager.getClass();
            List OooO0oo = audioManager.getAudioDevicesForAttributes(sJowARcXwM.HISPj7KHQ7().HISPj7KHQ7);
            if (OooO0oo.isEmpty()) {
                return null;
            }
            return new C2015OooO0O0((AudioDeviceInfo) OooO0oo.get(0));
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
