/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService
 *  com.facebook.business.audience.consumer.vos.AudienceConsumerVO
 *  com.facebook.business.audience.services.interfaces.AudienceService
 *  com.facebook.business.audience.vos.AudienceRuleVO
 *  com.facebook.business.audience.vos.CustomAudienceConsumerConfig
 *  com.facebook.business.audience.vos.MetaAudienceConsumerConfig
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth$AddAuthTo
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ClientCredentialsAuth
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination;

import com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService;
import com.facebook.business.audience.consumer.vos.AudienceConsumerVO;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.audience.vos.AudienceRuleVO;
import com.facebook.business.audience.vos.CustomAudienceConsumerConfig;
import com.facebook.business.audience.vos.MetaAudienceConsumerConfig;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.BasicAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.ClientCredentialsAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationAudienceStorageConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience.AudienceConsumerCustomConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience.AudienceConsumerMetaConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience.AudienceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f0\u000eJ\u0014\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000f0\u000eJ\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u000f0\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/AudienceQueries;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "dataDestinationManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;", "audienceService", "Lcom/facebook/business/audience/services/interfaces/AudienceService;", "audienceConsumerService", "Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;", "secretService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;Lcom/facebook/business/audience/services/interfaces/AudienceService;Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;)V", "getAudienceConsumerCustomConfig", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerCustomConfigDTO;", "getAudienceConsumerMetaConfig", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerMetaConfigDTO;", "getAudiences", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AudienceQueries {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final DataDestinationManager dataDestinationManager;
    @NotNull
    private final AudienceService audienceService;
    @NotNull
    private final AudienceConsumerService audienceConsumerService;
    @NotNull
    private final ClusterSecretService secretService;

    @Inject
    public AudienceQueries(@NotNull CloudBridgeScopes scopes, @NotNull DataDestinationManager dataDestinationManager, @NotNull AudienceService audienceService, @NotNull AudienceConsumerService audienceConsumerService, @NotNull ClusterSecretService secretService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)dataDestinationManager, (String)"dataDestinationManager");
        Intrinsics.checkNotNullParameter((Object)audienceService, (String)"audienceService");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerService, (String)"audienceConsumerService");
        Intrinsics.checkNotNullParameter((Object)secretService, (String)"secretService");
        this.scopes = scopes;
        this.dataDestinationManager = dataDestinationManager;
        this.audienceService = audienceService;
        this.audienceConsumerService = audienceConsumerService;
        this.secretService = secretService;
    }

    @NotNull
    public final DataFetcher<CompletionStage<List<AudienceDTO>>> getAudiences() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super List<? extends AudienceDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceQueries this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var36_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        var6_6 = inputAsMap.get("dataDestinationId");
                        Intrinsics.checkNotNull(var6_6, (String)"null cannot be cast to non-null type kotlin.String");
                        dataDestinationId = (String)var6_6;
                        v1 = AudienceQueries.access$getDataDestinationManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = env;
                        this.label = 1;
                        v2 = v1.getDataDestinationAudienceStorageConfig((String)var3_4, dataDestinationId, (Continuation<? super DataDestinationAudienceStorageConfigDTO>)((Continuation)this));
                        if (v2 == var36_2) {
                            return var36_2;
                        }
                        ** GOTO lbl25
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl25:
                        // 2 sources

                        audienceVOs = (storage = (DataDestinationAudienceStorageConfigDTO)v2) == null ? CollectionsKt.emptyList() : AudienceQueries.access$getAudienceService$p(this.this$0).getRulesByStoreId(storage.getStorageId());
                        shouldFetchConsumers = env.getSelectionSet().contains("consumers");
                        var9_10 = audienceVOs;
                        var10_11 = this.this$0;
                        $i$f$map = false;
                        var12_13 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var17_18 = (AudienceRuleVO)item$iv$iv;
                            var35_36 = destination$iv$iv;
                            $i$a$-map-AudienceQueries$getAudiences$1$1 = false;
                            if (shouldFetchConsumers) {
                                $this$mapNotNull$iv = audienceVO.getConsumerIds();
                                $i$f$mapNotNull = false;
                                var21_22 = $this$mapNotNull$iv;
                                destination$iv$iv = new ArrayList<E>();
                                $i$f$mapNotNullTo = false;
                                $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                                $i$f$forEach = false;
                                var26_27 = $this$forEach$iv$iv$iv.iterator();
                                while (var26_27.hasNext()) {
                                    element$iv$iv = element$iv$iv$iv = var26_27.next();
                                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                                    it = (String)element$iv$iv;
                                    $i$a$-mapNotNull-AudienceQueries$getAudiences$1$1$consumers$1 = false;
                                    if (AudienceQueries.access$getAudienceConsumerService$p(var10_11).getConsumerById(it) == null) continue;
                                    $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                                    destination$iv$iv.add(it$iv$iv);
                                }
                                v3 = (List)destination$iv$iv;
                            } else {
                                v3 = CollectionsKt.emptyList();
                            }
                            consumers = v3;
                            var35_36.add(AudienceDTO.Companion.fromAudienceRuleVO((AudienceRuleVO)audienceVO, consumers));
                        }
                        return (List)destination$iv$iv;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super List<AudienceDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<AudienceConsumerMetaConfigDTO>> getAudienceConsumerMetaConfig() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AudienceConsumerMetaConfigDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceQueries this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object2 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object2);
                        Map inputAsMap = (Map)object2;
                        V v = inputAsMap.get("audienceId");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String audienceId = (String)v;
                        V v2 = inputAsMap.get("consumerId");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        String consumerId = (String)v2;
                        AudienceConsumerVO consumer = AudienceQueries.access$getAudienceConsumerService$p(this.this$0).getConsumerById(consumerId);
                        if (consumer != null && !Intrinsics.areEqual((Object)consumer.getTenantId(), (Object)tenantId)) {
                            throw new BadRequestSGException("You are not authorized to view this resource.", null, 2, null);
                        }
                        MetaAudienceConsumerConfig consumerConfig = consumer == null ? null : (MetaAudienceConsumerConfig)AudienceQueries.access$getAudienceConsumerService$p(this.this$0).getConsumerConfig(audienceId, consumerId);
                        return consumerConfig == null ? null : AudienceConsumerMetaConfigDTO.Companion.create(consumerId, consumerConfig.getAdAccountId(), consumerConfig.getAccessToken());
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super AudienceConsumerMetaConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<AudienceConsumerCustomConfigDTO>> getAudienceConsumerCustomConfig() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AudienceConsumerCustomConfigDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceQueries this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var14_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        v1 = inputAsMap.get("audienceId");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                        audienceId = (String)v1;
                        var7_7 = inputAsMap.get("consumerId");
                        Intrinsics.checkNotNull(var7_7, (String)"null cannot be cast to non-null type kotlin.String");
                        consumerId = (String)var7_7;
                        consumer = AudienceQueries.access$getAudienceConsumerService$p(this.this$0).getConsumerById(consumerId);
                        if (consumer != null && !Intrinsics.areEqual((Object)consumer.getTenantId(), (Object)tenantId)) {
                            throw new BadRequestSGException("You are not authorized to view this resource.", null, 2, null);
                        }
                        v2 = consumerConfig = consumer == null ? null : (CustomAudienceConsumerConfig)AudienceQueries.access$getAudienceConsumerService$p(this.this$0).getConsumerConfig(audienceId, consumerId);
                        if (consumerConfig != null) ** GOTO lbl23
                        v3 = null;
                        ** GOTO lbl74
