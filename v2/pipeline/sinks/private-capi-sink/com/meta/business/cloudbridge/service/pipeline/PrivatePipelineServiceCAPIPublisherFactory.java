/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.meta.business.cloudbridge.service.pipeline.PartnerAgentService
 *  com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServicePublisherFactory
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Inject
 *  javax.inject.Named
 *  javax.inject.Singleton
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
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.meta.business.cloudbridge.service.pipeline.PartnerAgentService;
import com.meta.business.cloudbridge.service.pipeline.PrivateConversionsApiSingleDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServiceCAPIPublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServicePublisherFactory;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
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

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PrivatePipelineServiceCAPIPublisherFactory;", "Lcom/meta/business/cloudbridge/service/pipeline/PrivatePipelineServicePublisherFactory;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "queueService", "Lcom/facebook/business/cloudbridge/queue/QueueService;", "webClientFactory", "Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;", "partnerAgentService", "Lcom/meta/business/cloudbridge/service/pipeline/PartnerAgentService;", "(Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/queue/QueueService;Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;Lcom/meta/business/cloudbridge/service/pipeline/PartnerAgentService;)V", "webClient", "Lio/vertx/ext/web/client/WebClient;", "getPublisher", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventsPublisher;", "groupId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sinks.private-capi-sink.jar-java17"})
public final class PrivatePipelineServiceCAPIPublisherFactory
implements PrivatePipelineServicePublisherFactory {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Counters counters;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final QueueService queueService;
    @NotNull
    private final WebClientFactory webClientFactory;
    @NotNull
    private final PartnerAgentService partnerAgentService;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String GRAPH_API_BASE_URL = "https://graph.facebook.com/v22.0/mp_sgw_events";
    public static final int PRIVATE_CAPI_MAX_HTTP_POOL = 50;

    @Inject
    public PrivatePipelineServiceCAPIPublisherFactory(@NotNull Counters counters, @NotNull CloudbridgeMetrics metrics, @NotNull ConfigDao configDao, @NotNull QueueService queueService, @Named(value="WebClientFactory HTTP2") @NotNull WebClientFactory webClientFactory, @NotNull PartnerAgentService partnerAgentService) {
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)queueService, (String)"queueService");
        Intrinsics.checkNotNullParameter((Object)webClientFactory, (String)"webClientFactory");
        Intrinsics.checkNotNullParameter((Object)partnerAgentService, (String)"partnerAgentService");
        this.counters = counters;
        this.metrics = metrics;
        this.configDao = configDao;
        this.queueService = queueService;
        this.webClientFactory = webClientFactory;
        this.partnerAgentService = partnerAgentService;
        this.webClient = this.webClientFactory.build((Function1)webClient.1.INSTANCE, (Function1)webClient.2.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getPublisher(@NotNull String var1_1, @NotNull Continuation<? super EventsPublisher> $completion) {
        if (!($completion instanceof getPublisher.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ PrivatePipelineServiceCAPIPublisherFactory this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPublisher(null, (Continuation<? super EventsPublisher>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                PrivatePipelineServiceCAPIPublisherFactory.logger.debug("Getting private capi publisher");
                var5_6 = this.counters;
                var4_7 = "https://graph.facebook.com/v22.0/mp_sgw_events";
                var3_8 = this.webClient;
                $continuation.L$0 = this;
                $continuation.L$1 = var3_8;
                $continuation.L$2 = var4_7;
                $continuation.L$3 = var5_6;
                $continuation.label = 1;
                v0 = this.partnerAgentService.getPartnerAgent((Continuation)$continuation);
                if (v0 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl32
            }
            case 1: {
                var5_6 = (Counters)$continuation.L$3;
                var4_7 = (String)$continuation.L$2;
                var3_8 = (WebClient)$continuation.L$1;
                this = (PrivatePipelineServiceCAPIPublisherFactory)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                var6_9 = v0;
                var9_10 = this.queueService;
                var10_11 = this.configDao;
                var11_12 = this.metrics;
                var12_13 = (String)var6_9;
                var13_14 = var5_6;
                var14_15 = var4_7;
                var15_16 = var3_8;
                return new PrivateConversionsApiSingleDestPublisher(var15_16, var14_15, var13_14, var12_13, var11_12, var10_11, var9_10);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PrivatePipelineServiceCAPIPublisherFactory$Companion;", "", "()V", "GRAPH_API_BASE_URL", "", "PRIVATE_CAPI_MAX_HTTP_POOL", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sinks.private-capi-sink.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

