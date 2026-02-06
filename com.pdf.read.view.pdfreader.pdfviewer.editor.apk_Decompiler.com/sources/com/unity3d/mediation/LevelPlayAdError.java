package com.unity3d.mediation;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.controller.f;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LevelPlayAdError {
    @NotNull
    public static final a Companion = new a((C8263OyIbF7L6XB) null);
    public static final int ERROR_CODE_INVALID_AD_UNIT_ID = 626;
    public static final int ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK = 625;
    public static final int ERROR_CODE_LOAD_FAILED_ALREADY_CALLED = 627;
    public static final int ERROR_CODE_LOAD_WHILE_SHOW = 629;
    public static final int ERROR_CODE_NO_AD_UNIT_ID_SPECIFIED = 624;
    public static final int ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK = 628;
    public static final int ERROR_CODE_SHOW_WHILE_LOAD = 631;
    public static final int ERROR_CODE_SHOW_WHILE_SHOW = 630;
    @Nullable
    private final IronSourceError a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f6898b;
    @Nullable
    private final String c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public LevelPlayAdError(@Nullable IronSourceError ironSourceError, @NotNull String str, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, f.b.c);
        this.a = ironSourceError;
        this.f6898b = str;
        this.c = str2;
    }

    @NotNull
    public final String getAdId() {
        return this.f6898b;
    }

    @Nullable
    public final String getAdUnitId() {
        return this.c;
    }

    public final int getErrorCode() {
        IronSourceError ironSourceError = this.a;
        if (ironSourceError != null) {
            return ironSourceError.getErrorCode();
        }
        return 0;
    }

    @NotNull
    public final String getErrorMessage() {
        IronSourceError ironSourceError = this.a;
        String errorMessage = ironSourceError != null ? ironSourceError.getErrorMessage() : null;
        return errorMessage == null ? "" : errorMessage;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("adUnitId: ");
        sb.append(this.c);
        sb.append(' ');
        IronSourceError ironSourceError = this.a;
        sb.append(ironSourceError != null ? ironSourceError.toString() : null);
        return sb.toString();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LevelPlayAdError(IronSourceError ironSourceError, String str, String str2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(ironSourceError, str, (i & 4) != 0 ? null : str2);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LevelPlayAdError(@NotNull String str, @NotNull String str2, int i, @NotNull String str3) {
        this(new IronSourceError(i, str3), str, str2);
        C8255OooO0o0.OooOOO0(str, f.b.c);
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "errorMessage");
    }
}
