/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$IntRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.DelayKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook;

import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.vos.GenericWebhookConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.model.ApiKeyAuth;
import com.facebook.business.cloudbridge.pipeline.source.model.WebhookAuthenticationType;
import com.facebook.business.cloudbridge.pipeline.source.model.WebhookConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0001$B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006JT\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0086@\u00a2\u0006\u0002\u0010\u0014J \u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fH\u0000\u00a2\u0006\u0002\b\u001bJ\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002Jf\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\f2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\"H\u0086@\u00a2\u0006\u0002\u0010#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/GenericWebhookManager;", "", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "encryptionService", "Lcom/facebook/business/cloudbridge/infra/core/impl/db/ClusterEncryptionService;", "(Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lcom/facebook/business/cloudbridge/infra/core/impl/db/ClusterEncryptionService;)V", "logger", "Lmu/KLogger;", "createDataSource", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "tenantId", "", "dataSourceId", "dataSourceName", "webhookName", "webhookUrl", "isActive", "", "template", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchWebhookConfig", "Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/vos/GenericWebhookConfigVO;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fromString", "Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookConfig;", "configString", "fromString$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "logError", "", "methodName", "updateConfig", "authenticationType", "apiKeyAuthInput", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGenericWebhookManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericWebhookManager.kt\ncom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/GenericWebhookManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
public final class GenericWebhookManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final ClusterEncryptionService encryptionService;
    @NotNull
    private final KLogger logger;
    @NotNull
    private static final ObjectMapper objectMapper = new ObjectMapper();
    @NotNull
    public static final String DEFAULT_CONFIG_KEY = "default";
    @NotNull
    public static final String SOURCE_TYPE = "WEBHOOK";

    @Inject
    public GenericWebhookManager(@NotNull DataSourceDbDao dataSourceDbDao, @NotNull ClusterEncryptionService encryptionService) {
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)encryptionService, (String)"encryptionService");
        this.dataSourceDbDao = dataSourceDbDao;
        this.encryptionService = encryptionService;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createDataSource(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @Nullable String var4_4, @Nullable String var5_5, boolean var6_6, @Nullable String var7_7, @NotNull Continuation<? super DataSourceConfig> $completion) {
        if (!($completion instanceof createDataSource.1)) ** GOTO lbl-1000
        var13_9 = $completion;
        if ((var13_9.label & -2147483648) != 0) {
            var13_9.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ GenericWebhookManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createDataSource(null, null, null, null, null, false, null, (Continuation<? super DataSourceConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this.logger.debug((Function0)new Function0<Object>(dataSourceId, (String)dataSourceName){
                    final /* synthetic */ String $dataSourceId;
                    final /* synthetic */ String $dataSourceName;
                    {
                        this.$dataSourceId = $dataSourceId;
                        this.$dataSourceName = $dataSourceName;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Creating webhook data source with ID=" + this.$dataSourceId + ", name=" + this.$dataSourceName;
                    }
                });
                webhookConfig = new WebhookConfig((String)webhookName, (String)webhookUrl, Boxing.boxBoolean((boolean)(isActive != false)), (String)template, null, null, 48, null).toString();
                var11_13 = new Pair[]{TuplesKt.to((Object)"default", (Object)webhookConfig)};
                webhookConfigMap = MapsKt.mutableMapOf((Pair[])var11_13);
                newConfig = new DataSourceConfig(dataSourceId, var3_3, "WEBHOOK", true, webhookConfigMap);
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceId;
                $continuation.L$2 = newConfig;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.insert((String)tenantId, newConfig, (Continuation)$continuation);
                if (v0 == var14_11) {
                    return var14_11;
                }
                ** GOTO lbl31
            }
            case 1: {
                newConfig = (DataSourceConfig)$continuation.L$2;
                dataSourceId = (String)$continuation.L$1;
                this = (GenericWebhookManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                this.logger.debug((Function0)new Function0<Object>(dataSourceId){
                    final /* synthetic */ String $dataSourceId;
                    {
                        this.$dataSourceId = $dataSourceId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Successfully created webhook data source with ID=" + this.$dataSourceId;
                    }
                });
                return newConfig;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object createDataSource$default(GenericWebhookManager genericWebhookManager, String string, String string2, String string3, String string4, String string5, boolean bl, String string6, Continuation continuation, int n, Object object) {
        if ((n & 8) != 0) {
            string4 = null;
        }
        if ((n & 0x10) != 0) {
            string5 = null;
        }
        if ((n & 0x20) != 0) {
            bl = true;
        }
        if ((n & 0x40) != 0) {
            string6 = null;
        }
        return genericWebhookManager.createDataSource(string, string2, string3, string4, string5, bl, string6, (Continuation<? super DataSourceConfig>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateConfig(@NotNull String var1_1, @NotNull String var2_2, @Nullable String var3_3, @Nullable String var4_4, @Nullable Boolean var5_5, @Nullable String var6_6, @Nullable String var7_7, @Nullable Map<String, ? extends Object> var8_8, @NotNull Continuation<? super GenericWebhookConfigVO> $completion) {
        block33: {
            block32: {
                block31: {
                    block29: {
                        block30: {
                            if (!($completion instanceof updateConfig.1)) ** GOTO lbl-1000
                            var22_10 = $completion;
                            if ((var22_10.label & -2147483648) != 0) {
                                var22_10.label -= -2147483648;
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
                                    Object L$8;
                                    int I$0;
                                    /* synthetic */ Object result;
                                    final /* synthetic */ GenericWebhookManager this$0;
                                    int label;
                                    {
                                        this.this$0 = this$0;
                                        super($completion);
                                    }

                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object $result) {
                                        this.result = $result;
                                        this.label |= Integer.MIN_VALUE;
                                        return this.this$0.updateConfig(null, null, null, null, null, null, null, null, (Continuation<? super GenericWebhookConfigVO>)((Continuation)this));
                                    }
                                };
                            }
                            $result = $continuation.result;
                            var23_12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch ($continuation.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    this.logger.debug((Function0)new Function0<Object>(dataSourceId, tenantId){
                                        final /* synthetic */ String $dataSourceId;
                                        final /* synthetic */ String $tenantId;
                                        {
                                            this.$dataSourceId = $dataSourceId;
                                            this.$tenantId = $tenantId;
                                            super(0);
                                        }

                                        public final Object invoke() {
                                            return "Updating webhook config for dataSourceId=" + this.$dataSourceId + ", tenantId=" + this.$tenantId;
                                        }
                                    });
                                    this.logger.debug((Function0)new Function0<Object>(template){
                                        final /* synthetic */ String $template;
                                        {
                                            this.$template = $template;
                                            super(0);
                                        }

                                        public final Object invoke() {
                                            String string = this.$template;
                                            String string2 = this.$template;
                                            return "Template received: " + (string != null ? StringsKt.take((String)string, (int)100) : null) + ((string2 != null ? string2.length() : 0) > 100 ? "..." : "");
                                        }
                                    });
                                    v0 = authenticationType;
                                    if (v0 != null) {
                                        it = v0;
                                        $i$a$-let-GenericWebhookManager$updateConfig$authType$1 = false;
                                        try {
                                            var14_17 = WebhookAuthenticationType.valueOf((String)it);
                                        }
                                        catch (IllegalArgumentException var15_20) {
                                            this.logger.warn((Function0)new Function0<Object>((String)it){
                                                final /* synthetic */ String $it;
                                                {
                                                    this.$it = $it;
                                                    super(0);
                                                }

                                                public final Object invoke() {
                                                    return "Invalid authentication type: " + this.$it + ", defaulting to NO_AUTH";
                                                }
                                            });
                                            var14_17 = WebhookAuthenticationType.NO_AUTH;
                                        }
                                        v1 = var14_17;
                                    } else {
                                        v1 = null;
                                    }
                                    authType = v1;
                                    v2 = apiKeyAuthInput;
                                    if (v2 == null) break block29;
                                    authInput = v2;
                                    $i$a$-let-GenericWebhookManager$updateConfig$apiKeyAuth$1 = false;
                                    v3 = authInput.get("headerValue");
                                    v4 = headerValue = v3 != null ? v3.toString() : null;
                                    if (v4 == null) break;
                                    it = v4;
                                    $i$a$-let-GenericWebhookManager$updateConfig$apiKeyAuth$1$encryptedHeaderValue$1 = false;
                                    $continuation.L$0 = this;
                                    $continuation.L$1 = tenantId;
                                    $continuation.L$2 = dataSourceId;
                                    $continuation.L$3 = webhookName;
                                    $continuation.L$4 = webhookUrl;
                                    $continuation.L$5 = isActive;
                                    $continuation.L$6 = template;
                                    $continuation.L$7 = authType;
                                    $continuation.L$8 = authInput;
                                    $continuation.label = 1;
                                    v5 = this.encryptionService.encrypt(it, (Continuation)$continuation);
                                    if (v5 == var23_12) {
                                        return var23_12;
                                    }
                                    ** GOTO lbl68
                                }
                                case 1: {
                                    $i$a$-let-GenericWebhookManager$updateConfig$apiKeyAuth$1 = false;
                                    $i$a$-let-GenericWebhookManager$updateConfig$apiKeyAuth$1$encryptedHeaderValue$1 = false;
                                    authInput = (Map)$continuation.L$8;
                                    authType = (WebhookAuthenticationType)$continuation.L$7;
                                    template = (String)$continuation.L$6;
                                    isActive = (Boolean)$continuation.L$5;
                                    webhookUrl = (String)$continuation.L$4;
                                    webhookName = (String)$continuation.L$3;
                                    dataSourceId = (String)$continuation.L$2;
                                    tenantId = (String)$continuation.L$1;
                                    this = (GenericWebhookManager)$continuation.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v5 = $result;
lbl68:
                                    // 2 sources

                                    v6 = (String)v5;
                                    break block30;
                                }
                            }
                            v6 = null;
                        }
                        encryptedHeaderValue = v6;
                        v7 = authInput.get("headerName");
                        v8 = new ApiKeyAuth(v7 != null ? v7.toString() : null, encryptedHeaderValue);
                        break block31;
                    }
                    v8 = null;
                }
                apiKeyAuth = v8;
                newWebhookConfig = new WebhookConfig(webhookName, webhookUrl, isActive, template, authType, apiKeyAuth);
                dataSourceConfig = null;
                maxRetries = 3;
                retryCount = new Ref.IntRef();
lbl86:
                // 5 sources

                while (dataSourceConfig == null && retryCount.element < maxRetries) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = dataSourceId;
                    $continuation.L$3 = newWebhookConfig;
                    $continuation.L$4 = retryCount;
                    $continuation.L$5 = null;
                    $continuation.L$6 = null;
                    $continuation.L$7 = null;
                    $continuation.L$8 = null;
                    $continuation.I$0 = maxRetries;
                    $continuation.label = 2;
                    v9 = this.dataSourceDbDao.getById(tenantId, dataSourceId, (Continuation)$continuation);
                    if (v9 == var23_12) {
                        return var23_12;
                    }
                    ** GOTO lbl112
                }
                {
                    break;
                    case 2: {
                        maxRetries = $continuation.I$0;
                        retryCount = (Ref.IntRef)$continuation.L$4;
                        newWebhookConfig = (WebhookConfig)$continuation.L$3;
                        dataSourceId = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (GenericWebhookManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
lbl112:
                        // 2 sources

                        if ((dataSourceConfig = (DataSourceConfig)v9) != null) ** GOTO lbl86
                        headerValue = retryCount.element;
                        retryCount.element = headerValue + 1;
                        this.logger.debug((Function0)new Function0<Object>(retryCount, maxRetries){
                            final /* synthetic */ Ref.IntRef $retryCount;
                            final /* synthetic */ int $maxRetries;
                            {
                                this.$retryCount = $retryCount;
                                this.$maxRetries = $maxRetries;
                                super(0);
                            }

                            public final Object invoke() {
                                return "DataSourceConfig not found, retry attempt " + this.$retryCount.element + " of " + this.$maxRetries;
                            }
                        });
                        if (retryCount.element >= maxRetries) ** GOTO lbl86
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = dataSourceId;
                        $continuation.L$3 = newWebhookConfig;
                        $continuation.L$4 = dataSourceConfig;
                        $continuation.L$5 = retryCount;
                        $continuation.I$0 = maxRetries;
                        $continuation.label = 3;
                        v10 = DelayKt.delay((long)500L, (Continuation)$continuation);
                        if (v10 != var23_12) ** GOTO lbl86
                        return var23_12;
                    }
                    case 3: {
                        maxRetries = $continuation.I$0;
                        retryCount = (Ref.IntRef)$continuation.L$5;
                        dataSourceConfig = (DataSourceConfig)$continuation.L$4;
                        newWebhookConfig = (WebhookConfig)$continuation.L$3;
                        dataSourceId = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (GenericWebhookManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
                        ** GOTO lbl86
                    }
                }
                if (dataSourceConfig == null) {
                    $i$a$-requireNotNull-GenericWebhookManager$updateConfig$5 = false;
                    $i$a$-requireNotNull-GenericWebhookManager$updateConfig$5 = "dataSourceConfig not found for dataSourceId: " + dataSourceId + " after " + maxRetries + " retry attempts";
                    throw new IllegalArgumentException($i$a$-requireNotNull-GenericWebhookManager$updateConfig$5.toString());
                }
                v11 = (String)dataSourceConfig.getCustomConfigs().get("default");
                if (v11 == null) break block32;
                it = v11;
                $i$a$-let-GenericWebhookManager$updateConfig$persistedConfig$1 = false;
                v12 = this.fromString$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(it);
                v11 = v12;
                if (v12 != null) break block33;
            }
            v11 = newWebhookConfig;
        }
        persistedConfig = v11;
        this.logger.debug((Function0)new Function0<Object>((WebhookConfig)persistedConfig){
            final /* synthetic */ WebhookConfig $persistedConfig;
            {
                this.$persistedConfig = $persistedConfig;
                super(0);
            }

            public final Object invoke() {
                return "Previous persisted config: " + this.$persistedConfig;
            }
        });
        v13 = newWebhookConfig.getWebhookName();
        if (v13 != null) {
            it = v13;
            $i$a$-let-GenericWebhookManager$updateConfig$7 = false;
            persistedConfig.setWebhookName(it);
        }
        v14 = newWebhookConfig.getWebhookUrl();
        if (v14 != null) {
            it = v14;
            $i$a$-let-GenericWebhookManager$updateConfig$8 = false;
            persistedConfig.setWebhookUrl(it);
        }
        v15 = newWebhookConfig.isActive();
        if (v15 != null) {
            it = v15;
            $i$a$-let-GenericWebhookManager$updateConfig$9 = false;
            persistedConfig.setActive(Boxing.boxBoolean((boolean)(it != false)));
        }
        v16 = newWebhookConfig.getTemplate();
        if (v16 != null) {
            it = v16;
            $i$a$-let-GenericWebhookManager$updateConfig$10 = false;
            persistedConfig.setTemplate(it);
            this.logger.debug((Function0)new Function0<Object>(it){
                final /* synthetic */ String $it;
                {
                    this.$it = $it;
                    super(0);
                }

                public final Object invoke() {
                    return "Setting template in persisted config: " + StringsKt.take((String)this.$it, (int)100) + (this.$it.length() > 100 ? "..." : "");
                }
            });
        }
        v17 = newWebhookConfig.getAuthenticationType();
        if (v17 != null) {
            it = v17;
            $i$a$-let-GenericWebhookManager$updateConfig$11 = false;
            persistedConfig.setAuthenticationType(it);
        }
        v18 = newWebhookConfig.getApiKeyAuth();
        if (v18 != null) {
            it = v18;
            $i$a$-let-GenericWebhookManager$updateConfig$12 = false;
            persistedConfig.setApiKeyAuth(it);
        }
        dataSourceConfig.getCustomConfigs().put("default", persistedConfig.toString());
        this.logger.debug((Function0)new Function0<Object>((WebhookConfig)persistedConfig){
            final /* synthetic */ WebhookConfig $persistedConfig;
            {
                this.$persistedConfig = $persistedConfig;
                super(0);
            }

            public final Object invoke() {
                return "Saving updated config to DB: " + StringsKt.take((String)this.$persistedConfig.toString(), (int)100) + (this.$persistedConfig.toString().length() > 100 ? "..." : "");
            }
        });
        $continuation.L$0 = dataSourceId;
        $continuation.L$1 = persistedConfig;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.L$7 = null;
        $continuation.L$8 = null;
        $continuation.label = 4;
        v19 = this.dataSourceDbDao.update(tenantId, dataSourceConfig, (Continuation)$continuation);
        if (v19 == var23_12) {
            return var23_12;
        }
        ** GOTO lbl216
        {
            case 4: {
                persistedConfig = (WebhookConfig)$continuation.L$1;
                dataSourceId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v19 = $result;
lbl216:
                // 2 sources

                return new GenericWebhookConfigVO(dataSourceId, persistedConfig.getWebhookName(), persistedConfig.getWebhookUrl(), persistedConfig.isActive(), persistedConfig.getTemplate(), persistedConfig.getAuthenticationType(), persistedConfig.getApiKeyAuth());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object fetchWebhookConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super GenericWebhookConfigVO> $completion) {
        if (!($completion instanceof fetchWebhookConfig.1)) ** GOTO lbl-1000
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
                final /* synthetic */ GenericWebhookManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchWebhookConfig(null, null, (Continuation<? super GenericWebhookConfigVO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this.logger.debug((Function0)new Function0<Object>(dataSourceId, tenantId){
                    final /* synthetic */ String $dataSourceId;
                    final /* synthetic */ String $tenantId;
                    {
                        this.$dataSourceId = $dataSourceId;
                        this.$tenantId = $tenantId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Fetching webhook config for dataSourceId=" + this.$dataSourceId + ", tenantId=" + this.$tenantId;
                    }
                });
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getById(tenantId, dataSourceId, (Continuation)$continuation);
                if (v0 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl27
            }
            case 1: {
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (GenericWebhookManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                if ((v1 = (DataSourceConfig)v0) == null || (v1 = v1.getCustomConfigs()) == null || (v1 = (String)v1.get("default")) == null) {
                    this.logger.error("Webhook config not found for dataSourceId=" + dataSourceId + ", tenantId=" + tenantId);
                    $i$a$-let-GenericWebhookManager$fetchWebhookConfig$webhookConfigString$1 = false;
                    return null;
                }
                webhookConfigString = v1;
                this.logger.debug((Function0)new Function0<Object>((String)webhookConfigString){
                    final /* synthetic */ String $webhookConfigString;
                    {
                        this.$webhookConfigString = $webhookConfigString;
                        super(0);
                    }

                    public final Object invoke() {
                        return "WebhookConfig string: " + this.$webhookConfigString;
                    }
                });
                try {
                    var6_9 = this.fromString$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17((String)webhookConfigString);
                }
                catch (Exception e) {
                    this.logger.error((Throwable)e, (Function0)new Function0<Object>(dataSourceId, tenantId){
                        final /* synthetic */ String $dataSourceId;
                        final /* synthetic */ String $tenantId;
                        {
                            this.$dataSourceId = $dataSourceId;
                            this.$tenantId = $tenantId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to deserialize WebhookConfig for dataSourceId=" + this.$dataSourceId + ", tenantId=" + this.$tenantId;
                        }
                    });
                    return null;
                }
                webhookConfig = var6_9;
                this.logger.debug((Function0)new Function0<Object>(webhookConfig){
                    final /* synthetic */ WebhookConfig $webhookConfig;
                    {
                        this.$webhookConfig = $webhookConfig;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Deserialized WebhookConfig: " + this.$webhookConfig;
                    }
                });
                return new GenericWebhookConfigVO(dataSourceId, webhookConfig.getWebhookName(), webhookConfig.getWebhookUrl(), webhookConfig.isActive(), webhookConfig.getTemplate(), webhookConfig.getAuthenticationType(), webhookConfig.getApiKeyAuth());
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
                return "GenericWebhookManager [" + this.$methodName + "] GatewayWebhookConfig not found for [dataSourceId] => [" + this.$dataSourceId + "]";
            }
        });
    }

    @NotNull
    public final WebhookConfig fromString$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(@NotNull String configString) {
        Intrinsics.checkNotNullParameter((Object)configString, (String)"configString");
        Object object = objectMapper.readValue(configString, WebhookConfig.class);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"readValue(...)");
        return (WebhookConfig)object;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/GenericWebhookManager$Companion;", "", "()V", "DEFAULT_CONFIG_KEY", "", "SOURCE_TYPE", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

