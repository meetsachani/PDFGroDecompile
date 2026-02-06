package com.five_corp.ad;

import androidx.annotation.NonNull;

public interface FiveAdLoadListener {
    void onFiveAdLoad(@NonNull FiveAdInterface fiveAdInterface);

    void onFiveAdLoadError(@NonNull FiveAdInterface fiveAdInterface, @NonNull FiveAdErrorCode fiveAdErrorCode);
}
