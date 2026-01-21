/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics;

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics.CloudMetric;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics.MetricDimension;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics.Platform;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/CloudMetricType;", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/CloudMetric;", "(Ljava/lang/String;I)V", "REQUEST_COUNT", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public abstract class CloudMetricType
extends Enum<CloudMetricType>
implements CloudMetric {
    public static final /* enum */ CloudMetricType REQUEST_COUNT = new REQUEST_COUNT("REQUEST_COUNT", 0);
    private static final /* synthetic */ CloudMetricType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private CloudMetricType() {
    }

    public static CloudMetricType[] values() {
        return (CloudMetricType[])$VALUES.clone();
    }

    public static CloudMetricType valueOf(String value) {
        return Enum.valueOf(CloudMetricType.class, value);
    }

    @NotNull
    public static EnumEntries<CloudMetricType> getEntries() {
        return $ENTRIES;
    }

    public /* synthetic */ CloudMetricType(String $enum$name, int $enum$ordinal, DefaultConstructorMarker $constructor_marker) {
        this();
    }

    static {
        $VALUES = cloudMetricTypeArray = new CloudMetricType[]{CloudMetricType.REQUEST_COUNT};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/CloudMetricType$REQUEST_COUNT;", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/CloudMetricType;", "dimension", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/MetricDimension;", "identity", "", "supportedPlatforms", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/Platform;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    static final class REQUEST_COUNT
    extends CloudMetricType {
        /*
         * WARNING - void declaration
         */
        REQUEST_COUNT() {
            void var1_1;
        }

        @Override
        @NotNull
        public MetricDimension dimension() {
            return MetricDimension.COUNT;
        }

        @Override
        @NotNull
        public String identity() {
            return "REQUEST_COUNT";
        }

        @Override
        @NotNull
        public Set<Platform> supportedPlatforms() {
            return SetsKt.setOf((Object)((Object)Platform.AWS));
        }
    }
}

