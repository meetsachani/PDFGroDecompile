package zendesk.support;

import com.mbridge.msdk.foundation.entity.CampaignEx;

public enum SortOrder {
    ASCENDING("asc"),
    DESCENDING(CampaignEx.JSON_KEY_DESC);
    
    private final String apiValue;

    private SortOrder(String str) {
        this.apiValue = str;
    }

    public String getApiValue() {
        return this.apiValue;
    }
}
