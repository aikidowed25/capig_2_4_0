/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricDimension;", "", "(Ljava/lang/String;I)V", "INSTANCE", "TENANT", "DATASET", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
public final class CloudbridgeMetricDimension
extends Enum<CloudbridgeMetricDimension> {
    public static final /* enum */ CloudbridgeMetricDimension INSTANCE = new CloudbridgeMetricDimension();
    public static final /* enum */ CloudbridgeMetricDimension TENANT = new CloudbridgeMetricDimension();
    public static final /* enum */ CloudbridgeMetricDimension DATASET = new CloudbridgeMetricDimension();
    private static final /* synthetic */ CloudbridgeMetricDimension[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static CloudbridgeMetricDimension[] values() {
        return (CloudbridgeMetricDimension[])$VALUES.clone();
    }

    public static CloudbridgeMetricDimension valueOf(String value) {
        return Enum.valueOf(CloudbridgeMetricDimension.class, value);
    }

    @NotNull
    public static EnumEntries<CloudbridgeMetricDimension> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = cloudbridgeMetricDimensionArray = new CloudbridgeMetricDimension[]{CloudbridgeMetricDimension.INSTANCE, CloudbridgeMetricDimension.TENANT, CloudbridgeMetricDimension.DATASET};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

