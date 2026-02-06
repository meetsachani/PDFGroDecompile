package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public enum a implements HISPj7KHQ7 {
    UNKNOWN_ERROR,
    WEBVIEW_DATA_WITH_DEFAULT_BASE_URL_ERROR,
    WEBVIEW_RECEIVED_ERROR,
    WEBVIEW_REQUIRED_CONTENT_HTTP_ERROR,
    WEBVIEW_RENDER_PROCESS_GONE_ERROR,
    WEBVIEW_TIMEOUT_ERROR,
    WEBVIEW_NOT_AVAILABLE_ERROR;

    @NotNull
    public String a() {
        return name();
    }
}
