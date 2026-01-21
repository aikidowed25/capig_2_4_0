/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule
 *  com.facebook.business.cloudbridge.dataplane.processors.ModifyEventTimePipelineProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.RemoveInvalidFieldsPipelineProcessor
 *  com.facebook.business.cloudbridge.dataplane.sources.BrowserEventsPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.sources.CapiEventsPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.sources.FileEventsPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.sources.ImagePixelPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.webhook.sources.WebhookEventsPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.whatsapp.sources.WhatsAppEventsPipelineSource
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.AudienceStoreMultiDestPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.CustomHttpMultiDestPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.DataSinkHandler
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.KinesisPublisher
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineSink
 *  com.facebook.business.pipeline.api.PipelineSource
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver
 *  com.facebook.business.pltv.daos.interfaces.PltvService
 *  com.meta.business.cloudbridge.dataplane.processors.PipelineServiceEventFilterProcessor
 *  com.meta.business.cloudbridge.pipeline.observers.MissingRequiredParameterObserver
 *  com.meta.business.cloudbridge.pipeline.observers.PixelSdkProfilingDataObserver
 *  com.meta.business.cloudbridge.pipeline.observers.PurchaseEventValidationObserver
 *  com.meta.business.cloudbridge.pipeline.observers.SDKVersionUpdateObserver
 *  com.meta.business.cloudbridge.pipeline.observers.TestEventsObserver
 *  com.meta.business.cloudbridge.service.pipeline.ConversionsAPIMultiDestPublisher
 *  com.meta.business.cloudbridge.service.pipeline.PrivateConversionsAPIMultiDestPublisher
 *  com.meta.business.pipeline.core.PipelineDispatcherImpl
 *  com.meta.business.pipeline.core.PipelineService
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule;
import com.facebook.business.cloudbridge.dataplane.DataPlaneScoped;
import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule;
import com.facebook.business.cloudbridge.dataplane.processors.ModifyEventTimePipelineProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.RemoveInvalidFieldsPipelineProcessor;
import com.facebook.business.cloudbridge.dataplane.sources.BrowserEventsPipelineSource;
import com.facebook.business.cloudbridge.dataplane.sources.CapiEventsPipelineSource;
import com.facebook.business.cloudbridge.dataplane.sources.FileEventsPipelineSource;
import com.facebook.business.cloudbridge.dataplane.sources.ImagePixelPipelineSource;
import com.facebook.business.cloudbridge.dataplane.webhook.sources.WebhookEventsPipelineSource;
import com.facebook.business.cloudbridge.dataplane.whatsapp.sources.WhatsAppEventsPipelineSource;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.AudienceStoreMultiDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.CustomHttpMultiDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.DataSinkHandler;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.KinesisPublisher;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.PipelineSink;
import com.facebook.business.pipeline.api.PipelineSource;
import com.facebook.business.pipeline.api.PreProcessingPipelineObserver;
import com.facebook.business.pltv.daos.interfaces.PltvService;
import com.meta.business.cloudbridge.dataplane.processors.PipelineServiceEventFilterProcessor;
import com.meta.business.cloudbridge.pipeline.observers.MissingRequiredParameterObserver;
import com.meta.business.cloudbridge.pipeline.observers.PixelSdkProfilingDataObserver;
import com.meta.business.cloudbridge.pipeline.observers.PurchaseEventValidationObserver;
import com.meta.business.cloudbridge.pipeline.observers.SDKVersionUpdateObserver;
import com.meta.business.cloudbridge.pipeline.observers.TestEventsObserver;
import com.meta.business.cloudbridge.service.pipeline.ConversionsAPIMultiDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PrivateConversionsAPIMultiDestPublisher;
import com.meta.business.pipeline.core.PipelineDispatcherImpl;
import com.meta.business.pipeline.core.PipelineService;
import dagger.Module;
import dagger.Provides;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module(includes={KinesisModule.class, CloudBridgeScopesModule.class})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00be\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J6\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00102\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0007J>\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00102\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0007J6\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00102\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0007\u00a8\u0006>"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/daggers/DataPlaneModule;", "", "()V", "providePipelineDispatcher", "Lcom/facebook/business/pipeline/api/PipelineDispatcher;", "pipelineDispatcherImpl", "Lcom/meta/business/pipeline/core/PipelineDispatcherImpl;", "providePipelineService", "Lcom/meta/business/pipeline/core/PipelineService;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "cloudbridgeFlags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "pltvService", "Lcom/facebook/business/pltv/daos/interfaces/PltvService;", "providePipelineServiceProcessorList", "", "Lcom/facebook/business/pipeline/api/PipelineProcessor;", "eventFilterProcessor", "Lcom/meta/business/cloudbridge/dataplane/processors/PipelineServiceEventFilterProcessor;", "sanitizingProcessor", "Lcom/facebook/business/cloudbridge/dataplane/processors/RemoveInvalidFieldsPipelineProcessor;", "eventTimeProcessor", "Lcom/facebook/business/cloudbridge/dataplane/processors/ModifyEventTimePipelineProcessor;", "providePipelineServiceSinks", "Lcom/facebook/business/pipeline/api/PipelineSink;", "capiPublisher", "Lcom/meta/business/cloudbridge/service/pipeline/ConversionsAPIMultiDestPublisher;", "privateCAPIPublisher", "Lcom/meta/business/cloudbridge/service/pipeline/PrivateConversionsAPIMultiDestPublisher;", "kinesisPublisher", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/KinesisPublisher;", "customHttpMultiDestPublisher", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/CustomHttpMultiDestPublisher;", "audienceStorePublisher", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/AudienceStoreMultiDestPublisher;", "providePipelineSources", "Lcom/facebook/business/pipeline/api/PipelineSource;", "browserEventsPipelineSource", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserEventsPipelineSource;", "capiEventsPipelineSource", "Lcom/facebook/business/cloudbridge/dataplane/sources/CapiEventsPipelineSource;", "imagePixelPipelineSource", "Lcom/facebook/business/cloudbridge/dataplane/sources/ImagePixelPipelineSource;", "fileSource", "Lcom/facebook/business/cloudbridge/dataplane/sources/FileEventsPipelineSource;", "whatsAppSource", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/sources/WhatsAppEventsPipelineSource;", "webhookSource", "Lcom/facebook/business/cloudbridge/dataplane/webhook/sources/WebhookEventsPipelineSource;", "providePreProcessingPipelineObserverList", "Lcom/facebook/business/pipeline/api/PreProcessingPipelineObserver;", "purchaseEventValidationObserver", "Lcom/meta/business/cloudbridge/pipeline/observers/PurchaseEventValidationObserver;", "testEventsObserver", "Lcom/meta/business/cloudbridge/pipeline/observers/TestEventsObserver;", "sdkVersionUpdateObserver", "Lcom/meta/business/cloudbridge/pipeline/observers/SDKVersionUpdateObserver;", "missingRequiredParameterObserver", "Lcom/meta/business/cloudbridge/pipeline/observers/MissingRequiredParameterObserver;", "pixelSdkProfilingDataObserver", "Lcom/meta/business/cloudbridge/pipeline/observers/PixelSdkProfilingDataObserver;", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
public final class DataPlaneModule {
    @Provides
    @Named(value="PipelineSources")
    @NotNull
    public final List<PipelineSource> providePipelineSources(@NotNull BrowserEventsPipelineSource browserEventsPipelineSource, @NotNull CapiEventsPipelineSource capiEventsPipelineSource, @NotNull ImagePixelPipelineSource imagePixelPipelineSource, @NotNull FileEventsPipelineSource fileSource, @NotNull WhatsAppEventsPipelineSource whatsAppSource, @NotNull WebhookEventsPipelineSource webhookSource) {
        Intrinsics.checkNotNullParameter((Object)browserEventsPipelineSource, (String)"browserEventsPipelineSource");
        Intrinsics.checkNotNullParameter((Object)capiEventsPipelineSource, (String)"capiEventsPipelineSource");
        Intrinsics.checkNotNullParameter((Object)imagePixelPipelineSource, (String)"imagePixelPipelineSource");
        Intrinsics.checkNotNullParameter((Object)fileSource, (String)"fileSource");
        Intrinsics.checkNotNullParameter((Object)whatsAppSource, (String)"whatsAppSource");
        Intrinsics.checkNotNullParameter((Object)webhookSource, (String)"webhookSource");
        Object[] objectArray = new PipelineSource[]{browserEventsPipelineSource, capiEventsPipelineSource, imagePixelPipelineSource, fileSource, whatsAppSource, webhookSource};
        return CollectionsKt.listOf((Object[])objectArray);
    }

