package com.google.firebase.inappmessaging.model;

import androidx.annotation.NonNull;
import java.util.Map;

public class ImageOnlyMessage extends InAppMessage {
    private Action action;
    @NonNull
    private ImageData imageData;

    public static class Builder {
        Action action;
        ImageData imageData;

        public ImageOnlyMessage build(CampaignMetadata campaignMetadata, Map<String, String> map) {
            ImageData imageData2 = this.imageData;
            if (imageData2 != null) {
                return new ImageOnlyMessage(campaignMetadata, imageData2, this.action, map);
            }
            throw new IllegalArgumentException("ImageOnly model must have image data");
        }

        public Builder setAction(Action action2) {
            this.action = action2;
            return this;
        }

        public Builder setImageData(ImageData imageData2) {
            this.imageData = imageData2;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageOnlyMessage)) {
            return false;
        }
        ImageOnlyMessage imageOnlyMessage = (ImageOnlyMessage) obj;
        if (hashCode() != imageOnlyMessage.hashCode()) {
            return false;
        }
        Action action2 = this.action;
        return (action2 != null || imageOnlyMessage.action == null) && (action2 == null || action2.equals(imageOnlyMessage.action)) && this.imageData.equals(imageOnlyMessage.imageData);
    }

    public Action getAction() {
        return this.action;
    }

    @NonNull
    public ImageData getImageData() {
        return this.imageData;
    }

    public int hashCode() {
        Action action2 = this.action;
        return this.imageData.hashCode() + (action2 != null ? action2.hashCode() : 0);
    }

    private ImageOnlyMessage(@NonNull CampaignMetadata campaignMetadata, @NonNull ImageData imageData2, Action action2, Map<String, String> map) {
        super(campaignMetadata, MessageType.IMAGE_ONLY, map);
        this.imageData = imageData2;
        this.action = action2;
    }
}
