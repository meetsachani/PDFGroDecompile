package oOOO0O0O.o0OO00o0;

import android.os.Bundle;
import com.facebook.internal.AppCall;
import com.facebook.internal.DialogPresenter;
import com.facebook.share.internal.LegacyNativeDialogParameters;
import com.facebook.share.internal.NativeDialogParameters;
import com.facebook.share.model.ShareContent;

public final class Wja3o2vx62 implements DialogPresenter.ParameterProvider {
    public final /* synthetic */ AppCall HISPj7KHQ7;
    public final /* synthetic */ ShareContent Wja3o2vx62;
    public final /* synthetic */ boolean eyd3OXAZgV;

    public Wja3o2vx62(AppCall appCall, ShareContent shareContent, boolean z) {
        this.HISPj7KHQ7 = appCall;
        this.Wja3o2vx62 = shareContent;
        this.eyd3OXAZgV = z;
    }

    public final Bundle getLegacyParameters() {
        return LegacyNativeDialogParameters.create(this.HISPj7KHQ7.getCallId(), this.Wja3o2vx62, this.eyd3OXAZgV);
    }

    public final Bundle getParameters() {
        return NativeDialogParameters.create(this.HISPj7KHQ7.getCallId(), this.Wja3o2vx62, this.eyd3OXAZgV);
    }
}
