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
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.UrlValidator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UrlValidator_Factory
implements Factory<UrlValidator> {
    private final Provider<WebClient> webClientProvider;

    public UrlValidator_Factory(Provider<WebClient> webClientProvider) {
        this.webClientProvider = webClientProvider;
    }

    public UrlValidator get() {
        return UrlValidator_Factory.newInstance((WebClient)this.webClientProvider.get());
    }

    public static UrlValidator_Factory create(Provider<WebClient> webClientProvider) {
        return new UrlValidator_Factory(webClientProvider);
    }

    public static UrlValidator newInstance(WebClient webClient) {
        return new UrlValidator(webClient);
    }
}

