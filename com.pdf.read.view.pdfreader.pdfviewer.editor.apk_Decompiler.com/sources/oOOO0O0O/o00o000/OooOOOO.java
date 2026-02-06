package oOOO0O0O.o00O000;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooOOOO {
    private OooOOO adsConfiguration;
    private C1871OooOOOo clippingConfiguration;
    private String customCacheKey;
    private C1874OooOOoo drmConfiguration;
    private long imageDurationMs;
    private C1875OooOo0 liveConfiguration;
    private String mediaId;
    private C1884OooOooo mediaMetadata;
    private String mimeType;
    private C1879OooOoO0 requestMetadata;
    private List<StreamKey> streamKeys;
    private ImmutableList<C1882OooOoo0> subtitleConfigurations;
    private Object tag;
    private Uri uri;

    public OooOOOO() {
        this.clippingConfiguration = new C1871OooOOOo();
        this.drmConfiguration = new C1874OooOOoo();
        this.streamKeys = Collections.emptyList();
        this.subtitleConfigurations = ImmutableList.of();
        this.liveConfiguration = new C1875OooOo0();
        this.requestMetadata = C1879OooOoO0.DxDJysLV5r;
        this.imageDurationMs = C.TIME_UNSET;
    }

    public final void BsUTWEAMAI(Object obj) {
        this.tag = obj;
    }

    public final void DxDJysLV5r(ImmutableList immutableList) {
        this.subtitleConfigurations = ImmutableList.copyOf(immutableList);
    }

    /* JADX WARNING: type inference failed for: r15v0, types: [oOOO0O0O.o00O000.OooOOo0, oOOO0O0O.o00O000.OooOOo] */
    public final C1881OooOoo HISPj7KHQ7() {
        C1877OooOo0o oooOo0o;
        OooOo00 oooOo00;
        C8253OooO0Oo.OooOOO0(this.drmConfiguration.licenseUri == null || this.drmConfiguration.scheme != null);
        Uri uri2 = this.uri;
        if (uri2 != null) {
            String str = this.mimeType;
            if (this.drmConfiguration.scheme != null) {
                C1874OooOOoo oooOOoo = this.drmConfiguration;
                oooOOoo.getClass();
                oooOo00 = new OooOo00(oooOOoo);
            } else {
                oooOo00 = null;
            }
            oooOo0o = new C1877OooOo0o(uri2, str, oooOo00, this.streamKeys, this.customCacheKey, this.subtitleConfigurations, this.tag, this.imageDurationMs);
        } else {
            oooOo0o = null;
        }
        String str2 = this.mediaId;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        C1871OooOOOo oooOOOo = this.clippingConfiguration;
        oooOOOo.getClass();
        ? oooOOo0 = new C1873OooOOo0(oooOOOo);
        C1875OooOo0 oooOo0 = this.liveConfiguration;
        oooOo0.getClass();
        C1876OooOo0O oooOo0O = new C1876OooOo0O(oooOo0);
        C1884OooOooo oooOooo = this.mediaMetadata;
        if (oooOooo == null) {
            oooOooo = C1884OooOooo.OooOoO0;
        }
        return new C1881OooOoo(str3, oooOOo0, oooOo0o, oooOo0O, oooOooo, this.requestMetadata);
    }

    public final void R7N8DF4OVS(Uri uri2) {
        this.uri = uri2;
    }

    public final void Wja3o2vx62(C1876OooOo0O oooOo0O) {
        this.liveConfiguration = new C1875OooOo0(oooOo0O);
    }

    public final void cWbN6pumKk(String str) {
        this.uri = str == null ? null : Uri.parse(str);
    }

    public final void eyd3OXAZgV(String str) {
        str.getClass();
        this.mediaId = str;
    }

    public OooOOOO(C1881OooOoo oooOoo) {
        this();
        C1874OooOOoo oooOOoo;
        C1872OooOOo oooOOo = oooOoo.BsUTWEAMAI;
        oooOOo.getClass();
        this.clippingConfiguration = new C1871OooOOOo(oooOOo);
        this.mediaId = oooOoo.HISPj7KHQ7;
        this.mediaMetadata = oooOoo.DxDJysLV5r;
        C1876OooOo0O oooOo0O = oooOoo.eyd3OXAZgV;
        oooOo0O.getClass();
        this.liveConfiguration = new C1875OooOo0(oooOo0O);
        this.requestMetadata = oooOoo.R7N8DF4OVS;
        C1877OooOo0o oooOo0o = oooOoo.Wja3o2vx62;
        if (oooOo0o != null) {
            this.customCacheKey = oooOo0o.BsUTWEAMAI;
            this.mimeType = oooOo0o.Wja3o2vx62;
            this.uri = oooOo0o.HISPj7KHQ7;
            this.streamKeys = oooOo0o.DxDJysLV5r;
            this.subtitleConfigurations = oooOo0o.R7N8DF4OVS;
            this.tag = oooOo0o.cWbN6pumKk;
            OooOo00 oooOo00 = oooOo0o.eyd3OXAZgV;
            if (oooOo00 != null) {
                oooOOoo = new C1874OooOOoo(oooOo00);
            } else {
                oooOOoo = new C1874OooOOoo();
            }
            this.drmConfiguration = oooOOoo;
            this.imageDurationMs = oooOo0o.SJowARcXwM;
        }
    }
}
