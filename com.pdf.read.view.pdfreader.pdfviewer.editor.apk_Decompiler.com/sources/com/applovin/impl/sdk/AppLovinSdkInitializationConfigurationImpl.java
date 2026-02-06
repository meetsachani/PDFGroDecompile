package com.applovin.impl.sdk;

import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxSegmentCollection;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AppLovinSdkInitializationConfigurationImpl extends AppLovinSdkInitializationConfiguration {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3482b;
    private final String c;
    private final String d;
    private final MaxSegmentCollection e;
    private final List f;
    private final List g;
    private final boolean h;

    public static class BuilderImpl implements AppLovinSdkInitializationConfiguration.Builder {
        /* access modifiers changed from: private */
        public String a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final String f3483b;
        /* access modifiers changed from: private */
        public String c;
        /* access modifiers changed from: private */
        public String d;
        /* access modifiers changed from: private */
        public MaxSegmentCollection e;
        /* access modifiers changed from: private */
        public List f = Collections.emptyList();
        /* access modifiers changed from: private */
        public List g = Collections.emptyList();
        /* access modifiers changed from: private */
        public boolean h = true;

        public BuilderImpl(String str, String str2) {
            this.a = str;
            this.f3483b = str2;
            o.e("AppLovinSdkInitializationConfiguration", "Initializing with key: " + str);
        }

        public AppLovinSdkInitializationConfiguration build() {
            return new AppLovinSdkInitializationConfigurationImpl(this);
        }

        public List<String> getAdUnitIds() {
            return this.g;
        }

        public String getAxonEventKey() {
            return this.f3483b;
        }

        public String getMediationProvider() {
            return this.c;
        }

        public String getPluginVersion() {
            return this.d;
        }

        public String getSdkKey() {
            return this.a;
        }

        public MaxSegmentCollection getSegmentCollection() {
            return this.e;
        }

        public List<String> getTestDeviceAdvertisingIds() {
            return this.f;
        }

        public boolean isExceptionHandlerEnabled() {
            return this.h;
        }

        public AppLovinSdkInitializationConfiguration.Builder setAdUnitIds(List<String> list) {
            o.e("AppLovinSdkInitializationConfiguration", "setAdUnitIds(adUnitIds=" + list + ")");
            if (list == null) {
                return this;
            }
            ArrayList arrayList = new ArrayList(list.size());
            for (String next : list) {
                if (StringUtils.isValidString(next) && next.length() > 0) {
                    if (next.length() == 16) {
                        arrayList.add(next);
                    } else {
                        o.h("AppLovinSdkInitializationConfiguration", "Unable to set initialization ad unit id (" + next + ") - please make sure it is in the format of XXXXXXXXXXXXXXXX");
                    }
                }
            }
            this.g = arrayList;
            return this;
        }

        public AppLovinSdkInitializationConfiguration.Builder setExceptionHandlerEnabled(boolean z) {
            o.e("AppLovinSdkInitializationConfiguration", "setExceptionHandlerEnabled(exceptionHandlerEnabled=" + z + ")");
            this.h = z;
            return this;
        }

        public AppLovinSdkInitializationConfiguration.Builder setMediationProvider(String str) {
            o.e("AppLovinSdkInitializationConfiguration", "setMediationProvider(mediationProvider=" + str + ")");
            if (str == null || (!str.isEmpty() && str.length() <= 64 && StringUtils.isAlphaNumeric(str))) {
                this.c = str;
                return this;
            }
            o.h("AppLovinSdkInitializationConfiguration", "Mediation provider set to invalid value: " + str + ". Please use a valid mediation provider (e.g., AppLovinMediationProvider.MAX)");
            return this;
        }

        public AppLovinSdkInitializationConfiguration.Builder setPluginVersion(String str) {
            o.e("AppLovinSdkInitializationConfiguration", "setPluginVersion(pluginVersion=" + str + ")");
            this.d = str;
            return this;
        }

        public AppLovinSdkInitializationConfiguration.Builder setSdkKey(String str) {
            this.a = str;
            return this;
        }

        public AppLovinSdkInitializationConfiguration.Builder setSegmentCollection(MaxSegmentCollection maxSegmentCollection) {
            o.e("AppLovinSdkInitializationConfiguration", "setSegmentCollection(segmentCollection=" + maxSegmentCollection + ")");
            this.e = maxSegmentCollection;
            return this;
        }

        public AppLovinSdkInitializationConfiguration.Builder setTestDeviceAdvertisingIds(List<String> list) {
            o.e("AppLovinSdkInitializationConfiguration", "setTestDeviceAdvertisingIds(testDeviceAdvertisingIds=" + list + ")");
            if (list == null) {
                return this;
            }
            ArrayList arrayList = new ArrayList(list.size());
            for (String next : list) {
                if (next == null || next.length() != 36) {
                    o.h("AppLovinSdkInitializationConfiguration", "Unable to set test device advertising id (" + next + ") - please make sure it is in the format of xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx");
                } else {
                    arrayList.add(next);
                }
            }
            this.f = arrayList;
            return this;
        }

        public String toString() {
            return "AppLovinSdkInitializationConfiguration.Builder{ sdkKey=" + this.a + ", axonEventKey=" + this.f3483b + ", mediationProvider=" + this.c + ", pluginVersion=" + this.d + ", testDeviceAdvertisingIdentifiers=" + this.f + ", adUnitIdentifiers=" + this.g + ", isExceptionHandlerEnabled=" + this.h + ", segmentCollection=" + this.e + "}";
        }
    }

    public List<String> getAdUnitIds() {
        return this.g;
    }

    public String getAxonEventKey() {
        return this.f3482b;
    }

    public String getMediationProvider() {
        return this.c;
    }

    public String getPluginVersion() {
        return this.d;
    }

    public String getSdkKey() {
        return this.a;
    }

    public MaxSegmentCollection getSegmentCollection() {
        return this.e;
    }

    public List<String> getTestDeviceAdvertisingIds() {
        return this.f;
    }

    public boolean isExceptionHandlerEnabled() {
        return this.h;
    }

    public String toString() {
        return "AppLovinSdkInitializationConfiguration{ sdkKey=" + this.a + ", axonEventKey=" + this.f3482b + ", mediationProvider=" + this.c + ", pluginVersion=" + this.d + ", testDeviceAdvertisingIds=" + this.f + ", adUnitIdentifiers=" + this.g + ", isExceptionHandlerEnabled=" + this.h + ", segmentCollection=" + this.e + "}";
    }

    private AppLovinSdkInitializationConfigurationImpl(BuilderImpl builderImpl) {
        this.a = builderImpl.a;
        this.f3482b = builderImpl.f3483b;
        this.c = builderImpl.c;
        this.d = builderImpl.d;
        this.e = builderImpl.e;
        this.f = builderImpl.f;
        this.g = builderImpl.g;
        this.h = builderImpl.h;
    }
}