    @Provides
    @Named(value="PreProcessingPipelineObserverList")
    @NotNull
    public final List<PreProcessingPipelineObserver> providePreProcessingPipelineObserverList(@NotNull PurchaseEventValidationObserver purchaseEventValidationObserver, @NotNull TestEventsObserver testEventsObserver, @NotNull SDKVersionUpdateObserver sdkVersionUpdateObserver, @NotNull MissingRequiredParameterObserver missingRequiredParameterObserver, @NotNull PixelSdkProfilingDataObserver pixelSdkProfilingDataObserver) {
        Intrinsics.checkNotNullParameter((Object)purchaseEventValidationObserver, (String)"purchaseEventValidationObserver");
        Intrinsics.checkNotNullParameter((Object)testEventsObserver, (String)"testEventsObserver");
        Intrinsics.checkNotNullParameter((Object)sdkVersionUpdateObserver, (String)"sdkVersionUpdateObserver");
        Intrinsics.checkNotNullParameter((Object)missingRequiredParameterObserver, (String)"missingRequiredParameterObserver");
        Intrinsics.checkNotNullParameter((Object)pixelSdkProfilingDataObserver, (String)"pixelSdkProfilingDataObserver");
        Object[] objectArray = new PreProcessingPipelineObserver[]{purchaseEventValidationObserver, testEventsObserver, sdkVersionUpdateObserver, missingRequiredParameterObserver, pixelSdkProfilingDataObserver};
        return CollectionsKt.listOf((Object[])objectArray);
    }

