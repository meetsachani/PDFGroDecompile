package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

public abstract class f7 {
    private static final List f = Arrays.asList(new String[]{MimeTypes.VIDEO_MP4, MimeTypes.VIDEO_WEBM, MimeTypes.VIDEO_H263, "video/x-matroska"});
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    protected List f3309b = new ArrayList();
    private final JSONObject c;
    private final JSONObject d;
    private final long e = System.currentTimeMillis();

    public f7(JSONObject jSONObject, JSONObject jSONObject2, k kVar) {
        this.a = kVar;
        this.c = jSONObject;
        this.d = jSONObject2;
    }

    public List a() {
        return this.f3309b;
    }

    public JSONObject b() {
        return this.c;
    }

    public long c() {
        return this.e;
    }

    public int d() {
        return this.f3309b.size();
    }

    public JSONObject e() {
        return this.d;
    }

    public List f() {
        List<String> explode = CollectionUtils.explode(JsonUtils.getString(this.c, "vast_preferred_video_types", (String) null));
        return !explode.isEmpty() ? explode : f;
    }

    public int g() {
        return a7.a(JsonUtils.getInt(this.c, "video_completion_percent", -1));
    }
}
