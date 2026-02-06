package com.facebook.share.widget;

import android.os.Bundle;
import com.facebook.internal.AppCall;
import com.facebook.internal.DialogPresenter;
import com.facebook.share.internal.LegacyNativeDialogParameters;
import com.facebook.share.internal.NativeDialogParameters;
import com.facebook.share.model.ShareContent;
import org.jetbrains.annotations.Nullable;

public final class ShareDialog$CameraEffectHandler$createAppCall$1 implements DialogPresenter.ParameterProvider {
    public final /* synthetic */ AppCall HISPj7KHQ7;
    public final /* synthetic */ ShareContent Wja3o2vx62;
    public final /* synthetic */ boolean eyd3OXAZgV;

    public ShareDialog$CameraEffectHandler$createAppCall$1(AppCall appCall, ShareContent shareContent, boolean z) {
        this.HISPj7KHQ7 = appCall;
        this.Wja3o2vx62 = shareContent;
        this.eyd3OXAZgV = z;
    }

    @Nullable
    public Bundle getLegacyParameters() {
        return LegacyNativeDialogParameters.create(this.HISPj7KHQ7.getCallId(), this.Wja3o2vx62, this.eyd3OXAZgV);
    }

    @Nullable
    public Bundle getParameters() {
        return NativeDialogParameters.create(this.HISPj7KHQ7.getCallId(), this.Wja3o2vx62, this.eyd3OXAZgV);
    }
}
