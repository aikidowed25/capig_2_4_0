/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.cloudbridge.dataplane.DataPlaneVerticle;
import com.facebook.business.cloudbridge.dataplane.routes.DataPlaneRoutes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataPlaneRoutes_Factory
implements Factory<DataPlaneRoutes> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<DataPlaneVerticle> pipelineVerticleProvider;

    public DataPlaneRoutes_Factory(Provider<Vertx> vertxProvider, Provider<DataPlaneVerticle> pipelineVerticleProvider) {
        this.vertxProvider = vertxProvider;
        this.pipelineVerticleProvider = pipelineVerticleProvider;
    }

    public DataPlaneRoutes get() {
        return DataPlaneRoutes_Factory.newInstance((Vertx)this.vertxProvider.get(), (DataPlaneVerticle)((Object)this.pipelineVerticleProvider.get()));
    }

    public static DataPlaneRoutes_Factory create(Provider<Vertx> vertxProvider, Provider<DataPlaneVerticle> pipelineVerticleProvider) {
        return new DataPlaneRoutes_Factory(vertxProvider, pipelineVerticleProvider);
    }

    public static DataPlaneRoutes newInstance(Vertx vertx, DataPlaneVerticle pipelineVerticle) {
        return new DataPlaneRoutes(vertx, pipelineVerticle);
    }
}

