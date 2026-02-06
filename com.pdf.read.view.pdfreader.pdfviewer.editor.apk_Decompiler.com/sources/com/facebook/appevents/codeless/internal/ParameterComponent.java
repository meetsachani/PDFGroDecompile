package com.facebook.appevents.codeless.internal;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

public final class ParameterComponent {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String PARAMETER_NAME_KEY = "name";
    @NotNull
    private static final String PARAMETER_PATH_KEY = "path";
    @NotNull
    private static final String PARAMETER_VALUE_KEY = "value";
    @NotNull
    private final String name;
    @NotNull
    private final List<PathComponent> path;
    @NotNull
    private final String pathType;
    @NotNull
    private final String value;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public ParameterComponent(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "component");
        String string = jSONObject.getString("name");
        C8255OooO0o0.OooOO0o(string, "component.getString(PARAMETER_NAME_KEY)");
        this.name = string;
        String optString = jSONObject.optString("value");
        C8255OooO0o0.OooOO0o(optString, "component.optString(PARAMETER_VALUE_KEY)");
        this.value = optString;
        String optString2 = jSONObject.optString(Constants.EVENT_MAPPING_PATH_TYPE_KEY, Constants.PATH_TYPE_ABSOLUTE);
        C8255OooO0o0.OooOO0o(optString2, "component.optString(Cons…tants.PATH_TYPE_ABSOLUTE)");
        this.pathType = optString2;
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("path");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                C8255OooO0o0.OooOO0o(jSONObject2, "jsonPathArray.getJSONObject(i)");
                arrayList.add(new PathComponent(jSONObject2));
            }
        }
        this.path = arrayList;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<PathComponent> getPath() {
        return this.path;
    }

    @NotNull
    public final String getPathType() {
        return this.pathType;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
