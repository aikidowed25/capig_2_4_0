/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.logging;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.logging.CloudbridgeLogLevelVerticle;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeLogLevelVerticle_Factory
implements Factory<CloudbridgeLogLevelVerticle> {
    private final Provider<CloudbridgeFlags> cloudbridgeFlagsProvider;

    public CloudbridgeLogLevelVerticle_Factory(Provider<CloudbridgeFlags> cloudbridgeFlagsProvider) {
        this.cloudbridgeFlagsProvider = cloudbridgeFlagsProvider;
    }

    public CloudbridgeLogLevelVerticle get() {
        return CloudbridgeLogLevelVerticle_Factory.newInstance((CloudbridgeFlags)this.cloudbridgeFlagsProvider.get());
    }

    public static CloudbridgeLogLevelVerticle_Factory create(Provider<CloudbridgeFlags> cloudbridgeFlagsProvider) {
        return new CloudbridgeLogLevelVerticle_Factory(cloudbridgeFlagsProvider);
    }

    public static CloudbridgeLogLevelVerticle newInstance(CloudbridgeFlags cloudbridgeFlags) {
        return new CloudbridgeLogLevelVerticle(cloudbridgeFlags);
    }
}

