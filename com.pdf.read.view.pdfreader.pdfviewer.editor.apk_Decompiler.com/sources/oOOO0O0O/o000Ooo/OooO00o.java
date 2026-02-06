package oOOO0O0O.o000OOO;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

public final class OooO00o {
    public final PendingIntent BsUTWEAMAI;
    public final CharSequence DxDJysLV5r;
    public final Bundle HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    public final int eyd3OXAZgV;
    private boolean mAllowGeneratedReplies;
    private boolean mAuthenticationRequired;
    private final OooOo[] mDataOnlyRemoteInputs;
    private IconCompat mIcon;
    private final boolean mIsContextual;
    private final OooOo[] mRemoteInputs;
    private final int mSemanticAction;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public OooO00o(int i, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, OooOo[] oooOoArr, OooOo[] oooOoArr2, boolean z, int i2, boolean z2, boolean z3, boolean z4) {
        this(i == 0 ? null : IconCompat.HISPj7KHQ7(i, ""), charSequence, pendingIntent, bundle, oooOoArr, oooOoArr2, z, i2, z2, z3, z4);
    }

    public final boolean BsUTWEAMAI() {
        return this.mAuthenticationRequired;
    }

    public final int DxDJysLV5r() {
        return this.mSemanticAction;
    }

    public final boolean HISPj7KHQ7() {
        return this.mAllowGeneratedReplies;
    }

    public final boolean R7N8DF4OVS() {
        return this.mIsContextual;
    }

    public final IconCompat Wja3o2vx62() {
        int i;
        if (this.mIcon == null && (i = this.eyd3OXAZgV) != 0) {
            this.mIcon = IconCompat.HISPj7KHQ7(i, "");
        }
        return this.mIcon;
    }

    public final OooOo[] eyd3OXAZgV() {
        return this.mRemoteInputs;
    }

    public OooO00o(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, OooOo[] oooOoArr, OooOo[] oooOoArr2, boolean z, int i, boolean z2, boolean z3, boolean z4) {
        this.Wja3o2vx62 = true;
        this.mIcon = iconCompat;
        if (iconCompat != null) {
            int i2 = iconCompat.HISPj7KHQ7;
            if ((i2 == -1 ? ((Icon) iconCompat.Wja3o2vx62).getType() : i2) == 2) {
                this.eyd3OXAZgV = iconCompat.Wja3o2vx62();
            }
        }
        this.DxDJysLV5r = C1427OooOO0o.eyd3OXAZgV(charSequence);
        this.BsUTWEAMAI = pendingIntent;
        this.HISPj7KHQ7 = bundle == null ? new Bundle() : bundle;
        this.mRemoteInputs = oooOoArr;
        this.mDataOnlyRemoteInputs = oooOoArr2;
        this.mAllowGeneratedReplies = z;
        this.mSemanticAction = i;
        this.Wja3o2vx62 = z2;
        this.mIsContextual = z3;
        this.mAuthenticationRequired = z4;
    }
}
