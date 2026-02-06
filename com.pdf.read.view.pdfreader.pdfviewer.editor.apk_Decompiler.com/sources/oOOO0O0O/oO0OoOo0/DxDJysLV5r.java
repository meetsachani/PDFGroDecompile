package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.AnalyticsClient$LogLevel;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class DxDJysLV5r {
    private DxDJysLV5r() {
    }

    @NotNull
    public final AnalyticsClient$LogLevel fromValue(int i) {
        AnalyticsClient$LogLevel analyticsClient$LogLevel = AnalyticsClient$LogLevel.ERROR_LOG_LEVEL_DEBUG;
        if (i == analyticsClient$LogLevel.getLevel()) {
            return analyticsClient$LogLevel;
        }
        AnalyticsClient$LogLevel analyticsClient$LogLevel2 = AnalyticsClient$LogLevel.ERROR_LOG_LEVEL_ERROR;
        if (i == analyticsClient$LogLevel2.getLevel()) {
            return analyticsClient$LogLevel2;
        }
        AnalyticsClient$LogLevel analyticsClient$LogLevel3 = AnalyticsClient$LogLevel.ERROR_LOG_LEVEL_OFF;
        return i == analyticsClient$LogLevel3.getLevel() ? analyticsClient$LogLevel3 : analyticsClient$LogLevel2;
    }

    public /* synthetic */ DxDJysLV5r(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
