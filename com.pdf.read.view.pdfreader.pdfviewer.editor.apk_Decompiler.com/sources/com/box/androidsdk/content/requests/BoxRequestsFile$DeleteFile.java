package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.models.BoxVoid;

public class BoxRequestsFile$DeleteFile extends BoxRequestItemDelete<BoxRequestsFile$DeleteFile> {
    private static final long serialVersionUID = 8123965031279971593L;

    public BoxRequestsFile$DeleteFile(String str, String str2, BoxSession boxSession) {
        super(str, str2, boxSession);
    }

    public void a(BoxResponse<BoxVoid> boxResponse) throws BoxException {
        super.a(boxResponse);
        super.b(boxResponse);
    }
}
