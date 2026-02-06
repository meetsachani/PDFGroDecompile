package com.ironsource.mediationsdk.adapter;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public abstract class AbstractAdUnitAdapter<AdNetworkAdapter> implements INetworkInitCallbackListener {
    private final AdNetworkAdapter adapter;

    public AbstractAdUnitAdapter(AdNetworkAdapter adnetworkadapter) {
        this.adapter = adnetworkadapter;
    }

    @NotNull
    public final String getAdUnitIdMissingErrorString(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        return "Missing params - ".concat(str);
    }

    public final AdNetworkAdapter getAdapter() {
        return this.adapter;
    }

    @NotNull
    public final String getConfigStringValueFromKey(@NotNull JSONObject jSONObject, @NotNull String str) {
        C8255OooO0o0.OooOOO0(jSONObject, "config");
        C8255OooO0o0.OooOOO0(str, "key");
        String optString = jSONObject.optString(str);
        C8255OooO0o0.OooOO0o(optString, "config.optString(key)");
        return optString;
    }

    public void onNetworkInitCallbackFailed(@Nullable String str) {
    }

    public void onNetworkInitCallbackSuccess() {
    }

    public final void postBackgroundThread(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        IronSourceThreadManager.postAdapterBackgroundTask$default(IronSourceThreadManager.INSTANCE, runnable, 0, 2, (Object) null);
    }

    public final void postOnUIThread(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, runnable, 0, 2, (Object) null);
    }
}
