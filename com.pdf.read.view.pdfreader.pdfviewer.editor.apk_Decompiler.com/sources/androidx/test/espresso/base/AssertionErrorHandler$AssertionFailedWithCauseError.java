package androidx.test.espresso.base;

import junit.framework.AssertionFailedError;

final class AssertionErrorHandler$AssertionFailedWithCauseError extends AssertionFailedError {
    public AssertionErrorHandler$AssertionFailedWithCauseError(String str, Throwable th) {
        super(str);
        initCause(th);
    }
}
