/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.auth.usertoken.UserTokenManager
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.auth.usertoken.UserTokenManager;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PrepareWebsiteLauncherQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PrepareWebsiteLauncherQuery_Factory
implements Factory<PrepareWebsiteLauncherQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<UserTokenManager> userTokenManagerProvider;
    private final Provider<WebClient> webClientProvider;

    public PrepareWebsiteLauncherQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<UserTokenManager> userTokenManagerProvider, Provider<WebClient> webClientProvider) {
        this.scopesProvider = scopesProvider;
        this.userTokenManagerProvider = userTokenManagerProvider;
        this.webClientProvider = webClientProvider;
    }

    public PrepareWebsiteLauncherQuery get() {
        return PrepareWebsiteLauncherQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (UserTokenManager)this.userTokenManagerProvider.get(), (WebClient)this.webClientProvider.get());
    }

    public static PrepareWebsiteLauncherQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<UserTokenManager> userTokenManagerProvider, Provider<WebClient> webClientProvider) {
        return new PrepareWebsiteLauncherQuery_Factory(scopesProvider, userTokenManagerProvider, webClientProvider);
    }

    public static PrepareWebsiteLauncherQuery newInstance(CloudBridgeScopes scopes, UserTokenManager userTokenManager, WebClient webClient) {
        return new PrepareWebsiteLauncherQuery(scopes, userTokenManager, webClient);
    }
}

