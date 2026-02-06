package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.ParserException;
import com.google.common.collect.ImmutableList;
import java.util.List;
import oOOO0O0O.o00O0OoO.C2207Oooo0oo;

public class UnrecognizedInputFormatException extends ParserException {
    public final ImmutableList<C2207Oooo0oo> sniffFailures;
    public final Uri uri;

    @Deprecated
    public UnrecognizedInputFormatException(String str, Uri uri2) {
        this(str, uri2, ImmutableList.of());
    }

    public UnrecognizedInputFormatException(String str, Uri uri2, List<? extends C2207Oooo0oo> list) {
        super(str, (Throwable) null, false, 1);
        this.uri = uri2;
        this.sniffFailures = ImmutableList.copyOf(list);
    }
}
