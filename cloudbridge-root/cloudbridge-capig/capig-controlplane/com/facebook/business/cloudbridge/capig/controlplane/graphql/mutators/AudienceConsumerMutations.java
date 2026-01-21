/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.client.AudienceConsumerApiResponse
 *  com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService
 *  com.facebook.business.audience.consumer.vos.AudienceConsumerTypeVO
 *  com.facebook.business.audience.consumer.vos.AudienceConsumerVO
 *  com.facebook.business.audience.consumer.vos.AudienceOperationType
 *  com.facebook.business.audience.consumer.vos.ConsumerJobSourceTypeVO
 *  com.facebook.business.audience.consumer.vos.CustomPublisherStatusConfig
 *  com.facebook.business.audience.services.interfaces.AudienceService
 *  com.facebook.business.audience.services.interfaces.AudienceStoreService
 *  com.facebook.business.audience.vos.AudienceConsumerConfig
 *  com.facebook.business.audience.vos.AudienceRecordVO
 *  com.facebook.business.audience.vos.CustomAudienceConsumerConfig
 *  com.facebook.business.audience.vos.MetaAudienceConsumerConfig
 *  com.facebook.business.capig.common.vertx.IpAddressKt
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth$AddAuthTo
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.http.HttpMethod
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.audience.consumer.client.AudienceConsumerApiResponse;
import com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService;
import com.facebook.business.audience.consumer.vos.AudienceConsumerTypeVO;
import com.facebook.business.audience.consumer.vos.AudienceConsumerVO;
import com.facebook.business.audience.consumer.vos.AudienceOperationType;
import com.facebook.business.audience.consumer.vos.ConsumerJobSourceTypeVO;
import com.facebook.business.audience.consumer.vos.CustomPublisherStatusConfig;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.audience.services.interfaces.AudienceStoreService;
import com.facebook.business.audience.vos.AudienceConsumerConfig;
import com.facebook.business.audience.vos.AudienceRecordVO;
import com.facebook.business.audience.vos.CustomAudienceConsumerConfig;
import com.facebook.business.audience.vos.MetaAudienceConsumerConfig;
import com.facebook.business.capig.common.vertx.IpAddressKt;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.BasicAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.ClientCredentialsAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience.AudienceConsumerCustomConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience.AudienceConsumerMetaConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience.AudienceConsumerTestConnectionDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience.AudienceSchemaValidationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AudienceConsumerMutations;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.util.AuthUtil;
import com.facebook.business.cloudbridge.capig.controlplane.utils.PluginUtilKt;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.http.HttpMethod;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00ba\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00150\u0012H\u0002J>\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00162\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015H\u0082@\u00a2\u0006\u0002\u0010\u001cJ*\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010\u001b\u001a\u00020\u0016H\u0082@\u00a2\u0006\u0002\u0010\u001fJ\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0!J\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\"0!J \u0010%\u001a\u0004\u0018\u00010&2\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015H\u0002J \u0010(\u001a\u0004\u0018\u00010)2\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015H\u0002JN\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00182\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/H\u0082@\u00a2\u0006\u0002\u00100J \u00101\u001a\u0004\u0018\u00010-2\u0014\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015H\u0002J \u00103\u001a\u0004\u0018\u0001042\u0014\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015H\u0002J \u00105\u001a\u0004\u0018\u00010/2\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015H\u0002J\u001c\u00107\u001a\u0002082\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015H\u0002J\u0012\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\"0!J\u0012\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\"0!J\u0012\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0\"0!J\u0012\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\"0!J\u0012\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\"0!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006C"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AudienceConsumerMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "audienceConsumerService", "Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;", "secretService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "audienceService", "Lcom/facebook/business/audience/services/interfaces/AudienceService;", "audienceStoreService", "Lcom/facebook/business/audience/services/interfaces/AudienceStoreService;", "webRequestScreener", "Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/audience/services/interfaces/AudienceService;Lcom/facebook/business/audience/services/interfaces/AudienceStoreService;Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;)V", "audienceRecordsFromMap", "", "Lcom/facebook/business/audience/vos/AudienceRecordVO;", "input", "", "", "buildAuthConfig", "", "authType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "consumerId", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildCustomAudienceConsumerConfig", "Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAudienceConsumer", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerVO;", "deleteAudienceConsumer", "getApiKeyAuth", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ApiKeyAuth;", "apiKeyAuthInput", "getApiKeyAuthGraphQL", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ApiKeyAuth;", "getAudienceAuthConfigMap", "apiKeyAuth", "basicAuth", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BasicAuth;", "clientCredentialsAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ClientCredentialsAuth;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ApiKeyAuth;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BasicAuth;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ClientCredentialsAuth;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBasicAuth", "basicAuthInput", "getBasicAuthGraphQL", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/BasicAuth;", "getClientCredentialsAuth", "clientCredentialsAuthInput", "publisherConfigFromMap", "Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;", "testAudienceConsumerConnection", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerTestConnectionDTO;", "triggerAudiencePush", "", "updateAudienceConsumerCustomConfig", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerCustomConfigDTO;", "updateAudienceConsumerMetaConfig", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerMetaConfigDTO;", "validateSchema", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceSchemaValidationDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceConsumerMutations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceConsumerMutations.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AudienceConsumerMutations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,524:1\n1557#2:525\n1628#2,3:526\n*S KotlinDebug\n*F\n+ 1 AudienceConsumerMutations.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AudienceConsumerMutations\n*L\n370#1:525\n370#1:526,3\n*E\n"})
public final class AudienceConsumerMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AudienceConsumerService audienceConsumerService;
    @NotNull
    private final ClusterSecretService secretService;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AudienceService audienceService;
    @NotNull
    private final AudienceStoreService audienceStoreService;
    @NotNull
    private final WebRequestScreener webRequestScreener;

    @Inject
    public AudienceConsumerMutations(@NotNull CloudBridgeScopes scopes, @NotNull AudienceConsumerService audienceConsumerService, @NotNull ClusterSecretService secretService, @NotNull ConfigDao configDao, @NotNull AudienceService audienceService, @NotNull AudienceStoreService audienceStoreService, @NotNull WebRequestScreener webRequestScreener) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerService, (String)"audienceConsumerService");
        Intrinsics.checkNotNullParameter((Object)secretService, (String)"secretService");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)audienceService, (String)"audienceService");
        Intrinsics.checkNotNullParameter((Object)audienceStoreService, (String)"audienceStoreService");
        Intrinsics.checkNotNullParameter((Object)webRequestScreener, (String)"webRequestScreener");
        this.scopes = scopes;
        this.audienceConsumerService = audienceConsumerService;
        this.secretService = secretService;
        this.configDao = configDao;
        this.audienceService = audienceService;
        this.audienceStoreService = audienceStoreService;
        this.webRequestScreener = webRequestScreener;
    }

    @NotNull
    public final DataFetcher<CompletionStage<AudienceConsumerVO>> createAudienceConsumer() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AudienceConsumerVO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceConsumerMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var9_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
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
                        ruleId = (String)v1;
                        v2 = inputAsMap.get("consumerName");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        name = (String)v2;
                        var8_8 = inputAsMap.get("type");
                        Intrinsics.checkNotNull(var8_8, (String)"null cannot be cast to non-null type kotlin.String");
                        type = AudienceConsumerTypeVO.valueOf((String)((String)var8_8));
                        if (type != AudienceConsumerTypeVO.META) ** GOTO lbl38
                        this.L$0 = tenantId;
                        this.L$1 = ruleId;
                        this.L$2 = name;
                        this.L$3 = type;
                        this.label = 1;
                        v3 = PluginUtilKt.isMetaDfcaPluginEnabled(AudienceConsumerMutations.access$getConfigDao$p(this.this$0), (Continuation<? super Boolean>)((Continuation)this));
                        if (v3 == var9_2) {
                            return var9_2;
                        }
                        ** GOTO lbl36
                    }
                    case 1: {
                        type = (AudienceConsumerTypeVO)this.L$3;
                        name = (String)this.L$2;
                        ruleId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl36:
                        // 2 sources

                        if (!((Boolean)v3).booleanValue()) {
                            throw new BadRequestSGException("Cannot create Audience Consumer when Meta Custom Audiences API plugin is not enabled", null, 2, null);
                        }
lbl38:
                        // 3 sources

                        v4 = AudienceConsumerMutations.access$getAudienceService$p(this.this$0);
                        v5 = AudienceConsumerMutations.access$getAudienceStoreService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        AuthUtil.validateByRuleId(v4, v5, ruleId, tenantId);
                        consumerVO = AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0).createConsumer(tenantId, name, type);
                        this.L$0 = consumerVO;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 2;
                        v6 = AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0).addRule(ruleId, consumerVO.getId(), (Continuation)this);
                        if (v6 == var9_2) {
                            return var9_2;
                        }
                        ** GOTO lbl56
                    }
                    case 2: {
                        consumerVO = (AudienceConsumerVO)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl56:
                        // 2 sources

                        v7 = AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0).getConsumerById(consumerVO.getId());
                        Intrinsics.checkNotNull((Object)v7);
                        return v7;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super AudienceConsumerVO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<AudienceConsumerMetaConfigDTO>> updateAudienceConsumerMetaConfig() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AudienceConsumerMetaConfigDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceConsumerMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var10_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        v1 = inputAsMap.get("consumerId");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                        consumerId = (String)v1;
                        v2 = inputAsMap.get("audienceId");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        audienceRuleId = (String)v2;
                        v3 = inputAsMap.get("adAccountId");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                        adAccountId = (String)v3;
                        var9_9 = inputAsMap.get("accessToken");
                        Intrinsics.checkNotNull(var9_9, (String)"null cannot be cast to non-null type kotlin.String");
                        accessToken = (String)var9_9;
                        v4 = AudienceConsumerMutations.access$getAudienceService$p(this.this$0);
                        v5 = AudienceConsumerMutations.access$getAudienceStoreService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        AuthUtil.validateByRuleId(v4, v5, audienceRuleId, tenantId);
                        audienceConsumerConfig = new MetaAudienceConsumerConfig(accessToken, adAccountId, null);
                        if (!AuthUtil.validateConsumerTenantId(consumerId, AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0), (String)var3_4)) ** GOTO lbl43
                        this.L$0 = consumerId;
                        this.L$1 = adAccountId;
                        this.L$2 = accessToken;
                        this.label = 1;
                        v6 = AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0).setupConsumer(audienceRuleId, consumerId, (AudienceConsumerConfig)audienceConsumerConfig, (Continuation)this);
                        if (v6 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl42
                    }
                    case 1: {
                        accessToken = (String)this.L$2;
                        adAccountId = (String)this.L$1;
                        consumerId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl42:
                        // 2 sources

                        if (((Boolean)v6).booleanValue()) ** GOTO lbl44
lbl43:
                        // 2 sources

                        throw new BadRequestSGException("You are not authorized to update this resource.", null, 2, null);
lbl44:
                        // 1 sources

                        return AudienceConsumerMetaConfigDTO.Companion.create(consumerId, adAccountId, accessToken);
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
    public final DataFetcher<CompletionStage<AudienceConsumerCustomConfigDTO>> updateAudienceConsumerCustomConfig() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AudienceConsumerCustomConfigDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceConsumerMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var10_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        v1 = inputAsMap.get("consumerId");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                        consumerId = (String)v1;
                        v2 = inputAsMap.get("audienceId");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        audienceRuleId = (String)v2;
                        this.L$0 = tenantId;
                        this.L$1 = inputAsMap;
                        this.L$2 = consumerId;
                        this.L$3 = audienceRuleId;
                        this.label = 1;
                        v3 = AudienceConsumerMutations.access$buildCustomAudienceConsumerConfig(this.this$0, inputAsMap, consumerId, (Continuation)this);
                        if (v3 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl32
                    }
                    case 1: {
                        audienceRuleId = (String)this.L$3;
                        consumerId = (String)this.L$2;
                        inputAsMap = (Map)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl32:
                        // 2 sources

                        audienceConsumerConfig = (CustomAudienceConsumerConfig)v3;
                        v4 = AudienceConsumerMutations.access$getAudienceService$p(this.this$0);
                        v5 = AudienceConsumerMutations.access$getAudienceStoreService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        AuthUtil.validateByRuleId(v4, v5, audienceRuleId, tenantId);
                        if (!AuthUtil.validateConsumerTenantId(consumerId, AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0), (String)var3_4)) ** GOTO lbl54
                        this.L$0 = inputAsMap;
                        this.L$1 = consumerId;
                        this.L$2 = audienceConsumerConfig;
                        this.L$3 = null;
                        this.label = 2;
                        v6 = AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0).setupConsumer(audienceRuleId, consumerId, (AudienceConsumerConfig)audienceConsumerConfig, (Continuation)this);
                        if (v6 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl53
                    }
                    case 2: {
                        audienceConsumerConfig = (CustomAudienceConsumerConfig)this.L$2;
                        consumerId = (String)this.L$1;
                        inputAsMap = (Map)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl53:
                        // 2 sources

                        if (((Boolean)v6).booleanValue()) ** GOTO lbl55
lbl54:
                        // 2 sources

                        throw new BadRequestSGException("You are not authorized to update this resource", null, 2, null);
lbl55:
                        // 1 sources

                        v7 = audienceConsumerConfig.getAddUserUrl();
                        v8 = audienceConsumerConfig.getAddUserHttpMethod().toString();
                        Intrinsics.checkNotNullExpressionValue((Object)v8, (String)"toString(...)");
                        v9 = audienceConsumerConfig.getDeleteUserUrl();
                        v10 = audienceConsumerConfig.getDeleteUserHttpMethod().toString();
                        Intrinsics.checkNotNullExpressionValue((Object)v10, (String)"toString(...)");
                        consumerCustomConfig = AudienceConsumerCustomConfigDTO.Companion.create$default(AudienceConsumerCustomConfigDTO.Companion, consumerId, v7, v8, v9, v10, audienceConsumerConfig.getAddUserSchema(), audienceConsumerConfig.getDeleteUserSchema(), audienceConsumerConfig.getAuthType(), null, null, null, 1792, null);
                        if (inputAsMap.get("apiKeyAuth") != null) {
                            apiKeyAuth = AudienceConsumerMutations.access$getApiKeyAuthGraphQL(this.this$0, (Map)inputAsMap.get("apiKeyAuth"));
                            consumerCustomConfig.setApiKeyAuth(apiKeyAuth);
                        }
                        if (inputAsMap.get("basicAuth") != null) {
                            basicAuth = AudienceConsumerMutations.access$getBasicAuthGraphQL(this.this$0, (Map)inputAsMap.get("basicAuth"));
                            consumerCustomConfig.setBasicAuth(basicAuth);
                        }
                        if (inputAsMap.get("clientCredentialsAuth") != null) {
                            clientCredentialsAuth = AudienceConsumerMutations.access$getClientCredentialsAuth(this.this$0, (Map)inputAsMap.get("clientCredentialsAuth"));
                            consumerCustomConfig.setClientCredentialsAuth(clientCredentialsAuth);
                        }
                        return consumerCustomConfig;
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

    @NotNull
    public final DataFetcher<CompletionStage<String>> deleteAudienceConsumer() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super String>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceConsumerMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        AudienceConsumerVO consumer;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object2 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object2);
                        Map inputAsMap = (Map)object2;
                        V v = inputAsMap.get("id");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String consumerId = (String)v;
                        AudienceConsumerVO audienceConsumerVO = consumer = AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0).getConsumerById(consumerId);
                        if (!Intrinsics.areEqual((Object)(audienceConsumerVO != null ? audienceConsumerVO.getTenantId() : null), (Object)tenantId)) {
                            throw new BadRequestSGException("You are not authorized to delete this resource.", null, 2, null);
                        }
                        if (consumer != null) {
                            AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0).deleteConsumerById(consumerId);
                        }
                        return consumerId;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super String> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> triggerAudiencePush() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceConsumerMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var3_4;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        Map inputAsMap = (Map)object3;
                        String consumerId = (String)inputAsMap.get("consumerId");
                        if (consumerId == null) throw new BadRequestSGException("You are not authorized to push on this resource.", null, 2, null);
                        AudienceConsumerService audienceConsumerService = AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        if (!AuthUtil.validateConsumerTenantId(consumerId, audienceConsumerService, tenantId)) {
                            throw new BadRequestSGException("You are not authorized to push on this resource.", null, 2, null);
                        }
                        this.label = 1;
                        Object object4 = AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0).triggerConsumerJob((String)var3_4, consumerId, ConsumerJobSourceTypeVO.MANUAL, (Continuation)this);
                        if (object4 != object2) return Boxing.boxBoolean((boolean)true);
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return Boxing.boxBoolean((boolean)true);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<AudienceSchemaValidationDTO>> validateSchema() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AudienceSchemaValidationDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceConsumerMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        AudienceSchemaValidationDTO audienceSchemaValidationDTO;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object2 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object2);
                        Map inputAsMap = (Map)object2;
                        V v = inputAsMap.get("schema");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String schema = (String)v;
                        V v2 = inputAsMap.get("publisherConfig");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        Map publisherConfig = (Map)v2;
                        CustomPublisherStatusConfig audiencePublisherConfig = AudienceConsumerMutations.access$publisherConfigFromMap(this.this$0, publisherConfig);
                        V v3 = inputAsMap.get("audienceRecords");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
                        List mockRecords = (List)v3;
                        List mockAudienceRecords = AudienceConsumerMutations.access$audienceRecordsFromMap(this.this$0, mockRecords);
                        try {
                            JsonObject validationResult = AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0).validateCustomSchema(schema, mockAudienceRecords, audiencePublisherConfig);
                            audienceSchemaValidationDTO = new AudienceSchemaValidationDTO(validationResult.toString(), null, 2, null);
                        }
                        catch (Exception ex) {
                            audienceSchemaValidationDTO = new AudienceSchemaValidationDTO(null, ex.getMessage());
                        }
                        return audienceSchemaValidationDTO;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super AudienceSchemaValidationDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<AudienceConsumerTestConnectionDTO>> testAudienceConsumerConnection() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AudienceConsumerTestConnectionDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AudienceConsumerMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var11_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        v1 = inputAsMap.get("consumerId");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                        consumerId = (String)v1;
                        v2 = inputAsMap.get("audienceRecords");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
                        audienceRecords = AudienceConsumerMutations.access$audienceRecordsFromMap(this.this$0, (List)v2);
                        v3 = inputAsMap.get("audienceConsumerConfig");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        this.L$0 = tenantId;
                        this.L$1 = inputAsMap;
                        this.L$2 = consumerId;
                        this.L$3 = audienceRecords;
                        this.label = 1;
                        v4 = AudienceConsumerMutations.access$buildCustomAudienceConsumerConfig(this.this$0, (Map)v3, consumerId, (Continuation)this);
                        ** if (v4 != var11_2) goto lbl28
