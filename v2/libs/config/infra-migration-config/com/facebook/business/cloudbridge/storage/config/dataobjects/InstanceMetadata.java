/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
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
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Config is tested in root folder, can be ignored")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u0012\b\b\u0003\u0010\t\u001a\u00020\u0005\u0012\b\b\u0003\u0010\n\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\n\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0013\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;", "", "isAhpSchemaEnabled", "", "appVersion", "", "instanceId", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "hostDomain", "fallbackDomain", "(ZLjava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/ClusterType;Ljava/lang/String;Ljava/lang/String;)V", "getAppVersion", "()Ljava/lang/String;", "getClusterType", "()Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "getFallbackDomain", "getHostDomain", "getInstanceId", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class InstanceMetadata {
    private final boolean isAhpSchemaEnabled;
    @NotNull
    private final String appVersion;
    @NotNull
    private final String instanceId;
    @NotNull
    private final ClusterType clusterType;
    @NotNull
    private final String hostDomain;
    @NotNull
    private final String fallbackDomain;

    public InstanceMetadata(@JsonProperty(value="IS_AHP_SCHEMA_ENABLED") boolean isAhpSchemaEnabled, @JsonProperty(value="APP_VERSION") @NotNull String appVersion, @JsonProperty(value="INSTANCE_ID") @NotNull String instanceId, @JsonProperty(value="CLUSTER_TYPE") @NotNull ClusterType clusterType, @JsonProperty(value="HOST_DOMAIN") @NotNull String hostDomain, @JsonProperty(value="FALLBACK_DOMAIN") @NotNull String fallbackDomain) {
        Intrinsics.checkNotNullParameter((Object)appVersion, (String)"appVersion");
        Intrinsics.checkNotNullParameter((Object)instanceId, (String)"instanceId");
        Intrinsics.checkNotNullParameter((Object)clusterType, (String)"clusterType");
        Intrinsics.checkNotNullParameter((Object)hostDomain, (String)"hostDomain");
        Intrinsics.checkNotNullParameter((Object)fallbackDomain, (String)"fallbackDomain");
        this.isAhpSchemaEnabled = isAhpSchemaEnabled;
        this.appVersion = appVersion;
        this.instanceId = instanceId;
        this.clusterType = clusterType;
        this.hostDomain = hostDomain;
        this.fallbackDomain = fallbackDomain;
    }

    public /* synthetic */ InstanceMetadata(boolean bl, String string, String string2, ClusterType clusterType, String string3, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        if ((n & 4) != 0) {
            string2 = "";
        }
        if ((n & 8) != 0) {
            clusterType = ClusterType.UNKNOWN;
        }
        if ((n & 0x10) != 0) {
            string3 = "";
        }
        if ((n & 0x20) != 0) {
            string4 = "";
        }
        this(bl, string, string2, clusterType, string3, string4);
    }

    public final boolean isAhpSchemaEnabled() {
        return this.isAhpSchemaEnabled;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final String getInstanceId() {
        return this.instanceId;
    }

    @NotNull
    public final ClusterType getClusterType() {
        return this.clusterType;
    }

    @NotNull
    public final String getHostDomain() {
        return this.hostDomain;
    }

    @NotNull
    public final String getFallbackDomain() {
        return this.fallbackDomain;
    }

    public final boolean component1() {
        return this.isAhpSchemaEnabled;
    }

    @NotNull
    public final String component2() {
        return this.appVersion;
    }

    @NotNull
    public final String component3() {
        return this.instanceId;
    }

    @NotNull
    public final ClusterType component4() {
        return this.clusterType;
    }

    @NotNull
    public final String component5() {
        return this.hostDomain;
    }

    @NotNull
    public final String component6() {
        return this.fallbackDomain;
    }

    @NotNull
    public final InstanceMetadata copy(@JsonProperty(value="IS_AHP_SCHEMA_ENABLED") boolean isAhpSchemaEnabled, @JsonProperty(value="APP_VERSION") @NotNull String appVersion, @JsonProperty(value="INSTANCE_ID") @NotNull String instanceId, @JsonProperty(value="CLUSTER_TYPE") @NotNull ClusterType clusterType, @JsonProperty(value="HOST_DOMAIN") @NotNull String hostDomain, @JsonProperty(value="FALLBACK_DOMAIN") @NotNull String fallbackDomain) {
        Intrinsics.checkNotNullParameter((Object)appVersion, (String)"appVersion");
        Intrinsics.checkNotNullParameter((Object)instanceId, (String)"instanceId");
        Intrinsics.checkNotNullParameter((Object)clusterType, (String)"clusterType");
        Intrinsics.checkNotNullParameter((Object)hostDomain, (String)"hostDomain");
        Intrinsics.checkNotNullParameter((Object)fallbackDomain, (String)"fallbackDomain");
        return new InstanceMetadata(isAhpSchemaEnabled, appVersion, instanceId, clusterType, hostDomain, fallbackDomain);
    }

    public static /* synthetic */ InstanceMetadata copy$default(InstanceMetadata instanceMetadata, boolean bl, String string, String string2, ClusterType clusterType, String string3, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            bl = instanceMetadata.isAhpSchemaEnabled;
        }
        if ((n & 2) != 0) {
            string = instanceMetadata.appVersion;
        }
        if ((n & 4) != 0) {
            string2 = instanceMetadata.instanceId;
        }
        if ((n & 8) != 0) {
            clusterType = instanceMetadata.clusterType;
        }
        if ((n & 0x10) != 0) {
            string3 = instanceMetadata.hostDomain;
        }
        if ((n & 0x20) != 0) {
            string4 = instanceMetadata.fallbackDomain;
        }
        return instanceMetadata.copy(bl, string, string2, clusterType, string3, string4);
    }

    @NotNull
    public String toString() {
        return "InstanceMetadata(isAhpSchemaEnabled=" + this.isAhpSchemaEnabled + ", appVersion=" + this.appVersion + ", instanceId=" + this.instanceId + ", clusterType=" + this.clusterType + ", hostDomain=" + this.hostDomain + ", fallbackDomain=" + this.fallbackDomain + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.isAhpSchemaEnabled);
        result = result * 31 + this.appVersion.hashCode();
        result = result * 31 + this.instanceId.hashCode();
        result = result * 31 + this.clusterType.hashCode();
        result = result * 31 + this.hostDomain.hashCode();
        result = result * 31 + this.fallbackDomain.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstanceMetadata)) {
            return false;
        }
        InstanceMetadata instanceMetadata = (InstanceMetadata)other;
        if (this.isAhpSchemaEnabled != instanceMetadata.isAhpSchemaEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.appVersion, (Object)instanceMetadata.appVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.instanceId, (Object)instanceMetadata.instanceId)) {
            return false;
        }
        if (this.clusterType != instanceMetadata.clusterType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hostDomain, (Object)instanceMetadata.hostDomain)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.fallbackDomain, (Object)instanceMetadata.fallbackDomain);
    }

    public InstanceMetadata() {
        this(false, null, null, null, null, null, 63, null);
    }
}

