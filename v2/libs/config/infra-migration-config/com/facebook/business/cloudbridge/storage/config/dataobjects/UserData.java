/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Config is tested in root folder, can be ignored")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserData;", "", "user", "Lcom/facebook/business/cloudbridge/datamodel/user/User;", "userAuth", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;", "credentialData", "", "secretData", "(Lcom/facebook/business/cloudbridge/datamodel/user/User;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;Ljava/lang/String;Ljava/lang/String;)V", "getCredentialData", "()Ljava/lang/String;", "getSecretData", "getUser", "()Lcom/facebook/business/cloudbridge/datamodel/user/User;", "getUserAuth", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class UserData {
    @NotNull
    private final User user;
    @Nullable
    private final UserAuth userAuth;
    @Nullable
    private final String credentialData;
    @Nullable
    private final String secretData;

    public UserData(@JsonProperty(value="USER") @NotNull User user, @JsonProperty(value="USER_AUTH") @Nullable UserAuth userAuth, @JsonProperty(value="CREDENTIAL_DATA") @Nullable String credentialData, @JsonProperty(value="SECRET_DATA") @Nullable String secretData) {
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        this.user = user;
        this.userAuth = userAuth;
        this.credentialData = credentialData;
        this.secretData = secretData;
    }

    public /* synthetic */ UserData(User user, UserAuth userAuth, String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            userAuth = null;
        }
        if ((n & 4) != 0) {
            string = null;
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        this(user, userAuth, string, string2);
    }

    @NotNull
    public final User getUser() {
        return this.user;
    }

    @Nullable
    public final UserAuth getUserAuth() {
        return this.userAuth;
    }

    @Nullable
    public final String getCredentialData() {
        return this.credentialData;
    }

    @Nullable
    public final String getSecretData() {
        return this.secretData;
    }

    @NotNull
    public final User component1() {
        return this.user;
    }

    @Nullable
    public final UserAuth component2() {
        return this.userAuth;
    }

    @Nullable
    public final String component3() {
        return this.credentialData;
    }

    @Nullable
    public final String component4() {
        return this.secretData;
    }

    @NotNull
    public final UserData copy(@JsonProperty(value="USER") @NotNull User user, @JsonProperty(value="USER_AUTH") @Nullable UserAuth userAuth, @JsonProperty(value="CREDENTIAL_DATA") @Nullable String credentialData, @JsonProperty(value="SECRET_DATA") @Nullable String secretData) {
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        return new UserData(user, userAuth, credentialData, secretData);
    }

    public static /* synthetic */ UserData copy$default(UserData userData, User user, UserAuth userAuth, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            user = userData.user;
        }
        if ((n & 2) != 0) {
            userAuth = userData.userAuth;
        }
        if ((n & 4) != 0) {
            string = userData.credentialData;
        }
        if ((n & 8) != 0) {
            string2 = userData.secretData;
        }
        return userData.copy(user, userAuth, string, string2);
    }

    @NotNull
    public String toString() {
        return "UserData(user=" + this.user + ", userAuth=" + this.userAuth + ", credentialData=" + this.credentialData + ", secretData=" + this.secretData + ")";
    }

    public int hashCode() {
        int result = this.user.hashCode();
        result = result * 31 + (this.userAuth == null ? 0 : this.userAuth.hashCode());
        result = result * 31 + (this.credentialData == null ? 0 : this.credentialData.hashCode());
        result = result * 31 + (this.secretData == null ? 0 : this.secretData.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserData)) {
            return false;
        }
        UserData userData = (UserData)other;
        if (!Intrinsics.areEqual((Object)this.user, (Object)userData.user)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userAuth, (Object)userData.userAuth)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.credentialData, (Object)userData.credentialData)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.secretData, (Object)userData.secretData);
    }
}

