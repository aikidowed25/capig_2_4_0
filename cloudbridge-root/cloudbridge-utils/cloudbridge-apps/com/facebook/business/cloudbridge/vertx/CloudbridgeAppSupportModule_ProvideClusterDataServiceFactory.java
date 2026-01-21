/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory
implements Factory<ClusterDataService> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public ClusterDataService get() {
        return CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory.provideClusterDataService(this.module);
    }

    public static CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory(module);
    }

    public static ClusterDataService provideClusterDataService(CloudbridgeAppSupportModule instance) {
        return (ClusterDataService)Preconditions.checkNotNullFromProvides((Object)instance.provideClusterDataService());
    }
}

