package com.five_corp.ad;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public interface FiveAdInterface {
    void enableSound(boolean z);

    @NonNull
    CreativeType getCreativeType();

    @Nullable
    String getFiveAdTag();

    @NonNull
    String getSlotId();

    @NonNull
    @Deprecated
    FiveAdState getState();

    boolean isSoundEnabled();

    void setFiveAdTag(@NonNull String str);

    void setLoadListener(@NonNull FiveAdLoadListener fiveAdLoadListener);

    @Deprecated
    void setViewEventListener(@NonNull FiveAdViewEventListener fiveAdViewEventListener);
}
