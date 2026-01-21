/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.QPSService
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.NotImplementedError
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchClient
 *  software.amazon.awssdk.services.cloudwatch.model.Dimension
 *  software.amazon.awssdk.services.cloudwatch.model.GetMetricDataRequest
 *  software.amazon.awssdk.services.cloudwatch.model.GetMetricDataRequest$Builder
 *  software.amazon.awssdk.services.cloudwatch.model.Metric
 *  software.amazon.awssdk.services.cloudwatch.model.MetricDataQuery
 *  software.amazon.awssdk.services.cloudwatch.model.MetricDataResult
 *  software.amazon.awssdk.services.cloudwatch.model.MetricStat
 */
package com.facebook.business.cloudbridge.autoscale.impl.lcs;

import com.facebook.business.cloudbridge.autoscale.QPSService;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSQPSService;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import java.time.Duration;
import java.time.Instant;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.cloudwatch.CloudWatchClient;
import software.amazon.awssdk.services.cloudwatch.model.Dimension;
import software.amazon.awssdk.services.cloudwatch.model.GetMetricDataRequest;
import software.amazon.awssdk.services.cloudwatch.model.Metric;
import software.amazon.awssdk.services.cloudwatch.model.MetricDataQuery;
import software.amazon.awssdk.services.cloudwatch.model.MetricDataResult;
import software.amazon.awssdk.services.cloudwatch.model.MetricStat;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0002\u0010\u0014J&\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n0\u00160\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSQPSService;", "Lcom/facebook/business/cloudbridge/autoscale/QPSService;", "cloudwatchClient", "Lsoftware/amazon/awssdk/services/cloudwatch/CloudWatchClient;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lsoftware/amazon/awssdk/services/cloudwatch/CloudWatchClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "getPeakEventQPS", "", "timeInterval", "Ljava/time/Duration;", "(Ljava/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPeakQPSMetric", "startTime", "Ljava/time/Instant;", "(Ljava/time/Instant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPeakQPSQuery", "Lsoftware/amazon/awssdk/services/cloudwatch/model/MetricDataQuery;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQPSandStatusCodePerEndpoint", "", "", "Companion", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
@SourceDebugExtension(value={"SMAP\nLCSQPSService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LCSQPSService.kt\ncom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSQPSService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,138:1\n739#2,9:139\n37#3,2:148\n*S KotlinDebug\n*F\n+ 1 LCSQPSService.kt\ncom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSQPSService\n*L\n89#1:139,9\n90#1:148,2\n*E\n"})
public final class LCSQPSService
implements QPSService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudWatchClient cloudwatchClient;
    @NotNull
    private final ClusterDataService clusterDataService;
    @NotNull
    private final ConfigDao configDao;
    private static final int SECONDS_TIMEFRAME = 900;
    @NotNull
    private static final String METRIC_STAT_MAX = "Maximum";
    @NotNull
    private static final String NAMESPACE = "AWS/AppRunner";
    @NotNull
    private static final String SERVICE_ID_DIMENSION = "ServiceID";
    @NotNull
    private static final String SERVICE_NAME_DIMENSION = "ServiceName";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public LCSQPSService(@Named(value="Infra Core CloudWatchClient") @NotNull CloudWatchClient cloudwatchClient, @NotNull ClusterDataService clusterDataService, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)cloudwatchClient, (String)"cloudwatchClient");
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.cloudwatchClient = cloudwatchClient;
        this.clusterDataService = clusterDataService;
        this.configDao = configDao;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getPeakQPSMetric(Instant var1_1, Continuation<? super Float> $completion) {
        if (!($completion instanceof getPeakQPSMetric.1)) ** GOTO lbl-1000
        var15_3 = $completion;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ LCSQPSService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return LCSQPSService.access$getPeakQPSMetric(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var13_6 = GetMetricDataRequest.builder().startTime((Instant)startTime).endTime(Instant.now());
                $continuation.L$0 = this;
                $continuation.L$1 = var13_6;
                $continuation.label = 1;
                v0 = this.getPeakQPSQuery((Continuation<? super MetricDataQuery>)$continuation);
                ** if (v0 != var16_5) goto lbl21
lbl20:
                // 1 sources

                return var16_5;
lbl21:
                // 1 sources

                ** GOTO lbl29
            }
            case 1: {
                var13_6 = (GetMetricDataRequest.Builder)$continuation.L$1;
                this = (LCSQPSService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl29:
                    // 2 sources

                    v1 = var13_6.metricDataQueries((Collection)CollectionsKt.listOf((Object)v0)).build();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"build(...)");
                    request = (GetMetricDataRequest)v1;
                    mappedResults = new LinkedHashMap<K, V>();
                    getMetricDataResult = this.cloudwatchClient.getMetricData(request);
                    if (!getMetricDataResult.hasMetricDataResults()) {
                        return Boxing.boxFloat((float)0.0f);
                    }
                    metricDataResults = getMetricDataResult.metricDataResults();
                    for (MetricDataResult result : metricDataResults) {
                        if (result.values().size() <= 0) continue;
                        value = (Double)result.values().get(0);
                        var10_15 = mappedResults;
                        var11_16 = result.id();
                        Intrinsics.checkNotNullExpressionValue((Object)var11_16, (String)"id(...)");
                        Intrinsics.checkNotNull((Object)value);
                        var12_17 = value;
                        var10_15.put(var11_16, var12_17);
                    }
                    v2 = (Double)mappedResults.get("peakQpsInSevernDays");
                    v3 = floatValue = v2 != null ? Boxing.boxFloat((float)((float)v2.doubleValue())) : null;
                    return Boxing.boxFloat((float)(v3 != null ? v3.floatValue() : 0.0f));
                }
                catch (Exception e) {
                    LCSQPSService.logger.error((Throwable)e, (Function0)getPeakQPSMetric.2.INSTANCE);
                    return Boxing.boxFloat((float)0.0f);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object getPeakQPSQuery(Continuation<? super MetricDataQuery> $completion) {
        if (!($completion instanceof getPeakQPSQuery.1)) ** GOTO lbl-1000
        var13_2 = $completion;
        if ((var13_2.label & -2147483648) != 0) {
            var13_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ LCSQPSService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return LCSQPSService.access$getPeakQPSQuery(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                queryId = "peakQpsInSevernDays";
                $continuation.L$0 = queryId;
                $continuation.label = 1;
                v0 = this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", (Continuation)$continuation);
                if (v0 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                queryId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                capigServiceArn = (String)v0;
                serviceName = "";
                serviceId = "";
                var6_9 = new String[]{":"};
                if (StringsKt.split$default((CharSequence)capigServiceArn, (String[])var6_9, (boolean)false, (int)0, (int)6, null).size() > 5) {
                    var7_10 /* !! */  = new String[]{":"};
                    var7_10 /* !! */  = (CharSequence)StringsKt.split$default((CharSequence)capigServiceArn, (String[])var7_10 /* !! */ , (boolean)false, (int)0, (int)6, null).get(5);
                    var8_11 = new Regex("/");
                    var9_13 = 0;
                    $this$dropLastWhile$iv = var8_11.split((CharSequence)var7_10 /* !! */ , var9_13);
                    $i$f$dropLastWhile = false;
                    if (!$this$dropLastWhile$iv.isEmpty()) {
                        iterator$iv = $this$dropLastWhile$iv.listIterator($this$dropLastWhile$iv.size());
                        while (iterator$iv.hasPrevious()) {
                            it = (String)iterator$iv.previous();
                            $i$a$-dropLastWhile-LCSQPSService$getPeakQPSQuery$nameAndIdParts$1 = false;
                            if (((CharSequence)it).length() == 0) continue;
                            v1 = CollectionsKt.take((Iterable)$this$dropLastWhile$iv, (int)(iterator$iv.nextIndex() + 1));
                            break;
                        }
                    } else {
                        v1 = CollectionsKt.emptyList();
                    }
                    $this$toTypedArray$iv = v1;
                    $i$f$toTypedArray = false;
                    thisCollection$iv = $this$toTypedArray$iv;
                    nameAndIdParts = thisCollection$iv.toArray(new String[0]);
                    if (nameAndIdParts.length == 3) {
                        serviceName = nameAndIdParts[1];
                        serviceId = nameAndIdParts[2];
                    }
                }
                var7_10 /* !! */  = new Dimension[]{Dimension.builder().name("ServiceID").value(serviceId).build(), Dimension.builder().name("ServiceName").value(serviceName).build()};
                query = (MetricDataQuery)MetricDataQuery.builder().id(queryId).metricStat((MetricStat)MetricStat.builder().metric((Metric)Metric.builder().namespace("AWS/AppRunner").metricName("Requests").dimensions((Dimension[])var7_10 /* !! */ ).build()).period(Boxing.boxInt((int)900)).stat("Maximum").build()).returnData(Boxing.boxBoolean((boolean)true)).build();
                Intrinsics.checkNotNull((Object)query);
                return query;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getPeakEventQPS(@NotNull Duration timeInterval, @NotNull Continuation<? super Float> $completion) {
        long timeIntervalInMinute = timeInterval.toMinutes();
        Instant instant = Instant.now().minus(Duration.ofMinutes(timeIntervalInMinute));
        Intrinsics.checkNotNullExpressionValue((Object)instant, (String)"minus(...)");
        return this.getPeakQPSMetric(instant, $completion);
    }

    @Nullable
    public Object getQPSandStatusCodePerEndpoint(@NotNull Continuation<? super Map<String, ? extends Map<String, Float>>> $completion) {
        throw new NotImplementedError(null, 1, null);
    }

    public static final /* synthetic */ Object access$getPeakQPSMetric(LCSQPSService $this, Instant startTime, Continuation $completion) {
        return $this.getPeakQPSMetric(startTime, (Continuation<? super Float>)$completion);
    }

    public static final /* synthetic */ Object access$getPeakQPSQuery(LCSQPSService $this, Continuation $completion) {
        return $this.getPeakQPSQuery((Continuation<? super MetricDataQuery>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSQPSService$Companion;", "", "()V", "METRIC_STAT_MAX", "", "NAMESPACE", "SECONDS_TIMEFRAME", "", "SERVICE_ID_DIMENSION", "SERVICE_NAME_DIMENSION", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KLogger getLogger() {
            return logger;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

