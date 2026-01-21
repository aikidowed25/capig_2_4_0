/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.processors.AhSdkPipelineProcessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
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
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.dataplane.processors.AhSdkPipelineProcessor;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AHSDKConfigHelper;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkConfigMetaClient;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.ConversionBitsConfig;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.ConversionValueRule;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.SkanEvent;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigUpdateVO;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.model.AppEventPipelineConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.AppObserverConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.AppOperatorConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.AppSdkStorageConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.AppSinkConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 I2\u00020\u0001:\u0001IB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0002J\u0006\u0010\f\u001a\u00020\rJ(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0002J\u0014\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u001bH\u0002J\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0000\u00a2\u0006\u0002\b\u001fJ(\u0010 \u001a\u0004\u0018\u00010!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00192\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0002J$\u0010%\u001a\b\u0012\u0004\u0012\u00020!0\u00192\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00192\u0006\u0010$\u001a\u00020\nH\u0002J \u0010&\u001a\u0004\u0018\u00010\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00192\u0006\u0010#\u001a\u00020\nH\u0002J\u0018\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\nH\u0082@\u00a2\u0006\u0002\u0010*J\u001e\u0010+\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010)\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010,J\b\u0010-\u001a\u00020\u001eH\u0002J\b\u0010.\u001a\u00020\u001eH\u0002J\b\u0010/\u001a\u00020\u001eH\u0002J\r\u00100\u001a\u00020\u001eH\u0000\u00a2\u0006\u0002\b1J\u0010\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\rJ\u0010\u00105\u001a\u0002032\u0006\u00106\u001a\u00020(H\u0002J\u001e\u00107\u001a\u0002032\u0006\u00108\u001a\u0002092\u0006\u0010\u0016\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010:J\u001e\u0010;\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\r2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0002J\u0018\u0010=\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u0015H\u0002J\"\u0010?\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u00152\b\b\u0002\u0010@\u001a\u00020\u0015H\u0002J\u0018\u0010A\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010B\u001a\u00020\u0015H\u0002J(\u0010C\u001a\u00020\r2\u0006\u0010D\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020E2\b\u0010)\u001a\u0004\u0018\u00010\nH\u0086@\u00a2\u0006\u0002\u0010FJ(\u0010G\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010B\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010\nH\u0082@\u00a2\u0006\u0002\u0010HR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006J"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AHSDKConfigHelper;", "", "appConfigMetaClient", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AppConfigMetaClient;", "ahSdkConfigMetaClient", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkConfigMetaClient;", "(Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AppConfigMetaClient;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkConfigMetaClient;)V", "logger", "Lmu/KLogger;", "convertToString", "", "value", "createDefaultAHSDKConfig", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkStorageConfig;", "fromPersistenceEntity", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigVO;", "from", "id", "name", "detectedSdkVersion", "getAutoLoggingEnableFromAppConfig", "", "appConfig", "getContactDataHashEnabled", "getDefaultAamData", "", "getDefaultConfigData", "", "getDefaultPipelineData", "", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppEventPipelineConfig;", "getDefaultPipelineData$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "getOperatorConfigFromList", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppOperatorConfig;", "list", "pipelineName", "operatorName", "getOperatorsFromList", "getPipelineConfigFromList", "loadConversionBits", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/ConversionBitsConfig;", "metaDatasetId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadSkanConversionBitsConfig", "(Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkStorageConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newEventLoggingPipelineConfig", "newPublishATEPipelineConfig", "newPublishInstallPipelineConfig", "newSkanPipelineConfig", "newSkanPipelineConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "postConfigFetchProcess", "", "config", "renameSkanEventName", "conversionBitsConfig", "reportAppLinkAutoSetup", "metaCapiConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkStorageConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAppLinkParams", "appLinkParams", "setAutoLoggingEnableToAppConfig", "enable", "setContactDataHashEnabled", "onlyUpdateIfNotExists", "setSkanReportingToAppConfig", "isEnabled", "toPersistenceEntity", "to", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigUpdateVO;", "(Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkStorageConfig;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigUpdateVO;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSkanReporting", "(Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkStorageConfig;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAHSDKConfigHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHSDKConfigHelper.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahSdk/AHSDKConfigHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,528:1\n1#2:529\n1187#3,2:530\n1261#3,4:532\n1863#3,2:536\n1557#3:538\n1628#3,3:539\n1863#3,2:542\n1863#3:545\n1863#3,2:546\n1864#3:548\n295#3,2:550\n295#3,2:552\n295#3,2:554\n1368#3:556\n1454#3,5:557\n774#3:562\n865#3,2:563\n216#4:544\n217#4:549\n*S KotlinDebug\n*F\n+ 1 AHSDKConfigHelper.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahSdk/AHSDKConfigHelper\n*L\n218#1:530,2\n218#1:532,4\n234#1:536,2\n313#1:538\n313#1:539,3\n314#1:542,2\n368#1:545\n369#1:546,2\n368#1:548\n381#1:550,2\n389#1:552,2\n391#1:554,2\n397#1:556\n397#1:557,5\n397#1:562\n397#1:563,2\n367#1:544\n367#1:549\n*E\n"})
public final class AHSDKConfigHelper {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AppConfigMetaClient appConfigMetaClient;
    @NotNull
    private final AhSdkConfigMetaClient ahSdkConfigMetaClient;
    @NotNull
    private final KLogger logger;
    @NotNull
    public static final String CONFIG_KEY_APP_LINK_AUTO_SETUP = "AppLinkAutoSetup";
    @NotNull
    public static final String CONFIG_KEY_IS_AUTO_LOG_ENABLED = "isAutoLogEnabled";
    @NotNull
    public static final String CONFIG_KEY_APP_LINK_PARAMS = "AppLinkParams";
    @NotNull
    public static final String CONFIG_KEY_BLOCK_LIST_EVENTS = "BlockListEvents";
    @NotNull
    public static final String CONFIG_KEY_SESSION_TIMEOUT_INTERVAL = "SessionTimeoutInterval";
    @NotNull
    public static final String CONFIG_KEY_DEFAULT_ATE_STATUS = "DefaultATEStatus";
    @NotNull
    public static final String CONFIG_KEY_ADVERTISER_ID_COLLECTION_ENABLED = "AdvertiserIDCollectionEnabled";
    @NotNull
    public static final String CONFIG_KEY_IN_APP_PURCHASE_LOGGING_ENABLED = "isIAPLoggingEnabled";
    @NotNull
    public static final String CONFIG_KEY_APPLE_PAY_PURCHASE_LOGGING_ENABLED = "isApplePayLoggingEnabled";
    @NotNull
    public static final String CONFIG_KEY_SELECTED_INDUSTRY = "SelectedIndustry";
    @NotNull
    public static final String CONFIG_KEY_SELECTED_EVENTS = "SelectedEvents";
    public static final boolean DEFAULT_CONFIG_VALUE_IS_AUTO_LOG_ENABLED = true;
    public static final int DEFAULT_CONFIG_VALUE_SESSION_TIMEOUT_INTERVAL = 60;
    public static final int DEFAULT_CONFIG_VALUE_DEFAULT_ATE_STATUS = 2;
    public static final boolean DEFAULT_CONFIG_VALUE_ADVERTISER_ID_COLLECTION_ENABLED = true;
    public static final boolean DEFAULT_CONFIG_VALUE_IN_APP_PURCHASE_LOGGING_ENABLED = true;
    public static final boolean DEFAULT_CONFIG_VALUE_APPLE_PAY_PURCHASE_LOGGING_ENABLED = true;
    @NotNull
    public static final String DEFAULT_VALUE_APP_LINK_PARAMS = "al_applink_data.campaign_ids";
    public static final boolean DEFAULT_VALUE_APP_LINK_AUTO_SETUP = true;
    public static final boolean DEFAULT_VALUE_SKAN_ENABLE = false;
    @NotNull
    public static final String PIPELINE_PUBLISH_INSTALL = "PublishInstall";
    @NotNull
    public static final String PIPELINE_PUBLISH_ATE = "PublishATE";
    @NotNull
    public static final String PIPELINE_EVENT_LOGGING = "EventLogging";
    @NotNull
    public static final String PIPELINE_SK_AD_NETWORK_REPORTING = "SKAN";
    @NotNull
    public static final String OBSERVER_APP_LAUNCH = "AppLaunch";
    @NotNull
    public static final String OBSERVER_EVENT_LOGGING = "EventLogging";
    @NotNull
    public static final String OPERATOR_DROP_EVENT_CHECK = "DropEventCheck";
    @NotNull
    public static final String OPERATOR_GEN_INSTALL = "GenInstall";
    @NotNull
    public static final String OPERATOR_ADVERTISER_ID_PARAM = "AdvertiserIDParamDecoration";
    @NotNull
    public static final String OPERATOR_ANON_ID_PARAM = "AnonIDParamDecoration";
    @NotNull
    public static final String OPERATOR_TRACKING_FLAGS_PARAM = "TrackingFlagsParamDecoration";
    @NotNull
    public static final String OPERATOR_DATA_PROCESSING_OPTIONS_PARAM = "DataProcessingOptionsParamDecoration";
    @NotNull
    public static final String OPERATOR_URL_SCHEMES_PARAM = "URLSchemesParamDecoration";
    @NotNull
    public static final String OPERATOR_EXT_INFO_PARAM = "ExtInfoParamDecoration";
    @NotNull
    public static final String OPERATOR_GEN_ATE = "GenATE";
    @NotNull
    public static final String OPERATOR_ATE_PARAM = "ATEParamDecoration";
    @NotNull
    public static final String OPERATOR_META_DATA_PARAM = "MetaDataParamDecoration";
    @NotNull
    public static final String OPERATOR_UID_PARAM = "UIDParamDecoration";
    @NotNull
    public static final String OPERATOR_APP_LINK_PARAM = "AppLinkParamDecoration";
    @NotNull
    public static final String OPERATOR_APPEND_TO_QUEUE = "AppendToQueue";
    @NotNull
    public static final String OPERATOR_GEN_SKAN_REPORT = "GenSKANReport";
    @NotNull
    public static final String SINK_FLUSH = "Flush";
    @NotNull
    public static final String SINK_PUBLISH = "Publish";
    @NotNull
    public static final String SINK_SKAN_REPORT = "SKANReport";
    @NotNull
    public static final String CONFIG_KEY_IS_SKAN_REPORTING_ENABLE = "isSKANReportingEnabled";
    @NotNull
    public static final String CONFIG_KEY_IS_CONTACT_DATA_HASH_ENABLE = "isContactDataHashEnabled";
    @NotNull
    private static final String DELIMITER = ",";

    @Inject
    public AHSDKConfigHelper(@NotNull AppConfigMetaClient appConfigMetaClient, @NotNull AhSdkConfigMetaClient ahSdkConfigMetaClient) {
        Intrinsics.checkNotNullParameter((Object)appConfigMetaClient, (String)"appConfigMetaClient");
        Intrinsics.checkNotNullParameter((Object)ahSdkConfigMetaClient, (String)"ahSdkConfigMetaClient");
        this.appConfigMetaClient = appConfigMetaClient;
        this.ahSdkConfigMetaClient = ahSdkConfigMetaClient;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    @NotNull
    public final AppSdkStorageConfig createDefaultAHSDKConfig() {
        List<AppEventPipelineConfig> defaultPipelineData = this.getDefaultPipelineData$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17();
        List<String> defaultAAMData = this.getDefaultAamData();
        Map<String, String> defaultConfigData = this.getDefaultConfigData();
        AppSdkStorageConfig appConfig = new AppSdkStorageConfig(defaultAAMData, defaultPipelineData, defaultConfigData, "", null, null);
        this.setAutoLoggingEnableToAppConfig(appConfig, true);
        this.setSkanReportingToAppConfig(appConfig, false);
        this.setAppLinkParams(appConfig, CollectionsKt.listOf((Object)DEFAULT_VALUE_APP_LINK_PARAMS));
        return appConfig;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object toPersistenceEntity(@NotNull AppSdkStorageConfig var1_1, @NotNull AhSdkConfigUpdateVO var2_2, @Nullable String var3_3, @NotNull Continuation<? super AppSdkStorageConfig> $completion) {
        if (!($completion instanceof toPersistenceEntity.1)) ** GOTO lbl-1000
        var8_5 = $completion;
        if ((var8_5.label & -2147483648) != 0) {
            var8_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AHSDKConfigHelper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.toPersistenceEntity(null, null, null, (Continuation<? super AppSdkStorageConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = from.isAutoLogEnabled();
                if (v0 != null) {
                    it = v0;
                    $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$2 = false;
                    this.setAutoLoggingEnableToAppConfig(to, it != false);
                }
                v1 = from.getAamConfigRules();
                if (v1 != null) {
                    it = v1;
                    $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$3 = false;
                    to.setAamConfig(CollectionsKt.toList((Iterable)it));
                }
                v2 = from.getSessionTimeoutInterval();
                if (v2 != null) {
                    it = ((Number)v2).intValue();
                    $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$4 = false;
                    to.getConfig().put("SessionTimeoutInterval", String.valueOf(it));
                }
                v3 = from.isAppLinkAutoSetupEnabled();
                if (v3 != null) {
                    it = v3;
                    $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$5 = false;
                    to.getConfig().put("AppLinkAutoSetup", String.valueOf(it != false));
                }
                v4 = from.isAdvertiserIdCollectionEnabled();
                if (v4 != null) {
                    it = v4;
                    $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$6 = false;
                    to.getConfig().put("AdvertiserIDCollectionEnabled", String.valueOf(it != false));
                }
                v5 = from.isInAppPurchaseLoggingEnabled();
                if (v5 != null) {
                    it = v5;
                    $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$7 = false;
                    to.getConfig().put("isIAPLoggingEnabled", String.valueOf(it != false));
                }
                v6 = from.getInAppPurchaseLoggingSharedSecret();
                if (v6 != null) {
                    it = v6;
                    $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$8 = false;
                    to.setIapSecret(it);
                }
                v7 = from.isApplePayPurchaseLoggingEnabled();
                if (v7 != null) {
                    it = v7;
                    $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$9 = false;
                    to.getConfig().put("isApplePayLoggingEnabled", String.valueOf(it != false));
                }
                v8 = from.getBlocklistEvents();
                if (v8 != null) {
                    it = v8;
                    $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$10 = false;
                    to.getConfig().put("BlockListEvents", CollectionsKt.joinToString$default((Iterable)it, (CharSequence)",", null, null, (int)0, null, null, (int)62, null));
                }
                v9 = from.isSkAdNetworkReportingEnabled();
                if (v9 == null) break;
                it = v9;
                $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$11 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = to;
                $continuation.L$2 = from;
                $continuation.label = 1;
                v10 = this.updateSkanReporting(to, it != false, (String)metaDatasetId, (Continuation<? super Unit>)$continuation);
                if (v10 == var9_7) {
                    return var9_7;
                }
                break;
            }
            case 1: {
                $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$11 = false;
                from = (AhSdkConfigUpdateVO)$continuation.L$2;
                to = (AppSdkStorageConfig)$continuation.L$1;
                this = (AHSDKConfigHelper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
                break;
            }
        }
        v11 = from.getAppLinkParams();
        if (v11 != null) {
            it = v11;
            $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$12 = false;
            this.setAppLinkParams(to, it);
        }
        v12 = from.getSelectedIndustry();
        if (v12 != null) {
            it = v12;
            $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$13 = false;
            to.setSelectedIndustry(it);
        }
        v13 = from.getSelectedEvents();
        if (v13 != null) {
            it = v13;
            $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$14 = false;
            to.setSelectedEvents(CollectionsKt.joinToString$default((Iterable)it, (CharSequence)",", null, null, (int)0, null, null, (int)62, null));
        }
        v14 = from.isContactDataHashEnabled();
        if (v14 != null) {
            it = v14;
            $i$a$-let-AHSDKConfigHelper$toPersistenceEntity$15 = false;
            AHSDKConfigHelper.setContactDataHashEnabled$default(this, to, it != false, false, 4, null);
        }
        return to;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final AhSdkConfigVO fromPersistenceEntity(@NotNull AppSdkStorageConfig from, @NotNull String id, @NotNull String name, @Nullable String detectedSdkVersion) {
        String[] stringArray;
        Object object;
        String string;
        String string2;
        Object object2;
        String[] stringArray2;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        String string3;
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        List list = CollectionsKt.toList((Iterable)from.getAamConfig());
        boolean bl = this.getAutoLoggingEnableFromAppConfig(from);
        boolean bl2 = Boolean.parseBoolean(from.getConfig().get(CONFIG_KEY_APP_LINK_AUTO_SETUP));
        boolean bl3 = Boolean.parseBoolean(from.getConfig().get(CONFIG_KEY_ADVERTISER_ID_COLLECTION_ENABLED));
        String string4 = from.getConfig().get(CONFIG_KEY_SESSION_TIMEOUT_INTERVAL);
        int n = string4 != null ? Integer.parseInt(string4) : 60;
        boolean bl4 = Boolean.parseBoolean(from.getConfig().get(CONFIG_KEY_IN_APP_PURCHASE_LOGGING_ENABLED));
        String string5 = from.getIapSecret();
        if (string5 == null) {
            string5 = string3 = "";
        }
        if ((object6 = from.getConfig().get(CONFIG_KEY_APP_LINK_PARAMS)) == null || (object6 = StringsKt.split$default((CharSequence)((CharSequence)object6), (String[])(object5 = new String[]{DELIMITER}), (boolean)false, (int)0, (int)6, null)) == null) {
            object6 = object4 = CollectionsKt.emptyList();
        }
        if ((object3 = from.getConfig().get(CONFIG_KEY_BLOCK_LIST_EVENTS)) == null || (object3 = StringsKt.split$default((CharSequence)((CharSequence)object3), (String[])(stringArray2 = new String[]{DELIMITER}), (boolean)false, (int)0, (int)6, null)) == null) {
            object3 = object2 = CollectionsKt.emptyList();
        }
        if ((string2 = from.getSelectedIndustry()) == null) {
            string2 = string = "";
        }
        if ((object = from.getSelectedEvents()) == null || (object = StringsKt.split$default((CharSequence)((CharSequence)object), (String[])(stringArray = new String[]{DELIMITER}), (boolean)false, (int)0, (int)6, null)) == null) {
            object = CollectionsKt.emptyList();
        }
        object5 = object;
        boolean bl5 = this.getContactDataHashEnabled(from);
        boolean bl6 = Boolean.parseBoolean(from.getConfig().get(CONFIG_KEY_APPLE_PAY_PURCHASE_LOGGING_ENABLED));
        boolean bl7 = this.getPipelineConfigFromList(from.getEventPipelines(), PIPELINE_SK_AD_NETWORK_REPORTING) != null;
        return new AhSdkConfigVO(list, bl, bl2, bl3, bl7, n, bl4, string3, (List<String>)object4, (List<String>)object2, string, (List<String>)object5, bl5, bl6, detectedSdkVersion, id, name);
    }

    public final void postConfigFetchProcess(@Nullable AppSdkStorageConfig config) {
        block2: {
            AppSdkStorageConfig it;
            AppSdkStorageConfig appSdkStorageConfig = config;
            if (appSdkStorageConfig != null) {
                it = appSdkStorageConfig;
                boolean bl = false;
                this.setContactDataHashEnabled(it, true, true);
            }
            AppSdkStorageConfig appSdkStorageConfig2 = config;
            if (appSdkStorageConfig2 == null) break block2;
            it = appSdkStorageConfig2;
            boolean bl = false;
            if (!it.getConfig().containsKey(CONFIG_KEY_APPLE_PAY_PURCHASE_LOGGING_ENABLED)) {
                it.getConfig().put(CONFIG_KEY_APPLE_PAY_PURCHASE_LOGGING_ENABLED, "true");
            }
        }
    }

    @Nullable
    public final Object reportAppLinkAutoSetup(@NotNull MetaCAPIConfig metaCapiConfig, @NotNull AppSdkStorageConfig appConfig, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.ahSdkConfigMetaClient.reportAppLinkSetupStatus(metaCapiConfig, Boolean.parseBoolean(appConfig.getConfig().get(CONFIG_KEY_APP_LINK_AUTO_SETUP)), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object loadSkanConversionBitsConfig(@NotNull AppSdkStorageConfig var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof loadSkanConversionBitsConfig.1)) ** GOTO lbl-1000
        var19_4 = $completion;
        if ((var19_4.label & -2147483648) != 0) {
            var19_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AHSDKConfigHelper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.loadSkanConversionBitsConfig(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var20_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.getOperatorConfigFromList(appConfig.getEventPipelines(), "SKAN", "GenSKANReport");
                if (v0 == null) {
                    return Boxing.boxBoolean((boolean)false);
                }
                skanReportOperator = v0;
                $continuation.L$0 = this;
                $continuation.L$1 = metaDatasetId;
                $continuation.L$2 = skanReportOperator;
                $continuation.label = 1;
                v1 = this.loadConversionBits(metaDatasetId, (Continuation<? super ConversionBitsConfig>)$continuation);
                if (v1 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl30
            }
            case 1: {
                skanReportOperator = (AppOperatorConfig)$continuation.L$2;
                metaDatasetId = (String)$continuation.L$1;
                this = (AHSDKConfigHelper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl30:
                // 2 sources

                v2 = (ConversionBitsConfig)v1;
                if (v2 == null) {
                    $this$loadSkanConversionBitsConfig_u24lambda_u2416 = this;
                    $i$a$-run-AHSDKConfigHelper$loadSkanConversionBitsConfig$conversionBitsConfig$1 = false;
                    $this$loadSkanConversionBitsConfig_u24lambda_u2416.logger.info("No conversion bits configuration found for dataset ID: " + metaDatasetId);
                    return Boxing.boxBoolean((boolean)false);
                }
                conversionBitsConfig = v2;
                var7_15 = JsonObject.mapFrom((Object)conversionBitsConfig);
                Intrinsics.checkNotNullExpressionValue((Object)var7_15, (String)"mapFrom(...)");
                $this$associate$iv = (Iterable)var7_15;
                $i$f$associate = false;
                capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
                var10_16 = $this$associate$iv;
                destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                $i$f$associateTo = false;
                for (T element$iv$iv : $this$associateTo$iv$iv) {
                    var15_22 = destination$iv$iv;
                    it = (Map.Entry)element$iv$iv;
                    $i$a$-associate-AHSDKConfigHelper$loadSkanConversionBitsConfig$conversionBitsConfigData$1 = false;
                    var16_23 = TuplesKt.to(it.getKey(), (Object)this.convertToString(it.getValue()));
                    var15_22.put(var16_23.getFirst(), var16_23.getSecond());
                }
                conversionBitsConfigData = destination$iv$iv;
                v3 = skanReportOperator.getConfig();
                if (v3 != null) {
                    $this$loadSkanConversionBitsConfig_u24lambda_u2418 = var8_10 = v3;
                    $i$a$-apply-AHSDKConfigHelper$loadSkanConversionBitsConfig$2 = false;
                    $this$loadSkanConversionBitsConfig_u24lambda_u2418.clear();
                    $this$loadSkanConversionBitsConfig_u24lambda_u2418.putAll(conversionBitsConfigData);
                }
                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void setAutoLoggingEnableToAppConfig(AppSdkStorageConfig appConfig, boolean enable) {
        appConfig.getConfig().put(CONFIG_KEY_IS_AUTO_LOG_ENABLED, String.valueOf(enable));
        Iterable $this$forEach$iv = this.getOperatorsFromList(appConfig.getEventPipelines(), OPERATOR_DROP_EVENT_CHECK);
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            AppOperatorConfig it = (AppOperatorConfig)element$iv;
            boolean bl = false;
            Map<String, String> map = it.getConfig();
            if (map == null) continue;
            map.put(CONFIG_KEY_IS_AUTO_LOG_ENABLED, String.valueOf(enable));
        }
    }

    private final boolean getAutoLoggingEnableFromAppConfig(AppSdkStorageConfig appConfig) {
        String string;
        Map<String, String> map;
        Boolean operatorConfigValue;
        Boolean autoLogEnabled;
        String string2 = appConfig.getConfig().get(CONFIG_KEY_IS_AUTO_LOG_ENABLED);
        Boolean bl = autoLogEnabled = string2 != null ? Boolean.valueOf(Boolean.parseBoolean(string2)) : null;
        if (autoLogEnabled != null) {
            return autoLogEnabled;
        }
        AppOperatorConfig appOperatorConfig = (AppOperatorConfig)CollectionsKt.firstOrNull(this.getOperatorsFromList(appConfig.getEventPipelines(), OPERATOR_DROP_EVENT_CHECK));
        Boolean bl2 = operatorConfigValue = appOperatorConfig != null && (map = appOperatorConfig.getConfig()) != null && (string = map.get(CONFIG_KEY_IS_AUTO_LOG_ENABLED)) != null ? Boolean.valueOf(Boolean.parseBoolean(string)) : null;
        return bl2 != null ? bl2 : false;
    }

    private final boolean getContactDataHashEnabled(AppSdkStorageConfig appConfig) {
        AppOperatorConfig metaDataParamOperator = this.getOperatorConfigFromList(appConfig.getEventPipelines(), "EventLogging", OPERATOR_META_DATA_PARAM);
        if (metaDataParamOperator == null) {
            return false;
        }
        Map<String, String> map = metaDataParamOperator.getConfig();
        return map != null && (map = map.get(CONFIG_KEY_IS_CONTACT_DATA_HASH_ENABLE)) != null ? Boolean.parseBoolean((String)((Object)map)) : true;
    }

    private final void setContactDataHashEnabled(AppSdkStorageConfig appConfig, boolean enable, boolean onlyUpdateIfNotExists) {
        Map map;
        AppOperatorConfig appOperatorConfig = this.getOperatorConfigFromList(appConfig.getEventPipelines(), "EventLogging", OPERATOR_META_DATA_PARAM);
        if (appOperatorConfig == null) {
            return;
        }
        AppOperatorConfig metaDataOperator = appOperatorConfig;
        if (onlyUpdateIfNotExists) {
            Map<String, String> map2 = metaDataOperator.getConfig();
            boolean bl = map2 != null ? map2.containsKey(CONFIG_KEY_IS_CONTACT_DATA_HASH_ENABLE) : false;
            if (bl) {
                return;
            }
        }
        if ((map = metaDataOperator.getConfig()) == null) {
            map = new LinkedHashMap();
        }
        Map updatedConfig = map;
        updatedConfig.put(CONFIG_KEY_IS_CONTACT_DATA_HASH_ENABLE, String.valueOf(enable));
        metaDataOperator.setConfig(updatedConfig);
    }

    static /* synthetic */ void setContactDataHashEnabled$default(AHSDKConfigHelper aHSDKConfigHelper, AppSdkStorageConfig appSdkStorageConfig, boolean bl, boolean bl2, int n, Object object) {
        if ((n & 4) != 0) {
            bl2 = false;
        }
        aHSDKConfigHelper.setContactDataHashEnabled(appSdkStorageConfig, bl, bl2);
    }

    /*
     * WARNING - void declaration
     */
    private final void setAppLinkParams(AppSdkStorageConfig appConfig, List<String> appLinkParams) {
        Map<String, String> map;
        String appLinkParamsString = CollectionsKt.joinToString$default((Iterable)appLinkParams, (CharSequence)DELIMITER, null, null, (int)0, null, null, (int)62, null);
        appConfig.getConfig().put(CONFIG_KEY_APP_LINK_PARAMS, appLinkParamsString);
        AppOperatorConfig appOperatorConfig = this.getOperatorConfigFromList(appConfig.getEventPipelines(), "EventLogging", OPERATOR_APP_LINK_PARAM);
        if (appOperatorConfig != null && (map = appOperatorConfig.getConfig()) != null) {
            void $this$forEach$iv;
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv;
            Map<String, String> map2;
            Map<String, String> $this$setAppLinkParams_u24lambda_u2422 = map2 = map;
            boolean bl = false;
            $this$setAppLinkParams_u24lambda_u2422.clear();
            Iterable iterable = appLinkParams;
            boolean $i$f$map = false;
            Iterator iterator = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void it;
                String string = (String)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl2 = false;
                String[] stringArray = new String[]{"."};
                collection.add(StringsKt.split$default((CharSequence)((CharSequence)it), (String[])stringArray, (boolean)false, (int)0, (int)6, null));
            }
            $this$map$iv = (List)destination$iv$iv;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                List parts = (List)element$iv;
                boolean bl3 = false;
                String key = (String)CollectionsKt.last((List)parts);
                $this$setAppLinkParams_u24lambda_u2422.put(key, CollectionsKt.joinToString$default((Iterable)parts, (CharSequence)".", null, null, (int)0, null, null, (int)62, null));
            }
        }
    }

    private final Object updateSkanReporting(AppSdkStorageConfig appConfig, boolean isEnabled, String metaDatasetId, Continuation<? super Unit> $completion) {
        this.setSkanReportingToAppConfig(appConfig, isEnabled);
        if (isEnabled && metaDatasetId != null) {
            Object object = this.loadSkanConversionBitsConfig(appConfig, metaDatasetId, $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final void setSkanReportingToAppConfig(AppSdkStorageConfig appConfig, boolean isEnabled) {
        Map<String, String> map;
        List<AppEventPipelineConfig> pipelineConfigs = appConfig.getEventPipelines();
        AppOperatorConfig appOperatorConfig = this.getOperatorConfigFromList(pipelineConfigs, PIPELINE_PUBLISH_INSTALL, OPERATOR_GEN_INSTALL);
        if (appOperatorConfig != null && (map = appOperatorConfig.getConfig()) != null) {
            map.put(CONFIG_KEY_IS_SKAN_REPORTING_ENABLE, String.valueOf(isEnabled));
        }
        if (!isEnabled) {
            pipelineConfigs.removeIf(arg_0 -> AHSDKConfigHelper.setSkanReportingToAppConfig$lambda$23(setSkanReportingToAppConfig.1.INSTANCE, arg_0));
        } else if (this.getPipelineConfigFromList(pipelineConfigs, PIPELINE_SK_AD_NETWORK_REPORTING) == null) {
            pipelineConfigs.add(this.newSkanPipelineConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17());
        }
    }

    /*
     * Unable to fully structure code
     */
    private final Object loadConversionBits(String var1_1, Continuation<? super ConversionBitsConfig> $completion) {
        if (!($completion instanceof loadConversionBits.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AHSDKConfigHelper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AHSDKConfigHelper.access$loadConversionBits(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.appConfigMetaClient.loadSkanConversionBitsConfig((String)metaDatasetId, (Continuation<? super ConversionBitsConfig>)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AHSDKConfigHelper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = conversionBitsConfig = (ConversionBitsConfig)v0;
                if (v1 != null) {
                    it = var4_7 = v1;
                    $i$a$-also-AHSDKConfigHelper$loadConversionBits$2 = false;
                    this.renameSkanEventName(it);
                    v2 = var4_7;
                } else {
                    v2 = null;
                }
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String convertToString(Object value) {
        String string;
        Object object = value;
        if (object instanceof JsonObject) {
            String string2 = ((JsonObject)value).encode();
            string = string2;
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"encode(...)");
        } else if (object instanceof JsonArray) {
            String string3 = ((JsonArray)value).encode();
            string = string3;
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"encode(...)");
        } else {
            string = object == null ? "" : value.toString();
        }
        return string;
    }

    private final void renameSkanEventName(ConversionBitsConfig conversionBitsConfig) {
        Map $this$forEach$iv = AhSdkPipelineProcessor.Companion.getEventNameMap();
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry element$iv;
            Map.Entry entry = element$iv = iterator.next();
            boolean bl = false;
            String key = (String)entry.getKey();
            String value = (String)entry.getValue();
            Iterable $this$forEach$iv2 = conversionBitsConfig.getConversionValueRules();
            boolean $i$f$forEach2 = false;
            for (Object element$iv2 : $this$forEach$iv2) {
                ConversionValueRule it = (ConversionValueRule)element$iv2;
                boolean bl2 = false;
                Iterable $this$forEach$iv3 = it.getEvents();
                boolean $i$f$forEach3 = false;
                for (Object element$iv3 : $this$forEach$iv3) {
                    SkanEvent skanEvent = (SkanEvent)element$iv3;
                    boolean bl3 = false;
                    if (!Intrinsics.areEqual((Object)skanEvent.getEventName(), (Object)value)) continue;
                    skanEvent.setEventName(key);
                }
            }
        }
    }

    private final AppEventPipelineConfig getPipelineConfigFromList(List<AppEventPipelineConfig> list, String pipelineName) {
        Object v0;
        block1: {
            Iterable $this$firstOrNull$iv = list;
            boolean $i$f$firstOrNull = false;
            for (Object element$iv : $this$firstOrNull$iv) {
                AppEventPipelineConfig it = (AppEventPipelineConfig)element$iv;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)it.getPipeline(), (Object)pipelineName)) continue;
                v0 = element$iv;
                break block1;
            }
            v0 = null;
        }
        return v0;
    }

    /*
     * WARNING - void declaration
     */
    private final AppOperatorConfig getOperatorConfigFromList(List<AppEventPipelineConfig> list, String pipelineName, String operatorName) {
        AppOperatorConfig appOperatorConfig;
        Object v0;
        List<AppOperatorConfig> list2;
        block4: {
            void $this$firstOrNull$iv;
            list2 = (List<AppOperatorConfig>)list;
            boolean $i$f$firstOrNull = false;
            for (Object element$iv : $this$firstOrNull$iv) {
                AppEventPipelineConfig it = (AppEventPipelineConfig)element$iv;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)it.getPipeline(), (Object)pipelineName)) continue;
                v0 = element$iv;
                break block4;
            }
            v0 = null;
        }
        AppEventPipelineConfig appEventPipelineConfig = v0;
        if (appEventPipelineConfig != null && (list2 = appEventPipelineConfig.getOperator()) != null) {
            Object v1;
            block5: {
                void $this$firstOrNull$iv;
                Iterable $i$f$firstOrNull = list2;
                boolean $i$f$firstOrNull2 = false;
                for (Object element$iv : $this$firstOrNull$iv) {
                    AppOperatorConfig it = (AppOperatorConfig)element$iv;
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.getName(), (Object)operatorName)) continue;
                    v1 = element$iv;
                    break block5;
                }
                v1 = null;
            }
            appOperatorConfig = v1;
        } else {
            appOperatorConfig = null;
        }
        return appOperatorConfig;
    }

    /*
     * WARNING - void declaration
     */
    private final List<AppOperatorConfig> getOperatorsFromList(List<AppEventPipelineConfig> list, String operatorName) {
        void $this$filterTo$iv$iv;
        Object it;
        Iterable $this$flatMapTo$iv$iv;
        Iterable $this$flatMap$iv = list;
        boolean $i$f$flatMap = false;
        Iterable iterable = $this$flatMap$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$flatMapTo = false;
        for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
            it = (AppEventPipelineConfig)element$iv$iv;
            boolean bl = false;
            List list2 = ((AppEventPipelineConfig)it).getOperator();
            if (list2 == null) {
                list2 = CollectionsKt.emptyList();
            }
            Iterable list$iv$iv = list2;
            CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
        }
        Iterable $this$filter$iv = (List)destination$iv$iv;
        boolean $i$f$filter = false;
        $this$flatMapTo$iv$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            it = (AppOperatorConfig)element$iv$iv;
            boolean bl = false;
            if (!Intrinsics.areEqual((Object)((AppOperatorConfig)it).getName(), (Object)operatorName)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    @NotNull
    public final AppEventPipelineConfig newSkanPipelineConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17() {
        return new AppEventPipelineConfig(PIPELINE_SK_AD_NETWORK_REPORTING, MapsKt.emptyMap(), CollectionsKt.listOf((Object)new AppObserverConfig("EventLogging")), CollectionsKt.listOf((Object)new AppOperatorConfig(OPERATOR_GEN_SKAN_REPORT, new LinkedHashMap())), new AppSinkConfig(SINK_SKAN_REPORT, null, 2, null));
    }

    @NotNull
    public final List<AppEventPipelineConfig> getDefaultPipelineData$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17() {
        Object[] objectArray = new AppEventPipelineConfig[]{this.newPublishInstallPipelineConfig(), this.newPublishATEPipelineConfig(), this.newEventLoggingPipelineConfig()};
        return CollectionsKt.mutableListOf((Object[])objectArray);
    }

    private final List<String> getDefaultAamData() {
        Object[] objectArray = new String[]{"r1", "r2", "r3", "r4", "r5", "r6", "r7", "r8"};
        return CollectionsKt.listOf((Object[])objectArray);
    }

    private final Map<String, String> getDefaultConfigData() {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)CONFIG_KEY_APP_LINK_AUTO_SETUP, (Object)"true"), TuplesKt.to((Object)CONFIG_KEY_IS_AUTO_LOG_ENABLED, (Object)"true"), TuplesKt.to((Object)CONFIG_KEY_APP_LINK_PARAMS, (Object)""), TuplesKt.to((Object)CONFIG_KEY_BLOCK_LIST_EVENTS, (Object)""), TuplesKt.to((Object)CONFIG_KEY_SESSION_TIMEOUT_INTERVAL, (Object)"60"), TuplesKt.to((Object)CONFIG_KEY_DEFAULT_ATE_STATUS, (Object)"2"), TuplesKt.to((Object)CONFIG_KEY_ADVERTISER_ID_COLLECTION_ENABLED, (Object)"true"), TuplesKt.to((Object)CONFIG_KEY_IN_APP_PURCHASE_LOGGING_ENABLED, (Object)"true"), TuplesKt.to((Object)CONFIG_KEY_APPLE_PAY_PURCHASE_LOGGING_ENABLED, (Object)"true")};
        return MapsKt.mutableMapOf((Pair[])pairArray);
    }

    private final AppEventPipelineConfig newPublishInstallPipelineConfig() {
        Object[] objectArray = new AppOperatorConfig[8];
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"isCheckATE", (Object)"false")};
        objectArray[0] = new AppOperatorConfig(OPERATOR_DROP_EVENT_CHECK, MapsKt.mutableMapOf((Pair[])pairArray));
        pairArray = new Pair[]{TuplesKt.to((Object)CONFIG_KEY_IS_SKAN_REPORTING_ENABLE, (Object)"false")};
        objectArray[1] = new AppOperatorConfig(OPERATOR_GEN_INSTALL, MapsKt.mutableMapOf((Pair[])pairArray));
        objectArray[2] = new AppOperatorConfig(OPERATOR_ADVERTISER_ID_PARAM, null, 2, null);
        objectArray[3] = new AppOperatorConfig(OPERATOR_ANON_ID_PARAM, null, 2, null);
        objectArray[4] = new AppOperatorConfig(OPERATOR_TRACKING_FLAGS_PARAM, null, 2, null);
        objectArray[5] = new AppOperatorConfig(OPERATOR_DATA_PROCESSING_OPTIONS_PARAM, null, 2, null);
        objectArray[6] = new AppOperatorConfig(OPERATOR_URL_SCHEMES_PARAM, null, 2, null);
        objectArray[7] = new AppOperatorConfig(OPERATOR_EXT_INFO_PARAM, null, 2, null);
        return new AppEventPipelineConfig(PIPELINE_PUBLISH_INSTALL, MapsKt.emptyMap(), CollectionsKt.listOf((Object)new AppObserverConfig(OBSERVER_APP_LAUNCH)), CollectionsKt.listOf((Object[])objectArray), new AppSinkConfig(SINK_FLUSH, MapsKt.mapOf((Pair)TuplesKt.to((Object)"event_type", (Object)"install"))));
    }

    private final AppEventPipelineConfig newPublishATEPipelineConfig() {
        Object[] objectArray = new AppOperatorConfig[]{new AppOperatorConfig(OPERATOR_GEN_ATE, null, 2, null), new AppOperatorConfig(OPERATOR_ATE_PARAM, null, 2, null), new AppOperatorConfig(OPERATOR_TRACKING_FLAGS_PARAM, null, 2, null), new AppOperatorConfig(OPERATOR_EXT_INFO_PARAM, null, 2, null)};
        return new AppEventPipelineConfig(PIPELINE_PUBLISH_ATE, MapsKt.emptyMap(), CollectionsKt.listOf((Object)new AppObserverConfig(OBSERVER_APP_LAUNCH)), CollectionsKt.listOf((Object[])objectArray), new AppSinkConfig(SINK_FLUSH, MapsKt.mapOf((Pair)TuplesKt.to((Object)"event_type", (Object)"custom_event"))));
    }

    private final AppEventPipelineConfig newEventLoggingPipelineConfig() {
        Object[] objectArray = new AppOperatorConfig[11];
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"isCheckATE", (Object)"false")};
        objectArray[0] = new AppOperatorConfig(OPERATOR_DROP_EVENT_CHECK, MapsKt.mutableMapOf((Pair[])pairArray));
        objectArray[1] = new AppOperatorConfig(OPERATOR_ADVERTISER_ID_PARAM, null, 2, null);
        objectArray[2] = new AppOperatorConfig(OPERATOR_ANON_ID_PARAM, null, 2, null);
        objectArray[3] = new AppOperatorConfig(OPERATOR_TRACKING_FLAGS_PARAM, null, 2, null);
        objectArray[4] = new AppOperatorConfig(OPERATOR_DATA_PROCESSING_OPTIONS_PARAM, null, 2, null);
        objectArray[5] = new AppOperatorConfig(OPERATOR_URL_SCHEMES_PARAM, null, 2, null);
        pairArray = new Pair[]{TuplesKt.to((Object)CONFIG_KEY_IS_CONTACT_DATA_HASH_ENABLE, (Object)"true")};
        objectArray[6] = new AppOperatorConfig(OPERATOR_META_DATA_PARAM, MapsKt.mutableMapOf((Pair[])pairArray));
        objectArray[7] = new AppOperatorConfig(OPERATOR_UID_PARAM, null, 2, null);
        objectArray[8] = new AppOperatorConfig(OPERATOR_APP_LINK_PARAM, new LinkedHashMap());
        objectArray[9] = new AppOperatorConfig(OPERATOR_EXT_INFO_PARAM, null, 2, null);
        objectArray[10] = new AppOperatorConfig(OPERATOR_APPEND_TO_QUEUE, null, 2, null);
        return new AppEventPipelineConfig("EventLogging", MapsKt.emptyMap(), CollectionsKt.listOf((Object)new AppObserverConfig("EventLogging")), CollectionsKt.listOf((Object[])objectArray), new AppSinkConfig(SINK_PUBLISH, null, 2, null));
    }

    private static final boolean setSkanReportingToAppConfig$lambda$23(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ Object access$updateSkanReporting(AHSDKConfigHelper $this, AppSdkStorageConfig appConfig, boolean isEnabled, String metaDatasetId, Continuation $completion) {
        return $this.updateSkanReporting(appConfig, isEnabled, metaDatasetId, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$loadConversionBits(AHSDKConfigHelper $this, String metaDatasetId, Continuation $completion) {
        return $this.loadConversionBits(metaDatasetId, (Continuation<? super ConversionBitsConfig>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b \b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0012X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u00065"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AHSDKConfigHelper$Companion;", "", "()V", "CONFIG_KEY_ADVERTISER_ID_COLLECTION_ENABLED", "", "CONFIG_KEY_APPLE_PAY_PURCHASE_LOGGING_ENABLED", "CONFIG_KEY_APP_LINK_AUTO_SETUP", "CONFIG_KEY_APP_LINK_PARAMS", "CONFIG_KEY_BLOCK_LIST_EVENTS", "CONFIG_KEY_DEFAULT_ATE_STATUS", "CONFIG_KEY_IN_APP_PURCHASE_LOGGING_ENABLED", "CONFIG_KEY_IS_AUTO_LOG_ENABLED", "CONFIG_KEY_IS_CONTACT_DATA_HASH_ENABLE", "CONFIG_KEY_IS_SKAN_REPORTING_ENABLE", "CONFIG_KEY_SELECTED_EVENTS", "CONFIG_KEY_SELECTED_INDUSTRY", "CONFIG_KEY_SESSION_TIMEOUT_INTERVAL", "DEFAULT_CONFIG_VALUE_ADVERTISER_ID_COLLECTION_ENABLED", "", "DEFAULT_CONFIG_VALUE_APPLE_PAY_PURCHASE_LOGGING_ENABLED", "DEFAULT_CONFIG_VALUE_DEFAULT_ATE_STATUS", "", "DEFAULT_CONFIG_VALUE_IN_APP_PURCHASE_LOGGING_ENABLED", "DEFAULT_CONFIG_VALUE_IS_AUTO_LOG_ENABLED", "DEFAULT_CONFIG_VALUE_SESSION_TIMEOUT_INTERVAL", "DEFAULT_VALUE_APP_LINK_AUTO_SETUP", "DEFAULT_VALUE_APP_LINK_PARAMS", "DEFAULT_VALUE_SKAN_ENABLE", "DELIMITER", "OBSERVER_APP_LAUNCH", "OBSERVER_EVENT_LOGGING", "OPERATOR_ADVERTISER_ID_PARAM", "OPERATOR_ANON_ID_PARAM", "OPERATOR_APPEND_TO_QUEUE", "OPERATOR_APP_LINK_PARAM", "OPERATOR_ATE_PARAM", "OPERATOR_DATA_PROCESSING_OPTIONS_PARAM", "OPERATOR_DROP_EVENT_CHECK", "OPERATOR_EXT_INFO_PARAM", "OPERATOR_GEN_ATE", "OPERATOR_GEN_INSTALL", "OPERATOR_GEN_SKAN_REPORT", "OPERATOR_META_DATA_PARAM", "OPERATOR_TRACKING_FLAGS_PARAM", "OPERATOR_UID_PARAM", "OPERATOR_URL_SCHEMES_PARAM", "PIPELINE_EVENT_LOGGING", "PIPELINE_PUBLISH_ATE", "PIPELINE_PUBLISH_INSTALL", "PIPELINE_SK_AD_NETWORK_REPORTING", "SINK_FLUSH", "SINK_PUBLISH", "SINK_SKAN_REPORT", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

