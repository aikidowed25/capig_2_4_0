/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.pltv.daos.interfaces.PltvService
 *  com.meta.business.pipeline.core.PipelineService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.pltv.daos.interfaces.PltvService;
import com.meta.business.pipeline.core.PipelineService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="com.facebook.business.cloudbridge.dataplane.DataPlaneScoped")
@QualifierMetadata
@DaggerGenerated
public final class DataPlaneModule_ProvidePipelineServiceFactory
implements Factory<PipelineService> {
    private final DataPlaneModule module;
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<CloudbridgeFlags> cloudbridgeFlagsProvider;
    private final Provider<PltvService> pltvServiceProvider;

    public DataPlaneModule_ProvidePipelineServiceFactory(DataPlaneModule module, Provider<ConfigAccessor> configAccessorProvider, Provider<CloudbridgeFlags> cloudbridgeFlagsProvider, Provider<PltvService> pltvServiceProvider) {
        this.module = module;
        this.configAccessorProvider = configAccessorProvider;
        this.cloudbridgeFlagsProvider = cloudbridgeFlagsProvider;
        this.pltvServiceProvider = pltvServiceProvider;
    }

    public PipelineService get() {
        return DataPlaneModule_ProvidePipelineServiceFactory.providePipelineService(this.module, (ConfigAccessor)this.configAccessorProvider.get(), (CloudbridgeFlags)this.cloudbridgeFlagsProvider.get(), (PltvService)this.pltvServiceProvider.get());
    }

    public static DataPlaneModule_ProvidePipelineServiceFactory create(DataPlaneModule module, Provider<ConfigAccessor> configAccessorProvider, Provider<CloudbridgeFlags> cloudbridgeFlagsProvider, Provider<PltvService> pltvServiceProvider) {
        return new DataPlaneModule_ProvidePipelineServiceFactory(module, configAccessorProvider, cloudbridgeFlagsProvider, pltvServiceProvider);
    }

    public static PipelineService providePipelineService(DataPlaneModule instance, ConfigAccessor configAccessor, CloudbridgeFlags cloudbridgeFlags, PltvService pltvService) {
        return (PipelineService)Preconditions.checkNotNullFromProvides((Object)instance.providePipelineService(configAccessor, cloudbridgeFlags, pltvService));
    }
}

