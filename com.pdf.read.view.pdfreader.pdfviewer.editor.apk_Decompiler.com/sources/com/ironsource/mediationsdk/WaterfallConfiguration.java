package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.q9;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@C8197BsUTWEAMAI
public final class WaterfallConfiguration {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private final Double a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Double f4919b;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final WaterfallConfigurationBuilder builder() {
            return new WaterfallConfigurationBuilder();
        }

        @NotNull
        public final WaterfallConfiguration empty() {
            return builder().build();
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    @C8197BsUTWEAMAI
    public static final class WaterfallConfigurationBuilder {
        @Nullable
        private Double a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private Double f4920b;

        @NotNull
        public final WaterfallConfiguration build() {
            return new WaterfallConfiguration(this, (C8263OyIbF7L6XB) null);
        }

        @Nullable
        public final Double getCeiling$mediationsdk_release() {
            return this.f4920b;
        }

        @Nullable
        public final Double getFloor$mediationsdk_release() {
            return this.a;
        }

        @NotNull
        public final WaterfallConfigurationBuilder setCeiling(double d) {
            this.f4920b = Double.valueOf(d);
            return this;
        }

        public final void setCeiling$mediationsdk_release(@Nullable Double d) {
            this.f4920b = d;
        }

        @NotNull
        public final WaterfallConfigurationBuilder setFloor(double d) {
            this.a = Double.valueOf(d);
            return this;
        }

        public final void setFloor$mediationsdk_release(@Nullable Double d) {
            this.a = d;
        }
    }

    private WaterfallConfiguration(WaterfallConfigurationBuilder waterfallConfigurationBuilder) {
        this.a = waterfallConfigurationBuilder.getFloor$mediationsdk_release();
        this.f4919b = waterfallConfigurationBuilder.getCeiling$mediationsdk_release();
    }

    @NotNull
    public static final WaterfallConfigurationBuilder builder() {
        return Companion.builder();
    }

    @NotNull
    public static final WaterfallConfiguration empty() {
        return Companion.empty();
    }

    @Nullable
    public final Double getCeiling() {
        return this.f4919b;
    }

    @Nullable
    public final Double getFloor() {
        return this.a;
    }

    @NotNull
    public final String toJsonString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ceiling", this.f4919b);
            jSONObject.put("floor", this.a);
        } catch (JSONException e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.getMessage());
        }
        String jSONObject2 = jSONObject.toString();
        C8255OooO0o0.OooOO0o(jSONObject2, "json.toString()");
        return jSONObject2;
    }

    @NotNull
    public String toString() {
        return "WaterfallConfiguration" + toJsonString();
    }

    public /* synthetic */ WaterfallConfiguration(WaterfallConfigurationBuilder waterfallConfigurationBuilder, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(waterfallConfigurationBuilder);
    }
}
