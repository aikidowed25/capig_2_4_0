/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory
implements Factory<DatabaseProviders> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public DatabaseProviders get() {
        return CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory.provideDatabaseProvider(this.module);
    }

    public static CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory(module);
    }

    public static DatabaseProviders provideDatabaseProvider(CloudbridgeAppSupportModule instance) {
        return (DatabaseProviders)Preconditions.checkNotNullFromProvides((Object)instance.provideDatabaseProvider());
    }
}

