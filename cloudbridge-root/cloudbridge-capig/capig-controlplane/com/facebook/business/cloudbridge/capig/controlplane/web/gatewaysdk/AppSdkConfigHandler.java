/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper$OptimalAndFallbackDomain
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AHSDKUtils
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.pipeline.source.model.AppSdkDatasetConfig
 *  com.facebook.business.cloudbridge.pipeline.source.model.AppSdkDiagnosticConfig
 *  com.facebook.business.cloudbridge.pipeline.source.model.AppSdkFeatureConfig
 *  com.facebook.business.cloudbridge.pipeline.source.model.AppSdkStorageConfig
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper
 *  com.facebook.business.cloudbridge.versioning.ApiVersions
 *  com.facebook.business.cloudbridge.versioning.SdkCustomHttpStatus
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.MultiMap
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSdkConfigHandler;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AHSDKUtils;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.pipeline.source.model.AppSdkDatasetConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.AppSdkDiagnosticConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.AppSdkFeatureConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.AppSdkStorageConfig;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper;
import com.facebook.business.cloudbridge.versioning.ApiVersions;
import com.facebook.business.cloudbridge.versioning.SdkCustomHttpStatus;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.MultiMap;
import io.vertx.ext.web.RoutingContext;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0001\"BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0017J\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0017J\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0094@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0015H\u0082@\u00a2\u0006\u0002\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/gatewaysdk/AppSdkConfigHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "ahSdkService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "versioningHelper", "Lcom/facebook/business/cloudbridge/versioning/AhSdkApiVersioningHelper;", "tenantDBDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "(Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/versioning/AhSdkApiVersioningHelper;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;)V", "getCrashShieldConfig", "", "", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSDKFeatures", "getTelemetryConfig", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSDKFeatureNotBlocklisted", "flagKey", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AppSdkConfigHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final AhSdkService ahSdkService;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final AhSdkApiVersioningHelper versioningHelper;
    @NotNull
    private final TenantDbDao tenantDBDao;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final List<String> APP_SDK_FEATURES = CollectionsKt.emptyList();
    @NotNull
    public static final String OPTIMAL_DOMAIN_KEY = "optimal_domain";
    @NotNull
    public static final String FALLBACK_DOMAIN_KEY = "fallback_domain";

    @Inject
    public AppSdkConfigHandler(@NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull AhSdkService ahSdkService, @NotNull DomainHelper domainHelper, @NotNull CloudbridgeFlags flags, @NotNull ConfigAccessor configAccessor, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull AhSdkApiVersioningHelper versioningHelper, @NotNull TenantDbDao tenantDBDao) {
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)ahSdkService, (String)"ahSdkService");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)versioningHelper, (String)"versioningHelper");
        Intrinsics.checkNotNullParameter((Object)tenantDBDao, (String)"tenantDBDao");
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.ahSdkService = ahSdkService;
        this.domainHelper = domainHelper;
        this.flags = flags;
        this.configAccessor = configAccessor;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.versioningHelper = versioningHelper;
        this.tenantDBDao = tenantDBDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var22_3 = $completion;
        if ((var22_3.label & -2147483648) != 0) {
            var22_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                /* synthetic */ Object result;
                final /* synthetic */ AppSdkConfigHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.handleCoro(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var26_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                userAgent = ctx.request().getHeader("User-Agent");
                params = ctx.queryParams();
                dataSetId = params.get("id");
                if (dataSetId == null) {
                    ctx.response().setStatusCode(SdkCustomHttpStatus.DATASET_ID_NOT_FOUND.getCode()).end();
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userAgent;
                $continuation.L$3 = params;
                $continuation.L$4 = dataSetId;
                $continuation.label = 1;
                v0 = this.dataSourceIdHelper.getTenantId(dataSetId, (Continuation)$continuation);
                if (v0 == var26_5) {
                    return var26_5;
                }
                ** GOTO lbl37
            }
            case 1: {
                dataSetId = (String)$continuation.L$4;
                params = (MultiMap)$continuation.L$3;
                userAgent = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl37:
                // 2 sources

                if ((tenantId = (String)v0) == null) {
                    Intrinsics.checkNotNull((Object)userAgent);
                    message = this.versioningHelper.buildVersionResponseForAhSdkOrDefault(ctx, userAgent, false);
                    ctx.response().setStatusCode(SdkCustomHttpStatus.TENANT_ID_NOT_FOUND.getCode()).end(message);
                    return Unit.INSTANCE;
                }
                osVersion = params.get("os_version");
                version = ctx.pathParam("version");
                majorVersion = "1.0";
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userAgent;
                $continuation.L$3 = dataSetId;
                $continuation.L$4 = tenantId;
                $continuation.L$5 = osVersion;
                $continuation.L$6 = version;
                $continuation.L$7 = majorVersion;
                $continuation.label = 2;
                v1 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                ** if (v1 != var26_5) goto lbl60
lbl59:
                // 1 sources

                return var26_5;
lbl60:
                // 1 sources

                ** GOTO lbl74
            }
            case 2: {
                majorVersion = (String)$continuation.L$7;
                version = (String)$continuation.L$6;
                osVersion = (String)$continuation.L$5;
                tenantId = (String)$continuation.L$4;
                dataSetId = (String)$continuation.L$3;
                userAgent = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl74:
                // 2 sources

                if (isAHSDK = ((Boolean)v1).booleanValue()) {
                    osVersion = "default";
                    if (version != null) {
                        Intrinsics.checkNotNull((Object)dataSetId);
                        this.versioningHelper.logMismatchVersionForDiagnosticTool(dataSetId, version);
                    }
                } else if (osVersion == null) {
                    Intrinsics.checkNotNull((Object)userAgent);
                    message = this.versioningHelper.buildVersionResponseForAhSdkOrDefault(ctx, userAgent, false);
                    ctx.response().setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code()).end(message);
                    return Unit.INSTANCE;
                }
                Intrinsics.checkNotNull((Object)dataSetId);
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userAgent;
                $continuation.L$3 = dataSetId;
                $continuation.L$4 = tenantId;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.label = 3;
                v2 = AhSdkService.getStorageConfig$default((AhSdkService)this.ahSdkService, (String)tenantId, (String)dataSetId, (String)osVersion, (String)majorVersion, (boolean)false, (Continuation)$continuation, (int)16, null);
                ** if (v2 != var26_5) goto lbl99
lbl98:
                // 1 sources

                return var26_5;
lbl99:
                // 1 sources

                ** GOTO lbl110
            }
            case 3: {
                tenantId = (String)$continuation.L$4;
                dataSetId = (String)$continuation.L$3;
                userAgent = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl110:
                // 2 sources

                if ((appConfig = (AppSdkStorageConfig)v2) == null) {
                    Intrinsics.checkNotNull((Object)userAgent);
                    message = this.versioningHelper.buildVersionResponseForAhSdkOrDefault(ctx, userAgent, false);
                    ctx.response().setStatusCode(SdkCustomHttpStatus.SDK_CONFIG_NOT_FOUND.getCode()).end(message);
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userAgent;
                $continuation.L$3 = dataSetId;
                $continuation.L$4 = tenantId;
                $continuation.L$5 = appConfig;
                $continuation.label = 4;
                v3 = this.getTelemetryConfig((Continuation<? super Map<String, Boolean>>)$continuation);
                ** if (v3 != var26_5) goto lbl126
lbl125:
                // 1 sources

                return var26_5;
lbl126:
                // 1 sources

                ** GOTO lbl138
            }
            case 4: {
                appConfig = (AppSdkStorageConfig)$continuation.L$5;
                tenantId = (String)$continuation.L$4;
                dataSetId = (String)$continuation.L$3;
                userAgent = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl138:
                // 2 sources

                var18_21 = (Map)v3;
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userAgent;
                $continuation.L$3 = dataSetId;
                $continuation.L$4 = tenantId;
                $continuation.L$5 = appConfig;
                $continuation.L$6 = var18_21;
                $continuation.label = 5;
                v4 = this.getCrashShieldConfig((Continuation<? super Map<String, Boolean>>)$continuation);
                ** if (v4 != var26_5) goto lbl150
lbl149:
                // 1 sources

                return var26_5;
lbl150:
                // 1 sources

                ** GOTO lbl163
            }
            case 5: {
                var18_21 = (Map)$continuation.L$6;
                appConfig = (AppSdkStorageConfig)$continuation.L$5;
                tenantId = (String)$continuation.L$4;
                dataSetId = (String)$continuation.L$3;
                userAgent = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl163:
                // 2 sources

                var19_22 = (Map)v4;
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userAgent;
                $continuation.L$3 = dataSetId;
                $continuation.L$4 = tenantId;
                $continuation.L$5 = appConfig;
                $continuation.L$6 = var18_21;
                $continuation.L$7 = var19_22;
                $continuation.label = 6;
                v5 = this.getSDKFeatures((Continuation<? super Map<String, Boolean>>)$continuation);
                ** if (v5 != var26_5) goto lbl176
lbl175:
                // 1 sources

                return var26_5;
lbl176:
                // 1 sources

                ** GOTO lbl190
            }
            case 6: {
                var19_22 = (Map)$continuation.L$7;
                var18_21 = (Map)$continuation.L$6;
                appConfig = (AppSdkStorageConfig)$continuation.L$5;
                tenantId = (String)$continuation.L$4;
                dataSetId = (String)$continuation.L$3;
                userAgent = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl190:
                // 2 sources

                var20_23 = v5;
                var23_24 = (Map)var20_23;
                var24_25 = var19_22;
                var25_26 = var18_21;
                appSdkFeatureConfig = new AppSdkFeatureConfig(var25_26, var24_25, var23_24);
                Intrinsics.checkNotNull((Object)dataSetId);
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userAgent;
                $continuation.L$3 = tenantId;
                $continuation.L$4 = appConfig;
                $continuation.L$5 = appSdkFeatureConfig;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.label = 7;
                v6 = this.ahSdkService.getDiagnosticConfig(tenantId, dataSetId, ApiVersions.Companion.getCurrentVersion().getVersionNumber(), (Continuation)$continuation);
                ** if (v6 != var26_5) goto lbl208
lbl207:
                // 1 sources

                return var26_5;
lbl208:
                // 1 sources

                ** GOTO lbl220
            }
            case 7: {
                appSdkFeatureConfig = (AppSdkFeatureConfig)$continuation.L$5;
                appConfig = (AppSdkStorageConfig)$continuation.L$4;
                tenantId = (String)$continuation.L$3;
                userAgent = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl220:
                // 2 sources

                diagnosticConfig = (AppSdkDiagnosticConfig)v6;
                var17_28 = this.domainHelper;
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userAgent;
                $continuation.L$3 = appConfig;
                $continuation.L$4 = appSdkFeatureConfig;
                $continuation.L$5 = diagnosticConfig;
                $continuation.L$6 = var17_28;
                $continuation.label = 8;
                v7 = this.tenantDBDao.getByIdFast((Serializable)tenantId, (Continuation)$continuation);
                ** if (v7 != var26_5) goto lbl233
lbl232:
                // 1 sources

                return var26_5;
lbl233:
                // 1 sources

                ** GOTO lbl246
            }
            case 8: {
                var17_28 = (DomainHelper)$continuation.L$6;
                diagnosticConfig = (AppSdkDiagnosticConfig)$continuation.L$5;
                appSdkFeatureConfig = (AppSdkFeatureConfig)$continuation.L$4;
                appConfig = (AppSdkStorageConfig)$continuation.L$3;
                userAgent = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl246:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userAgent;
                $continuation.L$3 = appConfig;
                $continuation.L$4 = appSdkFeatureConfig;
                $continuation.L$5 = diagnosticConfig;
                $continuation.L$6 = null;
                $continuation.label = 9;
                v8 = var17_28.getOptimalAndFallbackDomain((Tenant)v7, (Continuation)$continuation);
                ** if (v8 != var26_5) goto lbl257
lbl256:
                // 1 sources

                return var26_5;
lbl257:
                // 1 sources

                ** GOTO lbl269
            }
            case 9: {
                diagnosticConfig = (AppSdkDiagnosticConfig)$continuation.L$5;
                appSdkFeatureConfig = (AppSdkFeatureConfig)$continuation.L$4;
                appConfig = (AppSdkStorageConfig)$continuation.L$3;
                userAgent = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v8 = $result;
lbl269:
                    // 2 sources

                    optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v8;
                    var16_30 = new Pair[]{TuplesKt.to((Object)"optimal_domain", (Object)optimalAndFallbackDomain.getOptimalDomain()), TuplesKt.to((Object)"fallback_domain", (Object)optimalAndFallbackDomain.getFallbackDomain())};
                    domains = MapsKt.mapOf((Pair[])var16_30);
                    ctx.json((Object)new AppSdkDatasetConfig(domains, AHSDKUtils.INSTANCE.associateAAMConfig(appConfig.getAamConfig()), appConfig.getEventPipelines(), appConfig.getConfig(), appSdkFeatureConfig, diagnosticConfig));
                }
                catch (Exception e) {
                    AppSdkConfigHandler.logger.error((Throwable)e, (Function0)handleCoro.2.INSTANCE);
                    Intrinsics.checkNotNull((Object)userAgent);
                    message = this.versioningHelper.buildVersionResponseForAhSdkOrDefault(ctx, userAgent, false);
                    ctx.response().setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code()).end(message);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getTelemetryConfig(Continuation<? super Map<String, Boolean>> $completion) {
        if (!($completion instanceof getTelemetryConfig.1)) ** GOTO lbl-1000
        var9_2 = $completion;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ AppSdkConfigHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppSdkConfigHandler.access$getTelemetryConfig(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v0 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                isPartnerTelemetryEnabled = ((SolutionsHubConfig)v0).getShouldUseActiveTelemetry();
                var3_6 = new Pair[2];
                var3_6[0] = TuplesKt.to((Object)"instance_telemetry_enabled", (Object)Boxing.boxBoolean((boolean)(isPartnerTelemetryEnabled != false)));
                var6_7 = "app_sdk_telemetry_enabled";
                var5_8 = 1;
                var4_9 = var3_6;
                $continuation.L$0 = var3_6;
                $continuation.L$1 = var4_9;
                $continuation.L$2 = var6_7;
                $continuation.I$0 = var5_8;
                $continuation.label = 2;
                v1 = this.isSDKFeatureNotBlocklisted("ahsdk_telemetry_blocklist", (Continuation<? super Boolean>)$continuation);
                if (v1 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl44
            }
            case 2: {
                var5_8 = $continuation.I$0;
                var6_7 = (String)$continuation.L$2;
                var4_9 = (Pair[])$continuation.L$1;
                var3_6 = (Pair[])$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                var7_10 = v1;
                var4_9[var5_8] = TuplesKt.to((Object)var6_7, (Object)var7_10);
                return MapsKt.mapOf((Pair[])var3_6);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getCrashShieldConfig(Continuation<? super Map<String, Boolean>> $completion) {
        if (!($completion instanceof getCrashShieldConfig.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AppSdkConfigHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppSdkConfigHandler.access$getCrashShieldConfig(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_5 = "enabled";
                $continuation.L$0 = var2_5;
                $continuation.label = 1;
                v0 = this.isSDKFeatureNotBlocklisted("ahsdk_crash_shield_blocklist", (Continuation<? super Boolean>)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                var2_5 = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                return MapsKt.mapOf((Pair)TuplesKt.to((Object)var2_5, (Object)v0));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getSDKFeatures(Continuation<? super Map<String, Boolean>> $completion) {
        if (!($completion instanceof getSDKFeatures.1)) ** GOTO lbl-1000
        var8_2 = $completion;
        if ((var8_2.label & -2147483648) != 0) {
            var8_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ AppSdkConfigHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppSdkConfigHandler.access$getSDKFeatures(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_5 = new Pair[8];
                var5_6 = "applink_enabled";
                var4_7 = 0;
                var3_8 = var2_5;
                $continuation.L$0 = this;
                $continuation.L$1 = var2_5;
                $continuation.L$2 = var3_8;
                $continuation.L$3 = var5_6;
                $continuation.I$0 = var4_7;
                $continuation.label = 1;
                v0 = this.isSDKFeatureNotBlocklisted("ahsdk_applink_auto_setup_blocklist", (Continuation<? super Boolean>)$continuation);
                if (v0 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl34
            }
            case 1: {
                var4_7 = $continuation.I$0;
                var5_6 = (String)$continuation.L$3;
                var3_8 = (Pair[])$continuation.L$2;
                var2_5 = (Pair[])$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl34:
                // 2 sources

                var6_9 = v0;
                var3_8[var4_7] = TuplesKt.to((Object)var5_6, (Object)var6_9);
                var5_6 = "auto_advanced_matching_enabled";
                var4_7 = 1;
                var3_8 = var2_5;
                $continuation.L$0 = this;
                $continuation.L$1 = var2_5;
                $continuation.L$2 = var3_8;
                $continuation.L$3 = var5_6;
                $continuation.I$0 = var4_7;
                $continuation.label = 2;
                v1 = this.isSDKFeatureNotBlocklisted("ahsdk_auto_advanced_matching_blocklist", (Continuation<? super Boolean>)$continuation);
                if (v1 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl57
            }
            case 2: {
                var4_7 = $continuation.I$0;
                var5_6 = (String)$continuation.L$3;
                var3_8 = (Pair[])$continuation.L$2;
                var2_5 = (Pair[])$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl57:
                // 2 sources

                var6_9 = v1;
                var3_8[var4_7] = TuplesKt.to((Object)var5_6, (Object)var6_9);
                var5_6 = "event_pipelines_enabled";
                var4_7 = 2;
                var3_8 = var2_5;
                $continuation.L$0 = this;
                $continuation.L$1 = var2_5;
                $continuation.L$2 = var3_8;
                $continuation.L$3 = var5_6;
                $continuation.I$0 = var4_7;
                $continuation.label = 3;
                v2 = this.isSDKFeatureNotBlocklisted("ahsdk_event_pipelines_blocklist", (Continuation<? super Boolean>)$continuation);
                if (v2 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl80
            }
            case 3: {
                var4_7 = $continuation.I$0;
                var5_6 = (String)$continuation.L$3;
                var3_8 = (Pair[])$continuation.L$2;
                var2_5 = (Pair[])$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl80:
                // 2 sources

                var6_9 = v2;
                var3_8[var4_7] = TuplesKt.to((Object)var5_6, (Object)var6_9);
                var5_6 = "in_app_purchase_enabled";
                var4_7 = 3;
                var3_8 = var2_5;
                $continuation.L$0 = this;
                $continuation.L$1 = var2_5;
                $continuation.L$2 = var3_8;
                $continuation.L$3 = var5_6;
                $continuation.I$0 = var4_7;
                $continuation.label = 4;
                v3 = this.isSDKFeatureNotBlocklisted("ahsdk_in_app_purchase_blocklist", (Continuation<? super Boolean>)$continuation);
                if (v3 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl103
            }
            case 4: {
                var4_7 = $continuation.I$0;
                var5_6 = (String)$continuation.L$3;
                var3_8 = (Pair[])$continuation.L$2;
                var2_5 = (Pair[])$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl103:
                // 2 sources

                var6_9 = v3;
                var3_8[var4_7] = TuplesKt.to((Object)var5_6, (Object)var6_9);
                var5_6 = "in_app_purchase_v2_enabled";
                var4_7 = 4;
                var3_8 = var2_5;
                $continuation.L$0 = this;
                $continuation.L$1 = var2_5;
                $continuation.L$2 = var3_8;
                $continuation.L$3 = var5_6;
                $continuation.I$0 = var4_7;
                $continuation.label = 5;
                v4 = this.isSDKFeatureNotBlocklisted("ahsdk_in_app_purchase_storekitv2_blocklist", (Continuation<? super Boolean>)$continuation);
                if (v4 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl126
            }
            case 5: {
                var4_7 = $continuation.I$0;
                var5_6 = (String)$continuation.L$3;
                var3_8 = (Pair[])$continuation.L$2;
                var2_5 = (Pair[])$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl126:
                // 2 sources

                var6_9 = v4;
                var3_8[var4_7] = TuplesKt.to((Object)var5_6, (Object)var6_9);
                var5_6 = "apple_pay_purchase_enabled";
                var4_7 = 5;
                var3_8 = var2_5;
                $continuation.L$0 = this;
                $continuation.L$1 = var2_5;
                $continuation.L$2 = var3_8;
                $continuation.L$3 = var5_6;
                $continuation.I$0 = var4_7;
                $continuation.label = 6;
                v5 = this.isSDKFeatureNotBlocklisted("ahsdk_apple_pay_purchase_blocklist", (Continuation<? super Boolean>)$continuation);
                if (v5 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl149
            }
            case 6: {
                var4_7 = $continuation.I$0;
                var5_6 = (String)$continuation.L$3;
                var3_8 = (Pair[])$continuation.L$2;
                var2_5 = (Pair[])$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl149:
                // 2 sources

                var6_9 = v5;
                var3_8[var4_7] = TuplesKt.to((Object)var5_6, (Object)var6_9);
                var5_6 = "skan_enabled";
                var4_7 = 6;
                var3_8 = var2_5;
                $continuation.L$0 = this;
                $continuation.L$1 = var2_5;
                $continuation.L$2 = var3_8;
                $continuation.L$3 = var5_6;
                $continuation.I$0 = var4_7;
                $continuation.label = 7;
                v6 = this.isSDKFeatureNotBlocklisted("ahsdk_skan_blocklist", (Continuation<? super Boolean>)$continuation);
                if (v6 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl172
            }
            case 7: {
                var4_7 = $continuation.I$0;
                var5_6 = (String)$continuation.L$3;
                var3_8 = (Pair[])$continuation.L$2;
                var2_5 = (Pair[])$continuation.L$1;
                this = (AppSdkConfigHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl172:
                // 2 sources

                var6_9 = v6;
                var3_8[var4_7] = TuplesKt.to((Object)var5_6, (Object)var6_9);
                var5_6 = "ahsdk_enabled";
                var4_7 = 7;
                var3_8 = var2_5;
                $continuation.L$0 = var2_5;
                $continuation.L$1 = var3_8;
                $continuation.L$2 = var5_6;
                $continuation.L$3 = null;
                $continuation.I$0 = var4_7;
                $continuation.label = 8;
                v7 = this.isSDKFeatureNotBlocklisted("ahsdk_blocklist", (Continuation<? super Boolean>)$continuation);
                if (v7 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl194
            }
            case 8: {
                var4_7 = $continuation.I$0;
                var5_6 = (String)$continuation.L$2;
                var3_8 = (Pair[])$continuation.L$1;
                var2_5 = (Pair[])$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl194:
                // 2 sources

                var6_9 = v7;
                var3_8[var4_7] = TuplesKt.to((Object)var5_6, (Object)var6_9);
                return MapsKt.mapOf((Pair[])var2_5);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object isSDKFeatureNotBlocklisted(String var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isSDKFeatureNotBlocklisted.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AppSdkConfigHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppSdkConfigHandler.access$isSDKFeatureNotBlocklisted(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.flags.get((String)flagKey, (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                flagSet = (CloudbridgeFlagSet)v0;
                v1 = flagSet.getBool("is_disabled");
                return Boxing.boxBoolean((boolean)((v1 != null ? v1 : false) == false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getTelemetryConfig(AppSdkConfigHandler $this, Continuation $completion) {
        return $this.getTelemetryConfig((Continuation<? super Map<String, Boolean>>)$completion);
    }

    public static final /* synthetic */ Object access$getCrashShieldConfig(AppSdkConfigHandler $this, Continuation $completion) {
        return $this.getCrashShieldConfig((Continuation<? super Map<String, Boolean>>)$completion);
    }

    public static final /* synthetic */ Object access$getSDKFeatures(AppSdkConfigHandler $this, Continuation $completion) {
        return $this.getSDKFeatures((Continuation<? super Map<String, Boolean>>)$completion);
    }

    public static final /* synthetic */ Object access$isSDKFeatureNotBlocklisted(AppSdkConfigHandler $this, String flagKey, Continuation $completion) {
        return $this.isSDKFeatureNotBlocklisted(flagKey, (Continuation<? super Boolean>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/gatewaysdk/AppSdkConfigHandler$Companion;", "", "()V", "APP_SDK_FEATURES", "", "", "FALLBACK_DOMAIN_KEY", "OPTIMAL_DOMAIN_KEY", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

