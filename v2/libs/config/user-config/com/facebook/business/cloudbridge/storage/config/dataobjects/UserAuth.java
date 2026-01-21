/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserSpecificConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.UserSpecificConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\u0003\u0012\b\b\u0003\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0006H\u00c6\u0003JE\u0010!\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u00d6\u0003J\b\u0010&\u001a\u00020\u0003H\u0016J\t\u0010'\u001a\u00020\u0006H\u00d6\u0001J\t\u0010(\u001a\u00020\u0003H\u00d6\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012\u00a8\u0006)"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserSpecificConfigObject;", "id", "", "email", "status", "", "hashedPassword", "salt", "hashIterations", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "getEmail", "()Ljava/lang/String;", "setEmail", "(Ljava/lang/String;)V", "getHashIterations", "()I", "setHashIterations", "(I)V", "getHashedPassword", "setHashedPassword", "getId", "setId", "getSalt", "setSalt", "getStatus", "setStatus", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "getKey", "hashCode", "toString", "signals.cloudbridge.v2.libs.config.user-config.jar-java17"})
public final class UserAuth
extends UserSpecificConfigObject {
    @NotNull
    private String id;
    @NotNull
    private String email;
    private int status;
    @NotNull
    private String hashedPassword;
    @NotNull
    private String salt;
    private int hashIterations;

    public UserAuth(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="EMAIL") @NotNull String email, @JsonProperty(value="STATUS") int status, @JsonProperty(value="HASHED_PASSWORD") @NotNull String hashedPassword, @JsonProperty(value="SALT") @NotNull String salt, @JsonProperty(value="HASH_ITERATIONS") int hashIterations) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)hashedPassword, (String)"hashedPassword");
        Intrinsics.checkNotNullParameter((Object)salt, (String)"salt");
        this.id = id;
        this.email = email;
        this.status = status;
        this.hashedPassword = hashedPassword;
        this.salt = salt;
        this.hashIterations = hashIterations;
    }

    public /* synthetic */ UserAuth(String string, String string2, int n, String string3, String string4, int n2, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n3 & 1) != 0) {
            string = "";
        }
        if ((n3 & 2) != 0) {
            string2 = "";
        }
        if ((n3 & 4) != 0) {
            n = 0;
        }
        if ((n3 & 8) != 0) {
            string3 = "";
        }
        if ((n3 & 0x10) != 0) {
            string4 = "";
        }
        if ((n3 & 0x20) != 0) {
            n2 = 100000;
        }
        this(string, string2, n, string3, string4, n2);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final void setId(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.id = string;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    public final void setEmail(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.email = string;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int n) {
        this.status = n;
    }

    @NotNull
    public final String getHashedPassword() {
        return this.hashedPassword;
    }

    public final void setHashedPassword(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.hashedPassword = string;
    }

    @NotNull
    public final String getSalt() {
        return this.salt;
    }

    public final void setSalt(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.salt = string;
    }

    public final int getHashIterations() {
        return this.hashIterations;
    }

    public final void setHashIterations(int n) {
        this.hashIterations = n;
    }

    @NotNull
    public String getKey() {
        return "USER_AUTH";
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.email;
    }

    public final int component3() {
        return this.status;
    }

    @NotNull
    public final String component4() {
        return this.hashedPassword;
    }

    @NotNull
    public final String component5() {
        return this.salt;
    }

    public final int component6() {
        return this.hashIterations;
    }

    @NotNull
    public final UserAuth copy(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="EMAIL") @NotNull String email, @JsonProperty(value="STATUS") int status, @JsonProperty(value="HASHED_PASSWORD") @NotNull String hashedPassword, @JsonProperty(value="SALT") @NotNull String salt, @JsonProperty(value="HASH_ITERATIONS") int hashIterations) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)hashedPassword, (String)"hashedPassword");
        Intrinsics.checkNotNullParameter((Object)salt, (String)"salt");
        return new UserAuth(id, email, status, hashedPassword, salt, hashIterations);
    }

    public static /* synthetic */ UserAuth copy$default(UserAuth userAuth, String string, String string2, int n, String string3, String string4, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            string = userAuth.id;
        }
        if ((n3 & 2) != 0) {
            string2 = userAuth.email;
        }
        if ((n3 & 4) != 0) {
            n = userAuth.status;
        }
        if ((n3 & 8) != 0) {
            string3 = userAuth.hashedPassword;
        }
        if ((n3 & 0x10) != 0) {
            string4 = userAuth.salt;
        }
        if ((n3 & 0x20) != 0) {
            n2 = userAuth.hashIterations;
        }
        return userAuth.copy(string, string2, n, string3, string4, n2);
    }

    @NotNull
    public String toString() {
        return "UserAuth(id=" + this.id + ", email=" + this.email + ", status=" + this.status + ", hashedPassword=" + this.hashedPassword + ", salt=" + this.salt + ", hashIterations=" + this.hashIterations + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.email.hashCode();
        result = result * 31 + Integer.hashCode(this.status);
        result = result * 31 + this.hashedPassword.hashCode();
        result = result * 31 + this.salt.hashCode();
        result = result * 31 + Integer.hashCode(this.hashIterations);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAuth)) {
            return false;
        }
        UserAuth userAuth = (UserAuth)((Object)other);
        if (!Intrinsics.areEqual((Object)this.id, (Object)userAuth.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)userAuth.email)) {
            return false;
        }
        if (this.status != userAuth.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hashedPassword, (Object)userAuth.hashedPassword)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.salt, (Object)userAuth.salt)) {
            return false;
        }
        return this.hashIterations == userAuth.hashIterations;
    }

    public UserAuth() {
        this(null, null, 0, null, null, 0, 63, null);
    }
}

