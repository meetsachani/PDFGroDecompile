package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxFile;
import com.box.androidsdk.content.models.BoxSession;

public class BoxRequestsFile$UpdateFile extends BoxRequestItemUpdate<BoxFile, BoxRequestsFile$UpdateFile> {
    private static final long serialVersionUID = 8123965031279971521L;

    public BoxRequestsFile$UpdateFile(String str, String str2, BoxSession boxSession) {
        super(BoxFile.class, str, str2, boxSession);
    }
}
