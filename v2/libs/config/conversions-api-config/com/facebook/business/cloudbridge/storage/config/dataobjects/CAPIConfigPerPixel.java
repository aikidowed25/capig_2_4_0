/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JC\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CAPIConfigPerPixel;", "", "accessToken", "", "publishToAPI", "", "apiVersion", "fbeExternalId", "targetId", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getApiVersion", "getFbeExternalId", "getPublishToAPI", "()Z", "getTargetId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.conversions-api-config.jar-java17"})
public final class CAPIConfigPerPixel {
    @Nullable
    private final String accessToken;
    private final boolean publishToAPI;
    @Nullable
    private final String apiVersion;
    @Nullable
    private final String fbeExternalId;
    @Nullable
    private final String targetId;

    public CAPIConfigPerPixel(@JsonProperty(value="ACCESS_TOKEN") @Nullable String accessToken, @JsonProperty(value="PUBLISH_TO_API") boolean publishToAPI, @JsonProperty(value="API_VERSION") @Nullable String apiVersion, @JsonProperty(value="FBE_EXTERNAL_ID") @Nullable String fbeExternalId, @JsonProperty(value="TARGET_ID") @Nullable String targetId) {
        this.accessToken = accessToken;
        this.publishToAPI = publishToAPI;
        this.apiVersion = apiVersion;
        this.fbeExternalId = fbeExternalId;
        this.targetId = targetId;
    }

    public /* synthetic */ CAPIConfigPerPixel(String string, boolean bl, String string2, String string3, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            string2 = null;
        }
        if ((n & 8) != 0) {
            string3 = null;
        }
        if ((n & 0x10) != 0) {
            string4 = null;
        }
        this(string, bl, string2, string3, string4);
    }

    @Nullable
    public final String getAccessToken() {
        return this.accessToken;
    }

    public final boolean getPublishToAPI() {
        return this.publishToAPI;
    }

    @Nullable
    public final String getApiVersion() {
        return this.apiVersion;
    }

    @Nullable
    public final String getFbeExternalId() {
        return this.fbeExternalId;
    }

    @Nullable
    public final String getTargetId() {
        return this.targetId;
    }

    @Nullable
    public final String component1() {
        return this.accessToken;
    }

    public final boolean component2() {
        return this.publishToAPI;
    }

    @Nullable
    public final String component3() {
        return this.apiVersion;
    }

    @Nullable
    public final String component4() {
        return this.fbeExternalId;
    }

    @Nullable
    public final String component5() {
        return this.targetId;
    }

    @NotNull
    public final CAPIConfigPerPixel copy(@JsonProperty(value="ACCESS_TOKEN") @Nullable String accessToken, @JsonProperty(value="PUBLISH_TO_API") boolean publishToAPI, @JsonProperty(value="API_VERSION") @Nullable String apiVersion, @JsonProperty(value="FBE_EXTERNAL_ID") @Nullable String fbeExternalId, @JsonProperty(value="TARGET_ID") @Nullable String targetId) {
        return new CAPIConfigPerPixel(accessToken, publishToAPI, apiVersion, fbeExternalId, targetId);
    }

    public static /* synthetic */ CAPIConfigPerPixel copy$default(CAPIConfigPerPixel cAPIConfigPerPixel, String string, boolean bl, String string2, String string3, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = cAPIConfigPerPixel.accessToken;
        }
        if ((n & 2) != 0) {
            bl = cAPIConfigPerPixel.publishToAPI;
        }
        if ((n & 4) != 0) {
            string2 = cAPIConfigPerPixel.apiVersion;
        }
        if ((n & 8) != 0) {
            string3 = cAPIConfigPerPixel.fbeExternalId;
        }
        if ((n & 0x10) != 0) {
            string4 = cAPIConfigPerPixel.targetId;
        }
        return cAPIConfigPerPixel.copy(string, bl, string2, string3, string4);
    }

    @NotNull
    public String toString() {
        return "CAPIConfigPerPixel(accessToken=" + this.accessToken + ", publishToAPI=" + this.publishToAPI + ", apiVersion=" + this.apiVersion + ", fbeExternalId=" + this.fbeExternalId + ", targetId=" + this.targetId + ")";
    }

    public int hashCode() {
        int result = this.accessToken == null ? 0 : this.accessToken.hashCode();
        result = result * 31 + Boolean.hashCode(this.publishToAPI);
        result = result * 31 + (this.apiVersion == null ? 0 : this.apiVersion.hashCode());
        result = result * 31 + (this.fbeExternalId == null ? 0 : this.fbeExternalId.hashCode());
        result = result * 31 + (this.targetId == null ? 0 : this.targetId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CAPIConfigPerPixel)) {
            return false;
        }
        CAPIConfigPerPixel cAPIConfigPerPixel = (CAPIConfigPerPixel)other;
        if (!Intrinsics.areEqual((Object)this.accessToken, (Object)cAPIConfigPerPixel.accessToken)) {
            return false;
        }
        if (this.publishToAPI != cAPIConfigPerPixel.publishToAPI) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.apiVersion, (Object)cAPIConfigPerPixel.apiVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.fbeExternalId, (Object)cAPIConfigPerPixel.fbeExternalId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.targetId, (Object)cAPIConfigPerPixel.targetId);
    }

    public CAPIConfigPerPixel() {
        this(null, false, null, null, null, 31, null);
    }
}

