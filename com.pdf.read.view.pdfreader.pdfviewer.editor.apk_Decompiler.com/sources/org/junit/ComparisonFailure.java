package org.junit;

import oOOO0O0O.oOOO0Ooo.C9228Wja3o2vx62;

public class ComparisonFailure extends AssertionError {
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
        return new C9228Wja3o2vx62(this.fExpected, this.fActual).DxDJysLV5r(super.getMessage());
    }
}
