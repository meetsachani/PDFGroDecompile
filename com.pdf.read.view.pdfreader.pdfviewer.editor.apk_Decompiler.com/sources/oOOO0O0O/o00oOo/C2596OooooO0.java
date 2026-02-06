package oOOO0O0O.o00Ooo;

import androidx.compose.material.SnackbarDuration;
import androidx.compose.material.SnackbarResult;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import kotlin.Result;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;

/* renamed from: oOOO0O0O.o00Ooo.OooooO0  reason: case insensitive filesystem */
public final class C2596OooooO0 implements C2594Ooooo00 {
    private final String actionLabel;
    private final C8346OooO00o continuation;
    private final SnackbarDuration duration;
    private final String message;

    public C2596OooooO0(String str, String str2, SnackbarDuration snackbarDuration, C8347OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(str, "message");
        C8255OooO0o0.OooOOO0(snackbarDuration, IronSourceConstants.EVENTS_DURATION);
        this.message = str;
        this.actionLabel = str2;
        this.duration = snackbarDuration;
        this.continuation = oooO0O0;
    }

    public final void BsUTWEAMAI() {
        if (this.continuation.isActive()) {
            this.continuation.resumeWith(Result.m4391constructorimpl(SnackbarResult.ActionPerformed));
        }
    }

    public final String DxDJysLV5r() {
        return this.message;
    }

    public final void HISPj7KHQ7() {
        if (this.continuation.isActive()) {
            this.continuation.resumeWith(Result.m4391constructorimpl(SnackbarResult.Dismissed));
        }
    }

    public final String Wja3o2vx62() {
        return this.actionLabel;
    }

    public final SnackbarDuration eyd3OXAZgV() {
        return this.duration;
    }
}
