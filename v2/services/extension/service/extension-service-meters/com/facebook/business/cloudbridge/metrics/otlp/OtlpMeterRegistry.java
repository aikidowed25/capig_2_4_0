/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.MessageOrBuilder
 *  com.google.protobuf.util.JsonFormat
 *  io.micrometer.core.instrument.Clock
 *  io.micrometer.core.instrument.Counter
 *  io.micrometer.core.instrument.DistributionSummary
 *  io.micrometer.core.instrument.FunctionCounter
 *  io.micrometer.core.instrument.FunctionTimer
 *  io.micrometer.core.instrument.Gauge
 *  io.micrometer.core.instrument.LongTaskTimer
 *  io.micrometer.core.instrument.Measurement
 *  io.micrometer.core.instrument.Meter
 *  io.micrometer.core.instrument.Meter$Id
 *  io.micrometer.core.instrument.Meter$Type
 *  io.micrometer.core.instrument.MeterRegistry
 *  io.micrometer.core.instrument.Tag
 *  io.micrometer.core.instrument.TimeGauge
 *  io.micrometer.core.instrument.Timer
 *  io.micrometer.core.instrument.config.NamingConvention
 *  io.micrometer.core.instrument.distribution.CountAtBucket
 *  io.micrometer.core.instrument.distribution.DistributionStatisticConfig
 *  io.micrometer.core.instrument.distribution.HistogramSnapshot
 *  io.micrometer.core.instrument.distribution.HistogramSupport
 *  io.micrometer.core.instrument.distribution.ValueAtPercentile
 *  io.micrometer.core.instrument.distribution.pause.PauseDetector
 *  io.micrometer.core.instrument.internal.DefaultGauge
 *  io.micrometer.core.instrument.internal.DefaultMeter
 *  io.micrometer.core.instrument.push.PushMeterRegistry
 *  io.micrometer.core.instrument.push.PushRegistryConfig
 *  io.micrometer.core.instrument.util.MeterPartition
 *  io.micrometer.core.instrument.util.NamedThreadFactory
 *  io.micrometer.core.instrument.util.TimeUtils
 *  io.opentelemetry.proto.collector.metrics.v1.ExportMetricsServiceRequest
 *  io.opentelemetry.proto.common.v1.AnyValue
 *  io.opentelemetry.proto.common.v1.KeyValue
 *  io.opentelemetry.proto.metrics.v1.AggregationTemporality
 *  io.opentelemetry.proto.metrics.v1.Gauge
 *  io.opentelemetry.proto.metrics.v1.Gauge$Builder
 *  io.opentelemetry.proto.metrics.v1.Histogram
 *  io.opentelemetry.proto.metrics.v1.Histogram$Builder
 *  io.opentelemetry.proto.metrics.v1.HistogramDataPoint
 *  io.opentelemetry.proto.metrics.v1.HistogramDataPoint$Builder
 *  io.opentelemetry.proto.metrics.v1.Metric
 *  io.opentelemetry.proto.metrics.v1.Metric$Builder
 *  io.opentelemetry.proto.metrics.v1.NumberDataPoint
 *  io.opentelemetry.proto.metrics.v1.NumberDataPoint$Builder
 *  io.opentelemetry.proto.metrics.v1.ResourceMetrics
 *  io.opentelemetry.proto.metrics.v1.ScopeMetrics
 *  io.opentelemetry.proto.metrics.v1.Sum
 *  io.opentelemetry.proto.metrics.v1.Sum$Builder
 *  io.opentelemetry.proto.metrics.v1.Summary
 *  io.opentelemetry.proto.metrics.v1.SummaryDataPoint
 *  io.opentelemetry.proto.metrics.v1.SummaryDataPoint$Builder
 *  io.opentelemetry.proto.metrics.v1.SummaryDataPoint$ValueAtQuantile
 *  io.opentelemetry.proto.resource.v1.Resource
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.apache.commons.lang3.RandomStringUtils
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.core.sync.RequestBody
 *  software.amazon.awssdk.services.s3.S3Client
 *  software.amazon.awssdk.services.s3.model.PutObjectRequest$Builder
 */
package com.facebook.business.cloudbridge.metrics.otlp;

