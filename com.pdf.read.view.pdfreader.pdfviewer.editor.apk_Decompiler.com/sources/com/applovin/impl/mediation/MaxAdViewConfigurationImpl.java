package com.applovin.impl.mediation;

import com.applovin.impl.sdk.o;
import com.applovin.mediation.MaxAdViewConfiguration;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class MaxAdViewConfigurationImpl extends MaxAdViewConfiguration {
    private final MaxAdViewConfiguration.AdaptiveType a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3367b;
    private final int c;

    public static class BuilderImpl implements MaxAdViewConfiguration.Builder {
        /* access modifiers changed from: private */
        public MaxAdViewConfiguration.AdaptiveType a = MaxAdViewConfiguration.AdaptiveType.NONE;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f3368b = -1;
        /* access modifiers changed from: private */
        public int c = -1;

        public MaxAdViewConfiguration build() {
            return new MaxAdViewConfigurationImpl(this);
        }

        public MaxAdViewConfiguration.AdaptiveType getAdaptiveType() {
            return this.a;
        }

        public int getAdaptiveWidth() {
            return this.f3368b;
        }

        public int getInlineMaximumHeight() {
            return this.c;
        }

        public MaxAdViewConfiguration.Builder setAdaptiveType(MaxAdViewConfiguration.AdaptiveType adaptiveType) {
            o.e("MaxAdViewConfiguration", "setAdaptiveType(adaptiveType=" + adaptiveType + ")");
            this.a = adaptiveType;
            return this;
        }

        public MaxAdViewConfiguration.Builder setAdaptiveWidth(int i) {
            o.e("MaxAdViewConfiguration", "setAdaptiveWidth(adaptiveWidth=" + i + ")");
            this.f3368b = i;
            return this;
        }

        public MaxAdViewConfiguration.Builder setInlineMaximumHeight(int i) {
            o.e("MaxAdViewConfiguration", "setInlineMaximumHeight(inlineMaximumHeight=" + i + ")");
            this.c = i;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MaxAdViewConfiguration.Builder{adaptiveType=");
            sb.append(this.a);
            sb.append(", adaptiveWidth=");
            sb.append(this.f3368b);
            sb.append(", inlineMaximumHeight=");
            return C2371HISPj7KHQ7.OooO0o0(sb, this.c, "}");
        }
    }

    public MaxAdViewConfiguration.AdaptiveType getAdaptiveType() {
        return this.a;
    }

    public int getAdaptiveWidth() {
        return this.f3367b;
    }

    public int getInlineMaximumHeight() {
        return this.c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MaxAdViewConfiguration{adaptiveType=");
        sb.append(this.a);
        sb.append(", adaptiveWidth=");
        sb.append(this.f3367b);
        sb.append(", inlineMaximumHeight=");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.c, "}");
    }

    private MaxAdViewConfigurationImpl(BuilderImpl builderImpl) {
        this.a = builderImpl.a;
        this.f3367b = builderImpl.f3368b;
        this.c = builderImpl.c;
    }
}
