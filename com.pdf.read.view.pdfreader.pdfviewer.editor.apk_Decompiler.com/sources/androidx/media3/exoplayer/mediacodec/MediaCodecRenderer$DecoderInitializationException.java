package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import androidx.media3.common.Wja3o2vx62;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0O00.OooO0o;

public class MediaCodecRenderer$DecoderInitializationException extends Exception {
    private static final int CUSTOM_ERROR_CODE_BASE = -50000;
    private static final int DECODER_QUERY_ERROR = -49998;
    private static final int NO_SUITABLE_DECODER_ERROR = -49999;
    public final OooO0o codecInfo;
    public final String diagnosticInfo;
    public final MediaCodecRenderer$DecoderInitializationException fallbackDecoderInitializationException;
    public final String mimeType;
    public final boolean secureDecoderRequired;

    public MediaCodecRenderer$DecoderInitializationException(Wja3o2vx62 wja3o2vx62, Throwable th, boolean z, int i) {
        this("Decoder init failed: [" + i + "], " + wja3o2vx62, th, wja3o2vx62.OooO0o0, z, (OooO0o) null, buildCustomDiagnosticInfo(i), (MediaCodecRenderer$DecoderInitializationException) null);
    }

    private static String buildCustomDiagnosticInfo(int i) {
        String str = i < 0 ? "neg_" : "";
        return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + str + Math.abs(i);
    }

    /* access modifiers changed from: private */
    public MediaCodecRenderer$DecoderInitializationException copyWithFallbackException(MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException) {
        return new MediaCodecRenderer$DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, mediaCodecRenderer$DecoderInitializationException);
    }

    private static String getDiagnosticInfoV21(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public MediaCodecRenderer$DecoderInitializationException(Wja3o2vx62 wja3o2vx62, Throwable th, boolean z, OooO0o oooO0o) {
        this("Decoder init failed: " + oooO0o.HISPj7KHQ7 + ", " + wja3o2vx62, th, wja3o2vx62.OooO0o0, z, oooO0o, C1919OooOo0o.HISPj7KHQ7 >= 21 ? getDiagnosticInfoV21(th) : null, (MediaCodecRenderer$DecoderInitializationException) null);
    }

    private MediaCodecRenderer$DecoderInitializationException(String str, Throwable th, String str2, boolean z, OooO0o oooO0o, String str3, MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException) {
        super(str, th);
        this.mimeType = str2;
        this.secureDecoderRequired = z;
        this.codecInfo = oooO0o;
        this.diagnosticInfo = str3;
        this.fallbackDecoderInitializationException = mediaCodecRenderer$DecoderInitializationException;
    }
}
