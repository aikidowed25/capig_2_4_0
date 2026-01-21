/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator$DefaultImpls
 *  com.facebook.business.cloudbridge.metricsAggregators.data.DataSetUsageSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EndpointMetricsSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsRawPrometheusData
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.HeadlessAPISnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.MetricsResponse
 *  com.facebook.business.cloudbridge.metricsAggregators.data.PipelineUsageData$DataDestUsageData
 *  com.facebook.business.cloudbridge.metricsAggregators.data.PipelineUsageData$DataSourceUsageData
 *  com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse
 *  com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse$Data$Result
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryAhpSourceAndDestinationSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryDomainSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventBreakdownSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventCountSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryPublishErrorCodeSnapshot
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainMetricsConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventNameCounterMetricsConfig
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Deferred
 *  kotlinx.coroutines.TimeoutKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.prometheus;

import com.facebook.business.cloudbridge.eventMetrics.EventMetricsService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.DataSetUsageSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.EndpointMetricsSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsRawPrometheusData;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.HeadlessAPISnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.MetricsResponse;
import com.facebook.business.cloudbridge.metricsAggregators.data.PipelineUsageData;
import com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryAhpSourceAndDestinationSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryDomainSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventBreakdownSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventCountSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryPublishErrorCodeSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.PrometheusMetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.queries.PrometheusQueries;
import com.facebook.business.cloudbridge.metricsAggregators.utils.MetricsUtils;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainMetricsConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventNameCounterMetricsConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.TimeoutKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00ec\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 u2\u00020\u0001:\u0003uvwB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J*\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0017J6\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001d0\u0019H\u0002J$\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0082@\u00a2\u0006\u0002\u0010$J*\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00192\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010(JR\u0010)\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a0\u00190\u00192\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150#2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150#2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010+J,\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@\u00a2\u0006\u0002\u00102J,\u00103\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@\u00a2\u0006\u0002\u00102J,\u00105\u001a\u0002062\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@\u00a2\u0006\u0002\u00102J,\u00108\u001a\u00020/2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001d2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0096@\u00a2\u0006\u0002\u00109J8\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001d0\u00192\u0006\u0010.\u001a\u00020!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150#2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0002J \u0010;\u001a\u00020<2\u0006\u0010&\u001a\u00020\u00102\b\u0010=\u001a\u0004\u0018\u00010\u0015H\u0096@\u00a2\u0006\u0002\u0010>J6\u0010?\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150#2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150#2\b\u0010@\u001a\u0004\u0018\u00010!H\u0016J*\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001d0\u00192\u0006\u0010.\u001a\u00020!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0002J4\u0010B\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150#2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150#2\u0006\u00100\u001a\u00020!H\u0002J.\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u00152\u0006\u0010F\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010GJ\u001e\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020K2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0002J,\u0010L\u001a\u00020I2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010MJ:\u0010N\u001a\u00020I2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010OJ8\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020I0\u00192\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010MJ\u001c\u0010Q\u001a\u00020I2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@\u00a2\u0006\u0002\u0010RJ,\u0010S\u001a\u00020K2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150#2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0002\u0010TJ$\u0010U\u001a\u00020\u001d2\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020\u000e0W2\u0006\u00100\u001a\u00020!H\u0002JB\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010.\u001a\u00020!2\b\u0010@\u001a\u0004\u0018\u00010!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150#2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0002J*\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010.\u001a\u00020!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0002J\u0016\u0010Z\u001a\u00020[2\u0006\u0010&\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\\J:\u0010]\u001a\u00020I2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0002\u0010OJ,\u0010^\u001a\u00020!2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150#2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0002\u0010TJ\u0016\u0010_\u001a\u00020/2\u0006\u0010'\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010`J,\u0010a\u001a\u00020b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150#2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010TJ:\u0010c\u001a\u00020d2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010OJ,\u0010f\u001a\u00020g2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010MJ,\u0010h\u001a\u00020i2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@\u00a2\u0006\u0002\u00102J,\u0010j\u001a\u00020k2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010MJR\u0010l\u001a\u00020m2\u0018\u0010n\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00192\u0018\u0010o\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00192\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010pJ\u0018\u0010q\u001a\u00020r2\b\u0010s\u001a\u0004\u0018\u00010\u0015H\u0096@\u00a2\u0006\u0002\u0010tR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006x"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/PrometheusMetricsAggregator;", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "counter", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "prometheusQueries", "Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/queries/PrometheusQueries;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "eventMetricsService", "Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsService;", "(Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/queries/PrometheusQueries;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsService;)V", "metricsUtil", "Lcom/facebook/business/cloudbridge/metricsAggregators/utils/MetricsUtils;", "checkMaxNumberOfIDs", "", "size", "", "collectEventData", "Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/PrometheusMetricsAggregator$EventData;", "pixelIDs", "", "", "tenantIDs", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createEventBreakdown", "", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "eventNames", "eventCounts", "", "fetchAllEventCounts", "Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/PrometheusMetricsAggregator$EventCounts;", "metricsFromProm", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;", "pixelIDSet", "", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCloudbridgeMetrics", "timeWindowMins", "queryTimestamp", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCountsByPixelsAndCategories", "categories", "(Ljava/util/Set;Ljava/util/Set;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchDataDestUsage", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/PipelineUsageData$DataDestUsageData;", "data", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/MetricsResponse;", "timeStampData", "dataDestIDs", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/MetricsResponse;Lcom/facebook/business/cloudbridge/metricsAggregators/data/MetricsResponse;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchDataSetUsage", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/DataSetUsageSnapshot;", "fetchDataSourceUsage", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/PipelineUsageData$DataSourceUsageData;", "dataSourceIDs", "fetchDataUsage", "(IJLjava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchDomainsBreakdown", "fetchEndpointMetrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EndpointMetricsSnapshot;", "type", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventCount", "timestamps", "fetchEventCountByCategory", "fetchEventCountByFilter", "fetchEventDataFromKey", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventDataSnapshot;", "id", "key", "(Ljava/lang/String;Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventMetricSnapshotInternal", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSnapshot;", "eventMetricsRawPrometheusData", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsRawPrometheusData;", "fetchEventMetrics", "(Ljava/util/List;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventMetricsForUI", "(Ljava/util/List;Ljava/util/List;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventMetricsPerPixel", "fetchEventMetricsPlaceholder", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventMetricsRawPrometheusData", "(Ljava/util/Set;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventMetricsTimestampByFilter", "filteringFunction", "Lkotlin/Function1;", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data$Result;", "fetchEventsBreakdown", "fetchHeadlessAPIMetrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/HeadlessAPISnapshot;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchLiteEventMetrics", "fetchLiteEventMetricsRawPrometheusData", "fetchRawLatestTimestampDataExternal", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchTelemetryDomainSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryDomainSnapshot;", "fetchTelemetryEventBreakdownSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryEventBreakdownSnapshot;", "events", "fetchTelemetryEventCountSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryEventCountSnapshot;", "fetchTelemetryEventSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryEventSnapshot;", "fetchTelemetryPublishErrorCodeSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryPublishErrorCodeSnapshot;", "fetchTelemetrySourceAndDestinationSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryAhpSourceAndDestinationSnapshot;", "sourcesList", "destinationList", "(Ljava/util/Map;Ljava/util/Map;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeEvents", "", "pixelID", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "EventCounts", "EventData", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPrometheusMetricsAggregator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrometheusMetricsAggregator.kt\ncom/facebook/business/cloudbridge/metricsAggregators/prometheus/PrometheusMetricsAggregator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,1408:1\n1368#2:1409\n1454#2,2:1410\n1557#2:1412\n1628#2,2:1413\n1279#2,2:1415\n1293#2,4:1417\n1630#2:1421\n1456#2,3:1422\n1863#2,2:1425\n1246#2,4:1429\n1246#2,2:1435\n1246#2,4:1439\n1249#2:1443\n1246#2,4:1446\n1246#2,4:1452\n1246#2,4:1458\n1246#2,4:1464\n1246#2,4:1470\n1246#2,4:1476\n1863#2,2:1480\n462#3:1427\n412#3:1428\n462#3:1433\n412#3:1434\n477#3:1437\n423#3:1438\n462#3:1444\n412#3:1445\n477#3:1450\n423#3:1451\n462#3:1456\n412#3:1457\n477#3:1462\n423#3:1463\n477#3:1468\n423#3:1469\n477#3:1474\n423#3:1475\n662#4:1482\n743#4,4:1483\n*S KotlinDebug\n*F\n+ 1 PrometheusMetricsAggregator.kt\ncom/facebook/business/cloudbridge/metricsAggregators/prometheus/PrometheusMetricsAggregator\n*L\n84#1:1409\n84#1:1410,2\n93#1:1412\n93#1:1413,2\n95#1:1415,2\n95#1:1417,4\n93#1:1421\n84#1:1422,3\n375#1:1425,2\n381#1:1429,4\n784#1:1435,2\n785#1:1439,4\n784#1:1443\n1271#1:1446,4\n1272#1:1452,4\n1284#1:1458,4\n1285#1:1464,4\n1298#1:1470,4\n1310#1:1476,4\n1373#1:1480,2\n381#1:1427\n381#1:1428\n784#1:1433\n784#1:1434\n785#1:1437\n785#1:1438\n1271#1:1444\n1271#1:1445\n1272#1:1450\n1272#1:1451\n1284#1:1456\n1284#1:1457\n1285#1:1462\n1285#1:1463\n1298#1:1468\n1298#1:1469\n1310#1:1474\n1310#1:1475\n1400#1:1482\n1400#1:1483,4\n*E\n"})
public final class PrometheusMetricsAggregator
implements MetricsAggregator {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Counters counter;
    @NotNull
    private final PrometheusQueries prometheusQueries;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final EventMetricsService eventMetricsService;
    @NotNull
    private final MetricsUtils metricsUtil;
    @NotNull
    private static final String[] CAPIG_ENDPOINTS = Counters.Companion.getCAPIG_ENDPOINTS();
    @NotNull
    private static final String[] HUB_MT_ENDPOINTS = Counters.Companion.getHUB_MT_ENDPOINTS();
    @NotNull
    private static final String[] PRODUCER_ENDPOINTS = Counters.Companion.getPRODUCER_ENDPOINTS();
    public static final long PROM_UI_QUERY_TIMEOUT_MS = 40000L;
    public static final int MAX_NUMBER_OF_PIXELS_IN_QUERY = 20;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public PrometheusMetricsAggregator(@NotNull Counters counter, @NotNull PrometheusQueries prometheusQueries, @NotNull ClusterMetadata clusterMetadata, @NotNull EventMetricsService eventMetricsService) {
        Intrinsics.checkNotNullParameter((Object)counter, (String)"counter");
        Intrinsics.checkNotNullParameter((Object)prometheusQueries, (String)"prometheusQueries");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)eventMetricsService, (String)"eventMetricsService");
        this.counter = counter;
        this.prometheusQueries = prometheusQueries;
        this.clusterMetadata = clusterMetadata;
        this.eventMetricsService = eventMetricsService;
        this.metricsUtil = new MetricsUtils(this.counter);
    }

    @Nullable
    public Object removeEvents(@Nullable String pixelID, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.prometheusQueries.removeEvents(pixelID, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object fetchCountsByPixelsAndCategories(@NotNull Set<String> var1_1, @NotNull Set<String> var2_2, int var3_3, long var4_4, @NotNull Continuation<? super Map<String, ? extends Map<String, EventCounter>>> $completion) {
        if (!($completion instanceof fetchCountsByPixelsAndCategories.1)) ** GOTO lbl-1000
        var46_6 = $completion;
        if ((var46_6.label & -2147483648) != 0) {
            var46_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                /* synthetic */ Object result;
                final /* synthetic */ PrometheusMetricsAggregator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchCountsByPixelsAndCategories(null, null, 0, 0L, (Continuation<? super Map<String, ? extends Map<String, EventCounter>>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var47_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (categories.size() > 19) {
                    throw new IllegalArgumentException("Too many categories in Prometheus query");
                }
                timeWindow = (int)timeWindowMins + "m";
                queryTime = String.valueOf((long)queryTimestamp);
                pixelChunks = CollectionsKt.chunked((Iterable)((Iterable)pixelIDs), (int)(20 - categories.size()));
                if (pixelChunks.size() > 6) {
                    throw new IllegalArgumentException("Too many PixelIDs in Prometheus query");
                }
                $this$flatMap$iv = pixelChunks;
                $i$f$flatMap = false;
                var13_14 = $this$flatMap$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$flatMapTo = false;
                var16_17 = $this$flatMapTo$iv$iv.iterator();
lbl25:
                // 2 sources

                while (var16_17.hasNext()) {
                    element$iv$iv = var16_17.next();
                    pixelGroup = (List)element$iv$iv;
                    $i$a$-flatMap-PrometheusMetricsAggregator$fetchCountsByPixelsAndCategories$mapChunks$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = categories;
                    $continuation.L$2 = timeWindow;
                    $continuation.L$3 = queryTime;
                    $continuation.L$4 = destination$iv$iv;
                    $continuation.L$5 = var16_17;
                    $continuation.L$6 = pixelGroup;
                    $continuation.label = 1;
                    v0 = this.prometheusQueries.fetchCountsByPixelsAndCategories(categories, CollectionsKt.toSet((Iterable)pixelGroup), (String)timeWindow, queryTime, (Continuation<? super RangeVectorResponse>)$continuation);
                    if (v0 == var47_8) {
                        return var47_8;
                    }
                    ** GOTO lbl55
                }
                break;
            }
            case 1: {
                $i$f$flatMap = false;
                $i$f$flatMapTo = false;
                $i$a$-flatMap-PrometheusMetricsAggregator$fetchCountsByPixelsAndCategories$mapChunks$1 = false;
                pixelGroup = (List)$continuation.L$6;
                var16_17 = (Iterator<T>)$continuation.L$5;
                destination$iv$iv = (Collection)$continuation.L$4;
                queryTime = (String)$continuation.L$3;
                timeWindow = (String)$continuation.L$2;
                categories = (Set)$continuation.L$1;
                this = (PrometheusMetricsAggregator)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl55:
                // 2 sources

                vectorResponse = (RangeVectorResponse)v0;
                $this$map$iv = pixelGroup;
                $i$f$map = false;
                var23_24 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var28_29 = (String)item$iv$iv;
                    var29_30 = destination$iv$iv;
                    $i$a$-map-PrometheusMetricsAggregator$fetchCountsByPixelsAndCategories$mapChunks$1$1 = false;
                    var31_32 = categories;
                    var32_33 = pixelId;
                    $i$f$associateWith = false;
                    result$iv = new LinkedHashMap<K, V>(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
                    $this$associateWithTo$iv$iv = $this$associateWith$iv;
                    $i$f$associateWithTo = false;
                    for (T element$iv$iv : $this$associateWithTo$iv$iv) {
                        var39_40 = (String)element$iv$iv;
                        var40_41 = element$iv$iv;
                        var41_42 = result$iv;
                        $i$a$-associateWith-PrometheusMetricsAggregator$fetchCountsByPixelsAndCategories$mapChunks$1$1$1 = false;
                        var43_44 = MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this, (RangeVectorResponse)vectorResponse, (Set)SetsKt.setOf((Object)category), (Set)SetsKt.setOf((Object)pixelId), null, (int)8, null);
                        var41_42.put(var40_41, var43_44);
                    }
                    var29_30.add(TuplesKt.to((Object)var32_33, (Object)result$iv));
                }
                list$iv$iv = (List)destination$iv$iv;
                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                ** GOTO lbl25
            }
        }
        mapChunks = (List)destination$iv$iv;
        return MapsKt.toMap((Iterable)mapChunks);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object fetchDataUsage(int var1_1, long var2_2, @NotNull Set<String> var4_3, @NotNull Continuation<? super MetricsResponse> $completion) {
        if (!($completion instanceof fetchDataUsage.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PrometheusMetricsAggregator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchDataUsage(0, 0L, null, (Continuation<? super MetricsResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                timeWindow = (int)timeWindowMins + "m";
                queryTime = String.valueOf((long)queryTimestamp);
                $continuation.label = 1;
                v0 = this.prometheusQueries.fetchDataUsage((Set<String>)categories, timeWindow, queryTime, (Continuation<? super RangeVectorResponse>)$continuation);
                if (v0 == var11_7) {
                    return var11_7;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                var10_10 = (RangeVectorResponse)v0;
                return new MetricsResponse(var10_10);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object fetchRawLatestTimestampDataExternal(long var1_1, @NotNull Continuation<? super MetricsResponse> $completion) {
        if (!($completion instanceof fetchRawLatestTimestampDataExternal.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PrometheusMetricsAggregator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchRawLatestTimestampDataExternal(0L, (Continuation<? super MetricsResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                queryTime = String.valueOf((long)queryTimestamp);
                $continuation.label = 1;
                v0 = this.prometheusQueries.fetchRawLatestTimestampData(queryTime, (Continuation<? super RangeVectorResponse>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl21
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl21:
                // 2 sources

                var7_7 = (RangeVectorResponse)v0;
                return new MetricsResponse(var7_7);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object fetchEventMetrics(@NotNull List<String> var1_1, int var2_2, long var3_3, @NotNull Continuation<? super EventMetricsSnapshot> $completion) {
        if (!($completion instanceof fetchEventMetrics.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ PrometheusMetricsAggregator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchEventMetrics(null, 0, 0L, (Continuation<? super EventMetricsSnapshot>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                pixelIDSet = CollectionsKt.toSet((Iterable)((Iterable)pixelIDs));
                var7_9 = this;
                $continuation.L$0 = pixelIDSet;
                $continuation.L$1 = var7_9;
                $continuation.label = 1;
                v0 = this.fetchEventMetricsRawPrometheusData(pixelIDSet, (int)timeWindowMins, (long)queryTimestamp, (Continuation<? super EventMetricsRawPrometheusData>)$continuation);
                if (v0 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                var7_9 = (PrometheusMetricsAggregator)$continuation.L$1;
                pixelIDSet = (Set)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                return var7_9.fetchEventMetricSnapshotInternal((EventMetricsRawPrometheusData)v0, pixelIDSet);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object fetchLiteEventMetrics(List<String> tenantIDs, List<String> pixelIDs, int timeWindowMins, long queryTimestamp, Continuation<? super EventMetricsSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventMetricsSnapshot>, Object>(pixelIDs, this, timeWindowMins, queryTimestamp, tenantIDs, null){
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            final /* synthetic */ List<String> $pixelIDs;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            final /* synthetic */ int $timeWindowMins;
            final /* synthetic */ long $queryTimestamp;
            final /* synthetic */ List<String> $tenantIDs;
            {
                this.$pixelIDs = $pixelIDs;
                this.this$0 = $receiver;
                this.$timeWindowMins = $timeWindowMins;
                this.$queryTimestamp = $queryTimestamp;
                this.$tenantIDs = $tenantIDs;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var29_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        pixelIDSet = CollectionsKt.toSet((Iterable)this.$pixelIDs);
                        this.L$0 = pixelIDSet;
                        this.label = 1;
                        v0 = PrometheusMetricsAggregator.access$fetchLiteEventMetricsRawPrometheusData(this.this$0, pixelIDSet, this.$timeWindowMins, this.$queryTimestamp, (Continuation)this);
                        if (v0 == var29_2) {
                            return var29_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        pixelIDSet = (Set)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        metricsFromProm = (RangeVectorResponse)v0;
                        this.L$0 = pixelIDSet;
                        this.L$1 = metricsFromProm;
                        this.label = 2;
                        v1 = PrometheusMetricsAggregator.access$collectEventData(this.this$0, this.$pixelIDs, this.$tenantIDs, (Continuation)this);
                        if (v1 == var29_2) {
                            return var29_2;
                        }
                        ** GOTO lbl29
                    }
                    case 2: {
                        metricsFromProm = (RangeVectorResponse)this.L$1;
                        pixelIDSet = (Set)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl29:
                        // 2 sources

                        var4_5 = (EventData)v1;
                        receivedEventNames = var4_5.component1();
                        sentEventNames = var4_5.component2();
                        domainNames = var4_5.component3();
                        receivedEventCount = var4_5.component4();
                        sentEventCount = var4_5.component5();
                        received = MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this.this$0, (RangeVectorResponse)metricsFromProm, (Set)SetsKt.setOf((Object)"received"), (Set)pixelIDSet, null, (int)8, null);
                        sent = MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this.this$0, (RangeVectorResponse)metricsFromProm, (Set)SetsKt.setOf((Object)"sent"), (Set)pixelIDSet, null, (int)8, null);
                        receivedBreakdown = PrometheusMetricsAggregator.access$createEventBreakdown(this.this$0, receivedEventNames, receivedEventCount);
                        sentBreakdown = PrometheusMetricsAggregator.access$createEventBreakdown(this.this$0, sentEventNames, sentEventCount);
                        errorsBreakdown = PrometheusMetricsAggregator.access$fetchEventsBreakdown(this.this$0, metricsFromProm, null, SetsKt.setOf((Object)"capi_response_error"), pixelIDSet);
                        this.L$0 = domainNames;
                        this.L$1 = received;
                        this.L$2 = sent;
                        this.L$3 = receivedBreakdown;
                        this.L$4 = sentBreakdown;
                        this.L$5 = errorsBreakdown;
                        this.label = 3;
                        v2 = PrometheusMetricsAggregator.access$fetchAllEventCounts(this.this$0, metricsFromProm, pixelIDSet, (Continuation)this);
                        if (v2 == var29_2) {
                            return var29_2;
                        }
                        ** GOTO lbl60
                    }
                    case 3: {
                        errorsBreakdown = (Map)this.L$5;
                        sentBreakdown = (Map)this.L$4;
                        receivedBreakdown = (Map)this.L$3;
                        sent = (EventCounter)this.L$2;
                        received = (EventCounter)this.L$1;
                        domainNames = (List)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl60:
                        // 2 sources

                        metrics = (EventCounts)v2;
                        $this$associateWith$iv = domainNames;
                        $i$f$associateWith = false;
                        result$iv = new LinkedHashMap<K, V>(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
                        $this$associateWithTo$iv$iv = $this$associateWith$iv;
                        $i$f$associateWithTo = false;
                        for (T element$iv$iv : $this$associateWithTo$iv$iv) {
                            (String)element$iv$iv;
                            var27_28 = element$iv$iv;
                            var26_27 = result$iv;
                            $i$a$-associateWith-PrometheusMetricsAggregator$fetchLiteEventMetrics$2$receivedDomainsBreakdown$1 = false;
                            var28_29 = Boxing.boxLong((long)0L);
                            var26_27.put(var27_28, var28_29);
                        }
                        receivedDomainsBreakdown = result$iv;
                        var17_17 = metrics.getErrors();
                        var18_19 = metrics.getAttempts();
                        var19_20 = metrics.getSuccess();
                        var20_21 = metrics.getKinesisSuccess();
                        var21_23 = metrics.getKinesisErrors();
                        var22_24 = metrics.getHttpPublishSuccess();
                        var23_25 = metrics.getHttpPublishError();
                        var24_31 = MapsKt.emptyMap();
                        return new EventMetricsSnapshot(received, receivedBreakdown, sent, sentBreakdown, var18_19, var19_20, var17_17, var20_21, var21_23, var22_24, var23_25, errorsBreakdown, receivedDomainsBreakdown, var24_31);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super EventMetricsSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    private final Object collectEventData(List<String> pixelIDs, List<String> tenantIDs, Continuation<? super EventData> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventData>, Object>(tenantIDs, this, pixelIDs, null){
            Object L$1;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ List<String> $tenantIDs;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            final /* synthetic */ List<String> $pixelIDs;
            {
                this.$tenantIDs = $tenantIDs;
                this.this$0 = $receiver;
                this.$pixelIDs = $pixelIDs;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var11_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        domainNamesDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object>(this.$tenantIDs, this.this$0, null){
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            int label;
                            final /* synthetic */ List<String> $tenantIDs;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            {
                                this.$tenantIDs = $tenantIDs;
                                this.this$0 = $receiver;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object var1_1) {
                                var31_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        var2_3 = this.$tenantIDs;
                                        var3_4 = this.this$0;
                                        $i$f$flatMap = false;
                                        var5_6 = $this$flatMap$iv;
                                        destination$iv$iv = new ArrayList<E>();
                                        $i$f$flatMapTo = false;
                                        var8_9 = $this$flatMapTo$iv$iv.iterator();
lbl12:
                                        // 2 sources

                                        while (var8_9.hasNext()) {
                                            element$iv$iv = var8_9.next();
                                            tenantId = (String)element$iv$iv;
                                            $i$a$-flatMap-PrometheusMetricsAggregator$collectEventData$2$domainNamesDeferred$1$1 = false;
                                            this.L$0 = var3_4;
                                            this.L$1 = destination$iv$iv;
                                            this.L$2 = var8_9;
                                            this.label = 1;
                                            v0 = PrometheusMetricsAggregator.access$getEventMetricsService$p(var3_4).getEventDomainForTenantId(tenantId, (Continuation)this);
                                            if (v0 == var31_2) {
                                                return var31_2;
                                            }
                                            ** GOTO lbl34
                                        }
                                        break;
                                    }
                                    case 1: {
                                        $i$f$flatMap = false;
                                        $i$f$flatMapTo = false;
                                        $i$a$-flatMap-PrometheusMetricsAggregator$collectEventData$2$domainNamesDeferred$1$1 = false;
                                        var8_9 = (Iterator<T>)this.L$2;
                                        destination$iv$iv = (Collection)this.L$1;
                                        var3_4 = (PrometheusMetricsAggregator)this.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = $result;
lbl34:
                                        // 2 sources

                                        $this$flatMap$iv = (Iterable)v0;
                                        $i$f$flatMap = false;
                                        var14_15 = $this$flatMap$iv;
                                        destination$iv$iv = new ArrayList<E>();
                                        $i$f$flatMapTo = false;
                                        for (T element$iv$iv : $this$flatMapTo$iv$iv) {
                                            it = (DomainMetricsConfig)element$iv$iv;
                                            $i$a$-flatMap-PrometheusMetricsAggregator$collectEventData$2$domainNamesDeferred$1$1$1 = false;
                                            $this$map$iv = it.getDomainNames();
                                            $i$f$map = false;
                                            var23_24 = $this$map$iv;
                                            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                            $i$f$mapTo = false;
                                            for (T item$iv$iv : $this$mapTo$iv$iv) {
                                                var28_29 = (String)item$iv$iv;
                                                var29_30 = destination$iv$iv;
                                                $i$a$-map-PrometheusMetricsAggregator$collectEventData$2$domainNamesDeferred$1$1$1$1 = false;
                                                var29_30.add(PrometheusMetricsAggregator.access$getCounter$p(var3_4).decode((String)name));
                                            }
                                            list$iv$iv = (List)destination$iv$iv;
                                            CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                                        }
                                        list$iv$iv = (List)destination$iv$iv;
                                        CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                                        ** GOTO lbl12
                                    }
                                }
                                return (List)destination$iv$iv;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super List<String>> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        receivedEventCountDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, Long>>, Object>(this.$pixelIDs, this.this$0, null){
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            int label;
                            final /* synthetic */ List<String> $pixelIDs;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            {
                                this.$pixelIDs = $pixelIDs;
                                this.this$0 = $receiver;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object var1_1) {
                                var30_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        var2_3 = this.$pixelIDs;
                                        initial$iv = new LinkedHashMap<K, V>();
                                        var4_5 = this.this$0;
                                        $i$f$fold = false;
                                        accumulator$iv = initial$iv;
                                        var7_8 = $this$fold$iv.iterator();
lbl11:
                                        // 2 sources

                                        while (var7_8.hasNext()) {
                                            element$iv = var7_8.next();
                                            var9_10 = (String)element$iv;
                                            result = accumulator$iv;
                                            $i$a$-fold-PrometheusMetricsAggregator$collectEventData$2$receivedEventCountDeferred$1$1 = false;
                                            this.L$0 = var4_5;
                                            this.L$1 = var7_8;
                                            this.L$2 = result;
                                            this.label = 1;
                                            v0 = PrometheusMetricsAggregator.access$getEventMetricsService$p(var4_5).getEventCounterForDataId((String)pixelId, (Continuation)this);
                                            if (v0 == var30_2) {
                                                return var30_2;
                                            }
                                            ** GOTO lbl33
                                        }
                                        break;
                                    }
                                    case 1: {
                                        $i$f$fold = false;
                                        $i$a$-fold-PrometheusMetricsAggregator$collectEventData$2$receivedEventCountDeferred$1$1 = false;
                                        result = (Map)this.L$2;
                                        var7_8 = (Iterator<T>)this.L$1;
                                        var4_5 = (PrometheusMetricsAggregator)this.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = $result;
lbl33:
                                        // 2 sources

                                        $this$forEach$iv = (Iterable)v0;
                                        $i$f$forEach = false;
                                        for (T element$iv : $this$forEach$iv) {
                                            eventCounter = (EventNameCounterMetricsConfig)element$iv;
                                            $i$a$-forEach-PrometheusMetricsAggregator$collectEventData$2$receivedEventCountDeferred$1$1$1 = false;
                                            $this$forEach$iv = eventCounter.getReceivedEventNameCounter();
                                            $i$f$forEach = false;
                                            var20_21 = $this$forEach$iv.entrySet().iterator();
                                            while (var20_21.hasNext()) {
                                                var22_23 = element$iv = var20_21.next();
                                                $i$a$-forEach-PrometheusMetricsAggregator$collectEventData$2$receivedEventCountDeferred$1$1$1$1 = false;
                                                key = (String)var22_23.getKey();
                                                value = ((Number)var22_23.getValue()).longValue();
                                                decodedKey = PrometheusMetricsAggregator.access$getCounter$p(var4_5).decode(key);
                                                var28_28 = result;
                                                v1 = (Long)result.get(decodedKey);
                                                var29_29 = Boxing.boxLong((long)((v1 != null ? v1 : 0L) + value));
                                                var28_28.put(decodedKey, var29_29);
                                            }
                                        }
                                        accumulator$iv = result;
                                        ** GOTO lbl11
                                    }
                                }
                                return accumulator$iv;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, Long>> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        sentEventCountDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, Long>>, Object>(this.$pixelIDs, this.this$0, null){
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            int label;
                            final /* synthetic */ List<String> $pixelIDs;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            {
                                this.$pixelIDs = $pixelIDs;
                                this.this$0 = $receiver;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object var1_1) {
                                var30_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        var2_3 = this.$pixelIDs;
                                        initial$iv = new LinkedHashMap<K, V>();
                                        var4_5 = this.this$0;
                                        $i$f$fold = false;
                                        accumulator$iv = initial$iv;
                                        var7_8 = $this$fold$iv.iterator();
lbl11:
                                        // 2 sources

                                        while (var7_8.hasNext()) {
                                            element$iv = var7_8.next();
                                            var9_10 = (String)element$iv;
                                            result = accumulator$iv;
                                            $i$a$-fold-PrometheusMetricsAggregator$collectEventData$2$sentEventCountDeferred$1$1 = false;
                                            this.L$0 = var4_5;
                                            this.L$1 = var7_8;
                                            this.L$2 = result;
                                            this.label = 1;
                                            v0 = PrometheusMetricsAggregator.access$getEventMetricsService$p(var4_5).getEventCounterForDataId((String)pixelId, (Continuation)this);
                                            if (v0 == var30_2) {
                                                return var30_2;
                                            }
                                            ** GOTO lbl33
                                        }
                                        break;
                                    }
                                    case 1: {
                                        $i$f$fold = false;
                                        $i$a$-fold-PrometheusMetricsAggregator$collectEventData$2$sentEventCountDeferred$1$1 = false;
                                        result = (Map)this.L$2;
                                        var7_8 = (Iterator<T>)this.L$1;
                                        var4_5 = (PrometheusMetricsAggregator)this.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = $result;
lbl33:
                                        // 2 sources

                                        $this$forEach$iv = (Iterable)v0;
                                        $i$f$forEach = false;
                                        for (T element$iv : $this$forEach$iv) {
                                            eventCounter = (EventNameCounterMetricsConfig)element$iv;
                                            $i$a$-forEach-PrometheusMetricsAggregator$collectEventData$2$sentEventCountDeferred$1$1$1 = false;
                                            $this$forEach$iv = eventCounter.getSentEventNameCounter();
                                            $i$f$forEach = false;
                                            var20_21 = $this$forEach$iv.entrySet().iterator();
                                            while (var20_21.hasNext()) {
                                                var22_23 = element$iv = var20_21.next();
                                                $i$a$-forEach-PrometheusMetricsAggregator$collectEventData$2$sentEventCountDeferred$1$1$1$1 = false;
                                                key = (String)var22_23.getKey();
                                                value = ((Number)var22_23.getValue()).longValue();
                                                decodedKey = PrometheusMetricsAggregator.access$getCounter$p(var4_5).decode(key);
                                                var28_28 = result;
                                                v1 = (Long)result.get(decodedKey);
                                                var29_29 = Boxing.boxLong((long)((v1 != null ? v1 : 0L) + value));
                                                var28_28.put(decodedKey, var29_29);
                                            }
                                        }
                                        accumulator$iv = result;
                                        ** GOTO lbl11
                                    }
                                }
                                return accumulator$iv;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, Long>> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        this.L$0 = receivedEventCountDeferred;
                        this.L$1 = sentEventCountDeferred;
                        this.label = 1;
                        v0 = domainNamesDeferred.await((Continuation)this);
                        if (v0 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl21
                    }
                    case 1: {
                        sentEventCountDeferred = (Deferred)this.L$1;
                        receivedEventCountDeferred = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl21:
                        // 2 sources

                        domainNames = (List)v0;
                        this.L$0 = sentEventCountDeferred;
                        this.L$1 = domainNames;
                        this.label = 2;
                        v1 = receivedEventCountDeferred.await((Continuation)this);
                        if (v1 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl34
                    }
                    case 2: {
                        domainNames = (List)this.L$1;
                        sentEventCountDeferred = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl34:
                        // 2 sources

                        receivedEventCount = (Map)v1;
                        this.L$0 = domainNames;
                        this.L$1 = receivedEventCount;
                        this.label = 3;
                        v2 = sentEventCountDeferred.await((Continuation)this);
                        if (v2 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl47
                    }
                    case 3: {
                        receivedEventCount = (Map)this.L$1;
                        domainNames = (List)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl47:
                        // 2 sources

                        sentEventCount = (Map)v2;
                        receivedEventNames = CollectionsKt.toList((Iterable)receivedEventCount.keySet());
                        sentEventNames = CollectionsKt.toList((Iterable)sentEventCount.keySet());
                        return new EventData(receivedEventNames, sentEventNames, domainNames, receivedEventCount, sentEventCount);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super EventData> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchEventDataFromKey(@NotNull String id, @NotNull String key, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super EventDataSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventDataSnapshot>, Object>(this, key, id, timeWindowMins, queryTimestamp, null){
            Object L$1;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            final /* synthetic */ String $key;
            final /* synthetic */ String $id;
            final /* synthetic */ int $timeWindowMins;
            final /* synthetic */ long $queryTimestamp;
            {
                this.this$0 = $receiver;
                this.$key = $key;
                this.$id = $id;
                this.$timeWindowMins = $timeWindowMins;
                this.$queryTimestamp = $queryTimestamp;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var23_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        if (!PrometheusMetricsAggregator.access$getClusterMetadata$p(this.this$0).getLiteMetricsEnabled() || !Intrinsics.areEqual((Object)this.$key, (Object)"sent") && !Intrinsics.areEqual((Object)this.$key, (Object)"received")) break;
                        this.label = 1;
                        v0 = PrometheusMetricsAggregator.access$collectEventData(this.this$0, CollectionsKt.listOf((Object)this.$id), CollectionsKt.emptyList(), (Continuation)this);
                        if (v0 == var23_2) {
                            return var23_2;
                        }
                        ** GOTO lbl15
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl15:
                        // 2 sources

                        var3_4 = (EventData)v0;
                        receivedEventNames = var3_4.component1();
                        sentEventNames = var3_4.component2();
                        receivedEventCount = var3_4.component4();
                        sentEventCount = var3_4.component5();
                        if (Intrinsics.areEqual((Object)this.$key, (Object)"sent")) {
                            sentBreakdown = PrometheusMetricsAggregator.access$createEventBreakdown(this.this$0, sentEventNames, sentEventCount);
                            var12_17 = sentBreakdown.values();
                            var13_19 = 0L;
                            for (T var16_23 : var12_17) {
                                it = (EventCounter)var16_23;
                                var19_29 = var13_19;
                                $i$a$-sumOfLong-PrometheusMetricsAggregator$fetchEventDataFromKey$2$totalCount$1 = false;
                                var21_31 = it.getCount();
                                var13_19 = var19_29 + var21_31;
                            }
                            totalCount = var13_19;
                            v1 = new EventDataSnapshot(new EventCounter(totalCount, 0L, 2, null), sentBreakdown);
                        } else {
                            receivedBreakdown = PrometheusMetricsAggregator.access$createEventBreakdown(this.this$0, receivedEventNames, receivedEventCount);
                            var12_18 = receivedBreakdown.values();
                            var13_20 = 0L;
                            for (T var16_24 : var12_18) {
                                it = (EventCounter)var16_24;
                                var19_30 = var13_20;
                                $i$a$-sumOfLong-PrometheusMetricsAggregator$fetchEventDataFromKey$2$totalCount$2 = false;
                                var21_32 = it.getCount();
                                var13_20 = var19_30 + var21_32;
                            }
                            totalCount = var13_20;
                            v1 = new EventDataSnapshot(new EventCounter(totalCount, 0L, 2, null), receivedBreakdown);
                        }
                        return v1;
                    }
                }
                timeWindow = this.$timeWindowMins + "m";
                queryTime = String.valueOf(this.$queryTimestamp);
                dataSourceIdSet = SetsKt.setOf((Object)this.$id);
                categories = SetsKt.setOf((Object)this.$key);
                var8_36 = new Deferred[]{BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(this.this$0, (Set<String>)categories, (Set<String>)dataSourceIdSet, timeWindow, queryTime, null){
                    int label;
                    final /* synthetic */ PrometheusMetricsAggregator this$0;
                    final /* synthetic */ Set<String> $categories;
                    final /* synthetic */ Set<String> $dataSourceIdSet;
                    final /* synthetic */ String $timeWindow;
                    final /* synthetic */ String $queryTime;
                    {
                        this.this$0 = $receiver;
                        this.$categories = $categories;
                        this.$dataSourceIdSet = $dataSourceIdSet;
                        this.$timeWindow = $timeWindow;
                        this.$queryTime = $queryTime;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object object) {
                        Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                this.label = 1;
                                Object object3 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchEventDataByPixelsAndCategories(this.$categories, this.$dataSourceIdSet, this.$timeWindow, this.$queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                                if (object3 != object2) return object3;
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object3 = $result;
                                return object3;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)3, null), BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(this.this$0, queryTime, null){
                    int label;
                    final /* synthetic */ PrometheusMetricsAggregator this$0;
                    final /* synthetic */ String $queryTime;
                    {
                        this.this$0 = $receiver;
                        this.$queryTime = $queryTime;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object object) {
                        Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                this.label = 1;
                                Object object3 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchRawLatestTimestampData(this.$queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                                if (object3 != object2) return object3;
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object3 = $result;
                                return object3;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)3, null)};
                this.L$0 = dataSourceIdSet;
                this.L$1 = categories;
                this.label = 2;
                v2 = AwaitKt.awaitAll((Deferred[])var8_36, (Continuation)((Continuation)this));
                if (v2 == var23_2) {
                    return var23_2;
                }
                ** GOTO lbl64
                {
                    case 2: {
                        categories = (Set)this.L$1;
                        dataSourceIdSet = (Set)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl64:
                        // 2 sources

                        var7_13 = (List)v2;
                        eventData = (RangeVectorResponse)var7_13.get(0);
                        timestampsData = (RangeVectorResponse)var7_13.get(1);
                        eventCount = this.this$0.fetchEventCount(eventData, categories, dataSourceIdSet, timestampsData);
                        return new EventDataSnapshot(eventCount, PrometheusMetricsAggregator.access$fetchEventsBreakdown(this.this$0, eventData, timestampsData, categories, dataSourceIdSet));
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super EventDataSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    /*
     * WARNING - void declaration
     */
    private final Map<String, EventCounter> createEventBreakdown(List<String> eventNames, Map<String, Long> eventCounts) {
        void $this$mapValuesTo$iv$iv;
        Map map;
        Map $this$createEventBreakdown_u24lambda_u244 = map = MapsKt.toMutableMap(eventCounts);
        boolean $i$a$-apply-PrometheusMetricsAggregator$createEventBreakdown$22 = false;
        Iterable $this$forEach$iv = eventNames;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            String eventName = (String)element$iv;
            boolean bl = false;
            if ($this$createEventBreakdown_u24lambda_u244.containsKey(eventName)) continue;
            $this$createEventBreakdown_u24lambda_u244.put(eventName, 0L);
        }
        Map $this$mapValues$iv = map;
        boolean $i$f$mapValues = false;
        Map $i$a$-apply-PrometheusMetricsAggregator$createEventBreakdown$22 = $this$mapValues$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
        boolean $i$f$mapValuesTo = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void it;
            void it$iv$iv;
            Map.Entry entry = (Map.Entry)element$iv$iv$iv;
            Map map2 = destination$iv$iv;
            boolean bl = false;
            Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
            Object k = it$iv$iv.getKey();
            Map map3 = map2;
            boolean bl2 = false;
            EventCounter eventCounter = new EventCounter(((Number)it.getValue()).longValue(), 0L, 2, null);
            map3.put(k, eventCounter);
        }
        return destination$iv$iv;
    }

    private final Object fetchAllEventCounts(RangeVectorResponse metricsFromProm, Set<String> pixelIDSet, Continuation<? super EventCounts> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounts>, Object>(this, metricsFromProm, pixelIDSet, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            final /* synthetic */ RangeVectorResponse $metricsFromProm;
            final /* synthetic */ Set<String> $pixelIDSet;
            {
                this.this$0 = $receiver;
                this.$metricsFromProm = $metricsFromProm;
                this.$pixelIDSet = $pixelIDSet;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var24_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        successDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, this.$metricsFromProm, this.$pixelIDSet, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $metricsFromProm;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            {
                                this.this$0 = $receiver;
                                this.$metricsFromProm = $metricsFromProm;
                                this.$pixelIDSet = $pixelIDSet;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this.this$0, (RangeVectorResponse)this.$metricsFromProm, (Set)SetsKt.setOf((Object)"capi_publish_success"), this.$pixelIDSet, null, (int)8, null);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        attemptsDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, this.$metricsFromProm, this.$pixelIDSet, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $metricsFromProm;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            {
                                this.this$0 = $receiver;
                                this.$metricsFromProm = $metricsFromProm;
                                this.$pixelIDSet = $pixelIDSet;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        Object[] objectArray = new String[]{"capi_publish_success", "capi_response_error", "http_error"};
                                        return MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this.this$0, (RangeVectorResponse)this.$metricsFromProm, (Set)SetsKt.setOf((Object[])objectArray), this.$pixelIDSet, null, (int)8, null);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        errorsDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, this.$metricsFromProm, this.$pixelIDSet, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $metricsFromProm;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            {
                                this.this$0 = $receiver;
                                this.$metricsFromProm = $metricsFromProm;
                                this.$pixelIDSet = $pixelIDSet;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this.this$0, (RangeVectorResponse)this.$metricsFromProm, (Set)SetsKt.setOf((Object)"capi_response_error"), this.$pixelIDSet, null, (int)8, null);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        kinesisSuccessDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, this.$metricsFromProm, this.$pixelIDSet, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $metricsFromProm;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            {
                                this.this$0 = $receiver;
                                this.$metricsFromProm = $metricsFromProm;
                                this.$pixelIDSet = $pixelIDSet;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this.this$0, (RangeVectorResponse)this.$metricsFromProm, (Set)SetsKt.setOf((Object)"kinesis_publish_success"), this.$pixelIDSet, null, (int)8, null);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        kinesisErrorsDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, this.$metricsFromProm, this.$pixelIDSet, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $metricsFromProm;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            {
                                this.this$0 = $receiver;
                                this.$metricsFromProm = $metricsFromProm;
                                this.$pixelIDSet = $pixelIDSet;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this.this$0, (RangeVectorResponse)this.$metricsFromProm, (Set)SetsKt.setOf((Object)"kinesis_response_error"), this.$pixelIDSet, null, (int)8, null);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        httpPublishSuccessDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, this.$metricsFromProm, this.$pixelIDSet, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $metricsFromProm;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            {
                                this.this$0 = $receiver;
                                this.$metricsFromProm = $metricsFromProm;
                                this.$pixelIDSet = $pixelIDSet;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this.this$0, (RangeVectorResponse)this.$metricsFromProm, (Set)SetsKt.setOf((Object)"http_publish_success"), this.$pixelIDSet, null, (int)8, null);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        httpPublishErrorDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, this.$metricsFromProm, this.$pixelIDSet, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $metricsFromProm;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            {
                                this.this$0 = $receiver;
                                this.$metricsFromProm = $metricsFromProm;
                                this.$pixelIDSet = $pixelIDSet;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this.this$0, (RangeVectorResponse)this.$metricsFromProm, (Set)SetsKt.setOf((Object)"http_response_error"), this.$pixelIDSet, null, (int)8, null);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        this.L$0 = attemptsDeferred;
                        this.L$1 = errorsDeferred;
                        this.L$2 = kinesisSuccessDeferred;
                        this.L$3 = kinesisErrorsDeferred;
                        this.L$4 = httpPublishSuccessDeferred;
                        this.L$5 = httpPublishErrorDeferred;
                        this.label = 1;
                        v0 = successDeferred.await((Continuation)this);
                        if (v0 == var24_2) {
                            return var24_2;
                        }
                        ** GOTO lbl33
                    }
                    case 1: {
                        httpPublishErrorDeferred = (Deferred)this.L$5;
                        httpPublishSuccessDeferred = (Deferred)this.L$4;
                        kinesisErrorsDeferred = (Deferred)this.L$3;
                        kinesisSuccessDeferred = (Deferred)this.L$2;
                        errorsDeferred = (Deferred)this.L$1;
                        attemptsDeferred = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl33:
                        // 2 sources

                        var10_11 = (EventCounter)v0;
                        this.L$0 = errorsDeferred;
                        this.L$1 = kinesisSuccessDeferred;
                        this.L$2 = kinesisErrorsDeferred;
                        this.L$3 = httpPublishSuccessDeferred;
                        this.L$4 = httpPublishErrorDeferred;
                        this.L$5 = var10_11;
                        this.label = 2;
                        v1 = attemptsDeferred.await((Continuation)this);
                        if (v1 == var24_2) {
                            return var24_2;
                        }
                        ** GOTO lbl54
                    }
                    case 2: {
                        var10_11 = (EventCounter)this.L$5;
                        httpPublishErrorDeferred = (Deferred)this.L$4;
                        httpPublishSuccessDeferred = (Deferred)this.L$3;
                        kinesisErrorsDeferred = (Deferred)this.L$2;
                        kinesisSuccessDeferred = (Deferred)this.L$1;
                        errorsDeferred = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl54:
                        // 2 sources

                        var11_12 = (EventCounter)v1;
                        this.L$0 = kinesisSuccessDeferred;
                        this.L$1 = kinesisErrorsDeferred;
                        this.L$2 = httpPublishSuccessDeferred;
                        this.L$3 = httpPublishErrorDeferred;
                        this.L$4 = var10_11;
                        this.L$5 = var11_12;
                        this.label = 3;
                        v2 = errorsDeferred.await((Continuation)this);
                        if (v2 == var24_2) {
                            return var24_2;
                        }
                        ** GOTO lbl75
                    }
                    case 3: {
                        var11_12 = (EventCounter)this.L$5;
                        var10_11 = (EventCounter)this.L$4;
                        httpPublishErrorDeferred = (Deferred)this.L$3;
                        httpPublishSuccessDeferred = (Deferred)this.L$2;
                        kinesisErrorsDeferred = (Deferred)this.L$1;
                        kinesisSuccessDeferred = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl75:
                        // 2 sources

                        var12_13 = v2;
                        this.L$0 = kinesisErrorsDeferred;
                        this.L$1 = httpPublishSuccessDeferred;
                        this.L$2 = httpPublishErrorDeferred;
                        this.L$3 = var10_11;
                        this.L$4 = var11_12;
                        this.L$5 = var12_13;
                        this.label = 4;
                        v3 = kinesisSuccessDeferred.await((Continuation)this);
                        if (v3 == var24_2) {
                            return var24_2;
                        }
                        ** GOTO lbl96
                    }
                    case 4: {
                        var12_13 = (EventCounter)this.L$5;
                        var11_12 = (EventCounter)this.L$4;
                        var10_11 = (EventCounter)this.L$3;
                        httpPublishErrorDeferred = (Deferred)this.L$2;
                        httpPublishSuccessDeferred = (Deferred)this.L$1;
                        kinesisErrorsDeferred = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl96:
                        // 2 sources

                        var13_14 = v3;
                        this.L$0 = httpPublishSuccessDeferred;
                        this.L$1 = httpPublishErrorDeferred;
                        this.L$2 = var10_11;
                        this.L$3 = var11_12;
                        this.L$4 = var12_13;
                        this.L$5 = var13_14;
                        this.label = 5;
                        v4 = kinesisErrorsDeferred.await((Continuation)this);
                        if (v4 == var24_2) {
                            return var24_2;
                        }
                        ** GOTO lbl117
                    }
                    case 5: {
                        var13_14 = (EventCounter)this.L$5;
                        var12_13 = (EventCounter)this.L$4;
                        var11_12 = (EventCounter)this.L$3;
                        var10_11 = (EventCounter)this.L$2;
                        httpPublishErrorDeferred = (Deferred)this.L$1;
                        httpPublishSuccessDeferred = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl117:
                        // 2 sources

                        var14_15 = v4;
                        this.L$0 = httpPublishErrorDeferred;
                        this.L$1 = var10_11;
                        this.L$2 = var11_12;
                        this.L$3 = var12_13;
                        this.L$4 = var13_14;
                        this.L$5 = var14_15;
                        this.label = 6;
                        v5 = httpPublishSuccessDeferred.await((Continuation)this);
                        if (v5 == var24_2) {
                            return var24_2;
                        }
                        ** GOTO lbl138
                    }
                    case 6: {
                        var14_15 = (EventCounter)this.L$5;
                        var13_14 = (EventCounter)this.L$4;
                        var12_13 = (EventCounter)this.L$3;
                        var11_12 = (EventCounter)this.L$2;
                        var10_11 = (EventCounter)this.L$1;
                        httpPublishErrorDeferred = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl138:
                        // 2 sources

                        var15_16 = v5;
                        this.L$0 = var10_11;
                        this.L$1 = var11_12;
                        this.L$2 = var12_13;
                        this.L$3 = var13_14;
                        this.L$4 = var14_15;
                        this.L$5 = var15_16;
                        this.label = 7;
                        v6 = httpPublishErrorDeferred.await((Continuation)this);
                        if (v6 == var24_2) {
                            return var24_2;
                        }
                        ** GOTO lbl159
                    }
                    case 7: {
                        var15_16 = (EventCounter)this.L$5;
                        var14_15 = (EventCounter)this.L$4;
                        var13_14 = (EventCounter)this.L$3;
                        var12_13 = (EventCounter)this.L$2;
                        var11_12 = (EventCounter)this.L$1;
                        var10_11 = (EventCounter)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl159:
                        // 2 sources

                        var16_17 = v6;
                        var17_18 = (EventCounter)var16_17;
                        var18_19 = var15_16;
                        var19_20 = var14_15;
                        var20_21 = var13_14;
                        var21_22 = var12_13;
                        var22_23 = var11_12;
                        var23_24 = var10_11;
                        return new EventCounts(var23_24, var22_23, var21_22, var20_21, var19_20, var18_19, var17_18);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounts> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchEventMetricsForUI(@NotNull List<String> tenantIDs, @NotNull List<String> pixelIDs, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super EventMetricsSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventMetricsSnapshot>, Object>(this, pixelIDs, tenantIDs, timeWindowMins, queryTimestamp, null){
            int label;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            final /* synthetic */ List<String> $pixelIDs;
            final /* synthetic */ List<String> $tenantIDs;
            final /* synthetic */ int $timeWindowMins;
            final /* synthetic */ long $queryTimestamp;
            {
                this.this$0 = $receiver;
                this.$pixelIDs = $pixelIDs;
                this.$tenantIDs = $tenantIDs;
                this.$timeWindowMins = $timeWindowMins;
                this.$queryTimestamp = $queryTimestamp;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        if (PrometheusMetricsAggregator.access$checkMaxNumberOfIDs(this.this$0, this.$pixelIDs.size())) {
                            throw new IllegalArgumentException("Too many pixels or datasets in prometheus query");
                        }
                        this.label = 1;
                        Object object3 = TimeoutKt.withTimeout((long)40000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventMetricsSnapshot>, Object>(this.this$0, this.$tenantIDs, this.$pixelIDs, this.$timeWindowMins, this.$queryTimestamp, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ List<String> $tenantIDs;
                            final /* synthetic */ List<String> $pixelIDs;
                            final /* synthetic */ int $timeWindowMins;
                            final /* synthetic */ long $queryTimestamp;
                            {
                                this.this$0 = $receiver;
                                this.$tenantIDs = $tenantIDs;
                                this.$pixelIDs = $pixelIDs;
                                this.$timeWindowMins = $timeWindowMins;
                                this.$queryTimestamp = $queryTimestamp;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object var1_1) {
                                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        if (!PrometheusMetricsAggregator.access$getClusterMetadata$p(this.this$0).getLiteMetricsEnabled()) break;
                                        this.label = 1;
                                        v0 = PrometheusMetricsAggregator.access$fetchLiteEventMetrics(this.this$0, this.$tenantIDs, this.$pixelIDs, this.$timeWindowMins, this.$queryTimestamp, (Continuation)this);
                                        if (v0 == var2_2) {
                                            return var2_2;
                                        }
                                        ** GOTO lbl14
                                    }
                                    case 1: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = $result;
lbl14:
                                        // 2 sources

                                        v1 = (EventMetricsSnapshot)v0;
                                        ** GOTO lbl25
                                    }
                                }
                                this.label = 2;
                                v2 = this.this$0.fetchEventMetrics(this.$pixelIDs, this.$timeWindowMins, this.$queryTimestamp, (Continuation<? super EventMetricsSnapshot>)((Continuation)this));
                                if (v2 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl24
                                {
                                    case 2: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v2 = $result;
lbl24:
                                        // 2 sources

                                        v1 = (EventMetricsSnapshot)v2;
lbl25:
                                        // 2 sources

                                        return v1;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventMetricsSnapshot> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this));
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super EventMetricsSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchEventMetricsPlaceholder(@NotNull List<String> pixelIDs, @NotNull Continuation<? super EventMetricsSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventMetricsSnapshot>, Object>(null){
            int label;

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        EventCounter emptyEventCounter = new EventCounter(0L, 0L);
                        return new EventMetricsSnapshot(emptyEventCounter, MapsKt.emptyMap(), emptyEventCounter, MapsKt.emptyMap(), emptyEventCounter, emptyEventCounter, emptyEventCounter, emptyEventCounter, emptyEventCounter, emptyEventCounter, emptyEventCounter, MapsKt.emptyMap(), MapsKt.emptyMap(), MapsKt.emptyMap());
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super EventMetricsSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchDataSetUsage(@NotNull MetricsResponse data, @NotNull MetricsResponse timeStampData, @NotNull List<String> pixelIDs, @NotNull Continuation<? super DataSetUsageSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super DataSetUsageSnapshot>, Object>(pixelIDs, data, this, null){
            Object L$1;
            Object L$2;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ List<String> $pixelIDs;
            final /* synthetic */ MetricsResponse $data;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            {
                this.$pixelIDs = $pixelIDs;
                this.$data = $data;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var16_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        pixelIDSet = CollectionsKt.toSet((Iterable)this.$pixelIDs);
                        counterMetrics = this.$data.getPromRangeVectorResponse();
                        timeStampMetrics = this.$data.getPromRangeVectorResponse();
                        if (counterMetrics != null && timeStampMetrics != null) ** GOTO lbl12
                        v0 = new DataSetUsageSnapshot(new EventCounter(0L, 0L, 3, null), new EventCounter(0L, 0L, 3, null), new EventCounter(0L, 0L, 3, null));
                        ** GOTO lbl74
lbl12:
                        // 1 sources

                        received = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, counterMetrics, (Set<String>)pixelIDSet, timeStampMetrics, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                this.$timeStampMetrics = $timeStampMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventCountByFilter(this.this$0, this.$counterMetrics, SetsKt.setOf((Object)"received"), this.$pixelIDSet, this.$timeStampMetrics);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        sent = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, counterMetrics, (Set<String>)pixelIDSet, timeStampMetrics, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                this.$timeStampMetrics = $timeStampMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventCountByFilter(this.this$0, this.$counterMetrics, SetsKt.setOf((Object)"sent"), this.$pixelIDSet, this.$timeStampMetrics);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        errors = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, counterMetrics, (Set<String>)pixelIDSet, timeStampMetrics, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                this.$timeStampMetrics = $timeStampMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventCountByFilter(this.this$0, this.$counterMetrics, SetsKt.setOf((Object)"capi_response_error"), this.$pixelIDSet, this.$timeStampMetrics);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        var9_10 = new Deferred[]{received, sent, errors};
                        this.L$0 = received;
                        this.L$1 = sent;
                        this.L$2 = errors;
                        this.label = 1;
                        v1 = AwaitKt.awaitAll((Deferred[])var9_10, (Continuation)((Continuation)this));
                        if (v1 == var16_2) {
                            return var16_2;
                        }
                        ** GOTO lbl30
                    }
                    case 1: {
                        errors = (Deferred)this.L$2;
                        sent = (Deferred)this.L$1;
                        received = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl30:
                        // 2 sources

                        this.L$0 = sent;
                        this.L$1 = errors;
                        this.L$2 = null;
                        this.label = 2;
                        v2 = received.await((Continuation)this);
                        if (v2 == var16_2) {
                            return var16_2;
                        }
                        ** GOTO lbl43
                    }
                    case 2: {
                        errors = (Deferred)this.L$1;
                        sent = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl43:
                        // 2 sources

                        var10_11 = (EventCounter)v2;
                        this.L$0 = errors;
                        this.L$1 = var10_11;
                        this.label = 3;
                        v3 = sent.await((Continuation)this);
                        if (v3 == var16_2) {
                            return var16_2;
                        }
                        ** GOTO lbl56
                    }
                    case 3: {
                        var10_11 = (EventCounter)this.L$1;
                        errors = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl56:
                        // 2 sources

                        var11_12 = (EventCounter)v3;
                        this.L$0 = var10_11;
                        this.L$1 = var11_12;
                        this.label = 4;
                        v4 = errors.await((Continuation)this);
                        if (v4 == var16_2) {
                            return var16_2;
                        }
                        ** GOTO lbl69
                    }
                    case 4: {
                        var11_12 = (EventCounter)this.L$1;
                        var10_11 = (EventCounter)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl69:
                        // 2 sources

                        var12_13 = v4;
                        var13_14 = (EventCounter)var12_13;
                        var14_15 = var11_12;
                        var15_16 = var10_11;
                        v0 = new DataSetUsageSnapshot(var15_16, var14_15, var13_14);
lbl74:
                        // 2 sources

                        return v0;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super DataSetUsageSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchDataDestUsage(@NotNull MetricsResponse data, @NotNull MetricsResponse timeStampData, @NotNull List<String> dataDestIDs, @NotNull Continuation<? super PipelineUsageData.DataDestUsageData> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super PipelineUsageData.DataDestUsageData>, Object>(dataDestIDs, data, this, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ List<String> $dataDestIDs;
            final /* synthetic */ MetricsResponse $data;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            {
                this.$dataDestIDs = $dataDestIDs;
                this.$data = $data;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        dataDestIDSet = CollectionsKt.toSet((Iterable)this.$dataDestIDs);
                        counterMetrics = this.$data.getPromRangeVectorResponse();
                        timeStampMetrics = this.$data.getPromRangeVectorResponse();
                        if (counterMetrics != null && timeStampMetrics != null) ** GOTO lbl12
                        v0 = new PipelineUsageData.DataDestUsageData(new EventCounter(0L, 0L, 3, null));
                        ** GOTO lbl23
lbl12:
                        // 1 sources

                        sent = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, counterMetrics, (Set<String>)dataDestIDSet, timeStampMetrics, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ Set<String> $dataDestIDSet;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$dataDestIDSet = $dataDestIDSet;
                                this.$timeStampMetrics = $timeStampMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventCountByFilter(this.this$0, this.$counterMetrics, SetsKt.setOf((Object)"sent"), this.$dataDestIDSet, this.$timeStampMetrics);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        this.label = 1;
                        v1 = sent.await((Continuation)this);
                        if (v1 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl21
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl21:
                        // 2 sources

                        var7_8 = (EventCounter)v1;
                        v0 = new PipelineUsageData.DataDestUsageData(var7_8);
lbl23:
                        // 2 sources

                        return v0;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super PipelineUsageData.DataDestUsageData> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchDataSourceUsage(@NotNull MetricsResponse data, @NotNull MetricsResponse timeStampData, @NotNull List<String> dataSourceIDs, @NotNull Continuation<? super PipelineUsageData.DataSourceUsageData> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super PipelineUsageData.DataSourceUsageData>, Object>(dataSourceIDs, data, this, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ List<String> $dataSourceIDs;
            final /* synthetic */ MetricsResponse $data;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            {
                this.$dataSourceIDs = $dataSourceIDs;
                this.$data = $data;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        dataSourceIDSet = CollectionsKt.toSet((Iterable)this.$dataSourceIDs);
                        counterMetrics = this.$data.getPromRangeVectorResponse();
                        timeStampMetrics = this.$data.getPromRangeVectorResponse();
                        if (counterMetrics != null && timeStampMetrics != null) ** GOTO lbl12
                        v0 = new PipelineUsageData.DataSourceUsageData(new EventCounter(0L, 0L, 3, null));
                        ** GOTO lbl23
lbl12:
                        // 1 sources

                        received = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, counterMetrics, (Set<String>)dataSourceIDSet, timeStampMetrics, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ Set<String> $dataSourceIDSet;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$dataSourceIDSet = $dataSourceIDSet;
                                this.$timeStampMetrics = $timeStampMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventCountByFilter(this.this$0, this.$counterMetrics, SetsKt.setOf((Object)"received"), this.$dataSourceIDSet, this.$timeStampMetrics);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        this.label = 1;
                        v1 = received.await((Continuation)this);
                        if (v1 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl21
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl21:
                        // 2 sources

                        var7_8 = (EventCounter)v1;
                        v0 = new PipelineUsageData.DataSourceUsageData(var7_8);
lbl23:
                        // 2 sources

                        return v0;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super PipelineUsageData.DataSourceUsageData> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchTelemetryEventSnapshot(@NotNull MetricsResponse data, @NotNull MetricsResponse timeStampData, @NotNull List<String> pixelIDs, @NotNull Continuation<? super TelemetryEventSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super TelemetryEventSnapshot>, Object>(pixelIDs, data, this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ List<String> $pixelIDs;
            final /* synthetic */ MetricsResponse $data;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            {
                this.$pixelIDs = $pixelIDs;
                this.$data = $data;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var42_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        pixelIDSet = CollectionsKt.toSet((Iterable)this.$pixelIDs);
                        counterMetrics = this.$data.getPromRangeVectorResponse();
                        timeStampMetrics = this.$data.getPromRangeVectorResponse();
                        if (counterMetrics != null && timeStampMetrics != null) ** GOTO lbl12
                        v0 = new TelemetryEventSnapshot(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
                        ** GOTO lbl313
lbl12:
                        // 1 sources

                        received = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, counterMetrics, (Set<String>)pixelIDSet, timeStampMetrics, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                this.$timeStampMetrics = $timeStampMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventCountByFilter(this.this$0, this.$counterMetrics, SetsKt.setOf((Object)"received"), this.$pixelIDSet, this.$timeStampMetrics);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        sent = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, counterMetrics, (Set<String>)pixelIDSet, timeStampMetrics, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                this.$timeStampMetrics = $timeStampMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventCountByFilter(this.this$0, this.$counterMetrics, SetsKt.setOf((Object)"sent"), this.$pixelIDSet, this.$timeStampMetrics);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        receivedBreakdown = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends EventCounter>>, Object>(this.this$0, counterMetrics, timeStampMetrics, (Set<String>)pixelIDSet, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$timeStampMetrics = $timeStampMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventsBreakdown(this.this$0, this.$counterMetrics, this.$timeStampMetrics, SetsKt.setOf((Object)"received"), this.$pixelIDSet);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, EventCounter>> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        sentBreakdown = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends EventCounter>>, Object>(this.this$0, counterMetrics, timeStampMetrics, (Set<String>)pixelIDSet, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$timeStampMetrics = $timeStampMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventsBreakdown(this.this$0, this.$counterMetrics, this.$timeStampMetrics, SetsKt.setOf((Object)"sent"), this.$pixelIDSet);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, EventCounter>> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        errors = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, counterMetrics, (Set<String>)pixelIDSet, timeStampMetrics, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                this.$timeStampMetrics = $timeStampMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventCountByFilter(this.this$0, this.$counterMetrics, SetsKt.setOf((Object)"capi_response_error"), this.$pixelIDSet, this.$timeStampMetrics);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        errorsBreakdown = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends EventCounter>>, Object>(this.this$0, counterMetrics, timeStampMetrics, (Set<String>)pixelIDSet, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$timeStampMetrics = $timeStampMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventsBreakdown(this.this$0, this.$counterMetrics, this.$timeStampMetrics, SetsKt.setOf((Object)"capi_response_error"), this.$pixelIDSet);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, EventCounter>> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        successPublish = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, counterMetrics, (Set<String>)pixelIDSet, timeStampMetrics, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                this.$timeStampMetrics = $timeStampMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventCountByFilter(this.this$0, this.$counterMetrics, SetsKt.setOf((Object)"capi_publish_success"), this.$pixelIDSet, this.$timeStampMetrics);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        attemptPublish = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, counterMetrics, (Set<String>)pixelIDSet, timeStampMetrics, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                this.$timeStampMetrics = $timeStampMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        Object[] objectArray = new String[]{"capi_publish_success", "capi_response_error", "http_error"};
                                        return PrometheusMetricsAggregator.access$fetchEventCountByFilter(this.this$0, this.$counterMetrics, SetsKt.setOf((Object[])objectArray), this.$pixelIDSet, this.$timeStampMetrics);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        successHttpPublish = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, counterMetrics, (Set<String>)pixelIDSet, timeStampMetrics, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                this.$timeStampMetrics = $timeStampMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventCountByFilter(this.this$0, this.$counterMetrics, SetsKt.setOf((Object)"http_publish_success"), this.$pixelIDSet, this.$timeStampMetrics);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        errorHttpPublish = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventCounter>, Object>(this.this$0, counterMetrics, (Set<String>)pixelIDSet, timeStampMetrics, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ RangeVectorResponse $counterMetrics;
                            final /* synthetic */ Set<String> $pixelIDSet;
                            final /* synthetic */ RangeVectorResponse $timeStampMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$counterMetrics = $counterMetrics;
                                this.$pixelIDSet = $pixelIDSet;
                                this.$timeStampMetrics = $timeStampMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        return PrometheusMetricsAggregator.access$fetchEventCountByFilter(this.this$0, this.$counterMetrics, SetsKt.setOf((Object)"http_response_error"), this.$pixelIDSet, this.$timeStampMetrics);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super EventCounter> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        this.L$0 = sent;
                        this.L$1 = receivedBreakdown;
                        this.L$2 = sentBreakdown;
                        this.L$3 = errors;
                        this.L$4 = errorsBreakdown;
                        this.L$5 = successPublish;
                        this.L$6 = attemptPublish;
                        this.L$7 = successHttpPublish;
                        this.L$8 = errorHttpPublish;
                        this.label = 1;
                        v1 = received.await((Continuation)this);
                        if (v1 == var42_2) {
                            return var42_2;
                        }
                        ** GOTO lbl48
                    }
                    case 1: {
                        errorHttpPublish = (Deferred)this.L$8;
                        successHttpPublish = (Deferred)this.L$7;
                        attemptPublish = (Deferred)this.L$6;
                        successPublish = (Deferred)this.L$5;
                        errorsBreakdown = (Deferred)this.L$4;
                        errors = (Deferred)this.L$3;
                        sentBreakdown = (Deferred)this.L$2;
                        receivedBreakdown = (Deferred)this.L$1;
                        sent = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl48:
                        // 2 sources

                        var16_17 = (EventCounter)v1;
                        this.L$0 = receivedBreakdown;
                        this.L$1 = sentBreakdown;
                        this.L$2 = errors;
                        this.L$3 = errorsBreakdown;
                        this.L$4 = successPublish;
                        this.L$5 = attemptPublish;
                        this.L$6 = successHttpPublish;
                        this.L$7 = errorHttpPublish;
                        this.L$8 = var16_17;
                        this.label = 2;
                        v2 = sent.await((Continuation)this);
                        if (v2 == var42_2) {
                            return var42_2;
                        }
                        ** GOTO lbl75
                    }
                    case 2: {
                        var16_17 = (EventCounter)this.L$8;
                        errorHttpPublish = (Deferred)this.L$7;
                        successHttpPublish = (Deferred)this.L$6;
                        attemptPublish = (Deferred)this.L$5;
                        successPublish = (Deferred)this.L$4;
                        errorsBreakdown = (Deferred)this.L$3;
                        errors = (Deferred)this.L$2;
                        sentBreakdown = (Deferred)this.L$1;
                        receivedBreakdown = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl75:
                        // 2 sources

                        var17_18 = (EventCounter)v2;
                        this.L$0 = sentBreakdown;
                        this.L$1 = errors;
                        this.L$2 = errorsBreakdown;
                        this.L$3 = successPublish;
                        this.L$4 = attemptPublish;
                        this.L$5 = successHttpPublish;
                        this.L$6 = errorHttpPublish;
                        this.L$7 = var16_17;
                        this.L$8 = var17_18;
                        this.label = 3;
                        v3 = receivedBreakdown.await((Continuation)this);
                        if (v3 == var42_2) {
                            return var42_2;
                        }
                        ** GOTO lbl102
                    }
                    case 3: {
                        var17_18 = (EventCounter)this.L$8;
                        var16_17 = (EventCounter)this.L$7;
                        errorHttpPublish = (Deferred)this.L$6;
                        successHttpPublish = (Deferred)this.L$5;
                        attemptPublish = (Deferred)this.L$4;
                        successPublish = (Deferred)this.L$3;
                        errorsBreakdown = (Deferred)this.L$2;
                        errors = (Deferred)this.L$1;
                        sentBreakdown = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl102:
                        // 2 sources

                        var18_19 = v3;
                        this.L$0 = errors;
                        this.L$1 = errorsBreakdown;
                        this.L$2 = successPublish;
                        this.L$3 = attemptPublish;
                        this.L$4 = successHttpPublish;
                        this.L$5 = errorHttpPublish;
                        this.L$6 = var16_17;
                        this.L$7 = var17_18;
                        this.L$8 = var18_19;
                        this.label = 4;
                        v4 = sentBreakdown.await((Continuation)this);
                        if (v4 == var42_2) {
                            return var42_2;
                        }
                        ** GOTO lbl129
                    }
                    case 4: {
                        var18_19 = (Map)this.L$8;
                        var17_18 = (EventCounter)this.L$7;
                        var16_17 = (EventCounter)this.L$6;
                        errorHttpPublish = (Deferred)this.L$5;
                        successHttpPublish = (Deferred)this.L$4;
                        attemptPublish = (Deferred)this.L$3;
                        successPublish = (Deferred)this.L$2;
                        errorsBreakdown = (Deferred)this.L$1;
                        errors = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl129:
                        // 2 sources

                        var19_20 = v4;
                        this.L$0 = errors;
                        this.L$1 = errorsBreakdown;
                        this.L$2 = attemptPublish;
                        this.L$3 = successHttpPublish;
                        this.L$4 = errorHttpPublish;
                        this.L$5 = var16_17;
                        this.L$6 = var17_18;
                        this.L$7 = var18_19;
                        this.L$8 = var19_20;
                        this.label = 5;
                        v5 = successPublish.await((Continuation)this);
                        if (v5 == var42_2) {
                            return var42_2;
                        }
                        ** GOTO lbl156
                    }
                    case 5: {
                        var19_20 = (Map)this.L$8;
                        var18_19 = (Map)this.L$7;
                        var17_18 = (EventCounter)this.L$6;
                        var16_17 = (EventCounter)this.L$5;
                        errorHttpPublish = (Deferred)this.L$4;
                        successHttpPublish = (Deferred)this.L$3;
                        attemptPublish = (Deferred)this.L$2;
                        errorsBreakdown = (Deferred)this.L$1;
                        errors = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl156:
                        // 2 sources

                        var20_21 = v5;
                        this.L$0 = errors;
                        this.L$1 = errorsBreakdown;
                        this.L$2 = successHttpPublish;
                        this.L$3 = errorHttpPublish;
                        this.L$4 = var16_17;
                        this.L$5 = var17_18;
                        this.L$6 = var18_19;
                        this.L$7 = var19_20;
                        this.L$8 = var20_21;
                        this.label = 6;
                        v6 = attemptPublish.await((Continuation)this);
                        if (v6 == var42_2) {
                            return var42_2;
                        }
                        ** GOTO lbl183
                    }
                    case 6: {
                        var20_21 = (EventCounter)this.L$8;
                        var19_20 = (Map)this.L$7;
                        var18_19 = (Map)this.L$6;
                        var17_18 = (EventCounter)this.L$5;
                        var16_17 = (EventCounter)this.L$4;
                        errorHttpPublish = (Deferred)this.L$3;
                        successHttpPublish = (Deferred)this.L$2;
                        errorsBreakdown = (Deferred)this.L$1;
                        errors = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl183:
                        // 2 sources

                        var21_22 = v6;
                        this.L$0 = errorsBreakdown;
                        this.L$1 = successHttpPublish;
                        this.L$2 = errorHttpPublish;
                        this.L$3 = var16_17;
                        this.L$4 = var17_18;
                        this.L$5 = var18_19;
                        this.L$6 = var19_20;
                        this.L$7 = var20_21;
                        this.L$8 = var21_22;
                        this.label = 7;
                        v7 = errors.await((Continuation)this);
                        if (v7 == var42_2) {
                            return var42_2;
                        }
                        ** GOTO lbl210
                    }
                    case 7: {
                        var21_22 = (EventCounter)this.L$8;
                        var20_21 = (EventCounter)this.L$7;
                        var19_20 = (Map)this.L$6;
                        var18_19 = (Map)this.L$5;
                        var17_18 = (EventCounter)this.L$4;
                        var16_17 = (EventCounter)this.L$3;
                        errorHttpPublish = (Deferred)this.L$2;
                        successHttpPublish = (Deferred)this.L$1;
                        errorsBreakdown = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl210:
                        // 2 sources

                        var22_23 = v7;
                        this.L$0 = successHttpPublish;
                        this.L$1 = errorHttpPublish;
                        this.L$2 = var16_17;
                        this.L$3 = var17_18;
                        this.L$4 = var18_19;
                        this.L$5 = var19_20;
                        this.L$6 = var20_21;
                        this.L$7 = var21_22;
                        this.L$8 = var22_23;
                        this.label = 8;
                        v8 = errorsBreakdown.await((Continuation)this);
                        if (v8 == var42_2) {
                            return var42_2;
                        }
                        ** GOTO lbl237
                    }
                    case 8: {
                        var22_23 = (EventCounter)this.L$8;
                        var21_22 = (EventCounter)this.L$7;
                        var20_21 = (EventCounter)this.L$6;
                        var19_20 = (Map)this.L$5;
                        var18_19 = (Map)this.L$4;
                        var17_18 = (EventCounter)this.L$3;
                        var16_17 = (EventCounter)this.L$2;
                        errorHttpPublish = (Deferred)this.L$1;
                        successHttpPublish = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
lbl237:
                        // 2 sources

                        var23_24 = v8;
                        var25_25 = null;
                        var24_26 = null;
                        this.L$0 = errorHttpPublish;
                        this.L$1 = var16_17;
                        this.L$2 = var17_18;
                        this.L$3 = var18_19;
                        this.L$4 = var19_20;
                        this.L$5 = var20_21;
                        this.L$6 = var21_22;
                        this.L$7 = var22_23;
                        this.L$8 = var23_24;
                        this.label = 9;
                        v9 = successHttpPublish.await((Continuation)this);
                        if (v9 == var42_2) {
                            return var42_2;
                        }
                        ** GOTO lbl268
                    }
                    case 9: {
                        var25_25 = null;
                        var24_26 = null;
                        var23_24 = (Map)this.L$8;
                        var22_23 = (EventCounter)this.L$7;
                        var21_22 = (EventCounter)this.L$6;
                        var20_21 = (EventCounter)this.L$5;
                        var19_20 = (Map)this.L$4;
                        var18_19 = (Map)this.L$3;
                        var17_18 = (EventCounter)this.L$2;
                        var16_17 = (EventCounter)this.L$1;
                        errorHttpPublish = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
lbl268:
                        // 2 sources

                        var26_27 = v9;
                        this.L$0 = var16_17;
                        this.L$1 = var17_18;
                        this.L$2 = var18_19;
                        this.L$3 = var19_20;
                        this.L$4 = var20_21;
                        this.L$5 = var21_22;
                        this.L$6 = var22_23;
                        this.L$7 = var23_24;
                        this.L$8 = var26_27;
                        this.label = 10;
                        v10 = errorHttpPublish.await((Continuation)this);
                        if (v10 == var42_2) {
                            return var42_2;
                        }
                        ** GOTO lbl297
                    }
                    case 10: {
                        var26_27 = (EventCounter)this.L$8;
                        var25_25 = null;
                        var24_26 = null;
                        var23_24 = (Map)this.L$7;
                        var22_23 = (EventCounter)this.L$6;
                        var21_22 = (EventCounter)this.L$5;
                        var20_21 = (EventCounter)this.L$4;
                        var19_20 = (Map)this.L$3;
                        var18_19 = (Map)this.L$2;
                        var17_18 = (EventCounter)this.L$1;
                        var16_17 = (EventCounter)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl297:
                        // 2 sources

                        var27_28 = v10;
                        var28_29 = null;
                        var29_30 = 768;
                        var30_31 = (EventCounter)var27_28;
                        var31_32 = var26_27;
                        var32_33 = var25_25;
                        var33_34 = var24_26;
                        var34_35 = var23_24;
                        var35_36 = var22_23;
                        var36_37 = var21_22;
                        var37_38 = var20_21;
                        var38_39 = var19_20;
                        var39_40 = var18_19;
                        var40_41 = var17_18;
                        var41_42 = var16_17;
                        v0 = new TelemetryEventSnapshot(var41_42, var40_41, var39_40, var38_39, var37_38, var36_37, var35_36, var34_35, var33_34, var32_33, var31_32, var30_31, var29_30, var28_29);
lbl313:
                        // 2 sources

                        return v0;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super TelemetryEventSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchTelemetryEventCountSnapshot(@NotNull List<String> categories, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super TelemetryEventCountSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super TelemetryEventCountSnapshot>, Object>(categories, timeWindowMins, queryTimestamp, this, null){
            Object L$0;
            int label;
            final /* synthetic */ List<String> $categories;
            final /* synthetic */ int $timeWindowMins;
            final /* synthetic */ long $queryTimestamp;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            {
                this.$categories = $categories;
                this.$timeWindowMins = $timeWindowMins;
                this.$queryTimestamp = $queryTimestamp;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var21_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        categorySet = CollectionsKt.toSet((Iterable)this.$categories);
                        timeWindow = this.$timeWindowMins + "m";
                        queryTime = String.valueOf(this.$queryTimestamp);
                        this.L$0 = categorySet;
                        this.label = 1;
                        v0 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchEventCountByCategories(categorySet, SetsKt.emptySet(), (String)var3_4, queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                        if (v0 == var21_2) {
                            return var21_2;
                        }
                        ** GOTO lbl18
                    }
                    case 1: {
                        categorySet = (Set)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl18:
                        // 2 sources

                        eventCount = (RangeVectorResponse)v0;
                        eventReceived = PrometheusMetricsAggregator.access$fetchEventCountByCategory(this.this$0, eventCount, categorySet);
                        v1 = (Long)eventReceived.get("received");
                        var7_8 = new EventCounter(v1 != null ? v1 : 0L, 0L, 2, null);
                        v2 = (Long)eventReceived.get("dropped_policy");
                        var8_9 = new EventCounter(v2 != null ? v2 : 0L, 0L, 2, null);
                        v3 = (Long)eventReceived.get("sent");
                        var9_10 = new EventCounter(v3 != null ? v3 : 0L, 0L, 2, null);
                        v4 = (Long)eventReceived.get("publish_failed");
                        var10_11 = new EventCounter(v4 != null ? v4 : 0L, 0L, 2, null);
                        v5 = (Long)eventReceived.get("capi_publish_success");
                        var11_12 = new EventCounter(v5 != null ? v5 : 0L, 0L, 2, null);
                        v6 = (Long)eventReceived.get("capi_response_error");
                        var12_13 = new EventCounter(v6 != null ? v6 : 0L, 0L, 2, null);
                        v7 = (Long)eventReceived.get("capi_publish_success");
                        if (v7 != null) {
                            v8 = (Long)eventReceived.get("capi_response_error");
                            v9 = v7 + (v8 != null ? v8 : 0L);
                        } else {
                            v9 = 0L;
                        }
                        var13_14 = new EventCounter(v9, 0L, 2, null);
                        v10 = (Long)eventReceived.get("kinesis_publish_success");
                        var14_15 = new EventCounter(v10 != null ? v10 : 0L, 0L, 2, null);
                        v11 = (Long)eventReceived.get("kinesis_response_error");
                        var15_16 = new EventCounter(v11 != null ? v11 : 0L, 0L, 2, null);
                        v12 = (Long)eventReceived.get("http_publish_success");
                        var16_17 = new EventCounter(v12 != null ? v12 : 0L, 0L, 2, null);
                        v13 = (Long)eventReceived.get("http_response_error");
                        var17_18 = new EventCounter(v13 != null ? v13 : 0L, 0L, 2, null);
                        v14 = (Long)eventReceived.get("received_by_producer");
                        var18_19 = new EventCounter(v14 != null ? v14 : 0L, 0L, 2, null);
                        v15 = (Long)eventReceived.get("publish_to_queue_failed");
                        var19_20 = new EventCounter(v15 != null ? v15 : 0L, 0L, 2, null);
                        v16 = (Long)eventReceived.get("retried_in_queue");
                        var20_21 = new EventCounter(v16 != null ? v16 : 0L, 0L, 2, null);
                        return new TelemetryEventCountSnapshot(var7_8, var8_9, var9_10, var11_12, var13_14, var12_13, var14_15, var15_16, var16_17, var17_18, var10_11, var18_19, var19_20, var20_21);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super TelemetryEventCountSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchTelemetryEventBreakdownSnapshot(@NotNull List<String> categories, @NotNull List<String> events, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super TelemetryEventBreakdownSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super TelemetryEventBreakdownSnapshot>, Object>(categories, events, timeWindowMins, queryTimestamp, this, null){
            int label;
            final /* synthetic */ List<String> $categories;
            final /* synthetic */ List<String> $events;
            final /* synthetic */ int $timeWindowMins;
            final /* synthetic */ long $queryTimestamp;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            {
                this.$categories = $categories;
                this.$events = $events;
                this.$timeWindowMins = $timeWindowMins;
                this.$queryTimestamp = $queryTimestamp;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        categorySet = CollectionsKt.toSet((Iterable)this.$categories);
                        eventSet = CollectionsKt.toSet((Iterable)this.$events);
                        timeWindow = this.$timeWindowMins + "m";
                        queryTime = String.valueOf(this.$queryTimestamp);
                        this.label = 1;
                        v0 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchEventCountByCategoriesAndType((Set<String>)var2_3, (Set<String>)var3_4, timeWindow, queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                        if (v0 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl17
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl17:
                        // 2 sources

                        result = (RangeVectorResponse)v0;
                        return new TelemetryEventBreakdownSnapshot(PrometheusMetricsAggregator.access$fetchEventsBreakdown(this.this$0, result, SetsKt.setOf((Object)"received")), PrometheusMetricsAggregator.access$fetchEventsBreakdown(this.this$0, result, SetsKt.setOf((Object)"sent")));
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super TelemetryEventBreakdownSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object fetchTelemetryPublishErrorCodeSnapshot(@NotNull List<String> var1_1, int var2_2, long var3_3, @NotNull Continuation<? super TelemetryPublishErrorCodeSnapshot> $completion) {
        if (!($completion instanceof fetchTelemetryPublishErrorCodeSnapshot.1)) ** GOTO lbl-1000
        var49_5 = $completion;
        if ((var49_5.label & -2147483648) != 0) {
            var49_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ PrometheusMetricsAggregator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchTelemetryPublishErrorCodeSnapshot(null, 0, 0L, (Continuation<? super TelemetryPublishErrorCodeSnapshot>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var50_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                categorySet = CollectionsKt.toSet((Iterable)((Iterable)categories));
                timeWindow = (int)timeWindowMins + "m";
                queryTime = String.valueOf((long)queryTimestamp);
                filteringFunction = (Function1)new Function1<RangeVectorResponse.Data.Result, Boolean>((List<String>)categories){
                    final /* synthetic */ List<String> $categories;
                    {
                        this.$categories = $categories;
                        super(1);
                    }

                    public final Boolean invoke(RangeVectorResponse.Data.Result result2) {
                        Intrinsics.checkNotNullParameter((Object)result2, (String)"result");
                        return CollectionsKt.contains((Iterable)this.$categories, (Object)result2.getMetric().getCategory());
                    }
                };
                $continuation.L$0 = this;
                $continuation.L$1 = filteringFunction;
                $continuation.label = 1;
                v0 = this.prometheusQueries.fetchEventCountByCategoriesPixelAndType(categorySet, SetsKt.emptySet(), SetsKt.emptySet(), timeWindow, queryTime, (Continuation<? super RangeVectorResponse>)$continuation);
                if (v0 == var50_7) {
                    return var50_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                filteringFunction = (Function1)$continuation.L$1;
                this = (PrometheusMetricsAggregator)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                result = (RangeVectorResponse)v0;
                $this$mapValues$iv = result.filterByGroupByPixelAggregateBy(filteringFunction);
                $i$f$mapValues = false;
                var14_15 = $this$mapValues$iv;
                destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                $i$f$mapValuesTo = false;
                $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                $i$f$associateByTo = false;
                for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                    var21_22 = (Map.Entry)element$iv$iv$iv;
                    var22_23 = destination$iv$iv;
                    $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                    var24_25 = (Map.Entry)element$iv$iv$iv;
                    var46_47 = it$iv$iv.getKey();
                    var45_46 = var22_23;
                    $i$a$-mapValues-PrometheusMetricsAggregator$fetchTelemetryPublishErrorCodeSnapshot$pixelsWithPublishErrorCode$1 = false;
                    $this$mapKeys$iv = errorCodes = (Map)var24_25.getValue();
                    $i$f$mapKeys = false;
                    var29_30 = $this$mapKeys$iv;
                    destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapKeys$iv.size()));
                    $i$f$mapKeysTo = false;
                    $this$associateByTo$iv$iv$iv = $this$mapKeysTo$iv$iv.entrySet();
                    $i$f$associateByTo = false;
                    for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                        var36_37 = (Map.Entry)element$iv$iv$iv;
                        var37_38 = destination$iv$iv;
                        $i$a$-mapKeys-PrometheusMetricsAggregator$fetchTelemetryPublishErrorCodeSnapshot$pixelsWithPublishErrorCode$1$1 = false;
                        key = (String)var36_37.getKey();
                        var40_41 = (Map.Entry)element$iv$iv$iv;
                        var41_42 = this.counter.decode(key);
                        var42_43 = var37_38;
                        $i$a$-associateByTo-MapsKt__MapsKt$mapKeysTo$1$iv$iv = false;
                        var44_45 = it$iv$iv.getValue();
                        var42_43.put(var41_42, var44_45);
                    }
                    var47_48 = destination$iv$iv;
                    var45_46.put(var46_47, var47_48);
                }
                pixelsWithPublishErrorCode = destination$iv$iv;
                return new TelemetryPublishErrorCodeSnapshot(pixelsWithPublishErrorCode);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object fetchTelemetrySourceAndDestinationSnapshot(@NotNull Map<String, ? extends List<String>> sourcesList, @NotNull Map<String, ? extends List<String>> destinationList, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super TelemetryAhpSourceAndDestinationSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super TelemetryAhpSourceAndDestinationSnapshot>, Object>(timeWindowMins, queryTimestamp, this, sourcesList, destinationList, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ int $timeWindowMins;
            final /* synthetic */ long $queryTimestamp;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            final /* synthetic */ Map<String, List<String>> $sourcesList;
            final /* synthetic */ Map<String, List<String>> $destinationList;
            {
                this.$timeWindowMins = $timeWindowMins;
                this.$queryTimestamp = $queryTimestamp;
                this.this$0 = $receiver;
                this.$sourcesList = $sourcesList;
                this.$destinationList = $destinationList;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var33_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        timeWindow = this.$timeWindowMins + "m";
                        queryTime = String.valueOf(this.$queryTimestamp);
                        eventReceivedCountAhSdk = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(this.$sourcesList, this.this$0, timeWindow, queryTime, null){
                            int label;
                            final /* synthetic */ Map<String, List<String>> $sourcesList;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ String $timeWindow;
                            final /* synthetic */ String $queryTime;
                            {
                                this.$sourcesList = $sourcesList;
                                this.this$0 = $receiver;
                                this.$timeWindow = $timeWindow;
                                this.$queryTime = $queryTime;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object invokeSuspend(Object var1_1) {
                                block6: {
                                    var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)var1_1);
                                            v0 /* !! */  = this.$sourcesList.get("ADVERTISER_HOSTED_SDK");
                                            if (v0 /* !! */  == null || (v0 /* !! */  = CollectionsKt.toSet((Iterable)v0 /* !! */ )) == null) {
                                                v0 /* !! */  = SetsKt.emptySet();
                                            }
                                            if (!(((Collection)(list /* !! */  = v0 /* !! */ )).isEmpty() == false)) break;
                                            this.label = 1;
                                            v1 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchEventCountByCategories(SetsKt.setOf((Object)"received"), (Set<String>)var2_3, this.$timeWindow, this.$queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                                            if (v1 == var3_2) {
                                                return var3_2;
                                            }
                                            ** GOTO lbl17
                                        }
                                        case 1: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v1 = $result;
lbl17:
                                            // 2 sources

                                            v2 = (RangeVectorResponse)v1;
                                            break block6;
                                        }
                                    }
                                    v2 = null;
                                }
                                return v2;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        eventReceivedCountFirstPartyPixel = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(this.$sourcesList, this.this$0, timeWindow, queryTime, null){
                            int label;
                            final /* synthetic */ Map<String, List<String>> $sourcesList;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ String $timeWindow;
                            final /* synthetic */ String $queryTime;
                            {
                                this.$sourcesList = $sourcesList;
                                this.this$0 = $receiver;
                                this.$timeWindow = $timeWindow;
                                this.$queryTime = $queryTime;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object invokeSuspend(Object var1_1) {
                                block6: {
                                    var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)var1_1);
                                            v0 /* !! */  = this.$sourcesList.get("ADVERTISER_HOSTED_PIXEL");
                                            if (v0 /* !! */  == null || (v0 /* !! */  = CollectionsKt.toSet((Iterable)v0 /* !! */ )) == null) {
                                                v0 /* !! */  = SetsKt.emptySet();
                                            }
                                            if (!(((Collection)(list /* !! */  = v0 /* !! */ )).isEmpty() == false)) break;
                                            this.label = 1;
                                            v1 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchEventCountByCategories(SetsKt.setOf((Object)"received"), (Set<String>)var2_3, this.$timeWindow, this.$queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                                            if (v1 == var3_2) {
                                                return var3_2;
                                            }
                                            ** GOTO lbl17
                                        }
                                        case 1: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v1 = $result;
lbl17:
                                            // 2 sources

                                            v2 = (RangeVectorResponse)v1;
                                            break block6;
                                        }
                                    }
                                    v2 = null;
                                }
                                return v2;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        eventReceivedCountMetaPixel = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(this.$sourcesList, this.this$0, timeWindow, queryTime, null){
                            int label;
                            final /* synthetic */ Map<String, List<String>> $sourcesList;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ String $timeWindow;
                            final /* synthetic */ String $queryTime;
                            {
                                this.$sourcesList = $sourcesList;
                                this.this$0 = $receiver;
                                this.$timeWindow = $timeWindow;
                                this.$queryTime = $queryTime;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object invokeSuspend(Object var1_1) {
                                block6: {
                                    var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)var1_1);
                                            v0 /* !! */  = this.$sourcesList.get("META_PIXEL");
                                            if (v0 /* !! */  == null || (v0 /* !! */  = CollectionsKt.toSet((Iterable)v0 /* !! */ )) == null) {
                                                v0 /* !! */  = SetsKt.emptySet();
                                            }
                                            if (!(((Collection)(list /* !! */  = v0 /* !! */ )).isEmpty() == false)) break;
                                            this.label = 1;
                                            v1 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchEventCountByCategories(SetsKt.setOf((Object)"received"), (Set<String>)var2_3, this.$timeWindow, this.$queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                                            if (v1 == var3_2) {
                                                return var3_2;
                                            }
                                            ** GOTO lbl17
                                        }
                                        case 1: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v1 = $result;
lbl17:
                                            // 2 sources

                                            v2 = (RangeVectorResponse)v1;
                                            break block6;
                                        }
                                    }
                                    v2 = null;
                                }
                                return v2;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        eventReceivedCountWebhook = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(this.$sourcesList, this.this$0, timeWindow, queryTime, null){
                            int label;
                            final /* synthetic */ Map<String, List<String>> $sourcesList;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ String $timeWindow;
                            final /* synthetic */ String $queryTime;
                            {
                                this.$sourcesList = $sourcesList;
                                this.this$0 = $receiver;
                                this.$timeWindow = $timeWindow;
                                this.$queryTime = $queryTime;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object invokeSuspend(Object var1_1) {
                                block6: {
                                    var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)var1_1);
                                            v0 /* !! */  = this.$sourcesList.get("WEBHOOK");
                                            if (v0 /* !! */  == null || (v0 /* !! */  = CollectionsKt.toSet((Iterable)v0 /* !! */ )) == null) {
                                                v0 /* !! */  = SetsKt.emptySet();
                                            }
                                            if (!(((Collection)(list /* !! */  = v0 /* !! */ )).isEmpty() == false)) break;
                                            this.label = 1;
                                            v1 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchEventCountByCategories(SetsKt.setOf((Object)"webhook_received"), (Set<String>)var2_3, this.$timeWindow, this.$queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                                            if (v1 == var3_2) {
                                                return var3_2;
                                            }
                                            ** GOTO lbl17
                                        }
                                        case 1: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v1 = $result;
lbl17:
                                            // 2 sources

                                            v2 = (RangeVectorResponse)v1;
                                            break block6;
                                        }
                                    }
                                    v2 = null;
                                }
                                return v2;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        eventSentCountMetaCapi = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(this.$destinationList, this.this$0, timeWindow, queryTime, null){
                            int label;
                            final /* synthetic */ Map<String, List<String>> $destinationList;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ String $timeWindow;
                            final /* synthetic */ String $queryTime;
                            {
                                this.$destinationList = $destinationList;
                                this.this$0 = $receiver;
                                this.$timeWindow = $timeWindow;
                                this.$queryTime = $queryTime;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object invokeSuspend(Object var1_1) {
                                block6: {
                                    var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)var1_1);
                                            v0 /* !! */  = this.$destinationList.get("META_CONVERSIONS_API");
                                            if (v0 /* !! */  == null || (v0 /* !! */  = CollectionsKt.toSet((Iterable)v0 /* !! */ )) == null) {
                                                v0 /* !! */  = SetsKt.emptySet();
                                            }
                                            if (!(((Collection)(list /* !! */  = v0 /* !! */ )).isEmpty() == false)) break;
                                            this.label = 1;
                                            v1 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchEventCountByCategories(SetsKt.setOf((Object)"sent"), (Set<String>)var2_3, this.$timeWindow, this.$queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                                            if (v1 == var3_2) {
                                                return var3_2;
                                            }
                                            ** GOTO lbl17
                                        }
                                        case 1: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v1 = $result;
lbl17:
                                            // 2 sources

                                            v2 = (RangeVectorResponse)v1;
                                            break block6;
                                        }
                                    }
                                    v2 = null;
                                }
                                return v2;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        eventSentCountCustomHttp = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(this.$destinationList, this.this$0, timeWindow, queryTime, null){
                            int label;
                            final /* synthetic */ Map<String, List<String>> $destinationList;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ String $timeWindow;
                            final /* synthetic */ String $queryTime;
                            {
                                this.$destinationList = $destinationList;
                                this.this$0 = $receiver;
                                this.$timeWindow = $timeWindow;
                                this.$queryTime = $queryTime;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object invokeSuspend(Object var1_1) {
                                block6: {
                                    var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)var1_1);
                                            v0 /* !! */  = this.$destinationList.get("CUSTOM_HTTP_API");
                                            if (v0 /* !! */  == null || (v0 /* !! */  = CollectionsKt.toSet((Iterable)v0 /* !! */ )) == null) {
                                                v0 /* !! */  = SetsKt.emptySet();
                                            }
                                            if (!(((Collection)(list /* !! */  = v0 /* !! */ )).isEmpty() == false)) break;
                                            this.label = 1;
                                            v1 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchEventCountByCategories(SetsKt.setOf((Object)"sent"), (Set<String>)var2_3, this.$timeWindow, this.$queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                                            if (v1 == var3_2) {
                                                return var3_2;
                                            }
                                            ** GOTO lbl17
                                        }
                                        case 1: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v1 = $result;
lbl17:
                                            // 2 sources

                                            v2 = (RangeVectorResponse)v1;
                                            break block6;
                                        }
                                    }
                                    v2 = null;
                                }
                                return v2;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        eventSentCountBigQuery = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(this.$destinationList, this.this$0, timeWindow, queryTime, null){
                            int label;
                            final /* synthetic */ Map<String, List<String>> $destinationList;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ String $timeWindow;
                            final /* synthetic */ String $queryTime;
                            {
                                this.$destinationList = $destinationList;
                                this.this$0 = $receiver;
                                this.$timeWindow = $timeWindow;
                                this.$queryTime = $queryTime;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object invokeSuspend(Object var1_1) {
                                block6: {
                                    var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)var1_1);
                                            v0 /* !! */  = this.$destinationList.get("GOOGLE_BIGQUERY");
                                            if (v0 /* !! */  == null || (v0 /* !! */  = CollectionsKt.toSet((Iterable)v0 /* !! */ )) == null) {
                                                v0 /* !! */  = SetsKt.emptySet();
                                            }
                                            if (!(((Collection)(list /* !! */  = v0 /* !! */ )).isEmpty() == false)) break;
                                            this.label = 1;
                                            v1 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchEventCountByCategories(SetsKt.setOf((Object)"sent"), (Set<String>)var2_3, this.$timeWindow, this.$queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                                            if (v1 == var3_2) {
                                                return var3_2;
                                            }
                                            ** GOTO lbl17
                                        }
                                        case 1: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v1 = $result;
lbl17:
                                            // 2 sources

                                            v2 = (RangeVectorResponse)v1;
                                            break block6;
                                        }
                                    }
                                    v2 = null;
                                }
                                return v2;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        var12_13 = new Deferred[]{eventReceivedCountAhSdk, eventReceivedCountFirstPartyPixel, eventReceivedCountMetaPixel, eventReceivedCountWebhook, eventSentCountMetaCapi, eventSentCountCustomHttp, eventSentCountBigQuery};
                        this.L$0 = eventReceivedCountAhSdk;
                        this.L$1 = eventReceivedCountFirstPartyPixel;
                        this.L$2 = eventReceivedCountMetaPixel;
                        this.L$3 = eventReceivedCountWebhook;
                        this.L$4 = eventSentCountMetaCapi;
                        this.L$5 = eventSentCountCustomHttp;
                        this.L$6 = eventSentCountBigQuery;
                        this.label = 1;
                        v0 = AwaitKt.awaitAll((Deferred[])var12_13, (Continuation)((Continuation)this));
                        if (v0 == var33_2) {
                            return var33_2;
                        }
                        ** GOTO lbl38
                    }
                    case 1: {
                        eventSentCountBigQuery = (Deferred)this.L$6;
                        eventSentCountCustomHttp = (Deferred)this.L$5;
                        eventSentCountMetaCapi = (Deferred)this.L$4;
                        eventReceivedCountWebhook = (Deferred)this.L$3;
                        eventReceivedCountMetaPixel = (Deferred)this.L$2;
                        eventReceivedCountFirstPartyPixel = (Deferred)this.L$1;
                        eventReceivedCountAhSdk = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl38:
                        // 2 sources

                        this.L$0 = eventReceivedCountFirstPartyPixel;
                        this.L$1 = eventReceivedCountMetaPixel;
                        this.L$2 = eventReceivedCountWebhook;
                        this.L$3 = eventSentCountMetaCapi;
                        this.L$4 = eventSentCountCustomHttp;
                        this.L$5 = eventSentCountBigQuery;
                        this.L$6 = null;
                        this.label = 2;
                        v1 = eventReceivedCountAhSdk.await((Continuation)this);
                        if (v1 == var33_2) {
                            return var33_2;
                        }
                        ** GOTO lbl59
                    }
                    case 2: {
                        eventSentCountBigQuery = (Deferred)this.L$5;
                        eventSentCountCustomHttp = (Deferred)this.L$4;
                        eventSentCountMetaCapi = (Deferred)this.L$3;
                        eventReceivedCountWebhook = (Deferred)this.L$2;
                        eventReceivedCountMetaPixel = (Deferred)this.L$1;
                        eventReceivedCountFirstPartyPixel = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl59:
                        // 2 sources

                        eventReceivedCountAhSdkResult = (RangeVectorResponse)v1;
                        this.L$0 = eventReceivedCountMetaPixel;
                        this.L$1 = eventReceivedCountWebhook;
                        this.L$2 = eventSentCountMetaCapi;
                        this.L$3 = eventSentCountCustomHttp;
                        this.L$4 = eventSentCountBigQuery;
                        this.L$5 = eventReceivedCountAhSdkResult;
                        this.label = 3;
                        v2 = eventReceivedCountFirstPartyPixel.await((Continuation)this);
                        if (v2 == var33_2) {
                            return var33_2;
                        }
                        ** GOTO lbl80
                    }
                    case 3: {
                        eventReceivedCountAhSdkResult = (RangeVectorResponse)this.L$5;
                        eventSentCountBigQuery = (Deferred)this.L$4;
                        eventSentCountCustomHttp = (Deferred)this.L$3;
                        eventSentCountMetaCapi = (Deferred)this.L$2;
                        eventReceivedCountWebhook = (Deferred)this.L$1;
                        eventReceivedCountMetaPixel = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl80:
                        // 2 sources

                        eventReceivedCountFirstPartyPixelResult = (RangeVectorResponse)v2;
                        this.L$0 = eventReceivedCountWebhook;
                        this.L$1 = eventSentCountMetaCapi;
                        this.L$2 = eventSentCountCustomHttp;
                        this.L$3 = eventSentCountBigQuery;
                        this.L$4 = eventReceivedCountAhSdkResult;
                        this.L$5 = eventReceivedCountFirstPartyPixelResult;
                        this.label = 4;
                        v3 = eventReceivedCountMetaPixel.await((Continuation)this);
                        if (v3 == var33_2) {
                            return var33_2;
                        }
                        ** GOTO lbl101
                    }
                    case 4: {
                        eventReceivedCountFirstPartyPixelResult = (RangeVectorResponse)this.L$5;
                        eventReceivedCountAhSdkResult = (RangeVectorResponse)this.L$4;
                        eventSentCountBigQuery = (Deferred)this.L$3;
                        eventSentCountCustomHttp = (Deferred)this.L$2;
                        eventSentCountMetaCapi = (Deferred)this.L$1;
                        eventReceivedCountWebhook = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl101:
                        // 2 sources

                        eventReceivedCountMetaPixelResult = (RangeVectorResponse)v3;
                        this.L$0 = eventSentCountMetaCapi;
                        this.L$1 = eventSentCountCustomHttp;
                        this.L$2 = eventSentCountBigQuery;
                        this.L$3 = eventReceivedCountAhSdkResult;
                        this.L$4 = eventReceivedCountFirstPartyPixelResult;
                        this.L$5 = eventReceivedCountMetaPixelResult;
                        this.label = 5;
                        v4 = eventReceivedCountWebhook.await((Continuation)this);
                        if (v4 == var33_2) {
                            return var33_2;
                        }
                        ** GOTO lbl122
                    }
                    case 5: {
                        eventReceivedCountMetaPixelResult = (RangeVectorResponse)this.L$5;
                        eventReceivedCountFirstPartyPixelResult = (RangeVectorResponse)this.L$4;
                        eventReceivedCountAhSdkResult = (RangeVectorResponse)this.L$3;
                        eventSentCountBigQuery = (Deferred)this.L$2;
                        eventSentCountCustomHttp = (Deferred)this.L$1;
                        eventSentCountMetaCapi = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl122:
                        // 2 sources

                        eventReceivedCountWebhookResult = (RangeVectorResponse)v4;
                        this.L$0 = eventSentCountCustomHttp;
                        this.L$1 = eventSentCountBigQuery;
                        this.L$2 = eventReceivedCountAhSdkResult;
                        this.L$3 = eventReceivedCountFirstPartyPixelResult;
                        this.L$4 = eventReceivedCountMetaPixelResult;
                        this.L$5 = eventReceivedCountWebhookResult;
                        this.label = 6;
                        v5 = eventSentCountMetaCapi.await((Continuation)this);
                        if (v5 == var33_2) {
                            return var33_2;
                        }
                        ** GOTO lbl143
                    }
                    case 6: {
                        eventReceivedCountWebhookResult = (RangeVectorResponse)this.L$5;
                        eventReceivedCountMetaPixelResult = (RangeVectorResponse)this.L$4;
                        eventReceivedCountFirstPartyPixelResult = (RangeVectorResponse)this.L$3;
                        eventReceivedCountAhSdkResult = (RangeVectorResponse)this.L$2;
                        eventSentCountBigQuery = (Deferred)this.L$1;
                        eventSentCountCustomHttp = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl143:
                        // 2 sources

                        eventSentCountMetaCapiResult = (RangeVectorResponse)v5;
                        this.L$0 = eventSentCountBigQuery;
                        this.L$1 = eventReceivedCountAhSdkResult;
                        this.L$2 = eventReceivedCountFirstPartyPixelResult;
                        this.L$3 = eventReceivedCountMetaPixelResult;
                        this.L$4 = eventReceivedCountWebhookResult;
                        this.L$5 = eventSentCountMetaCapiResult;
                        this.label = 7;
                        v6 = eventSentCountCustomHttp.await((Continuation)this);
                        if (v6 == var33_2) {
                            return var33_2;
                        }
                        ** GOTO lbl164
                    }
                    case 7: {
                        eventSentCountMetaCapiResult = (RangeVectorResponse)this.L$5;
                        eventReceivedCountWebhookResult = (RangeVectorResponse)this.L$4;
                        eventReceivedCountMetaPixelResult = (RangeVectorResponse)this.L$3;
                        eventReceivedCountFirstPartyPixelResult = (RangeVectorResponse)this.L$2;
                        eventReceivedCountAhSdkResult = (RangeVectorResponse)this.L$1;
                        eventSentCountBigQuery = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl164:
                        // 2 sources

                        eventSentCountCustomHttpResult = (RangeVectorResponse)v6;
                        this.L$0 = eventReceivedCountAhSdkResult;
                        this.L$1 = eventReceivedCountFirstPartyPixelResult;
                        this.L$2 = eventReceivedCountMetaPixelResult;
                        this.L$3 = eventReceivedCountWebhookResult;
                        this.L$4 = eventSentCountMetaCapiResult;
                        this.L$5 = eventSentCountCustomHttpResult;
                        this.label = 8;
                        v7 = eventSentCountBigQuery.await((Continuation)this);
                        if (v7 == var33_2) {
                            return var33_2;
                        }
                        ** GOTO lbl185
                    }
                    case 8: {
                        eventSentCountCustomHttpResult = (RangeVectorResponse)this.L$5;
                        eventSentCountMetaCapiResult = (RangeVectorResponse)this.L$4;
                        eventReceivedCountWebhookResult = (RangeVectorResponse)this.L$3;
                        eventReceivedCountMetaPixelResult = (RangeVectorResponse)this.L$2;
                        eventReceivedCountFirstPartyPixelResult = (RangeVectorResponse)this.L$1;
                        eventReceivedCountAhSdkResult = (RangeVectorResponse)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl185:
                        // 2 sources

                        eventSentCountBigQueryResult = (RangeVectorResponse)v7;
                        if (eventReceivedCountAhSdkResult == null) {
                            v8 = 0L;
                        } else {
                            v9 = (Long)PrometheusMetricsAggregator.access$fetchEventCountByCategory(this.this$0, eventReceivedCountAhSdkResult, SetsKt.setOf((Object)"received")).get("received");
                            v8 = eventReceivedCountAhSdkBreakdown = v9 != null ? v9 : 0L;
                        }
                        if (eventReceivedCountFirstPartyPixelResult == null) {
                            v10 = 0L;
                        } else {
                            v11 = (Long)PrometheusMetricsAggregator.access$fetchEventCountByCategory(this.this$0, eventReceivedCountFirstPartyPixelResult, SetsKt.setOf((Object)"received")).get("received");
                            v10 = eventReceivedCountFirstPartyPixelBreakdown = v11 != null ? v11 : 0L;
                        }
                        if (eventReceivedCountMetaPixelResult == null) {
                            v12 = 0L;
                        } else {
                            v13 = (Long)PrometheusMetricsAggregator.access$fetchEventCountByCategory(this.this$0, eventReceivedCountMetaPixelResult, SetsKt.setOf((Object)"received")).get("received");
                            v12 = eventReceivedCountMetaPixelBreakdown = v13 != null ? v13 : 0L;
                        }
                        if (eventSentCountMetaCapiResult == null) {
                            v14 = 0L;
                        } else {
                            v15 = (Long)PrometheusMetricsAggregator.access$fetchEventCountByCategory(this.this$0, eventSentCountMetaCapiResult, SetsKt.setOf((Object)"sent")).get("sent");
                            v14 = eventSentCountMetaCapiBreakdown = v15 != null ? v15 : 0L;
                        }
                        if (eventSentCountCustomHttpResult == null) {
                            v16 = 0L;
                        } else {
                            v17 = (Long)PrometheusMetricsAggregator.access$fetchEventCountByCategory(this.this$0, eventSentCountCustomHttpResult, SetsKt.setOf((Object)"sent")).get("sent");
                            v16 = eventSentCountCustomHttpBreakdown = v17 != null ? v17 : 0L;
                        }
                        if (eventSentCountBigQueryResult == null) {
                            v18 = 0L;
                        } else {
                            v19 = (Long)PrometheusMetricsAggregator.access$fetchEventCountByCategory(this.this$0, eventSentCountBigQueryResult, SetsKt.setOf((Object)"sent")).get("sent");
                            v18 = eventSentCountBigQueryBreakdown = v19 != null ? v19 : 0L;
                        }
                        if (eventReceivedCountWebhookResult == null) {
                            v20 = 0L;
                        } else {
                            v21 = (Long)PrometheusMetricsAggregator.access$fetchEventCountByCategory(this.this$0, eventReceivedCountWebhookResult, SetsKt.setOf((Object)"webhook_received")).get("webhook_received");
                            v20 = v21 != null ? v21 : 0L;
                        }
                        eventReceivedCountWebhookBreakdown = v20;
                        return new TelemetryAhpSourceAndDestinationSnapshot(eventReceivedCountAhSdkBreakdown, eventReceivedCountFirstPartyPixelBreakdown, eventReceivedCountMetaPixelBreakdown, eventReceivedCountWebhookBreakdown, eventSentCountMetaCapiBreakdown, eventSentCountCustomHttpBreakdown, eventSentCountBigQueryBreakdown, false, 128, null);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super TelemetryAhpSourceAndDestinationSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object fetchTelemetryDomainSnapshot(@NotNull Set<String> var1_1, int var2_2, long var3_3, @NotNull Continuation<? super TelemetryDomainSnapshot> $completion) {
        if (!($completion instanceof fetchTelemetryDomainSnapshot.1)) ** GOTO lbl-1000
        var12_5 = $completion;
        if ((var12_5.label & -2147483648) != 0) {
            var12_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ PrometheusMetricsAggregator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchTelemetryDomainSnapshot(null, 0, 0L, (Continuation<? super TelemetryDomainSnapshot>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                timeWindow = (int)timeWindowMins + "m";
                queryTime = String.valueOf((long)queryTimestamp);
                var9_10 = new String[]{"received", "sent"};
                $continuation.L$0 = this;
                $continuation.L$1 = pixelIDs;
                $continuation.label = 1;
                v0 = this.prometheusQueries.fetchDomainDataByPixelsAndCategories(SetsKt.setOf((Object[])var9_10), SetsKt.emptySet(), timeWindow, queryTime, (Continuation<? super RangeVectorResponse>)$continuation);
                if (v0 == var13_7) {
                    return var13_7;
                }
                ** GOTO lbl27
            }
            case 1: {
                pixelIDs = (Set)$continuation.L$1;
                this = (PrometheusMetricsAggregator)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                domainDataByPixelAndCategory = (RangeVectorResponse)v0;
                sentDomainsBreakdown = this.fetchDomainsBreakdown(domainDataByPixelAndCategory, SetsKt.setOf((Object)"sent"), pixelIDs);
                receivedDomainsBreakdown = this.fetchDomainsBreakdown(domainDataByPixelAndCategory, SetsKt.setOf((Object)"received"), pixelIDs);
                return new TelemetryDomainSnapshot(receivedDomainsBreakdown, sentDomainsBreakdown);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final EventMetricsSnapshot fetchEventMetricSnapshotInternal(EventMetricsRawPrometheusData eventMetricsRawPrometheusData2, Set<String> pixelIDSet) {
        RangeVectorResponse eventCountDataByPixelAndCategory = eventMetricsRawPrometheusData2.getEventCountDataByPixelAndCategory();
        RangeVectorResponse domainDataByPixelAndCategory = eventMetricsRawPrometheusData2.getDomainDataByPixelAndCategory();
        RangeVectorResponse timestampsData = eventMetricsRawPrometheusData2.getTimestampsData();
        EventCounter received2 = this.fetchEventCount(eventCountDataByPixelAndCategory, SetsKt.setOf((Object)"received"), pixelIDSet, timestampsData);
        EventCounter sent2 = this.fetchEventCount(eventCountDataByPixelAndCategory, SetsKt.setOf((Object)"sent"), pixelIDSet, timestampsData);
        Map<String, EventCounter> receivedBreakdown2 = this.fetchEventsBreakdown(eventCountDataByPixelAndCategory, timestampsData, SetsKt.setOf((Object)"received"), pixelIDSet);
        Map<String, EventCounter> sentBreakdown2 = this.fetchEventsBreakdown(eventCountDataByPixelAndCategory, timestampsData, SetsKt.setOf((Object)"sent"), pixelIDSet);
        Map<String, EventCounter> errorsBreakdown2 = this.fetchEventsBreakdown(eventCountDataByPixelAndCategory, timestampsData, SetsKt.setOf((Object)"capi_response_error"), pixelIDSet);
        EventCounter success = MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this, (RangeVectorResponse)eventCountDataByPixelAndCategory, (Set)SetsKt.setOf((Object)"capi_publish_success"), pixelIDSet, null, (int)8, null);
        Object[] objectArray = new String[]{"capi_publish_success", "capi_response_error", "http_error"};
        EventCounter attempts = MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this, (RangeVectorResponse)eventCountDataByPixelAndCategory, (Set)SetsKt.setOf((Object[])objectArray), pixelIDSet, null, (int)8, null);
        EventCounter errors2 = MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this, (RangeVectorResponse)eventCountDataByPixelAndCategory, (Set)SetsKt.setOf((Object)"capi_response_error"), pixelIDSet, null, (int)8, null);
        EventCounter kinesisSuccess = MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this, (RangeVectorResponse)eventCountDataByPixelAndCategory, (Set)SetsKt.setOf((Object)"kinesis_publish_success"), pixelIDSet, null, (int)8, null);
        EventCounter kinesisErrors = MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this, (RangeVectorResponse)eventCountDataByPixelAndCategory, (Set)SetsKt.setOf((Object)"kinesis_response_error"), pixelIDSet, null, (int)8, null);
        EventCounter httpPublishSuccess = MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this, (RangeVectorResponse)eventCountDataByPixelAndCategory, (Set)SetsKt.setOf((Object)"http_publish_success"), pixelIDSet, null, (int)8, null);
        EventCounter httpPublishError = MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)this, (RangeVectorResponse)eventCountDataByPixelAndCategory, (Set)SetsKt.setOf((Object)"http_response_error"), pixelIDSet, null, (int)8, null);
        Map<String, Long> receivedDomainsBreakdown = this.fetchDomainsBreakdown(domainDataByPixelAndCategory, SetsKt.setOf((Object)"received"), pixelIDSet);
        Map<String, Long> sentDomainsBreakdown = this.fetchDomainsBreakdown(domainDataByPixelAndCategory, SetsKt.setOf((Object)"sent"), pixelIDSet);
        return new EventMetricsSnapshot(received2, receivedBreakdown2, sent2, sentBreakdown2, attempts, success, errors2, kinesisSuccess, kinesisErrors, httpPublishSuccess, httpPublishError, errorsBreakdown2, receivedDomainsBreakdown, sentDomainsBreakdown);
    }

    private final Object fetchLiteEventMetricsRawPrometheusData(Set<String> pixelIDs, int timeWindowMins, long queryTimestamp, Continuation<? super RangeVectorResponse> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(timeWindowMins, queryTimestamp, this, pixelIDs, null){
            int label;
            final /* synthetic */ int $timeWindowMins;
            final /* synthetic */ long $queryTimestamp;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            final /* synthetic */ Set<String> $pixelIDs;
            {
                this.$timeWindowMins = $timeWindowMins;
                this.$queryTimestamp = $queryTimestamp;
                this.this$0 = $receiver;
                this.$pixelIDs = $pixelIDs;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var2_3;
                        ResultKt.throwOnFailure((Object)object);
                        String timeWindow = this.$timeWindowMins + "m";
                        String queryTime = String.valueOf(this.$queryTimestamp);
                        Object[] objectArray = new String[]{"received", "sent", "capi_response_error", "capi_publish_success", "http_error", "kinesis_publish_success", "kinesis_response_error", "http_publish_success", "http_response_error"};
                        this.label = 1;
                        Object object3 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchEventDataByPixelsAndCategories(SetsKt.setOf((Object[])objectArray), this.$pixelIDs, (String)var2_3, queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    private final Object fetchEventMetricsRawPrometheusData(Set<String> pixelIDs, int timeWindowMins, long queryTimestamp, Continuation<? super EventMetricsRawPrometheusData> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventMetricsRawPrometheusData>, Object>(timeWindowMins, queryTimestamp, this, pixelIDs, null){
            Object L$1;
            Object L$2;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ int $timeWindowMins;
            final /* synthetic */ long $queryTimestamp;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            final /* synthetic */ Set<String> $pixelIDs;
            {
                this.$timeWindowMins = $timeWindowMins;
                this.$queryTimestamp = $queryTimestamp;
                this.this$0 = $receiver;
                this.$pixelIDs = $pixelIDs;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        timeWindow = this.$timeWindowMins + "m";
                        queryTime = String.valueOf(this.$queryTimestamp);
                        eventCountDataByPixelAndCategoryDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(this.this$0, this.$pixelIDs, timeWindow, queryTime, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ Set<String> $pixelIDs;
                            final /* synthetic */ String $timeWindow;
                            final /* synthetic */ String $queryTime;
                            {
                                this.this$0 = $receiver;
                                this.$pixelIDs = $pixelIDs;
                                this.$timeWindow = $timeWindow;
                                this.$queryTime = $queryTime;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object object) {
                                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        Object[] objectArray = new String[]{"received", "sent", "capi_response_error", "capi_publish_success", "http_error", "kinesis_publish_success", "kinesis_response_error", "http_publish_success", "http_response_error"};
                                        this.label = 1;
                                        Object object3 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchEventDataByPixelsAndCategories(SetsKt.setOf((Object[])objectArray), this.$pixelIDs, this.$timeWindow, this.$queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                                        if (object3 != object2) return object3;
                                        return object2;
                                    }
                                    case 1: {
                                        void $result;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object3 = $result;
                                        return object3;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        domainDataByPixelAndCategoryDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(this.this$0, this.$pixelIDs, timeWindow, queryTime, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ Set<String> $pixelIDs;
                            final /* synthetic */ String $timeWindow;
                            final /* synthetic */ String $queryTime;
                            {
                                this.this$0 = $receiver;
                                this.$pixelIDs = $pixelIDs;
                                this.$timeWindow = $timeWindow;
                                this.$queryTime = $queryTime;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object object) {
                                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        Object[] objectArray = new String[]{"received", "sent"};
                                        this.label = 1;
                                        Object object3 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchDomainDataByPixelsAndCategories(SetsKt.setOf((Object[])objectArray), this.$pixelIDs, this.$timeWindow, this.$queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                                        if (object3 != object2) return object3;
                                        return object2;
                                    }
                                    case 1: {
                                        void $result;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object3 = $result;
                                        return object3;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        timestampsDataDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RangeVectorResponse>, Object>(this.this$0, queryTime, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ String $queryTime;
                            {
                                this.this$0 = $receiver;
                                this.$queryTime = $queryTime;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object object) {
                                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        this.label = 1;
                                        Object object3 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchRawLatestTimestampData(this.$queryTime, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                                        if (object3 != object2) return object3;
                                        return object2;
                                    }
                                    case 1: {
                                        void $result;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object3 = $result;
                                        return object3;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super RangeVectorResponse> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        var8_9 = new Deferred[]{eventCountDataByPixelAndCategoryDeferred, domainDataByPixelAndCategoryDeferred, timestampsDataDeferred};
                        this.L$0 = eventCountDataByPixelAndCategoryDeferred;
                        this.L$1 = domainDataByPixelAndCategoryDeferred;
                        this.L$2 = timestampsDataDeferred;
                        this.label = 1;
                        v0 = AwaitKt.awaitAll((Deferred[])var8_9, (Continuation)((Continuation)this));
                        if (v0 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl26
                    }
                    case 1: {
                        timestampsDataDeferred = (Deferred)this.L$2;
                        domainDataByPixelAndCategoryDeferred = (Deferred)this.L$1;
                        eventCountDataByPixelAndCategoryDeferred = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl26:
                        // 2 sources

                        this.L$0 = domainDataByPixelAndCategoryDeferred;
                        this.L$1 = timestampsDataDeferred;
                        this.L$2 = null;
                        this.label = 2;
                        v1 = eventCountDataByPixelAndCategoryDeferred.await((Continuation)this);
                        if (v1 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl39
                    }
                    case 2: {
                        timestampsDataDeferred = (Deferred)this.L$1;
                        domainDataByPixelAndCategoryDeferred = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl39:
                        // 2 sources

                        var9_10 = (RangeVectorResponse)v1;
                        this.L$0 = timestampsDataDeferred;
                        this.L$1 = var9_10;
                        this.label = 3;
                        v2 = domainDataByPixelAndCategoryDeferred.await((Continuation)this);
                        if (v2 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl52
                    }
                    case 3: {
                        var9_10 = (RangeVectorResponse)this.L$1;
                        timestampsDataDeferred = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl52:
                        // 2 sources

                        var10_11 = (RangeVectorResponse)v2;
                        this.L$0 = var9_10;
                        this.L$1 = var10_11;
                        this.label = 4;
                        v3 = timestampsDataDeferred.await((Continuation)this);
                        if (v3 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl65
                    }
                    case 4: {
                        var10_11 = (RangeVectorResponse)this.L$1;
                        var9_10 = (RangeVectorResponse)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl65:
                        // 2 sources

                        var11_12 = v3;
                        var12_13 = (RangeVectorResponse)var11_12;
                        var13_14 = var10_11;
                        var14_15 = var9_10;
                        return new EventMetricsRawPrometheusData(var14_15, var13_14, var12_13);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super EventMetricsRawPrometheusData> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    private final long fetchEventMetricsTimestampByFilter(Function1<? super RangeVectorResponse.Data.Result, Boolean> filteringFunction2, RangeVectorResponse timeStampData) {
        return timeStampData.filterAndMax(filteringFunction2);
    }

    @NotNull
    public EventCounter fetchEventCount(@NotNull RangeVectorResponse data, @NotNull Set<String> categories, @NotNull Set<String> pixelIDs, @Nullable RangeVectorResponse timestamps) {
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        Intrinsics.checkNotNullParameter(categories, (String)"categories");
        Intrinsics.checkNotNullParameter(pixelIDs, (String)"pixelIDs");
        return this.metricsUtil.fetchEventCount(data, categories, pixelIDs, timestamps);
    }

    private final EventCounter fetchEventCountByFilter(RangeVectorResponse data, Set<String> categories, Set<String> pixelIDs, RangeVectorResponse timeStampData) {
        Function1 filteringFunction2 = (Function1)new Function1<RangeVectorResponse.Data.Result, Boolean>(categories, pixelIDs){
            final /* synthetic */ Set<String> $categories;
            final /* synthetic */ Set<String> $pixelIDs;
            {
                this.$categories = $categories;
                this.$pixelIDs = $pixelIDs;
                super(1);
            }

            public final Boolean invoke(RangeVectorResponse.Data.Result result2) {
                Intrinsics.checkNotNullParameter((Object)result2, (String)"result");
                return CollectionsKt.contains((Iterable)this.$categories, (Object)result2.getMetric().getCategory()) && CollectionsKt.contains((Iterable)this.$pixelIDs, (Object)result2.getMetric().getPixel());
            }
        };
        long count = data.filterAndSum(filteringFunction2);
        long eventTimestamp = this.fetchEventMetricsTimestampByFilter((Function1<? super RangeVectorResponse.Data.Result, Boolean>)filteringFunction2, timeStampData);
        return new EventCounter(count, eventTimestamp);
    }

    /*
     * WARNING - void declaration
     */
    private final Map<String, EventCounter> fetchEventsBreakdown(RangeVectorResponse data, RangeVectorResponse timestamps, Set<String> categories, Set<String> pixelIDs) {
        void $this$mapKeysTo$iv$iv;
        void $this$mapKeys$iv;
        Map map;
        Map.Entry entry;
        Map.Entry entry2;
        void $this$mapValuesTo$iv$iv;
        Map $this$mapValues$iv;
        Function1 filteringFunction2 = (Function1)new Function1<RangeVectorResponse.Data.Result, Boolean>(categories, pixelIDs){
            final /* synthetic */ Set<String> $categories;
            final /* synthetic */ Set<String> $pixelIDs;
            {
                this.$categories = $categories;
                this.$pixelIDs = $pixelIDs;
                super(1);
            }

            public final Boolean invoke(RangeVectorResponse.Data.Result result2) {
                Intrinsics.checkNotNullParameter((Object)result2, (String)"result");
                return CollectionsKt.contains((Iterable)this.$categories, (Object)result2.getMetric().getCategory()) && CollectionsKt.contains((Iterable)this.$pixelIDs, (Object)result2.getMetric().getPixel());
            }
        };
        RangeVectorResponse rangeVectorResponse = timestamps;
        Map maxTimestamp = rangeVectorResponse != null ? rangeVectorResponse.filterByGroupByEventAggregateBy(filteringFunction2, RangeVectorResponse.Companion.max()) : null;
        Map map2 = data.filterByGroupByEventAggregateBy(filteringFunction2, RangeVectorResponse.Companion.summing());
        boolean $i$f$mapValues = false;
        void var9_9 = $this$mapValues$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
        boolean $i$f$mapValuesTo = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void it$iv$iv;
            entry2 = (Map.Entry)element$iv$iv$iv;
            Map map3 = destination$iv$iv;
            boolean bl = false;
            entry = (Map.Entry)element$iv$iv$iv;
            Object k = it$iv$iv.getKey();
            map = map3;
            boolean bl2 = false;
            String key = (String)entry.getKey();
            long value = ((Number)entry.getValue()).longValue();
            Object object = maxTimestamp;
            EventCounter eventCounter = new EventCounter(value, object != null && (object = (Long)object.get(key)) != null ? (Long)object : 0L);
            map.put(k, eventCounter);
        }
        $this$mapValues$iv = destination$iv$iv;
        boolean $i$f$mapKeys = false;
        $this$mapValuesTo$iv$iv = $this$mapKeys$iv;
        destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapKeys$iv.size()));
        boolean $i$f$mapKeysTo = false;
        $this$associateByTo$iv$iv$iv = $this$mapKeysTo$iv$iv.entrySet();
        $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void it$iv$iv;
            entry2 = (Map.Entry)element$iv$iv$iv;
            map = destination$iv$iv;
            boolean bl = false;
            String key = (String)entry2.getKey();
            entry = (Map.Entry)element$iv$iv$iv;
            String string = this.counter.decode(key);
            Map map4 = map;
            boolean bl3 = false;
            Object v = it$iv$iv.getValue();
            map4.put(string, v);
        }
        return destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    private final Map<String, EventCounter> fetchEventsBreakdown(RangeVectorResponse data, Set<String> categories) {
        void $this$mapKeysTo$iv$iv;
        void $this$mapKeys$iv;
        Map map;
        Map.Entry entry;
        Map.Entry entry2;
        void $this$mapValuesTo$iv$iv;
        Map $this$mapValues$iv;
        Function1 filteringFunction2 = (Function1)new Function1<RangeVectorResponse.Data.Result, Boolean>(categories){
            final /* synthetic */ Set<String> $categories;
            {
                this.$categories = $categories;
                super(1);
            }

            public final Boolean invoke(RangeVectorResponse.Data.Result result2) {
                Intrinsics.checkNotNullParameter((Object)result2, (String)"result");
                return CollectionsKt.contains((Iterable)this.$categories, (Object)result2.getMetric().getCategory());
            }
        };
        Map map2 = data.filterByGroupByEventAggregateBy(filteringFunction2, RangeVectorResponse.Companion.summing());
        boolean $i$f$mapValues = false;
        void var6_6 = $this$mapValues$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
        boolean $i$f$mapValuesTo = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void it$iv$iv;
            entry2 = (Map.Entry)element$iv$iv$iv;
            Map map3 = destination$iv$iv;
            boolean bl = false;
            entry = (Map.Entry)element$iv$iv$iv;
            Object k = it$iv$iv.getKey();
            map = map3;
            boolean bl2 = false;
            long value = ((Number)entry.getValue()).longValue();
            EventCounter eventCounter = new EventCounter(value, 0L, 2, null);
            map.put(k, eventCounter);
        }
        $this$mapValues$iv = destination$iv$iv;
        boolean $i$f$mapKeys = false;
        $this$mapValuesTo$iv$iv = $this$mapKeys$iv;
        destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapKeys$iv.size()));
        boolean $i$f$mapKeysTo = false;
        $this$associateByTo$iv$iv$iv = $this$mapKeysTo$iv$iv.entrySet();
        $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void it$iv$iv;
            entry2 = (Map.Entry)element$iv$iv$iv;
            map = destination$iv$iv;
            boolean bl = false;
            String key = (String)entry2.getKey();
            entry = (Map.Entry)element$iv$iv$iv;
            String string = this.counter.decode(key);
            Map map4 = map;
            boolean bl3 = false;
            Object v = it$iv$iv.getValue();
            map4.put(string, v);
        }
        return destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    private final Map<String, Long> fetchDomainsBreakdown(RangeVectorResponse data, Set<String> categories, Set<String> pixelIDs) {
        void $this$mapKeysTo$iv$iv;
        void $this$mapKeys$iv;
        Function1 filteringFunction2 = (Function1)new Function1<RangeVectorResponse.Data.Result, Boolean>(categories, pixelIDs){
            final /* synthetic */ Set<String> $categories;
            final /* synthetic */ Set<String> $pixelIDs;
            {
                this.$categories = $categories;
                this.$pixelIDs = $pixelIDs;
                super(1);
            }

            public final Boolean invoke(RangeVectorResponse.Data.Result result2) {
                Intrinsics.checkNotNullParameter((Object)result2, (String)"result");
                return CollectionsKt.contains((Iterable)this.$categories, (Object)result2.getMetric().getCategory()) && CollectionsKt.contains((Iterable)this.$pixelIDs, (Object)result2.getMetric().getPixel());
            }
        };
        Map map = data.filterByGroupByEventAggregateBy(filteringFunction2, RangeVectorResponse.Companion.summing());
        boolean $i$f$mapKeys = false;
        void var7_7 = $this$mapKeys$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapKeys$iv.size()));
        boolean $i$f$mapKeysTo = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapKeysTo$iv$iv.entrySet();
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void it$iv$iv;
            Map.Entry entry = (Map.Entry)element$iv$iv$iv;
            Map map2 = destination$iv$iv;
            boolean bl = false;
            String key = (String)entry.getKey();
            Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
            String string = this.counter.decode(key);
            Map map3 = map2;
            boolean bl2 = false;
            Object v = it$iv$iv.getValue();
            map3.put(string, v);
        }
        return destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    private final Map<String, Long> fetchEventCountByCategory(RangeVectorResponse data, Set<String> categories) {
        void $this$mapKeysTo$iv$iv;
        void $this$mapKeys$iv;
        Function1 filteringFunction2 = (Function1)new Function1<RangeVectorResponse.Data.Result, Boolean>(categories){
            final /* synthetic */ Set<String> $categories;
            {
                this.$categories = $categories;
                super(1);
            }

            public final Boolean invoke(RangeVectorResponse.Data.Result result2) {
                Intrinsics.checkNotNullParameter((Object)result2, (String)"result");
                return CollectionsKt.contains((Iterable)this.$categories, (Object)result2.getMetric().getCategory());
            }
        };
        Map map = data.filterByGroupByCategoryAggregateBy(filteringFunction2, RangeVectorResponse.Companion.summing());
        boolean $i$f$mapKeys = false;
        void var6_6 = $this$mapKeys$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapKeys$iv.size()));
        boolean $i$f$mapKeysTo = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapKeysTo$iv$iv.entrySet();
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void it$iv$iv;
            Map.Entry entry = (Map.Entry)element$iv$iv$iv;
            Map map2 = destination$iv$iv;
            boolean bl = false;
            String key = (String)entry.getKey();
            Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
            String string = this.counter.decode(key);
            Map map3 = map2;
            boolean bl2 = false;
            Object v = it$iv$iv.getValue();
            map3.put(string, v);
        }
        return destination$iv$iv;
    }

    @Nullable
    public Object fetchEndpointMetrics(int timeWindowMins, @Nullable String type, @NotNull Continuation<? super EndpointMetricsSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EndpointMetricsSnapshot>, Object>(timeWindowMins, type, this, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ int $timeWindowMins;
            final /* synthetic */ String $type;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            {
                this.$timeWindowMins = $timeWindowMins;
                this.$type = $type;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                block10: {
                    var21_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)var1_1);
                            $this$coroutineScope = (CoroutineScope)this.L$0;
                            timeWindow = this.$timeWindowMins + "m";
                            endPointList = new ArrayList<String>();
                            if (Intrinsics.areEqual((Object)this.$type, (Object)"capig")) {
                                CollectionsKt.addAll((Collection)endPointList, (Object[])PrometheusMetricsAggregator.Companion.getCAPIG_ENDPOINTS());
                            }
                            if (Intrinsics.areEqual((Object)this.$type, (Object)"hub")) {
                                CollectionsKt.addAll((Collection)endPointList, (Object[])PrometheusMetricsAggregator.Companion.getHUB_MT_ENDPOINTS());
                            }
                            if (Intrinsics.areEqual((Object)this.$type, (Object)"producer")) {
                                CollectionsKt.addAll((Collection)endPointList, (Object[])PrometheusMetricsAggregator.Companion.getPRODUCER_ENDPOINTS());
                            }
                            if (!(((Collection)endPointList).isEmpty() == false)) break;
                            endpointMetrics = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends EventCounter>>, Object>(this.this$0, endPointList, timeWindow, null){
                                int label;
                                final /* synthetic */ PrometheusMetricsAggregator this$0;
                                final /* synthetic */ ArrayList<String> $endPointList;
                                final /* synthetic */ String $timeWindow;
                                {
                                    this.this$0 = $receiver;
                                    this.$endPointList = $endPointList;
                                    this.$timeWindow = $timeWindow;
                                    super(2, $completion);
                                }

                                /*
                                 * WARNING - void declaration
                                 * Enabled force condition propagation
                                 * Lifted jumps to return sites
                                 */
                                public final Object invokeSuspend(Object object) {
                                    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)object);
                                            Collection $this$toTypedArray$iv = this.$endPointList;
                                            boolean $i$f$toTypedArray = false;
                                            Collection thisCollection$iv = $this$toTypedArray$iv;
                                            this.label = 1;
                                            Object object3 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchIngressHitByRegex(thisCollection$iv.toArray(new String[0]), this.$timeWindow, (Continuation<? super Map<String, EventCounter>>)((Continuation)this));
                                            if (object3 != object2) return object3;
                                            return object2;
                                        }
                                        case 1: {
                                            void $result;
                                            ResultKt.throwOnFailure((Object)$result);
                                            Object object3 = $result;
                                            return object3;
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                }

                                public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, EventCounter>> p2) {
                                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (int)3, null);
                            this.L$0 = endPointList;
                            this.label = 1;
                            v0 = endpointMetrics.await((Continuation)this);
                            if (v0 == var21_2) {
                                return var21_2;
                            }
                            ** GOTO lbl29
                        }
                        case 1: {
                            endPointList = (ArrayList<String>)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl29:
                            // 2 sources

                            result = (Map)v0;
                            $this$associateBy$iv = endPointList;
                            $i$f$associateBy = false;
                            capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
                            var11_11 = $this$associateBy$iv;
                            destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                            $i$f$associateByTo = false;
                            for (T element$iv$iv : $this$associateByTo$iv$iv) {
                                var16_16 = (String)element$iv$iv;
                                var18_18 = destination$iv$iv;
                                $i$a$-associateBy-PrometheusMetricsAggregator$fetchEndpointMetrics$2$endpointHitMap$1 = false;
                                it = (String)element$iv$iv;
                                var19_19 = it;
                                $i$a$-associateBy-PrometheusMetricsAggregator$fetchEndpointMetrics$2$endpointHitMap$2 = false;
                                v1 = (EventCounter)result.get(it);
                                if (v1 == null) {
                                    v1 = new EventCounter(0L, 0L, 2, null);
                                }
                                var20_20 = v1;
                                var18_18.put(var19_19, var20_20);
                            }
                            endpointHitMap = destination$iv$iv;
                            v2 = new EndpointMetricsSnapshot(endpointHitMap);
                            break block10;
                        }
                    }
                    v2 = new EndpointMetricsSnapshot(MapsKt.emptyMap());
                }
                return v2;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super EndpointMetricsSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchHeadlessAPIMetrics(int timeWindowMins, @NotNull Continuation<? super HeadlessAPISnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super HeadlessAPISnapshot>, Object>(timeWindowMins, this, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ int $timeWindowMins;
            final /* synthetic */ PrometheusMetricsAggregator this$0;
            {
                this.$timeWindowMins = $timeWindowMins;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        timeWindow = this.$timeWindowMins + "m";
                        headlessAPIMetrics = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends EventCounter>>, Object>(this.this$0, timeWindow, null){
                            int label;
                            final /* synthetic */ PrometheusMetricsAggregator this$0;
                            final /* synthetic */ String $timeWindow;
                            {
                                this.this$0 = $receiver;
                                this.$timeWindow = $timeWindow;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object object) {
                                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        this.label = 1;
                                        Object object3 = PrometheusMetricsAggregator.access$getPrometheusQueries$p(this.this$0).fetchHeadlessAPIByRegex(this.$timeWindow, (Continuation<? super Map<String, EventCounter>>)((Continuation)this));
                                        if (object3 != object2) return object3;
                                        return object2;
                                    }
                                    case 1: {
                                        void $result;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object3 = $result;
                                        return object3;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, EventCounter>> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        this.label = 1;
                        v0 = headlessAPIMetrics.await((Continuation)this);
                        if (v0 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        result = (Map)v0;
                        return new HeadlessAPISnapshot(result);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super HeadlessAPISnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object fetchEventMetricsPerPixel(@NotNull List<String> var1_1, int var2_2, long var3_3, @NotNull Continuation<? super Map<String, EventMetricsSnapshot>> $completion) {
        if (!($completion instanceof fetchEventMetricsPerPixel.1)) ** GOTO lbl-1000
        var15_5 = $completion;
        if ((var15_5.label & -2147483648) != 0) {
            var15_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ PrometheusMetricsAggregator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchEventMetricsPerPixel(null, 0, 0L, (Continuation<? super Map<String, EventMetricsSnapshot>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (this.checkMaxNumberOfIDs(pixelIDs.size())) {
                    throw new IllegalArgumentException("Too many pixels or datasets in prometheus query");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = pixelIDs;
                $continuation.label = 1;
                v0 = TimeoutKt.withTimeout((long)40000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EventMetricsRawPrometheusData>, Object>(this, (List<String>)pixelIDs, (int)timeWindowMins, (long)queryTimestamp, null){
                    int label;
                    final /* synthetic */ PrometheusMetricsAggregator this$0;
                    final /* synthetic */ List<String> $pixelIDs;
                    final /* synthetic */ int $timeWindowMins;
                    final /* synthetic */ long $queryTimestamp;
                    {
                        this.this$0 = $receiver;
                        this.$pixelIDs = $pixelIDs;
                        this.$timeWindowMins = $timeWindowMins;
                        this.$queryTimestamp = $queryTimestamp;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object object) {
                        Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                this.label = 1;
                                Object object3 = PrometheusMetricsAggregator.access$fetchEventMetricsRawPrometheusData(this.this$0, CollectionsKt.toSet((Iterable)this.$pixelIDs), this.$timeWindowMins, this.$queryTimestamp, (Continuation)this);
                                if (object3 != object2) return object3;
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object3 = $result;
                                return object3;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super EventMetricsRawPrometheusData> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v0 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                pixelIDs = (List)$continuation.L$1;
                this = (PrometheusMetricsAggregator)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                eventMetricsRawPrometheusData = (EventMetricsRawPrometheusData)v0;
                eventMetricsPerPixel = new LinkedHashMap<K, V>();
                $this$forEach$iv = pixelIDs;
                $i$f$forEach = false;
                for (T element$iv : $this$forEach$iv) {
                    it = (String)element$iv;
                    $i$a$-forEach-PrometheusMetricsAggregator$fetchEventMetricsPerPixel$2 = false;
                    eventMetricsPerPixel.put(it, this.fetchEventMetricSnapshotInternal(eventMetricsRawPrometheusData, SetsKt.setOf((Object)it)));
                }
                return eventMetricsPerPixel;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object fetchCloudbridgeMetrics(int var1_1, long var2_2, @NotNull Continuation<? super Map<String, String>> $completion) {
        if (!($completion instanceof fetchCloudbridgeMetrics.1)) ** GOTO lbl-1000
        var19_4 = $completion;
        if ((var19_4.label & -2147483648) != 0) {
            var19_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PrometheusMetricsAggregator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchCloudbridgeMetrics(0, 0L, (Continuation<? super Map<String, String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var20_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                timeWindow = (int)timeWindowMins + "m";
                $continuation.label = 1;
                v0 = this.prometheusQueries.fetchCloudbridgeMetrics(timeWindow, (long)queryTimestamp, (Continuation<? super RangeVectorResponse>)$continuation);
                if (v0 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl21
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl21:
                // 2 sources

                metrics = (RangeVectorResponse)v0;
                $this$associate$iv = SequencesKt.mapNotNull((Sequence)CollectionsKt.asSequence((Iterable)metrics.getResponse().getResult()), (Function1)fetchCloudbridgeMetrics.result.1.INSTANCE);
                $i$f$associate = false;
                var10_11 = $this$associate$iv;
                destination$iv$iv = new LinkedHashMap<K, V>();
                $i$f$associateTo = false;
                for (E element$iv$iv : $this$associateTo$iv$iv) {
                    var15_16 = destination$iv$iv;
                    it = (Pair)element$iv$iv;
                    $i$a$-associate-PrometheusMetricsAggregator$fetchCloudbridgeMetrics$result$2 = false;
                    var16_17 = it;
                    var15_16.put(var16_17.getFirst(), var16_17.getSecond());
                }
                result = destination$iv$iv;
                return result;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final boolean checkMaxNumberOfIDs(int size) {
        return size > 20;
    }

    public static final /* synthetic */ Object access$fetchLiteEventMetrics(PrometheusMetricsAggregator $this, List tenantIDs, List pixelIDs, int timeWindowMins, long queryTimestamp, Continuation $completion) {
        return $this.fetchLiteEventMetrics(tenantIDs, pixelIDs, timeWindowMins, queryTimestamp, (Continuation<? super EventMetricsSnapshot>)$completion);
    }

    public static final /* synthetic */ Object access$fetchLiteEventMetricsRawPrometheusData(PrometheusMetricsAggregator $this, Set pixelIDs, int timeWindowMins, long queryTimestamp, Continuation $completion) {
        return $this.fetchLiteEventMetricsRawPrometheusData(pixelIDs, timeWindowMins, queryTimestamp, (Continuation<? super RangeVectorResponse>)$completion);
    }

    public static final /* synthetic */ Object access$collectEventData(PrometheusMetricsAggregator $this, List pixelIDs, List tenantIDs, Continuation $completion) {
        return $this.collectEventData(pixelIDs, tenantIDs, (Continuation<? super EventData>)$completion);
    }

    public static final /* synthetic */ Map access$createEventBreakdown(PrometheusMetricsAggregator $this, List eventNames, Map eventCounts) {
        return $this.createEventBreakdown(eventNames, eventCounts);
    }

    public static final /* synthetic */ Map access$fetchEventsBreakdown(PrometheusMetricsAggregator $this, RangeVectorResponse data, RangeVectorResponse timestamps, Set categories, Set pixelIDs) {
        return $this.fetchEventsBreakdown(data, timestamps, categories, pixelIDs);
    }

    public static final /* synthetic */ Object access$fetchAllEventCounts(PrometheusMetricsAggregator $this, RangeVectorResponse metricsFromProm, Set pixelIDSet, Continuation $completion) {
        return $this.fetchAllEventCounts(metricsFromProm, pixelIDSet, (Continuation<? super EventCounts>)$completion);
    }

    public static final /* synthetic */ Counters access$getCounter$p(PrometheusMetricsAggregator $this) {
        return $this.counter;
    }

    public static final /* synthetic */ EventMetricsService access$getEventMetricsService$p(PrometheusMetricsAggregator $this) {
        return $this.eventMetricsService;
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(PrometheusMetricsAggregator $this) {
        return $this.clusterMetadata;
    }

    public static final /* synthetic */ PrometheusQueries access$getPrometheusQueries$p(PrometheusMetricsAggregator $this) {
        return $this.prometheusQueries;
    }

    public static final /* synthetic */ boolean access$checkMaxNumberOfIDs(PrometheusMetricsAggregator $this, int size) {
        return $this.checkMaxNumberOfIDs(size);
    }

    public static final /* synthetic */ EventCounter access$fetchEventCountByFilter(PrometheusMetricsAggregator $this, RangeVectorResponse data, Set categories, Set pixelIDs, RangeVectorResponse timeStampData) {
        return $this.fetchEventCountByFilter(data, categories, pixelIDs, timeStampData);
    }

    public static final /* synthetic */ Map access$fetchEventCountByCategory(PrometheusMetricsAggregator $this, RangeVectorResponse data, Set categories) {
        return $this.fetchEventCountByCategory(data, categories);
    }

    public static final /* synthetic */ Map access$fetchEventsBreakdown(PrometheusMetricsAggregator $this, RangeVectorResponse data, Set categories) {
        return $this.fetchEventsBreakdown(data, categories);
    }

    public static final /* synthetic */ Object access$fetchEventMetricsRawPrometheusData(PrometheusMetricsAggregator $this, Set pixelIDs, int timeWindowMins, long queryTimestamp, Continuation $completion) {
        return $this.fetchEventMetricsRawPrometheusData(pixelIDs, timeWindowMins, queryTimestamp, (Continuation<? super EventMetricsRawPrometheusData>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u000e\u0010\u000b\u001a\u00020\fX\u0086T\u00a2\u0006\u0002\n\u0000R\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/PrometheusMetricsAggregator$Companion;", "", "()V", "CAPIG_ENDPOINTS", "", "", "getCAPIG_ENDPOINTS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "HUB_MT_ENDPOINTS", "getHUB_MT_ENDPOINTS", "MAX_NUMBER_OF_PIXELS_IN_QUERY", "", "PRODUCER_ENDPOINTS", "getPRODUCER_ENDPOINTS", "PROM_UI_QUERY_TIMEOUT_MS", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String[] getCAPIG_ENDPOINTS() {
            return CAPIG_ENDPOINTS;
        }

        @NotNull
        public final String[] getHUB_MT_ENDPOINTS() {
            return HUB_MT_ENDPOINTS;
        }

        @NotNull
        public final String[] getPRODUCER_ENDPOINTS() {
            return PRODUCER_ENDPOINTS;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020!H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/PrometheusMetricsAggregator$EventCounts;", "", "success", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "attempts", "errors", "kinesisSuccess", "kinesisErrors", "httpPublishSuccess", "httpPublishError", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;)V", "getAttempts", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "getErrors", "getHttpPublishError", "getHttpPublishSuccess", "getKinesisErrors", "getKinesisSuccess", "getSuccess", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
    private static final class EventCounts {
        @NotNull
        private final EventCounter success;
        @NotNull
        private final EventCounter attempts;
        @NotNull
        private final EventCounter errors;
        @NotNull
        private final EventCounter kinesisSuccess;
        @NotNull
        private final EventCounter kinesisErrors;
        @NotNull
        private final EventCounter httpPublishSuccess;
        @NotNull
        private final EventCounter httpPublishError;

        public EventCounts(@NotNull EventCounter success, @NotNull EventCounter attempts, @NotNull EventCounter errors2, @NotNull EventCounter kinesisSuccess, @NotNull EventCounter kinesisErrors, @NotNull EventCounter httpPublishSuccess, @NotNull EventCounter httpPublishError) {
            Intrinsics.checkNotNullParameter((Object)success, (String)"success");
            Intrinsics.checkNotNullParameter((Object)attempts, (String)"attempts");
            Intrinsics.checkNotNullParameter((Object)errors2, (String)"errors");
            Intrinsics.checkNotNullParameter((Object)kinesisSuccess, (String)"kinesisSuccess");
            Intrinsics.checkNotNullParameter((Object)kinesisErrors, (String)"kinesisErrors");
            Intrinsics.checkNotNullParameter((Object)httpPublishSuccess, (String)"httpPublishSuccess");
            Intrinsics.checkNotNullParameter((Object)httpPublishError, (String)"httpPublishError");
            this.success = success;
            this.attempts = attempts;
            this.errors = errors2;
            this.kinesisSuccess = kinesisSuccess;
            this.kinesisErrors = kinesisErrors;
            this.httpPublishSuccess = httpPublishSuccess;
            this.httpPublishError = httpPublishError;
        }

        @NotNull
        public final EventCounter getSuccess() {
            return this.success;
        }

        @NotNull
        public final EventCounter getAttempts() {
            return this.attempts;
        }

        @NotNull
        public final EventCounter getErrors() {
            return this.errors;
        }

        @NotNull
        public final EventCounter getKinesisSuccess() {
            return this.kinesisSuccess;
        }

        @NotNull
        public final EventCounter getKinesisErrors() {
            return this.kinesisErrors;
        }

        @NotNull
        public final EventCounter getHttpPublishSuccess() {
            return this.httpPublishSuccess;
        }

        @NotNull
        public final EventCounter getHttpPublishError() {
            return this.httpPublishError;
        }

        @NotNull
        public final EventCounter component1() {
            return this.success;
        }

        @NotNull
        public final EventCounter component2() {
            return this.attempts;
        }

        @NotNull
        public final EventCounter component3() {
            return this.errors;
        }

        @NotNull
        public final EventCounter component4() {
            return this.kinesisSuccess;
        }

        @NotNull
        public final EventCounter component5() {
            return this.kinesisErrors;
        }

        @NotNull
        public final EventCounter component6() {
            return this.httpPublishSuccess;
        }

        @NotNull
        public final EventCounter component7() {
            return this.httpPublishError;
        }

        @NotNull
        public final EventCounts copy(@NotNull EventCounter success, @NotNull EventCounter attempts, @NotNull EventCounter errors2, @NotNull EventCounter kinesisSuccess, @NotNull EventCounter kinesisErrors, @NotNull EventCounter httpPublishSuccess, @NotNull EventCounter httpPublishError) {
            Intrinsics.checkNotNullParameter((Object)success, (String)"success");
            Intrinsics.checkNotNullParameter((Object)attempts, (String)"attempts");
            Intrinsics.checkNotNullParameter((Object)errors2, (String)"errors");
            Intrinsics.checkNotNullParameter((Object)kinesisSuccess, (String)"kinesisSuccess");
            Intrinsics.checkNotNullParameter((Object)kinesisErrors, (String)"kinesisErrors");
            Intrinsics.checkNotNullParameter((Object)httpPublishSuccess, (String)"httpPublishSuccess");
            Intrinsics.checkNotNullParameter((Object)httpPublishError, (String)"httpPublishError");
            return new EventCounts(success, attempts, errors2, kinesisSuccess, kinesisErrors, httpPublishSuccess, httpPublishError);
        }

        public static /* synthetic */ EventCounts copy$default(EventCounts eventCounts, EventCounter eventCounter, EventCounter eventCounter2, EventCounter eventCounter3, EventCounter eventCounter4, EventCounter eventCounter5, EventCounter eventCounter6, EventCounter eventCounter7, int n, Object object) {
            if ((n & 1) != 0) {
                eventCounter = eventCounts.success;
            }
            if ((n & 2) != 0) {
                eventCounter2 = eventCounts.attempts;
            }
            if ((n & 4) != 0) {
                eventCounter3 = eventCounts.errors;
            }
            if ((n & 8) != 0) {
                eventCounter4 = eventCounts.kinesisSuccess;
            }
            if ((n & 0x10) != 0) {
                eventCounter5 = eventCounts.kinesisErrors;
            }
            if ((n & 0x20) != 0) {
                eventCounter6 = eventCounts.httpPublishSuccess;
            }
            if ((n & 0x40) != 0) {
                eventCounter7 = eventCounts.httpPublishError;
            }
            return eventCounts.copy(eventCounter, eventCounter2, eventCounter3, eventCounter4, eventCounter5, eventCounter6, eventCounter7);
        }

        @NotNull
        public String toString() {
            return "EventCounts(success=" + this.success + ", attempts=" + this.attempts + ", errors=" + this.errors + ", kinesisSuccess=" + this.kinesisSuccess + ", kinesisErrors=" + this.kinesisErrors + ", httpPublishSuccess=" + this.httpPublishSuccess + ", httpPublishError=" + this.httpPublishError + ")";
        }

        public int hashCode() {
            int result2 = this.success.hashCode();
            result2 = result2 * 31 + this.attempts.hashCode();
            result2 = result2 * 31 + this.errors.hashCode();
            result2 = result2 * 31 + this.kinesisSuccess.hashCode();
            result2 = result2 * 31 + this.kinesisErrors.hashCode();
            result2 = result2 * 31 + this.httpPublishSuccess.hashCode();
            result2 = result2 * 31 + this.httpPublishError.hashCode();
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EventCounts)) {
                return false;
            }
            EventCounts eventCounts = (EventCounts)other;
            if (!Intrinsics.areEqual((Object)this.success, (Object)eventCounts.success)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.attempts, (Object)eventCounts.attempts)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.errors, (Object)eventCounts.errors)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.kinesisSuccess, (Object)eventCounts.kinesisSuccess)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.kinesisErrors, (Object)eventCounts.kinesisErrors)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.httpPublishSuccess, (Object)eventCounts.httpPublishSuccess)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.httpPublishError, (Object)eventCounts.httpPublishError);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BW\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\u0002\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003Je\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/PrometheusMetricsAggregator$EventData;", "", "receivedEventNames", "", "", "sentEventNames", "domainNames", "receivedEventCount", "", "", "sentEventCount", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "getDomainNames", "()Ljava/util/List;", "getReceivedEventCount", "()Ljava/util/Map;", "getReceivedEventNames", "getSentEventCount", "getSentEventNames", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
    private static final class EventData {
        @NotNull
        private final List<String> receivedEventNames;
        @NotNull
        private final List<String> sentEventNames;
        @NotNull
        private final List<String> domainNames;
        @NotNull
        private final Map<String, Long> receivedEventCount;
        @NotNull
        private final Map<String, Long> sentEventCount;

        public EventData(@NotNull List<String> receivedEventNames, @NotNull List<String> sentEventNames, @NotNull List<String> domainNames, @NotNull Map<String, Long> receivedEventCount, @NotNull Map<String, Long> sentEventCount) {
            Intrinsics.checkNotNullParameter(receivedEventNames, (String)"receivedEventNames");
            Intrinsics.checkNotNullParameter(sentEventNames, (String)"sentEventNames");
            Intrinsics.checkNotNullParameter(domainNames, (String)"domainNames");
            Intrinsics.checkNotNullParameter(receivedEventCount, (String)"receivedEventCount");
            Intrinsics.checkNotNullParameter(sentEventCount, (String)"sentEventCount");
            this.receivedEventNames = receivedEventNames;
            this.sentEventNames = sentEventNames;
            this.domainNames = domainNames;
            this.receivedEventCount = receivedEventCount;
            this.sentEventCount = sentEventCount;
        }

        @NotNull
        public final List<String> getReceivedEventNames() {
            return this.receivedEventNames;
        }

        @NotNull
        public final List<String> getSentEventNames() {
            return this.sentEventNames;
        }

        @NotNull
        public final List<String> getDomainNames() {
            return this.domainNames;
        }

        @NotNull
        public final Map<String, Long> getReceivedEventCount() {
            return this.receivedEventCount;
        }

        @NotNull
        public final Map<String, Long> getSentEventCount() {
            return this.sentEventCount;
        }

        @NotNull
        public final List<String> component1() {
            return this.receivedEventNames;
        }

        @NotNull
        public final List<String> component2() {
            return this.sentEventNames;
        }

        @NotNull
        public final List<String> component3() {
            return this.domainNames;
        }

        @NotNull
        public final Map<String, Long> component4() {
            return this.receivedEventCount;
        }

        @NotNull
        public final Map<String, Long> component5() {
            return this.sentEventCount;
        }

        @NotNull
        public final EventData copy(@NotNull List<String> receivedEventNames, @NotNull List<String> sentEventNames, @NotNull List<String> domainNames, @NotNull Map<String, Long> receivedEventCount, @NotNull Map<String, Long> sentEventCount) {
            Intrinsics.checkNotNullParameter(receivedEventNames, (String)"receivedEventNames");
            Intrinsics.checkNotNullParameter(sentEventNames, (String)"sentEventNames");
            Intrinsics.checkNotNullParameter(domainNames, (String)"domainNames");
            Intrinsics.checkNotNullParameter(receivedEventCount, (String)"receivedEventCount");
            Intrinsics.checkNotNullParameter(sentEventCount, (String)"sentEventCount");
            return new EventData(receivedEventNames, sentEventNames, domainNames, receivedEventCount, sentEventCount);
        }

        public static /* synthetic */ EventData copy$default(EventData eventData, List list, List list2, List list3, Map map, Map map2, int n, Object object) {
            if ((n & 1) != 0) {
                list = eventData.receivedEventNames;
            }
            if ((n & 2) != 0) {
                list2 = eventData.sentEventNames;
            }
            if ((n & 4) != 0) {
                list3 = eventData.domainNames;
            }
            if ((n & 8) != 0) {
                map = eventData.receivedEventCount;
            }
            if ((n & 0x10) != 0) {
                map2 = eventData.sentEventCount;
            }
            return eventData.copy(list, list2, list3, map, map2);
        }

        @NotNull
        public String toString() {
            return "EventData(receivedEventNames=" + this.receivedEventNames + ", sentEventNames=" + this.sentEventNames + ", domainNames=" + this.domainNames + ", receivedEventCount=" + this.receivedEventCount + ", sentEventCount=" + this.sentEventCount + ")";
        }

        public int hashCode() {
            int result2 = ((Object)this.receivedEventNames).hashCode();
            result2 = result2 * 31 + ((Object)this.sentEventNames).hashCode();
            result2 = result2 * 31 + ((Object)this.domainNames).hashCode();
            result2 = result2 * 31 + ((Object)this.receivedEventCount).hashCode();
            result2 = result2 * 31 + ((Object)this.sentEventCount).hashCode();
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EventData)) {
                return false;
            }
            EventData eventData = (EventData)other;
            if (!Intrinsics.areEqual(this.receivedEventNames, eventData.receivedEventNames)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.sentEventNames, eventData.sentEventNames)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.domainNames, eventData.domainNames)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.receivedEventCount, eventData.receivedEventCount)) {
                return false;
            }
            return Intrinsics.areEqual(this.sentEventCount, eventData.sentEventCount);
        }
    }
}

