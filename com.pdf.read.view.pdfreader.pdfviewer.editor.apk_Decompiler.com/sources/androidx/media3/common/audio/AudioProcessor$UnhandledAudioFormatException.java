package androidx.media3.common.audio;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import oOOO0O0O.o00O000o.Wja3o2vx62;

public final class AudioProcessor$UnhandledAudioFormatException extends Exception {
    public final Wja3o2vx62 inputAudioFormat;

    public AudioProcessor$UnhandledAudioFormatException(Wja3o2vx62 wja3o2vx62) {
        this("Unhandled input format:", wja3o2vx62);
    }

    public AudioProcessor$UnhandledAudioFormatException(String str, Wja3o2vx62 wja3o2vx62) {
        super(str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + wja3o2vx62);
        this.inputAudioFormat = wja3o2vx62;
    }
}
