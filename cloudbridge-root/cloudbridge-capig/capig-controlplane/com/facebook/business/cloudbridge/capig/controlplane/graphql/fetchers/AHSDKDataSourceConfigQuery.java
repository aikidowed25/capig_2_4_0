/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigVO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.AHSDKDataSourceConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigVO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/AHSDKDataSourceConfigQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/AHSDKDataSourceConfigDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "ahSdkManager", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "appConfigMetaClient", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AppConfigMetaClient;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AppConfigMetaClient;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AHSDKDataSourceConfigQuery
implements DataFetcher<CompletionStage<AHSDKDataSourceConfigDTO>> {
    @NotNull
    private final AhSdkService ahSdkManager;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final AppConfigMetaClient appConfigMetaClient;
    @NotNull
    private final DataFetcher<CompletionStage<AHSDKDataSourceConfigDTO>> fetcher;

    @Inject
    public AHSDKDataSourceConfigQuery(@NotNull CloudBridgeScopes scopes, @NotNull AhSdkService ahSdkManager, @NotNull PipelineManager pipelineManager, @NotNull AppConfigMetaClient appConfigMetaClient) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)ahSdkManager, (String)"ahSdkManager");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)appConfigMetaClient, (String)"appConfigMetaClient");
        this.ahSdkManager = ahSdkManager;
        this.pipelineManager = pipelineManager;
        this.appConfigMetaClient = appConfigMetaClient;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AHSDKDataSourceConfigDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            int I$0;
            int I$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AHSDKDataSourceConfigQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                block12: {
                    var18_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)var1_1);
                            env = (DataFetchingEnvironment)this.L$0;
                            tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                            v0 = env.getArgument("datasetId");
                            Intrinsics.checkNotNull((Object)v0);
                            dataSourceId = (String)v0;
                            v1 = env.getArgument("osVersion");
                            Intrinsics.checkNotNull((Object)v1);
                            osVersion = (String)v1;
                            v2 = env.getArgument("sdkVersion");
                            Intrinsics.checkNotNull((Object)v2);
                            sdkVersion = (String)v2;
                            v3 = AHSDKDataSourceConfigQuery.access$getPipelineManager$p(this.this$0);
                            Intrinsics.checkNotNull((Object)tenantId);
                            this.L$0 = tenantId;
                            this.L$1 = dataSourceId;
                            this.L$2 = osVersion;
                            this.L$3 = sdkVersion;
                            this.label = 1;
                            v4 = v3.getCAPIConfigFromDataSource(tenantId, dataSourceId, (Continuation<? super MetaCAPIConfig>)((Continuation)this));
                            if (v4 == var18_2) {
                                return var18_2;
                            }
                            ** GOTO lbl34
                        }
                        case 1: {
                            sdkVersion = (String)this.L$3;
                            osVersion = (String)this.L$2;
                            dataSourceId = (String)this.L$1;
                            tenantId = (String)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v4 = $result;
lbl34:
                            // 2 sources

                            isLinkedWithMetaDestination = (capiConfig = (MetaCAPIConfig)v4) != null ? 1 : 0;
                            v5 /* !! */  = capiConfig;
                            if (v5 /* !! */  == null || (v5 /* !! */  = v5 /* !! */ .getDestinationId()) == null) break;
                            var10_10 /* !! */  = v5 /* !! */ ;
                            var11_11 = this.this$0;
                            it /* !! */  = var10_10 /* !! */ ;
                            $i$a$-let-AHSDKDataSourceConfigQuery$fetcher$1$isMetaConfigEmpty$1 = false;
                            var14_15 = var11_11;
                            $this$invokeSuspend_u24lambda_u241_u24lambda_u240 = var14_15;
                            $i$a$-runCatching-AHSDKDataSourceConfigQuery$fetcher$1$isMetaConfigEmpty$1$1 = false;
                            this.L$0 = tenantId;
                            this.L$1 = dataSourceId;
                            this.L$2 = osVersion;
                            this.L$3 = sdkVersion;
                            this.I$0 = isLinkedWithMetaDestination;
                            this.label = 2;
                            v6 = AHSDKDataSourceConfigQuery.access$getAppConfigMetaClient$p((AHSDKDataSourceConfigQuery)$this$invokeSuspend_u24lambda_u241_u24lambda_u240).loadSkanConversionBitsConfig((String)it /* !! */ , (Continuation)this);
                            ** if (v6 != var18_2) goto lbl56
lbl55:
                            // 1 sources

                            return var18_2;
lbl56:
                            // 1 sources

                            ** GOTO lbl69
                        }
                        case 2: {
                            $i$a$-let-AHSDKDataSourceConfigQuery$fetcher$1$isMetaConfigEmpty$1 = false;
                            $i$a$-runCatching-AHSDKDataSourceConfigQuery$fetcher$1$isMetaConfigEmpty$1$1 = false;
                            isLinkedWithMetaDestination = this.I$0;
                            sdkVersion = (String)this.L$3;
                            osVersion = (String)this.L$2;
                            dataSourceId = (String)this.L$1;
                            tenantId = (String)this.L$0;
                            try {
                                ResultKt.throwOnFailure((Object)$result);
                                v6 = $result;
lbl69:
                                // 2 sources

                                var15_16 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)(v6 == null)));
                            }
                            catch (Throwable var16_19) {
                                var15_16 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var16_19));
                            }
                            var14_15 = var15_16;
                            var15_16 = Boxing.boxBoolean((boolean)true);
                            v7 = (int)((Boolean)(Result.isFailure-impl((Object)var14_15) != false ? var15_16 : var14_15)).booleanValue();
                            break block12;
                        }
                    }
                    v7 = 1;
                }
                isMetaConfigEmpty = v7;
                var17_21 = AHSDKDataSourceConfigDTO.Companion;
                v8 = AHSDKDataSourceConfigQuery.access$getAhSdkManager$p(this.this$0);
                Intrinsics.checkNotNull((Object)tenantId);
                this.L$0 = var17_21;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.I$0 = isLinkedWithMetaDestination;
                this.I$1 = isMetaConfigEmpty;
                this.label = 3;
                v9 = v8.fetchSdkConfig(tenantId, dataSourceId, osVersion, sdkVersion, (Continuation)this);
                if (v9 == var18_2) {
                    return var18_2;
                }
                ** GOTO lbl103
                {
                    case 3: {
                        isMetaConfigEmpty = this.I$1;
                        isLinkedWithMetaDestination = this.I$0;
                        var17_21 = (AHSDKDataSourceConfigDTO.Companion)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
lbl103:
                        // 2 sources

                        return var17_21.fromObject((AhSdkConfigVO)v9, isLinkedWithMetaDestination != 0, isMetaConfigEmpty != 0);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super AHSDKDataSourceConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public CompletionStage<AHSDKDataSourceConfigDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(AHSDKDataSourceConfigQuery $this) {
        return $this.pipelineManager;
    }

    public static final /* synthetic */ AhSdkService access$getAhSdkManager$p(AHSDKDataSourceConfigQuery $this) {
        return $this.ahSdkManager;
    }

    public static final /* synthetic */ AppConfigMetaClient access$getAppConfigMetaClient$p(AHSDKDataSourceConfigQuery $this) {
        return $this.appConfigMetaClient;
    }
}

