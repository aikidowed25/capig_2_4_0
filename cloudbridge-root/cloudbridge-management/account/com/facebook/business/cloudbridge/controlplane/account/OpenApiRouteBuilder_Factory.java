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

import com.facebook.business.cloudbridge.controlplane.account.AccountAuthHandlers;
import com.facebook.business.cloudbridge.controlplane.account.OpenApiRouteBuilder;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class OpenApiRouteBuilder_Factory
implements Factory<OpenApiRouteBuilder> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<AccountAuthHandlers> accountAuthHandlersProvider;

    public OpenApiRouteBuilder_Factory(Provider<Vertx> vertxProvider, Provider<AccountAuthHandlers> accountAuthHandlersProvider) {
        this.vertxProvider = vertxProvider;
        this.accountAuthHandlersProvider = accountAuthHandlersProvider;
    }

    public OpenApiRouteBuilder get() {
        return OpenApiRouteBuilder_Factory.newInstance((Vertx)this.vertxProvider.get(), (AccountAuthHandlers)this.accountAuthHandlersProvider.get());
    }

    public static OpenApiRouteBuilder_Factory create(Provider<Vertx> vertxProvider, Provider<AccountAuthHandlers> accountAuthHandlersProvider) {
        return new OpenApiRouteBuilder_Factory(vertxProvider, accountAuthHandlersProvider);
    }

    public static OpenApiRouteBuilder newInstance(Vertx vertx, AccountAuthHandlers accountAuthHandlers) {
        return new OpenApiRouteBuilder(vertx, accountAuthHandlers);
    }
}

