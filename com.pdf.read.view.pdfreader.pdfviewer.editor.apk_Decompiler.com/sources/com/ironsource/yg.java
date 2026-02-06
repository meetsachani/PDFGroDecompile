package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Objects;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class yg extends Throwable {
    @NotNull
    private final IronSourceError a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public yg(@NotNull IronSourceError ironSourceError) {
        super(ironSourceError.getErrorMessage());
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        this.a = ironSourceError;
    }

    @NotNull
    public final IronSourceError a() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (yg.class.equals(obj.getClass())) {
                yg ygVar = (yg) obj;
                if (this.a.getErrorCode() != ygVar.a.getErrorCode()) {
                    return false;
                }
                return C8255OooO0o0.OooO0o(this.a.getErrorMessage(), ygVar.a.getErrorMessage());
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.a.getErrorCode()), this.a.getErrorMessage()});
    }
}
