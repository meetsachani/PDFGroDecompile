package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.models.BoxJsonObject;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Date;
import oOOO0O0O.o0O000Oo.eyd3OXAZgV;
import oOOO0O0O.o0O000o0.BsUTWEAMAI;
import oOOO0O0O.o0O000o0.DxDJysLV5r;
import oOOO0O0O.o0O000o0.R7N8DF4OVS;
import oOOO0O0O.o0O000o0.Wja3o2vx62;
import oOOO0O0O.o0OoOoOo.C4749Wja3o2vx62;

public abstract class BoxRequestUpload<E extends BoxJsonObject, R extends BoxRequest<E, R>> extends BoxRequestItem<E, R> {
    Date mCreatedDate;
    File mFile;
    String mFileName = "";
    Date mModifiedDate;
    String mSha1;
    InputStream mStream;
    long mUploadSize;

    public BoxRequestUpload(Class<E> cls, InputStream inputStream, String str, BoxSession boxSession) {
        super(cls, (String) null, str, boxSession);
        this.mRequestMethod = BoxRequest.Methods.POST;
        this.mStream = inputStream;
        a((Wja3o2vx62) new eyd3OXAZgV(this, 1));
    }

    public R a(long j) {
        this.mUploadSize = j;
        return this;
    }

    public DxDJysLV5r g() throws IOException, BoxException {
        return m();
    }

    public R7N8DF4OVS m() throws IOException, BoxException {
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(h(), this.mRequestMethod);
        a((DxDJysLV5r) r7n8df4ovs);
        r7n8df4ovs.Wja3o2vx62(a(), this.mFileName, this.mUploadSize);
        Date date = this.mCreatedDate;
        if (date != null) {
            r7n8df4ovs.DxDJysLV5r("content_created_at", date);
        }
        Date date2 = this.mModifiedDate;
        if (date2 != null) {
            r7n8df4ovs.DxDJysLV5r("content_modified_at", date2);
        }
        return r7n8df4ovs;
    }

    public R a(Date date) {
        this.mModifiedDate = date;
        return this;
    }

    public R a(C4749Wja3o2vx62 wja3o2vx62) {
        this.a = wja3o2vx62;
        return this;
    }

    public InputStream a() throws FileNotFoundException {
        InputStream inputStream = this.mStream;
        return inputStream != null ? inputStream : new FileInputStream(this.mFile);
    }

    public BsUTWEAMAI a(DxDJysLV5r dxDJysLV5r, HttpURLConnection httpURLConnection) throws IOException, BoxException {
        if (dxDJysLV5r instanceof R7N8DF4OVS) {
            ((R7N8DF4OVS) dxDJysLV5r).BsUTWEAMAI(httpURLConnection, this.a);
        }
        return super.a(dxDJysLV5r, httpURLConnection);
    }

    public void a(DxDJysLV5r dxDJysLV5r) {
        super.a(dxDJysLV5r);
        String str = this.mSha1;
        if (str != null) {
            dxDJysLV5r.HISPj7KHQ7.addRequestProperty("Content-MD5", str);
        }
    }
}
