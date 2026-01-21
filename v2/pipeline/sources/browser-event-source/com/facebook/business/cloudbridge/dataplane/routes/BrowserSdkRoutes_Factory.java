/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  io.vertx.ext.web.Router
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.CheckSgwPlatformHandler;
import com.facebook.business.cloudbridge.dataplane.gatewaypixel.AHPixelFeatureFlagUtil;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkRoutes;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkUtil;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTEndpointHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupCreationHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupDeletionHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupUpdateHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersCreationHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersDeletionHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersUpdateHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BrowserSdkRoutes_Factory
implements Factory<BrowserSdkRoutes> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<Router> routerProvider;
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<Meters> metersProvider;
    private final Provider<AHPixelFeatureFlagUtil> flagsUtilProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<BrowserESTRuleGroupHandler> estRuleGroupHandlerProvider;
    private final Provider<BrowserESTRuleGroupCreationHandler> estRuleGroupCreationHandlerProvider;
    private final Provider<BrowserESTRuleGroupUpdateHandler> estRuleGroupUpdateHandlerProvider;
    private final Provider<BrowserESTRuleGroupDeletionHandler> estRuleGroupDeletionHandlerProvider;
    private final Provider<BrowserIWLParametersHandler> iwlParamsHandlerProvider;
    private final Provider<BrowserIWLParametersCreationHandler> iwlParamsCreationHandlerProvider;
    private final Provider<BrowserIWLParametersUpdateHandler> iwlParamsUpdateHandlerProvider;
    private final Provider<BrowserIWLParametersDeletionHandler> iwlParamsDeletionHandlerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<PixelSdkProflingTelemetryPublisher> telemetryPublisherProvider;
    private final Provider<AhPixelService> ahPixelServiceProvider;
    private final Provider<BrowserSdkUtil> browserSdkUtilProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<CheckSgwPlatformHandler> checkSgwPlatformHandlerProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<BrowserESTEndpointHandler> browserESTEndpointHandlerProvider;
    private final Provider<WebClient> webClientProvider;

    public BrowserSdkRoutes_Factory(Provider<Vertx> vertxProvider, Provider<Router> routerProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<Meters> metersProvider, Provider<AHPixelFeatureFlagUtil> flagsUtilProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<BrowserESTRuleGroupHandler> estRuleGroupHandlerProvider, Provider<BrowserESTRuleGroupCreationHandler> estRuleGroupCreationHandlerProvider, Provider<BrowserESTRuleGroupUpdateHandler> estRuleGroupUpdateHandlerProvider, Provider<BrowserESTRuleGroupDeletionHandler> estRuleGroupDeletionHandlerProvider, Provider<BrowserIWLParametersHandler> iwlParamsHandlerProvider, Provider<BrowserIWLParametersCreationHandler> iwlParamsCreationHandlerProvider, Provider<BrowserIWLParametersUpdateHandler> iwlParamsUpdateHandlerProvider, Provider<BrowserIWLParametersDeletionHandler> iwlParamsDeletionHandlerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<PixelSdkProflingTelemetryPublisher> telemetryPublisherProvider, Provider<AhPixelService> ahPixelServiceProvider, Provider<BrowserSdkUtil> browserSdkUtilProvider, Provider<ConfigDao> configDaoProvider, Provider<CheckSgwPlatformHandler> checkSgwPlatformHandlerProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<BrowserESTEndpointHandler> browserESTEndpointHandlerProvider, Provider<WebClient> webClientProvider) {
        this.vertxProvider = vertxProvider;
        this.routerProvider = routerProvider;
        this.configAccessorProvider = configAccessorProvider;
        this.metersProvider = metersProvider;
        this.flagsUtilProvider = flagsUtilProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.estRuleGroupHandlerProvider = estRuleGroupHandlerProvider;
        this.estRuleGroupCreationHandlerProvider = estRuleGroupCreationHandlerProvider;
        this.estRuleGroupUpdateHandlerProvider = estRuleGroupUpdateHandlerProvider;
        this.estRuleGroupDeletionHandlerProvider = estRuleGroupDeletionHandlerProvider;
        this.iwlParamsHandlerProvider = iwlParamsHandlerProvider;
        this.iwlParamsCreationHandlerProvider = iwlParamsCreationHandlerProvider;
        this.iwlParamsUpdateHandlerProvider = iwlParamsUpdateHandlerProvider;
        this.iwlParamsDeletionHandlerProvider = iwlParamsDeletionHandlerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.telemetryPublisherProvider = telemetryPublisherProvider;
        this.ahPixelServiceProvider = ahPixelServiceProvider;
        this.browserSdkUtilProvider = browserSdkUtilProvider;
        this.configDaoProvider = configDaoProvider;
        this.checkSgwPlatformHandlerProvider = checkSgwPlatformHandlerProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.browserESTEndpointHandlerProvider = browserESTEndpointHandlerProvider;
        this.webClientProvider = webClientProvider;
    }

    public BrowserSdkRoutes get() {
        return BrowserSdkRoutes_Factory.newInstance((Vertx)this.vertxProvider.get(), (Router)this.routerProvider.get(), (ConfigAccessor)this.configAccessorProvider.get(), (Meters)this.metersProvider.get(), (AHPixelFeatureFlagUtil)this.flagsUtilProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (BrowserESTRuleGroupHandler)((Object)this.estRuleGroupHandlerProvider.get()), (BrowserESTRuleGroupCreationHandler)((Object)this.estRuleGroupCreationHandlerProvider.get()), (BrowserESTRuleGroupUpdateHandler)((Object)this.estRuleGroupUpdateHandlerProvider.get()), (BrowserESTRuleGroupDeletionHandler)((Object)this.estRuleGroupDeletionHandlerProvider.get()), (BrowserIWLParametersHandler)((Object)this.iwlParamsHandlerProvider.get()), (BrowserIWLParametersCreationHandler)((Object)this.iwlParamsCreationHandlerProvider.get()), (BrowserIWLParametersUpdateHandler)((Object)this.iwlParamsUpdateHandlerProvider.get()), (BrowserIWLParametersDeletionHandler)((Object)this.iwlParamsDeletionHandlerProvider.get()), (ClusterMetadata)this.clusterMetadataProvider.get(), (PixelSdkProflingTelemetryPublisher)this.telemetryPublisherProvider.get(), (AhPixelService)this.ahPixelServiceProvider.get(), (BrowserSdkUtil)this.browserSdkUtilProvider.get(), (ConfigDao)this.configDaoProvider.get(), (CheckSgwPlatformHandler)((Object)this.checkSgwPlatformHandlerProvider.get()), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (BrowserESTEndpointHandler)((Object)this.browserESTEndpointHandlerProvider.get()), (WebClient)this.webClientProvider.get());
    }

    public static BrowserSdkRoutes_Factory create(Provider<Vertx> vertxProvider, Provider<Router> routerProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<Meters> metersProvider, Provider<AHPixelFeatureFlagUtil> flagsUtilProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<BrowserESTRuleGroupHandler> estRuleGroupHandlerProvider, Provider<BrowserESTRuleGroupCreationHandler> estRuleGroupCreationHandlerProvider, Provider<BrowserESTRuleGroupUpdateHandler> estRuleGroupUpdateHandlerProvider, Provider<BrowserESTRuleGroupDeletionHandler> estRuleGroupDeletionHandlerProvider, Provider<BrowserIWLParametersHandler> iwlParamsHandlerProvider, Provider<BrowserIWLParametersCreationHandler> iwlParamsCreationHandlerProvider, Provider<BrowserIWLParametersUpdateHandler> iwlParamsUpdateHandlerProvider, Provider<BrowserIWLParametersDeletionHandler> iwlParamsDeletionHandlerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<PixelSdkProflingTelemetryPublisher> telemetryPublisherProvider, Provider<AhPixelService> ahPixelServiceProvider, Provider<BrowserSdkUtil> browserSdkUtilProvider, Provider<ConfigDao> configDaoProvider, Provider<CheckSgwPlatformHandler> checkSgwPlatformHandlerProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<BrowserESTEndpointHandler> browserESTEndpointHandlerProvider, Provider<WebClient> webClientProvider) {
        return new BrowserSdkRoutes_Factory(vertxProvider, routerProvider, configAccessorProvider, metersProvider, flagsUtilProvider, dataSourceIdHelperProvider, estRuleGroupHandlerProvider, estRuleGroupCreationHandlerProvider, estRuleGroupUpdateHandlerProvider, estRuleGroupDeletionHandlerProvider, iwlParamsHandlerProvider, iwlParamsCreationHandlerProvider, iwlParamsUpdateHandlerProvider, iwlParamsDeletionHandlerProvider, clusterMetadataProvider, telemetryPublisherProvider, ahPixelServiceProvider, browserSdkUtilProvider, configDaoProvider, checkSgwPlatformHandlerProvider, ahpConfigFeaturesProvider, browserESTEndpointHandlerProvider, webClientProvider);
    }

    public static BrowserSdkRoutes newInstance(Vertx vertx, Router router, ConfigAccessor configAccessor, Meters meters, AHPixelFeatureFlagUtil flagsUtil, DataSourceIdHelper dataSourceIdHelper, BrowserESTRuleGroupHandler estRuleGroupHandler, BrowserESTRuleGroupCreationHandler estRuleGroupCreationHandler, BrowserESTRuleGroupUpdateHandler estRuleGroupUpdateHandler, BrowserESTRuleGroupDeletionHandler estRuleGroupDeletionHandler, BrowserIWLParametersHandler iwlParamsHandler, BrowserIWLParametersCreationHandler iwlParamsCreationHandler, BrowserIWLParametersUpdateHandler iwlParamsUpdateHandler, BrowserIWLParametersDeletionHandler iwlParamsDeletionHandler, ClusterMetadata clusterMetadata, PixelSdkProflingTelemetryPublisher telemetryPublisher, AhPixelService ahPixelService, BrowserSdkUtil browserSdkUtil, ConfigDao configDao, CheckSgwPlatformHandler checkSgwPlatformHandler, AHPConfigFeatures ahpConfigFeatures, BrowserESTEndpointHandler browserESTEndpointHandler, WebClient webClient) {
        return new BrowserSdkRoutes(vertx, router, configAccessor, meters, flagsUtil, dataSourceIdHelper, estRuleGroupHandler, estRuleGroupCreationHandler, estRuleGroupUpdateHandler, estRuleGroupDeletionHandler, iwlParamsHandler, iwlParamsCreationHandler, iwlParamsUpdateHandler, iwlParamsDeletionHandler, clusterMetadata, telemetryPublisher, ahPixelService, browserSdkUtil, configDao, checkSgwPlatformHandler, ahpConfigFeatures, browserESTEndpointHandler, webClient);
    }
}

