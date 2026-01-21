/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.sources;

import com.facebook.business.cloudbridge.dataplane.ImagePixelRequestParamsHandler;
import com.facebook.business.cloudbridge.dataplane.sources.ImagePixelPipelineSource;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ImagePixelPipelineSource_Factory
implements Factory<ImagePixelPipelineSource> {
    private final Provider<ImagePixelRequestParamsHandler> handlerProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public ImagePixelPipelineSource_Factory(Provider<ImagePixelRequestParamsHandler> handlerProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.handlerProvider = handlerProvider;
        this.metricsProvider = metricsProvider;
    }

    public ImagePixelPipelineSource get() {
        return ImagePixelPipelineSource_Factory.newInstance((ImagePixelRequestParamsHandler)((Object)this.handlerProvider.get()), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static ImagePixelPipelineSource_Factory create(Provider<ImagePixelRequestParamsHandler> handlerProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new ImagePixelPipelineSource_Factory(handlerProvider, metricsProvider);
    }

    public static ImagePixelPipelineSource newInstance(ImagePixelRequestParamsHandler handler, CloudbridgeMetrics metrics) {
        return new ImagePixelPipelineSource(handler, metrics);
    }
}

