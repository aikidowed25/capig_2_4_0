/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClient
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.helper;

import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.helper.CloudWatchLogsHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClient;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class CloudWatchLogsHelper_Factory
implements Factory<CloudWatchLogsHelper> {
    private final Provider<CloudWatchLogsClient> cloudWatchLogsClientProvider;

    public CloudWatchLogsHelper_Factory(Provider<CloudWatchLogsClient> cloudWatchLogsClientProvider) {
        this.cloudWatchLogsClientProvider = cloudWatchLogsClientProvider;
    }

    public CloudWatchLogsHelper get() {
        return CloudWatchLogsHelper_Factory.newInstance((CloudWatchLogsClient)this.cloudWatchLogsClientProvider.get());
    }

    public static CloudWatchLogsHelper_Factory create(Provider<CloudWatchLogsClient> cloudWatchLogsClientProvider) {
        return new CloudWatchLogsHelper_Factory(cloudWatchLogsClientProvider);
    }

    public static CloudWatchLogsHelper newInstance(CloudWatchLogsClient cloudWatchLogsClient) {
        return new CloudWatchLogsHelper(cloudWatchLogsClient);
    }
}

