package androidx.test.espresso;

public final class PerformException extends RuntimeException {
    private static final String MESSAGE_FORMAT = "Error performing '%s' on view '%s'.";
    private final String actionDescription;
    private final String viewDescription;

    public static class Builder {
    }

    public String getActionDescription() {
        return this.actionDescription;
    }

    public String getViewDescription() {
        return this.viewDescription;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private PerformException(androidx.test.espresso.PerformException.Builder r6) {
        /*
            r5 = this;
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r0 = r6.getClass()
            java.lang.String r1 = r6.getClass()
            java.lang.String r2 = "Error performing '"
            java.lang.String r3 = "' on view '"
            java.lang.String r4 = "'."
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO00o(r2, r0, r3, r1, r4)
            r1 = 0
            r6.getClass()
            r5.<init>(r0, r1)
            java.lang.String r0 = r6.getClass()
            r0.getClass()
            r5.actionDescription = r0
            java.lang.String r6 = r6.getClass()
            r6.getClass()
            r5.viewDescription = r6
            androidx.test.internal.platform.util.TestOutputEmitter.HISPj7KHQ7()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.test.espresso.PerformException.<init>(androidx.test.espresso.PerformException$Builder):void");
    }
}
