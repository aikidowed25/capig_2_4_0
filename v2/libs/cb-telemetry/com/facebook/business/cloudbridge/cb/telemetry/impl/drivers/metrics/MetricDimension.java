/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/MetricDimension;", "", "(Ljava/lang/String;I)V", "COUNT", "DURATION", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class MetricDimension
extends Enum<MetricDimension> {
    public static final /* enum */ MetricDimension COUNT = new MetricDimension();
    public static final /* enum */ MetricDimension DURATION = new MetricDimension();
    private static final /* synthetic */ MetricDimension[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static MetricDimension[] values() {
        return (MetricDimension[])$VALUES.clone();
    }

    public static MetricDimension valueOf(String value) {
        return Enum.valueOf(MetricDimension.class, value);
    }

    @NotNull
    public static EnumEntries<MetricDimension> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = metricDimensionArray = new MetricDimension[]{MetricDimension.COUNT, MetricDimension.DURATION};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

