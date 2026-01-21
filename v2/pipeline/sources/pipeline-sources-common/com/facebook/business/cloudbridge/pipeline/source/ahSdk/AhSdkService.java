/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AHSDKConfigHelper;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigUpdateVO;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.model.AppSdkDiagnosticConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.AppSdkStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.lang.module.ModuleDescriptor;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 22\u00020\u0001:\u00012B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u000fJ0\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fH\u0000\u00a2\u0006\u0002\b\u0018J&\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u000fJ:\u0010\u001c\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010\u001fJB\u0010 \u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160!2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0080@\u00a2\u0006\u0004\b#\u0010$J(\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0002J&\u0010(\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010)\u001a\u00020*H\u0086@\u00a2\u0006\u0002\u0010+J\u0015\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u0016H\u0000\u00a2\u0006\u0002\b.J@\u0010/\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010/\u001a\u0002002\b\u0010)\u001a\u0004\u0018\u00010*H\u0086@\u00a2\u0006\u0002\u00101R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00063"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;", "", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "ahSdkConfigHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AHSDKConfigHelper;", "(Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AHSDKConfigHelper;)V", "logger", "Lmu/KLogger;", "createDataSource", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "tenantId", "", "dataSourceId", "dataSourceName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchSdkConfig", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigVO;", "osVersion", "sdkVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fromStringify", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkStorageConfig;", "configString", "fromStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "getDiagnosticConfig", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkDiagnosticConfig;", "currentServerVersion", "getStorageConfig", "withDefaultVersion", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStorageConfigByVersion", "Lkotlin/Pair;", "versionKey", "getStorageConfigByVersion$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logError", "", "methodName", "refreshConfig", "capiConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toStringify", "config", "toStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "updateConfig", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigUpdateVO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigUpdateVO;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAhSdkService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AhSdkService.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,223:1\n1#2:224\n*E\n"})
public final class AhSdkService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final AHSDKConfigHelper ahSdkConfigHelper;
    @NotNull
    private final KLogger logger;
    @NotNull
    public static final String DETECTED_SDK_VERSION_KEY = "detected_sdk_version";
    @NotNull
    public static final String NEWEST_SDK_VERSION_KEY = "newest_sdk_version";
    @NotNull
    public static final String DEFAULT_OS_VERSION = "default";
    @NotNull
    public static final String DEFAULT_SDK_VERSION = "1.0";
    @NotNull
    private static final String VERSION_KEY_SPLITTER = "--";
    @NotNull
    private static final String SOURCE_TYPE = DataSourceType.ADVERTISER_HOSTED_SDK.toString();
    @NotNull
    private static final String DEFAULT_VERSION_KEY = Companion.toVersionKey("1.0", "default");
    @NotNull
    private static ObjectMapper objectMapper = new ObjectMapper();

    @Inject
    public AhSdkService(@NotNull DataSourceDbDao dataSourceDbDao, @NotNull AHSDKConfigHelper ahSdkConfigHelper) {
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)ahSdkConfigHelper, (String)"ahSdkConfigHelper");
        this.dataSourceDbDao = dataSourceDbDao;
        this.ahSdkConfigHelper = ahSdkConfigHelper;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createDataSource(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super DataSourceConfig> $completion) {
        if (!($completion instanceof createDataSource.1)) ** GOTO lbl-1000
        var11_5 = $completion;
        if ((var11_5.label & -2147483648) != 0) {
            var11_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AhSdkService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createDataSource(null, null, null, (Continuation<? super DataSourceConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                defaultSdkConfig = this.ahSdkConfigHelper.createDefaultAHSDKConfig();
                defaultSdkKey = AhSdkService.DEFAULT_VERSION_KEY;
                stringifySdkConfig = this.toStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(defaultSdkConfig);
                var9_11 = new Pair[]{TuplesKt.to((Object)defaultSdkKey, (Object)stringifySdkConfig)};
                sdkConfigMap = MapsKt.mutableMapOf((Pair[])var9_11);
                newConfig = new DataSourceConfig((String)dataSourceId, (String)dataSourceName, AhSdkService.SOURCE_TYPE, true, sdkConfigMap);
                $continuation.L$0 = newConfig;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.insert((String)tenantId, newConfig, (Continuation)$continuation);
                if (v0 == var12_7) {
                    return var12_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                newConfig = (DataSourceConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                return newConfig;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object fetchSdkConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull Continuation<? super AhSdkConfigVO> $completion) {
        if (!($completion instanceof fetchSdkConfig.1)) ** GOTO lbl-1000
        var12_6 = $completion;
        if ((var12_6.label & -2147483648) != 0) {
            var12_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AhSdkService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchSdkConfig(null, null, null, null, (Continuation<? super AhSdkConfigVO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                versionKey = AhSdkService.Companion.toVersionKey(sdkVersion, osVersion);
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceId;
                $continuation.L$2 = osVersion;
                $continuation.L$3 = sdkVersion;
                $continuation.label = 1;
                v0 = AhSdkService.getStorageConfigByVersion$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17$default(this, (String)tenantId, dataSourceId, versionKey, false, (Continuation)$continuation, 8, null);
                if (v0 == var13_8) {
                    return var13_8;
                }
                ** GOTO lbl29
            }
            case 1: {
                sdkVersion = (String)$continuation.L$3;
                osVersion = (String)$continuation.L$2;
                dataSourceId = (String)$continuation.L$1;
                this = (AhSdkService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                var7_10 = (Pair)v0;
                dataSourceConfig = (DataSourceConfig)var7_10.component1();
                sdkStorageConfig = (AppSdkStorageConfig)var7_10.component2();
                if (dataSourceConfig == null || sdkStorageConfig == null) {
                    this.logError("fetchSdkConfig", dataSourceId, osVersion, sdkVersion);
                    return null;
                }
                detectedSdkVersion = (String)dataSourceConfig.getCustomConfigs().get("detected_sdk_version");
                return this.ahSdkConfigHelper.fromPersistenceEntity(sdkStorageConfig, dataSourceConfig.getId(), dataSourceConfig.getName(), detectedSdkVersion);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getStorageConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, boolean var5_5, @NotNull Continuation<? super AppSdkStorageConfig> $completion) {
        if (!($completion instanceof getStorageConfig.1)) ** GOTO lbl-1000
        var12_7 = $completion;
        if ((var12_7.label & -2147483648) != 0) {
            var12_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AhSdkService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getStorageConfig(null, null, null, null, false, (Continuation<? super AppSdkStorageConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                versionKey = AhSdkService.Companion.toVersionKey(sdkVersion, osVersion);
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceId;
                $continuation.L$2 = osVersion;
                $continuation.L$3 = sdkVersion;
                $continuation.label = 1;
                v0 = this.getStorageConfigByVersion$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17((String)tenantId, dataSourceId, versionKey, withDefaultVersion != false, (Continuation<? super Pair<DataSourceConfig, AppSdkStorageConfig>>)$continuation);
                if (v0 == var13_9) {
                    return var13_9;
                }
                ** GOTO lbl29
            }
            case 1: {
                sdkVersion = (String)$continuation.L$3;
                osVersion = (String)$continuation.L$2;
                dataSourceId = (String)$continuation.L$1;
                this = (AhSdkService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                if ((v1 = (sdkStorageConfig = (AppSdkStorageConfig)((Pair)v0).component2())) == null) {
                    $this$getStorageConfig_u24lambda_u240 = this;
                    $i$a$-run-AhSdkService$getStorageConfig$2 = false;
                    $this$getStorageConfig_u24lambda_u240.logError("getStorageConfig", dataSourceId, osVersion, sdkVersion);
                    v1 = null;
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getStorageConfig$default(AhSdkService ahSdkService, String string, String string2, String string3, String string4, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 0x10) != 0) {
            bl = true;
        }
        return ahSdkService.getStorageConfig(string, string2, string3, string4, bl, (Continuation<? super AppSdkStorageConfig>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDiagnosticConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super AppSdkDiagnosticConfig> $completion) {
        if (!($completion instanceof getDiagnosticConfig.1)) ** GOTO lbl-1000
        var11_5 = $completion;
        if ((var11_5.label & -2147483648) != 0) {
            var11_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AhSdkService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDiagnosticConfig(null, null, null, (Continuation<? super AppSdkDiagnosticConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = currentServerVersion;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getById((String)tenantId, (String)dataSourceId, (Continuation)$continuation);
                if (v0 == var12_7) {
                    return var12_7;
                }
                ** GOTO lbl22
            }
            case 1: {
                currentServerVersion = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((v1 = (dataSourceConfig = (DataSourceConfig)v0)) == null || (v1 = v1.getCustomConfigs()) == null) {
                    return new AppSdkDiagnosticConfig(false, currentServerVersion);
                }
                customConfigs = v1;
                latestVersion = customConfigs.getOrDefault("newest_sdk_version", "1.0");
                currentVersion = customConfigs.getOrDefault("detected_sdk_version", "1.0");
                availableUpgrade = ModuleDescriptor.Version.parse(currentVersion).compareTo(ModuleDescriptor.Version.parse(latestVersion)) < 0;
                return new AppSdkDiagnosticConfig(availableUpgrade != false, currentServerVersion);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object refreshConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull MetaCAPIConfig var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof refreshConfig.1)) ** GOTO lbl-1000
        var13_5 = $completion;
        if ((var13_5.label & -2147483648) != 0) {
            var13_5.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ AhSdkService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.refreshConfig(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                versionKey = AhSdkService.DEFAULT_VERSION_KEY;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = capiConfig;
                $continuation.L$4 = versionKey;
                $continuation.label = 1;
                v0 = AhSdkService.getStorageConfigByVersion$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17$default(this, tenantId, dataSourceId, versionKey, false, (Continuation)$continuation, 8, null);
                if (v0 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl31
            }
            case 1: {
                versionKey = (String)$continuation.L$4;
                capiConfig = (MetaCAPIConfig)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhSdkService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                var6_9 = (Pair)v0;
                dataSourceConfig = (DataSourceConfig)var6_9.component1();
                sdkStorageConfig = (AppSdkStorageConfig)var6_9.component2();
                if (dataSourceConfig == null || sdkStorageConfig == null) {
                    this.logError("refreshConfig", dataSourceId, "default", "1.0");
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = capiConfig;
                $continuation.L$3 = versionKey;
                $continuation.L$4 = dataSourceConfig;
                $continuation.L$5 = sdkStorageConfig;
                $continuation.label = 2;
                v1 = this.ahSdkConfigHelper.reportAppLinkAutoSetup(capiConfig, sdkStorageConfig, (Continuation<? super Unit>)$continuation);
                if (v1 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl57
            }
            case 2: {
                sdkStorageConfig = (AppSdkStorageConfig)$continuation.L$5;
                dataSourceConfig = (DataSourceConfig)$continuation.L$4;
                versionKey = (String)$continuation.L$3;
                capiConfig = (MetaCAPIConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhSdkService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl57:
                // 2 sources

                v2 = capiConfig.getDestinationId();
                if (v2 == null) break;
                it = v2;
                $i$a$-let-AhSdkService$refreshConfig$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = versionKey;
                $continuation.L$3 = dataSourceConfig;
                $continuation.L$4 = sdkStorageConfig;
                $continuation.L$5 = null;
                $continuation.label = 3;
                v3 = this.ahSdkConfigHelper.loadSkanConversionBitsConfig(sdkStorageConfig, it, (Continuation<? super Boolean>)$continuation);
                if (v3 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl81
            }
            case 3: {
                $i$a$-let-AhSdkService$refreshConfig$2 = false;
                sdkStorageConfig = (AppSdkStorageConfig)$continuation.L$4;
                dataSourceConfig = (DataSourceConfig)$continuation.L$3;
                versionKey = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhSdkService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl81:
                // 2 sources

                if (((Boolean)v3).booleanValue()) {
                    stringifySdkConfig = this.toStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(sdkStorageConfig);
                    dataSourceConfig.getCustomConfigs().put(versionKey, stringifySdkConfig);
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.label = 4;
                    v4 = this.dataSourceDbDao.insert(tenantId, dataSourceConfig, (Continuation)$continuation);
                    if (v4 == var14_7) {
                        return var14_7;
                    }
                }
                break;
            }
            case 4: {
                $i$a$-let-AhSdkService$refreshConfig$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
                break;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    public final Object updateConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull AhSdkConfigUpdateVO var5_5, @Nullable MetaCAPIConfig var6_6, @NotNull Continuation<? super AhSdkConfigVO> $completion) {
        if (!($completion instanceof updateConfig.1)) ** GOTO lbl-1000
        var19_8 = $completion;
        if ((var19_8.label & -2147483648) != 0) {
            var19_8.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ AhSdkService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateConfig(null, null, null, null, null, null, (Continuation<? super AhSdkConfigVO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var20_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                versionKey = AhSdkService.Companion.toVersionKey((String)sdkVersion, (String)osVersion);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = updateConfig;
                $continuation.L$4 = capiConfig;
                $continuation.L$5 = versionKey;
                $continuation.label = 1;
                v0 = AhSdkService.getStorageConfigByVersion$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17$default(this, tenantId, dataSourceId, versionKey, false, (Continuation)$continuation, 8, null);
                if (v0 == var20_10) {
                    return var20_10;
                }
                ** GOTO lbl33
            }
            case 1: {
                versionKey = (String)$continuation.L$5;
                capiConfig = (MetaCAPIConfig)$continuation.L$4;
                updateConfig = (AhSdkConfigUpdateVO)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhSdkService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                var9_12 = (Pair)v0;
                dataSourceConfig = (DataSourceConfig)var9_12.component1();
                sdkStorageConfig = (AppSdkStorageConfig)var9_12.component2();
                if (dataSourceConfig == null) {
                    $i$a$-requireNotNull-AhSdkService$updateConfig$2 = false;
                    $i$a$-requireNotNull-AhSdkService$updateConfig$2 = "dataSourceConfig not found for dataSourceId: " + dataSourceId;
                    throw new IllegalArgumentException($i$a$-requireNotNull-AhSdkService$updateConfig$2.toString());
                }
                if (sdkStorageConfig == null) {
                    $i$a$-requireNotNull-AhSdkService$updateConfig$3 = false;
                    $i$a$-requireNotNull-AhSdkService$updateConfig$3 = "sdkStorageConfig not found for dataSourceId: " + dataSourceId + " and versionKey: " + versionKey;
                    throw new IllegalArgumentException($i$a$-requireNotNull-AhSdkService$updateConfig$3.toString());
                }
                v1 = capiConfig;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = updateConfig;
                $continuation.L$4 = capiConfig;
                $continuation.L$5 = versionKey;
                $continuation.L$6 = dataSourceConfig;
                $continuation.label = 2;
                v2 = this.ahSdkConfigHelper.toPersistenceEntity(sdkStorageConfig, updateConfig, v1 != null ? v1.getDestinationId() : null, (Continuation<? super AppSdkStorageConfig>)$continuation);
                if (v2 == var20_10) {
                    return var20_10;
                }
                ** GOTO lbl67
            }
            case 2: {
                dataSourceConfig = (DataSourceConfig)$continuation.L$6;
                versionKey = (String)$continuation.L$5;
                capiConfig = (MetaCAPIConfig)$continuation.L$4;
                updateConfig = (AhSdkConfigUpdateVO)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhSdkService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl67:
                // 2 sources

                updatedConfigEntity = (AppSdkStorageConfig)v2;
                stringifySdkConfig = this.toStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(updatedConfigEntity);
                dataSourceConfig.getCustomConfigs().put(versionKey, stringifySdkConfig);
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceId;
                $continuation.L$2 = updateConfig;
                $continuation.L$3 = capiConfig;
                $continuation.L$4 = dataSourceConfig;
                $continuation.L$5 = updatedConfigEntity;
                $continuation.L$6 = null;
                $continuation.label = 3;
                v3 = this.dataSourceDbDao.insert(tenantId, dataSourceConfig, (Continuation)$continuation);
                if (v3 == var20_10) {
                    return var20_10;
                }
                ** GOTO lbl92
            }
            case 3: {
                updatedConfigEntity = (AppSdkStorageConfig)$continuation.L$5;
                dataSourceConfig = (DataSourceConfig)$continuation.L$4;
                capiConfig = (MetaCAPIConfig)$continuation.L$3;
                updateConfig = (AhSdkConfigUpdateVO)$continuation.L$2;
                dataSourceId = (String)$continuation.L$1;
                this = (AhSdkService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl92:
                // 2 sources

                try {
                    v4 = updateConfig.isAppLinkAutoSetupEnabled();
                    if (v4 == null) break;
                    v4.booleanValue();
                    $i$a$-let-AhSdkService$updateConfig$4 = false;
                    v5 = capiConfig;
                    if (v5 == null) break;
                    it = v5;
                    $i$a$-let-AhSdkService$updateConfig$4$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = dataSourceId;
                    $continuation.L$2 = dataSourceConfig;
                    $continuation.L$3 = updatedConfigEntity;
                    $continuation.L$4 = null;
                    $continuation.L$5 = null;
                    $continuation.label = 4;
                    v6 = this.ahSdkConfigHelper.reportAppLinkAutoSetup(it, updatedConfigEntity, (Continuation<? super Unit>)$continuation);
                }
                catch (Throwable e) {
                    this.logger.warn((Function0)new Function0<Object>(dataSourceId, e){
                        final /* synthetic */ String $dataSourceId;
                        final /* synthetic */ Throwable $e;
                        {
                            this.$dataSourceId = $dataSourceId;
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to update Meta app link during source setup for " + this.$dataSourceId + " for " + this.$e.getMessage();
                        }
                    });
                    break;
                }
                v7 = v6;
                if (v6 != var20_10) break;
                return var20_10;
            }
            case 4: {
                $i$a$-let-AhSdkService$updateConfig$4 = false;
                $i$a$-let-AhSdkService$updateConfig$4$1 = false;
                updatedConfigEntity = (AppSdkStorageConfig)$continuation.L$3;
                dataSourceConfig = (DataSourceConfig)$continuation.L$2;
                dataSourceId = (String)$continuation.L$1;
                this = (AhSdkService)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)$result);
                    v7 = $result;
                    break;
                }
            }
        }
        detectedSdkVersion = (String)dataSourceConfig.getCustomConfigs().get("detected_sdk_version");
        return this.ahSdkConfigHelper.fromPersistenceEntity(updatedConfigEntity, dataSourceConfig.getId(), dataSourceConfig.getName(), detectedSdkVersion);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getStorageConfigByVersion$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, boolean var4_4, @NotNull Continuation<? super Pair<DataSourceConfig, AppSdkStorageConfig>> $completion) {
        if (!($completion instanceof getStorageConfigByVersion.1)) ** GOTO lbl-1000
        var13_6 = $completion;
        if ((var13_6.label & -2147483648) != 0) {
            var13_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ AhSdkService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getStorageConfigByVersion$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(null, null, null, false, (Continuation<? super Pair<DataSourceConfig, AppSdkStorageConfig>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = versionKey;
                $continuation.Z$0 = withDefaultVersion;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getById((String)tenantId, (String)dataSourceId, (Continuation)$continuation);
                if (v0 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl26
            }
            case 1: {
                withDefaultVersion = $continuation.Z$0;
                versionKey = (String)$continuation.L$1;
                this = (AhSdkService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                if ((v1 = (dataSourceConfig = (DataSourceConfig)v0)) == null || (v1 = v1.getCustomConfigs()) == null) {
                    return TuplesKt.to(null, null);
                }
                appCustomConfig = v1;
                v2 = (String)appCustomConfig.get(versionKey);
                if (v2 == null) {
                    v2 = withDefaultVersion != false ? (String)appCustomConfig.get(AhSdkService.DEFAULT_VERSION_KEY) : null;
                }
                v3 = versionSpecificAppConfig = v2;
                if (v3 != null) {
                    it = v3;
                    $i$a$-let-AhSdkService$getStorageConfigByVersion$sdkStorageConfig$1 = false;
                    v4 = this.fromStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(it);
                } else {
                    v4 = null;
                }
                sdkStorageConfig = v4;
                this.ahSdkConfigHelper.postConfigFetchProcess(sdkStorageConfig);
                return TuplesKt.to((Object)dataSourceConfig, (Object)sdkStorageConfig);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getStorageConfigByVersion$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17$default(AhSdkService ahSdkService, String string, String string2, String string3, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 8) != 0) {
            bl = true;
        }
        return ahSdkService.getStorageConfigByVersion$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(string, string2, string3, bl, (Continuation<? super Pair<DataSourceConfig, AppSdkStorageConfig>>)continuation);
    }

    private final void logError(String methodName, String dataSourceId, String osVersion, String sdkVersion) {
        this.logger.error((Function0)new Function0<Object>(methodName, dataSourceId, osVersion, sdkVersion){
            final /* synthetic */ String $methodName;
            final /* synthetic */ String $dataSourceId;
            final /* synthetic */ String $osVersion;
            final /* synthetic */ String $sdkVersion;
            {
                this.$methodName = $methodName;
                this.$dataSourceId = $dataSourceId;
                this.$osVersion = $osVersion;
                this.$sdkVersion = $sdkVersion;
                super(0);
            }

            public final Object invoke() {
                return "AHSDKManager [" + this.$methodName + "] AHSDKDataSourceConfig not found for [dataSourceId, osVersion, sdkVersion] => [" + this.$dataSourceId + ", " + this.$osVersion + ", " + this.$sdkVersion + "]";
            }
        });
    }

    @NotNull
    public final String toStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(@NotNull AppSdkStorageConfig config) {
        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
        String string = objectMapper.writeValueAsString((Object)config);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"writeValueAsString(...)");
        return string;
    }

    @NotNull
    public final AppSdkStorageConfig fromStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(@NotNull String configString) {
        Intrinsics.checkNotNullParameter((Object)configString, (String)"configString");
        Object object = objectMapper.readValue(configString, AppSdkStorageConfig.class);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"readValue(...)");
        return (AppSdkStorageConfig)object;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u000e\u0010\r\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService$Companion;", "", "()V", "DEFAULT_OS_VERSION", "", "DEFAULT_SDK_VERSION", "DEFAULT_VERSION_KEY", "getDEFAULT_VERSION_KEY", "()Ljava/lang/String;", "DETECTED_SDK_VERSION_KEY", "NEWEST_SDK_VERSION_KEY", "SOURCE_TYPE", "getSOURCE_TYPE", "VERSION_KEY_SPLITTER", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "toVersionKey", "sdkVersion", "osVersion", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getSOURCE_TYPE() {
            return SOURCE_TYPE;
        }

        @NotNull
        public final String getDEFAULT_VERSION_KEY() {
            return DEFAULT_VERSION_KEY;
        }

        @NotNull
        public final String toVersionKey(@NotNull String sdkVersion, @NotNull String osVersion) {
            Intrinsics.checkNotNullParameter((Object)sdkVersion, (String)"sdkVersion");
            Intrinsics.checkNotNullParameter((Object)osVersion, (String)"osVersion");
            return sdkVersion + AhSdkService.VERSION_KEY_SPLITTER + osVersion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

