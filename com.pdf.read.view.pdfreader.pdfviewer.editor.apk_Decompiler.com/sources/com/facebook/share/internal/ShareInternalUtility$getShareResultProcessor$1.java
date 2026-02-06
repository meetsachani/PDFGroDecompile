package com.facebook.share.internal;

import android.os.Bundle;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.internal.AppCall;
import com.facebook.internal.NativeProtocol;
import com.facebook.share.Sharer;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ShareInternalUtility$getShareResultProcessor$1 extends ResultProcessor {
    public final /* synthetic */ FacebookCallback HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShareInternalUtility$getShareResultProcessor$1(FacebookCallback facebookCallback) {
        super(facebookCallback);
        this.HISPj7KHQ7 = facebookCallback;
    }

    public void onCancel(@NotNull AppCall appCall) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        ShareInternalUtility.invokeOnCancelCallback(this.HISPj7KHQ7);
    }

    public void onError(@NotNull AppCall appCall, @NotNull FacebookException facebookException) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        C8255OooO0o0.OooOOO0(facebookException, "error");
        ShareInternalUtility.invokeOnErrorCallback((FacebookCallback<Sharer.Result>) this.HISPj7KHQ7, facebookException);
    }

    public void onSuccess(@NotNull AppCall appCall, @Nullable Bundle bundle) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        if (bundle != null) {
            String nativeDialogCompletionGesture = ShareInternalUtility.getNativeDialogCompletionGesture(bundle);
            FacebookCallback facebookCallback = this.HISPj7KHQ7;
            if (nativeDialogCompletionGesture == null || "post".equalsIgnoreCase(nativeDialogCompletionGesture)) {
                ShareInternalUtility.invokeOnSuccessCallback(facebookCallback, ShareInternalUtility.getShareDialogPostId(bundle));
            } else if ("cancel".equalsIgnoreCase(nativeDialogCompletionGesture)) {
                ShareInternalUtility.invokeOnCancelCallback(facebookCallback);
            } else {
                ShareInternalUtility.invokeOnErrorCallback((FacebookCallback<Sharer.Result>) facebookCallback, new FacebookException(NativeProtocol.ERROR_UNKNOWN_ERROR));
            }
        }
    }
}
