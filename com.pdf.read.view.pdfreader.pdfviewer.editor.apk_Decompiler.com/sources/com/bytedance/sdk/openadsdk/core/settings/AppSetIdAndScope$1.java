package com.bytedance.sdk.openadsdk.core.settings;

import androidx.annotation.Keep;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

public class AppSetIdAndScope$1 implements OnSuccessListener<AppSetIdInfo> {
    @Keep
    public void onSuccess(AppSetIdInfo appSetIdInfo) {
        String unused = EM.Is = Integer.toString(appSetIdInfo.getScope());
        String unused2 = EM.vDE = appSetIdInfo.getId();
        int unused3 = EM.EM = 1;
    }
}
