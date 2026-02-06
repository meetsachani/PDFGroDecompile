package androidx.test.espresso;

import androidx.test.internal.platform.util.TestOutputEmitter;

public final class InjectEventSecurityException extends androidx.test.platform.ui.InjectEventSecurityException {
    public InjectEventSecurityException(String str) {
        super(str);
        dumpThreads();
    }

    private void dumpThreads() {
        TestOutputEmitter.HISPj7KHQ7();
    }

    public InjectEventSecurityException(Throwable th) {
        super(th);
        dumpThreads();
    }

    public InjectEventSecurityException(String str, Throwable th) {
        super(str, th);
        dumpThreads();
    }
}
