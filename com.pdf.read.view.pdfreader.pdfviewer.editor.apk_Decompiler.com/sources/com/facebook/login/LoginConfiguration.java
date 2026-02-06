package com.facebook.login;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LoginConfiguration {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String OPENID = "openid";
    @NotNull
    private final String codeVerifier;
    @NotNull
    private final String nonce;
    @NotNull
    private final Set<String> permissions;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public LoginConfiguration(@Nullable Collection<String> collection) {
        this(collection, (String) null, 2, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public final String getCodeVerifier() {
        return this.codeVerifier;
    }

    @NotNull
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    public final Set<String> getPermissions() {
        return this.permissions;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LoginConfiguration(Collection collection, String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(collection, (i & 2) != 0 ? OooOOO0.cWbN6pumKk("randomUUID().toString()") : str);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LoginConfiguration(@Nullable Collection<String> collection, @NotNull String str) {
        this(collection, str, PKCEUtil.generateCodeVerifier());
        C8255OooO0o0.OooOOO0(str, "nonce");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LoginConfiguration(Collection collection, String str, String str2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : collection, (i & 2) != 0 ? OooOOO0.cWbN6pumKk("randomUUID().toString()") : str, str2);
    }

    public LoginConfiguration(@Nullable Collection<String> collection, @NotNull String str, @NotNull String str2) {
        HashSet hashSet;
        C8255OooO0o0.OooOOO0(str, "nonce");
        C8255OooO0o0.OooOOO0(str2, "codeVerifier");
        if (!NonceUtil.isValidNonce(str) || !PKCEUtil.isValidCodeVerifier(str2)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (collection == null) {
            hashSet = new HashSet();
        }
        hashSet.add("openid");
        Set<String> unmodifiableSet = Collections.unmodifiableSet(hashSet);
        C8255OooO0o0.OooOO0o(unmodifiableSet, "unmodifiableSet(permissions)");
        this.permissions = unmodifiableSet;
        this.nonce = str;
        this.codeVerifier = str2;
    }
}
