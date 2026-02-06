package oOOO0O0O.oOo0000O;

import java.io.InputStream;

public final class o000O00 implements C9720o00O0Oo0 {
    private InputStream message;

    public o000O00(InputStream inputStream) {
        this.message = inputStream;
    }

    public final InputStream next() {
        InputStream inputStream = this.message;
        this.message = null;
        return inputStream;
    }
}
