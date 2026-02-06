package androidx.fragment.app.strictmode;

import androidx.fragment.app.Fragment;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class GetRetainInstanceUsageViolation extends RetainInstanceUsageViolation {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GetRetainInstanceUsageViolation(Fragment fragment) {
        super(fragment, "Attempting to get retain instance for fragment " + fragment);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }
}
