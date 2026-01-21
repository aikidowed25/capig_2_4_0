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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bBA\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "", "accessToken", "", "destinationId", "apiVersion", "businessId", "fbeExternalId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getApiVersion", "getBusinessId", "getDestinationId", "getFbeExternalId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
public final class MetaCAPIConfig {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private final String accessToken;
    @Nullable
    private final String destinationId;
    @Nullable
    private final String apiVersion;
    @Nullable
    private final String businessId;
    @Nullable
    private final String fbeExternalId;

    public MetaCAPIConfig(@JsonProperty(value="ACCESS_TOKEN") @Nullable String accessToken, @JsonProperty(value="DESTINATION_ID") @Nullable String destinationId, @JsonProperty(value="API_VERSION") @Nullable String apiVersion, @JsonProperty(value="BUSINESS_ID") @Nullable String businessId, @JsonProperty(value="FBE_EXTERNAL_ID") @Nullable String fbeExternalId) {
        this.accessToken = accessToken;
        this.destinationId = destinationId;
        this.apiVersion = apiVersion;
        this.businessId = businessId;
        this.fbeExternalId = fbeExternalId;
    }

    public /* synthetic */ MetaCAPIConfig(String string, String string2, String string3, String string4, String string5, int n, DefaultConstructorMarker defaultConstructorMarker) {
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
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final String getDestinationId() {
        return this.destinationId;
    }

    @Nullable
    public final String getApiVersion() {
        return this.apiVersion;
    }

    @Nullable
    public final String getBusinessId() {
        return this.businessId;
    }

    @Nullable
    public final String getFbeExternalId() {
        return this.fbeExternalId;
    }

    @Nullable
    public final String component1() {
        return this.accessToken;
    }

    @Nullable
    public final String component2() {
        return this.destinationId;
    }

    @Nullable
    public final String component3() {
        return this.apiVersion;
    }

    @Nullable
    public final String component4() {
        return this.businessId;
    }

    @Nullable
    public final String component5() {
        return this.fbeExternalId;
    }

    @NotNull
    public final MetaCAPIConfig copy(@JsonProperty(value="ACCESS_TOKEN") @Nullable String accessToken, @JsonProperty(value="DESTINATION_ID") @Nullable String destinationId, @JsonProperty(value="API_VERSION") @Nullable String apiVersion, @JsonProperty(value="BUSINESS_ID") @Nullable String businessId, @JsonProperty(value="FBE_EXTERNAL_ID") @Nullable String fbeExternalId) {
        return new MetaCAPIConfig(accessToken, destinationId, apiVersion, businessId, fbeExternalId);
    }

    public static /* synthetic */ MetaCAPIConfig copy$default(MetaCAPIConfig metaCAPIConfig, String string, String string2, String string3, String string4, String string5, int n, Object object) {
        if ((n & 1) != 0) {
            string = metaCAPIConfig.accessToken;
        }
        if ((n & 2) != 0) {
            string2 = metaCAPIConfig.destinationId;
        }
        if ((n & 4) != 0) {
            string3 = metaCAPIConfig.apiVersion;
        }
        if ((n & 8) != 0) {
            string4 = metaCAPIConfig.businessId;
        }
        if ((n & 0x10) != 0) {
            string5 = metaCAPIConfig.fbeExternalId;
        }
        return metaCAPIConfig.copy(string, string2, string3, string4, string5);
    }

    @NotNull
    public String toString() {
        return "MetaCAPIConfig(accessToken=" + this.accessToken + ", destinationId=" + this.destinationId + ", apiVersion=" + this.apiVersion + ", businessId=" + this.businessId + ", fbeExternalId=" + this.fbeExternalId + ")";
    }

    public int hashCode() {
        int result = this.accessToken == null ? 0 : this.accessToken.hashCode();
        result = result * 31 + (this.destinationId == null ? 0 : this.destinationId.hashCode());
        result = result * 31 + (this.apiVersion == null ? 0 : this.apiVersion.hashCode());
        result = result * 31 + (this.businessId == null ? 0 : this.businessId.hashCode());
        result = result * 31 + (this.fbeExternalId == null ? 0 : this.fbeExternalId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaCAPIConfig)) {
            return false;
        }
        MetaCAPIConfig metaCAPIConfig = (MetaCAPIConfig)other;
        if (!Intrinsics.areEqual((Object)this.accessToken, (Object)metaCAPIConfig.accessToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.destinationId, (Object)metaCAPIConfig.destinationId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.apiVersion, (Object)metaCAPIConfig.apiVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.businessId, (Object)metaCAPIConfig.businessId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.fbeExternalId, (Object)metaCAPIConfig.fbeExternalId);
    }

    public MetaCAPIConfig() {
        this(null, null, null, null, null, 31, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig$Companion;", "", "()V", "getKey", "", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getKey() {
            return "META_CAPI_CONFIG";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

