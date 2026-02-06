package com.ironsource;

import android.app.Activity;
import android.content.Context;
import com.ironsource.mediationsdk.model.Placement;

public interface lg extends kg {
    void a(Activity activity, Placement placement);

    boolean d();

    void shouldTrackNetworkState(Context context, boolean z);
}
