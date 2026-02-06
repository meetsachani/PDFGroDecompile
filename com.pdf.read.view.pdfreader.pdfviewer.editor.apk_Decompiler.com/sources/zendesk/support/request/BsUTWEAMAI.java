package zendesk.support.request;

import java.io.File;

public final class BsUTWEAMAI {
    /* access modifiers changed from: private */
    public int height;
    /* access modifiers changed from: private */
    public long id;
    /* access modifiers changed from: private */
    public File localFile;
    /* access modifiers changed from: private */
    public String localUri;
    /* access modifiers changed from: private */
    public String mimeType;
    /* access modifiers changed from: private */
    public String name;
    /* access modifiers changed from: private */
    public long size;
    /* access modifiers changed from: private */
    public String thumbnailUrl;
    /* access modifiers changed from: private */
    public String token;
    /* access modifiers changed from: private */
    public String url;
    /* access modifiers changed from: private */
    public int width;

    public BsUTWEAMAI(StateRequestAttachment stateRequestAttachment) {
        this.id = stateRequestAttachment.getId();
        this.localFile = stateRequestAttachment.getLocalFile();
        this.localUri = stateRequestAttachment.getLocalUri();
        this.url = stateRequestAttachment.getUrl();
        this.token = stateRequestAttachment.getToken();
        this.mimeType = stateRequestAttachment.getMimeType();
        this.name = stateRequestAttachment.getName();
        this.size = stateRequestAttachment.getSize();
        this.width = stateRequestAttachment.getWidth();
        this.height = stateRequestAttachment.getHeight();
        this.thumbnailUrl = stateRequestAttachment.getThumbnailUrl();
    }
}
