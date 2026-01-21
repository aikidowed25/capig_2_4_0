/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.DisabledSinkPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.meta.business.cloudbridge.service.pipeline.PipelineServicePublisherFactory
 *  com.meta.business.cloudbridge.util.CacheUtilsKt
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.ext.web.client.WebClientOptions
 *  javax.inject.Inject
 *  javax.inject.Named
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.DisabledSinkPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.meta.business.cloudbridge.service.pipeline.ConversionsApiSingleDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PartnerAgentService;
import com.meta.business.cloudbridge.service.pipeline.PipelineServiceCAPIPublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.PipelineServicePublisherFactory;
import com.meta.business.cloudbridge.util.CacheUtilsKt;
import io.vertx.ext.web.client.WebClient;
import io.vertx.ext.web.client.WebClientOptions;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002$%Be\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\u0002\u0010\u0018J\u001e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0002\u0010\"R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PipelineServiceCAPIPublisherFactory;", "Lcom/meta/business/cloudbridge/service/pipeline/PipelineServicePublisherFactory;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "partnerAgentService", "Lcom/meta/business/cloudbridge/service/pipeline/PartnerAgentService;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "dataDestDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "configFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "queueService", "Lcom/facebook/business/cloudbridge/queue/QueueService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "capiBasePublisherPath", "", "capiBasePublisherPathSslEnabled", "", "webClientFactory", "Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;", "(Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/meta/business/cloudbridge/service/pipeline/PartnerAgentService;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/queue/QueueService;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Ljava/lang/String;ZLcom/facebook/business/cloudbridge/commons/web/WebClientFactory;)V", "publisherCache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "Lcom/meta/business/cloudbridge/service/pipeline/PipelineServiceCAPIPublisherFactory$CacheKey;", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventsPublisher;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "getPublisher", "tenantId", "destinationId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPublisherInternal", "CacheKey", "Companion", "signals.cloudbridge.v2.pipeline.sinks.capi-sink.jar-java17"})
public final class PipelineServiceCAPIPublisherFactory
implements PipelineServicePublisherFactory {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Counters counters;
    @NotNull
    private final PartnerAgentService partnerAgentService;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final DataDestinationDbDaoCacheWrapper dataDestDbDao;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final AHPConfigFeatures configFeatures;
    @NotNull
    private final QueueService queueService;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final String capiBasePublisherPath;
    private final boolean capiBasePublisherPathSslEnabled;
    @NotNull
    private final WebClientFactory webClientFactory;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final AsyncLoadingCache<CacheKey, EventsPublisher> publisherCache;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public PipelineServiceCAPIPublisherFactory(@NotNull Counters counters, @NotNull PartnerAgentService partnerAgentService, @NotNull CloudbridgeMetrics metrics, @NotNull DataDestinationDbDaoCacheWrapper dataDestDbDao, @NotNull CloudbridgeFlags flags, @NotNull AHPConfigFeatures configFeatures, @NotNull QueueService queueService, @NotNull ConfigDao configDao, @Named(value="capi base publisher path") @NotNull String capiBasePublisherPath, @Named(value="capi base publisher path ssl enabled") boolean capiBasePublisherPathSslEnabled, @Named(value="WebClientFactory HTTP2") @NotNull WebClientFactory webClientFactory) {
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)partnerAgentService, (String)"partnerAgentService");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)dataDestDbDao, (String)"dataDestDbDao");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)configFeatures, (String)"configFeatures");
        Intrinsics.checkNotNullParameter((Object)queueService, (String)"queueService");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)capiBasePublisherPath, (String)"capiBasePublisherPath");
        Intrinsics.checkNotNullParameter((Object)webClientFactory, (String)"webClientFactory");
        this.counters = counters;
        this.partnerAgentService = partnerAgentService;
        this.metrics = metrics;
        this.dataDestDbDao = dataDestDbDao;
        this.flags = flags;
        this.configFeatures = configFeatures;
        this.queueService = queueService;
        this.configDao = configDao;
        this.capiBasePublisherPath = capiBasePublisherPath;
        this.capiBasePublisherPathSslEnabled = capiBasePublisherPathSslEnabled;
        this.webClientFactory = webClientFactory;
        this.webClient = this.webClientFactory.build((Function1)webClient.1.INSTANCE, (Function1)new Function1<WebClientOptions, Unit>(this){
            final /* synthetic */ PipelineServiceCAPIPublisherFactory this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final void invoke(WebClientOptions $this$build) {
                Intrinsics.checkNotNullParameter((Object)$this$build, (String)"$this$build");
                $this$build.setLogActivity(false);
                $this$build.setSsl(PipelineServiceCAPIPublisherFactory.access$getCapiBasePublisherPathSslEnabled$p(this.this$0));
            }
        });
        Caffeine caffeine = CacheUtilsKt.defaultCache-QTBD994((long)DurationKt.toDuration((int)5, (DurationUnit)DurationUnit.MINUTES), (long)DurationKt.toDuration((int)6, (DurationUnit)DurationUnit.MINUTES));
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"defaultCache-QTBD994(...)");
        this.publisherCache = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ PipelineServiceCAPIPublisherFactory this$0;
            {
                this.this$0 = $receiver;
            }

            public final Object load(CacheKey key, Continuation<? super EventsPublisher> $completion) {
                return PipelineServiceCAPIPublisherFactory.access$getPublisherInternal(this.this$0, key.getTenantId(), key.getDestinationId(), $completion);
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getPublisher(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super EventsPublisher> $completion) {
        if (!($completion instanceof getPublisher.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PipelineServiceCAPIPublisherFactory this$0;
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
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = this.publisherCache.get((Object)new CacheKey((String)tenantId, (String)destinationId));
                Intrinsics.checkNotNullExpressionValue((Object)var4_7, (String)"get(...)");
                $continuation.label = 1;
                v0 = FutureKt.await((CompletionStage)var4_7, (Continuation)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"await(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getPublisherInternal(String var1_1, String var2_2, Continuation<? super EventsPublisher> $completion) {
        if (!($completion instanceof getPublisherInternal.1)) ** GOTO lbl-1000
        var12_4 = $completion;
        if ((var12_4.label & -2147483648) != 0) {
            var12_4.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ PipelineServiceCAPIPublisherFactory this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineServiceCAPIPublisherFactory.access$getPublisherInternal(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var23_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                PipelineServiceCAPIPublisherFactory.logger.debug((Function0)new Function0<Object>((String)tenantId){
                    final /* synthetic */ String $tenantId;
                    {
                        this.$tenantId = $tenantId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Loading destination configs for tenant: " + this.$tenantId;
                    }
                });
                $continuation.L$0 = this;
                $continuation.L$1 = destinationId;
                $continuation.label = 1;
                v0 = this.dataDestDbDao.getById((String)tenantId, destinationId, (Continuation)$continuation);
                if (v0 == var23_6) {
                    return var23_6;
                }
                ** GOTO lbl25
            }
            case 1: {
                destinationId = (String)$continuation.L$1;
                this = (PipelineServiceCAPIPublisherFactory)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                v1 = dataDestinationConfig = (DataDestinationConfig)v0;
                Intrinsics.checkNotNull((Object)v1);
                if (!v1.getEnabled()) {
                    PipelineServiceCAPIPublisherFactory.logger.info((Function0)new Function0<Object>(destinationId){
                        final /* synthetic */ String $destinationId;
                        {
                            this.$destinationId = $destinationId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "DataDestination is disabled for destinationId: " + this.$destinationId;
                        }
                    });
                    return DisabledSinkPublisher.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = dataDestinationConfig;
                $continuation.label = 2;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v2 == var23_6) {
                    return var23_6;
                }
                ** GOTO lbl42
            }
            case 2: {
                dataDestinationConfig = (DataDestinationConfig)$continuation.L$1;
                this = (PipelineServiceCAPIPublisherFactory)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl42:
                // 2 sources

                mpcRecoveryUrl = ((PartnerConfig)v2).getMpcRecoveryUrl();
                var9_9 = this.counters;
                var8_10 = this.capiBasePublisherPath;
                var7_11 = dataDestinationConfig;
                var6_12 = this.webClient;
                $continuation.L$0 = this;
                $continuation.L$1 = mpcRecoveryUrl;
                $continuation.L$2 = var6_12;
                $continuation.L$3 = var7_11;
                $continuation.L$4 = var8_10;
                $continuation.L$5 = var9_9;
                $continuation.label = 3;
                v3 = this.partnerAgentService.getPartnerAgent((Continuation<? super String>)$continuation);
                if (v3 == var23_6) {
                    return var23_6;
                }
                ** GOTO lbl67
            }
            case 3: {
                var9_9 = (Counters)$continuation.L$5;
                var8_10 = (String)$continuation.L$4;
                var7_11 = (DataDestinationConfig)$continuation.L$3;
                var6_12 = (WebClient)$continuation.L$2;
                mpcRecoveryUrl = (String)$continuation.L$1;
                this = (PipelineServiceCAPIPublisherFactory)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl67:
                // 2 sources

                var10_13 = v3;
                var13_14 = mpcRecoveryUrl;
                var14_15 = this.queueService;
                var15_16 = this.configFeatures;
                var16_17 = this.flags;
                var17_18 = this.metrics;
                var18_19 = (String)var10_13;
                var19_20 = var9_9;
                var20_21 = var8_10;
                var21_22 = var7_11;
                var22_23 = var6_12;
                return new ConversionsApiSingleDestPublisher(var22_23, var21_22, var20_21, var19_20, var18_19, var17_18, var16_17, var15_16, var14_15, var13_14);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getPublisherInternal(PipelineServiceCAPIPublisherFactory $this, String tenantId, String destinationId, Continuation $completion) {
        return $this.getPublisherInternal(tenantId, destinationId, (Continuation<? super EventsPublisher>)$completion);
    }

    public static final /* synthetic */ boolean access$getCapiBasePublisherPathSslEnabled$p(PipelineServiceCAPIPublisherFactory $this) {
        return $this.capiBasePublisherPathSslEnabled;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PipelineServiceCAPIPublisherFactory$CacheKey;", "", "tenantId", "", "destinationId", "(Ljava/lang/String;Ljava/lang/String;)V", "getDestinationId", "()Ljava/lang/String;", "getTenantId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sinks.capi-sink.jar-java17"})
    public static final class CacheKey {
        @NotNull
        private final String tenantId;
        @NotNull
        private final String destinationId;

        public CacheKey(@NotNull String tenantId, @NotNull String destinationId) {
            Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
            Intrinsics.checkNotNullParameter((Object)destinationId, (String)"destinationId");
            this.tenantId = tenantId;
            this.destinationId = destinationId;
        }

        @NotNull
        public final String getTenantId() {
            return this.tenantId;
        }

        @NotNull
        public final String getDestinationId() {
            return this.destinationId;
        }

        @NotNull
        public final String component1() {
            return this.tenantId;
        }

        @NotNull
        public final String component2() {
            return this.destinationId;
        }

        @NotNull
        public final CacheKey copy(@NotNull String tenantId, @NotNull String destinationId) {
            Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
            Intrinsics.checkNotNullParameter((Object)destinationId, (String)"destinationId");
            return new CacheKey(tenantId, destinationId);
        }

        public static /* synthetic */ CacheKey copy$default(CacheKey cacheKey, String string, String string2, int n, Object object) {
            if ((n & 1) != 0) {
                string = cacheKey.tenantId;
            }
            if ((n & 2) != 0) {
                string2 = cacheKey.destinationId;
            }
            return cacheKey.copy(string, string2);
        }

        @NotNull
        public String toString() {
            return "CacheKey(tenantId=" + this.tenantId + ", destinationId=" + this.destinationId + ")";
        }

        public int hashCode() {
            int result = this.tenantId.hashCode();
            result = result * 31 + this.destinationId.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheKey)) {
                return false;
            }
            CacheKey cacheKey = (CacheKey)other;
            if (!Intrinsics.areEqual((Object)this.tenantId, (Object)cacheKey.tenantId)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.destinationId, (Object)cacheKey.destinationId);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PipelineServiceCAPIPublisherFactory$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sinks.capi-sink.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

