/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.cloudfront.CloudFrontClient
 */
package com.facebook.business.cloudbridge.aws;

import com.facebook.business.cloudbridge.aws.CloudfrontManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.cloudfront.CloudFrontClient;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudfrontManager_Factory
implements Factory<CloudfrontManager> {
    private final Provider<CloudFrontClient> cloudFrontClientProvider;

    public CloudfrontManager_Factory(Provider<CloudFrontClient> cloudFrontClientProvider) {
        this.cloudFrontClientProvider = cloudFrontClientProvider;
    }

    public CloudfrontManager get() {
        return CloudfrontManager_Factory.newInstance((CloudFrontClient)this.cloudFrontClientProvider.get());
    }

    public static CloudfrontManager_Factory create(Provider<CloudFrontClient> cloudFrontClientProvider) {
        return new CloudfrontManager_Factory(cloudFrontClientProvider);
    }

    public static CloudfrontManager newInstance(CloudFrontClient cloudFrontClient) {
        return new CloudfrontManager(cloudFrontClient);
    }
}

