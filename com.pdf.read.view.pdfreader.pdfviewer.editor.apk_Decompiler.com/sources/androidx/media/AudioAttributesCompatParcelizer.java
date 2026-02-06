package androidx.media;

import oOOO0O0O.o00o000O.C2692HISPj7KHQ7;

public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(C2692HISPj7KHQ7 hISPj7KHQ7) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        Object obj = audioAttributesCompat.HISPj7KHQ7;
        if (hISPj7KHQ7.SJowARcXwM(1)) {
            obj = hISPj7KHQ7.OooO0Oo();
        }
        audioAttributesCompat.HISPj7KHQ7 = (AudioAttributesImpl) obj;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, C2692HISPj7KHQ7 hISPj7KHQ7) {
        hISPj7KHQ7.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.HISPj7KHQ7;
        hISPj7KHQ7.OooO0o0(1);
        hISPj7KHQ7.OooOOO0(audioAttributesImpl);
    }
}
