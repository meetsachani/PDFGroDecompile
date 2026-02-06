package com.google.android.play.core.review;

import android.app.PendingIntent;

final class zza extends ReviewInfo {
    private final PendingIntent zza;
    private final boolean zzb;

    public zza(PendingIntent pendingIntent, boolean z) {
        if (pendingIntent != null) {
            this.zza = pendingIntent;
            this.zzb = z;
            return;
        }
        throw new NullPointerException("Null pendingIntent");
    }

    public final PendingIntent HISPj7KHQ7() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReviewInfo) {
            ReviewInfo reviewInfo = (ReviewInfo) obj;
            return this.zza.equals(reviewInfo.HISPj7KHQ7()) && this.zzb == reviewInfo.eyd3OXAZgV();
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.zzb;
    }

    public final int hashCode() {
        return ((this.zza.hashCode() ^ 1000003) * 1000003) ^ (true != this.zzb ? 1237 : 1231);
    }

    public final String toString() {
        String obj = this.zza.toString();
        boolean z = this.zzb;
        return "ReviewInfo{pendingIntent=" + obj + ", isNoOp=" + z + "}";
    }
}
