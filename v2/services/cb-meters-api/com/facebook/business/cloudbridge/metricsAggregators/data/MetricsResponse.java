/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.data;

import com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/MetricsResponse;", "", "promRangeVectorResponse", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;)V", "getPromRangeVectorResponse", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class MetricsResponse {
    @Nullable
    private final RangeVectorResponse promRangeVectorResponse;

    public MetricsResponse(@Nullable RangeVectorResponse promRangeVectorResponse) {
        this.promRangeVectorResponse = promRangeVectorResponse;
    }

    @Nullable
    public final RangeVectorResponse getPromRangeVectorResponse() {
        return this.promRangeVectorResponse;
    }

    @Nullable
    public final RangeVectorResponse component1() {
        return this.promRangeVectorResponse;
    }

    @NotNull
    public final MetricsResponse copy(@Nullable RangeVectorResponse promRangeVectorResponse) {
        return new MetricsResponse(promRangeVectorResponse);
    }

    public static /* synthetic */ MetricsResponse copy$default(MetricsResponse metricsResponse, RangeVectorResponse rangeVectorResponse, int n, Object object) {
        if ((n & 1) != 0) {
            rangeVectorResponse = metricsResponse.promRangeVectorResponse;
        }
        return metricsResponse.copy(rangeVectorResponse);
    }

    @NotNull
    public String toString() {
        return "MetricsResponse(promRangeVectorResponse=" + this.promRangeVectorResponse + ")";
    }

    public int hashCode() {
        return this.promRangeVectorResponse == null ? 0 : this.promRangeVectorResponse.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricsResponse)) {
            return false;
        }
        MetricsResponse metricsResponse = (MetricsResponse)other;
        return Intrinsics.areEqual((Object)this.promRangeVectorResponse, (Object)metricsResponse.promRangeVectorResponse);
    }
}

