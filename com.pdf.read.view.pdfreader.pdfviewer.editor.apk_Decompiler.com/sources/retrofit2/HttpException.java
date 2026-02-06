package retrofit2;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Objects;
import oOOO0O0O.oOOOOo0o.C9290Oooo0oO;

public class HttpException extends RuntimeException {
    private final int code;
    private final String message;
    private final transient C9290Oooo0oO<?> response;

    public HttpException(C9290Oooo0oO<?> oooo0oO) {
        super(getMessage(oooo0oO));
        this.code = oooo0oO.Wja3o2vx62();
        this.message = oooo0oO.DxDJysLV5r();
        this.response = oooo0oO;
    }

    private static String getMessage(C9290Oooo0oO<?> oooo0oO) {
        Objects.requireNonNull(oooo0oO, "response == null");
        return "HTTP " + oooo0oO.Wja3o2vx62() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + oooo0oO.DxDJysLV5r();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public C9290Oooo0oO<?> response() {
        return this.response;
    }
}
