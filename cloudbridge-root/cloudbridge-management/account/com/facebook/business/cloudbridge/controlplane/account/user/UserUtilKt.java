/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.ext.auth.User
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.user;

import io.vertx.ext.auth.User;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a8\u0006\u0005"}, d2={"getUserAccountId", "", "user", "Lio/vertx/ext/auth/User;", "getUserName", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class UserUtilKt {
    @NotNull
    public static final String getUserName(@NotNull User user) {
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        String string = user.principal().getString("email");
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getString(...)");
        return string;
    }

    @NotNull
    public static final String getUserAccountId(@Nullable User user) {
        String string;
        User user2 = user;
        if ((user2 != null && (user2 = user2.principal()) != null ? user2.getString("sub") : (string = null)) == null) {
            string = "";
        }
        return string;
    }
}

