/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl;

import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdatePlanConfigProvider;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateUrlProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UpdatePlanConfigProvider_Factory
implements Factory<UpdatePlanConfigProvider> {
    private final Provider<UpdateUrlProvider> updateUrlProvider;
    private final Provider<WebClient> webClientProvider;

    public UpdatePlanConfigProvider_Factory(Provider<UpdateUrlProvider> updateUrlProvider, Provider<WebClient> webClientProvider) {
        this.updateUrlProvider = updateUrlProvider;
        this.webClientProvider = webClientProvider;
    }

    public UpdatePlanConfigProvider get() {
        return UpdatePlanConfigProvider_Factory.newInstance((UpdateUrlProvider)this.updateUrlProvider.get(), (WebClient)this.webClientProvider.get());
    }

    public static UpdatePlanConfigProvider_Factory create(Provider<UpdateUrlProvider> updateUrlProvider, Provider<WebClient> webClientProvider) {
        return new UpdatePlanConfigProvider_Factory(updateUrlProvider, webClientProvider);
    }

    public static UpdatePlanConfigProvider newInstance(UpdateUrlProvider updateUrlProvider, WebClient webClient) {
        return new UpdatePlanConfigProvider(updateUrlProvider, webClient);
    }
}