lbl23:
                        // 1 sources

                        authType = consumerConfig.getAuthType();
                        v4 = consumerConfig.getAddUserUrl();
                        v5 = consumerConfig.getAddUserHttpMethod().name();
                        Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"name(...)");
                        v6 = consumerConfig.getAddUserUrl();
                        v7 = consumerConfig.getDeleteUserHttpMethod().name();
                        Intrinsics.checkNotNullExpressionValue((Object)v7, (String)"name(...)");
                        config = AudienceConsumerCustomConfigDTO.Companion.create$default(AudienceConsumerCustomConfigDTO.Companion, consumerId, v4, v5, v6, v7, consumerConfig.getAddUserSchema(), consumerConfig.getDeleteUserSchema(), authType, null, null, null, 1792, null);
                        if (authType != AuthType.API_KEY) ** GOTO lbl36
                        apiKeyAuth = (ApiKeyAuth)ConversionKt.readConfig((Map)consumerConfig.getAuthConfig(), (String)ApiKeyAuth.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(ApiKeyAuth.class));
                        if (apiKeyAuth != null) {
                            config.setApiKeyAuth(new com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.ApiKeyAuth(apiKeyAuth.getName(), apiKeyAuth.getValue(), ApiKeyAuth.AddAuthTo.valueOf((String)apiKeyAuth.getAddTo())));
                        }
                        ** GOTO lbl73
