package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxFile;
import com.box.androidsdk.content.models.BoxSession;
import java.io.InputStream;

public class BoxRequestsFile$UploadNewVersion extends BoxRequestUpload<BoxFile, BoxRequestsFile$UploadNewVersion> {
    public BoxRequestsFile$UploadNewVersion(InputStream inputStream, String str, BoxSession boxSession) {
        super(BoxFile.class, inputStream, str, boxSession);
    }
}
