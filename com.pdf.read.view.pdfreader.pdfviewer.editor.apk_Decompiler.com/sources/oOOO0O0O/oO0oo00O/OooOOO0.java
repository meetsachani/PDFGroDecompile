package oOOO0O0O.oO0OO00O;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import oOOO0O0O.oO00oOo0.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

public final class OooOOO0 extends BroadcastReceiver {
    @Nullable
    private OyIbF7L6XB webClient;

    @Nullable
    public final OyIbF7L6XB getWebClient() {
        return this.webClient;
    }

    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        String str;
        if (intent != null) {
            try {
                str = intent.getAction();
            } catch (Exception e) {
                String localizedMessage = e.getLocalizedMessage();
                if (localizedMessage != null) {
                    OooO.Companion.e("RingerModeReceiver", localizedMessage);
                    return;
                }
                return;
            }
        } else {
            str = null;
        }
        if (C8255OooO0o0.OooO0o(str, "android.media.RINGER_MODE_CHANGED")) {
            int intExtra = intent.getIntExtra("android.media.EXTRA_RINGER_MODE", -1);
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.d("RingerModeReceiver", "receive ringermode: " + intExtra);
            if (intExtra == 0) {
                OyIbF7L6XB oyIbF7L6XB = this.webClient;
                if (oyIbF7L6XB != null) {
                    oyIbF7L6XB.notifySilentModeChange(true);
                }
            } else if (intExtra == 1) {
                OyIbF7L6XB oyIbF7L6XB2 = this.webClient;
                if (oyIbF7L6XB2 != null) {
                    oyIbF7L6XB2.notifySilentModeChange(true);
                }
            } else if (intExtra == 2) {
                OyIbF7L6XB oyIbF7L6XB3 = this.webClient;
                if (oyIbF7L6XB3 != null) {
                    oyIbF7L6XB3.notifySilentModeChange(false);
                }
            }
        }
    }

    public final void setWebClient(@Nullable OyIbF7L6XB oyIbF7L6XB) {
        this.webClient = oyIbF7L6XB;
    }
}
