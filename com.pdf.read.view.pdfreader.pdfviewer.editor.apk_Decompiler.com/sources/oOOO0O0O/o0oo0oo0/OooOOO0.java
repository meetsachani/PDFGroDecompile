package oOOO0O0O.o0Oo0Oo0;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class OooOOO0 implements C4656OooO0Oo {
    private static final String SCHEME_ANDROID_RESOURCE = "android.resource";
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_DATA = "data";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String SCHEME_UDP = "udp";
    private static final String TAG = "DefaultDataSource";
    @Nullable
    private C4656OooO0Oo assetDataSource;
    private final C4656OooO0Oo baseDataSource;
    @Nullable
    private C4656OooO0Oo contentDataSource;
    private final Context context;
    @Nullable
    private C4656OooO0Oo dataSchemeDataSource;
    @Nullable
    private C4656OooO0Oo dataSource;
    @Nullable
    private C4656OooO0Oo fileDataSource;
    @Nullable
    private C4656OooO0Oo rawResourceDataSource;
    @Nullable
    private C4656OooO0Oo rtmpDataSource;
    private final List<C4676Oooo00o> transferListeners = new ArrayList();
    @Nullable
    private C4656OooO0Oo udpDataSource;

    public OooOOO0(Context context2, C4656OooO0Oo oooO0Oo) {
        this.context = context2.getApplicationContext();
        oooO0Oo.getClass();
        this.baseDataSource = oooO0Oo;
    }

    public static void BsUTWEAMAI(C4656OooO0Oo oooO0Oo, C4676Oooo00o oooo00o) {
        if (oooO0Oo != null) {
            oooO0Oo.Wja3o2vx62(oooo00o);
        }
    }

    public final void DxDJysLV5r(C4656OooO0Oo oooO0Oo) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            oooO0Oo.Wja3o2vx62(this.transferListeners.get(i));
        }
    }

    public final void Wja3o2vx62(C4676Oooo00o oooo00o) {
        oooo00o.getClass();
        this.baseDataSource.Wja3o2vx62(oooo00o);
        this.transferListeners.add(oooo00o);
        BsUTWEAMAI(this.fileDataSource, oooo00o);
        BsUTWEAMAI(this.assetDataSource, oooo00o);
        BsUTWEAMAI(this.contentDataSource, oooo00o);
        BsUTWEAMAI(this.rtmpDataSource, oooo00o);
        BsUTWEAMAI(this.udpDataSource, oooo00o);
        BsUTWEAMAI(this.dataSchemeDataSource, oooo00o);
        BsUTWEAMAI(this.rawResourceDataSource, oooo00o);
    }

    public final void close() {
        C4656OooO0Oo oooO0Oo = this.dataSource;
        if (oooO0Oo != null) {
            try {
                oooO0Oo.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    public final long eyd3OXAZgV(C4658OooO0oO oooO0oO) {
        C3607eyd3OXAZgV.OooO0Oo(this.dataSource == null);
        String scheme = oooO0oO.HISPj7KHQ7.getScheme();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        Uri uri = oooO0oO.HISPj7KHQ7;
        String scheme2 = uri.getScheme();
        if (TextUtils.isEmpty(scheme2) || "file".equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.fileDataSource == null) {
                    SJowARcXwM sJowARcXwM = new SJowARcXwM(false);
                    this.fileDataSource = sJowARcXwM;
                    DxDJysLV5r(sJowARcXwM);
                }
                this.dataSource = this.fileDataSource;
            } else {
                if (this.assetDataSource == null) {
                    C4679eyd3OXAZgV eyd3oxazgv = new C4679eyd3OXAZgV(this.context);
                    this.assetDataSource = eyd3oxazgv;
                    DxDJysLV5r(eyd3oxazgv);
                }
                this.dataSource = this.assetDataSource;
            }
        } else if (SCHEME_ASSET.equals(scheme)) {
            if (this.assetDataSource == null) {
                C4679eyd3OXAZgV eyd3oxazgv2 = new C4679eyd3OXAZgV(this.context);
                this.assetDataSource = eyd3oxazgv2;
                DxDJysLV5r(eyd3oxazgv2);
            }
            this.dataSource = this.assetDataSource;
        } else if ("content".equals(scheme)) {
            if (this.contentDataSource == null) {
                OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(this.context);
                this.contentDataSource = oyIbF7L6XB;
                DxDJysLV5r(oyIbF7L6XB);
            }
            this.dataSource = this.contentDataSource;
        } else if (SCHEME_RTMP.equals(scheme)) {
            if (this.rtmpDataSource == null) {
                try {
                    C4656OooO0Oo oooO0Oo = (C4656OooO0Oo) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor((Class[]) null).newInstance((Object[]) null);
                    this.rtmpDataSource = oooO0Oo;
                    DxDJysLV5r(oooO0Oo);
                } catch (ClassNotFoundException unused) {
                    C4632OooOOOo.R7N8DF4OVS(TAG, "Attempting to play RTMP stream without depending on the RTMP extension");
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
                Oooo0 oooo0 = new Oooo0();
                this.udpDataSource = oooo0;
                DxDJysLV5r(oooo0);
            }
            this.dataSource = this.udpDataSource;
        } else if ("data".equals(scheme)) {
            if (this.dataSchemeDataSource == null) {
                SJowARcXwM sJowARcXwM2 = new SJowARcXwM(false);
                this.dataSchemeDataSource = sJowARcXwM2;
                DxDJysLV5r(sJowARcXwM2);
            }
            this.dataSource = this.dataSchemeDataSource;
        } else if ("rawresource".equals(scheme) || SCHEME_ANDROID_RESOURCE.equals(scheme)) {
            if (this.rawResourceDataSource == null) {
                C4673OooOooO oooOooO = new C4673OooOooO(this.context);
                this.rawResourceDataSource = oooOooO;
                DxDJysLV5r(oooOooO);
            }
            this.dataSource = this.rawResourceDataSource;
        } else {
            this.dataSource = this.baseDataSource;
        }
        return this.dataSource.eyd3OXAZgV(oooO0oO);
    }

    public final Map getResponseHeaders() {
        C4656OooO0Oo oooO0Oo = this.dataSource;
        return oooO0Oo == null ? Collections.emptyMap() : oooO0Oo.getResponseHeaders();
    }

    public final Uri getUri() {
        C4656OooO0Oo oooO0Oo = this.dataSource;
        if (oooO0Oo == null) {
            return null;
        }
        return oooO0Oo.getUri();
    }

    public final int read(byte[] bArr, int i, int i2) {
        C4656OooO0Oo oooO0Oo = this.dataSource;
        oooO0Oo.getClass();
        return oooO0Oo.read(bArr, i, i2);
    }
}
