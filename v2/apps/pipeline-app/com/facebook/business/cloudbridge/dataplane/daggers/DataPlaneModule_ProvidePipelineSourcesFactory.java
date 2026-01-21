/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.sources.BrowserEventsPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.sources.CapiEventsPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.sources.FileEventsPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.sources.ImagePixelPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.webhook.sources.WebhookEventsPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.whatsapp.sources.WhatsAppEventsPipelineSource
 *  com.facebook.business.pipeline.api.PipelineSource
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule;
import com.facebook.business.cloudbridge.dataplane.sources.BrowserEventsPipelineSource;
import com.facebook.business.cloudbridge.dataplane.sources.CapiEventsPipelineSource;
import com.facebook.business.cloudbridge.dataplane.sources.FileEventsPipelineSource;
import com.facebook.business.cloudbridge.dataplane.sources.ImagePixelPipelineSource;
import com.facebook.business.cloudbridge.dataplane.webhook.sources.WebhookEventsPipelineSource;
import com.facebook.business.cloudbridge.dataplane.whatsapp.sources.WhatsAppEventsPipelineSource;
import com.facebook.business.pipeline.api.PipelineSource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.List;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class DataPlaneModule_ProvidePipelineSourcesFactory
implements Factory<List<PipelineSource>> {
    private final DataPlaneModule module;
    private final Provider<BrowserEventsPipelineSource> browserEventsPipelineSourceProvider;
    private final Provider<CapiEventsPipelineSource> capiEventsPipelineSourceProvider;
    private final Provider<ImagePixelPipelineSource> imagePixelPipelineSourceProvider;
    private final Provider<FileEventsPipelineSource> fileSourceProvider;
    private final Provider<WhatsAppEventsPipelineSource> whatsAppSourceProvider;
    private final Provider<WebhookEventsPipelineSource> webhookSourceProvider;

    public DataPlaneModule_ProvidePipelineSourcesFactory(DataPlaneModule module, Provider<BrowserEventsPipelineSource> browserEventsPipelineSourceProvider, Provider<CapiEventsPipelineSource> capiEventsPipelineSourceProvider, Provider<ImagePixelPipelineSource> imagePixelPipelineSourceProvider, Provider<FileEventsPipelineSource> fileSourceProvider, Provider<WhatsAppEventsPipelineSource> whatsAppSourceProvider, Provider<WebhookEventsPipelineSource> webhookSourceProvider) {
        this.module = module;
        this.browserEventsPipelineSourceProvider = browserEventsPipelineSourceProvider;
        this.capiEventsPipelineSourceProvider = capiEventsPipelineSourceProvider;
        this.imagePixelPipelineSourceProvider = imagePixelPipelineSourceProvider;
        this.fileSourceProvider = fileSourceProvider;
        this.whatsAppSourceProvider = whatsAppSourceProvider;
        this.webhookSourceProvider = webhookSourceProvider;
    }

    public List<PipelineSource> get() {
        return DataPlaneModule_ProvidePipelineSourcesFactory.providePipelineSources(this.module, (BrowserEventsPipelineSource)this.browserEventsPipelineSourceProvider.get(), (CapiEventsPipelineSource)this.capiEventsPipelineSourceProvider.get(), (ImagePixelPipelineSource)this.imagePixelPipelineSourceProvider.get(), (FileEventsPipelineSource)this.fileSourceProvider.get(), (WhatsAppEventsPipelineSource)this.whatsAppSourceProvider.get(), (WebhookEventsPipelineSource)this.webhookSourceProvider.get());
    }

    public static DataPlaneModule_ProvidePipelineSourcesFactory create(DataPlaneModule module, Provider<BrowserEventsPipelineSource> browserEventsPipelineSourceProvider, Provider<CapiEventsPipelineSource> capiEventsPipelineSourceProvider, Provider<ImagePixelPipelineSource> imagePixelPipelineSourceProvider, Provider<FileEventsPipelineSource> fileSourceProvider, Provider<WhatsAppEventsPipelineSource> whatsAppSourceProvider, Provider<WebhookEventsPipelineSource> webhookSourceProvider) {
        return new DataPlaneModule_ProvidePipelineSourcesFactory(module, browserEventsPipelineSourceProvider, capiEventsPipelineSourceProvider, imagePixelPipelineSourceProvider, fileSourceProvider, whatsAppSourceProvider, webhookSourceProvider);
    }

    public static List<PipelineSource> providePipelineSources(DataPlaneModule instance, BrowserEventsPipelineSource browserEventsPipelineSource, CapiEventsPipelineSource capiEventsPipelineSource, ImagePixelPipelineSource imagePixelPipelineSource, FileEventsPipelineSource fileSource, WhatsAppEventsPipelineSource whatsAppSource, WebhookEventsPipelineSource webhookSource) {
        return (List)Preconditions.checkNotNullFromProvides(instance.providePipelineSources(browserEventsPipelineSource, capiEventsPipelineSource, imagePixelPipelineSource, fileSource, whatsAppSource, webhookSource));
    }
}

