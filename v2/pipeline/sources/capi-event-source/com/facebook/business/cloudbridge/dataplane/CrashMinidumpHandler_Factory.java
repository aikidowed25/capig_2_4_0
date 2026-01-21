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
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.CrashMinidumpHandler;
import com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CrashMinidumpHandler_Factory
implements Factory<CrashMinidumpHandler> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<AhSdkApiVersioningHelper> versioningHelperProvider;

    public CrashMinidumpHandler_Factory(Provider<WebClient> webClientProvider, Provider<AhSdkApiVersioningHelper> versioningHelperProvider) {
        this.webClientProvider = webClientProvider;
        this.versioningHelperProvider = versioningHelperProvider;
    }

    public CrashMinidumpHandler get() {
        return CrashMinidumpHandler_Factory.newInstance((WebClient)this.webClientProvider.get(), (AhSdkApiVersioningHelper)this.versioningHelperProvider.get());
    }

    public static CrashMinidumpHandler_Factory create(Provider<WebClient> webClientProvider, Provider<AhSdkApiVersioningHelper> versioningHelperProvider) {
        return new CrashMinidumpHandler_Factory(webClientProvider, versioningHelperProvider);
    }

    public static CrashMinidumpHandler newInstance(WebClient webClient, AhSdkApiVersioningHelper versioningHelper) {
        return new CrashMinidumpHandler(webClient, versioningHelper);
    }
}

