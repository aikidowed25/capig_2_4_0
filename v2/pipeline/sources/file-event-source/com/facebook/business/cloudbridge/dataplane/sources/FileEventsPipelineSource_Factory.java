/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.sources;

import com.facebook.business.cloudbridge.dataplane.FileEventsHandler;
import com.facebook.business.cloudbridge.dataplane.sources.FileEventsPipelineSource;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FileEventsPipelineSource_Factory
implements Factory<FileEventsPipelineSource> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<FileEventsHandler> handlerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public FileEventsPipelineSource_Factory(Provider<Vertx> vertxProvider, Provider<FileEventsHandler> handlerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.vertxProvider = vertxProvider;
        this.handlerProvider = handlerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public FileEventsPipelineSource get() {
        return FileEventsPipelineSource_Factory.newInstance((Vertx)this.vertxProvider.get(), (FileEventsHandler)this.handlerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static FileEventsPipelineSource_Factory create(Provider<Vertx> vertxProvider, Provider<FileEventsHandler> handlerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new FileEventsPipelineSource_Factory(vertxProvider, handlerProvider, clusterMetadataProvider);
    }

    public static FileEventsPipelineSource newInstance(Vertx vertx, FileEventsHandler handler, ClusterMetadata clusterMetadata) {
        return new FileEventsPipelineSource(vertx, handler, clusterMetadata);
    }
}

