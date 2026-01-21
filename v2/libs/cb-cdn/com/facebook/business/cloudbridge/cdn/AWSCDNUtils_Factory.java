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
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.AWSCDNUtils;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.cloudfront.CloudFrontClient;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AWSCDNUtils_Factory
implements Factory<AWSCDNUtils> {
    private final Provider<CloudFrontClient> cloudFrontClientProvider;

    public AWSCDNUtils_Factory(Provider<CloudFrontClient> cloudFrontClientProvider) {
        this.cloudFrontClientProvider = cloudFrontClientProvider;
    }

    public AWSCDNUtils get() {
        return AWSCDNUtils_Factory.newInstance((CloudFrontClient)this.cloudFrontClientProvider.get());
    }

    public static AWSCDNUtils_Factory create(Provider<CloudFrontClient> cloudFrontClientProvider) {
        return new AWSCDNUtils_Factory(cloudFrontClientProvider);
    }

    public static AWSCDNUtils newInstance(CloudFrontClient cloudFrontClient) {
        return new AWSCDNUtils(cloudFrontClient);
    }
}

