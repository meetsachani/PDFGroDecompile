package com.google.firebase.inappmessaging.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.inappmessaging.MessagesProto;

public class Text {
    @NonNull
    private final String hexColor;
    @Nullable
    private final String text;

    public static class Builder {
        @Nullable
        private String hexColor;
        @Nullable
        private String text;

        public Text build() {
            if (!TextUtils.isEmpty(this.hexColor)) {
                return new Text(this.text, this.hexColor);
            }
            throw new IllegalArgumentException("Text model must have a color");
        }

        public Builder setHexColor(@Nullable String str) {
            this.hexColor = str;
            return this;
        }

        public Builder setText(@Nullable String str) {
            this.text = str;
            return this;
        }

        public Builder setText(MessagesProto.Text text2) {
            setText(text2.getText());
            setHexColor(text2.getHexColor());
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
        if (!(obj instanceof Text)) {
            return false;
        }
        Text text2 = (Text) obj;
        if (hashCode() != text2.hashCode()) {
            return false;
        }
        String str = this.text;
        return (str != null || text2.text == null) && (str == null || str.equals(text2.text)) && this.hexColor.equals(text2.hexColor);
    }

    @NonNull
    public String getHexColor() {
        return this.hexColor;
    }

    @Nullable
    public String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        if (str == null) {
            return this.hexColor.hashCode();
        }
        return this.hexColor.hashCode() + str.hashCode();
    }

    private Text(@Nullable String str, @NonNull String str2) {
        this.text = str;
        this.hexColor = str2;
    }
}
