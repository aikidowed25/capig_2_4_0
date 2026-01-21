/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.jobs;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerServiceModule;
import com.facebook.business.cloudbridge.jobs.EcsAsyncJobTriggerServiceImpl;
import com.facebook.business.cloudbridge.jobs.K8sAsyncJobTriggerServiceImpl;
import com.facebook.business.cloudbridge.jobs.NoopAsyncJobTriggerServiceImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AsyncJobTriggerServiceModule_ProvideAsyncJobTriggerServiceFactory
implements Factory<AsyncJobTriggerService> {
    private final AsyncJobTriggerServiceModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<EcsAsyncJobTriggerServiceImpl> ecsAsyncJobTriggerServiceImplProvider;
    private final Provider<K8sAsyncJobTriggerServiceImpl> k8sAsyncJobTriggerServiceImplProvider;
    private final Provider<NoopAsyncJobTriggerServiceImpl> noopAsyncJobTriggerServiceImplProvider;

    public AsyncJobTriggerServiceModule_ProvideAsyncJobTriggerServiceFactory(AsyncJobTriggerServiceModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<EcsAsyncJobTriggerServiceImpl> ecsAsyncJobTriggerServiceImplProvider, Provider<K8sAsyncJobTriggerServiceImpl> k8sAsyncJobTriggerServiceImplProvider, Provider<NoopAsyncJobTriggerServiceImpl> noopAsyncJobTriggerServiceImplProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.ecsAsyncJobTriggerServiceImplProvider = ecsAsyncJobTriggerServiceImplProvider;
        this.k8sAsyncJobTriggerServiceImplProvider = k8sAsyncJobTriggerServiceImplProvider;
        this.noopAsyncJobTriggerServiceImplProvider = noopAsyncJobTriggerServiceImplProvider;
    }

    public AsyncJobTriggerService get() {
        return AsyncJobTriggerServiceModule_ProvideAsyncJobTriggerServiceFactory.provideAsyncJobTriggerService(this.module, (ClusterMetadata)this.clusterMetadataProvider.get(), this.ecsAsyncJobTriggerServiceImplProvider, this.k8sAsyncJobTriggerServiceImplProvider, this.noopAsyncJobTriggerServiceImplProvider);
    }

    public static AsyncJobTriggerServiceModule_ProvideAsyncJobTriggerServiceFactory create(AsyncJobTriggerServiceModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<EcsAsyncJobTriggerServiceImpl> ecsAsyncJobTriggerServiceImplProvider, Provider<K8sAsyncJobTriggerServiceImpl> k8sAsyncJobTriggerServiceImplProvider, Provider<NoopAsyncJobTriggerServiceImpl> noopAsyncJobTriggerServiceImplProvider) {
        return new AsyncJobTriggerServiceModule_ProvideAsyncJobTriggerServiceFactory(module, clusterMetadataProvider, ecsAsyncJobTriggerServiceImplProvider, k8sAsyncJobTriggerServiceImplProvider, noopAsyncJobTriggerServiceImplProvider);
    }

    public static AsyncJobTriggerService provideAsyncJobTriggerService(AsyncJobTriggerServiceModule instance, ClusterMetadata clusterMetadata, Provider<EcsAsyncJobTriggerServiceImpl> ecsAsyncJobTriggerServiceImpl, Provider<K8sAsyncJobTriggerServiceImpl> k8sAsyncJobTriggerServiceImpl, Provider<NoopAsyncJobTriggerServiceImpl> noopAsyncJobTriggerServiceImpl) {
        return (AsyncJobTriggerService)Preconditions.checkNotNullFromProvides((Object)instance.provideAsyncJobTriggerService(clusterMetadata, ecsAsyncJobTriggerServiceImpl, k8sAsyncJobTriggerServiceImpl, noopAsyncJobTriggerServiceImpl));
    }
}

