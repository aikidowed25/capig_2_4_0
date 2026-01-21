/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.vos.GenericWebhookConfigVO
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.GenericWebhookDataSourceConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.WebhookDataSourceConfigQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.vos.GenericWebhookConfigVO;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/WebhookDataSourceConfigQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GenericWebhookDataSourceConfigDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "genericWebhookManager", "Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/GenericWebhookManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/GenericWebhookManager;)V", "fetcher", "logger", "Lmu/KLogger;", "generateWebhookUrl", "", "dataSourceId", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class WebhookDataSourceConfigQuery
implements DataFetcher<CompletionStage<GenericWebhookDataSourceConfigDTO>> {
    @NotNull
    private final GenericWebhookManager genericWebhookManager;
    @NotNull
    private final KLogger logger;
    @NotNull
    private final DataFetcher<CompletionStage<GenericWebhookDataSourceConfigDTO>> fetcher;

    @Inject
    public WebhookDataSourceConfigQuery(@NotNull CloudBridgeScopes scopes, @NotNull GenericWebhookManager genericWebhookManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)genericWebhookManager, (String)"genericWebhookManager");
        this.genericWebhookManager = genericWebhookManager;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super GenericWebhookDataSourceConfigDTO>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ WebhookDataSourceConfigQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("dataSourceId");
                        Intrinsics.checkNotNull((Object)v0);
                        dataSourceId = (String)v0;
                        WebhookDataSourceConfigQuery.access$getLogger$p(this.this$0).debug((Function0)new Function0<Object>(dataSourceId, tenantId){
                            final /* synthetic */ String $dataSourceId;
                            final /* synthetic */ String $tenantId;
                            {
                                this.$dataSourceId = $dataSourceId;
                                this.$tenantId = $tenantId;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Fetching webhook config for dataSourceId: " + this.$dataSourceId + ", tenantId: " + this.$tenantId;
                            }
                        });
                        v1 = WebhookDataSourceConfigQuery.access$getGenericWebhookManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = tenantId;
                        this.L$1 = dataSourceId;
                        this.label = 1;
                        v2 = v1.fetchWebhookConfig(tenantId, dataSourceId, (Continuation)this);
                        if (v2 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl25
                    }
                    case 1: {
                        dataSourceId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl25:
                        // 2 sources

                        if ((webhookConfig = (GenericWebhookConfigVO)v2) == null) {
                            WebhookDataSourceConfigQuery.access$getLogger$p(this.this$0).error((Function0)new Function0<Object>(dataSourceId, tenantId){
                                final /* synthetic */ String $dataSourceId;
                                final /* synthetic */ String $tenantId;
                                {
                                    this.$dataSourceId = $dataSourceId;
                                    this.$tenantId = $tenantId;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Webhook config not found for dataSourceId: " + this.$dataSourceId + ", tenantId: " + this.$tenantId;
                                }
                            });
                            throw new NotFoundSGException("Config not found!", null, 2, null);
                        }
                        return GenericWebhookDataSourceConfigDTO.Companion.fromVO(webhookConfig);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super GenericWebhookDataSourceConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final String generateWebhookUrl(String dataSourceId) {
        return "/ds/webhook?data_source_id=" + dataSourceId;
    }

    @NotNull
    public CompletionStage<GenericWebhookDataSourceConfigDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ KLogger access$getLogger$p(WebhookDataSourceConfigQuery $this) {
        return $this.logger;
    }

    public static final /* synthetic */ GenericWebhookManager access$getGenericWebhookManager$p(WebhookDataSourceConfigQuery $this) {
        return $this.genericWebhookManager;
    }
}

