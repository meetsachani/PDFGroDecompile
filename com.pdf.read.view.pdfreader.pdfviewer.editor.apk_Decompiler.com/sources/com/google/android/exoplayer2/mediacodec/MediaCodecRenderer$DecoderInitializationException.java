package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOoo0O.C4477OooO0o0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public class MediaCodecRenderer$DecoderInitializationException extends Exception {
    private static final int CUSTOM_ERROR_CODE_BASE = -50000;
    private static final int DECODER_QUERY_ERROR = -49998;
    private static final int NO_SUITABLE_DECODER_ERROR = -49999;
    @Nullable
    public final C4477OooO0o0 codecInfo;
    @Nullable
    public final String diagnosticInfo;
    @Nullable
    public final MediaCodecRenderer$DecoderInitializationException fallbackDecoderInitializationException;
    public final String mimeType;
    public final boolean secureDecoderRequired;

    public MediaCodecRenderer$DecoderInitializationException(Oooo000 oooo000, @Nullable Throwable th, boolean z, int i) {
        this("Decoder init failed: [" + i + "], " + oooo000, th, oooo000.o0000oO0, z, (C4477OooO0o0) null, buildCustomDiagnosticInfo(i), (MediaCodecRenderer$DecoderInitializationException) null);
    }

    private static String buildCustomDiagnosticInfo(int i) {
        String str = i < 0 ? "neg_" : "";
        return "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_" + str + Math.abs(i);
    }

    /* access modifiers changed from: private */
    @CheckResult
    public MediaCodecRenderer$DecoderInitializationException copyWithFallbackException(MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException) {
        return new MediaCodecRenderer$DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, mediaCodecRenderer$DecoderInitializationException);
    }

    @Nullable
    private static String getDiagnosticInfoV21(@Nullable Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public MediaCodecRenderer$DecoderInitializationException(Oooo000 oooo000, @Nullable Throwable th, boolean z, C4477OooO0o0 oooO0o0) {
        this("Decoder init failed: " + oooO0o0.HISPj7KHQ7 + ", " + oooo000, th, oooo000.o0000oO0, z, oooO0o0, C4650Oooo0o0.HISPj7KHQ7 >= 21 ? getDiagnosticInfoV21(th) : null, (MediaCodecRenderer$DecoderInitializationException) null);
    }

    private MediaCodecRenderer$DecoderInitializationException(String str, @Nullable Throwable th, String str2, boolean z, @Nullable C4477OooO0o0 oooO0o0, @Nullable String str3, @Nullable MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException) {
        super(str, th);
        this.mimeType = str2;
        this.secureDecoderRequired = z;
        this.codecInfo = oooO0o0;
        this.diagnosticInfo = str3;
        this.fallbackDecoderInitializationException = mediaCodecRenderer$DecoderInitializationException;
    }
}
