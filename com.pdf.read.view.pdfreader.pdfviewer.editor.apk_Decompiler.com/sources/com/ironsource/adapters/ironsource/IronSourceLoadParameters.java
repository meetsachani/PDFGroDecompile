package com.ironsource.adapters.ironsource;

import com.ironsource.dc;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public interface IronSourceLoadParameters {

    public static final class Base implements IronSourceLoadParameters {
        @NotNull
        private final JSONObject loadConfig;
        @Nullable
        private final String serverData;

        public Base(@NotNull JSONObject jSONObject, @Nullable String str) {
            C8255OooO0o0.OooOOO0(jSONObject, "loadConfig");
            this.loadConfig = jSONObject;
            this.serverData = str;
        }

        @NotNull
        public JSONObject config() {
            return this.loadConfig;
        }

        public boolean demandOnly() {
            return this.loadConfig.optBoolean(Constants.DEMAND_ONLY, false);
        }

        @NotNull
        public HashMap<String, String> value() {
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put("isOneFlow", String.valueOf(this.loadConfig.optBoolean("isOneFlow")));
            if (this.serverData != null) {
                String a = d.b().a(this.serverData);
                C8255OooO0o0.OooOO0o(a, "getInstance().getAdmFromServerData(serverData)");
                hashMap.put("adm", a);
                hashMap.putAll(d.b().b(this.serverData));
            }
            return hashMap;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Base(JSONObject jSONObject, String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this(jSONObject, (i & 2) != 0 ? null : str);
        }
    }

    public static final class Constants {
        @NotNull
        public static final String ADM_KEY = "adm";
        @NotNull
        public static final String DEMAND_ONLY = "demandOnly";
        @NotNull
        public static final Constants INSTANCE = new Constants();
        @NotNull
        public static final String ONE_FLOW_KEY = "isOneFlow";

        private Constants() {
        }
    }

    public static final class WithLog implements IronSourceLoadParameters {
        @NotNull
        private final IronSourceLoadParameters loadParameters;

        public WithLog(@NotNull IronSourceLoadParameters ironSourceLoadParameters) {
            C8255OooO0o0.OooOOO0(ironSourceLoadParameters, "loadParameters");
            this.loadParameters = ironSourceLoadParameters;
        }

        @NotNull
        public JSONObject config() {
            return this.loadParameters.config();
        }

        public boolean demandOnly() {
            return this.loadParameters.demandOnly();
        }

        @NotNull
        public HashMap<String, String> value() {
            HashMap<String, String> value = this.loadParameters.value();
            if (!value.isEmpty()) {
                IronLog.ADAPTER_API.verbose("instance extra params:");
                for (String next : value.keySet()) {
                    IronLog ironLog = IronLog.ADAPTER_API;
                    ironLog.verbose(next + dc.T + value.get(next));
                }
            }
            return value;
        }
    }

    @NotNull
    JSONObject config();

    boolean demandOnly();

    @NotNull
    HashMap<String, String> value();
}
