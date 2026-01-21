/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.lock.LockService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.lock.LockService;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvideLockServiceFactory
implements Factory<LockService> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ProvideLockServiceFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public LockService get() {
        return CloudbridgeAppSupportModule_ProvideLockServiceFactory.provideLockService(this.module);
    }

    public static CloudbridgeAppSupportModule_ProvideLockServiceFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ProvideLockServiceFactory(module);
    }

    public static LockService provideLockService(CloudbridgeAppSupportModule instance) {
        return (LockService)Preconditions.checkNotNullFromProvides((Object)instance.provideLockService());
    }
}

