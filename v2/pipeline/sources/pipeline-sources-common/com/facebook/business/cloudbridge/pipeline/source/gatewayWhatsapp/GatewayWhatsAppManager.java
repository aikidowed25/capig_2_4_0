/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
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
package com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp;

import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.GatewayWhatsAppManager;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.GatewayWhatsAppConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.KeywordItem;
import com.facebook.business.cloudbridge.pipeline.source.model.WhatsAppConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.WhatsAppKeywordConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0001 B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J>\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0010J \u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0000\u00a2\u0006\u0002\b\u0017J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002JL\u0010\u001b\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0086@\u00a2\u0006\u0002\u0010\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/GatewayWhatsAppManager;", "", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "(Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;)V", "logger", "Lmu/KLogger;", "createDataSource", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "tenantId", "", "dataSourceId", "dataSourceName", "verifyToken", "appSecret", "appId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchWhatsAppConfig", "Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/vos/GatewayWhatsAppConfigVO;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fromString", "Lcom/facebook/business/cloudbridge/pipeline/source/model/WhatsAppConfig;", "configString", "fromString$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "logError", "", "methodName", "updateConfig", "keywordList", "", "Lcom/facebook/business/cloudbridge/pipeline/source/model/WhatsAppKeywordConfig;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGatewayWhatsAppManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GatewayWhatsAppManager.kt\ncom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/GatewayWhatsAppManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n1#2:127\n1557#3:128\n1628#3,3:129\n1557#3:132\n1628#3,3:133\n*S KotlinDebug\n*F\n+ 1 GatewayWhatsAppManager.kt\ncom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/GatewayWhatsAppManager\n*L\n68#1:128\n68#1:129,3\n110#1:132\n110#1:133,3\n*E\n"})
public final class GatewayWhatsAppManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final KLogger logger;
    @NotNull
    public static final String DEFAULT_CONFIG_KEY = "default";
    @NotNull
    private static final String SOURCE_TYPE = DataSourceType.WHATSAPP_CLOUD_API.toString();
    @NotNull
    private static ObjectMapper objectMapper = new ObjectMapper();

    @Inject
    public GatewayWhatsAppManager(@NotNull DataSourceDbDao dataSourceDbDao) {
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        this.dataSourceDbDao = dataSourceDbDao;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createDataSource(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull String var5_5, @NotNull String var6_6, @NotNull Continuation<? super DataSourceConfig> $completion) {
        if (!($completion instanceof createDataSource.1)) ** GOTO lbl-1000
        var12_8 = $completion;
        if ((var12_8.label & -2147483648) != 0) {
            var12_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ GatewayWhatsAppManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createDataSource(null, null, null, null, null, null, (Continuation<? super DataSourceConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                whatsAppConfig = new WhatsAppConfig((String)verifyToken, (String)appSecret, (String)appId, null).toString();
                var10_12 = new Pair[]{TuplesKt.to((Object)"default", (Object)whatsAppConfig)};
                whatsAppConfigMap = MapsKt.mutableMapOf((Pair[])var10_12);
                newConfig = new DataSourceConfig((String)dataSourceId, (String)dataSourceName, GatewayWhatsAppManager.SOURCE_TYPE, true, whatsAppConfigMap);
                $continuation.L$0 = newConfig;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.insert((String)tenantId, newConfig, (Continuation)$continuation);
                if (v0 == var13_10) {
                    return var13_10;
                }
                ** GOTO lbl26
            }
            case 1: {
                newConfig = (DataSourceConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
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
    public final Object fetchWhatsAppConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super GatewayWhatsAppConfigVO> $completion) {
        if (!($completion instanceof fetchWhatsAppConfig.1)) ** GOTO lbl-1000
        var22_4 = $completion;
        if ((var22_4.label & -2147483648) != 0) {
            var22_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ GatewayWhatsAppManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchWhatsAppConfig(null, null, (Continuation<? super GatewayWhatsAppConfigVO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var28_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceId;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getById((String)tenantId, dataSourceId, (Continuation)$continuation);
                if (v0 == var28_6) {
                    return var28_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                dataSourceId = (String)$continuation.L$1;
                this = (GatewayWhatsAppManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((v1 = (dataSourceConfig = (DataSourceConfig)v0)) == null || (v1 = v1.getCustomConfigs()) == null) {
                    return null;
                }
                sourceConfig = v1;
                v2 = (String)sourceConfig.get("default");
                if (v2 != null) {
                    it = v2;
                    $i$a$-let-GatewayWhatsAppManager$fetchWhatsAppConfig$whatsAppConfig$1 = false;
                    v3 = this.fromString$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(it);
                } else {
                    v3 = whatsAppConfig = null;
                }
                if (whatsAppConfig == null) {
                    this.logError("fetchWhatsAppConfig", dataSourceId);
                    return null;
                }
                v4 = var2_2;
                v5 = whatsAppConfig.getVerifyToken();
                v6 = whatsAppConfig.getAppSecret();
                v7 = whatsAppConfig.getAppId();
                v8 = whatsAppConfig.getKeywordList();
                if (v8 != null) {
                    var7_14 = v8;
                    var19_15 = v7;
                    var18_16 = v6;
                    var17_17 = v5;
                    var16_18 = v4;
                    $i$f$map = false;
                    $i$a$-let-GatewayWhatsAppManager$fetchWhatsAppConfig$whatsAppConfig$1 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var14_23 = (WhatsAppKeywordConfig)item$iv$iv;
                        var20_25 = destination$iv$iv;
                        $i$a$-map-GatewayWhatsAppManager$fetchWhatsAppConfig$2 = false;
                        var20_25.add(new KeywordItem(item.getKeyword(), item.getEventName(), item.getCustomData()));
                    }
                    var20_25 = (List)destination$iv$iv;
                    v4 = var16_18;
                    v5 = var17_17;
                    v6 = var18_16;
                    v7 = var19_15;
                    v9 = var20_25;
                } else {
                    v9 = null;
                }
                var23_26 = v9;
                var24_27 = v7;
                var25_28 = v6;
                var26_29 = v5;
                var27_30 = v4;
                return new GatewayWhatsAppConfigVO(var27_30, var26_29, var25_28, var24_27, (List<KeywordItem>)var23_26);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateConfig(@NotNull String var1_1, @NotNull String var2_2, @Nullable String var3_3, @Nullable String var4_4, @Nullable String var5_5, @Nullable List<WhatsAppKeywordConfig> var6_6, @NotNull Continuation<? super GatewayWhatsAppConfigVO> $completion) {
        if (!($completion instanceof updateConfig.1)) ** GOTO lbl-1000
        var26_8 = $completion;
        if ((var26_8.label & -2147483648) != 0) {
            var26_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ GatewayWhatsAppManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateConfig(null, null, null, null, null, null, (Continuation<? super GatewayWhatsAppConfigVO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var32_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                newWhatsAppConfig = new WhatsAppConfig((String)verifyToken, (String)appSecret, (String)appId, (List<WhatsAppKeywordConfig>)keywordList);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = newWhatsAppConfig;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getById(tenantId, dataSourceId, (Continuation)$continuation);
                if (v0 == var32_10) {
                    return var32_10;
                }
                ** GOTO lbl29
            }
            case 1: {
                newWhatsAppConfig = (WhatsAppConfig)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (GatewayWhatsAppManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                if ((dataSourceConfig = (DataSourceConfig)v0) == null) {
                    $i$a$-requireNotNull-GatewayWhatsAppManager$updateConfig$2 = false;
                    $i$a$-requireNotNull-GatewayWhatsAppManager$updateConfig$2 = "dataSourceConfig not found for dataSourceId: " + dataSourceId;
                    throw new IllegalArgumentException($i$a$-requireNotNull-GatewayWhatsAppManager$updateConfig$2.toString());
                }
                v1 = (String)dataSourceConfig.getCustomConfigs().get("default");
                if (v1 == null) ** GOTO lbl41
                it = v1;
                $i$a$-let-GatewayWhatsAppManager$updateConfig$persistedConfig$1 = false;
                v2 = this.fromString$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(it);
                v1 = v2;
                if (v2 != null) ** GOTO lbl42
lbl41:
                // 2 sources

                v1 = newWhatsAppConfig;
lbl42:
                // 2 sources

                persistedConfig = v1;
                v3 = newWhatsAppConfig.getKeywordList();
                if (v3 != null) {
                    it = v3;
                    $i$a$-let-GatewayWhatsAppManager$updateConfig$3 = false;
                    persistedConfig.setKeywordList((List<WhatsAppKeywordConfig>)it);
                }
                v4 = newWhatsAppConfig.getVerifyToken();
                if (v4 != null) {
                    it = v4;
                    $i$a$-let-GatewayWhatsAppManager$updateConfig$4 = false;
                    persistedConfig.setVerifyToken((String)it);
                }
                v5 = newWhatsAppConfig.getAppSecret();
                if (v5 != null) {
                    it = v5;
                    $i$a$-let-GatewayWhatsAppManager$updateConfig$5 = false;
                    persistedConfig.setAppSecret((String)it);
                }
                v6 = newWhatsAppConfig.getAppId();
                if (v6 != null) {
                    it = v6;
                    $i$a$-let-GatewayWhatsAppManager$updateConfig$6 = false;
                    persistedConfig.setAppId((String)it);
                }
                dataSourceConfig.getCustomConfigs().put("default", persistedConfig.toString());
                $continuation.L$0 = dataSourceId;
                $continuation.L$1 = persistedConfig;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v7 = this.dataSourceDbDao.update(tenantId, dataSourceConfig, (Continuation)$continuation);
                if (v7 == var32_10) {
                    return var32_10;
                }
                ** GOTO lbl83
            }
            case 2: {
                persistedConfig = (WhatsAppConfig)$continuation.L$1;
                dataSourceId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl83:
                // 2 sources

                v8 = var2_2;
                v9 = persistedConfig.getVerifyToken();
                v10 = persistedConfig.getAppSecret();
                v11 = persistedConfig.getAppId();
                v12 = persistedConfig.getKeywordList();
                if (v12 != null) {
                    var11_26 = v12;
                    var23_27 = v11;
                    var22_28 = v10;
                    var21_29 = v9;
                    var20_30 = v8;
                    $i$f$map = false;
                    $i$a$-let-GatewayWhatsAppManager$updateConfig$6 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var18_34 = (WhatsAppKeywordConfig)item$iv$iv;
                        var24_36 = destination$iv$iv;
                        $i$a$-map-GatewayWhatsAppManager$updateConfig$7 = false;
                        var24_36.add(new KeywordItem(item.getKeyword(), item.getEventName(), item.getCustomData()));
                    }
                    var24_36 = (List)destination$iv$iv;
                    v8 = var20_30;
                    v9 = var21_29;
                    v10 = var22_28;
                    v11 = var23_27;
                    v13 = var24_36;
                } else {
                    v13 = null;
                }
                var27_37 = v13;
                var28_38 = v11;
                var29_39 = v10;
                var30_40 = v9;
                var31_41 = v8;
                return new GatewayWhatsAppConfigVO(var31_41, var30_40, var29_39, var28_38, (List<KeywordItem>)var27_37);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void logError(String methodName, String dataSourceId) {
        this.logger.error((Function0)new Function0<Object>(methodName, dataSourceId){
            final /* synthetic */ String $methodName;
            final /* synthetic */ String $dataSourceId;
            {
                this.$methodName = $methodName;
                this.$dataSourceId = $dataSourceId;
                super(0);
            }

            public final Object invoke() {
                return "GatewayWhatsAppManager [" + this.$methodName + "] GatewayWhatsAppConfig not found for [dataSourceId] => [" + this.$dataSourceId + "]";
            }
        });
    }

    @NotNull
    public final WhatsAppConfig fromString$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(@NotNull String configString) {
        Intrinsics.checkNotNullParameter((Object)configString, (String)"configString");
        Object object = objectMapper.readValue(configString, WhatsAppConfig.class);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"readValue(...)");
        return (WhatsAppConfig)object;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/GatewayWhatsAppManager$Companion;", "", "()V", "DEFAULT_CONFIG_KEY", "", "SOURCE_TYPE", "getSOURCE_TYPE", "()Ljava/lang/String;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getSOURCE_TYPE() {
            return SOURCE_TYPE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

