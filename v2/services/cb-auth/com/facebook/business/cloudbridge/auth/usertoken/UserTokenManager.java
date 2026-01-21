/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.auth.usertoken;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/auth/usertoken/UserTokenManager;", "", "getUserToken", "", "accessList", "", "expiryInSecs", "", "validateUserToken", "", "tokenStr", "signals.cloudbridge.v2.services.cb-auth.jar-java17"})
public interface UserTokenManager {
    @NotNull
    public String getUserToken(@NotNull List<String> var1, int var2);

    public boolean validateUserToken(@NotNull String var1, @NotNull List<String> var2);
}

