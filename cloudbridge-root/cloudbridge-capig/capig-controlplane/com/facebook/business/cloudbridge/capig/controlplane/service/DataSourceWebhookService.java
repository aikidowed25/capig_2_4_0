/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.jinja.Jinja
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.vos.GenericWebhookConfigVO
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.GatewayWhatsAppManager
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.GatewayWhatsAppConfigVO
 *  com.facebook.business.cloudbridge.pipeline.source.model.WhatsAppKeywordConfig
 *  com.fasterxml.jackson.databind.Module
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  com.fasterxml.jackson.module.kotlin.KotlinModule$Builder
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
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.service;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.GatewayWhatsAppDataSourceConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.WebhookSchemaValidationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceWebhookService;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.jinja.Jinja;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.vos.GenericWebhookConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.GatewayWhatsAppManager;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.GatewayWhatsAppConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.model.WhatsAppKeywordConfig;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ8\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0015J*\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceWebhookService;", "", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "gatewayWhatsAppManager", "Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/GatewayWhatsAppManager;", "genericWebhookManager", "Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/GenericWebhookManager;", "jinja", "Lcom/facebook/business/cloudbridge/jinja/Jinja;", "(Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/GatewayWhatsAppManager;Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/GenericWebhookManager;Lcom/facebook/business/cloudbridge/jinja/Jinja;)V", "logger", "Lmu/KLogger;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "kotlin.jvm.PlatformType", "updateGatewayWebhookConfigForSource", "", "", "tenantId", "input", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateGatewayWhatsAppConfigForSource", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GatewayWhatsAppDataSourceConfigDTO;", "validateWebhookSchema", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/WebhookSchemaValidationDTO;", "schema", "userJsonData", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataSourceWebhookService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSourceWebhookService.kt\ncom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceWebhookService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,211:1\n1#2:212\n1557#3:213\n1628#3,3:214\n1557#3:217\n1628#3,3:218\n126#4:221\n153#4,3:222\n*S KotlinDebug\n*F\n+ 1 DataSourceWebhookService.kt\ncom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceWebhookService\n*L\n68#1:213\n68#1:214,3\n69#1:217\n69#1:218,3\n178#1:221\n178#1:222,3\n*E\n"})
public final class DataSourceWebhookService {
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final GatewayWhatsAppManager gatewayWhatsAppManager;
    @NotNull
    private final GenericWebhookManager genericWebhookManager;
    @NotNull
    private final Jinja jinja;
    @NotNull
    private final KLogger logger;
    private final ObjectMapper objectMapper;

