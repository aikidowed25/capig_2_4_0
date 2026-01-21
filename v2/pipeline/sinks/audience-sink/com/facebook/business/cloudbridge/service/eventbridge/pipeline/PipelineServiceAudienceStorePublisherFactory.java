/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.managers.interfaces.AudienceDataManager
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.DisabledSinkPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.meta.business.cloudbridge.service.pipeline.PipelineServicePublisherFactory
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.pipeline;

import com.facebook.business.audience.managers.interfaces.AudienceDataManager;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.AudienceStoreSingleDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.DisabledSinkPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceAudienceStorePublisherFactory;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.meta.business.cloudbridge.service.pipeline.PipelineServicePublisherFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/PipelineServiceAudienceStorePublisherFactory;", "Lcom/meta/business/cloudbridge/service/pipeline/PipelineServicePublisherFactory;", "audienceDataManager", "Lcom/facebook/business/audience/managers/interfaces/AudienceDataManager;", "dataDestDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/audience/managers/interfaces/AudienceDataManager;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "getPublisher", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventsPublisher;", "tenantId", "", "destinationId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sinks.audience-sink.jar-java17"})
public final class PipelineServiceAudienceStorePublisherFactory
implements PipelineServicePublisherFactory {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceDataManager audienceDataManager;
    @NotNull
    private final DataDestinationDbDaoCacheWrapper dataDestDbDao;
    @NotNull
    private final Counters counters;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public PipelineServiceAudienceStorePublisherFactory(@NotNull AudienceDataManager audienceDataManager, @NotNull DataDestinationDbDaoCacheWrapper dataDestDbDao, @NotNull Counters counters, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)audienceDataManager, (String)"audienceDataManager");
        Intrinsics.checkNotNullParameter((Object)dataDestDbDao, (String)"dataDestDbDao");
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.audienceDataManager = audienceDataManager;
        this.dataDestDbDao = dataDestDbDao;
        this.counters = counters;
        this.metrics = metrics;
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
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineServiceAudienceStorePublisherFactory this$0;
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
                PipelineServiceAudienceStorePublisherFactory.logger.debug((Function0)new Function0<Object>((String)tenantId){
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
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl25
            }
            case 1: {
                destinationId = (String)$continuation.L$1;
                this = (PipelineServiceAudienceStorePublisherFactory)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                v1 = dataDestConfig = (DataDestinationConfig)v0;
                Intrinsics.checkNotNull((Object)v1);
                if (!v1.getEnabled()) {
                    PipelineServiceAudienceStorePublisherFactory.logger.info((Function0)new Function0<Object>(destinationId){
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
                return new AudienceStoreSingleDestPublisher(this.audienceDataManager, dataDestConfig, this.counters, this.metrics);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/PipelineServiceAudienceStorePublisherFactory$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sinks.audience-sink.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

