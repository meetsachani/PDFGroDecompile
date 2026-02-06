package com.google.firebase.inappmessaging.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Map;

public class ModalMessage extends InAppMessage {
    private final Action action;
    @NonNull
    private final String backgroundHexColor;
    private final Text body;
    private final ImageData imageData;
    @NonNull
    private final Text title;

    public static class Builder {
        Action action;
        String backgroundHexColor;
        Text body;
        ImageData imageData;
        Text title;

        public ModalMessage build(CampaignMetadata campaignMetadata, Map<String, String> map) {
            if (this.title != null) {
                Action action2 = this.action;
                if (action2 != null && action2.getButton() == null) {
                    throw new IllegalArgumentException("Modal model action must be null or have a button");
                } else if (!TextUtils.isEmpty(this.backgroundHexColor)) {
                    return new ModalMessage(campaignMetadata, this.title, this.body, this.imageData, this.action, this.backgroundHexColor, map);
                } else {
                    throw new IllegalArgumentException("Modal model must have a background color");
                }
            } else {
                throw new IllegalArgumentException("Modal model must have a title");
            }
        }

        public Builder setAction(Action action2) {
            this.action = action2;
            return this;
        }

        public Builder setBackgroundHexColor(String str) {
            this.backgroundHexColor = str;
            return this;
        }

        public Builder setBody(Text text) {
            this.body = text;
            return this;
        }

        public Builder setImageData(ImageData imageData2) {
            this.imageData = imageData2;
            return this;
        }

        public Builder setTitle(Text text) {
            this.title = text;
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
        if (!(obj instanceof ModalMessage)) {
            return false;
        }
        ModalMessage modalMessage = (ModalMessage) obj;
        if (hashCode() != modalMessage.hashCode()) {
            return false;
        }
        Text text = this.body;
        if ((text == null && modalMessage.body != null) || (text != null && !text.equals(modalMessage.body))) {
            return false;
        }
        Action action2 = this.action;
        if ((action2 == null && modalMessage.action != null) || (action2 != null && !action2.equals(modalMessage.action))) {
            return false;
        }
        ImageData imageData2 = this.imageData;
        return (imageData2 != null || modalMessage.imageData == null) && (imageData2 == null || imageData2.equals(modalMessage.imageData)) && this.title.equals(modalMessage.title) && this.backgroundHexColor.equals(modalMessage.backgroundHexColor);
    }

    public Action getAction() {
        return this.action;
    }

    @NonNull
    public String getBackgroundHexColor() {
        return this.backgroundHexColor;
    }

    public Text getBody() {
        return this.body;
    }

    public ImageData getImageData() {
        return this.imageData;
    }

    @NonNull
    public Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        Text text = this.body;
        int i = 0;
        int hashCode = text != null ? text.hashCode() : 0;
        Action action2 = this.action;
        int hashCode2 = action2 != null ? action2.hashCode() : 0;
        ImageData imageData2 = this.imageData;
        if (imageData2 != null) {
            i = imageData2.hashCode();
        }
        return this.backgroundHexColor.hashCode() + this.title.hashCode() + hashCode + hashCode2 + i;
    }

    private ModalMessage(@NonNull CampaignMetadata campaignMetadata, @NonNull Text text, Text text2, ImageData imageData2, Action action2, @NonNull String str, Map<String, String> map) {
        super(campaignMetadata, MessageType.MODAL, map);
        this.title = text;
        this.body = text2;
        this.imageData = imageData2;
        this.action = action2;
        this.backgroundHexColor = str;
    }
}