    @Provides
    @Named(value="PipelineServiceProcessorList")
    @NotNull
    public final List<PipelineProcessor> providePipelineServiceProcessorList(@NotNull PipelineServiceEventFilterProcessor eventFilterProcessor, @NotNull RemoveInvalidFieldsPipelineProcessor sanitizingProcessor, @NotNull ModifyEventTimePipelineProcessor eventTimeProcessor) {
        Intrinsics.checkNotNullParameter((Object)eventFilterProcessor, (String)"eventFilterProcessor");
        Intrinsics.checkNotNullParameter((Object)sanitizingProcessor, (String)"sanitizingProcessor");
        Intrinsics.checkNotNullParameter((Object)eventTimeProcessor, (String)"eventTimeProcessor");
        Object[] objectArray = new PipelineProcessor[]{eventFilterProcessor, sanitizingProcessor, eventTimeProcessor};
        return CollectionsKt.listOf((Object[])objectArray);
    }

    @Provides
    @Named(value="PipelineServiceSinks")
    @NotNull
    public final List<PipelineSink> providePipelineServiceSinks(@NotNull ConversionsAPIMultiDestPublisher capiPublisher, @NotNull PrivateConversionsAPIMultiDestPublisher privateCAPIPublisher, @NotNull KinesisPublisher kinesisPublisher, @NotNull CustomHttpMultiDestPublisher customHttpMultiDestPublisher, @NotNull AudienceStoreMultiDestPublisher audienceStorePublisher) {
        Intrinsics.checkNotNullParameter((Object)capiPublisher, (String)"capiPublisher");
        Intrinsics.checkNotNullParameter((Object)privateCAPIPublisher, (String)"privateCAPIPublisher");
        Intrinsics.checkNotNullParameter((Object)kinesisPublisher, (String)"kinesisPublisher");
        Intrinsics.checkNotNullParameter((Object)customHttpMultiDestPublisher, (String)"customHttpMultiDestPublisher");
        Intrinsics.checkNotNullParameter((Object)audienceStorePublisher, (String)"audienceStorePublisher");
        Object[] objectArray = new DataSinkHandler[]{capiPublisher, kinesisPublisher, customHttpMultiDestPublisher, audienceStorePublisher, privateCAPIPublisher};
        ArrayList defaultSinks = CollectionsKt.arrayListOf((Object[])objectArray);
        return defaultSinks;
    }

    @DataPlaneScoped
    @Provides
    @NotNull
    public final PipelineService providePipelineService(@NotNull ConfigAccessor configAccessor, @NotNull CloudbridgeFlags cloudbridgeFlags, @NotNull PltvService pltvService) {
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)cloudbridgeFlags, (String)"cloudbridgeFlags");
        Intrinsics.checkNotNullParameter((Object)pltvService, (String)"pltvService");
        return new PipelineService(configAccessor, cloudbridgeFlags, pltvService);
    }

    @DataPlaneScoped
    @Provides
    @NotNull
    public final PipelineDispatcher providePipelineDispatcher(@NotNull PipelineDispatcherImpl pipelineDispatcherImpl) {
        Intrinsics.checkNotNullParameter((Object)pipelineDispatcherImpl, (String)"pipelineDispatcherImpl");
        return (PipelineDispatcher)pipelineDispatcherImpl;
    }
}

