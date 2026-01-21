/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.versioning.providers;

import com.facebook.business.cloudbridge.versioning.providers.SDKApiVersionProviders;
import com.facebook.business.cloudbridge.versioning.versions.ApiVersionChangesV1;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SDKApiVersionProviders_Factory
implements Factory<SDKApiVersionProviders> {
    private final Provider<ApiVersionChangesV1> apiVersionChangesProvider;

    public SDKApiVersionProviders_Factory(Provider<ApiVersionChangesV1> apiVersionChangesProvider) {
        this.apiVersionChangesProvider = apiVersionChangesProvider;
    }

    public SDKApiVersionProviders get() {
        return SDKApiVersionProviders_Factory.newInstance((ApiVersionChangesV1)this.apiVersionChangesProvider.get());
    }

    public static SDKApiVersionProviders_Factory create(Provider<ApiVersionChangesV1> apiVersionChangesProvider) {
        return new SDKApiVersionProviders_Factory(apiVersionChangesProvider);
    }

    public static SDKApiVersionProviders newInstance(ApiVersionChangesV1 apiVersionChanges) {
        return new SDKApiVersionProviders(apiVersionChanges);
    }
}

