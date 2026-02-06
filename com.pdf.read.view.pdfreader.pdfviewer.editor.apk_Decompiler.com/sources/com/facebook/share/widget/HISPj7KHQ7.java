package com.facebook.share.widget;

import android.os.Bundle;
import com.facebook.FacebookCallback;
import com.facebook.internal.AppCall;
import com.facebook.share.internal.ResultProcessor;
import com.facebook.share.internal.ShareConstants;
import java.util.ArrayList;

public final class HISPj7KHQ7 extends ResultProcessor {
    public final /* synthetic */ FacebookCallback HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(FacebookCallback facebookCallback, FacebookCallback facebookCallback2) {
        super(facebookCallback);
        this.HISPj7KHQ7 = facebookCallback2;
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [com.facebook.share.widget.GameRequestDialog$Result, java.lang.Object] */
    public final void onSuccess(AppCall appCall, Bundle bundle) {
        if (bundle != null) {
            ? obj = new Object();
            obj.HISPj7KHQ7 = bundle.getString("request");
            obj.Wja3o2vx62 = new ArrayList();
            while (bundle.containsKey(String.format(ShareConstants.WEB_DIALOG_RESULT_PARAM_TO_ARRAY_MEMBER, new Object[]{Integer.valueOf(obj.Wja3o2vx62.size())}))) {
                ArrayList arrayList = obj.Wja3o2vx62;
                arrayList.add(bundle.getString(String.format(ShareConstants.WEB_DIALOG_RESULT_PARAM_TO_ARRAY_MEMBER, new Object[]{Integer.valueOf(arrayList.size())})));
            }
            this.HISPj7KHQ7.onSuccess(obj);
            return;
        }
        onCancel(appCall);
    }
}
