package oOOO0O0O.oO0OO00O;

import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO00oOo0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class eyd3OXAZgV {
    @Nullable
    private final R7N8DF4OVS adOpenCallback;
    @NotNull
    private final WeakReference<Context> context;
    @Nullable
    private final Intent deepLinkOverrideIntent;
    @Nullable
    private final Intent defaultIntent;

    public eyd3OXAZgV(@NotNull WeakReference<Context> weakReference, @Nullable Intent intent, @Nullable Intent intent2, @Nullable R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(weakReference, "context");
        this.context = weakReference;
        this.deepLinkOverrideIntent = intent;
        this.defaultIntent = intent2;
        this.adOpenCallback = r7n8df4ovs;
    }

    public static /* synthetic */ eyd3OXAZgV copy$default(eyd3OXAZgV eyd3oxazgv, WeakReference<Context> weakReference, Intent intent, Intent intent2, R7N8DF4OVS r7n8df4ovs, int i, Object obj) {
        if ((i & 1) != 0) {
            weakReference = eyd3oxazgv.context;
        }
        if ((i & 2) != 0) {
            intent = eyd3oxazgv.deepLinkOverrideIntent;
        }
        if ((i & 4) != 0) {
            intent2 = eyd3oxazgv.defaultIntent;
        }
        if ((i & 8) != 0) {
            r7n8df4ovs = eyd3oxazgv.adOpenCallback;
        }
        return eyd3oxazgv.copy(weakReference, intent, intent2, r7n8df4ovs);
    }

    @NotNull
    public final WeakReference<Context> component1() {
        return this.context;
    }

    @Nullable
    public final Intent component2() {
        return this.deepLinkOverrideIntent;
    }

    @Nullable
    public final Intent component3() {
        return this.defaultIntent;
    }

    @Nullable
    public final R7N8DF4OVS component4() {
        return this.adOpenCallback;
    }

    @NotNull
    public final eyd3OXAZgV copy(@NotNull WeakReference<Context> weakReference, @Nullable Intent intent, @Nullable Intent intent2, @Nullable R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(weakReference, "context");
        return new eyd3OXAZgV(weakReference, intent, intent2, r7n8df4ovs);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        return C8255OooO0o0.OooO0o(this.context, eyd3oxazgv.context) && C8255OooO0o0.OooO0o(this.deepLinkOverrideIntent, eyd3oxazgv.deepLinkOverrideIntent) && C8255OooO0o0.OooO0o(this.defaultIntent, eyd3oxazgv.defaultIntent) && C8255OooO0o0.OooO0o(this.adOpenCallback, eyd3oxazgv.adOpenCallback);
    }

    @Nullable
    public final R7N8DF4OVS getAdOpenCallback() {
        return this.adOpenCallback;
    }

    @NotNull
    public final WeakReference<Context> getContext() {
        return this.context;
    }

    @Nullable
    public final Intent getDeepLinkOverrideIntent() {
        return this.deepLinkOverrideIntent;
    }

    @Nullable
    public final Intent getDefaultIntent() {
        return this.defaultIntent;
    }

    public int hashCode() {
        int hashCode = this.context.hashCode() * 31;
        Intent intent = this.deepLinkOverrideIntent;
        int i = 0;
        int hashCode2 = (hashCode + (intent == null ? 0 : intent.hashCode())) * 31;
        Intent intent2 = this.defaultIntent;
        int hashCode3 = (hashCode2 + (intent2 == null ? 0 : intent2.hashCode())) * 31;
        R7N8DF4OVS r7n8df4ovs = this.adOpenCallback;
        if (r7n8df4ovs != null) {
            i = r7n8df4ovs.hashCode();
        }
        return hashCode3 + i;
    }

    @NotNull
    public String toString() {
        return "TargetActivityInfo(context=" + this.context + ", deepLinkOverrideIntent=" + this.deepLinkOverrideIntent + ", defaultIntent=" + this.defaultIntent + ", adOpenCallback=" + this.adOpenCallback + ')';
    }
}
