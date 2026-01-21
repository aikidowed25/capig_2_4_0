/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.datamodel.user;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/user/UserCreationResult;", "", "userId", "", "userAlreadyExist", "", "(Ljava/lang/String;Z)V", "getUserAlreadyExist", "()Z", "getUserId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
public final class UserCreationResult {
    @NotNull
    private final String userId;
    private final boolean userAlreadyExist;

    public UserCreationResult(@NotNull String userId, boolean userAlreadyExist) {
        Intrinsics.checkNotNullParameter((Object)userId, (String)"userId");
        this.userId = userId;
        this.userAlreadyExist = userAlreadyExist;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public final boolean getUserAlreadyExist() {
        return this.userAlreadyExist;
    }

    @NotNull
    public final String component1() {
        return this.userId;
    }

    public final boolean component2() {
        return this.userAlreadyExist;
    }

    @NotNull
    public final UserCreationResult copy(@NotNull String userId, boolean userAlreadyExist) {
        Intrinsics.checkNotNullParameter((Object)userId, (String)"userId");
        return new UserCreationResult(userId, userAlreadyExist);
    }

    public static /* synthetic */ UserCreationResult copy$default(UserCreationResult userCreationResult, String string, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = userCreationResult.userId;
        }
        if ((n & 2) != 0) {
            bl = userCreationResult.userAlreadyExist;
        }
        return userCreationResult.copy(string, bl);
    }

    @NotNull
    public String toString() {
        return "UserCreationResult(userId=" + this.userId + ", userAlreadyExist=" + this.userAlreadyExist + ")";
    }

    public int hashCode() {
        int result = this.userId.hashCode();
        result = result * 31 + Boolean.hashCode(this.userAlreadyExist);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserCreationResult)) {
            return false;
        }
        UserCreationResult userCreationResult = (UserCreationResult)other;
        if (!Intrinsics.areEqual((Object)this.userId, (Object)userCreationResult.userId)) {
            return false;
        }
        return this.userAlreadyExist == userCreationResult.userAlreadyExist;
    }
}

