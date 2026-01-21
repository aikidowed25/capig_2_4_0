/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core;

import com.facebook.business.cloudbridge.infra.core.ClusterType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/StartupMetadata;", "", "instanceId", "", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "clusterRegion", "ddbEnabled", "", "clusterName", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/ClusterType;Ljava/lang/String;ZLjava/lang/String;)V", "getClusterName", "()Ljava/lang/String;", "getClusterRegion", "getClusterType", "()Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "getDdbEnabled", "()Z", "getInstanceId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class StartupMetadata {
    @NotNull
    private final String instanceId;
    @NotNull
    private final ClusterType clusterType;
    @NotNull
    private final String clusterRegion;
    private final boolean ddbEnabled;
    @NotNull
    private final String clusterName;

    public StartupMetadata(@NotNull String instanceId, @NotNull ClusterType clusterType, @NotNull String clusterRegion, boolean ddbEnabled, @NotNull String clusterName) {
        Intrinsics.checkNotNullParameter((Object)instanceId, (String)"instanceId");
        Intrinsics.checkNotNullParameter((Object)((Object)clusterType), (String)"clusterType");
        Intrinsics.checkNotNullParameter((Object)clusterRegion, (String)"clusterRegion");
        Intrinsics.checkNotNullParameter((Object)clusterName, (String)"clusterName");
        this.instanceId = instanceId;
        this.clusterType = clusterType;
        this.clusterRegion = clusterRegion;
        this.ddbEnabled = ddbEnabled;
        this.clusterName = clusterName;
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
    public final String getClusterRegion() {
        return this.clusterRegion;
    }

    public final boolean getDdbEnabled() {
        return this.ddbEnabled;
    }

    @NotNull
    public final String getClusterName() {
        return this.clusterName;
    }

    @NotNull
    public final String component1() {
        return this.instanceId;
    }

    @NotNull
    public final ClusterType component2() {
        return this.clusterType;
    }

    @NotNull
    public final String component3() {
        return this.clusterRegion;
    }

    public final boolean component4() {
        return this.ddbEnabled;
    }

    @NotNull
    public final String component5() {
        return this.clusterName;
    }

    @NotNull
    public final StartupMetadata copy(@NotNull String instanceId, @NotNull ClusterType clusterType, @NotNull String clusterRegion, boolean ddbEnabled, @NotNull String clusterName) {
        Intrinsics.checkNotNullParameter((Object)instanceId, (String)"instanceId");
        Intrinsics.checkNotNullParameter((Object)((Object)clusterType), (String)"clusterType");
        Intrinsics.checkNotNullParameter((Object)clusterRegion, (String)"clusterRegion");
        Intrinsics.checkNotNullParameter((Object)clusterName, (String)"clusterName");
        return new StartupMetadata(instanceId, clusterType, clusterRegion, ddbEnabled, clusterName);
    }

    public static /* synthetic */ StartupMetadata copy$default(StartupMetadata startupMetadata, String string, ClusterType clusterType, String string2, boolean bl, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = startupMetadata.instanceId;
        }
        if ((n & 2) != 0) {
            clusterType = startupMetadata.clusterType;
        }
        if ((n & 4) != 0) {
            string2 = startupMetadata.clusterRegion;
        }
        if ((n & 8) != 0) {
            bl = startupMetadata.ddbEnabled;
        }
        if ((n & 0x10) != 0) {
            string3 = startupMetadata.clusterName;
        }
        return startupMetadata.copy(string, clusterType, string2, bl, string3);
    }

    @NotNull
    public String toString() {
        return "StartupMetadata(instanceId=" + this.instanceId + ", clusterType=" + this.clusterType + ", clusterRegion=" + this.clusterRegion + ", ddbEnabled=" + this.ddbEnabled + ", clusterName=" + this.clusterName + ")";
    }

    public int hashCode() {
        int result = this.instanceId.hashCode();
        result = result * 31 + this.clusterType.hashCode();
        result = result * 31 + this.clusterRegion.hashCode();
        result = result * 31 + Boolean.hashCode(this.ddbEnabled);
        result = result * 31 + this.clusterName.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartupMetadata)) {
            return false;
        }
        StartupMetadata startupMetadata = (StartupMetadata)other;
        if (!Intrinsics.areEqual((Object)this.instanceId, (Object)startupMetadata.instanceId)) {
            return false;
        }
        if (this.clusterType != startupMetadata.clusterType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clusterRegion, (Object)startupMetadata.clusterRegion)) {
            return false;
        }
        if (this.ddbEnabled != startupMetadata.ddbEnabled) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.clusterName, (Object)startupMetadata.clusterName);
    }
}

