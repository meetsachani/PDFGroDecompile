package com.facebook.appevents.iap;

import com.ironsource.d9;
import java.util.Currency;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InAppPurchase {
    private final double amount;
    @NotNull
    private final Currency currency;
    @NotNull
    private final String eventName;

    public InAppPurchase(@NotNull String str, double d, @NotNull Currency currency2) {
        C8255OooO0o0.OooOOO0(str, d9.h.j0);
        C8255OooO0o0.OooOOO0(currency2, "currency");
        this.eventName = str;
        this.amount = d;
        this.currency = currency2;
    }

    public static /* synthetic */ InAppPurchase copy$default(InAppPurchase inAppPurchase, String str, double d, Currency currency2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inAppPurchase.eventName;
        }
        if ((i & 2) != 0) {
            d = inAppPurchase.amount;
        }
        if ((i & 4) != 0) {
            currency2 = inAppPurchase.currency;
        }
        return inAppPurchase.copy(str, d, currency2);
    }

    @NotNull
    public final String component1() {
        return this.eventName;
    }

    public final double component2() {
        return this.amount;
    }

    @NotNull
    public final Currency component3() {
        return this.currency;
    }

    @NotNull
    public final InAppPurchase copy(@NotNull String str, double d, @NotNull Currency currency2) {
        C8255OooO0o0.OooOOO0(str, d9.h.j0);
        C8255OooO0o0.OooOOO0(currency2, "currency");
        return new InAppPurchase(str, d, currency2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InAppPurchase)) {
            return false;
        }
        InAppPurchase inAppPurchase = (InAppPurchase) obj;
        return C8255OooO0o0.OooO0o(this.eventName, inAppPurchase.eventName) && Double.compare(this.amount, inAppPurchase.amount) == 0 && C8255OooO0o0.OooO0o(this.currency, inAppPurchase.currency);
    }

    public final double getAmount() {
        return this.amount;
    }

    @NotNull
    public final Currency getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    public int hashCode() {
        int hashCode = Double.hashCode(this.amount);
        return this.currency.hashCode() + ((hashCode + (this.eventName.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "InAppPurchase(eventName=" + this.eventName + ", amount=" + this.amount + ", currency=" + this.currency + ')';
    }
}
