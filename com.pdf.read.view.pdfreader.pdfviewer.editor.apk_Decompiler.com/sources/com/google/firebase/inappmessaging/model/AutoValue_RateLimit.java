package com.google.firebase.inappmessaging.model;

import com.google.firebase.inappmessaging.model.RateLimit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

final class AutoValue_RateLimit extends RateLimit {
    private final long limit;
    private final String limiterKey;
    private final long timeToLiveMillis;

    public static final class Builder extends RateLimit.Builder {
        private long limit;
        private String limiterKey;
        private byte set$0;
        private long timeToLiveMillis;

        public RateLimit build() {
            String str;
            if (this.set$0 == 3 && (str = this.limiterKey) != null) {
                return new AutoValue_RateLimit(str, this.limit, this.timeToLiveMillis);
            }
            StringBuilder sb = new StringBuilder();
            if (this.limiterKey == null) {
                sb.append(" limiterKey");
            }
            if ((this.set$0 & 1) == 0) {
                sb.append(" limit");
            }
            if ((this.set$0 & 2) == 0) {
                sb.append(" timeToLiveMillis");
            }
            throw new IllegalStateException(C5436HISPj7KHQ7.R7N8DF4OVS(sb, "Missing required properties:"));
        }

        public RateLimit.Builder setLimit(long j) {
            this.limit = j;
            this.set$0 = (byte) (this.set$0 | 1);
            return this;
        }

        public RateLimit.Builder setLimiterKey(String str) {
            if (str != null) {
                this.limiterKey = str;
                return this;
            }
            throw new NullPointerException("Null limiterKey");
        }

        public RateLimit.Builder setTimeToLiveMillis(long j) {
            this.timeToLiveMillis = j;
            this.set$0 = (byte) (this.set$0 | 2);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RateLimit)) {
            return false;
        }
        RateLimit rateLimit = (RateLimit) obj;
        return this.limiterKey.equals(rateLimit.limiterKey()) && this.limit == rateLimit.limit() && this.timeToLiveMillis == rateLimit.timeToLiveMillis();
    }

    public int hashCode() {
        long j = this.limit;
        long j2 = this.timeToLiveMillis;
        return ((((this.limiterKey.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public long limit() {
        return this.limit;
    }

    public String limiterKey() {
        return this.limiterKey;
    }

    public long timeToLiveMillis() {
        return this.timeToLiveMillis;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RateLimit{limiterKey=");
        sb.append(this.limiterKey);
        sb.append(", limit=");
        sb.append(this.limit);
        sb.append(", timeToLiveMillis=");
        return C2371HISPj7KHQ7.OooO0o(sb, this.timeToLiveMillis, "}");
    }

    private AutoValue_RateLimit(String str, long j, long j2) {
        this.limiterKey = str;
        this.limit = j;
        this.timeToLiveMillis = j2;
    }
}
