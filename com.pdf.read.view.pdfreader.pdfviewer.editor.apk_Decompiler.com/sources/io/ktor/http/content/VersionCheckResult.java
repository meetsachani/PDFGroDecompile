package io.ktor.http.content;

import oOOO0O0O.oO0O0O.OooOOOO;
import org.jetbrains.annotations.NotNull;

public enum VersionCheckResult {
    OK(OooOOOO.OK),
    NOT_MODIFIED(OooOOOO.NotModified),
    PRECONDITION_FAILED(OooOOOO.PreconditionFailed);
    
    @NotNull
    private final OooOOOO statusCode;

    private VersionCheckResult(OooOOOO oooOOOO) {
        this.statusCode = oooOOOO;
    }

    @NotNull
    public final OooOOOO getStatusCode() {
        return this.statusCode;
    }
}
