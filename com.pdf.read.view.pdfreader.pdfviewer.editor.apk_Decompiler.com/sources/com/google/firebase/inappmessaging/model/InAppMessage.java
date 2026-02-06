package com.google.firebase.inappmessaging.model;

import androidx.annotation.Nullable;
import java.util.Map;

public abstract class InAppMessage {
    @Deprecated
    Button actionButton;
    @Deprecated
    String backgroundHexColor;
    @Deprecated
    Text body;
    @Deprecated
    String campaignId;
    CampaignMetadata campaignMetadata;
    @Deprecated
    String campaignName;
    @Nullable
    private Map<String, String> data;
    @Deprecated
    ImageData imageData;
    @Deprecated
    String imageUrl;
    @Deprecated
    Boolean isTestMessage;
    MessageType messageType;
    @Deprecated
    Text title;

    @Deprecated
    public InAppMessage(Text text, Text text2, String str, ImageData imageData2, Button button, Action action, String str2, String str3, String str4, Boolean bool, MessageType messageType2, Map<String, String> map) {
        this.title = text;
        this.body = text2;
        this.imageUrl = str;
        this.imageData = imageData2;
        this.actionButton = button;
        this.backgroundHexColor = str2;
        this.campaignId = str3;
        this.campaignName = str4;
        this.isTestMessage = bool;
        this.messageType = messageType2;
        this.campaignMetadata = new CampaignMetadata(str3, str4, bool.booleanValue());
        this.data = map;
    }

    @Deprecated
    @Nullable
    public abstract Action getAction();

    @Deprecated
    @Nullable
    public Button getActionButton() {
        return getAction() != null ? getAction().getButton() : this.actionButton;
    }

    @Deprecated
    @Nullable
    public String getBackgroundHexColor() {
        return this.backgroundHexColor;
    }

    @Deprecated
    @Nullable
    public Text getBody() {
        return this.body;
    }

    @Deprecated
    @Nullable
    public String getCampaignId() {
        return this.campaignMetadata.getCampaignId();
    }

    @Nullable
    public CampaignMetadata getCampaignMetadata() {
        return this.campaignMetadata;
    }

    @Deprecated
    @Nullable
    public String getCampaignName() {
        return this.campaignMetadata.getCampaignName();
    }

    @Nullable
    public Map<String, String> getData() {
        return this.data;
    }

    @Deprecated
    @Nullable
    public ImageData getImageData() {
        return this.imageData;
    }

    @Deprecated
    @Nullable
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Deprecated
    @Nullable
    public Boolean getIsTestMessage() {
        return Boolean.valueOf(this.campaignMetadata.getIsTestMessage());
    }

    @Nullable
    public MessageType getMessageType() {
        return this.messageType;
    }

    @Deprecated
    @Nullable
    public Text getTitle() {
        return this.title;
    }

    public InAppMessage(CampaignMetadata campaignMetadata2, MessageType messageType2, Map<String, String> map) {
        this.campaignMetadata = campaignMetadata2;
        this.messageType = messageType2;
        this.data = map;
    }
}
