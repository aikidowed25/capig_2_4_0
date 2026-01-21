/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.auth.usertoken.impl.UserTokenManagerImpl
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.auth.usertoken.impl;

import com.facebook.business.cloudbridge.auth.usertoken.impl.UserTokenManagerImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class UserTokenManagerImpl_Factory
implements Factory<UserTokenManagerImpl> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<String> appSecretProvider;

    public UserTokenManagerImpl_Factory(Provider<Vertx> vertxProvider, Provider<String> appSecretProvider) {
        this.vertxProvider = vertxProvider;
        this.appSecretProvider = appSecretProvider;
    }

    public UserTokenManagerImpl get() {
        return UserTokenManagerImpl_Factory.newInstance((Vertx)this.vertxProvider.get(), (String)this.appSecretProvider.get());
    }

    public static UserTokenManagerImpl_Factory create(Provider<Vertx> vertxProvider, Provider<String> appSecretProvider) {
        return new UserTokenManagerImpl_Factory(vertxProvider, appSecretProvider);
    }

    public static UserTokenManagerImpl newInstance(Vertx vertx, String appSecret) {
        return new UserTokenManagerImpl(vertx, appSecret);
    }
}

