/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClient
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl;

import com.facebook.business.cloudbridge.cb.telemetry.impl.TelemetryModule;
import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.helper.CloudWatchLogsHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClient;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class TelemetryModule_ProvideCloudwatchLogsHelperFactory
implements Factory<CloudWatchLogsHelper> {
    private final TelemetryModule module;
    private final Provider<CloudWatchLogsClient> cloudWatchLogsClientProvider;

    public TelemetryModule_ProvideCloudwatchLogsHelperFactory(TelemetryModule module, Provider<CloudWatchLogsClient> cloudWatchLogsClientProvider) {
        this.module = module;
        this.cloudWatchLogsClientProvider = cloudWatchLogsClientProvider;
    }

    public CloudWatchLogsHelper get() {
        return TelemetryModule_ProvideCloudwatchLogsHelperFactory.provideCloudwatchLogsHelper(this.module, (CloudWatchLogsClient)this.cloudWatchLogsClientProvider.get());
    }

    public static TelemetryModule_ProvideCloudwatchLogsHelperFactory create(TelemetryModule module, Provider<CloudWatchLogsClient> cloudWatchLogsClientProvider) {
        return new TelemetryModule_ProvideCloudwatchLogsHelperFactory(module, cloudWatchLogsClientProvider);
    }

    public static CloudWatchLogsHelper provideCloudwatchLogsHelper(TelemetryModule instance, CloudWatchLogsClient cloudWatchLogsClient) {
        return (CloudWatchLogsHelper)Preconditions.checkNotNullFromProvides((Object)instance.provideCloudwatchLogsHelper(cloudWatchLogsClient));
    }
}

