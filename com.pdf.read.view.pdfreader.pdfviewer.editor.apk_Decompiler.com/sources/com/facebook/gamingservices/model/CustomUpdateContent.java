package com.facebook.gamingservices.model;

import android.graphics.Bitmap;
import android.util.Base64;
import com.facebook.gamingservices.GamingContext;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.io.ByteArrayOutputStream;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class CustomUpdateContent {
    @NotNull
    private final String contextTokenId;
    @Nullable
    private final CustomUpdateLocalizedText cta;
    @Nullable
    private final String data;
    @Nullable
    private final String image;
    @Nullable
    private final CustomUpdateMedia media;
    @NotNull
    private final CustomUpdateLocalizedText text;

    public CustomUpdateContent(String str, CustomUpdateLocalizedText customUpdateLocalizedText, CustomUpdateLocalizedText customUpdateLocalizedText2, String str2, CustomUpdateMedia customUpdateMedia, String str3, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.contextTokenId = str;
        this.text = customUpdateLocalizedText;
        this.cta = customUpdateLocalizedText2;
        this.image = str2;
        this.media = customUpdateMedia;
        this.data = str3;
    }

    @NotNull
    public final String getContextTokenId() {
        return this.contextTokenId;
    }

    @Nullable
    public final CustomUpdateLocalizedText getCta() {
        return this.cta;
    }

    @Nullable
    public final String getData() {
        return this.data;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @Nullable
    public final CustomUpdateMedia getMedia() {
        return this.media;
    }

    @NotNull
    public final CustomUpdateLocalizedText getText() {
        return this.text;
    }

    @NotNull
    public final JSONObject toGraphRequestContent() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("context_token_id", this.contextTokenId);
        jSONObject.put("text", this.text.toJSONObject().toString());
        CustomUpdateLocalizedText customUpdateLocalizedText = this.cta;
        if (customUpdateLocalizedText != null) {
            jSONObject.put("cta", customUpdateLocalizedText.toJSONObject().toString());
        }
        String str = this.image;
        if (str != null) {
            jSONObject.put("image", str);
        }
        CustomUpdateMedia customUpdateMedia = this.media;
        if (customUpdateMedia != null) {
            jSONObject.put("media", customUpdateMedia.toJSONObject().toString());
        }
        String str2 = this.data;
        if (str2 != null) {
            jSONObject.put("data", str2);
        }
        return jSONObject;
    }

    public static final class Builder {
        @Nullable
        private final String contextTokenId;
        @Nullable
        private CustomUpdateLocalizedText cta;
        @Nullable
        private String data;
        @Nullable
        private final Bitmap image;
        @Nullable
        private final CustomUpdateMedia media;
        @NotNull
        private final CustomUpdateLocalizedText text;

        public Builder(String str, CustomUpdateLocalizedText customUpdateLocalizedText, Bitmap bitmap, CustomUpdateMedia customUpdateMedia) {
            this.contextTokenId = str;
            this.text = customUpdateLocalizedText;
            this.image = bitmap;
            this.media = customUpdateMedia;
        }

        @NotNull
        public final CustomUpdateContent build() {
            String str;
            CustomUpdateMedia customUpdateMedia = this.media;
            if (customUpdateMedia != null) {
                boolean z = false;
                boolean z2 = customUpdateMedia.getGif() != null;
                if (this.media.getVideo() != null) {
                    z = true;
                }
                if (!(z2 ^ z)) {
                    throw new IllegalArgumentException("Invalid CustomUpdateMedia, please set either gif or video");
                }
            }
            Bitmap bitmap = this.image;
            if (bitmap == null) {
                str = null;
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                str = "data:image/png;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
            String str2 = str;
            String str3 = this.contextTokenId;
            if (str3 != null) {
                return new CustomUpdateContent(str3, this.text, this.cta, str2, this.media, this.data, (C8263OyIbF7L6XB) null);
            }
            throw new IllegalArgumentException("parameter contextToken must not be null");
        }

        @Nullable
        public final CustomUpdateLocalizedText getCta() {
            return this.cta;
        }

        @Nullable
        public final String getData() {
            return this.data;
        }

        @NotNull
        public final Builder setCta(@NotNull CustomUpdateLocalizedText customUpdateLocalizedText) {
            C8255OooO0o0.OooOOO0(customUpdateLocalizedText, "cta");
            this.cta = customUpdateLocalizedText;
            return this;
        }

        @NotNull
        public final Builder setData(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "data");
            this.data = str;
            return this;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull GamingContext gamingContext, @NotNull CustomUpdateLocalizedText customUpdateLocalizedText, @NotNull Bitmap bitmap) {
            this(gamingContext.getContextID(), customUpdateLocalizedText, bitmap, (CustomUpdateMedia) null);
            C8255OooO0o0.OooOOO0(gamingContext, SDKConstants.PARAM_CONTEXT_TOKEN);
            C8255OooO0o0.OooOOO0(customUpdateLocalizedText, "text");
            C8255OooO0o0.OooOOO0(bitmap, "image");
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull GamingContext gamingContext, @NotNull CustomUpdateLocalizedText customUpdateLocalizedText, @NotNull CustomUpdateMedia customUpdateMedia) {
            this(gamingContext.getContextID(), customUpdateLocalizedText, (Bitmap) null, customUpdateMedia);
            C8255OooO0o0.OooOOO0(gamingContext, SDKConstants.PARAM_CONTEXT_TOKEN);
            C8255OooO0o0.OooOOO0(customUpdateLocalizedText, "text");
            C8255OooO0o0.OooOOO0(customUpdateMedia, "media");
        }
    }
}
