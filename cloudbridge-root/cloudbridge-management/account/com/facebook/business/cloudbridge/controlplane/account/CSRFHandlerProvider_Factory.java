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
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.controlplane.account.CSRFHandlerProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class CSRFHandlerProvider_Factory
implements Factory<CSRFHandlerProvider> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<String> appSecretProvider;

    public CSRFHandlerProvider_Factory(Provider<Vertx> vertxProvider, Provider<String> appSecretProvider) {
        this.vertxProvider = vertxProvider;
        this.appSecretProvider = appSecretProvider;
    }

    public CSRFHandlerProvider get() {
        return CSRFHandlerProvider_Factory.newInstance((Vertx)this.vertxProvider.get(), (String)this.appSecretProvider.get());
    }

    public static CSRFHandlerProvider_Factory create(Provider<Vertx> vertxProvider, Provider<String> appSecretProvider) {
        return new CSRFHandlerProvider_Factory(vertxProvider, appSecretProvider);
    }

    public static CSRFHandlerProvider newInstance(Vertx vertx, String appSecret) {
        return new CSRFHandlerProvider(vertx, appSecret);
    }
}

