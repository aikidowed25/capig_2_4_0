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
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AutomaticUpdatesConfig
 *  com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher
 *  io.vertx.core.Handler
 *  io.vertx.core.Vertx
 *  io.vertx.ext.web.Router
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.PropertyReference0Impl
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KProperty0
 *  kotlinx.coroutines.flow.StateFlow
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.CheckSgwPlatformHandler;
import com.facebook.business.cloudbridge.dataplane.gatewaypixel.AHPixelFeatureFlagUtil;
import com.facebook.business.cloudbridge.dataplane.gatewaypixel.BrowserSdkConfig;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkConfigHandler;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkErrorLogHandler;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkHandler;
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
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserSdkIWLHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AutomaticUpdatesConfig;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher;
import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.client.WebClient;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty0;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00aa\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u00bf\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020)\u0012\u0006\u0010*\u001a\u00020+\u0012\u0006\u0010,\u001a\u00020-\u0012\u0006\u0010.\u001a\u00020/\u00a2\u0006\u0002\u00100J \u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u000206H\u0086@\u00a2\u0006\u0002\u00107R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00068"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkRoutes;", "", "vertx", "Lio/vertx/core/Vertx;", "router", "Lio/vertx/ext/web/Router;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "flagsUtil", "Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/AHPixelFeatureFlagUtil;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "estRuleGroupHandler", "Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupHandler;", "estRuleGroupCreationHandler", "Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupCreationHandler;", "estRuleGroupUpdateHandler", "Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupUpdateHandler;", "estRuleGroupDeletionHandler", "Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupDeletionHandler;", "iwlParamsHandler", "Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserIWLParametersHandler;", "iwlParamsCreationHandler", "Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserIWLParametersCreationHandler;", "iwlParamsUpdateHandler", "Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserIWLParametersUpdateHandler;", "iwlParamsDeletionHandler", "Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserIWLParametersDeletionHandler;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/pixel/PixelSdkProflingTelemetryPublisher;", "ahPixelService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "browserSdkUtil", "Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkUtil;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "checkSgwPlatformHandler", "Lcom/facebook/business/cloudbridge/dataplane/CheckSgwPlatformHandler;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "browserESTEndpointHandler", "Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTEndpointHandler;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "(Lio/vertx/core/Vertx;Lio/vertx/ext/web/Router;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/capig/extension/service/meters/Meters;Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/AHPixelFeatureFlagUtil;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupHandler;Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupCreationHandler;Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupUpdateHandler;Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupDeletionHandler;Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserIWLParametersHandler;Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserIWLParametersCreationHandler;Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserIWLParametersUpdateHandler;Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserIWLParametersDeletionHandler;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/telemetry/pixel/PixelSdkProflingTelemetryPublisher;Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkUtil;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/dataplane/CheckSgwPlatformHandler;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTEndpointHandler;Lio/vertx/ext/web/client/WebClient;)V", "addBrowserSDKOpenApiRoutes", "", "routerBuilder", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "browserSdkConfig", "Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/BrowserSdkConfig;", "(Lio/vertx/ext/web/openapi/router/RouterBuilder;Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/BrowserSdkConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class BrowserSdkRoutes {
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final Router router;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final Meters meters;
    @NotNull
    private final AHPixelFeatureFlagUtil flagsUtil;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final BrowserESTRuleGroupHandler estRuleGroupHandler;
    @NotNull
    private final BrowserESTRuleGroupCreationHandler estRuleGroupCreationHandler;
    @NotNull
    private final BrowserESTRuleGroupUpdateHandler estRuleGroupUpdateHandler;
    @NotNull
    private final BrowserESTRuleGroupDeletionHandler estRuleGroupDeletionHandler;
    @NotNull
    private final BrowserIWLParametersHandler iwlParamsHandler;
    @NotNull
    private final BrowserIWLParametersCreationHandler iwlParamsCreationHandler;
    @NotNull
    private final BrowserIWLParametersUpdateHandler iwlParamsUpdateHandler;
    @NotNull
    private final BrowserIWLParametersDeletionHandler iwlParamsDeletionHandler;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final PixelSdkProflingTelemetryPublisher telemetryPublisher;
    @NotNull
    private final AhPixelService ahPixelService;
    @NotNull
    private final BrowserSdkUtil browserSdkUtil;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final CheckSgwPlatformHandler checkSgwPlatformHandler;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final BrowserESTEndpointHandler browserESTEndpointHandler;
    @NotNull
    private final WebClient webClient;

    @Inject
    public BrowserSdkRoutes(@NotNull Vertx vertx, @NotNull Router router, @NotNull ConfigAccessor configAccessor, @NotNull Meters meters, @NotNull AHPixelFeatureFlagUtil flagsUtil, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull BrowserESTRuleGroupHandler estRuleGroupHandler, @NotNull BrowserESTRuleGroupCreationHandler estRuleGroupCreationHandler, @NotNull BrowserESTRuleGroupUpdateHandler estRuleGroupUpdateHandler, @NotNull BrowserESTRuleGroupDeletionHandler estRuleGroupDeletionHandler, @NotNull BrowserIWLParametersHandler iwlParamsHandler, @NotNull BrowserIWLParametersCreationHandler iwlParamsCreationHandler, @NotNull BrowserIWLParametersUpdateHandler iwlParamsUpdateHandler, @NotNull BrowserIWLParametersDeletionHandler iwlParamsDeletionHandler, @NotNull ClusterMetadata clusterMetadata, @NotNull PixelSdkProflingTelemetryPublisher telemetryPublisher, @NotNull AhPixelService ahPixelService, @NotNull BrowserSdkUtil browserSdkUtil, @NotNull ConfigDao configDao, @NotNull CheckSgwPlatformHandler checkSgwPlatformHandler, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull BrowserESTEndpointHandler browserESTEndpointHandler, @NotNull WebClient webClient) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter((Object)flagsUtil, (String)"flagsUtil");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)((Object)estRuleGroupHandler), (String)"estRuleGroupHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)estRuleGroupCreationHandler), (String)"estRuleGroupCreationHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)estRuleGroupUpdateHandler), (String)"estRuleGroupUpdateHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)estRuleGroupDeletionHandler), (String)"estRuleGroupDeletionHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)iwlParamsHandler), (String)"iwlParamsHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)iwlParamsCreationHandler), (String)"iwlParamsCreationHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)iwlParamsUpdateHandler), (String)"iwlParamsUpdateHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)iwlParamsDeletionHandler), (String)"iwlParamsDeletionHandler");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)ahPixelService, (String)"ahPixelService");
        Intrinsics.checkNotNullParameter((Object)browserSdkUtil, (String)"browserSdkUtil");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)((Object)checkSgwPlatformHandler), (String)"checkSgwPlatformHandler");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)((Object)browserESTEndpointHandler), (String)"browserESTEndpointHandler");
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        this.vertx = vertx;
        this.router = router;
        this.configAccessor = configAccessor;
        this.meters = meters;
        this.flagsUtil = flagsUtil;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.estRuleGroupHandler = estRuleGroupHandler;
        this.estRuleGroupCreationHandler = estRuleGroupCreationHandler;
        this.estRuleGroupUpdateHandler = estRuleGroupUpdateHandler;
        this.estRuleGroupDeletionHandler = estRuleGroupDeletionHandler;
        this.iwlParamsHandler = iwlParamsHandler;
        this.iwlParamsCreationHandler = iwlParamsCreationHandler;
        this.iwlParamsUpdateHandler = iwlParamsUpdateHandler;
        this.iwlParamsDeletionHandler = iwlParamsDeletionHandler;
        this.clusterMetadata = clusterMetadata;
        this.telemetryPublisher = telemetryPublisher;
        this.ahPixelService = ahPixelService;
        this.browserSdkUtil = browserSdkUtil;
        this.configDao = configDao;
        this.checkSgwPlatformHandler = checkSgwPlatformHandler;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.browserESTEndpointHandler = browserESTEndpointHandler;
        this.webClient = webClient;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object addBrowserSDKOpenApiRoutes(@NotNull RouterBuilder var1_1, @NotNull BrowserSdkConfig var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof addBrowserSDKOpenApiRoutes.1)) ** GOTO lbl-1000
        var10_4 = $completion;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ BrowserSdkRoutes this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.addBrowserSDKOpenApiRoutes(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = routerBuilder;
                $continuation.L$2 = browserSdkConfig;
                $continuation.label = 1;
                v0 = this.configAccessor.watchConfigState(Reflection.getOrCreateKotlinClass(AutomaticUpdatesConfig.class), (Continuation)$continuation);
                if (v0 == var12_6) {
                    return var12_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                browserSdkConfig = (BrowserSdkConfig)$continuation.L$2;
                routerBuilder = (RouterBuilder)$continuation.L$1;
                this = (BrowserSdkRoutes)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                var11_7 = v0;
                autoUpdateConfig = (KProperty0)new PropertyReference0Impl(var11_7){

                    public Object get() {
                        return ((StateFlow)this.receiver).getValue();
                    }
                };
                browserSdkHandler = new BrowserSdkHandler(this.vertx, this.webClient, this.meters, browserSdkConfig, this.flagsUtil, (Function0<AutomaticUpdatesConfig>)((Function0)autoUpdateConfig), this.clusterMetadata, this.browserSdkUtil, this.configDao, this.ahpConfigFeatures);
                browserSdkConfigHandler = new BrowserSdkConfigHandler(this.ahPixelService, this.dataSourceIdHelper, this.flagsUtil, this.browserSdkUtil);
                browserSdkErrorLogHandler = new BrowserSdkErrorLogHandler(this.telemetryPublisher);
                browserSdkIWLHandler = new BrowserSdkIWLHandler(this.webClient, this.meters, browserSdkConfig, this.dataSourceIdHelper);
                routerBuilder.getRoute("getBrowserSdkCapig").addHandler((Handler)browserSdkHandler);
                routerBuilder.getRoute("getBrowserSdkEvents").addHandler((Handler)browserSdkHandler);
                routerBuilder.getRoute("getBrowserSdkCapigWithPixelId").addHandler((Handler)browserSdkHandler);
                routerBuilder.getRoute("getBrowserSdkEventsWithPixelId").addHandler((Handler)browserSdkHandler);
                routerBuilder.getRoute("getBrowserSdkCapigConfig").addHandler((Handler)browserSdkConfigHandler);
                routerBuilder.getRoute("getBrowserSdkEventsConfig").addHandler((Handler)browserSdkConfigHandler);
                routerBuilder.getRoute("getBrowserSdkError").addHandler((Handler)browserSdkErrorLogHandler);
                routerBuilder.getRoute("getBrowserSdkIwl").addHandler((Handler)this.browserESTEndpointHandler).addHandler((Handler)browserSdkIWLHandler);
                routerBuilder.getRoute("optionsBrowserSdkIwl").addHandler((Handler)this.browserESTEndpointHandler);
                routerBuilder.getRoute("getBrowserSdkEventRules").addHandler((Handler)this.browserESTEndpointHandler).addHandler((Handler)this.estRuleGroupHandler);
                routerBuilder.getRoute("postBrowserSdkEventRules").addHandler((Handler)this.checkSgwPlatformHandler).addHandler((Handler)this.browserESTEndpointHandler).addHandler((Handler)this.estRuleGroupCreationHandler);
                routerBuilder.getRoute("optionsBrowserSdkEventRules").addHandler((Handler)this.browserESTEndpointHandler);
                routerBuilder.getRoute("getBrowserSdkEventRuleById").addHandler((Handler)this.browserESTEndpointHandler).addHandler((Handler)this.estRuleGroupHandler);
                routerBuilder.getRoute("postBrowserSdkEventRuleById").addHandler((Handler)this.checkSgwPlatformHandler).addHandler((Handler)this.browserESTEndpointHandler).addHandler((Handler)this.estRuleGroupUpdateHandler);
                routerBuilder.getRoute("deleteBrowserSdkEventRuleById").addHandler((Handler)this.checkSgwPlatformHandler).addHandler((Handler)this.browserESTEndpointHandler).addHandler((Handler)this.estRuleGroupDeletionHandler);
                routerBuilder.getRoute("optionsBrowserSdkEventRuleById").addHandler((Handler)this.browserESTEndpointHandler);
                routerBuilder.getRoute("getBrowserSdkIwlParams").addHandler((Handler)this.browserESTEndpointHandler).addHandler((Handler)this.iwlParamsHandler);
                routerBuilder.getRoute("postBrowserSdkIwlParams").addHandler((Handler)this.checkSgwPlatformHandler).addHandler((Handler)this.browserESTEndpointHandler).addHandler((Handler)this.iwlParamsCreationHandler);
                routerBuilder.getRoute("optionsBrowserSdkIwlParams").addHandler((Handler)this.browserESTEndpointHandler);
                routerBuilder.getRoute("postBrowserSdkIwlParamById").addHandler((Handler)this.checkSgwPlatformHandler).addHandler((Handler)this.browserESTEndpointHandler).addHandler((Handler)this.iwlParamsUpdateHandler);
                routerBuilder.getRoute("deleteBrowserSdkIwlParamById").addHandler((Handler)this.checkSgwPlatformHandler).addHandler((Handler)this.browserESTEndpointHandler).addHandler((Handler)this.iwlParamsDeletionHandler);
                routerBuilder.getRoute("optionsBrowserSdkIwlParamById").addHandler((Handler)this.browserESTEndpointHandler);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object addBrowserSDKOpenApiRoutes$default(BrowserSdkRoutes browserSdkRoutes, RouterBuilder routerBuilder, BrowserSdkConfig browserSdkConfig, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            browserSdkConfig = new BrowserSdkConfig(null, null, null, null, false, null, null, 0L, 0L, 0L, 1023, null);
        }
        return browserSdkRoutes.addBrowserSDKOpenApiRoutes(routerBuilder, browserSdkConfig, (Continuation<? super Unit>)continuation);
    }
}

