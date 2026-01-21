/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.apprunner.AppRunnerAsyncClient
 *  software.amazon.awssdk.services.lambda.LambdaAsyncClient
 */
package com.facebook.business.cloudbridge.autoscale.impl.lcs;

import com.facebook.business.cloudbridge.autoscale.impl.lcs.AppRunnerClusterAutoscaleService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.apprunner.AppRunnerAsyncClient;
import software.amazon.awssdk.services.lambda.LambdaAsyncClient;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AppRunnerClusterAutoscaleService_Factory
implements Factory<AppRunnerClusterAutoscaleService> {
    private final Provider<AppRunnerAsyncClient> appRunnerAsyncClientProvider;
    private final Provider<LambdaAsyncClient> lambdaAsyncClientProvider;
    private final Provider<ClusterDataService> clusterDataServiceProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public AppRunnerClusterAutoscaleService_Factory(Provider<AppRunnerAsyncClient> appRunnerAsyncClientProvider, Provider<LambdaAsyncClient> lambdaAsyncClientProvider, Provider<ClusterDataService> clusterDataServiceProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.appRunnerAsyncClientProvider = appRunnerAsyncClientProvider;
        this.lambdaAsyncClientProvider = lambdaAsyncClientProvider;
        this.clusterDataServiceProvider = clusterDataServiceProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.scopesProvider = scopesProvider;
    }

    public AppRunnerClusterAutoscaleService get() {
        return AppRunnerClusterAutoscaleService_Factory.newInstance((AppRunnerAsyncClient)this.appRunnerAsyncClientProvider.get(), (LambdaAsyncClient)this.lambdaAsyncClientProvider.get(), (ClusterDataService)this.clusterDataServiceProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static AppRunnerClusterAutoscaleService_Factory create(Provider<AppRunnerAsyncClient> appRunnerAsyncClientProvider, Provider<LambdaAsyncClient> lambdaAsyncClientProvider, Provider<ClusterDataService> clusterDataServiceProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new AppRunnerClusterAutoscaleService_Factory(appRunnerAsyncClientProvider, lambdaAsyncClientProvider, clusterDataServiceProvider, telemetryLoggerProvider, scopesProvider);
    }

    public static AppRunnerClusterAutoscaleService newInstance(AppRunnerAsyncClient appRunnerAsyncClient, LambdaAsyncClient lambdaAsyncClient, ClusterDataService clusterDataService, InfraTelemetryPublisher telemetryLogger, CloudBridgeScopes scopes) {
        return new AppRunnerClusterAutoscaleService(appRunnerAsyncClient, lambdaAsyncClient, clusterDataService, telemetryLogger, scopes);
    }
}

