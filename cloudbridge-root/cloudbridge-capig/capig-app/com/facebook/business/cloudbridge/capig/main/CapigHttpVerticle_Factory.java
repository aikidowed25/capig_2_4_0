/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes.CapigBlockedEventTypesHandler
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.OpenApiRouteBuilder
 *  com.facebook.business.cloudbridge.dataplane.routes.DataPlaneRoutesBuilder
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes.CapigBlockedEventTypesHandler;
import com.facebook.business.cloudbridge.capig.main.AppSdkDataPlaneRoutes;
import com.facebook.business.cloudbridge.capig.main.CapigHttpVerticle;
import com.facebook.business.cloudbridge.capig.main.DataplaneInternalMonitoringRoutes;
import com.facebook.business.cloudbridge.capig.main.DataplaneMonitoringRoutes;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.OpenApiRouteBuilder;
import com.facebook.business.cloudbridge.dataplane.routes.DataPlaneRoutesBuilder;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class CapigHttpVerticle_Factory
implements Factory<CapigHttpVerticle> {
    private final Provider<String> hostProvider;
    private final Provider<Integer> portProvider;
    private final Provider<DataplaneMonitoringRoutes> dataplaneMonitoringRoutesProvider;
    private final Provider<CapigBlockedEventTypesHandler> capigBlockedEventTypesHandlerProvider;
    private final Provider<DataplaneInternalMonitoringRoutes> dataplaneInternalMonitoringRoutesProvider;
    private final Provider<AppSdkDataPlaneRoutes> appSdkDataPlaneRoutesProvider;
    private final Provider<DataPlaneRoutesBuilder> dataPlaneRoutesBuilderProvider;
    private final Provider<CloudBridgeScopes> cloudBridgeScopesProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<OpenApiRouteBuilder> openApiRouteBuilderProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public CapigHttpVerticle_Factory(Provider<String> hostProvider, Provider<Integer> portProvider, Provider<DataplaneMonitoringRoutes> dataplaneMonitoringRoutesProvider, Provider<CapigBlockedEventTypesHandler> capigBlockedEventTypesHandlerProvider, Provider<DataplaneInternalMonitoringRoutes> dataplaneInternalMonitoringRoutesProvider, Provider<AppSdkDataPlaneRoutes> appSdkDataPlaneRoutesProvider, Provider<DataPlaneRoutesBuilder> dataPlaneRoutesBuilderProvider, Provider<CloudBridgeScopes> cloudBridgeScopesProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<OpenApiRouteBuilder> openApiRouteBuilderProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.hostProvider = hostProvider;
        this.portProvider = portProvider;
        this.dataplaneMonitoringRoutesProvider = dataplaneMonitoringRoutesProvider;
        this.capigBlockedEventTypesHandlerProvider = capigBlockedEventTypesHandlerProvider;
        this.dataplaneInternalMonitoringRoutesProvider = dataplaneInternalMonitoringRoutesProvider;
        this.appSdkDataPlaneRoutesProvider = appSdkDataPlaneRoutesProvider;
        this.dataPlaneRoutesBuilderProvider = dataPlaneRoutesBuilderProvider;
        this.cloudBridgeScopesProvider = cloudBridgeScopesProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.metricsProvider = metricsProvider;
        this.openApiRouteBuilderProvider = openApiRouteBuilderProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CapigHttpVerticle get() {
        return CapigHttpVerticle_Factory.newInstance((String)this.hostProvider.get(), (Integer)this.portProvider.get(), (DataplaneMonitoringRoutes)this.dataplaneMonitoringRoutesProvider.get(), (CapigBlockedEventTypesHandler)this.capigBlockedEventTypesHandlerProvider.get(), (DataplaneInternalMonitoringRoutes)this.dataplaneInternalMonitoringRoutesProvider.get(), (AppSdkDataPlaneRoutes)this.appSdkDataPlaneRoutesProvider.get(), (DataPlaneRoutesBuilder)this.dataPlaneRoutesBuilderProvider.get(), (CloudBridgeScopes)this.cloudBridgeScopesProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (OpenApiRouteBuilder)this.openApiRouteBuilderProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static CapigHttpVerticle_Factory create(Provider<String> hostProvider, Provider<Integer> portProvider, Provider<DataplaneMonitoringRoutes> dataplaneMonitoringRoutesProvider, Provider<CapigBlockedEventTypesHandler> capigBlockedEventTypesHandlerProvider, Provider<DataplaneInternalMonitoringRoutes> dataplaneInternalMonitoringRoutesProvider, Provider<AppSdkDataPlaneRoutes> appSdkDataPlaneRoutesProvider, Provider<DataPlaneRoutesBuilder> dataPlaneRoutesBuilderProvider, Provider<CloudBridgeScopes> cloudBridgeScopesProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<OpenApiRouteBuilder> openApiRouteBuilderProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new CapigHttpVerticle_Factory(hostProvider, portProvider, dataplaneMonitoringRoutesProvider, capigBlockedEventTypesHandlerProvider, dataplaneInternalMonitoringRoutesProvider, appSdkDataPlaneRoutesProvider, dataPlaneRoutesBuilderProvider, cloudBridgeScopesProvider, domainHelperProvider, metricsProvider, openApiRouteBuilderProvider, clusterMetadataProvider);
    }

    public static CapigHttpVerticle newInstance(String host, int port, DataplaneMonitoringRoutes dataplaneMonitoringRoutes, CapigBlockedEventTypesHandler capigBlockedEventTypesHandler, DataplaneInternalMonitoringRoutes dataplaneInternalMonitoringRoutes, AppSdkDataPlaneRoutes appSdkDataPlaneRoutes, DataPlaneRoutesBuilder dataPlaneRoutesBuilder, CloudBridgeScopes cloudBridgeScopes, DomainHelper domainHelper, CloudbridgeMetrics metrics, OpenApiRouteBuilder openApiRouteBuilder, ClusterMetadata clusterMetadata) {
        return new CapigHttpVerticle(host, port, dataplaneMonitoringRoutes, capigBlockedEventTypesHandler, dataplaneInternalMonitoringRoutes, appSdkDataPlaneRoutes, dataPlaneRoutesBuilder, cloudBridgeScopes, domainHelper, metrics, openApiRouteBuilder, clusterMetadata);
    }
}

