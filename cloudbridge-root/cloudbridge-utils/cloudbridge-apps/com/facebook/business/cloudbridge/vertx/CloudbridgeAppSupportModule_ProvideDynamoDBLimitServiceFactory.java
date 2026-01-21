/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.DynamoDBLimitService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.DynamoDBLimitService;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvideDynamoDBLimitServiceFactory
implements Factory<DynamoDBLimitService> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ProvideDynamoDBLimitServiceFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public DynamoDBLimitService get() {
        return CloudbridgeAppSupportModule_ProvideDynamoDBLimitServiceFactory.provideDynamoDBLimitService(this.module);
    }

    public static CloudbridgeAppSupportModule_ProvideDynamoDBLimitServiceFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ProvideDynamoDBLimitServiceFactory(module);
    }

    public static DynamoDBLimitService provideDynamoDBLimitService(CloudbridgeAppSupportModule instance) {
        return (DynamoDBLimitService)Preconditions.checkNotNullFromProvides((Object)instance.provideDynamoDBLimitService());
    }
}