lbl27:
                        // 1 sources

                        return var11_2;
lbl28:
                        // 1 sources

                        ** GOTO lbl38
                    }
                    case 1: {
                        audienceRecords = (List)this.L$3;
                        consumerId = (String)this.L$2;
                        inputAsMap = (Map)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl38:
                        // 2 sources

                        consumerConfig = (CustomAudienceConsumerConfig)v4;
                        v5 = inputAsMap.get("publisherConfig");
                        Intrinsics.checkNotNull(v5, (String)"null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        audiencePublisherConfig = AudienceConsumerMutations.access$publisherConfigFromMap(this.this$0, (Map)v5);
                        var10_11 = inputAsMap.get("type");
                        Intrinsics.checkNotNull(var10_11, (String)"null cannot be cast to non-null type kotlin.String");
                        type = AudienceOperationType.valueOf((String)((String)var10_11));
                        v6 = AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        if (!AuthUtil.validateConsumerTenantId(consumerId, v6, (String)var3_4)) {
                            throw new BadRequestSGException("You are not authorized to test this resource.", null, 2, null);
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 2;
                        v7 = AudienceConsumerMutations.access$getAudienceConsumerService$p(this.this$0).testConnection(consumerId, audienceRecords, consumerConfig, audiencePublisherConfig, type, (Continuation)this);
                        ** if (v7 != var11_2) goto lbl57
lbl56:
                        // 1 sources

                        return var11_2;
lbl57:
                        // 1 sources

                        ** GOTO lbl63
                    }
                    case 2: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v7 = $result;
lbl63:
                            // 2 sources

                            if (Intrinsics.areEqual((Object)(testResult = (AudienceConsumerApiResponse)v7).getSuccess(), (Object)Boxing.boxBoolean((boolean)true))) {
                                v8 = 200;
                            } else {
                                v9 = testResult.getError();
                                v8 = v9 != null ? v9.getCode() : 500;
                            }
                            var5_6 = new AudienceConsumerTestConnectionDTO(v8, Intrinsics.areEqual((Object)testResult.getSuccess(), (Object)Boxing.boxBoolean((boolean)true)) != false ? null : "Error connecting to audience destination", null);
                        }
                        catch (Exception ex) {
                            var5_6 = new AudienceConsumerTestConnectionDTO(HttpResponseStatus.INTERNAL_SERVER_ERROR.code(), "Error connecting to audience destination", ex.getMessage());
                        }
                        return var5_6;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super AudienceConsumerTestConnectionDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object buildCustomAudienceConsumerConfig(Map<String, ? extends Object> var1_1, String var2_2, Continuation<? super CustomAudienceConsumerConfig> $completion) {
        if (!($completion instanceof buildCustomAudienceConsumerConfig.1)) ** GOTO lbl-1000
        var13_4 = $completion;
        if ((var13_4.label & -2147483648) != 0) {
            var13_4.label -= -2147483648;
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
                final /* synthetic */ AudienceConsumerMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AudienceConsumerMutations.access$buildCustomAudienceConsumerConfig(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = input.get("addUrl");
                Intrinsics.checkNotNull(v0, (String)"null cannot be cast to non-null type kotlin.String");
                addUrl = (String)v0;
                v1 = input.get("addHttpMethod");
                Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                addHttpMethod = (String)v1;
                v2 = input.get("deleteUrl");
                Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                deleteUrl = (String)v2;
                v3 = input.get("deleteHttpMethod");
                Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                deleteHttpMethod = (String)v3;
                v4 = input.get("addUserSchema");
                Intrinsics.checkNotNull(v4, (String)"null cannot be cast to non-null type kotlin.String");
                addUserSchema = (String)v4;
                v5 = input.get("deleteUserSchema");
                Intrinsics.checkNotNull(v5, (String)"null cannot be cast to non-null type kotlin.String");
                deleteUserSchema = (String)v5;
                v6 = input.get("authType");
                Intrinsics.checkNotNull(v6, (String)"null cannot be cast to non-null type kotlin.String");
                authType = AuthType.valueOf((String)((String)v6));
                $continuation.L$0 = addUrl;
                $continuation.L$1 = addHttpMethod;
                $continuation.L$2 = deleteUrl;
                $continuation.L$3 = deleteHttpMethod;
                $continuation.L$4 = addUserSchema;
                $continuation.L$5 = deleteUserSchema;
                $continuation.L$6 = authType;
                $continuation.label = 1;
                v7 = this.buildAuthConfig(authType, (String)consumerId, (Map<String, ? extends Object>)input, (Continuation<? super Map<String, String>>)$continuation);
                if (v7 == var14_6) {
                    return var14_6;
                }
                ** GOTO lbl55
            }
            case 1: {
                authType = (AuthType)$continuation.L$6;
                deleteUserSchema = (String)$continuation.L$5;
                addUserSchema = (String)$continuation.L$4;
                deleteHttpMethod = (String)$continuation.L$3;
                deleteUrl = (String)$continuation.L$2;
                addHttpMethod = (String)$continuation.L$1;
                addUrl = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl55:
                // 2 sources

                authConfig = (Map)v7;
                if (!StringsKt.startsWith$default((String)addUrl, (String)"https://", (boolean)false, (int)2, null) || !StringsKt.startsWith$default((String)deleteUrl, (String)"https://", (boolean)false, (int)2, null)) {
                    throw new BadRequestSGException("Invalid URL: urls must start with 'https://'.", null, 2, null);
                }
                if (IpAddressKt.isUrlHostRestricted((String)addUrl) || IpAddressKt.isUrlHostRestricted((String)deleteUrl)) {
                    throw new BadRequestSGException("Invalid URL: urls must not be a IP address.", null, 2, null);
                }
                return new CustomAudienceConsumerConfig(addUrl, new HttpMethod(addHttpMethod), deleteUrl, new HttpMethod(deleteHttpMethod), addUserSchema, deleteUserSchema, authType, authConfig);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object buildAuthConfig(AuthType authType, String consumerId, Map<String, ? extends Object> input, Continuation<? super Map<String, String>> $completion) {
        Map map;
        switch (WhenMappings.$EnumSwitchMapping$0[authType.ordinal()]) {
            case 1: {
                return AudienceConsumerMutations.getAudienceAuthConfigMap$default(this, consumerId, authType, this.getApiKeyAuth((Map)input.get("apiKeyAuth")), null, null, $completion, 24, null);
            }
            case 2: {
                return AudienceConsumerMutations.getAudienceAuthConfigMap$default(this, consumerId, authType, null, this.getBasicAuth((Map)input.get("basicAuth")), null, $completion, 20, null);
            }
            case 3: {
                return AudienceConsumerMutations.getAudienceAuthConfigMap$default(this, consumerId, authType, null, null, this.getClientCredentialsAuth((Map)input.get("clientCredentialsAuth")), $completion, 12, null);
            }
            case 4: {
                map = new LinkedHashMap();
                break;
            }
            default: {
                map = new LinkedHashMap();
            }
        }
        return map;
    }

    /*
     * WARNING - void declaration
     */
    private final List<AudienceRecordVO> audienceRecordsFromMap(List<? extends Map<String, ? extends Object>> input) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = input;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Object v;
            void it;
            Map map = (Map)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            Object v2 = it.get("dataKey");
            String string = v2 instanceof String ? (String)v2 : null;
            if (string == null) {
                String string2 = UUID.randomUUID().toString();
                string = string2;
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
            }
            String string3 = (v = it.get("email")) instanceof String ? (String)v : null;
            v = it.get("phone");
            String string4 = v instanceof String ? (String)v : null;
            v = it.get("madid");
            String string5 = v instanceof String ? (String)v : null;
            v = it.get("firstName");
            String string6 = v instanceof String ? (String)v : null;
            v = it.get("lastName");
            String string7 = v instanceof String ? (String)v : null;
            v = it.get("firstInitial");
            String string8 = v instanceof String ? (String)v : null;
            v = it.get("zipCode");
            String string9 = v instanceof String ? (String)v : null;
            v = it.get("city");
            String string10 = v instanceof String ? (String)v : null;
            v = it.get("state");
            String string11 = v instanceof String ? (String)v : null;
            v = it.get("country");
            String string12 = v instanceof String ? (String)v : null;
            v = it.get("birthYear");
            Integer n = v instanceof Integer ? (Integer)v : null;
            v = it.get("birthMonth");
            Integer n2 = v instanceof Integer ? (Integer)v : null;
            v = it.get("birthDay");
            Integer n3 = v instanceof Integer ? (Integer)v : null;
            v = it.get("gender");
            String string13 = v instanceof String ? (String)v : null;
            v = it.get("sgwEntityId");
            String string14 = v instanceof String ? (String)v : null;
            v = it.get("clientSessionId");
            String string15 = v instanceof String ? (String)v : null;
            v = it.get("externalId");
            collection.add(new AudienceRecordVO(string, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, n, n2, n3, string13, string14, string15, v instanceof String ? (String)v : null));
        }
        return (List)destination$iv$iv;
    }

    private final CustomPublisherStatusConfig publisherConfigFromMap(Map<String, ? extends Object> input) {
        Object object = input.get("sessionId");
        Integer sessionId = object instanceof Integer ? (Integer)object : null;
        Object object2 = input.get("batchSeq");
        Integer batchSeq = object2 instanceof Integer ? (Integer)object2 : null;
        Object object3 = input.get("lastBatchFlag");
        Boolean lastBatchFlag = object3 instanceof Boolean ? (Boolean)object3 : null;
        Integer n = sessionId;
        return new CustomPublisherStatusConfig(n != null ? Long.valueOf(n.intValue()) : null, batchSeq, lastBatchFlag, null, 8, null);
    }

    private final ApiKeyAuth getApiKeyAuth(Map<String, ? extends Object> apiKeyAuthInput2) {
        if (apiKeyAuthInput2 == null) {
            return null;
        }
        Object object = apiKeyAuthInput2.get("name");
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
        String name = (String)object;
        if (this.webRequestScreener.isHeaderRestricted(name)) {
            throw new BadRequestSGException(name + " is not allowed for the API key.", null, 2, null);
        }
        Object object2 = apiKeyAuthInput2.get("name");
        Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.String");
        String string = (String)object2;
        Object object3 = apiKeyAuthInput2.get("value");
        Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
        String string2 = (String)object3;
        Object object4 = apiKeyAuthInput2.get("addTo");
        Intrinsics.checkNotNull((Object)object4, (String)"null cannot be cast to non-null type kotlin.String");
        return new ApiKeyAuth(string, string2, (String)object4);
    }

    private final com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.ApiKeyAuth getApiKeyAuthGraphQL(Map<String, ? extends Object> apiKeyAuthInput2) {
        if (apiKeyAuthInput2 == null) {
            return null;
        }
        Object object = apiKeyAuthInput2.get("name");
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
        String string = (String)object;
        Object object2 = apiKeyAuthInput2.get("value");
        Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.String");
        String string2 = (String)object2;
        Object object3 = apiKeyAuthInput2.get("addTo");
        Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
        return new com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.ApiKeyAuth(string, string2, ApiKeyAuth.AddAuthTo.valueOf((String)((String)object3)));
    }

    private final com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth getBasicAuth(Map<String, ? extends Object> basicAuthInput) {
        if (basicAuthInput == null) {
            return null;
        }
        Object object = basicAuthInput.get("credentials");
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
        return new com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth((String)object);
    }

    private final BasicAuth getBasicAuthGraphQL(Map<String, ? extends Object> basicAuthInput) {
        if (basicAuthInput == null) {
            return null;
        }
        Object object = basicAuthInput.get("credentials");
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
        return new BasicAuth((String)object);
    }

    private final ClientCredentialsAuth getClientCredentialsAuth(Map<String, ? extends Object> clientCredentialsAuthInput) {
        if (clientCredentialsAuthInput == null) {
            return null;
        }
        Object object = clientCredentialsAuthInput.get("authEndpoint");
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
        String string = (String)object;
        Object object2 = clientCredentialsAuthInput.get("httpMethod");
        Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.String");
        com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod httpMethod = com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod.valueOf((String)((String)object2));
        Object object3 = clientCredentialsAuthInput.get("clientId");
        Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
        String string2 = (String)object3;
        Object object4 = clientCredentialsAuthInput.get("clientSecret");
        Intrinsics.checkNotNull((Object)object4, (String)"null cannot be cast to non-null type kotlin.String");
        return new ClientCredentialsAuth(string, httpMethod, string2, (String)object4);
    }

    /*
     * Exception decompiling
     */
    private final Object getAudienceAuthConfigMap(String var1_1, AuthType var2_2, ApiKeyAuth var3_3, com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth var4_4, ClientCredentialsAuth var5_5, Continuation<? super Map<String, String>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[CASE]], but top level block is 4[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    static /* synthetic */ Object getAudienceAuthConfigMap$default(AudienceConsumerMutations audienceConsumerMutations, String string, AuthType authType, ApiKeyAuth apiKeyAuth, com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth basicAuth, ClientCredentialsAuth clientCredentialsAuth, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            apiKeyAuth = null;
        }
        if ((n & 8) != 0) {
            basicAuth = null;
        }
        if ((n & 0x10) != 0) {
            clientCredentialsAuth = null;
        }
        return audienceConsumerMutations.getAudienceAuthConfigMap(string, authType, apiKeyAuth, basicAuth, clientCredentialsAuth, (Continuation<? super Map<String, String>>)continuation);
    }

    public static final /* synthetic */ ConfigDao access$getConfigDao$p(AudienceConsumerMutations $this) {
        return $this.configDao;
    }

    public static final /* synthetic */ AudienceService access$getAudienceService$p(AudienceConsumerMutations $this) {
        return $this.audienceService;
    }

    public static final /* synthetic */ AudienceStoreService access$getAudienceStoreService$p(AudienceConsumerMutations $this) {
        return $this.audienceStoreService;
    }

    public static final /* synthetic */ AudienceConsumerService access$getAudienceConsumerService$p(AudienceConsumerMutations $this) {
        return $this.audienceConsumerService;
    }

    public static final /* synthetic */ Object access$buildCustomAudienceConsumerConfig(AudienceConsumerMutations $this, Map input, String consumerId, Continuation $completion) {
        return $this.buildCustomAudienceConsumerConfig(input, consumerId, (Continuation<? super CustomAudienceConsumerConfig>)$completion);
    }

    public static final /* synthetic */ com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.ApiKeyAuth access$getApiKeyAuthGraphQL(AudienceConsumerMutations $this, Map apiKeyAuthInput2) {
        return $this.getApiKeyAuthGraphQL(apiKeyAuthInput2);
    }

    public static final /* synthetic */ BasicAuth access$getBasicAuthGraphQL(AudienceConsumerMutations $this, Map basicAuthInput) {
        return $this.getBasicAuthGraphQL(basicAuthInput);
    }

    public static final /* synthetic */ ClientCredentialsAuth access$getClientCredentialsAuth(AudienceConsumerMutations $this, Map clientCredentialsAuthInput) {
        return $this.getClientCredentialsAuth(clientCredentialsAuthInput);
    }

    public static final /* synthetic */ CustomPublisherStatusConfig access$publisherConfigFromMap(AudienceConsumerMutations $this, Map input) {
        return $this.publisherConfigFromMap(input);
    }

    public static final /* synthetic */ List access$audienceRecordsFromMap(AudienceConsumerMutations $this, List input) {
        return $this.audienceRecordsFromMap(input);
    }

    public static final /* synthetic */ Object access$buildAuthConfig(AudienceConsumerMutations $this, AuthType authType, String consumerId, Map input, Continuation $completion) {
        return $this.buildAuthConfig(authType, consumerId, input, (Continuation<? super Map<String, String>>)$completion);
    }

    public static final /* synthetic */ Object access$getAudienceAuthConfigMap(AudienceConsumerMutations $this, String consumerId, AuthType authType, ApiKeyAuth apiKeyAuth, com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth basicAuth, ClientCredentialsAuth clientCredentialsAuth, Continuation $completion) {
        return $this.getAudienceAuthConfigMap(consumerId, authType, apiKeyAuth, basicAuth, clientCredentialsAuth, (Continuation<? super Map<String, String>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[AuthType.values().length];
            try {
                nArray[AuthType.API_KEY.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.BASIC.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.CLIENT_CREDENTIALS.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.BEARER_TOKEN.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.NONE.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.UNKNOWN.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.JSON_WEB_TOKEN.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

