/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.telemetry;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u00a2\u0006\u0002\u0010\u0005Be\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003Ji\u0010 \u001a\u00020\u00002\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0004H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/FunnelEventPipelineData;", "", "map", "", "", "(Ljava/util/Map;)V", "sourceId", "sourceType", "destinationId", "destinationType", "pipelineId", "pipelineType", "metaPixelId", "metaBusinessId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDestinationId", "()Ljava/lang/String;", "getDestinationType", "getMetaBusinessId", "getMetaPixelId", "getPipelineId", "getPipelineType", "getSourceId", "getSourceType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class FunnelEventPipelineData {
    @Nullable
    private final String sourceId;
    @Nullable
    private final String sourceType;
    @Nullable
    private final String destinationId;
    @Nullable
    private final String destinationType;
    @Nullable
    private final String pipelineId;
    @Nullable
    private final String pipelineType;
    @Nullable
    private final String metaPixelId;
    @Nullable
    private final String metaBusinessId;

    public FunnelEventPipelineData(@JsonProperty(value="source_id") @Nullable String sourceId, @JsonProperty(value="source_type") @Nullable String sourceType, @JsonProperty(value="destination_id") @Nullable String destinationId, @JsonProperty(value="destination_type") @Nullable String destinationType, @JsonProperty(value="pipeline_id") @Nullable String pipelineId, @JsonProperty(value="pipeline_type") @Nullable String pipelineType, @JsonProperty(value="meta_pixel_id") @Nullable String metaPixelId, @JsonProperty(value="meta_business_id") @Nullable String metaBusinessId) {
        this.sourceId = sourceId;
        this.sourceType = sourceType;
        this.destinationId = destinationId;
        this.destinationType = destinationType;
        this.pipelineId = pipelineId;
        this.pipelineType = pipelineType;
        this.metaPixelId = metaPixelId;
        this.metaBusinessId = metaBusinessId;
    }

    public /* synthetic */ FunnelEventPipelineData(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, int n, DefaultConstructorMarker defaultConstructorMarker) {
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
        if ((n & 0x20) != 0) {
            string6 = null;
        }
        if ((n & 0x40) != 0) {
            string7 = null;
        }
        if ((n & 0x80) != 0) {
            string8 = null;
        }
        this(string, string2, string3, string4, string5, string6, string7, string8);
    }

    @Nullable
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    public final String getSourceType() {
        return this.sourceType;
    }

    @Nullable
    public final String getDestinationId() {
        return this.destinationId;
    }

    @Nullable
    public final String getDestinationType() {
        return this.destinationType;
    }

    @Nullable
    public final String getPipelineId() {
        return this.pipelineId;
    }

    @Nullable
    public final String getPipelineType() {
        return this.pipelineType;
    }

    @Nullable
    public final String getMetaPixelId() {
        return this.metaPixelId;
    }

    @Nullable
    public final String getMetaBusinessId() {
        return this.metaBusinessId;
    }

    public FunnelEventPipelineData(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, (String)"map");
        this(map.get("sourceId"), map.get("sourceType"), map.get("destinationId"), map.get("destinationType"), map.get("pipelineId"), map.get("pipelineType"), map.get("metaPixelId"), map.get("metaBusinessId"));
    }

    @Nullable
    public final String component1() {
        return this.sourceId;
    }

    @Nullable
    public final String component2() {
        return this.sourceType;
    }

    @Nullable
    public final String component3() {
        return this.destinationId;
    }

    @Nullable
    public final String component4() {
        return this.destinationType;
    }

    @Nullable
    public final String component5() {
        return this.pipelineId;
    }

    @Nullable
    public final String component6() {
        return this.pipelineType;
    }

    @Nullable
    public final String component7() {
        return this.metaPixelId;
    }

    @Nullable
    public final String component8() {
        return this.metaBusinessId;
    }

    @NotNull
    public final FunnelEventPipelineData copy(@JsonProperty(value="source_id") @Nullable String sourceId, @JsonProperty(value="source_type") @Nullable String sourceType, @JsonProperty(value="destination_id") @Nullable String destinationId, @JsonProperty(value="destination_type") @Nullable String destinationType, @JsonProperty(value="pipeline_id") @Nullable String pipelineId, @JsonProperty(value="pipeline_type") @Nullable String pipelineType, @JsonProperty(value="meta_pixel_id") @Nullable String metaPixelId, @JsonProperty(value="meta_business_id") @Nullable String metaBusinessId) {
        return new FunnelEventPipelineData(sourceId, sourceType, destinationId, destinationType, pipelineId, pipelineType, metaPixelId, metaBusinessId);
    }

    public static /* synthetic */ FunnelEventPipelineData copy$default(FunnelEventPipelineData funnelEventPipelineData, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, int n, Object object) {
        if ((n & 1) != 0) {
            string = funnelEventPipelineData.sourceId;
        }
        if ((n & 2) != 0) {
            string2 = funnelEventPipelineData.sourceType;
        }
        if ((n & 4) != 0) {
            string3 = funnelEventPipelineData.destinationId;
        }
        if ((n & 8) != 0) {
            string4 = funnelEventPipelineData.destinationType;
        }
        if ((n & 0x10) != 0) {
            string5 = funnelEventPipelineData.pipelineId;
        }
        if ((n & 0x20) != 0) {
            string6 = funnelEventPipelineData.pipelineType;
        }
        if ((n & 0x40) != 0) {
            string7 = funnelEventPipelineData.metaPixelId;
        }
        if ((n & 0x80) != 0) {
            string8 = funnelEventPipelineData.metaBusinessId;
        }
        return funnelEventPipelineData.copy(string, string2, string3, string4, string5, string6, string7, string8);
    }

    @NotNull
    public String toString() {
        return "FunnelEventPipelineData(sourceId=" + this.sourceId + ", sourceType=" + this.sourceType + ", destinationId=" + this.destinationId + ", destinationType=" + this.destinationType + ", pipelineId=" + this.pipelineId + ", pipelineType=" + this.pipelineType + ", metaPixelId=" + this.metaPixelId + ", metaBusinessId=" + this.metaBusinessId + ")";
    }

    public int hashCode() {
        int result = this.sourceId == null ? 0 : this.sourceId.hashCode();
        result = result * 31 + (this.sourceType == null ? 0 : this.sourceType.hashCode());
        result = result * 31 + (this.destinationId == null ? 0 : this.destinationId.hashCode());
        result = result * 31 + (this.destinationType == null ? 0 : this.destinationType.hashCode());
        result = result * 31 + (this.pipelineId == null ? 0 : this.pipelineId.hashCode());
        result = result * 31 + (this.pipelineType == null ? 0 : this.pipelineType.hashCode());
        result = result * 31 + (this.metaPixelId == null ? 0 : this.metaPixelId.hashCode());
        result = result * 31 + (this.metaBusinessId == null ? 0 : this.metaBusinessId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FunnelEventPipelineData)) {
            return false;
        }
        FunnelEventPipelineData funnelEventPipelineData = (FunnelEventPipelineData)other;
        if (!Intrinsics.areEqual((Object)this.sourceId, (Object)funnelEventPipelineData.sourceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sourceType, (Object)funnelEventPipelineData.sourceType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.destinationId, (Object)funnelEventPipelineData.destinationId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.destinationType, (Object)funnelEventPipelineData.destinationType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pipelineId, (Object)funnelEventPipelineData.pipelineId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pipelineType, (Object)funnelEventPipelineData.pipelineType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.metaPixelId, (Object)funnelEventPipelineData.metaPixelId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.metaBusinessId, (Object)funnelEventPipelineData.metaBusinessId);
    }

    public FunnelEventPipelineData() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}

