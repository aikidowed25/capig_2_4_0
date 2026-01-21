/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.offlineEvent;

import com.facebook.business.cloudbridge.capig.controlplane.web.offlineEvent.FileEventsAsyncJobHandler;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FileEventsAsyncJobHandler_Factory
implements Factory<FileEventsAsyncJobHandler> {
    private final Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public FileEventsAsyncJobHandler_Factory(Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.asyncJobTriggerServiceProvider = asyncJobTriggerServiceProvider;
        this.flagsProvider = flagsProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public FileEventsAsyncJobHandler get() {
        return FileEventsAsyncJobHandler_Factory.newInstance((AsyncJobTriggerService)this.asyncJobTriggerServiceProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static FileEventsAsyncJobHandler_Factory create(Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new FileEventsAsyncJobHandler_Factory(asyncJobTriggerServiceProvider, flagsProvider, clusterMetadataProvider);
    }

    public static FileEventsAsyncJobHandler newInstance(AsyncJobTriggerService asyncJobTriggerService, CloudbridgeFlags flags, ClusterMetadata clusterMetadata) {
        return new FileEventsAsyncJobHandler(asyncJobTriggerService, flags, clusterMetadata);
    }
}

