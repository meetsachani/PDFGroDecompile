package oOOO0O0O.oO00oOOo;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oOOo.SJowARcXwM  reason: case insensitive filesystem */
public final class C7524SJowARcXwM {
    @NotNull
    public static final C7526cWbN6pumKk Companion = new C7526cWbN6pumKk((C8263OyIbF7L6XB) null);
    private long adAvailabilityCallbackTime;
    @Nullable
    private String eventId;
    @Nullable
    private final Long lastAdLoadTime;
    private final long loadAdTime;
    private long playAdTime;
    private int screenOrientation;
    @Nullable
    private String templateSignals;
    private long timeBetweenAdAvailabilityAndPlayAd;
    private final long timeSinceLastAdLoad;

    public C7524SJowARcXwM() {
        this((Long) null, 0, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ C7524SJowARcXwM copy$default(C7524SJowARcXwM sJowARcXwM, Long l, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            l = sJowARcXwM.lastAdLoadTime;
        }
        if ((i & 2) != 0) {
            j = sJowARcXwM.loadAdTime;
        }
        return sJowARcXwM.copy(l, j);
    }

    public static /* synthetic */ void getAdAvailabilityCallbackTime$annotations() {
    }

    public static /* synthetic */ void getEventId$annotations() {
    }

    public static /* synthetic */ void getLastAdLoadTime$annotations() {
    }

    public static /* synthetic */ void getLoadAdTime$annotations() {
    }

    public static /* synthetic */ void getPlayAdTime$annotations() {
    }

    public static /* synthetic */ void getScreenOrientation$annotations() {
    }

    public static /* synthetic */ void getTemplateSignals$annotations() {
    }

    public static /* synthetic */ void getTimeBetweenAdAvailabilityAndPlayAd$annotations() {
    }

    private final long getTimeDifference(Long l, long j) {
        if (l == null) {
            return -1;
        }
        long longValue = j - l.longValue();
        if (longValue < 0) {
            return -1;
        }
        return longValue;
    }

    public static /* synthetic */ void getTimeSinceLastAdLoad$annotations() {
    }

    public static final void write$Self(@NotNull C7524SJowARcXwM sJowARcXwM, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || sJowARcXwM.templateSignals != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, o00O0O.HISPj7KHQ7, sJowARcXwM.templateSignals);
        }
        wja3o2vx62.OooOo0O(serialDescriptor, 1, sJowARcXwM.timeSinceLastAdLoad);
        if (wja3o2vx62.OooO0o(serialDescriptor) || sJowARcXwM.eventId != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, o00O0O.HISPj7KHQ7, sJowARcXwM.eventId);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || sJowARcXwM.timeBetweenAdAvailabilityAndPlayAd != 0) {
            wja3o2vx62.OooOo0O(serialDescriptor, 3, sJowARcXwM.timeBetweenAdAvailabilityAndPlayAd);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || sJowARcXwM.screenOrientation != 0) {
            wja3o2vx62.OooOOO0(4, sJowARcXwM.screenOrientation, serialDescriptor);
        }
    }

    public final void calculateTimeBetweenAdAvailabilityAndPlayAd() {
        this.timeBetweenAdAvailabilityAndPlayAd = getTimeDifference(Long.valueOf(this.adAvailabilityCallbackTime), this.playAdTime);
    }

    @Nullable
    public final Long component1() {
        return this.lastAdLoadTime;
    }

    public final long component2() {
        return this.loadAdTime;
    }

    @NotNull
    public final C7524SJowARcXwM copy(@Nullable Long l, long j) {
        return new C7524SJowARcXwM(l, j);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7524SJowARcXwM)) {
            return false;
        }
        C7524SJowARcXwM sJowARcXwM = (C7524SJowARcXwM) obj;
        return C8255OooO0o0.OooO0o(this.lastAdLoadTime, sJowARcXwM.lastAdLoadTime) && this.loadAdTime == sJowARcXwM.loadAdTime;
    }

    public final long getAdAvailabilityCallbackTime() {
        return this.adAvailabilityCallbackTime;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    @Nullable
    public final Long getLastAdLoadTime() {
        return this.lastAdLoadTime;
    }

    public final long getLoadAdTime() {
        return this.loadAdTime;
    }

    public final long getPlayAdTime() {
        return this.playAdTime;
    }

    public final int getScreenOrientation() {
        return this.screenOrientation;
    }

    @Nullable
    public final String getTemplateSignals() {
        return this.templateSignals;
    }

    public final long getTimeBetweenAdAvailabilityAndPlayAd() {
        return this.timeBetweenAdAvailabilityAndPlayAd;
    }

    public final long getTimeSinceLastAdLoad() {
        return this.timeSinceLastAdLoad;
    }

    public int hashCode() {
        Long l = this.lastAdLoadTime;
        return Long.hashCode(this.loadAdTime) + ((l == null ? 0 : l.hashCode()) * 31);
    }

    public final void setAdAvailabilityCallbackTime(long j) {
        this.adAvailabilityCallbackTime = j;
    }

    public final void setEventId(@Nullable String str) {
        this.eventId = str;
    }

    public final void setPlayAdTime(long j) {
        this.playAdTime = j;
    }

    public final void setScreenOrientation(int i) {
        this.screenOrientation = i;
    }

    public final void setTemplateSignals(@Nullable String str) {
        this.templateSignals = str;
    }

    public final void setTimeBetweenAdAvailabilityAndPlayAd(long j) {
        this.timeBetweenAdAvailabilityAndPlayAd = j;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("SignaledAd(lastAdLoadTime=");
        sb.append(this.lastAdLoadTime);
        sb.append(", loadAdTime=");
        return C0810OooO0o.OooO(sb, this.loadAdTime, ')');
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7524SJowARcXwM(int i, String str, long j, String str2, long j2, int i2, C8698Oooooo oooooo) {
        if (2 == (i & 2)) {
            this.lastAdLoadTime = 0L;
            this.loadAdTime = 0;
            if ((i & 1) == 0) {
                this.templateSignals = null;
            } else {
                this.templateSignals = str;
            }
            this.timeSinceLastAdLoad = j;
            if ((i & 4) == 0) {
                this.eventId = null;
            } else {
                this.eventId = str2;
            }
            if ((i & 8) == 0) {
                this.timeBetweenAdAvailabilityAndPlayAd = 0;
            } else {
                this.timeBetweenAdAvailabilityAndPlayAd = j2;
            }
            if ((i & 16) == 0) {
                this.screenOrientation = 0;
            } else {
                this.screenOrientation = i2;
            }
            this.adAvailabilityCallbackTime = 0;
            this.playAdTime = 0;
            this.timeSinceLastAdLoad = getTimeDifference(0L, 0);
            return;
        }
        C8691OoooOoO.BsUTWEAMAI(i, 2, C7523R7N8DF4OVS.INSTANCE.getDescriptor());
        throw null;
    }

    public C7524SJowARcXwM(@Nullable Long l, long j) {
        this.lastAdLoadTime = l;
        this.loadAdTime = j;
        this.timeSinceLastAdLoad = getTimeDifference(l, j);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7524SJowARcXwM(Long l, long j, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? 0L : l, (i & 2) != 0 ? 0 : j);
    }
}
