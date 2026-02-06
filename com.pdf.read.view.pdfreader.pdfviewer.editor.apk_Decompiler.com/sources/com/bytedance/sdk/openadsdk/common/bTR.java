package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.Button;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class bTR extends Button {
    public bTR(Context context) {
        super(context);
        Is();
    }

    private void Is() {
        setId(YWK.yy);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, Ayh.vDE(context, 48.0f)));
        setBackground(PLq.Is(context, "tt_browser_download_selector"));
        setText(iEF.Is(context, "tt_video_download_apk"));
        setTextColor(-1);
        setTextSize(2, 16.0f);
    }
}