    @Inject
    public DataSourceWebhookService(@NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull GatewayWhatsAppManager gatewayWhatsAppManager, @NotNull GenericWebhookManager genericWebhookManager, @NotNull Jinja jinja) {
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)gatewayWhatsAppManager, (String)"gatewayWhatsAppManager");
        Intrinsics.checkNotNullParameter((Object)genericWebhookManager, (String)"genericWebhookManager");
        Intrinsics.checkNotNullParameter((Object)jinja, (String)"jinja");
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.gatewayWhatsAppManager = gatewayWhatsAppManager;
        this.genericWebhookManager = genericWebhookManager;
        this.jinja = jinja;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        this.objectMapper = new ObjectMapper().registerModule((Module)new KotlinModule.Builder().build());
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateGatewayWhatsAppConfigForSource(@NotNull String var1_1, @NotNull Map<String, ? extends Object> var2_2, @NotNull Continuation<? super GatewayWhatsAppDataSourceConfigDTO> $completion) {
        if (!($completion instanceof updateGatewayWhatsAppConfigForSource.1)) ** GOTO lbl-1000
        var21_4 = $completion;
        if ((var21_4.label & -2147483648) != 0) {
            var21_4.label -= -2147483648;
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
                final /* synthetic */ DataSourceWebhookService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateGatewayWhatsAppConfigForSource(null, null, (Continuation<? super GatewayWhatsAppDataSourceConfigDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var22_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                dataSourceId = String.valueOf(input.get("dataSourceId"));
                v0 = input.get("verifyToken");
                verifyToken = v0 != null ? v0.toString() : null;
                v1 = input.get("appSecret");
                appSecret = v1 != null ? v1.toString() : null;
                v2 = input.get("appId");
                appId = v2 != null ? v2.toString() : null;
                v3 = input.get("keywordList");
                if (v3 != null) {
                    it = v3;
                    $i$a$-let-DataSourceWebhookService$updateGatewayWhatsAppConfigForSource$keywordList$1 = false;
                    v4 = (List)it;
                } else {
                    v4 = null;
                }
                var9_15 = keywordList = v4;
                if (var9_15 != null) {
                    $this$map$iv = var9_15;
                    $i$f$map = false;
                    var12_16 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    var15_19 = $this$mapTo$iv$iv.iterator();
                    while (var15_19.hasNext()) {
                        var17_21 = item$iv$iv = var15_19.next();
                        var19_23 = destination$iv$iv;
                        $i$a$-map-DataSourceWebhookService$updateGatewayWhatsAppConfigForSource$2 = false;
                        Intrinsics.checkNotNull((Object)it, (String)"null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                        var19_23.add((Map)it);
                    }
                    $this$map$iv = (List)destination$iv$iv;
                    $i$f$map = false;
                    $this$mapTo$iv$iv = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        it = (Map)item$iv$iv;
                        var19_23 = destination$iv$iv;
                        $i$a$-map-DataSourceWebhookService$updateGatewayWhatsAppConfigForSource$3 = false;
                        v5 = it.get("keyword");
                        v6 = it.get("eventName");
                        v7 = it.get("customData");
                        var19_23.add(new WhatsAppKeywordConfig(v5 != null ? v5.toString() : null, v6 != null ? v6.toString() : null, v7 != null ? v7.toString() : null));
                    }
                    v8 = (List)destination$iv$iv;
                } else {
                    v8 = null;
                }
                keywordList = v8;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = verifyToken;
                $continuation.L$4 = appSecret;
                $continuation.L$5 = appId;
                $continuation.L$6 = keywordList;
                $continuation.label = 1;
                v9 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                ** if (v9 != var22_6) goto lbl77
lbl76:
                // 1 sources

                return var22_6;
lbl77:
                // 1 sources

                ** GOTO lbl90
            }
            case 1: {
                keywordList = (List)$continuation.L$6;
                appId = (String)$continuation.L$5;
                appSecret = (String)$continuation.L$4;
                verifyToken = (String)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceWebhookService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl90:
                // 2 sources

                if (!((Boolean)v9).booleanValue()) {
                    throw new NotFoundSGException("Endpoint is not supported", null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.label = 2;
                v10 = this.gatewayWhatsAppManager.updateConfig(var1_1, dataSourceId, verifyToken, appSecret, appId, keywordList, (Continuation)$continuation);
                ** if (v10 != var22_6) goto lbl103
lbl102:
                // 1 sources

                return var22_6;
lbl103:
                // 1 sources

                ** GOTO lbl110
            }
            case 2: {
                this = (DataSourceWebhookService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v10 = $result;
lbl110:
                    // 2 sources

                    configVO = (GatewayWhatsAppConfigVO)v10;
                    return GatewayWhatsAppDataSourceConfigDTO.Companion.fromVO(configVO);
                }
                catch (Exception e) {
                    errorMessage = "Error updating the WhatsAppConfig. " + e.getMessage();
                    this.logger.error((Throwable)e, (Function0)new Function0<Object>(errorMessage){
                        final /* synthetic */ String $errorMessage;
                        {
                            this.$errorMessage = $errorMessage;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$errorMessage;
                        }
                    });
                    throw new BadRequestSGException(errorMessage, (Throwable)e);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateGatewayWebhookConfigForSource(@NotNull String var1_1, @NotNull Map<String, ? extends Object> var2_2, @NotNull Continuation<? super Map<String, ? extends Object>> $completion) {
        if (!($completion instanceof updateGatewayWebhookConfigForSource.1)) ** GOTO lbl-1000
        var16_4 = $completion;
        if ((var16_4.label & -2147483648) != 0) {
            var16_4.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceWebhookService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateGatewayWebhookConfigForSource(null, null, (Continuation<? super Map<String, ? extends Object>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                dataSourceId = String.valueOf(input.get("dataSourceId"));
                v0 = input.get("webhookName");
                webhookName = v0 != null ? v0.toString() : null;
                v1 = input.get("webhookUrl");
                webhookUrl = v1 != null ? v1.toString() : null;
                isActive = (Boolean)input.get("isActive");
                v2 = input.get("template");
                template = v2 != null ? v2.toString() : null;
                v3 = input.get("authenticationType");
                authenticationType = v3 != null ? v3.toString() : null;
                v4 = input.get("apiKeyAuth");
                if (v4 == null) ** GOTO lbl31
                value = v4;
                $i$a$-let-DataSourceWebhookService$updateGatewayWebhookConfigForSource$apiKeyAuthInput$1 = false;
                if (value instanceof Map) {
                    v5 = (Map)value;
                } else {
                    this.logger.warn((Function0)new Function0<Object>(value){
                        final /* synthetic */ Object $value;
                        {
                            this.$value = $value;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Invalid apiKeyAuth input type: " + Reflection.getOrCreateKotlinClass(this.$value.getClass()).getSimpleName();
                        }
                    });
                    throw new BadRequestSGException("Invalid authentication configuration format", null, 2, null);
lbl31:
                    // 1 sources

                    v5 = null;
                }
                apiKeyAuthInput = v5;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = webhookName;
                $continuation.L$4 = webhookUrl;
                $continuation.L$5 = isActive;
                $continuation.L$6 = template;
                $continuation.L$7 = authenticationType;
                $continuation.L$8 = apiKeyAuthInput;
                $continuation.label = 1;
                v6 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v6 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl59
            }
            case 1: {
                apiKeyAuthInput = (Map)$continuation.L$8;
                authenticationType = (String)$continuation.L$7;
                template = (String)$continuation.L$6;
                isActive = (Boolean)$continuation.L$5;
                webhookUrl = (String)$continuation.L$4;
                webhookName = (String)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceWebhookService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl59:
                // 2 sources

                if (!((Boolean)v6).booleanValue()) {
                    throw new NotFoundSGException("Endpoint is not supported", null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceId;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.label = 2;
                v7 = this.genericWebhookManager.updateConfig(var1_1, dataSourceId, webhookName, webhookUrl, isActive, template, authenticationType, apiKeyAuthInput, (Continuation)$continuation);
                ** if (v7 != var17_6) goto lbl76
lbl75:
                // 1 sources

                return var17_6;
lbl76:
                // 1 sources

                ** GOTO lbl84
            }
            case 2: {
                dataSourceId = (String)$continuation.L$1;
                this = (DataSourceWebhookService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v7 = $result;
lbl84:
                    // 2 sources

                    configVO = (GenericWebhookConfigVO)v7;
                    this.logger.info((Function0)new Function0<Object>(dataSourceId){
                        final /* synthetic */ String $dataSourceId;
                        {
                            this.$dataSourceId = $dataSourceId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Successfully saved webhook config for dataSourceId: " + this.$dataSourceId;
                        }
                    });
                    var12_18 = new Pair[]{TuplesKt.to((Object)"dataSourceId", (Object)configVO.getDataSourceId()), TuplesKt.to((Object)"webhookName", (Object)configVO.getWebhookName()), TuplesKt.to((Object)"webhookUrl", (Object)configVO.getWebhookUrl()), TuplesKt.to((Object)"isActive", (Object)configVO.isActive()), TuplesKt.to((Object)"template", (Object)configVO.getTemplate()), TuplesKt.to((Object)"authenticationType", (Object)configVO.getAuthenticationType()), TuplesKt.to((Object)"apiKeyAuth", (Object)configVO.getApiKeyAuth())};
                    return MapsKt.mapOf((Pair[])var12_18);
                }
                catch (Exception e) {
                    errorMessage = "Error updating the WebhookConfig. " + e.getMessage();
                    throw new BadRequestSGException(errorMessage, (Throwable)e);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object validateWebhookSchema(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super WebhookSchemaValidationDTO> $completion) {
        if (!($completion instanceof validateWebhookSchema.1)) ** GOTO lbl-1000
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
                final /* synthetic */ DataSourceWebhookService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.validateWebhookSchema(null, null, (Continuation<? super WebhookSchemaValidationDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var20_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = schema;
                $continuation.L$2 = userJsonData;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v0 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                userJsonData = (String)$continuation.L$2;
                schema = (String)$continuation.L$1;
                this = (DataSourceWebhookService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new NotFoundSGException("Endpoint is not supported", null, 2, null);
                }
                try {
                    userJsonDataMap = (Map)this.objectMapper.readValue(userJsonData, Map.class);
                    Intrinsics.checkNotNull((Object)userJsonDataMap);
                    $this$map$iv = userJsonDataMap;
                    $i$f$map = false;
                    var8_13 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>($this$map$iv.size());
                    $i$f$mapTo = false;
                    var11_17 = $this$mapTo$iv$iv.entrySet().iterator();
                    while (var11_17.hasNext()) {
                        var13_19 = item$iv$iv = var11_17.next();
                        var17_23 = destination$iv$iv;
                        $i$a$-map-DataSourceWebhookService$validateWebhookSchema$contextList$1 = false;
                        key = var13_19.getKey();
                        value = var13_19.getValue();
                        var17_23.add(TuplesKt.to((Object)String.valueOf(key), value));
                    }
                    contextList = (List)destination$iv$iv;
                    try {
                        $i$f$map = this.jinja.render(schema, contextList);
                    }
                    catch (Exception e) {
                        return new WebhookSchemaValidationDTO(null, "Template rendering failed: " + e.getMessage());
                    }
                    renderedPayload = $i$f$map;
                    try {
                        jsonNode = this.objectMapper.readTree(renderedPayload);
                        if (!jsonNode.isObject() && !jsonNode.isArray()) {
                            return new WebhookSchemaValidationDTO(null, "Template must produce a valid JSON object or array");
                        }
                    }
                    catch (Exception e) {
                        return new WebhookSchemaValidationDTO(null, "Template produced invalid JSON: " + e.getMessage());
                    }
                    return new WebhookSchemaValidationDTO(renderedPayload, null);
                }
                catch (Exception ex) {
                    return new WebhookSchemaValidationDTO(null, "Template validation failed: " + ex.getMessage());
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

