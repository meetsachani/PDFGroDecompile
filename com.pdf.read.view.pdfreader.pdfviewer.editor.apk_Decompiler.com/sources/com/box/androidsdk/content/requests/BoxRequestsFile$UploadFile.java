package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.models.BoxFile;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import oOOO0O0O.o0O000o0.R7N8DF4OVS;

public class BoxRequestsFile$UploadFile extends BoxRequestUpload<BoxFile, BoxRequestsFile$UploadFile> {
    private static final long serialVersionUID = 8123965031279971502L;
    String mDestinationFolderId;

    public BoxRequestsFile$UploadFile(File file, String str, String str2, BoxSession boxSession) {
        super(BoxFile.class, (InputStream) null, str2, boxSession);
        this.mRequestUrlString = str2;
        this.mRequestMethod = BoxRequest.Methods.POST;
        this.mDestinationFolderId = str;
        this.mFileName = file.getName();
        this.mFile = file;
        this.mUploadSize = file.length();
        this.mModifiedDate = new Date(file.lastModified());
    }

    public BoxRequestsFile$UploadFile a(String str) {
        this.mFileName = str;
        return this;
    }

    public R7N8DF4OVS m() throws IOException, BoxException {
        R7N8DF4OVS m = super.m();
        m.cWbN6pumKk(this.mDestinationFolderId);
        return m;
    }
}
