package com.bytedance.sdk.openadsdk.component.reward.top;

import android.view.View;

public interface Is<T extends View> {
    void clickSkip();

    void clickSound(String str);

    View getCloseButton();

    void setListener(vDE vde);

    void setShowDislike(boolean z);

    void setShowPlayableNextAd(boolean z);

    void setShowSkip(boolean z);

    void setShowSound(boolean z);

    void setSkipEnable(boolean z);

    void setSkipInvisiable();

    void setSkipText(CharSequence charSequence);

    void setSoundMute(boolean z);

    void setTime(CharSequence charSequence, CharSequence charSequence2);

    void showCloseButton();

    void showCountDownText();

    void showSkipButton();
}
