package com.grow.common.utilities.ads;

import androidx.annotation.Keep;
import com.grow.common.utilities.ads.model.AdDataModel;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;

@Keep
public interface CommonAdModelListener {
    @Nullable
    Unit onFailedData(@Nullable AdDataModel adDataModel, int i);

    @Nullable
    Unit onLoadData(@Nullable AdDataModel adDataModel, int i);
}
