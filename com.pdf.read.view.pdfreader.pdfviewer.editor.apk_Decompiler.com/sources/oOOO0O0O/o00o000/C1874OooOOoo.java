package oOOO0O0O.o00O000;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.UUID;

/* renamed from: oOOO0O0O.o00O000.OooOOoo  reason: case insensitive filesystem */
public final class C1874OooOOoo {
    /* access modifiers changed from: private */
    public boolean forceDefaultLicenseUri;
    /* access modifiers changed from: private */
    public ImmutableList<Integer> forcedSessionTrackTypes;
    /* access modifiers changed from: private */
    public byte[] keySetId;
    /* access modifiers changed from: private */
    public ImmutableMap<String, String> licenseRequestHeaders;
    /* access modifiers changed from: private */
    public Uri licenseUri;
    /* access modifiers changed from: private */
    public boolean multiSession;
    /* access modifiers changed from: private */
    public boolean playClearContentWithoutKey;
    /* access modifiers changed from: private */
    public UUID scheme;

    public C1874OooOOoo() {
        this.licenseRequestHeaders = ImmutableMap.of();
        this.playClearContentWithoutKey = true;
        this.forcedSessionTrackTypes = ImmutableList.of();
    }

    public C1874OooOOoo(OooOo00 oooOo00) {
        this.scheme = oooOo00.HISPj7KHQ7;
        this.licenseUri = oooOo00.Wja3o2vx62;
        this.licenseRequestHeaders = oooOo00.eyd3OXAZgV;
        this.multiSession = oooOo00.DxDJysLV5r;
        this.playClearContentWithoutKey = oooOo00.BsUTWEAMAI;
        this.forceDefaultLicenseUri = oooOo00.R7N8DF4OVS;
        this.forcedSessionTrackTypes = oooOo00.cWbN6pumKk;
        this.keySetId = oooOo00.keySetId;
    }
}
