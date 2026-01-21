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
package com.facebook.business.cloudbridge.versioning;

import com.facebook.business.cloudbridge.versioning.VersionToChangeMap;
import com.facebook.business.cloudbridge.versioning.providers.SDKApiVersionProviders;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class VersionToChangeMap_Factory
implements Factory<VersionToChangeMap> {
    private final Provider<SDKApiVersionProviders> sdkApiVersionProvider;

    public VersionToChangeMap_Factory(Provider<SDKApiVersionProviders> sdkApiVersionProvider) {
        this.sdkApiVersionProvider = sdkApiVersionProvider;
    }

    public VersionToChangeMap get() {
        return VersionToChangeMap_Factory.newInstance((SDKApiVersionProviders)this.sdkApiVersionProvider.get());
    }

    public static VersionToChangeMap_Factory create(Provider<SDKApiVersionProviders> sdkApiVersionProvider) {
        return new VersionToChangeMap_Factory(sdkApiVersionProvider);
    }

    public static VersionToChangeMap newInstance(SDKApiVersionProviders sdkApiVersionProvider) {
        return new VersionToChangeMap(sdkApiVersionProvider);
    }
}

