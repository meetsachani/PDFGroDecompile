package com.ironsource.adqualitysdk.sdk;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.i.an;
import com.ironsource.adqualitysdk.sdk.i.kd;
import com.ironsource.adqualitysdk.sdk.i.n;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class ISAdQualityConfig {

    /* renamed from: ﮉ  reason: contains not printable characters */
    private final Map<String, String> f35;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private final ISAdQualityLogLevel f36;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private final boolean f37;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private final ISAdQualityDeviceIdType f38;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private final boolean f39;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private final String f40;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private final String f41;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private final Set<ISAdQualityInitListener> f42;

    /* renamed from: ｋ  reason: contains not printable characters */
    private final boolean f43;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private final boolean f44;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private final boolean f45;

    public /* synthetic */ ISAdQualityConfig(String str, boolean z, boolean z2, boolean z3, ISAdQualityLogLevel iSAdQualityLogLevel, Set set, String str2, boolean z4, boolean z5, ISAdQualityDeviceIdType iSAdQualityDeviceIdType, Map map, byte b2) {
        this(str, z, z2, z3, iSAdQualityLogLevel, set, str2, z4, z5, iSAdQualityDeviceIdType, map);
    }

    public static ISAdQualityConfig merge(ISAdQualityConfig iSAdQualityConfig, ISAdQualityConfig iSAdQualityConfig2) {
        Builder builder = new Builder();
        if (iSAdQualityConfig.f44) {
            builder.setUserId(iSAdQualityConfig.f41);
        } else if (iSAdQualityConfig2.f44) {
            builder.setUserId(iSAdQualityConfig2.f41);
        }
        if (iSAdQualityConfig.f43) {
            builder.setTestMode(iSAdQualityConfig.f45);
        } else if (iSAdQualityConfig2.f43) {
            builder.setTestMode(iSAdQualityConfig2.f45);
        }
        if (iSAdQualityConfig.f37) {
            builder.setCoppa(iSAdQualityConfig.f39);
        } else if (iSAdQualityConfig2.f37) {
            builder.setCoppa(iSAdQualityConfig2.f39);
        }
        ISAdQualityLogLevel iSAdQualityLogLevel = iSAdQualityConfig.f36;
        if (iSAdQualityLogLevel == null) {
            iSAdQualityLogLevel = iSAdQualityConfig2.f36;
        }
        builder.setLogLevel(iSAdQualityLogLevel);
        for (ISAdQualityInitListener addAdQualityInitListener : iSAdQualityConfig.f42) {
            builder.addAdQualityInitListener(addAdQualityInitListener);
        }
        for (ISAdQualityInitListener addAdQualityInitListener2 : iSAdQualityConfig2.f42) {
            builder.addAdQualityInitListener(addAdQualityInitListener2);
        }
        String str = iSAdQualityConfig.f40;
        if (str != null) {
            builder.setInitializationSource(str);
        } else {
            String str2 = iSAdQualityConfig2.f40;
            if (str2 != null) {
                builder.setInitializationSource(str2);
            }
        }
        ISAdQualityDeviceIdType iSAdQualityDeviceIdType = iSAdQualityConfig.f38;
        if (iSAdQualityDeviceIdType == null) {
            iSAdQualityDeviceIdType = iSAdQualityConfig2.f38;
        }
        builder.setDeviceIdType(iSAdQualityDeviceIdType);
        HashMap hashMap = new HashMap(iSAdQualityConfig2.f35);
        hashMap.putAll(iSAdQualityConfig.f35);
        for (Map.Entry entry : hashMap.entrySet()) {
            builder.setMetaData((String) entry.getKey(), (String) entry.getValue());
        }
        return builder.build();
    }

    public Set<ISAdQualityInitListener> getAdQualityInitListeners() {
        return this.f42;
    }

    public boolean getCoppa() {
        return this.f39;
    }

    public ISAdQualityDeviceIdType getDeviceIdType() {
        return this.f38;
    }

    public String getInitializationSource() {
        return this.f40;
    }

    public ISAdQualityLogLevel getLogLevel() {
        return this.f36;
    }

    public Map<String, String> getMetaData() {
        return this.f35;
    }

    public String getUserId() {
        return this.f41;
    }

    public boolean isTestMode() {
        return this.f45;
    }

    public boolean isUserIdSet() {
        return this.f44;
    }

    private ISAdQualityConfig(String str, boolean z, boolean z2, boolean z3, ISAdQualityLogLevel iSAdQualityLogLevel, Set<ISAdQualityInitListener> set, String str2, boolean z4, boolean z5, ISAdQualityDeviceIdType iSAdQualityDeviceIdType, Map<String, String> map) {
        this.f41 = str;
        this.f44 = z;
        this.f45 = z2;
        this.f43 = z3;
        this.f36 = iSAdQualityLogLevel;
        this.f42 = set;
        this.f40 = str2;
        this.f39 = z4;
        this.f37 = z5;
        this.f38 = iSAdQualityDeviceIdType;
        this.f35 = map;
    }

    public static class Builder {

        /* renamed from: ﮉ  reason: contains not printable characters */
        private final Map<String, String> f46 = new HashMap();

        /* renamed from: ﮐ  reason: contains not printable characters */
        private boolean f47 = false;

        /* renamed from: ﱟ  reason: contains not printable characters */
        private String f48 = null;

        /* renamed from: ﱡ  reason: contains not printable characters */
        private final Set<ISAdQualityInitListener> f49 = new HashSet();

        /* renamed from: ﺙ  reason: contains not printable characters */
        private boolean f50 = false;

        /* renamed from: ﻏ  reason: contains not printable characters */
        private ISAdQualityDeviceIdType f51 = ISAdQualityDeviceIdType.NONE;

        /* renamed from: ﻐ  reason: contains not printable characters */
        private boolean f52 = false;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private ISAdQualityLogLevel f53 = ISAdQualityLogLevel.INFO;

        /* renamed from: ｋ  reason: contains not printable characters */
        private boolean f54 = false;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private String f55 = null;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private boolean f56 = false;

        public Builder addAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            this.f49.add(iSAdQualityInitListener);
            return this;
        }

        public ISAdQualityConfig build() {
            return new ISAdQualityConfig(this.f55, this.f54, this.f56, this.f52, this.f53, this.f49, this.f48, this.f50, this.f47, this.f51, this.f46, (byte) 0);
        }

        public Builder removeAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            this.f49.remove(iSAdQualityInitListener);
            return this;
        }

        @Deprecated
        public Builder setAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            return addAdQualityInitListener(iSAdQualityInitListener);
        }

        public Builder setCoppa(boolean z) {
            this.f50 = z;
            this.f47 = true;
            return this;
        }

        public Builder setDeviceIdType(ISAdQualityDeviceIdType iSAdQualityDeviceIdType) {
            this.f51 = iSAdQualityDeviceIdType;
            return this;
        }

        public Builder setInitializationSource(String str) {
            if (kd.m3884(str, 20)) {
                this.f48 = str;
            } else {
                StringBuilder sb = new StringBuilder("setInitializationSource( ");
                sb.append(str);
                sb.append(" ) init source must have length of 1-20");
                n.m3954("ISAdQualityConfig", sb.toString());
            }
            return this;
        }

        public Builder setLogLevel(ISAdQualityLogLevel iSAdQualityLogLevel) {
            this.f53 = iSAdQualityLogLevel;
            return this;
        }

        public Builder setMetaData(JSONObject jSONObject) {
            if (jSONObject != null) {
                int i = 0;
                while (i < jSONObject.names().length()) {
                    try {
                        String string = jSONObject.names().getString(i);
                        Object opt = jSONObject.opt(string);
                        if (opt instanceof String) {
                            setMetaData(string, (String) opt);
                        } else {
                            StringBuilder sb = new StringBuilder("setMetaData( ");
                            sb.append(string);
                            sb.append(" , ");
                            sb.append(opt);
                            sb.append(" ) value must be a string");
                            n.m3954("ISAdQualityConfig", sb.toString());
                        }
                        i++;
                    } catch (Exception unused) {
                    }
                }
            }
            return this;
        }

        public Builder setTestMode(boolean z) {
            this.f56 = z;
            this.f52 = true;
            return this;
        }

        public Builder setUserId(String str) {
            this.f55 = str;
            this.f54 = true;
            return this;
        }

        public Builder setMetaData(String str, String str2) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    return this;
                }
                if (!an.m502(str)) {
                    if (an.m504(this.f46, str)) {
                        StringBuilder sb = new StringBuilder("setMetaData( ");
                        sb.append(str);
                        sb.append(" , ");
                        sb.append(str2);
                        sb.append(" ) limited to 5 meta data values. Ignoring meta data value.");
                        n.m3954("ISAdQualityConfig", sb.toString());
                        return this;
                    } else if (!an.m503(str, str2)) {
                        StringBuilder sb2 = new StringBuilder("setMetaData( ");
                        sb2.append(str);
                        sb2.append(" , ");
                        sb2.append(str2);
                        sb2.append(" ) the length of both the key and the value should be between 1 and 64 characters.");
                        n.m3954("ISAdQualityConfig", sb2.toString());
                        return this;
                    }
                }
                this.f46.put(str, str2);
                return this;
            } catch (Exception unused) {
            }
        }
    }
}
