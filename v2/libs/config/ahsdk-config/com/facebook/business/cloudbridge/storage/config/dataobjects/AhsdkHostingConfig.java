/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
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
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u00d6\u0003J\b\u0010\u0019\u001a\u00020\u0003H\u0017J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AhsdkHostingConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "sdkVersion", "", "domain", "graphApiVersion", "accessToken", "graphApiResponseOverride", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getDomain", "getGraphApiResponseOverride", "getGraphApiVersion", "getSdkVersion", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.ahsdk-config.jar-java17"})
public final class AhsdkHostingConfig
extends ConfigObject {
    @Nullable
    private final String sdkVersion;
    @Nullable
    private final String domain;
    @Nullable
    private final String graphApiVersion;
    @Nullable
    private final String accessToken;
    @Nullable
    private final String graphApiResponseOverride;

    public AhsdkHostingConfig(@JsonProperty(value="SDK_VERSION") @Nullable String sdkVersion, @JsonProperty(value="DOMAIN") @Nullable String domain, @JsonProperty(value="GRAPH_API_VERSION") @Nullable String graphApiVersion, @JsonProperty(value="ACCESS_TOKEN") @Nullable String accessToken, @JsonProperty(value="GRAPH_API_RESPONSE_OVERRIDE") @Nullable String graphApiResponseOverride) {
        this.sdkVersion = sdkVersion;
        this.domain = domain;
        this.graphApiVersion = graphApiVersion;
        this.accessToken = accessToken;
        this.graphApiResponseOverride = graphApiResponseOverride;
    }

    public /* synthetic */ AhsdkHostingConfig(String string, String string2, String string3, String string4, String string5, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            string4 = null;
        }
        if ((n & 0x10) != 0) {
            string5 = null;
        }
        this(string, string2, string3, string4, string5);
    }

    @Nullable
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    @Nullable
    public final String getDomain() {
        return this.domain;
    }

    @Nullable
    public final String getGraphApiVersion() {
        return this.graphApiVersion;
    }

    @Nullable
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final String getGraphApiResponseOverride() {
        return this.graphApiResponseOverride;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "AHSDK_HOSTING_CONFIG";
    }

    @Nullable
    public final String component1() {
        return this.sdkVersion;
    }

    @Nullable
    public final String component2() {
        return this.domain;
    }

    @Nullable
    public final String component3() {
        return this.graphApiVersion;
    }

    @Nullable
    public final String component4() {
        return this.accessToken;
    }

    @Nullable
    public final String component5() {
        return this.graphApiResponseOverride;
    }

    @NotNull
    public final AhsdkHostingConfig copy(@JsonProperty(value="SDK_VERSION") @Nullable String sdkVersion, @JsonProperty(value="DOMAIN") @Nullable String domain, @JsonProperty(value="GRAPH_API_VERSION") @Nullable String graphApiVersion, @JsonProperty(value="ACCESS_TOKEN") @Nullable String accessToken, @JsonProperty(value="GRAPH_API_RESPONSE_OVERRIDE") @Nullable String graphApiResponseOverride) {
        return new AhsdkHostingConfig(sdkVersion, domain, graphApiVersion, accessToken, graphApiResponseOverride);
    }

    public static /* synthetic */ AhsdkHostingConfig copy$default(AhsdkHostingConfig ahsdkHostingConfig, String string, String string2, String string3, String string4, String string5, int n, Object object) {
        if ((n & 1) != 0) {
            string = ahsdkHostingConfig.sdkVersion;
        }
        if ((n & 2) != 0) {
            string2 = ahsdkHostingConfig.domain;
        }
        if ((n & 4) != 0) {
            string3 = ahsdkHostingConfig.graphApiVersion;
        }
        if ((n & 8) != 0) {
            string4 = ahsdkHostingConfig.accessToken;
        }
        if ((n & 0x10) != 0) {
            string5 = ahsdkHostingConfig.graphApiResponseOverride;
        }
        return ahsdkHostingConfig.copy(string, string2, string3, string4, string5);
    }

    @NotNull
    public String toString() {
        return "AhsdkHostingConfig(sdkVersion=" + this.sdkVersion + ", domain=" + this.domain + ", graphApiVersion=" + this.graphApiVersion + ", accessToken=" + this.accessToken + ", graphApiResponseOverride=" + this.graphApiResponseOverride + ")";
    }

    public int hashCode() {
        int result = this.sdkVersion == null ? 0 : this.sdkVersion.hashCode();
        result = result * 31 + (this.domain == null ? 0 : this.domain.hashCode());
        result = result * 31 + (this.graphApiVersion == null ? 0 : this.graphApiVersion.hashCode());
        result = result * 31 + (this.accessToken == null ? 0 : this.accessToken.hashCode());
        result = result * 31 + (this.graphApiResponseOverride == null ? 0 : this.graphApiResponseOverride.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AhsdkHostingConfig)) {
            return false;
        }
        AhsdkHostingConfig ahsdkHostingConfig = (AhsdkHostingConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.sdkVersion, (Object)ahsdkHostingConfig.sdkVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domain, (Object)ahsdkHostingConfig.domain)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.graphApiVersion, (Object)ahsdkHostingConfig.graphApiVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.accessToken, (Object)ahsdkHostingConfig.accessToken)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.graphApiResponseOverride, (Object)ahsdkHostingConfig.graphApiResponseOverride);
    }

    public AhsdkHostingConfig() {
        this(null, null, null, null, null, 31, null);
    }
}

