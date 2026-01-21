/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.autoscalelimits;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020\u0005H\u00d6\u0001J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0015\u0010\u000e\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/autoscalelimits/DataPipelineBasedAutoscaleLimitsDTO;", "", "id", "", "maxNumberOfDataPipelines", "", "availableLimits", "", "currentNumberOfDataPipelines", "recommendedLimit", "(Ljava/lang/String;Ljava/lang/Integer;[ILjava/lang/Integer;Ljava/lang/Integer;)V", "getAvailableLimits", "()[I", "getCurrentNumberOfDataPipelines", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getMaxNumberOfDataPipelines", "getRecommendedLimit", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;[ILjava/lang/Integer;Ljava/lang/Integer;)Lcom/facebook/business/cloudbridge/hub/graphql/data/autoscalelimits/DataPipelineBasedAutoscaleLimitsDTO;", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DataPipelineBasedAutoscaleLimitsDTO {
    @NotNull
    private String id;
    @Nullable
    private final Integer maxNumberOfDataPipelines;
    @Nullable
    private final int[] availableLimits;
    @Nullable
    private final Integer currentNumberOfDataPipelines;
    @Nullable
    private final Integer recommendedLimit;

    public DataPipelineBasedAutoscaleLimitsDTO(@NotNull String id, @Nullable Integer maxNumberOfDataPipelines, @Nullable int[] availableLimits, @Nullable Integer currentNumberOfDataPipelines, @Nullable Integer recommendedLimit) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.id = id;
        this.maxNumberOfDataPipelines = maxNumberOfDataPipelines;
        this.availableLimits = availableLimits;
        this.currentNumberOfDataPipelines = currentNumberOfDataPipelines;
        this.recommendedLimit = recommendedLimit;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final void setId(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.id = string;
    }

    @Nullable
    public final Integer getMaxNumberOfDataPipelines() {
        return this.maxNumberOfDataPipelines;
    }

    @Nullable
    public final int[] getAvailableLimits() {
        return this.availableLimits;
    }

    @Nullable
    public final Integer getCurrentNumberOfDataPipelines() {
        return this.currentNumberOfDataPipelines;
    }

    @Nullable
    public final Integer getRecommendedLimit() {
        return this.recommendedLimit;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @Nullable
    public final Integer component2() {
        return this.maxNumberOfDataPipelines;
    }

    @Nullable
    public final int[] component3() {
        return this.availableLimits;
    }

    @Nullable
    public final Integer component4() {
        return this.currentNumberOfDataPipelines;
    }

    @Nullable
    public final Integer component5() {
        return this.recommendedLimit;
    }

    @NotNull
    public final DataPipelineBasedAutoscaleLimitsDTO copy(@NotNull String id, @Nullable Integer maxNumberOfDataPipelines, @Nullable int[] availableLimits, @Nullable Integer currentNumberOfDataPipelines, @Nullable Integer recommendedLimit) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new DataPipelineBasedAutoscaleLimitsDTO(id, maxNumberOfDataPipelines, availableLimits, currentNumberOfDataPipelines, recommendedLimit);
    }

    public static /* synthetic */ DataPipelineBasedAutoscaleLimitsDTO copy$default(DataPipelineBasedAutoscaleLimitsDTO dataPipelineBasedAutoscaleLimitsDTO, String string, Integer n, int[] nArray, Integer n2, Integer n3, int n4, Object object) {
        if ((n4 & 1) != 0) {
            string = dataPipelineBasedAutoscaleLimitsDTO.id;
        }
        if ((n4 & 2) != 0) {
            n = dataPipelineBasedAutoscaleLimitsDTO.maxNumberOfDataPipelines;
        }
        if ((n4 & 4) != 0) {
            nArray = dataPipelineBasedAutoscaleLimitsDTO.availableLimits;
        }
        if ((n4 & 8) != 0) {
            n2 = dataPipelineBasedAutoscaleLimitsDTO.currentNumberOfDataPipelines;
        }
        if ((n4 & 0x10) != 0) {
            n3 = dataPipelineBasedAutoscaleLimitsDTO.recommendedLimit;
        }
        return dataPipelineBasedAutoscaleLimitsDTO.copy(string, n, nArray, n2, n3);
    }

    @NotNull
    public String toString() {
        return "DataPipelineBasedAutoscaleLimitsDTO(id=" + this.id + ", maxNumberOfDataPipelines=" + this.maxNumberOfDataPipelines + ", availableLimits=" + Arrays.toString(this.availableLimits) + ", currentNumberOfDataPipelines=" + this.currentNumberOfDataPipelines + ", recommendedLimit=" + this.recommendedLimit + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + (this.maxNumberOfDataPipelines == null ? 0 : ((Object)this.maxNumberOfDataPipelines).hashCode());
        result2 = result2 * 31 + (this.availableLimits == null ? 0 : Arrays.hashCode(this.availableLimits));
        result2 = result2 * 31 + (this.currentNumberOfDataPipelines == null ? 0 : ((Object)this.currentNumberOfDataPipelines).hashCode());
        result2 = result2 * 31 + (this.recommendedLimit == null ? 0 : ((Object)this.recommendedLimit).hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataPipelineBasedAutoscaleLimitsDTO)) {
            return false;
        }
        DataPipelineBasedAutoscaleLimitsDTO dataPipelineBasedAutoscaleLimitsDTO = (DataPipelineBasedAutoscaleLimitsDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)dataPipelineBasedAutoscaleLimitsDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.maxNumberOfDataPipelines, (Object)dataPipelineBasedAutoscaleLimitsDTO.maxNumberOfDataPipelines)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.availableLimits, (Object)dataPipelineBasedAutoscaleLimitsDTO.availableLimits)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.currentNumberOfDataPipelines, (Object)dataPipelineBasedAutoscaleLimitsDTO.currentNumberOfDataPipelines)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.recommendedLimit, (Object)dataPipelineBasedAutoscaleLimitsDTO.recommendedLimit);
    }
}

