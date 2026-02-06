package junit.framework;

import oOOO0O0O.oOo00O0O.C9758HISPj7KHQ7;

public class ComparisonFailure extends AssertionFailedError {
    private static final int MAX_CONTEXT_LENGTH = 20;
    private static final long serialVersionUID = 1;
    private String fActual;
    private String fExpected;

    public ComparisonFailure(String str, String str2, String str3) {
        super(str);
        this.fExpected = str2;
        this.fActual = str3;
    }

    public String getActual() {
        return this.fActual;
    }

    public String getExpected() {
        return this.fExpected;
    }

    public String getMessage() {
        return new C9758HISPj7KHQ7(this.fExpected, this.fActual).HISPj7KHQ7(super.getMessage());
    }
}
