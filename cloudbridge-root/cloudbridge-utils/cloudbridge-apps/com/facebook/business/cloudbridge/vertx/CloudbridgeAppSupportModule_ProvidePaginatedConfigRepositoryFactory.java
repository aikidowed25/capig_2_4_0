/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvidePaginatedConfigRepositoryFactory
implements Factory<PaginatedConfigRepository> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ProvidePaginatedConfigRepositoryFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public PaginatedConfigRepository get() {
        return CloudbridgeAppSupportModule_ProvidePaginatedConfigRepositoryFactory.providePaginatedConfigRepository(this.module);
    }

    public static CloudbridgeAppSupportModule_ProvidePaginatedConfigRepositoryFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ProvidePaginatedConfigRepositoryFactory(module);
    }

    public static PaginatedConfigRepository providePaginatedConfigRepository(CloudbridgeAppSupportModule instance) {
        return (PaginatedConfigRepository)Preconditions.checkNotNullFromProvides((Object)instance.providePaginatedConfigRepository());
    }
}

