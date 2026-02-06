package oOOO0O0O.o0OOo0O;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.UUID;

/* renamed from: oOOO0O0O.o0OOo0O.Oooo  reason: case insensitive filesystem */
public final class C4167Oooo {
    /* access modifiers changed from: private */
    public boolean forceDefaultLicenseUri;
    /* access modifiers changed from: private */
    public ImmutableList<Integer> forcedSessionTrackTypes;
    /* access modifiers changed from: private */
    @Nullable
    public byte[] keySetId;
    /* access modifiers changed from: private */
    public ImmutableMap<String, String> licenseRequestHeaders;
    /* access modifiers changed from: private */
    @Nullable
    public Uri licenseUri;
    /* access modifiers changed from: private */
    public boolean multiSession;
    /* access modifiers changed from: private */
    public boolean playClearContentWithoutKey;
    /* access modifiers changed from: private */
    @Nullable
    public UUID scheme;

    public C4167Oooo() {
        this.licenseRequestHeaders = ImmutableMap.of();
        this.forcedSessionTrackTypes = ImmutableList.of();
    }

    public C4167Oooo(C4178OoooO00 ooooO00) {
        this.scheme = ooooO00.HISPj7KHQ7;
        this.licenseUri = ooooO00.Wja3o2vx62;
        this.licenseRequestHeaders = ooooO00.eyd3OXAZgV;
        this.multiSession = ooooO00.DxDJysLV5r;
        this.playClearContentWithoutKey = ooooO00.BsUTWEAMAI;
        this.forceDefaultLicenseUri = ooooO00.R7N8DF4OVS;
        this.forcedSessionTrackTypes = ooooO00.cWbN6pumKk;
        this.keySetId = ooooO00.keySetId;
    }
}
