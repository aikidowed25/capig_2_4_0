/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.user.User
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserSpecificConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.user;

import com.facebook.business.cloudbridge.datamodels.user.User;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserSpecificConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0016R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/config/access/user/UserValue;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserSpecificConfigObject;", "user", "Lcom/facebook/business/cloudbridge/datamodels/user/User;", "(Lcom/facebook/business/cloudbridge/datamodels/user/User;)V", "getUser", "()Lcom/facebook/business/cloudbridge/datamodels/user/User;", "setUser", "getKey", "", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class UserValue
extends UserSpecificConfigObject {
    @Nullable
    private User user;

    public UserValue(@Nullable User user) {
        this.user = user;
    }

    public /* synthetic */ UserValue(User user, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            user = null;
        }
        this(user);
    }

    @JsonProperty(value="user")
    @Nullable
    public final User getUser() {
        return this.user;
    }

    public final void setUser(@Nullable User user) {
        this.user = user;
    }

    @NotNull
    public String getKey() {
        return "USER_VALUE";
    }

    public UserValue() {
        this(null, 1, null);
    }
}

