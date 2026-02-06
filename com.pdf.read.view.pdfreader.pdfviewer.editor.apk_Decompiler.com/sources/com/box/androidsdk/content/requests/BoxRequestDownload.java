package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.models.BoxObject;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
import com.mbridge.msdk.foundation.download.Command;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.Locale;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O000o.C3585OooO0oO;
import oOOO0O0O.o0O000o0.BsUTWEAMAI;
import oOOO0O0O.o0O000o0.DxDJysLV5r;
import oOOO0O0O.o0O000o0.Wja3o2vx62;
import oOOO0O0O.o0OoOoOo.C4748HISPj7KHQ7;
import oOOO0O0O.o0OoOoOo.C4749Wja3o2vx62;

public abstract class BoxRequestDownload<E extends BoxObject, R extends BoxRequest<E, R>> extends BoxRequest<E, R> {
    protected C4748HISPj7KHQ7 mDownloadStartListener;
    protected OutputStream mFileOutputStream;
    protected String mId;
    protected long mRangeEnd = -1;
    protected long mRangeStart = -1;
    protected File mTarget;

    @Deprecated
    public BoxRequestDownload(Class<E> cls, File file, String str, BoxSession boxSession) {
        super(cls, str, boxSession);
        this.mRequestMethod = BoxRequest.Methods.GET;
        this.mRequestUrlString = str;
        this.mTarget = file;
        a((Wja3o2vx62) new HISPj7KHQ7(this));
        this.mRequiresSocket = true;
        this.mQueryMap.put("log_content_access", Boolean.toString(true));
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.f3975b = new HISPj7KHQ7(this);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
    }

    public R a(C4749Wja3o2vx62 wja3o2vx62) {
        this.a = wja3o2vx62;
        return this;
    }

    public OutputStream m() {
        return this.mFileOutputStream;
    }

    public BoxRequestDownload(String str, Class<E> cls, File file, String str2, BoxSession boxSession) {
        super(cls, str2, boxSession);
        this.mId = str;
        this.mRequestMethod = BoxRequest.Methods.GET;
        this.mRequestUrlString = str2;
        this.mTarget = file;
        a((Wja3o2vx62) new HISPj7KHQ7(this));
        this.mRequiresSocket = true;
        this.mQueryMap.put("log_content_access", Boolean.toString(true));
    }

    public File a() {
        return this.mTarget;
    }

    public void a(DxDJysLV5r dxDJysLV5r) {
        super.a(dxDJysLV5r);
        long j = this.mRangeStart;
        if (j != -1 && this.mRangeEnd != -1) {
            dxDJysLV5r.HISPj7KHQ7.addRequestProperty(Command.HTTP_HEADER_RANGE, OooOOO0.OooO0O0("bytes=", Long.toString(j), "-", Long.toString(this.mRangeEnd)));
        }
    }

    public void a(BsUTWEAMAI bsUTWEAMAI) throws BoxException {
        k();
        Locale locale = Locale.ENGLISH;
        int i = bsUTWEAMAI.Wja3o2vx62;
        C3585OooO0oO.HISPj7KHQ7();
    }
}
