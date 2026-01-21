/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.GatewayWhatsAppManager
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.GatewayWhatsAppConfigVO
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.WhatsAppDataSourceConfigDTO;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.GatewayWhatsAppManager;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.GatewayWhatsAppConfigVO;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/WhatsAppDataSourceConfigQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/WhatsAppDataSourceConfigDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "whatsAppManager", "Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/GatewayWhatsAppManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/GatewayWhatsAppManager;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class WhatsAppDataSourceConfigQuery
implements DataFetcher<CompletionStage<WhatsAppDataSourceConfigDTO>> {
    @NotNull
    private final GatewayWhatsAppManager whatsAppManager;
    @NotNull
    private final DataFetcher<CompletionStage<WhatsAppDataSourceConfigDTO>> fetcher;

    @Inject
    public WhatsAppDataSourceConfigQuery(@NotNull CloudBridgeScopes scopes, @NotNull GatewayWhatsAppManager whatsAppManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)whatsAppManager, (String)"whatsAppManager");
        this.whatsAppManager = whatsAppManager;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super WhatsAppDataSourceConfigDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ WhatsAppDataSourceConfigQuery this$0;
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
                        v1 = WhatsAppDataSourceConfigQuery.access$getWhatsAppManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        v2 = v1.fetchWhatsAppConfig(tenantId, dataSourceId, (Continuation)this);
                        if (v2 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl20
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl20:
                        // 2 sources

                        if ((whatsAppConfig = (GatewayWhatsAppConfigVO)v2) == null) {
                            throw new NotFoundSGException("Config not found!", null, 2, null);
                        }
                        return WhatsAppDataSourceConfigDTO.Companion.fromVO(whatsAppConfig);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super WhatsAppDataSourceConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public CompletionStage<WhatsAppDataSourceConfigDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ GatewayWhatsAppManager access$getWhatsAppManager$p(WhatsAppDataSourceConfigQuery $this) {
        return $this.whatsAppManager;
    }
}

