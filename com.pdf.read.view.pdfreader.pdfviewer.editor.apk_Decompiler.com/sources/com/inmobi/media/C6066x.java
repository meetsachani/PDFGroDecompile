package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Map;

/* renamed from: com.inmobi.media.x  reason: case insensitive filesystem */
public interface C6066x {
    void a();

    void a(byte b2, Map map);

    void b();

    boolean c();

    void e();

    AdConfig getAdConfig();

    String getAdType();

    String getCreativeId();

    Object getDataModel();

    C6052w getFullScreenEventsListener();

    String getImpressionId();

    String getMarkupType();

    byte getPlacementType();

    View getVideoContainerView();

    C5923md getViewableAd();

    void setFullScreenActivityContext(Activity activity);
}
