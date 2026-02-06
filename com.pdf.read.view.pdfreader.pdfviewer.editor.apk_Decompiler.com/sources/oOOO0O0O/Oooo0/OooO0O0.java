package oOOO0O0O.Oooo0;

import android.content.Intent;
import android.content.IntentSender;
import androidx.activity.result.IntentSenderRequest;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0O0 {
    private Intent fillInIntent;
    private int flagsMask;
    private int flagsValues;
    private final IntentSender intentSender;

    public OooO0O0(IntentSender intentSender2) {
        C8255OooO0o0.OooOOO0(intentSender2, "intentSender");
        this.intentSender = intentSender2;
    }

    public final IntentSenderRequest HISPj7KHQ7() {
        return new IntentSenderRequest(this.intentSender, this.fillInIntent, this.flagsMask, this.flagsValues);
    }

    public final void Wja3o2vx62(Intent intent) {
        this.fillInIntent = intent;
    }

    public final void eyd3OXAZgV(int i, int i2) {
        this.flagsValues = i;
        this.flagsMask = i2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OooO0O0(android.app.PendingIntent r2) {
        /*
            r1 = this;
            java.lang.String r0 = "pendingIntent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            android.content.IntentSender r2 = r2.getIntentSender()
            java.lang.String r0 = "pendingIntent.intentSender"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r0)
            r1.<init>((android.content.IntentSender) r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0.OooO0O0.<init>(android.app.PendingIntent):void");
    }
}
