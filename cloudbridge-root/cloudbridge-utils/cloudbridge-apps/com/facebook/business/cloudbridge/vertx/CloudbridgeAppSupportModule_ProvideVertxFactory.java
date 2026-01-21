/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.meters.MeterOptionsProvider
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.meters.MeterOptionsProvider;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvideVertxFactory
implements Factory<Vertx> {
    private final CloudbridgeAppSupportModule module;
    private final Provider<MeterOptionsProvider> meterOptionsProvider;
    private final Provider<MeterConfig> meterConfigProvider;

    public CloudbridgeAppSupportModule_ProvideVertxFactory(CloudbridgeAppSupportModule module, Provider<MeterOptionsProvider> meterOptionsProvider, Provider<MeterConfig> meterConfigProvider) {
        this.module = module;
        this.meterOptionsProvider = meterOptionsProvider;
        this.meterConfigProvider = meterConfigProvider;
    }

    public Vertx get() {
        return CloudbridgeAppSupportModule_ProvideVertxFactory.provideVertx(this.module, (MeterOptionsProvider)this.meterOptionsProvider.get(), (MeterConfig)this.meterConfigProvider.get());
    }

    public static CloudbridgeAppSupportModule_ProvideVertxFactory create(CloudbridgeAppSupportModule module, Provider<MeterOptionsProvider> meterOptionsProvider, Provider<MeterConfig> meterConfigProvider) {
        return new CloudbridgeAppSupportModule_ProvideVertxFactory(module, meterOptionsProvider, meterConfigProvider);
    }

    public static Vertx provideVertx(CloudbridgeAppSupportModule instance, MeterOptionsProvider meterOptionsProvider, MeterConfig meterConfig) {
        return (Vertx)Preconditions.checkNotNullFromProvides((Object)instance.provideVertx(meterOptionsProvider, meterConfig));
    }
}

