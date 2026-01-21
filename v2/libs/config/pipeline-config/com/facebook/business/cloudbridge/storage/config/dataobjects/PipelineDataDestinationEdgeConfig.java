/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineDataDestinationEdgeConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "id", "", "enabled", "", "(Ljava/lang/String;Z)V", "getEnabled", "()Z", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.pipeline-config.jar-java17"})
public final class PipelineDataDestinationEdgeConfig
extends BaseConfigObject {
    @Nullable
    private final String id;
    private final boolean enabled;

    public PipelineDataDestinationEdgeConfig(@JsonProperty(value="ID") @Nullable String id, @JsonProperty(value="ENABLED") boolean enabled) {
        this.id = id;
        this.enabled = enabled;
    }

    public /* synthetic */ PipelineDataDestinationEdgeConfig(String string, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            bl = true;
        }
        this(string, bl);
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public String getKey() {
        return "PIPELINE_DATA_DESTINATION_EDGE_CONFIG";
    }

    @Nullable
    public final String component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.enabled;
    }

    @NotNull
    public final PipelineDataDestinationEdgeConfig copy(@JsonProperty(value="ID") @Nullable String id, @JsonProperty(value="ENABLED") boolean enabled) {
        return new PipelineDataDestinationEdgeConfig(id, enabled);
    }

    public static /* synthetic */ PipelineDataDestinationEdgeConfig copy$default(PipelineDataDestinationEdgeConfig pipelineDataDestinationEdgeConfig, String string, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = pipelineDataDestinationEdgeConfig.id;
        }
        if ((n & 2) != 0) {
            bl = pipelineDataDestinationEdgeConfig.enabled;
        }
        return pipelineDataDestinationEdgeConfig.copy(string, bl);
    }

    @NotNull
    public String toString() {
        return "PipelineDataDestinationEdgeConfig(id=" + this.id + ", enabled=" + this.enabled + ")";
    }

    public int hashCode() {
        int result = this.id == null ? 0 : this.id.hashCode();
        result = result * 31 + Boolean.hashCode(this.enabled);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineDataDestinationEdgeConfig)) {
            return false;
        }
        PipelineDataDestinationEdgeConfig pipelineDataDestinationEdgeConfig = (PipelineDataDestinationEdgeConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.id, (Object)pipelineDataDestinationEdgeConfig.id)) {
            return false;
        }
        return this.enabled == pipelineDataDestinationEdgeConfig.enabled;
    }

    public PipelineDataDestinationEdgeConfig() {
        this(null, false, 3, null);
    }
}

