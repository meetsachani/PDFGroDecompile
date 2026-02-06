package com.applovin.impl.mediation;

import com.applovin.mediation.MaxReward;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class MaxRewardImpl implements MaxReward {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3372b;

    private MaxRewardImpl(int i, String str) {
        if (i >= 0) {
            this.a = str;
            this.f3372b = i;
            return;
        }
        throw new IllegalArgumentException("Reward amount must be greater than or equal to 0");
    }

    public static MaxReward create(int i, String str) {
        return new MaxRewardImpl(i, str);
    }

    public static MaxReward createDefault() {
        return create(0, "");
    }

    public final int getAmount() {
        return this.f3372b;
    }

    public final String getLabel() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MaxReward{amount=");
        sb.append(this.f3372b);
        sb.append(", label=");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.a, "}");
    }
}
