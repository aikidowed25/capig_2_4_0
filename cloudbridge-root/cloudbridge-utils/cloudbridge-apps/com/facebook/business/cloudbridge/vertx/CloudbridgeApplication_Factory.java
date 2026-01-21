/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.logging.CloudbridgeLogLevelVerticle
 *  com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImplBootstrapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Verticle
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.logging.CloudbridgeLogLevelVerticle;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImplBootstrapper;
import com.facebook.business.cloudbridge.vertx.CloudbridgeApplication;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Verticle;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class CloudbridgeApplication_Factory
implements Factory<CloudbridgeApplication> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<Verticle> mainVerticleProvider;
    private final Provider<CloudbridgeMetricsImplBootstrapper> bootstrapProvider;
    private final Provider<CloudbridgeLogLevelVerticle> logLevelVerticleProvider;

    public CloudbridgeApplication_Factory(Provider<Vertx> vertxProvider, Provider<Verticle> mainVerticleProvider, Provider<CloudbridgeMetricsImplBootstrapper> bootstrapProvider, Provider<CloudbridgeLogLevelVerticle> logLevelVerticleProvider) {
        this.vertxProvider = vertxProvider;
        this.mainVerticleProvider = mainVerticleProvider;
        this.bootstrapProvider = bootstrapProvider;
        this.logLevelVerticleProvider = logLevelVerticleProvider;
    }

    public CloudbridgeApplication get() {
        return CloudbridgeApplication_Factory.newInstance((Vertx)this.vertxProvider.get(), (Verticle)this.mainVerticleProvider.get(), (CloudbridgeMetricsImplBootstrapper)this.bootstrapProvider.get(), (CloudbridgeLogLevelVerticle)this.logLevelVerticleProvider.get());
    }

    public static CloudbridgeApplication_Factory create(Provider<Vertx> vertxProvider, Provider<Verticle> mainVerticleProvider, Provider<CloudbridgeMetricsImplBootstrapper> bootstrapProvider, Provider<CloudbridgeLogLevelVerticle> logLevelVerticleProvider) {
        return new CloudbridgeApplication_Factory(vertxProvider, mainVerticleProvider, bootstrapProvider, logLevelVerticleProvider);
    }

    public static CloudbridgeApplication newInstance(Vertx vertx2, Verticle mainVerticle, CloudbridgeMetricsImplBootstrapper bootstrap, CloudbridgeLogLevelVerticle logLevelVerticle) {
        return new CloudbridgeApplication(vertx2, mainVerticle, bootstrap, logLevelVerticle);
    }
}

