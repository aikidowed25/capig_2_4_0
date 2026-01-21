/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.vertx.WebClientModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class WebClientModule_ProvideWebClientFactoryInternalFactory
implements Factory<WebClientFactory> {
    private final WebClientModule module;
    private final Provider<Vertx> vertxProvider;

    public WebClientModule_ProvideWebClientFactoryInternalFactory(WebClientModule module, Provider<Vertx> vertxProvider) {
        this.module = module;
        this.vertxProvider = vertxProvider;
    }

    public WebClientFactory get() {
        return WebClientModule_ProvideWebClientFactoryInternalFactory.provideWebClientFactoryInternal(this.module, (Vertx)this.vertxProvider.get());
    }

    public static WebClientModule_ProvideWebClientFactoryInternalFactory create(WebClientModule module, Provider<Vertx> vertxProvider) {
        return new WebClientModule_ProvideWebClientFactoryInternalFactory(module, vertxProvider);
    }

    public static WebClientFactory provideWebClientFactoryInternal(WebClientModule instance, Vertx vertx2) {
        return (WebClientFactory)Preconditions.checkNotNullFromProvides((Object)instance.provideWebClientFactoryInternal(vertx2));
    }
}

