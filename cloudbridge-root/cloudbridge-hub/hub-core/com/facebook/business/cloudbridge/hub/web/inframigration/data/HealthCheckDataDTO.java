/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/HealthCheckDataDTO;", "", "clusterType", "", "instanceId", "(Ljava/lang/String;Ljava/lang/String;)V", "getClusterType", "()Ljava/lang/String;", "getInstanceId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class HealthCheckDataDTO {
    @NotNull
    private final String clusterType;
    @NotNull
    private final String instanceId;

    public HealthCheckDataDTO(@NotNull String clusterType, @NotNull String instanceId) {
        Intrinsics.checkNotNullParameter((Object)clusterType, (String)"clusterType");
        Intrinsics.checkNotNullParameter((Object)instanceId, (String)"instanceId");
        this.clusterType = clusterType;
        this.instanceId = instanceId;
    }

    @NotNull
    public final String getClusterType() {
        return this.clusterType;
    }

    @NotNull
    public final String getInstanceId() {
        return this.instanceId;
    }

    @NotNull
    public final String component1() {
        return this.clusterType;
    }

    @NotNull
    public final String component2() {
        return this.instanceId;
    }

    @NotNull
    public final HealthCheckDataDTO copy(@NotNull String clusterType, @NotNull String instanceId) {
        Intrinsics.checkNotNullParameter((Object)clusterType, (String)"clusterType");
        Intrinsics.checkNotNullParameter((Object)instanceId, (String)"instanceId");
        return new HealthCheckDataDTO(clusterType, instanceId);
    }

    public static /* synthetic */ HealthCheckDataDTO copy$default(HealthCheckDataDTO healthCheckDataDTO, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = healthCheckDataDTO.clusterType;
        }
        if ((n & 2) != 0) {
            string2 = healthCheckDataDTO.instanceId;
        }
        return healthCheckDataDTO.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "HealthCheckDataDTO(clusterType=" + this.clusterType + ", instanceId=" + this.instanceId + ")";
    }

    public int hashCode() {
        int result2 = this.clusterType.hashCode();
        result2 = result2 * 31 + this.instanceId.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthCheckDataDTO)) {
            return false;
        }
        HealthCheckDataDTO healthCheckDataDTO = (HealthCheckDataDTO)other;
        if (!Intrinsics.areEqual((Object)this.clusterType, (Object)healthCheckDataDTO.clusterType)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.instanceId, (Object)healthCheckDataDTO.instanceId);
    }
}

