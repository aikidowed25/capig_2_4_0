/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.LcsServiceResourceTelemetryMetrics
 *  com.facebook.business.cloudbridge.cb.telemetry.TelemetryServiceResourceMetrics
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchClient
 *  software.amazon.awssdk.services.cloudwatch.model.CloudWatchRequest
 *  software.amazon.awssdk.services.cloudwatch.model.Dimension
 *  software.amazon.awssdk.services.cloudwatch.model.GetMetricDataRequest
 *  software.amazon.awssdk.services.cloudwatch.model.Metric
 *  software.amazon.awssdk.services.cloudwatch.model.MetricDataQuery
 *  software.amazon.awssdk.services.cloudwatch.model.MetricDataResult
 *  software.amazon.awssdk.services.cloudwatch.model.MetricStat
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers;

import com.facebook.business.cloudbridge.cb.telemetry.LcsServiceResourceTelemetryMetrics;
import com.facebook.business.cloudbridge.cb.telemetry.TelemetryServiceResourceMetrics;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.ServiceMetricDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.helpers.AppRunnerServiceDetails;
import com.facebook.business.cloudbridge.cb.telemetry.impl.helpers.ApprunnerServiceHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import java.time.Duration;
import java.time.Instant;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.cloudwatch.CloudWatchClient;
import software.amazon.awssdk.services.cloudwatch.model.CloudWatchRequest;
import software.amazon.awssdk.services.cloudwatch.model.Dimension;
import software.amazon.awssdk.services.cloudwatch.model.GetMetricDataRequest;
import software.amazon.awssdk.services.cloudwatch.model.Metric;
import software.amazon.awssdk.services.cloudwatch.model.MetricDataQuery;
import software.amazon.awssdk.services.cloudwatch.model.MetricDataResult;
import software.amazon.awssdk.services.cloudwatch.model.MetricStat;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0002J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\bH\u0086@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/ServiceMetricDriver;", "", "cloudwatchClient", "Lsoftware/amazon/awssdk/services/cloudwatch/CloudWatchClient;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "(Lsoftware/amazon/awssdk/services/cloudwatch/CloudWatchClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;)V", "getAllMetric", "", "", "", "serviceDetails", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/helpers/AppRunnerServiceDetails;", "getTelemetryMetrics", "Lcom/facebook/business/cloudbridge/cb/telemetry/TelemetryServiceResourceMetrics;", "metricDataQuery", "Lsoftware/amazon/awssdk/services/cloudwatch/model/MetricDataQuery;", "lcsServiceResourceTelemetryMetrics", "Lcom/facebook/business/cloudbridge/cb/telemetry/LcsServiceResourceTelemetryMetrics;", "stat", "serviceMetrics", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class ServiceMetricDriver {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudWatchClient cloudwatchClient;
    @NotNull
    private final ClusterDataService clusterDataService;
    private static final long MINUTES_TIMEFRAME = 15L;
    private static final int SECONDS_TIMEFRAME = 900;
    @NotNull
    private static final String METRIC_STAT_AVERAGE = "Average";
    @NotNull
    private static final String METRIC_STAT_MAX = "Maximum";
    @NotNull
    private static final String METRIC_STAT_SUM = "Sum";
    @NotNull
    private static final String METRIC_STAT_PERCENT_NINETY = "p90";
    @NotNull
    private static final String NAMESPACE = "AWS/AppRunner";

    @Inject
    public ServiceMetricDriver(@Named(value="Infra Core CloudWatchClient") @NotNull CloudWatchClient cloudwatchClient, @NotNull ClusterDataService clusterDataService) {
        Intrinsics.checkNotNullParameter((Object)cloudwatchClient, (String)"cloudwatchClient");
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        this.cloudwatchClient = cloudwatchClient;
        this.clusterDataService = clusterDataService;
    }

    private final Map<String, Double> getAllMetric(AppRunnerServiceDetails serviceDetails) {
        MetricDataQuery[] metricDataQueryArray = new MetricDataQuery[]{this.metricDataQuery(LcsServiceResourceTelemetryMetrics.CPU, METRIC_STAT_MAX, serviceDetails), this.metricDataQuery(LcsServiceResourceTelemetryMetrics.MEMORY, METRIC_STAT_MAX, serviceDetails), this.metricDataQuery(LcsServiceResourceTelemetryMetrics.ACTIVE_INSTANCE, METRIC_STAT_MAX, serviceDetails), this.metricDataQuery(LcsServiceResourceTelemetryMetrics.CPU, METRIC_STAT_AVERAGE, serviceDetails), this.metricDataQuery(LcsServiceResourceTelemetryMetrics.MEMORY, METRIC_STAT_AVERAGE, serviceDetails), this.metricDataQuery(LcsServiceResourceTelemetryMetrics.ACTIVE_INSTANCE, METRIC_STAT_AVERAGE, serviceDetails), this.metricDataQuery(LcsServiceResourceTelemetryMetrics.NUM_REQUEST, METRIC_STAT_SUM, serviceDetails), this.metricDataQuery(LcsServiceResourceTelemetryMetrics.HTTP_SUCCESS, METRIC_STAT_SUM, serviceDetails), this.metricDataQuery(LcsServiceResourceTelemetryMetrics.HTTP_CLIENT_ERROR, METRIC_STAT_SUM, serviceDetails), this.metricDataQuery(LcsServiceResourceTelemetryMetrics.HTTP_SERVER_ERROR, METRIC_STAT_SUM, serviceDetails), this.metricDataQuery(LcsServiceResourceTelemetryMetrics.LATENCY, METRIC_STAT_PERCENT_NINETY, serviceDetails), this.metricDataQuery(LcsServiceResourceTelemetryMetrics.CONCURRENCY, METRIC_STAT_MAX, serviceDetails)};
        CloudWatchRequest cloudWatchRequest = GetMetricDataRequest.builder().startTime(Instant.now().minus(Duration.ofMinutes(15L))).endTime(Instant.now()).metricDataQueries((Collection)CollectionsKt.listOf((Object[])metricDataQueryArray)).build();
        Intrinsics.checkNotNullExpressionValue((Object)cloudWatchRequest, (String)"build(...)");
        GetMetricDataRequest request = (GetMetricDataRequest)cloudWatchRequest;
        HashMap mappedResults = new HashMap();
        for (MetricDataResult result : this.cloudwatchClient.getMetricData(request).metricDataResults()) {
            String string;
            if (result.values().size() <= 0) continue;
            Object e = result.values().get(0);
            Intrinsics.checkNotNullExpressionValue(e, (String)"get(...)");
            double value = ((Number)e).doubleValue();
            Map map = mappedResults;
            Intrinsics.checkNotNullExpressionValue((Object)result.id(), (String)"id(...)");
            Double d = value;
            map.put(string, d);
        }
        return mappedResults;
    }

    private final MetricDataQuery metricDataQuery(LcsServiceResourceTelemetryMetrics lcsServiceResourceTelemetryMetrics, String stat, AppRunnerServiceDetails serviceDetails) {
        String queryId = lcsServiceResourceTelemetryMetrics.getMetricsId() + stat;
        Dimension[] dimensionArray = new Dimension[]{Dimension.builder().name("ServiceID").value(serviceDetails.getServiceId()).build(), Dimension.builder().name("ServiceName").value(serviceDetails.getServiceName()).build()};
        Object object = MetricDataQuery.builder().id(queryId).metricStat((MetricStat)MetricStat.builder().metric((Metric)Metric.builder().namespace(NAMESPACE).metricName(lcsServiceResourceTelemetryMetrics.getMetricsName()).dimensions(dimensionArray).build()).period(Integer.valueOf(900)).stat(stat).build()).returnData(Boolean.valueOf(true)).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (MetricDataQuery)object;
    }

    private final TelemetryServiceResourceMetrics getTelemetryMetrics(AppRunnerServiceDetails serviceDetails) {
        Map<String, Double> metricsMap = this.getAllMetric(serviceDetails);
        Double d = metricsMap.get(LcsServiceResourceTelemetryMetrics.CPU.getMetricsId() + METRIC_STAT_MAX);
        Double d2 = metricsMap.get(LcsServiceResourceTelemetryMetrics.MEMORY.getMetricsId() + METRIC_STAT_MAX);
        Double d3 = metricsMap.get(LcsServiceResourceTelemetryMetrics.ACTIVE_INSTANCE.getMetricsId() + METRIC_STAT_MAX);
        Double d4 = metricsMap.get(LcsServiceResourceTelemetryMetrics.CPU.getMetricsId() + METRIC_STAT_AVERAGE);
        Double d5 = metricsMap.get(LcsServiceResourceTelemetryMetrics.MEMORY.getMetricsId() + METRIC_STAT_AVERAGE);
        Double d6 = metricsMap.get(LcsServiceResourceTelemetryMetrics.ACTIVE_INSTANCE.getMetricsId() + METRIC_STAT_AVERAGE);
        Double d7 = metricsMap.get(LcsServiceResourceTelemetryMetrics.NUM_REQUEST.getMetricsId() + METRIC_STAT_SUM);
        Double d8 = metricsMap.get(LcsServiceResourceTelemetryMetrics.HTTP_SUCCESS.getMetricsId() + METRIC_STAT_SUM);
        Double d9 = metricsMap.get(LcsServiceResourceTelemetryMetrics.HTTP_CLIENT_ERROR.getMetricsId() + METRIC_STAT_SUM);
        Double d10 = metricsMap.get(LcsServiceResourceTelemetryMetrics.HTTP_SERVER_ERROR.getMetricsId() + METRIC_STAT_SUM);
        Double d11 = metricsMap.get(LcsServiceResourceTelemetryMetrics.LATENCY.getMetricsId() + METRIC_STAT_PERCENT_NINETY);
        Double d12 = metricsMap.get(LcsServiceResourceTelemetryMetrics.CONCURRENCY.getMetricsId() + METRIC_STAT_MAX);
        return new TelemetryServiceResourceMetrics(d != null ? d : 0.0, d2 != null ? d2 : 0.0, d3 != null ? d3 : 0.0, d4 != null ? d4 : 0.0, d5 != null ? d5 : 0.0, d6 != null ? d6 : 0.0, d7 != null ? d7 : 0.0, d8 != null ? d8 : 0.0, d9 != null ? d9 : 0.0, d10 != null ? d10 : 0.0, d11 != null ? d11 : 0.0, d12 != null ? d12 : 0.0);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object serviceMetrics(@NotNull Continuation<? super Map<String, TelemetryServiceResourceMetrics>> $completion) {
        if (!($completion instanceof serviceMetrics.1)) ** GOTO lbl-1000
        var9_2 = $completion;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ServiceMetricDriver this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.serviceMetrics((Continuation<? super Map<String, TelemetryServiceResourceMetrics>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                serviceMetricMap = new HashMap<K, V>();
                $continuation.L$0 = this;
                $continuation.L$1 = serviceMetricMap;
                $continuation.label = 1;
                v0 = this.clusterDataService.getDataEntry("APPRUNNER_CONFIG", (Continuation)$continuation);
                if (v0 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl25
            }
            case 1: {
                serviceMetricMap = (HashMap<K, V>)$continuation.L$1;
                this = (ServiceMetricDriver)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                if ((v1 = (String)(appRunnerConfig = (Map)v0).get("HUB_SERVICE_ARN")) == null) {
                    v1 = hubServiceArn = "";
                }
                if ((v2 = (String)appRunnerConfig.get("CAPIG_SERVICE_ARN")) == null) {
                    v2 = "";
                }
                capigServiceArn = v2;
                capigServiceDetails = ApprunnerServiceHelper.INSTANCE.getServiceDetails(capigServiceArn);
                hubServiceDetails = ApprunnerServiceHelper.INSTANCE.getServiceDetails(hubServiceArn);
                ((Map)serviceMetricMap).put(capigServiceDetails.getServiceName(), this.getTelemetryMetrics(capigServiceDetails));
                ((Map)serviceMetricMap).put(hubServiceDetails.getServiceName(), this.getTelemetryMetrics(hubServiceDetails));
                return serviceMetricMap;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/ServiceMetricDriver$Companion;", "", "()V", "METRIC_STAT_AVERAGE", "", "METRIC_STAT_MAX", "METRIC_STAT_PERCENT_NINETY", "METRIC_STAT_SUM", "MINUTES_TIMEFRAME", "", "NAMESPACE", "SECONDS_TIMEFRAME", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

