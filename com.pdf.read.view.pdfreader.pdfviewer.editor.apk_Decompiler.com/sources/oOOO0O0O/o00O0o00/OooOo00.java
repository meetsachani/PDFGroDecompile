package oOOO0O0O.o00O0O00;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

public final class OooOo00 implements C2074OooOOoo {
    private final int codecKind;
    private MediaCodecInfo[] mediaCodecInfos;

    public OooOo00(boolean z, boolean z2) {
        this.codecKind = (z || z2) ? 1 : 0;
    }

    public final boolean HISPj7KHQ7(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public final boolean eyd3OXAZgV(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    public final int getCodecCount() {
        if (this.mediaCodecInfos == null) {
            this.mediaCodecInfos = new MediaCodecList(this.codecKind).getCodecInfos();
        }
        return this.mediaCodecInfos.length;
    }

    public final MediaCodecInfo getCodecInfoAt(int i) {
        if (this.mediaCodecInfos == null) {
            this.mediaCodecInfos = new MediaCodecList(this.codecKind).getCodecInfos();
        }
        return this.mediaCodecInfos[i];
    }

    public final boolean secureDecodersExplicit() {
        return true;
    }
}
