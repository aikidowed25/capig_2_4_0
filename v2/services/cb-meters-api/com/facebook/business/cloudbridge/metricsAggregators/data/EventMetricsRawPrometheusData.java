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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsRawPrometheusData;", "", "eventCountDataByPixelAndCategory", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;", "domainDataByPixelAndCategory", "timestampsData", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;)V", "getDomainDataByPixelAndCategory", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;", "getEventCountDataByPixelAndCategory", "getTimestampsData", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class EventMetricsRawPrometheusData {
    @NotNull
    private final RangeVectorResponse eventCountDataByPixelAndCategory;
    @NotNull
    private final RangeVectorResponse domainDataByPixelAndCategory;
    @NotNull
    private final RangeVectorResponse timestampsData;

    public EventMetricsRawPrometheusData(@NotNull RangeVectorResponse eventCountDataByPixelAndCategory, @NotNull RangeVectorResponse domainDataByPixelAndCategory, @NotNull RangeVectorResponse timestampsData) {
        Intrinsics.checkNotNullParameter((Object)eventCountDataByPixelAndCategory, (String)"eventCountDataByPixelAndCategory");
        Intrinsics.checkNotNullParameter((Object)domainDataByPixelAndCategory, (String)"domainDataByPixelAndCategory");
        Intrinsics.checkNotNullParameter((Object)timestampsData, (String)"timestampsData");
        this.eventCountDataByPixelAndCategory = eventCountDataByPixelAndCategory;
        this.domainDataByPixelAndCategory = domainDataByPixelAndCategory;
        this.timestampsData = timestampsData;
    }

    @NotNull
    public final RangeVectorResponse getEventCountDataByPixelAndCategory() {
        return this.eventCountDataByPixelAndCategory;
    }

    @NotNull
    public final RangeVectorResponse getDomainDataByPixelAndCategory() {
        return this.domainDataByPixelAndCategory;
    }

    @NotNull
    public final RangeVectorResponse getTimestampsData() {
        return this.timestampsData;
    }

    @NotNull
    public final RangeVectorResponse component1() {
        return this.eventCountDataByPixelAndCategory;
    }

    @NotNull
    public final RangeVectorResponse component2() {
        return this.domainDataByPixelAndCategory;
    }

    @NotNull
    public final RangeVectorResponse component3() {
        return this.timestampsData;
    }

    @NotNull
    public final EventMetricsRawPrometheusData copy(@NotNull RangeVectorResponse eventCountDataByPixelAndCategory, @NotNull RangeVectorResponse domainDataByPixelAndCategory, @NotNull RangeVectorResponse timestampsData) {
        Intrinsics.checkNotNullParameter((Object)eventCountDataByPixelAndCategory, (String)"eventCountDataByPixelAndCategory");
        Intrinsics.checkNotNullParameter((Object)domainDataByPixelAndCategory, (String)"domainDataByPixelAndCategory");
        Intrinsics.checkNotNullParameter((Object)timestampsData, (String)"timestampsData");
        return new EventMetricsRawPrometheusData(eventCountDataByPixelAndCategory, domainDataByPixelAndCategory, timestampsData);
    }

    public static /* synthetic */ EventMetricsRawPrometheusData copy$default(EventMetricsRawPrometheusData eventMetricsRawPrometheusData, RangeVectorResponse rangeVectorResponse, RangeVectorResponse rangeVectorResponse2, RangeVectorResponse rangeVectorResponse3, int n, Object object) {
        if ((n & 1) != 0) {
            rangeVectorResponse = eventMetricsRawPrometheusData.eventCountDataByPixelAndCategory;
        }
        if ((n & 2) != 0) {
            rangeVectorResponse2 = eventMetricsRawPrometheusData.domainDataByPixelAndCategory;
        }
        if ((n & 4) != 0) {
            rangeVectorResponse3 = eventMetricsRawPrometheusData.timestampsData;
        }
        return eventMetricsRawPrometheusData.copy(rangeVectorResponse, rangeVectorResponse2, rangeVectorResponse3);
    }

    @NotNull
    public String toString() {
        return "EventMetricsRawPrometheusData(eventCountDataByPixelAndCategory=" + this.eventCountDataByPixelAndCategory + ", domainDataByPixelAndCategory=" + this.domainDataByPixelAndCategory + ", timestampsData=" + this.timestampsData + ")";
    }

    public int hashCode() {
        int result = this.eventCountDataByPixelAndCategory.hashCode();
        result = result * 31 + this.domainDataByPixelAndCategory.hashCode();
        result = result * 31 + this.timestampsData.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventMetricsRawPrometheusData)) {
            return false;
        }
        EventMetricsRawPrometheusData eventMetricsRawPrometheusData = (EventMetricsRawPrometheusData)other;
        if (!Intrinsics.areEqual((Object)this.eventCountDataByPixelAndCategory, (Object)eventMetricsRawPrometheusData.eventCountDataByPixelAndCategory)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domainDataByPixelAndCategory, (Object)eventMetricsRawPrometheusData.domainDataByPixelAndCategory)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.timestampsData, (Object)eventMetricsRawPrometheusData.timestampsData);
    }
}

