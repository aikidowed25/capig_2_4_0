/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.controlplane.account;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountHttpParams;", "", "()V", "EMAIL", "", "FORGOT_PASSWORD", "OTP_PARAM", "PASSWORD_PARAM", "REDIRECT_URI_PARAM", "TOKEN", "USERNAME_PARAM", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class AccountHttpParams {
    @NotNull
    public static final AccountHttpParams INSTANCE = new AccountHttpParams();
    @NotNull
    public static final String USERNAME_PARAM = "username";
    @NotNull
    public static final String PASSWORD_PARAM = "password";
    @NotNull
    public static final String OTP_PARAM = "otp";
    @NotNull
    public static final String TOKEN = "token";
    @NotNull
    public static final String EMAIL = "email";
    @NotNull
    public static final String REDIRECT_URI_PARAM = "redirect_uri";
    @NotNull
    public static final String FORGOT_PASSWORD = "forgot_password";

    private AccountHttpParams() {
    }
}

