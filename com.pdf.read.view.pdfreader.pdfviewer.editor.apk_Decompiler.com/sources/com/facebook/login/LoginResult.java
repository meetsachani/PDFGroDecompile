package com.facebook.login;

import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LoginResult {
    @NotNull
    private final AccessToken accessToken;
    @Nullable
    private final AuthenticationToken authenticationToken;
    @NotNull
    private final Set<String> recentlyDeniedPermissions;
    @NotNull
    private final Set<String> recentlyGrantedPermissions;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LoginResult(@NotNull AccessToken accessToken2, @NotNull Set<String> set, @NotNull Set<String> set2) {
        this(accessToken2, (AuthenticationToken) null, set, set2, 2, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(accessToken2, SDKConstants.PARAM_ACCESS_TOKEN);
        C8255OooO0o0.OooOOO0(set, "recentlyGrantedPermissions");
        C8255OooO0o0.OooOOO0(set2, "recentlyDeniedPermissions");
    }

    public static /* synthetic */ LoginResult copy$default(LoginResult loginResult, AccessToken accessToken2, AuthenticationToken authenticationToken2, Set<String> set, Set<String> set2, int i, Object obj) {
        if ((i & 1) != 0) {
            accessToken2 = loginResult.accessToken;
        }
        if ((i & 2) != 0) {
            authenticationToken2 = loginResult.authenticationToken;
        }
        if ((i & 4) != 0) {
            set = loginResult.recentlyGrantedPermissions;
        }
        if ((i & 8) != 0) {
            set2 = loginResult.recentlyDeniedPermissions;
        }
        return loginResult.copy(accessToken2, authenticationToken2, set, set2);
    }

    @NotNull
    public final AccessToken component1() {
        return this.accessToken;
    }

    @Nullable
    public final AuthenticationToken component2() {
        return this.authenticationToken;
    }

    @NotNull
    public final Set<String> component3() {
        return this.recentlyGrantedPermissions;
    }

    @NotNull
    public final Set<String> component4() {
        return this.recentlyDeniedPermissions;
    }

    @NotNull
    public final LoginResult copy(@NotNull AccessToken accessToken2, @Nullable AuthenticationToken authenticationToken2, @NotNull Set<String> set, @NotNull Set<String> set2) {
        C8255OooO0o0.OooOOO0(accessToken2, SDKConstants.PARAM_ACCESS_TOKEN);
        C8255OooO0o0.OooOOO0(set, "recentlyGrantedPermissions");
        C8255OooO0o0.OooOOO0(set2, "recentlyDeniedPermissions");
        return new LoginResult(accessToken2, authenticationToken2, set, set2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginResult)) {
            return false;
        }
        LoginResult loginResult = (LoginResult) obj;
        return C8255OooO0o0.OooO0o(this.accessToken, loginResult.accessToken) && C8255OooO0o0.OooO0o(this.authenticationToken, loginResult.authenticationToken) && C8255OooO0o0.OooO0o(this.recentlyGrantedPermissions, loginResult.recentlyGrantedPermissions) && C8255OooO0o0.OooO0o(this.recentlyDeniedPermissions, loginResult.recentlyDeniedPermissions);
    }

    @NotNull
    public final AccessToken getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final AuthenticationToken getAuthenticationToken() {
        return this.authenticationToken;
    }

    @NotNull
    public final Set<String> getRecentlyDeniedPermissions() {
        return this.recentlyDeniedPermissions;
    }

    @NotNull
    public final Set<String> getRecentlyGrantedPermissions() {
        return this.recentlyGrantedPermissions;
    }

    public int hashCode() {
        int hashCode = this.accessToken.hashCode() * 31;
        AuthenticationToken authenticationToken2 = this.authenticationToken;
        int hashCode2 = authenticationToken2 == null ? 0 : authenticationToken2.hashCode();
        return this.recentlyDeniedPermissions.hashCode() + ((this.recentlyGrantedPermissions.hashCode() + ((hashCode + hashCode2) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "LoginResult(accessToken=" + this.accessToken + ", authenticationToken=" + this.authenticationToken + ", recentlyGrantedPermissions=" + this.recentlyGrantedPermissions + ", recentlyDeniedPermissions=" + this.recentlyDeniedPermissions + ')';
    }

    public LoginResult(@NotNull AccessToken accessToken2, @Nullable AuthenticationToken authenticationToken2, @NotNull Set<String> set, @NotNull Set<String> set2) {
        C8255OooO0o0.OooOOO0(accessToken2, SDKConstants.PARAM_ACCESS_TOKEN);
        C8255OooO0o0.OooOOO0(set, "recentlyGrantedPermissions");
        C8255OooO0o0.OooOOO0(set2, "recentlyDeniedPermissions");
        this.accessToken = accessToken2;
        this.authenticationToken = authenticationToken2;
        this.recentlyGrantedPermissions = set;
        this.recentlyDeniedPermissions = set2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LoginResult(AccessToken accessToken2, AuthenticationToken authenticationToken2, Set set, Set set2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(accessToken2, (i & 2) != 0 ? null : authenticationToken2, set, set2);
    }
}
