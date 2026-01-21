/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.DisabledSinkPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.meta.business.cloudbridge.service.pipeline.PipelineServicePublisherFactory
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.pipeline;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.CustomHttpSingleDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.DisabledSinkPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventCustomSchemaParser;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceCustomHttpPublisherFactory;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.meta.business.cloudbridge.service.pipeline.PipelineServicePublisherFactory;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dBQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0002\u0010\u001cR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/PipelineServiceCustomHttpPublisherFactory;", "Lcom/meta/business/cloudbridge/service/pipeline/PipelineServicePublisherFactory;", "dataDestDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "secretService", "Lcom/facebook/business/cloudbridge/infra/core/impl/ClusterSecretServiceCacheWrapper;", "eventCustomSchemaParser", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventCustomSchemaParser;", "webRequestScreener", "Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;", "webClientFactory", "Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;", "(Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/infra/core/impl/ClusterSecretServiceCacheWrapper;Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventCustomSchemaParser;Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;)V", "webClient", "Lio/vertx/ext/web/client/WebClient;", "getPublisher", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventsPublisher;", "tenantId", "", "destinationId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sinks.custom-http-sink.jar-java17"})
public final class PipelineServiceCustomHttpPublisherFactory
implements PipelineServicePublisherFactory {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataDestinationDbDaoCacheWrapper dataDestDbDao;
    @NotNull
    private final Counters counters;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final ClusterSecretServiceCacheWrapper secretService;
    @NotNull
    private final EventCustomSchemaParser eventCustomSchemaParser;
    @NotNull
    private final WebRequestScreener webRequestScreener;
    @NotNull
    private final WebClientFactory webClientFactory;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public PipelineServiceCustomHttpPublisherFactory(@NotNull DataDestinationDbDaoCacheWrapper dataDestDbDao, @NotNull Counters counters, @NotNull CloudbridgeFlags flags, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudbridgeMetrics metrics, @NotNull ClusterSecretServiceCacheWrapper secretService, @NotNull EventCustomSchemaParser eventCustomSchemaParser, @NotNull WebRequestScreener webRequestScreener, @Named(value="WebClientFactory HTTP2") @NotNull WebClientFactory webClientFactory) {
        Intrinsics.checkNotNullParameter((Object)dataDestDbDao, (String)"dataDestDbDao");
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)secretService, (String)"secretService");
        Intrinsics.checkNotNullParameter((Object)eventCustomSchemaParser, (String)"eventCustomSchemaParser");
        Intrinsics.checkNotNullParameter((Object)webRequestScreener, (String)"webRequestScreener");
        Intrinsics.checkNotNullParameter((Object)webClientFactory, (String)"webClientFactory");
        this.dataDestDbDao = dataDestDbDao;
        this.counters = counters;
        this.flags = flags;
        this.clusterMetadata = clusterMetadata;
        this.metrics = metrics;
        this.secretService = secretService;
        this.eventCustomSchemaParser = eventCustomSchemaParser;
        this.webRequestScreener = webRequestScreener;
        this.webClientFactory = webClientFactory;
        this.webClient = this.webClientFactory.build((Function1)webClient.1.INSTANCE, (Function1)webClient.2.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getPublisher(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super EventsPublisher> $completion) {
        if (!($completion instanceof getPublisher.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineServiceCustomHttpPublisherFactory this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPublisher(null, null, (Continuation<? super EventsPublisher>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                PipelineServiceCustomHttpPublisherFactory.logger.debug((Function0)new Function0<Object>((String)tenantId){
                    final /* synthetic */ String $tenantId;
                    {
                        this.$tenantId = $tenantId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Loading data destination configs for tenant: " + this.$tenantId;
                    }
                });
                $continuation.L$0 = this;
                $continuation.L$1 = destinationId;
                $continuation.label = 1;
                v0 = this.dataDestDbDao.getById((String)tenantId, destinationId, (Continuation)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl25
            }
            case 1: {
                destinationId = (String)$continuation.L$1;
                this = (PipelineServiceCustomHttpPublisherFactory)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                dataDestConfig = (DataDestinationConfig)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = destinationId;
                $continuation.L$2 = dataDestConfig;
                $continuation.label = 2;
                v1 = this.flags.get("GoogleBigQuery", (Continuation)$continuation);
                if (v1 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl40
            }
            case 2: {
                dataDestConfig = (DataDestinationConfig)$continuation.L$2;
                destinationId = (String)$continuation.L$1;
                this = (PipelineServiceCustomHttpPublisherFactory)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl40:
                // 2 sources

                v2 = ((CloudbridgeFlagSet)v1).getBool("enabled");
                isGoogleBigQueryFeatureFlagEnabled = v2 != null ? v2 : true;
                v3 = dataDestConfig;
                Intrinsics.checkNotNull((Object)v3);
                if (!v3.getEnabled() || Intrinsics.areEqual((Object)dataDestConfig.getType(), (Object)DataDestinationType.GOOGLE_BIGQUERY_API.toString()) && !isGoogleBigQueryFeatureFlagEnabled) {
                    PipelineServiceCustomHttpPublisherFactory.logger.info((Function0)new Function0<Object>(destinationId, isGoogleBigQueryFeatureFlagEnabled != false){
                        final /* synthetic */ String $destinationId;
                        final /* synthetic */ boolean $isGoogleBigQueryFeatureFlagEnabled;
                        {
                            this.$destinationId = $destinationId;
                            this.$isGoogleBigQueryFeatureFlagEnabled = $isGoogleBigQueryFeatureFlagEnabled;
                            super(0);
                        }

                        public final Object invoke() {
                            return "DataDestination is disabled for destinationId: " + this.$destinationId + ", or feature flag is not set: " + this.$isGoogleBigQueryFeatureFlagEnabled;
                        }
                    });
                    return DisabledSinkPublisher.INSTANCE;
                }
                return new CustomHttpSingleDestPublisher(this.webClient, dataDestConfig, this.counters, this.flags, this.clusterMetadata, this.metrics, this.secretService, this.eventCustomSchemaParser, this.webRequestScreener, 0L, 512, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/PipelineServiceCustomHttpPublisherFactory$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sinks.custom-http-sink.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

