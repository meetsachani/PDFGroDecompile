package com.google.firebase.remoteconfig.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONObject;

public class Personalization {
    public static final String ANALYTICS_ORIGIN_PERSONALIZATION = "fp";
    public static final String ARM_INDEX = "armIndex";
    public static final String CHOICE_ID = "choiceId";
    public static final String EXTERNAL_ARM_INDEX_PARAM = "arm_index";
    public static final String EXTERNAL_ARM_VALUE_PARAM = "arm_value";
    public static final String EXTERNAL_EVENT = "personalization_assignment";
    public static final String EXTERNAL_GROUP_PARAM = "group";
    public static final String EXTERNAL_PERSONALIZATION_ID_PARAM = "personalization_id";
    public static final String EXTERNAL_RC_PARAMETER_PARAM = "arm_key";
    public static final String GROUP = "group";
    public static final String INTERNAL_CHOICE_ID_PARAM = "_fpid";
    public static final String INTERNAL_EVENT = "_fpc";
    public static final String PERSONALIZATION_ID = "personalizationId";
    private final Provider<AnalyticsConnector> analyticsConnector;
    private final Map<String, String> loggedChoiceIds = C0810OooO0o.OooOOO0();

    public Personalization(Provider<AnalyticsConnector> provider) {
        this.analyticsConnector = provider;
    }

    public void logArmActive(@NonNull String str, @NonNull ConfigContainer configContainer) {
        JSONObject optJSONObject;
        AnalyticsConnector analyticsConnector2 = this.analyticsConnector.get();
        if (analyticsConnector2 != null) {
            JSONObject personalizationMetadata = configContainer.getPersonalizationMetadata();
            if (personalizationMetadata.length() >= 1) {
                JSONObject configs = configContainer.getConfigs();
                if (configs.length() >= 1 && (optJSONObject = personalizationMetadata.optJSONObject(str)) != null) {
                    String optString = optJSONObject.optString(CHOICE_ID);
                    if (!optString.isEmpty()) {
                        synchronized (this.loggedChoiceIds) {
                            try {
                                if (!optString.equals(this.loggedChoiceIds.get(str))) {
                                    this.loggedChoiceIds.put(str, optString);
                                    Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r(EXTERNAL_RC_PARAMETER_PARAM, str);
                                    DxDJysLV5r.putString(EXTERNAL_ARM_VALUE_PARAM, configs.optString(str));
                                    DxDJysLV5r.putString(EXTERNAL_PERSONALIZATION_ID_PARAM, optJSONObject.optString(PERSONALIZATION_ID));
                                    DxDJysLV5r.putInt(EXTERNAL_ARM_INDEX_PARAM, optJSONObject.optInt(ARM_INDEX, -1));
                                    DxDJysLV5r.putString("group", optJSONObject.optString("group"));
                                    analyticsConnector2.logEvent(ANALYTICS_ORIGIN_PERSONALIZATION, EXTERNAL_EVENT, DxDJysLV5r);
                                    Bundle bundle = new Bundle();
                                    bundle.putString(INTERNAL_CHOICE_ID_PARAM, optString);
                                    analyticsConnector2.logEvent(ANALYTICS_ORIGIN_PERSONALIZATION, INTERNAL_EVENT, bundle);
                                }
                            } catch (Throwable th) {
                                while (true) {
                                    throw th;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