import com.facebook.business.cloudbridge.metrics.otlp.OtlpConfig;
import com.facebook.business.cloudbridge.metrics.otlp.OtlpCounter;
import com.facebook.business.cloudbridge.metrics.otlp.OtlpDistributionSummary;
import com.facebook.business.cloudbridge.metrics.otlp.OtlpFunctionCounter;
import com.facebook.business.cloudbridge.metrics.otlp.OtlpFunctionTimer;
import com.facebook.business.cloudbridge.metrics.otlp.OtlpLongTaskTimer;
import com.facebook.business.cloudbridge.metrics.otlp.OtlpMeterRegistry;
import com.facebook.business.cloudbridge.metrics.otlp.OtlpTimer;
import com.facebook.business.cloudbridge.metrics.otlp.StartTimeAwareMeter;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.util.JsonFormat;
import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.DistributionSummary;
import io.micrometer.core.instrument.FunctionCounter;
import io.micrometer.core.instrument.FunctionTimer;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.LongTaskTimer;
import io.micrometer.core.instrument.Measurement;
import io.micrometer.core.instrument.Meter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.TimeGauge;
import io.micrometer.core.instrument.Timer;
import io.micrometer.core.instrument.config.NamingConvention;
import io.micrometer.core.instrument.distribution.CountAtBucket;
import io.micrometer.core.instrument.distribution.DistributionStatisticConfig;
import io.micrometer.core.instrument.distribution.HistogramSnapshot;
import io.micrometer.core.instrument.distribution.HistogramSupport;
import io.micrometer.core.instrument.distribution.ValueAtPercentile;
import io.micrometer.core.instrument.distribution.pause.PauseDetector;
import io.micrometer.core.instrument.internal.DefaultGauge;
import io.micrometer.core.instrument.internal.DefaultMeter;
import io.micrometer.core.instrument.push.PushMeterRegistry;
import io.micrometer.core.instrument.push.PushRegistryConfig;
import io.micrometer.core.instrument.util.MeterPartition;
import io.micrometer.core.instrument.util.NamedThreadFactory;
import io.micrometer.core.instrument.util.TimeUtils;
import io.opentelemetry.proto.collector.metrics.v1.ExportMetricsServiceRequest;
import io.opentelemetry.proto.common.v1.AnyValue;
import io.opentelemetry.proto.common.v1.KeyValue;
import io.opentelemetry.proto.metrics.v1.AggregationTemporality;
import io.opentelemetry.proto.metrics.v1.Gauge;
import io.opentelemetry.proto.metrics.v1.Histogram;
import io.opentelemetry.proto.metrics.v1.HistogramDataPoint;
import io.opentelemetry.proto.metrics.v1.Metric;
import io.opentelemetry.proto.metrics.v1.NumberDataPoint;
import io.opentelemetry.proto.metrics.v1.ResourceMetrics;
import io.opentelemetry.proto.metrics.v1.ScopeMetrics;
import io.opentelemetry.proto.metrics.v1.Sum;
import io.opentelemetry.proto.metrics.v1.Summary;
import io.opentelemetry.proto.metrics.v1.SummaryDataPoint;
import io.opentelemetry.proto.resource.v1.Resource;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.function.DoubleSupplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToLongFunction;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.apache.commons.lang3.RandomStringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00dc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 U2\u00020\u0001:\u0001UB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00182\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0013H\u0014J \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001fH\u0014J5\u0010 \u001a\u00020!\"\b\b\u0000\u0010\"*\u00020#2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010$\u001a\u0002H\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H\"0&H\u0014\u00a2\u0006\u0002\u0010'JK\u0010(\u001a\u00020)\"\b\b\u0000\u0010\"*\u00020#2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010$\u001a\u0002H\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H\"0*2\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H\"0&2\u0006\u0010,\u001a\u00020\u000fH\u0014\u00a2\u0006\u0002\u0010-J3\u0010.\u001a\u00020/\"\u0004\b\u0000\u0010\"2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u0001H\"2\f\u00100\u001a\b\u0012\u0004\u0012\u0002H\"0&H\u0014\u00a2\u0006\u0002\u00101J\u0018\u00102\u001a\u0002032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\rH\u0014J&\u00104\u001a\u0002052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00106\u001a\u0002072\f\u00108\u001a\b\u0012\u0004\u0012\u0002090\u0015H\u0014J \u0010:\u001a\u00020;2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010<\u001a\u00020=H\u0014J\b\u0010>\u001a\u00020?H\u0014J\u000e\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020BJ\u000e\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u001aJ\u000e\u0010F\u001a\u00020D2\u0006\u0010G\u001a\u00020!J\u000e\u0010H\u001a\u00020D2\u0006\u0010I\u001a\u00020)J\u000e\u0010J\u001a\u00020D2\u0006\u0010K\u001a\u00020/J\u000e\u0010L\u001a\u00020D2\u0006\u0010M\u001a\u00020NJ\u0010\u0010O\u001a\u00020D2\u0006\u0010P\u001a\u000205H\u0002J\u0018\u0010Q\u001a\u00020D2\u0006\u0010P\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006V"}, d2={"Lcom/facebook/business/cloudbridge/metrics/otlp/OtlpMeterRegistry;", "Lio/micrometer/core/instrument/push/PushMeterRegistry;", "config", "Lcom/facebook/business/cloudbridge/metrics/otlp/OtlpConfig;", "clock", "Lio/micrometer/core/instrument/Clock;", "client", "Lsoftware/amazon/awssdk/services/s3/S3Client;", "(Lcom/facebook/business/cloudbridge/metrics/otlp/OtlpConfig;Lio/micrometer/core/instrument/Clock;Lsoftware/amazon/awssdk/services/s3/S3Client;)V", "resource", "Lio/opentelemetry/proto/resource/v1/Resource;", "s3Client", "defaultHistogramConfig", "Lio/micrometer/core/instrument/distribution/DistributionStatisticConfig;", "getBaseTimeUnit", "Ljava/util/concurrent/TimeUnit;", "getMetricBuilder", "Lio/opentelemetry/proto/metrics/v1/Metric$Builder;", "id", "Lio/micrometer/core/instrument/Meter$Id;", "getResourceAttributes", "", "Lio/opentelemetry/proto/common/v1/KeyValue;", "getTagsForId", "", "newCounter", "Lio/micrometer/core/instrument/Counter;", "newDistributionSummary", "Lio/micrometer/core/instrument/DistributionSummary;", "distributionStatisticConfig", "scale", "", "newFunctionCounter", "Lio/micrometer/core/instrument/FunctionCounter;", "T", "", "obj", "countFunction", "Ljava/util/function/ToDoubleFunction;", "(Lio/micrometer/core/instrument/Meter$Id;Ljava/lang/Object;Ljava/util/function/ToDoubleFunction;)Lio/micrometer/core/instrument/FunctionCounter;", "newFunctionTimer", "Lio/micrometer/core/instrument/FunctionTimer;", "Ljava/util/function/ToLongFunction;", "totalTimeFunction", "totalTimeFunctionUnit", "(Lio/micrometer/core/instrument/Meter$Id;Ljava/lang/Object;Ljava/util/function/ToLongFunction;Ljava/util/function/ToDoubleFunction;Ljava/util/concurrent/TimeUnit;)Lio/micrometer/core/instrument/FunctionTimer;", "newGauge", "Lio/micrometer/core/instrument/Gauge;", "valueFunction", "(Lio/micrometer/core/instrument/Meter$Id;Ljava/lang/Object;Ljava/util/function/ToDoubleFunction;)Lio/micrometer/core/instrument/Gauge;", "newLongTaskTimer", "Lio/micrometer/core/instrument/LongTaskTimer;", "newMeter", "Lio/micrometer/core/instrument/Meter;", "type", "Lio/micrometer/core/instrument/Meter$Type;", "measurements", "Lio/micrometer/core/instrument/Measurement;", "newTimer", "Lio/micrometer/core/instrument/Timer;", "pauseDetector", "Lio/micrometer/core/instrument/distribution/pause/PauseDetector;", "publish", "", "save", "data", "", "writeCounter", "Lio/opentelemetry/proto/metrics/v1/Metric;", "counter", "writeFunctionCounter", "functionCounter", "writeFunctionTimer", "functionTimer", "writeGauge", "gauge", "writeHistogramSupport", "histogramSupport", "Lio/micrometer/core/instrument/distribution/HistogramSupport;", "writeMeter", "meter", "writeSum", "Lcom/facebook/business/cloudbridge/metrics/otlp/StartTimeAwareMeter;", "count", "Ljava/util/function/DoubleSupplier;", "Companion", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
@SourceDebugExtension(value={"SMAP\nOtlpMeterRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OtlpMeterRegistry.kt\ncom/facebook/business/cloudbridge/metrics/otlp/OtlpMeterRegistry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,421:1\n1557#2:422\n1628#2,3:423\n1557#2:426\n1628#2,3:427\n*S KotlinDebug\n*F\n+ 1 OtlpMeterRegistry.kt\ncom/facebook/business/cloudbridge/metrics/otlp/OtlpMeterRegistry\n*L\n89#1:422\n89#1:423,3\n412#1:426\n412#1:427,3\n*E\n"})
public final class OtlpMeterRegistry
extends PushMeterRegistry {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final OtlpConfig config;
    @NotNull
    private final S3Client s3Client;
    @NotNull
    private final Resource resource;
    @NotNull
    private static final ThreadFactory DEFAULT_THREAD_FACTORY = (ThreadFactory)new NamedThreadFactory("otlp-metrics-publisher");
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public OtlpMeterRegistry(@NotNull OtlpConfig config, @NotNull Clock clock, @NotNull S3Client client) {
        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        Intrinsics.checkNotNullParameter((Object)client, (String)"client");
        super((PushRegistryConfig)config, clock);
        this.config = config;
        this.s3Client = client;
        Resource resource = Resource.newBuilder().addAllAttributes(this.getResourceAttributes()).build();
        Intrinsics.checkNotNullExpressionValue((Object)resource, (String)"build(...)");
        this.resource = resource;
        this.config().namingConvention(NamingConvention.dot);
        this.start(DEFAULT_THREAD_FACTORY);
    }

    public /* synthetic */ OtlpMeterRegistry(OtlpConfig otlpConfig, Clock clock, S3Client s3Client, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            Clock clock2 = Clock.SYSTEM;
            Intrinsics.checkNotNullExpressionValue((Object)clock2, (String)"SYSTEM");
            clock = clock2;
        }
        this(otlpConfig, clock, s3Client);
    }

    /*
     * WARNING - void declaration
     */
    protected void publish() {
        for (List batch : MeterPartition.partition((MeterRegistry)((MeterRegistry)this), (int)this.config.batchSize())) {
            void $this$mapTo$iv$iv;
            Intrinsics.checkNotNull((Object)batch);
            Iterable $this$map$iv = batch;
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void meter;
                Meter meter2 = (Meter)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                collection.add((Metric)meter.match(arg_0 -> OtlpMeterRegistry.publish$lambda$9$lambda$0(this, arg_0), arg_0 -> OtlpMeterRegistry.publish$lambda$9$lambda$1(this, arg_0), arg_0 -> OtlpMeterRegistry.publish$lambda$9$lambda$2(this, arg_0), arg_0 -> OtlpMeterRegistry.publish$lambda$9$lambda$3(this, arg_0), arg_0 -> OtlpMeterRegistry.publish$lambda$9$lambda$4(this, arg_0), arg_0 -> OtlpMeterRegistry.publish$lambda$9$lambda$5(this, arg_0), arg_0 -> OtlpMeterRegistry.publish$lambda$9$lambda$6(this, arg_0), arg_0 -> OtlpMeterRegistry.publish$lambda$9$lambda$7(this, arg_0), arg_0 -> OtlpMeterRegistry.publish$lambda$9$lambda$8(this, arg_0)));
            }
            List metrics = (List)destination$iv$iv;
            try {
                ScopeMetrics scopeMetrics = ScopeMetrics.newBuilder().addAllMetrics((Iterable)metrics).build();
                ResourceMetrics resourceMetrics = ResourceMetrics.newBuilder().setResource(this.resource).addScopeMetrics(scopeMetrics).build();
                ExportMetricsServiceRequest request = ExportMetricsServiceRequest.newBuilder().addResourceMetrics(resourceMetrics).build();
                this.save(JsonFormat.printer().print((MessageOrBuilder)request).toString());
            }
            catch (Throwable e) {
                logger.warn("Failed to publish metrics to OTLP receiver", e);
            }
        }
    }

    @NotNull
    protected <T> Gauge newGauge(@NotNull Meter.Id id, @Nullable T obj, @NotNull ToDoubleFunction<T> valueFunction) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(valueFunction, (String)"valueFunction");
        return (Gauge)new DefaultGauge(id, obj, valueFunction);
    }

    @NotNull
    protected Counter newCounter(@NotNull Meter.Id id) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Clock clock = this.clock;
        Intrinsics.checkNotNullExpressionValue((Object)clock, (String)"clock");
        return (Counter)new OtlpCounter(id, clock);
    }

    @NotNull
    protected Timer newTimer(@NotNull Meter.Id id, @NotNull DistributionStatisticConfig distributionStatisticConfig, @NotNull PauseDetector pauseDetector) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)distributionStatisticConfig, (String)"distributionStatisticConfig");
        Intrinsics.checkNotNullParameter((Object)pauseDetector, (String)"pauseDetector");
        Clock clock = this.clock;
        Intrinsics.checkNotNullExpressionValue((Object)clock, (String)"clock");
        return (Timer)new OtlpTimer(id, clock, distributionStatisticConfig, pauseDetector, this.getBaseTimeUnit());
    }

    @NotNull
    protected DistributionSummary newDistributionSummary(@NotNull Meter.Id id, @NotNull DistributionStatisticConfig distributionStatisticConfig, double scale) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)distributionStatisticConfig, (String)"distributionStatisticConfig");
        Clock clock = this.clock;
        Intrinsics.checkNotNullExpressionValue((Object)clock, (String)"clock");
        return (DistributionSummary)new OtlpDistributionSummary(id, clock, distributionStatisticConfig, scale);
    }

    @NotNull
    protected Meter newMeter(@NotNull Meter.Id id, @NotNull Meter.Type type, @NotNull Iterable<? extends Measurement> measurements) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter(measurements, (String)"measurements");
        return (Meter)new DefaultMeter(id, type, measurements);
    }

    @NotNull
    protected <T> FunctionTimer newFunctionTimer(@NotNull Meter.Id id, @NotNull T obj, @NotNull ToLongFunction<T> countFunction, @NotNull ToDoubleFunction<T> totalTimeFunction, @NotNull TimeUnit totalTimeFunctionUnit) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(obj, (String)"obj");
        Intrinsics.checkNotNullParameter(countFunction, (String)"countFunction");
        Intrinsics.checkNotNullParameter(totalTimeFunction, (String)"totalTimeFunction");
        Intrinsics.checkNotNullParameter((Object)((Object)totalTimeFunctionUnit), (String)"totalTimeFunctionUnit");
        TimeUnit timeUnit = this.getBaseTimeUnit();
        Clock clock = this.clock;
        Intrinsics.checkNotNullExpressionValue((Object)clock, (String)"clock");
        return (FunctionTimer)new OtlpFunctionTimer<T>(id, obj, countFunction, totalTimeFunction, totalTimeFunctionUnit, timeUnit, clock);
    }

    @NotNull
    protected <T> FunctionCounter newFunctionCounter(@NotNull Meter.Id id, @NotNull T obj, @NotNull ToDoubleFunction<T> countFunction) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(obj, (String)"obj");
        Intrinsics.checkNotNullParameter(countFunction, (String)"countFunction");
        Clock clock = this.clock;
        Intrinsics.checkNotNullExpressionValue((Object)clock, (String)"clock");
        return (FunctionCounter)new OtlpFunctionCounter<T>(id, obj, countFunction, clock);
    }

    public final void save(@NotNull String data) {
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        String timestamp = String.valueOf(LocalDateTime.now().toEpochSecond(ZoneOffset.UTC));
        String randomIndex = RandomStringUtils.secureStrong().nextAlphanumeric(8);
        String fileName = "metrics/" + timestamp + "-metrics-" + randomIndex + ".json";
        this.s3Client.putObject(arg_0 -> OtlpMeterRegistry.save$lambda$10(this, fileName, arg_0), RequestBody.fromString((String)data));
    }

    @NotNull
    protected LongTaskTimer newLongTaskTimer(@NotNull Meter.Id id, @NotNull DistributionStatisticConfig distributionStatisticConfig) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)distributionStatisticConfig, (String)"distributionStatisticConfig");
        Clock clock = this.clock;
        Intrinsics.checkNotNullExpressionValue((Object)clock, (String)"clock");
        return (LongTaskTimer)new OtlpLongTaskTimer(id, clock, this.getBaseTimeUnit(), distributionStatisticConfig);
    }

    @NotNull
    protected TimeUnit getBaseTimeUnit() {
        return TimeUnit.MILLISECONDS;
    }

    @NotNull
    protected DistributionStatisticConfig defaultHistogramConfig() {
        DistributionStatisticConfig distributionStatisticConfig = DistributionStatisticConfig.builder().expiry(this.config.step()).build().merge(DistributionStatisticConfig.DEFAULT);
        Intrinsics.checkNotNullExpressionValue((Object)distributionStatisticConfig, (String)"merge(...)");
        return distributionStatisticConfig;
    }

    private final Metric writeMeter(Meter meter) {
        Meter.Id id = meter.getId();
        Intrinsics.checkNotNullExpressionValue((Object)id, (String)"getId(...)");
        Metric metric = this.getMetricBuilder(id).build();
        Intrinsics.checkNotNullExpressionValue((Object)metric, (String)"build(...)");
        return metric;
    }

    @NotNull
    public final Metric writeGauge(@NotNull Gauge gauge) {
        Intrinsics.checkNotNullParameter((Object)gauge, (String)"gauge");
        Meter.Id id = gauge.getId();
        Intrinsics.checkNotNullExpressionValue((Object)id, (String)"getId(...)");
        Metric.Builder builder = this.getMetricBuilder(id);
        Gauge.Builder builder2 = io.opentelemetry.proto.metrics.v1.Gauge.newBuilder();
        NumberDataPoint.Builder builder3 = NumberDataPoint.newBuilder().setTimeUnixNano(TimeUnit.MILLISECONDS.toNanos(this.clock.wallTime())).setAsDouble(gauge.value());
        Meter.Id id2 = gauge.getId();
        Intrinsics.checkNotNullExpressionValue((Object)id2, (String)"getId(...)");
        Metric metric = builder.setGauge(builder2.addDataPoints(builder3.addAllAttributes((Iterable)this.getTagsForId(id2)).build())).build();
        Intrinsics.checkNotNullExpressionValue((Object)metric, (String)"build(...)");
        return metric;
    }

    @NotNull
    public final Metric writeCounter(@NotNull Counter counter) {
        Intrinsics.checkNotNullParameter((Object)counter, (String)"counter");
        return this.writeSum((StartTimeAwareMeter)counter, () -> OtlpMeterRegistry.writeCounter$lambda$11(counter));
    }

    @NotNull
    public final Metric writeFunctionCounter(@NotNull FunctionCounter functionCounter) {
        Intrinsics.checkNotNullParameter((Object)functionCounter, (String)"functionCounter");
        return this.writeSum((StartTimeAwareMeter)functionCounter, () -> OtlpMeterRegistry.writeFunctionCounter$lambda$12(functionCounter));
    }

    private final Metric writeSum(StartTimeAwareMeter meter, DoubleSupplier count) {
        Meter.Id id = meter.getId();
        Intrinsics.checkNotNullExpressionValue((Object)id, (String)"getId(...)");
        Metric.Builder builder = this.getMetricBuilder(id);
        Sum.Builder builder2 = Sum.newBuilder();
        NumberDataPoint.Builder builder3 = NumberDataPoint.newBuilder().setStartTimeUnixNano(meter.getStartTimeNanos()).setTimeUnixNano(TimeUnit.MILLISECONDS.toNanos(this.clock.wallTime())).setAsDouble(count.getAsDouble());
        Meter.Id id2 = meter.getId();
        Intrinsics.checkNotNullExpressionValue((Object)id2, (String)"getId(...)");
        Metric metric = builder.setSum(builder2.addDataPoints(builder3.addAllAttributes((Iterable)this.getTagsForId(id2)).build()).setIsMonotonic(true).setAggregationTemporality(AggregationTemporality.AGGREGATION_TEMPORALITY_CUMULATIVE).build()).build();
        Intrinsics.checkNotNullExpressionValue((Object)metric, (String)"build(...)");
        return metric;
    }

    @NotNull
    public final Metric writeHistogramSupport(@NotNull HistogramSupport histogramSupport) {
        Intrinsics.checkNotNullParameter((Object)histogramSupport, (String)"histogramSupport");
        Meter.Id id = histogramSupport.getId();
        Intrinsics.checkNotNullExpressionValue((Object)id, (String)"getId(...)");
        Metric.Builder metricBuilder = this.getMetricBuilder(id);
        boolean isTimeBased = histogramSupport instanceof Timer || histogramSupport instanceof LongTaskTimer;
        HistogramSnapshot histogramSnapshot = histogramSupport.takeSnapshot();
        Meter.Id id2 = histogramSupport.getId();
        Intrinsics.checkNotNullExpressionValue((Object)id2, (String)"getId(...)");
        List<KeyValue> tags = this.getTagsForId(id2);
        long startTimeNanos = ((StartTimeAwareMeter)histogramSupport).getStartTimeNanos();
        long wallTimeNanos = TimeUnit.MILLISECONDS.toNanos(this.clock.wallTime());
        double total = isTimeBased ? histogramSnapshot.total(this.getBaseTimeUnit()) : histogramSnapshot.total();
        long count = histogramSnapshot.count();
        ValueAtPercentile[] valueAtPercentileArray = histogramSnapshot.percentileValues();
        Intrinsics.checkNotNullExpressionValue((Object)valueAtPercentileArray, (String)"percentileValues(...)");
        if (!(((Object[])valueAtPercentileArray).length == 0)) {
            SummaryDataPoint.Builder summaryData = SummaryDataPoint.newBuilder().addAllAttributes((Iterable)tags).setStartTimeUnixNano(startTimeNanos).setTimeUnixNano(wallTimeNanos).setSum(total).setCount(count);
            ValueAtPercentile[] valueAtPercentileArray2 = histogramSnapshot.percentileValues();
            Intrinsics.checkNotNullExpressionValue((Object)valueAtPercentileArray2, (String)"percentileValues(...)");
            for (ValueAtPercentile percentile : valueAtPercentileArray2) {
                summaryData.addQuantileValues(SummaryDataPoint.ValueAtQuantile.newBuilder().setQuantile(percentile.percentile()).setValue(TimeUtils.convert((double)percentile.value(), (TimeUnit)TimeUnit.NANOSECONDS, (TimeUnit)this.getBaseTimeUnit())));
            }
            metricBuilder.setSummary(Summary.newBuilder().addDataPoints(summaryData));
            Metric metric = metricBuilder.build();
            Intrinsics.checkNotNullExpressionValue((Object)metric, (String)"build(...)");
            return metric;
        }
        HistogramDataPoint.Builder histogramDataPoint = HistogramDataPoint.newBuilder().addAllAttributes((Iterable)tags).setStartTimeUnixNano(startTimeNanos).setTimeUnixNano(wallTimeNanos).setSum(total).setCount(count);
        CountAtBucket[] countAtBucketArray = histogramSnapshot.histogramCounts();
        Intrinsics.checkNotNullExpressionValue((Object)countAtBucketArray, (String)"histogramCounts(...)");
        if (!(((Object[])countAtBucketArray).length == 0)) {
            CountAtBucket[] countAtBucketArray2 = histogramSnapshot.histogramCounts();
            Intrinsics.checkNotNullExpressionValue((Object)countAtBucketArray2, (String)"histogramCounts(...)");
            for (CountAtBucket countAtBucket : countAtBucketArray2) {
                histogramDataPoint.addExplicitBounds(isTimeBased ? countAtBucket.bucket(this.getBaseTimeUnit()) : countAtBucket.bucket());
                histogramDataPoint.addBucketCounts((long)countAtBucket.count());
            }
            metricBuilder.setHistogram(Histogram.newBuilder().setAggregationTemporality(AggregationTemporality.AGGREGATION_TEMPORALITY_CUMULATIVE).addDataPoints(histogramDataPoint));
            Metric metric = metricBuilder.build();
            Intrinsics.checkNotNullExpressionValue((Object)metric, (String)"build(...)");
            return metric;
        }
        Metric metric = metricBuilder.setHistogram(Histogram.newBuilder().setAggregationTemporality(AggregationTemporality.AGGREGATION_TEMPORALITY_CUMULATIVE).addDataPoints(histogramDataPoint)).build();
        Intrinsics.checkNotNullExpressionValue((Object)metric, (String)"build(...)");
        return metric;
    }

    @NotNull
    public final Metric writeFunctionTimer(@NotNull FunctionTimer functionTimer) {
        Intrinsics.checkNotNullParameter((Object)functionTimer, (String)"functionTimer");
        Meter.Id id = functionTimer.getId();
        Intrinsics.checkNotNullExpressionValue((Object)id, (String)"getId(...)");
        Metric.Builder builder = this.getMetricBuilder(id);
        Histogram.Builder builder2 = Histogram.newBuilder();
        HistogramDataPoint.Builder builder3 = HistogramDataPoint.newBuilder();
        Meter.Id id2 = functionTimer.getId();
        Intrinsics.checkNotNullExpressionValue((Object)id2, (String)"getId(...)");
        Metric metric = builder.setHistogram(builder2.addDataPoints(builder3.addAllAttributes((Iterable)this.getTagsForId(id2)).setStartTimeUnixNano(((StartTimeAwareMeter)functionTimer).getStartTimeNanos()).setTimeUnixNano(TimeUnit.MILLISECONDS.toNanos(this.clock.wallTime())).setSum(functionTimer.totalTime(this.getBaseTimeUnit())).setCount((long)functionTimer.count()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)metric, (String)"build(...)");
        return metric;
    }

    private final Metric.Builder getMetricBuilder(Meter.Id id) {
        Metric.Builder builder = Metric.newBuilder().setName(this.getConventionName(id));
        if (id.getBaseUnit() != null) {
            builder.setUnit(id.getBaseUnit());
        }
        if (id.getDescription() != null) {
            builder.setDescription(id.getDescription());
        }
        Intrinsics.checkNotNull((Object)builder);
        return builder;
    }

    /*
     * WARNING - void declaration
     */
    private final List<KeyValue> getTagsForId(Meter.Id id) {
        void $this$mapTo$iv$iv;
        List list = id.getTags();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getTags(...)");
        Iterable $this$map$iv = list;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void tag;
            Tag tag2 = (Tag)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(Companion.createKeyValue(tag.getKey(), tag.getValue()));
        }
        return (List)destination$iv$iv;
    }

    private final Iterable<KeyValue> getResourceAttributes() {
        List attributes = new ArrayList();
        attributes.add(Companion.createKeyValue("service.instance.id", this.config.containerID()));
        return attributes;
    }

    private static final Metric publish$lambda$9$lambda$0(OtlpMeterRegistry this$0, Gauge gauge) {
        Intrinsics.checkNotNullParameter((Object)gauge, (String)"gauge");
        return this$0.writeGauge(gauge);
    }

    private static final Metric publish$lambda$9$lambda$1(OtlpMeterRegistry this$0, Counter counter) {
        Intrinsics.checkNotNullParameter((Object)counter, (String)"counter");
        return this$0.writeCounter(counter);
    }

    private static final Metric publish$lambda$9$lambda$2(OtlpMeterRegistry this$0, Timer histogramSupport) {
        Intrinsics.checkNotNullParameter((Object)histogramSupport, (String)"histogramSupport");
        return this$0.writeHistogramSupport((HistogramSupport)histogramSupport);
    }

    private static final Metric publish$lambda$9$lambda$3(OtlpMeterRegistry this$0, DistributionSummary histogramSupport) {
        Intrinsics.checkNotNullParameter((Object)histogramSupport, (String)"histogramSupport");
        return this$0.writeHistogramSupport((HistogramSupport)histogramSupport);
    }

    private static final Metric publish$lambda$9$lambda$4(OtlpMeterRegistry this$0, LongTaskTimer histogramSupport) {
        Intrinsics.checkNotNullParameter((Object)histogramSupport, (String)"histogramSupport");
        return this$0.writeHistogramSupport((HistogramSupport)histogramSupport);
    }

    private static final Metric publish$lambda$9$lambda$5(OtlpMeterRegistry this$0, TimeGauge gauge) {
        Intrinsics.checkNotNullParameter((Object)gauge, (String)"gauge");
        return this$0.writeGauge((Gauge)gauge);
    }

    private static final Metric publish$lambda$9$lambda$6(OtlpMeterRegistry this$0, FunctionCounter functionCounter) {
        Intrinsics.checkNotNullParameter((Object)functionCounter, (String)"functionCounter");
        return this$0.writeFunctionCounter(functionCounter);
    }

    private static final Metric publish$lambda$9$lambda$7(OtlpMeterRegistry this$0, FunctionTimer functionTimer) {
        Intrinsics.checkNotNullParameter((Object)functionTimer, (String)"functionTimer");
        return this$0.writeFunctionTimer(functionTimer);
    }

    private static final Metric publish$lambda$9$lambda$8(OtlpMeterRegistry this$0, Meter meters) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        return this$0.writeMeter(meters);
    }

    private static final void save$lambda$10(OtlpMeterRegistry this$0, String $fileName, PutObjectRequest.Builder builder) {
        builder.bucket(this$0.config.s3Bucket()).key($fileName);
    }

    private static final double writeCounter$lambda$11(Counter $counter) {
        return $counter.count();
    }

    private static final double writeFunctionCounter$lambda$12(FunctionCounter $functionCounter) {
        return $functionCounter.count();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/metrics/otlp/OtlpMeterRegistry$Companion;", "", "()V", "DEFAULT_THREAD_FACTORY", "Ljava/util/concurrent/ThreadFactory;", "logger", "Lmu/KLogger;", "createKeyValue", "Lio/opentelemetry/proto/common/v1/KeyValue;", "key", "", "value", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KeyValue createKeyValue(@Nullable String key, @Nullable String value) {
            KeyValue keyValue = KeyValue.newBuilder().setKey(key).setValue(AnyValue.newBuilder().setStringValue(value)).build();
            Intrinsics.checkNotNullExpressionValue((Object)keyValue, (String)"build(...)");
            return keyValue;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

