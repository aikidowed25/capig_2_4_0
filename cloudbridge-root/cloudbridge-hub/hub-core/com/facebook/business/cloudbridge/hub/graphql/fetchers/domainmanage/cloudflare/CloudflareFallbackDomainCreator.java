/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.ConversionKt
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType
 *  com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.ConversionKt;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType;
import com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareFallbackDomainCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareStepResponse;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareStepResult;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.FallbackOriginResponse;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStatusTypes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStep;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStepStatus;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareFallbackDomainCreator;", "", "cloudflareClient", "Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "createFallbackDomain", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareStepResult;", "token", "", "zoneId", "domain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFallbackOrigin", "Lcom/facebook/business/cloudbridge/cloudflare/models/CloudflareResponse;", "fallbackDomainPresent", "", "getCreateFallbackDomainStep", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStepStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFallbackOriginRelativeApiUrl", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareFallbackDomainCreator {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudflareClient cloudflareClient;
    @NotNull
    private final ObjectMapper objectMapper;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CloudflareFallbackDomainCreator(@NotNull CloudflareClient cloudflareClient, @Named(value="ConfiguredObjectMapper") @NotNull ObjectMapper objectMapper, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)cloudflareClient, (String)"cloudflareClient");
        Intrinsics.checkNotNullParameter((Object)objectMapper, (String)"objectMapper");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.cloudflareClient = cloudflareClient;
        this.objectMapper = objectMapper;
        this.configDao = configDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createFallbackDomain(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super CloudflareStepResult> $completion) {
        if (!($completion instanceof createFallbackDomain.1)) ** GOTO lbl-1000
        var11_5 = $completion;
        if ((var11_5.label & -2147483648) != 0) {
            var11_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareFallbackDomainCreator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createFallbackDomain(null, null, null, (Continuation<? super CloudflareStepResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                requestBody = StringsKt.trimIndent((String)("\n        {\n            \"origin\": \"" + (String)domain + "\"\n        }\n        "));
                response = this.cloudflareClient.executeRequest(this.getFallbackOriginRelativeApiUrl((String)zoneId), var1_1, RequestType.PUT, requestBody);
                responseBody = response.getBody();
                cloudflareStepResponse = (CloudflareStepResponse)ConversionKt.toClass((CloudflareResponse)response, (ObjectMapper)this.objectMapper, CloudflareStepResponse.class);
                if (!cloudflareStepResponse.getSuccess()) break;
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)createFallbackDomain.2.INSTANCE, (Continuation)$continuation);
                if (v0 == var12_7) {
                    return var12_7;
                }
                ** GOTO lbl25
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                v1 = new CloudflareStepResult("SUCCESS", "");
                ** GOTO lbl40
            }
        }
        $continuation.L$0 = responseBody;
        $continuation.label = 2;
        v2 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)createFallbackDomain.3.INSTANCE, (Continuation)$continuation);
        if (v2 == var12_7) {
            return var12_7;
        }
        ** GOTO lbl37
        {
            case 2: {
                responseBody = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl37:
                // 2 sources

                message = "Could not create DNS records. Response body: " + responseBody;
                CloudflareFallbackDomainCreator.logger.error((Function0)new Function0<Object>(message){
                    final /* synthetic */ String $message;
                    {
                        this.$message = $message;
                        super(0);
                    }

                    public final Object invoke() {
                        return this.$message;
                    }
                });
                v1 = new CloudflareStepResult("FALLBACK_DOMAIN_NOT_CREATED", message);
lbl40:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCreateFallbackDomainStep(@NotNull Continuation<? super SetupDomainStepStatus> $completion) {
        if (!($completion instanceof getCreateFallbackDomainStep.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareFallbackDomainCreator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCreateFallbackDomainStep((Continuation<? super SetupDomainStepStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                createFallbackDomainStep = new SetupDomainStepStatus(SetupDomainStep.CREATE_FALLBACK_DOMAIN, null, null, 6, null);
                $continuation.L$0 = this;
                $continuation.L$1 = createFallbackDomainStep;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl25
            }
            case 1: {
                createFallbackDomainStep = (SetupDomainStepStatus)$continuation.L$1;
                this = (CloudflareFallbackDomainCreator)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                cloudflareConfig = (CloudflareConfig)v0;
                try {
                    if (this.fallbackDomainPresent(cloudflareConfig.getToken(), cloudflareConfig.getZoneId())) {
                        v1 = SetupDomainStatusTypes.SUCCESS;
                    } else if (cloudflareConfig.getFallbackDomainCreationFailed()) {
                        createFallbackDomainStep.setMessage("Please make sure you have enabled Cloudflare for SaaS by following the instructions in https://developers.cloudflare.com/cloudflare-for-platforms/cloudflare-for-saas/start/enable/");
                        v1 = SetupDomainStatusTypes.FAILED;
                    } else {
                        v1 = createFallbackDomainStep.getStatus();
                    }
                    createFallbackDomainStep.setStatus(v1);
                }
                catch (Exception var4_7) {
                    createFallbackDomainStep.setStatus(SetupDomainStatusTypes.STATUS_NOT_AVAILABLE);
                    createFallbackDomainStep.setMessage("Could not get the status of fallback domain creation. Cloudflare might be down. Please try after some time.");
                }
                return createFallbackDomainStep;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final CloudflareResponse deleteFallbackOrigin(@NotNull String token, @NotNull String zoneId) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        String apiUrl = this.getFallbackOriginRelativeApiUrl(zoneId);
        return CloudflareClient.executeRequest$default((CloudflareClient)this.cloudflareClient, (String)apiUrl, (String)token, (RequestType)RequestType.DELETE, null, (int)8, null);
    }

    public final boolean fallbackDomainPresent(@NotNull String token, @NotNull String zoneId) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        String apiUrl = this.getFallbackOriginRelativeApiUrl(zoneId);
        FallbackOriginResponse fallbackOriginResponse = (FallbackOriginResponse)ConversionKt.toClass((CloudflareResponse)CloudflareClient.executeRequest$default((CloudflareClient)this.cloudflareClient, (String)apiUrl, (String)token, (RequestType)RequestType.GET, null, (int)8, null), (ObjectMapper)this.objectMapper, FallbackOriginResponse.class);
        return fallbackOriginResponse.getResult() == null ? false : !StringsKt.isBlank((CharSequence)fallbackOriginResponse.getResult().getOrigin());
    }

    private final String getFallbackOriginRelativeApiUrl(String zoneId) {
        return zoneId + "/custom_hostnames/fallback_origin";
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareFallbackDomainCreator$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