lbl36:
                        // 1 sources

                        if (authType != AuthType.BASIC) ** GOTO lbl41
                        basicAuth = (com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth)ConversionKt.readConfig((Map)consumerConfig.getAuthConfig(), (String)com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth.class));
                        if (basicAuth != null) {
                            config.setBasicAuth(new BasicAuth(basicAuth.getCredentials()));
                        }
                        ** GOTO lbl73
lbl41:
                        // 1 sources

                        if (authType != AuthType.CLIENT_CREDENTIALS || (clientCredentialsAuth = (com.facebook.business.cloudbridge.storage.config.dataobjects.ClientCredentialsAuth)ConversionKt.readConfig((Map)consumerConfig.getAuthConfig(), (String)com.facebook.business.cloudbridge.storage.config.dataobjects.ClientCredentialsAuth.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(com.facebook.business.cloudbridge.storage.config.dataobjects.ClientCredentialsAuth.class))) == null) ** GOTO lbl73
                        this.L$0 = consumerId;
                        this.L$1 = config;
                        this.L$2 = clientCredentialsAuth;
                        this.label = 1;
                        v8 = AudienceQueries.access$getSecretService$p(this.this$0).getSecretValue(consumerId, "client-id", (Continuation)this);
                        if (v8 == var14_2) {
                            return var14_2;
                        }
                        ** GOTO lbl56
                    }
                    case 1: {
                        clientCredentialsAuth = (com.facebook.business.cloudbridge.storage.config.dataobjects.ClientCredentialsAuth)this.L$2;
                        config = (AudienceConsumerCustomConfigDTO)this.L$1;
                        consumerId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
lbl56:
                        // 2 sources

                        clientId = (String)v8;
                        this.L$0 = config;
                        this.L$1 = clientCredentialsAuth;
                        this.L$2 = clientId;
                        this.label = 2;
                        v9 = AudienceQueries.access$getSecretService$p(this.this$0).getSecretValue(consumerId, "client-secret", (Continuation)this);
                        if (v9 == var14_2) {
                            return var14_2;
                        }
                        ** GOTO lbl71
                    }
                    case 2: {
                        clientId = (String)this.L$2;
                        clientCredentialsAuth = (com.facebook.business.cloudbridge.storage.config.dataobjects.ClientCredentialsAuth)this.L$1;
                        config = (AudienceConsumerCustomConfigDTO)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
lbl71:
                        // 2 sources

                        clientSecret = (String)v9;
                        config.setClientCredentialsAuth(new ClientCredentialsAuth(clientCredentialsAuth.getAuthEndpoint(), HttpMethod.valueOf((String)clientCredentialsAuth.getHttpMethod()), clientId, clientSecret));
lbl73:
                        // 4 sources

                        v3 = config;
lbl74:
                        // 2 sources

                        return v3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super AudienceConsumerCustomConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ DataDestinationManager access$getDataDestinationManager$p(AudienceQueries $this) {
        return $this.dataDestinationManager;
    }

    public static final /* synthetic */ AudienceService access$getAudienceService$p(AudienceQueries $this) {
        return $this.audienceService;
    }

    public static final /* synthetic */ AudienceConsumerService access$getAudienceConsumerService$p(AudienceQueries $this) {
        return $this.audienceConsumerService;
    }

    public static final /* synthetic */ ClusterSecretService access$getSecretService$p(AudienceQueries $this) {
        return $this.secretService;
    }
}

