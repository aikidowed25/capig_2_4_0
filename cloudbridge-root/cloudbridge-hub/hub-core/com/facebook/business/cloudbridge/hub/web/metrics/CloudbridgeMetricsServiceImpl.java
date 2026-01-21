/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  io.micrometer.core.instrument.Timer$Sample
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.kotlin.coroutines.CoroutineVerticle
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.metrics;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.web.metrics.CloudbridgeMetricsCollector;
import com.facebook.business.cloudbridge.hub.web.metrics.CloudbridgeMetricsServiceImpl;
import com.facebook.business.cloudbridge.hub.web.metrics.CloudbridgeMetricsTelemetryTransformer;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import io.micrometer.core.instrument.Timer;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.kotlin.coroutines.CoroutineVerticle;
import java.time.Instant;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u0013\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsServiceImpl;", "Lio/vertx/kotlin/coroutines/CoroutineVerticle;", "collector", "Lcom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsCollector;", "transformer", "Lcom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsTelemetryTransformer;", "publisher", "Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsCollector;Lcom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsTelemetryTransformer;Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "logger", "Lmu/KLogger;", "publishTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "checkIfMetaLoggingEnabled", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishMetrics", "", "currentInterval", "Ljava/time/Instant;", "(Ljava/time/Instant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudbridgeMetricsServiceImpl
extends CoroutineVerticle {
    @NotNull
    private final CloudbridgeMetricsCollector collector;
    @NotNull
    private final CloudbridgeMetricsTelemetryTransformer transformer;
    @NotNull
    private final TelemetryPublisher publisher;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final KLogger logger;
    @NotNull
    private final CloudbridgeMetricsTracker publishTracker;

    @Inject
    public CloudbridgeMetricsServiceImpl(@NotNull CloudbridgeMetricsCollector collector, @NotNull CloudbridgeMetricsTelemetryTransformer transformer, @NotNull TelemetryPublisher publisher, @NotNull CloudBridgeScopes scopes, @NotNull ConfigAccessor configAccessor, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)collector, (String)"collector");
        Intrinsics.checkNotNullParameter((Object)transformer, (String)"transformer");
        Intrinsics.checkNotNullParameter((Object)publisher, (String)"publisher");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.collector = collector;
        this.transformer = transformer;
        this.publisher = publisher;
        this.scopes = scopes;
        this.configAccessor = configAccessor;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        this.publishTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"logger_publish_metrics", (boolean)false, (int)2, null);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object publishMetrics(@NotNull Instant var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof publishMetrics.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CloudbridgeMetricsServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.publishMetrics(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = currentInterval;
                $continuation.label = 1;
                v0 = this.checkIfMetaLoggingEnabled((Continuation<? super Boolean>)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                currentInterval = (Instant)$continuation.L$1;
                this = (CloudbridgeMetricsServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (((Boolean)v0).booleanValue()) {
                    BuildersKt.launch$default((CoroutineScope)this.scopes.newScope("CloudbridgeMetrics"), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, currentInterval, null){
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        final /* synthetic */ CloudbridgeMetricsServiceImpl this$0;
                        final /* synthetic */ Instant $currentInterval;
                        {
                            this.this$0 = $receiver;
                            this.$currentInterval = $currentInterval;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - Removed try catching itself - possible behaviour change.
                         * Unable to fully structure code
                         * Could not resolve type clashes
                         */
                        public final Object invokeSuspend(Object var1_1) {
                            var19_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    this.label = 1;
                                    v0 = CloudbridgeMetricsServiceImpl.access$getCollector$p(this.this$0).fetchMetrics(this.$currentInterval, (Continuation<? super Map<String, String>>)((Continuation)this));
                                    if (v0 == var19_2) {
                                        return var19_2;
                                    }
                                    ** GOTO lbl13
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl13:
                                    // 2 sources

                                    metrics = (Map)v0;
                                    message = CloudbridgeMetricsServiceImpl.access$getTransformer$p(this.this$0).createPayload(this.$currentInterval, metrics);
                                    payload = JsonObject.mapFrom(message);
                                    var6_6 = CloudbridgeMetricsServiceImpl.access$getPublishTracker$p(this.this$0);
                                    var7_7 = this.this$0;
                                    $i$f$track = false;
                                    if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                                    this_$iv$iv = this_$iv.getMeters().timer();
                                    $i$f$record = false;
                                    sample$iv$iv = this_$iv$iv.start();
                                    $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                                    var13_19 = this_$iv;
                                    $this$track_u24lambda_u242_u24lambda_u240$iv = var13_19;
                                    $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                                    UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                                    $i$a$-track-CloudbridgeMetricsServiceImpl$publishMetrics$2$response$1 = false;
                                    v1 = CloudbridgeMetricsServiceImpl.access$getPublisher$p(var7_7);
                                    Intrinsics.checkNotNull((Object)payload);
                                    this.L$0 = payload;
                                    this.L$1 = this_$iv;
                                    this.L$2 = this_$iv$iv;
                                    this.L$3 = sample$iv$iv;
                                    this.label = 2;
                                    v2 = v1.publish(payload, (Continuation)this);
                                    ** if (v2 != var19_2) goto lbl45
lbl44:
                                    // 1 sources

                                    return var19_2;
lbl45:
                                    // 1 sources

                                    ** GOTO lbl61
                                }
                                case 2: {
                                    $i$f$track = false;
                                    $i$f$record = false;
                                    $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                                    $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                                    $i$a$-track-CloudbridgeMetricsServiceImpl$publishMetrics$2$response$1 = false;
                                    sample$iv$iv = (Timer.Sample)this.L$3;
                                    this_$iv$iv = (MetersTimer)this.L$2;
                                    this_$iv = (CloudbridgeMetricsTracker)this.L$1;
                                    payload = (JsonObject)this.L$0;
                                    try {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v2 = $result;
lbl61:
                                        // 2 sources

                                        var14_20 = Result.constructor-impl((Object)((HttpResponse)v2));
                                        {
                                            catch (Throwable var15_23) {
                                                var14_20 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var15_23));
                                            }
                                        }
                                        var13_19 = var14_20;
                                        if (Result.exceptionOrNull-impl((Object)var13_19) != null) {
                                            $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                                            this_$iv.getMeters().errorCounter().increment();
                                        }
                                        ResultKt.throwOnFailure((Object)var13_19);
                                        var18_29 = var13_19;
                                        v3 /* !! */  = var18_29;
                                        ** GOTO lbl99
                                    }
                                    catch (Throwable var18_30) {
                                        throw var18_30;
                                    }
                                    finally {
                                        this_$iv$iv.stop(sample$iv$iv);
                                    }
                                }
                            }
                            CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
                            $i$a$-track-CloudbridgeMetricsServiceImpl$publishMetrics$2$response$1 = false;
                            v4 = CloudbridgeMetricsServiceImpl.access$getPublisher$p(var7_7);
                            Intrinsics.checkNotNull((Object)payload);
                            this.L$0 = payload;
                            this.label = 3;
                            v5 = v4.publish(payload, (Continuation)this);
                            if (v5 == var19_2) {
                                return var19_2;
                            }
                            ** GOTO lbl97
                            {
                                case 3: {
                                    $i$f$track = false;
                                    $i$a$-track-CloudbridgeMetricsServiceImpl$publishMetrics$2$response$1 = false;
                                    payload = (JsonObject)this.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v5 = $result;
lbl97:
                                    // 2 sources

                                    v3 /* !! */  = (HttpResponse)v5;
lbl99:
                                    // 2 sources

                                    response = v3 /* !! */ ;
                                    v6 = CloudbridgeMetricsServiceImpl.access$getPublisher$p(this.this$0);
                                    Intrinsics.checkNotNull((Object)payload);
                                    v6.logToManagedLoggingService(payload);
                                    if (!(response.statusCode() == HttpResponseStatus.OK.code())) {
                                        $i$a$-check-CloudbridgeMetricsServiceImpl$publishMetrics$2$1 = false;
                                        var7_9 = "Got unexpected response code from telemetry endpoint: " + response.statusCode();
                                        throw new IllegalStateException(var7_9.toString());
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (int)3, null);
                } else {
                    this.logger.info((Function0)publishMetrics.3.INSTANCE);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object checkIfMetaLoggingEnabled(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof checkIfMetaLoggingEnabled.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ CloudbridgeMetricsServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CloudbridgeMetricsServiceImpl.access$checkIfMetaLoggingEnabled(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return Boxing.boxBoolean((boolean)((isActiveTelemetryEnabled = ((SolutionsHubConfig)v0).getShouldUseActiveTelemetry()) != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ CloudbridgeMetricsCollector access$getCollector$p(CloudbridgeMetricsServiceImpl $this) {
        return $this.collector;
    }

    public static final /* synthetic */ CloudbridgeMetricsTelemetryTransformer access$getTransformer$p(CloudbridgeMetricsServiceImpl $this) {
        return $this.transformer;
    }

    public static final /* synthetic */ CloudbridgeMetricsTracker access$getPublishTracker$p(CloudbridgeMetricsServiceImpl $this) {
        return $this.publishTracker;
    }

    public static final /* synthetic */ TelemetryPublisher access$getPublisher$p(CloudbridgeMetricsServiceImpl $this) {
        return $this.publisher;
    }

    public static final /* synthetic */ Object access$checkIfMetaLoggingEnabled(CloudbridgeMetricsServiceImpl $this, Continuation $completion) {
        return $this.checkIfMetaLoggingEnabled((Continuation<? super Boolean>)$completion);
    }
}

