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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00d6\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0017J\t\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0018H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ScalingConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "disableScalingReconciliation", "", "maxEventPerSecond", "", "maxTenantLimit", "maxDataPipelineLimit", "(ZIII)V", "getDisableScalingReconciliation", "()Z", "getMaxDataPipelineLimit", "()I", "getMaxEventPerSecond", "getMaxTenantLimit", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "getKey", "", "hashCode", "toString", "signals.cloudbridge.v2.libs.config.scaling-config.jar-java17"})
public final class ScalingConfig
extends ConfigObject {
    private final boolean disableScalingReconciliation;
    private final int maxEventPerSecond;
    private final int maxTenantLimit;
    private final int maxDataPipelineLimit;

    public ScalingConfig(@JsonProperty(value="DISABLE_SCALING_RECONCILIATION") boolean disableScalingReconciliation, @JsonProperty(value="MAX_EVENT_PER_SECOND") int maxEventPerSecond, @JsonProperty(value="MAX_TENANT_LIMIT") int maxTenantLimit, @JsonProperty(value="MAX_DATAPIPELINE_LIMIT") int maxDataPipelineLimit) {
        this.disableScalingReconciliation = disableScalingReconciliation;
        this.maxEventPerSecond = maxEventPerSecond;
        this.maxTenantLimit = maxTenantLimit;
        this.maxDataPipelineLimit = maxDataPipelineLimit;
    }

    public /* synthetic */ ScalingConfig(boolean bl, int n, int n2, int n3, int n4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n4 & 1) != 0) {
            bl = false;
        }
        if ((n4 & 2) != 0) {
            n = 100;
        }
        if ((n4 & 4) != 0) {
            n2 = 100;
        }
        if ((n4 & 8) != 0) {
            n3 = 100;
        }
        this(bl, n, n2, n3);
    }

    public final boolean getDisableScalingReconciliation() {
        return this.disableScalingReconciliation;
    }

    public final int getMaxEventPerSecond() {
        return this.maxEventPerSecond;
    }

    public final int getMaxTenantLimit() {
        return this.maxTenantLimit;
    }

    public final int getMaxDataPipelineLimit() {
        return this.maxDataPipelineLimit;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "SCALING_CONFIG";
    }

    public final boolean component1() {
        return this.disableScalingReconciliation;
    }

    public final int component2() {
        return this.maxEventPerSecond;
    }

    public final int component3() {
        return this.maxTenantLimit;
    }

    public final int component4() {
        return this.maxDataPipelineLimit;
    }

    @NotNull
    public final ScalingConfig copy(@JsonProperty(value="DISABLE_SCALING_RECONCILIATION") boolean disableScalingReconciliation, @JsonProperty(value="MAX_EVENT_PER_SECOND") int maxEventPerSecond, @JsonProperty(value="MAX_TENANT_LIMIT") int maxTenantLimit, @JsonProperty(value="MAX_DATAPIPELINE_LIMIT") int maxDataPipelineLimit) {
        return new ScalingConfig(disableScalingReconciliation, maxEventPerSecond, maxTenantLimit, maxDataPipelineLimit);
    }

    public static /* synthetic */ ScalingConfig copy$default(ScalingConfig scalingConfig, boolean bl, int n, int n2, int n3, int n4, Object object) {
        if ((n4 & 1) != 0) {
            bl = scalingConfig.disableScalingReconciliation;
        }
        if ((n4 & 2) != 0) {
            n = scalingConfig.maxEventPerSecond;
        }
        if ((n4 & 4) != 0) {
            n2 = scalingConfig.maxTenantLimit;
        }
        if ((n4 & 8) != 0) {
            n3 = scalingConfig.maxDataPipelineLimit;
        }
        return scalingConfig.copy(bl, n, n2, n3);
    }

    @NotNull
    public String toString() {
        return "ScalingConfig(disableScalingReconciliation=" + this.disableScalingReconciliation + ", maxEventPerSecond=" + this.maxEventPerSecond + ", maxTenantLimit=" + this.maxTenantLimit + ", maxDataPipelineLimit=" + this.maxDataPipelineLimit + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.disableScalingReconciliation);
        result = result * 31 + Integer.hashCode(this.maxEventPerSecond);
        result = result * 31 + Integer.hashCode(this.maxTenantLimit);
        result = result * 31 + Integer.hashCode(this.maxDataPipelineLimit);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScalingConfig)) {
            return false;
        }
        ScalingConfig scalingConfig = (ScalingConfig)((Object)other);
        if (this.disableScalingReconciliation != scalingConfig.disableScalingReconciliation) {
            return false;
        }
        if (this.maxEventPerSecond != scalingConfig.maxEventPerSecond) {
            return false;
        }
        if (this.maxTenantLimit != scalingConfig.maxTenantLimit) {
            return false;
        }
        return this.maxDataPipelineLimit == scalingConfig.maxDataPipelineLimit;
    }

    public ScalingConfig() {
        this(false, 0, 0, 0, 15, null);
    }
}

