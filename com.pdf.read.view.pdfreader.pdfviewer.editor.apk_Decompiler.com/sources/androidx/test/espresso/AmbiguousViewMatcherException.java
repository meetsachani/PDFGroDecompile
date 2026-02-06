package androidx.test.espresso;

import android.view.View;
import androidx.test.internal.platform.util.TestOutputEmitter;
import oOOO0O0O.oOOO0OOo.C9221eyd3OXAZgV;

public final class AmbiguousViewMatcherException extends RuntimeException {
    /* access modifiers changed from: private */
    public View[] others;
    /* access modifiers changed from: private */
    public View rootView;
    /* access modifiers changed from: private */
    public View view1;
    /* access modifiers changed from: private */
    public View view2;
    /* access modifiers changed from: private */
    public C9221eyd3OXAZgV viewMatcher;

    public static class Builder {
    }

    private static String getErrorMessage(Builder builder) {
        throw null;
    }

    public View getRootView() {
        return this.rootView;
    }

    private AmbiguousViewMatcherException(String str) {
        super(str);
        TestOutputEmitter.HISPj7KHQ7();
    }

    private AmbiguousViewMatcherException(Builder builder) {
        this(getErrorMessage(builder));
        throw null;
    }
}
