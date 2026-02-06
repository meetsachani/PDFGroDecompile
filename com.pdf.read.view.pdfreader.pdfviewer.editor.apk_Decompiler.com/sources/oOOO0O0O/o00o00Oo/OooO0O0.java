package oOOO0O0O.o00O00OO;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooO0O0 implements R7N8DF4OVS {
    private static final String SCHEME_ANDROID_RESOURCE = "android.resource";
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_DATA = "data";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String SCHEME_UDP = "udp";
    private static final String TAG = "DefaultDataSource";
    private R7N8DF4OVS assetDataSource;
    private final R7N8DF4OVS baseDataSource;
    private R7N8DF4OVS contentDataSource;
    private final Context context;
    private R7N8DF4OVS dataSchemeDataSource;
    private R7N8DF4OVS dataSource;
    private R7N8DF4OVS fileDataSource;
    private R7N8DF4OVS rawResourceDataSource;
    private R7N8DF4OVS rtmpDataSource;
    private final List<OooOOO0> transferListeners = new ArrayList();
    private R7N8DF4OVS udpDataSource;

    public OooO0O0(Context context2, R7N8DF4OVS r7n8df4ovs) {
        this.context = context2.getApplicationContext();
        r7n8df4ovs.getClass();
        this.baseDataSource = r7n8df4ovs;
    }

    public static void BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs, OooOOO0 oooOOO0) {
        if (r7n8df4ovs != null) {
            r7n8df4ovs.Wja3o2vx62(oooOOO0);
        }
    }

    public final void DxDJysLV5r(R7N8DF4OVS r7n8df4ovs) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            r7n8df4ovs.Wja3o2vx62(this.transferListeners.get(i));
        }
    }

    public final void Wja3o2vx62(OooOOO0 oooOOO0) {
        oooOOO0.getClass();
        this.baseDataSource.Wja3o2vx62(oooOOO0);
        this.transferListeners.add(oooOOO0);
        BsUTWEAMAI(this.fileDataSource, oooOOO0);
        BsUTWEAMAI(this.assetDataSource, oooOOO0);
        BsUTWEAMAI(this.contentDataSource, oooOOO0);
        BsUTWEAMAI(this.rtmpDataSource, oooOOO0);
        BsUTWEAMAI(this.udpDataSource, oooOOO0);
        BsUTWEAMAI(this.dataSchemeDataSource, oooOOO0);
        BsUTWEAMAI(this.rawResourceDataSource, oooOOO0);
    }

    public final void close() {
        R7N8DF4OVS r7n8df4ovs = this.dataSource;
        if (r7n8df4ovs != null) {
            try {
                r7n8df4ovs.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    public final long eyd3OXAZgV(OyIbF7L6XB oyIbF7L6XB) {
        C8253OooO0Oo.OooOOO0(this.dataSource == null);
        String scheme = oyIbF7L6XB.HISPj7KHQ7.getScheme();
        int i = C1919OooOo0o.HISPj7KHQ7;
        Uri uri = oyIbF7L6XB.HISPj7KHQ7;
        String scheme2 = uri.getScheme();
        if (TextUtils.isEmpty(scheme2) || "file".equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.fileDataSource == null) {
                    Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(false);
                    this.fileDataSource = wja3o2vx62;
                    DxDJysLV5r(wja3o2vx62);
                }
                this.dataSource = this.fileDataSource;
            } else {
                if (this.assetDataSource == null) {
                    HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(this.context);
                    this.assetDataSource = hISPj7KHQ7;
                    DxDJysLV5r(hISPj7KHQ7);
                }
                this.dataSource = this.assetDataSource;
            }
        } else if (SCHEME_ASSET.equals(scheme)) {
            if (this.assetDataSource == null) {
                HISPj7KHQ7 hISPj7KHQ72 = new HISPj7KHQ7(this.context);
                this.assetDataSource = hISPj7KHQ72;
                DxDJysLV5r(hISPj7KHQ72);
            }
            this.dataSource = this.assetDataSource;
        } else if ("content".equals(scheme)) {
            if (this.contentDataSource == null) {
                eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this.context);
                this.contentDataSource = eyd3oxazgv;
                DxDJysLV5r(eyd3oxazgv);
            }
            this.dataSource = this.contentDataSource;
        } else if (SCHEME_RTMP.equals(scheme)) {
            if (this.rtmpDataSource == null) {
                try {
                    R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor((Class[]) null).newInstance((Object[]) null);
                    this.rtmpDataSource = r7n8df4ovs;
                    DxDJysLV5r(r7n8df4ovs);
                } catch (ClassNotFoundException unused) {
                    OooO.R7N8DF4OVS(TAG, "Attempting to play RTMP stream without depending on the RTMP extension");
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating RTMP extension", e);
                }
                if (this.rtmpDataSource == null) {
                    this.rtmpDataSource = this.baseDataSource;
                }
            }
            this.dataSource = this.rtmpDataSource;
        } else if (SCHEME_UDP.equals(scheme)) {
            if (this.udpDataSource == null) {
                OooOOO oooOOO = new OooOOO();
                this.udpDataSource = oooOOO;
                DxDJysLV5r(oooOOO);
            }
            this.dataSource = this.udpDataSource;
        } else if ("data".equals(scheme)) {
            if (this.dataSchemeDataSource == null) {
                Wja3o2vx62 wja3o2vx622 = new Wja3o2vx62(false);
                this.dataSchemeDataSource = wja3o2vx622;
                DxDJysLV5r(wja3o2vx622);
            }
            this.dataSource = this.dataSchemeDataSource;
        } else if ("rawresource".equals(scheme) || SCHEME_ANDROID_RESOURCE.equals(scheme)) {
            if (this.rawResourceDataSource == null) {
                OooOO0O oooOO0O = new OooOO0O(this.context);
                this.rawResourceDataSource = oooOO0O;
                DxDJysLV5r(oooOO0O);
            }
            this.dataSource = this.rawResourceDataSource;
        } else {
            this.dataSource = this.baseDataSource;
        }
        return this.dataSource.eyd3OXAZgV(oyIbF7L6XB);
    }

    public final Map getResponseHeaders() {
        R7N8DF4OVS r7n8df4ovs = this.dataSource;
        return r7n8df4ovs == null ? Collections.emptyMap() : r7n8df4ovs.getResponseHeaders();
    }

    public final Uri getUri() {
        R7N8DF4OVS r7n8df4ovs = this.dataSource;
        if (r7n8df4ovs == null) {
            return null;
        }
        return r7n8df4ovs.getUri();
    }

    public final int read(byte[] bArr, int i, int i2) {
        R7N8DF4OVS r7n8df4ovs = this.dataSource;
        r7n8df4ovs.getClass();
        return r7n8df4ovs.read(bArr, i, i2);
    }
}
