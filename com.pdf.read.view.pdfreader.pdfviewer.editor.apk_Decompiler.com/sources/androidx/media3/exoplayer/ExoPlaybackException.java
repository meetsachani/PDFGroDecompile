package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Wja3o2vx62;
import java.io.IOException;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class ExoPlaybackException extends PlaybackException {
    private static final String FIELD_IS_RECOVERABLE = Integer.toString(1006, 36);
    private static final String FIELD_RENDERER_FORMAT = Integer.toString(1004, 36);
    private static final String FIELD_RENDERER_FORMAT_SUPPORT = Integer.toString(1005, 36);
    private static final String FIELD_RENDERER_INDEX = Integer.toString(1003, 36);
    private static final String FIELD_RENDERER_NAME = Integer.toString(1002, 36);
    private static final String FIELD_TYPE = Integer.toString(1001, 36);
    public static final int TYPE_REMOTE = 3;
    public static final int TYPE_RENDERER = 1;
    public static final int TYPE_SOURCE = 0;
    public static final int TYPE_UNEXPECTED = 2;
    final boolean isRecoverable;
    public final C2091OooOoO0 mediaPeriodId;
    public final Wja3o2vx62 rendererFormat;
    public final int rendererFormatSupport;
    public final int rendererIndex;
    public final String rendererName;
    public final int type;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    private ExoPlaybackException(int i, Throwable th, int i2) {
        this(i, th, (String) null, i2, (String) null, -1, (Wja3o2vx62) null, 4, false);
    }

    public static ExoPlaybackException createForRemote(String str) {
        return new ExoPlaybackException(3, (Throwable) null, str, 1001, (String) null, -1, (Wja3o2vx62) null, 4, false);
    }

    public static ExoPlaybackException createForRenderer(Throwable th, String str, int i, Wja3o2vx62 wja3o2vx62, int i2, boolean z, int i3) {
        return new ExoPlaybackException(1, th, (String) null, i3, str, i, wja3o2vx62, wja3o2vx62 == null ? 4 : i2, z);
    }

    public static ExoPlaybackException createForSource(IOException iOException, int i) {
        return new ExoPlaybackException(0, iOException, i);
    }

    @Deprecated
    public static ExoPlaybackException createForUnexpected(RuntimeException runtimeException) {
        return createForUnexpected(runtimeException, 1000);
    }

    private static String deriveMessage(int i, String str, String str2, int i2, Wja3o2vx62 wja3o2vx62, int i3) {
        String str3;
        String str4;
        if (i == 0) {
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(" error, index=");
            sb.append(i2);
            sb.append(", format=");
            sb.append(wja3o2vx62);
            sb.append(", format_supported=");
            int i4 = C1919OooOo0o.HISPj7KHQ7;
            if (i3 == 0) {
                str4 = "NO";
            } else if (i3 == 1) {
                str4 = "NO_UNSUPPORTED_TYPE";
            } else if (i3 == 2) {
                str4 = "NO_UNSUPPORTED_DRM";
            } else if (i3 == 3) {
                str4 = "NO_EXCEEDS_CAPABILITIES";
            } else if (i3 == 4) {
                str4 = "YES";
            } else {
                throw new IllegalStateException();
            }
            sb.append(str4);
            str3 = sb.toString();
        }
        return !TextUtils.isEmpty(str) ? C0810OooO0o.OooO0oo(str3, ": ", str) : str3;
    }

    public static ExoPlaybackException fromBundle(Bundle bundle) {
        return new ExoPlaybackException(bundle);
    }

    public ExoPlaybackException copyWithMediaPeriodId(C2091OooOoO0 oooOoO0) {
        String message = getMessage();
        int i = C1919OooOo0o.HISPj7KHQ7;
        return new ExoPlaybackException(message, getCause(), this.errorCode, this.type, this.rendererName, this.rendererIndex, this.rendererFormat, this.rendererFormatSupport, oooOoO0, this.timestampMs, this.isRecoverable);
    }

    public boolean errorInfoEquals(PlaybackException playbackException) {
        if (!super.errorInfoEquals(playbackException)) {
            return false;
        }
        int i = C1919OooOo0o.HISPj7KHQ7;
        ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
        return this.type == exoPlaybackException.type && C1919OooOo0o.HISPj7KHQ7(this.rendererName, exoPlaybackException.rendererName) && this.rendererIndex == exoPlaybackException.rendererIndex && C1919OooOo0o.HISPj7KHQ7(this.rendererFormat, exoPlaybackException.rendererFormat) && this.rendererFormatSupport == exoPlaybackException.rendererFormatSupport && C1919OooOo0o.HISPj7KHQ7(this.mediaPeriodId, exoPlaybackException.mediaPeriodId) && this.isRecoverable == exoPlaybackException.isRecoverable;
    }

    public Exception getRendererException() {
        boolean z = true;
        if (this.type != 1) {
            z = false;
        }
        C8253OooO0Oo.OooOOO0(z);
        Throwable cause = getCause();
        cause.getClass();
        return (Exception) cause;
    }

    public IOException getSourceException() {
        C8253OooO0Oo.OooOOO0(this.type == 0);
        Throwable cause = getCause();
        cause.getClass();
        return (IOException) cause;
    }

    public RuntimeException getUnexpectedException() {
        C8253OooO0Oo.OooOOO0(this.type == 2);
        Throwable cause = getCause();
        cause.getClass();
        return (RuntimeException) cause;
    }

    public Bundle toBundle() {
        Bundle bundle = super.toBundle();
        bundle.putInt(FIELD_TYPE, this.type);
        bundle.putString(FIELD_RENDERER_NAME, this.rendererName);
        bundle.putInt(FIELD_RENDERER_INDEX, this.rendererIndex);
        Wja3o2vx62 wja3o2vx62 = this.rendererFormat;
        if (wja3o2vx62 != null) {
            bundle.putBundle(FIELD_RENDERER_FORMAT, wja3o2vx62.DxDJysLV5r());
        }
        bundle.putInt(FIELD_RENDERER_FORMAT_SUPPORT, this.rendererFormatSupport);
        bundle.putBoolean(FIELD_IS_RECOVERABLE, this.isRecoverable);
        return bundle;
    }

    private ExoPlaybackException(int i, Throwable th, String str, int i2, String str2, int i3, Wja3o2vx62 wja3o2vx62, int i4, boolean z) {
        this(deriveMessage(i, str, str2, i3, wja3o2vx62, i4), th, i2, i, str2, i3, wja3o2vx62, i4, (C2091OooOoO0) null, SystemClock.elapsedRealtime(), z);
    }

    public static ExoPlaybackException createForUnexpected(RuntimeException runtimeException, int i) {
        return new ExoPlaybackException(2, runtimeException, i);
    }

    private ExoPlaybackException(Bundle bundle) {
        super(bundle);
        Wja3o2vx62 wja3o2vx62;
        this.type = bundle.getInt(FIELD_TYPE, 2);
        this.rendererName = bundle.getString(FIELD_RENDERER_NAME);
        this.rendererIndex = bundle.getInt(FIELD_RENDERER_INDEX, -1);
        Bundle bundle2 = bundle.getBundle(FIELD_RENDERER_FORMAT);
        if (bundle2 == null) {
            wja3o2vx62 = null;
        } else {
            wja3o2vx62 = Wja3o2vx62.HISPj7KHQ7(bundle2);
        }
        this.rendererFormat = wja3o2vx62;
        this.rendererFormatSupport = bundle.getInt(FIELD_RENDERER_FORMAT_SUPPORT, 4);
        this.isRecoverable = bundle.getBoolean(FIELD_IS_RECOVERABLE, false);
        this.mediaPeriodId = null;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    private ExoPlaybackException(String str, Throwable th, int i, int i2, String str2, int i3, Wja3o2vx62 wja3o2vx62, int i4, C2091OooOoO0 oooOoO0, long j, boolean z) {
        super(str, th, i, Bundle.EMPTY, j);
        int i5 = i2;
        boolean z2 = z;
        boolean z3 = false;
        C8253OooO0Oo.OooO0oo(!z2 || i5 == 1);
        C8253OooO0Oo.OooO0oo((th != null || i5 == 3) ? true : z3);
        this.type = i5;
        this.rendererName = str2;
        this.rendererIndex = i3;
        this.rendererFormat = wja3o2vx62;
        this.rendererFormatSupport = i4;
        this.mediaPeriodId = oooOoO0;
        this.isRecoverable = z2;
    }
}
