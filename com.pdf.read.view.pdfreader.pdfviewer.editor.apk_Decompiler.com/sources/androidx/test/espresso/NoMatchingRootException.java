package androidx.test.espresso;

import androidx.test.internal.platform.util.TestOutputEmitter;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.oOOO0OOo.C9221eyd3OXAZgV;

public final class NoMatchingRootException extends RuntimeException {
    private NoMatchingRootException(String str) {
        super(str);
        TestOutputEmitter.HISPj7KHQ7();
    }

    public static NoMatchingRootException create(C9221eyd3OXAZgV eyd3oxazgv, List<Object> list) {
        eyd3oxazgv.getClass();
        list.getClass();
        return new NoMatchingRootException(String.format(Locale.ROOT, "Matcher '%s' did not match any of the following roots: %s", new Object[]{eyd3oxazgv, list}));
    }
}
