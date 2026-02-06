package com.facebook.appevents.codeless.internal;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class PathComponent {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String PATH_CLASS_NAME_KEY = "class_name";
    @NotNull
    private static final String PATH_DESCRIPTION_KEY = "description";
    @NotNull
    private static final String PATH_HINT_KEY = "hint";
    @NotNull
    private static final String PATH_ID_KEY = "id";
    @NotNull
    private static final String PATH_INDEX_KEY = "index";
    @NotNull
    private static final String PATH_MATCH_BITMASK_KEY = "match_bitmask";
    @NotNull
    private static final String PATH_TAG_KEY = "tag";
    @NotNull
    private static final String PATH_TEXT_KEY = "text";
    @NotNull
    private final String className;
    @NotNull
    private final String description;
    @NotNull
    private final String hint;
    private final int id;
    private final int index;
    private final int matchBitmask;
    @NotNull
    private final String tag;
    @NotNull
    private final String text;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public enum MatchBitmaskType {
        ID(1),
        TEXT(2),
        TAG(4),
        DESCRIPTION(8),
        HINT(16);
        
        private final int value;

        private MatchBitmaskType(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }

    public PathComponent(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "component");
        String string = jSONObject.getString(PATH_CLASS_NAME_KEY);
        C8255OooO0o0.OooOO0o(string, "component.getString(PATH_CLASS_NAME_KEY)");
        this.className = string;
        this.index = jSONObject.optInt("index", -1);
        this.id = jSONObject.optInt("id");
        String optString = jSONObject.optString("text");
        C8255OooO0o0.OooOO0o(optString, "component.optString(PATH_TEXT_KEY)");
        this.text = optString;
        String optString2 = jSONObject.optString("tag");
        C8255OooO0o0.OooOO0o(optString2, "component.optString(PATH_TAG_KEY)");
        this.tag = optString2;
        String optString3 = jSONObject.optString("description");
        C8255OooO0o0.OooOO0o(optString3, "component.optString(PATH_DESCRIPTION_KEY)");
        this.description = optString3;
        String optString4 = jSONObject.optString("hint");
        C8255OooO0o0.OooOO0o(optString4, "component.optString(PATH_HINT_KEY)");
        this.hint = optString4;
        this.matchBitmask = jSONObject.optInt(PATH_MATCH_BITMASK_KEY);
    }

    @NotNull
    public final String getClassName() {
        return this.className;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getHint() {
        return this.hint;
    }

    public final int getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getMatchBitmask() {
        return this.matchBitmask;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }
}
