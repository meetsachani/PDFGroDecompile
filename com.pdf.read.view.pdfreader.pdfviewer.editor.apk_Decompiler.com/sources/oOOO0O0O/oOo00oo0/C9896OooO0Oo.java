package oOOO0O0O.oOo00oO0;

import android.content.Context;
import com.vungle.ads.internal.task.CleanupJob;
import com.vungle.ads.internal.task.ResendTpatJob;
import com.vungle.ads.internal.task.UnknownTagException;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo00oO0.OooO0Oo  reason: case insensitive filesystem */
public final class C9896OooO0Oo implements C9906eyd3OXAZgV {
    @NotNull
    private final Context context;
    @NotNull
    private final OooOO0O pathProvider;

    public C9896OooO0Oo(@NotNull Context context2, @NotNull OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(oooOO0O, "pathProvider");
        this.context = context2;
        this.pathProvider = oooOO0O;
    }

    @NotNull
    public C9904Wja3o2vx62 create(@NotNull String str) throws UnknownTagException {
        C8255OooO0o0.OooOOO0(str, "tag");
        if (str.length() == 0) {
            throw new UnknownTagException("Job tag is null");
        } else if (str.equals(CleanupJob.TAG)) {
            return new CleanupJob(this.context, this.pathProvider);
        } else {
            if (str.equals(ResendTpatJob.TAG)) {
                return new ResendTpatJob(this.context, this.pathProvider);
            }
            throw new UnknownTagException("Unknown Job Type ".concat(str));
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final OooOO0O getPathProvider() {
        return this.pathProvider;
    }
}
