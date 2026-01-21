/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00c6\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u00d6\u0003J\b\u0010\u0018\u001a\u00020\u0003H\u0017J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HeadlessClientConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "clientId", "", "hashedClientSecret", "isEnabled", "", "roles", "", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getClientId", "()Ljava/lang/String;", "getHashedClientSecret", "()Z", "getRoles", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.headless-config.jar-java17"})
public final class HeadlessClientConfig
extends ConfigObject {
    @NotNull
    private final String clientId;
    @NotNull
    private final String hashedClientSecret;
    private final boolean isEnabled;
    @NotNull
    private final List<String> roles;

    public HeadlessClientConfig(@JsonProperty(value="CLIENT_ID") @NotNull String clientId, @JsonProperty(value="HASHED_CLIENT_SECRET") @NotNull String hashedClientSecret, @JsonProperty(value="IS_ENABLED") boolean isEnabled, @JsonProperty(value="ROLES") @NotNull List<String> roles) {
        Intrinsics.checkNotNullParameter((Object)clientId, (String)"clientId");
        Intrinsics.checkNotNullParameter((Object)hashedClientSecret, (String)"hashedClientSecret");
        Intrinsics.checkNotNullParameter(roles, (String)"roles");
        this.clientId = clientId;
        this.hashedClientSecret = hashedClientSecret;
        this.isEnabled = isEnabled;
        this.roles = roles;
    }

    public /* synthetic */ HeadlessClientConfig(String string, String string2, boolean bl, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            bl = false;
        }
        if ((n & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(string, string2, bl, list);
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final String getHashedClientSecret() {
        return this.hashedClientSecret;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public final List<String> getRoles() {
        return this.roles;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "HEADLESS_CLIENT_CONFIG";
    }

    @NotNull
    public final String component1() {
        return this.clientId;
    }

    @NotNull
    public final String component2() {
        return this.hashedClientSecret;
    }

    public final boolean component3() {
        return this.isEnabled;
    }

    @NotNull
    public final List<String> component4() {
        return this.roles;
    }

    @NotNull
    public final HeadlessClientConfig copy(@JsonProperty(value="CLIENT_ID") @NotNull String clientId, @JsonProperty(value="HASHED_CLIENT_SECRET") @NotNull String hashedClientSecret, @JsonProperty(value="IS_ENABLED") boolean isEnabled, @JsonProperty(value="ROLES") @NotNull List<String> roles) {
        Intrinsics.checkNotNullParameter((Object)clientId, (String)"clientId");
        Intrinsics.checkNotNullParameter((Object)hashedClientSecret, (String)"hashedClientSecret");
        Intrinsics.checkNotNullParameter(roles, (String)"roles");
        return new HeadlessClientConfig(clientId, hashedClientSecret, isEnabled, roles);
    }

    public static /* synthetic */ HeadlessClientConfig copy$default(HeadlessClientConfig headlessClientConfig, String string, String string2, boolean bl, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = headlessClientConfig.clientId;
        }
        if ((n & 2) != 0) {
            string2 = headlessClientConfig.hashedClientSecret;
        }
        if ((n & 4) != 0) {
            bl = headlessClientConfig.isEnabled;
        }
        if ((n & 8) != 0) {
            list = headlessClientConfig.roles;
        }
        return headlessClientConfig.copy(string, string2, bl, list);
    }

    @NotNull
    public String toString() {
        return "HeadlessClientConfig(clientId=" + this.clientId + ", hashedClientSecret=" + this.hashedClientSecret + ", isEnabled=" + this.isEnabled + ", roles=" + this.roles + ")";
    }

    public int hashCode() {
        int result = this.clientId.hashCode();
        result = result * 31 + this.hashedClientSecret.hashCode();
        result = result * 31 + Boolean.hashCode(this.isEnabled);
        result = result * 31 + ((Object)this.roles).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeadlessClientConfig)) {
            return false;
        }
        HeadlessClientConfig headlessClientConfig = (HeadlessClientConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.clientId, (Object)headlessClientConfig.clientId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hashedClientSecret, (Object)headlessClientConfig.hashedClientSecret)) {
            return false;
        }
        if (this.isEnabled != headlessClientConfig.isEnabled) {
            return false;
        }
        return Intrinsics.areEqual(this.roles, headlessClientConfig.roles);
    }

    public HeadlessClientConfig() {
        this(null, null, false, null, 15, null);
    }
}

