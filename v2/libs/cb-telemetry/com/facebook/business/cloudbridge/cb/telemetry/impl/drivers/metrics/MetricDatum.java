/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics;

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics.CloudMetric;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics.MetricDimension;
import io.vertx.core.json.JsonObject;
import java.math.BigDecimal;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/MetricDatum;", "", "count", "Ljava/math/BigDecimal;", "duration", "Ljava/time/Duration;", "metric", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/CloudMetric;", "(Ljava/math/BigDecimal;Ljava/time/Duration;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/CloudMetric;)V", "dimensionKey", "", "metricDatumKey", "unitKey", "valueKey", "addCount", "", "value", "", "addDuration", "serialize", "Lio/vertx/core/json/JsonObject;", "serializeCount", "serializeDuration", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class MetricDatum {
    @NotNull
    private final BigDecimal count;
    @NotNull
    private final Duration duration;
    @NotNull
    private final CloudMetric metric;
    @NotNull
    private final String valueKey;
    @NotNull
    private final String dimensionKey;
    @NotNull
    private final String metricDatumKey;
    @NotNull
    private final String unitKey;

    public MetricDatum(@NotNull BigDecimal count, @NotNull Duration duration, @NotNull CloudMetric metric2) {
        Intrinsics.checkNotNullParameter((Object)count, (String)"count");
        Intrinsics.checkNotNullParameter((Object)duration, (String)"duration");
        Intrinsics.checkNotNullParameter((Object)metric2, (String)"metric");
        this.count = count;
        this.duration = duration;
        this.metric = metric2;
        this.valueKey = "value";
        this.dimensionKey = "dimension";
        this.metricDatumKey = "metricDatum";
        this.unitKey = "unit";
    }

    public /* synthetic */ MetricDatum(BigDecimal bigDecimal, Duration duration, CloudMetric cloudMetric, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            BigDecimal bigDecimal2 = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue((Object)bigDecimal2, (String)"ZERO");
            bigDecimal = bigDecimal2;
        }
        if ((n & 2) != 0) {
            Duration duration2 = Duration.ZERO;
            Intrinsics.checkNotNullExpressionValue((Object)duration2, (String)"ZERO");
            duration = duration2;
        }
        this(bigDecimal, duration, cloudMetric);
    }

    public final void addCount(@NotNull BigDecimal value) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        if (MetricDimension.COUNT != this.metric.dimension()) {
            throw new UnsupportedOperationException("Could not add count to " + this.metric.identity());
        }
        this.count.add(value);
    }

    public final void addCount(long value) {
        BigDecimal bigDecimal = BigDecimal.valueOf(value);
        Intrinsics.checkNotNullExpressionValue((Object)bigDecimal, (String)"valueOf(...)");
        this.addCount(bigDecimal);
    }

    public final void addDuration(@NotNull Duration duration) {
        Intrinsics.checkNotNullParameter((Object)duration, (String)"duration");
        if (MetricDimension.DURATION != this.metric.dimension()) {
            throw new UnsupportedOperationException("Could not add duration to " + this.metric.identity());
        }
        this.duration.plus(duration);
    }

    @NotNull
    public final JsonObject serialize() {
        JsonObject obj = new JsonObject();
        if (MetricDimension.DURATION.equals((Object)this.metric.dimension())) {
            obj.put(this.metricDatumKey, (Object)this.serializeDuration());
        } else {
            obj.put(this.metricDatumKey, (Object)this.serializeCount());
        }
        return obj;
    }

    private final JsonObject serializeDuration() {
        JsonObject obj = new JsonObject();
        obj.put(this.dimensionKey, (Object)"DURATION");
        obj.put(this.valueKey, (Object)this.duration.toMillis());
        obj.put(this.unitKey, (Object)"MILLI_SECONDS");
        return obj;
    }

    private final JsonObject serializeCount() {
        JsonObject obj = new JsonObject();
        obj.put(this.dimensionKey, (Object)"COUNT");
        obj.put(this.valueKey, (Object)this.count);
        return obj;
    }
}

