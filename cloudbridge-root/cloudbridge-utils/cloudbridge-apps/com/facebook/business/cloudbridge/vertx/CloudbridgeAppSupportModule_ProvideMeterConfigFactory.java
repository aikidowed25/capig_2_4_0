/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvideMeterConfigFactory
implements Factory<MeterConfig> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ProvideMeterConfigFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public MeterConfig get() {
        return CloudbridgeAppSupportModule_ProvideMeterConfigFactory.provideMeterConfig(this.module);
    }

    public static CloudbridgeAppSupportModule_ProvideMeterConfigFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ProvideMeterConfigFactory(module);
    }

    public static MeterConfig provideMeterConfig(CloudbridgeAppSupportModule instance) {
        return (MeterConfig)Preconditions.checkNotNullFromProvides((Object)instance.provideMeterConfig());
    }
}

