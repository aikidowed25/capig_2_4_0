/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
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
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.GatewayFirstPartyPixelConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.GatewayPixelMigrationResultDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.GatewayWhatsAppDataSourceConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.WebhookSchemaValidationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceGatewayPixelService;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceLifecycleService;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceMigrationService;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceWebhookService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.Map;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eJ\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000f0\u000eJ\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000f0\u000eJ\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000f0\u000eJ\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000f0\u000eJ\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u000f0\u000eJ\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eJ\u0012\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u000f0\u000eJ\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u000f0\u000eJ\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000f0\u000eJ \u0010\u001e\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001f0\u000f0\u000eJ\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u000f0\u000eJ\u0012\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u000f0\u000eJ\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eJ\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000f0\u000eJ\u0012\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u000f0\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/DataSourceMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "dataSourceLifecycleService", "Lcom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceLifecycleService;", "dataSourceMigrationService", "Lcom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceMigrationService;", "dataSourceGatewayPixelService", "Lcom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceGatewayPixelService;", "dataSourceWebhookService", "Lcom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceWebhookService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceLifecycleService;Lcom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceMigrationService;Lcom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceGatewayPixelService;Lcom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceWebhookService;)V", "createDataSourceForPipelineHandler", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "createGatewayPixelHeaderCodeHandler", "deleteDataSourceHandler", "", "deleteRateLimitQpsHandler", "", "migrateMetaCAPIPipelineToAHPHandler", "updateConfigFromMetaPixel", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GatewayPixelMigrationResultDTO;", "updateDataSourceHandler", "updateESTRulesFromMetaPixel", "updateGatewayPixelConfigHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GatewayFirstPartyPixelConfigDTO;", "updateGatewayPixelSideLoadingHandler", "updateGatewayWebhookConfigForSourceHandler", "", "updateGatewayWhatsAppConfigForSource", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GatewayWhatsAppDataSourceConfigDTO;", "updateGatewayWhatsAppConfigForSourceHandler", "updateRateLimitQpsHandler", "updateSGWOBInfoForAHPPixelHandler", "validateWebhookSchemaHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/WebhookSchemaValidationDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataSourceMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final DataSourceLifecycleService dataSourceLifecycleService;
    @NotNull
    private final DataSourceMigrationService dataSourceMigrationService;
    @NotNull
    private final DataSourceGatewayPixelService dataSourceGatewayPixelService;
    @NotNull
    private final DataSourceWebhookService dataSourceWebhookService;

    @Inject
    public DataSourceMutations(@NotNull CloudBridgeScopes scopes, @NotNull DataSourceLifecycleService dataSourceLifecycleService, @NotNull DataSourceMigrationService dataSourceMigrationService, @NotNull DataSourceGatewayPixelService dataSourceGatewayPixelService, @NotNull DataSourceWebhookService dataSourceWebhookService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)dataSourceLifecycleService, (String)"dataSourceLifecycleService");
        Intrinsics.checkNotNullParameter((Object)dataSourceMigrationService, (String)"dataSourceMigrationService");
        Intrinsics.checkNotNullParameter((Object)dataSourceGatewayPixelService, (String)"dataSourceGatewayPixelService");
        Intrinsics.checkNotNullParameter((Object)dataSourceWebhookService, (String)"dataSourceWebhookService");
        this.scopes = scopes;
        this.dataSourceLifecycleService = dataSourceLifecycleService;
        this.dataSourceMigrationService = dataSourceMigrationService;
        this.dataSourceGatewayPixelService = dataSourceGatewayPixelService;
        this.dataSourceWebhookService = dataSourceWebhookService;
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataSourceDTO>> createDataSourceForPipelineHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataSourceDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        Object object3 = env.getArgument("name");
                        Intrinsics.checkNotNull((Object)object3);
                        String dataSourceName = (String)object3;
                        Object object4 = env.getArgument("dataSourceType");
                        Intrinsics.checkNotNull((Object)object4);
                        String dataSourceType = (String)object4;
                        Object object5 = env.getArgument("pipelineId");
                        Intrinsics.checkNotNull((Object)object5);
                        String pipelineId = (String)object5;
                        String dataSourceIdParam = (String)env.getArgument("dataSourceId");
                        DataSourceLifecycleService dataSourceLifecycleService = DataSourceMutations.access$getDataSourceLifecycleService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        String string = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"id(...)");
                        this.label = 1;
                        Object object6 = dataSourceLifecycleService.createDataSource((String)var3_4, dataSourceName, dataSourceType, pipelineId, dataSourceIdParam, string, (Continuation<? super DataSourceDTO>)((Continuation)this));
                        if (object6 != object2) return object6;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object6 = $result;
                        return object6;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataSourceDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataSourceDTO>> updateDataSourceHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataSourceDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        Map inputAsMap = (Map)object3;
                        V v = inputAsMap.get("id");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String dataSourceId = (String)v;
                        String name = (String)inputAsMap.get("name");
                        Boolean active = (Boolean)inputAsMap.get("active");
                        DataSourceLifecycleService dataSourceLifecycleService = DataSourceMutations.access$getDataSourceLifecycleService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object4 = dataSourceLifecycleService.updateDataSource(tenantId, dataSourceId, name, active, (Continuation<? super DataSourceDTO>)((Continuation)this));
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataSourceDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<GatewayFirstPartyPixelConfigDTO>> updateGatewayPixelConfigHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super GatewayFirstPartyPixelConfigDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("pixelId");
                        Intrinsics.checkNotNull((Object)object3);
                        String pixelId = (String)object3;
                        Object object4 = env.getArgument("config");
                        Intrinsics.checkNotNull((Object)object4);
                        Map inputConfig = (Map)object4;
                        DataSourceGatewayPixelService dataSourceGatewayPixelService = DataSourceMutations.access$getDataSourceGatewayPixelService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object5 = dataSourceGatewayPixelService.updateGatewayPixelConfig(tenantId, pixelId, inputConfig, (Continuation<? super GatewayFirstPartyPixelConfigDTO>)((Continuation)this));
                        if (object5 != object2) return object5;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object5 = $result;
                        return object5;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super GatewayFirstPartyPixelConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<GatewayPixelMigrationResultDTO>> updateConfigFromMetaPixel() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super GatewayPixelMigrationResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("pixelId");
                        Intrinsics.checkNotNull((Object)object3);
                        String ahPixelId = (String)object3;
                        Object object4 = env.getArgument("metaPixelId");
                        Intrinsics.checkNotNull((Object)object4);
                        String metaPixelId = (String)object4;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        DataSourceGatewayPixelService dataSourceGatewayPixelService = DataSourceMutations.access$getDataSourceGatewayPixelService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object5 = dataSourceGatewayPixelService.updateConfigFromMetaPixel(tenantId, ahPixelId, metaPixelId, (Continuation<? super GatewayPixelMigrationResultDTO>)((Continuation)this));
                        if (object5 != object2) return object5;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object5 = $result;
                        return object5;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super GatewayPixelMigrationResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<GatewayPixelMigrationResultDTO>> updateESTRulesFromMetaPixel() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super GatewayPixelMigrationResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("pixelId");
                        Intrinsics.checkNotNull((Object)object3);
                        String ahPixelId = (String)object3;
                        Object object4 = env.getArgument("metaPixelId");
                        Intrinsics.checkNotNull((Object)object4);
                        String metaPixelId = (String)object4;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        DataSourceGatewayPixelService dataSourceGatewayPixelService = DataSourceMutations.access$getDataSourceGatewayPixelService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object5 = dataSourceGatewayPixelService.updateESTRulesFromMetaPixel(tenantId, ahPixelId, metaPixelId, (Continuation<? super GatewayPixelMigrationResultDTO>)((Continuation)this));
                        if (object5 != object2) return object5;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object5 = $result;
                        return object5;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super GatewayPixelMigrationResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<GatewayWhatsAppDataSourceConfigDTO>> updateGatewayWhatsAppConfigForSource() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super GatewayWhatsAppDataSourceConfigDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        Map input = (Map)object3;
                        DataSourceWebhookService dataSourceWebhookService = DataSourceMutations.access$getDataSourceWebhookService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object4 = dataSourceWebhookService.updateGatewayWhatsAppConfigForSource(tenantId, input, (Continuation<? super GatewayWhatsAppDataSourceConfigDTO>)((Continuation)this));
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super GatewayWhatsAppDataSourceConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<Object>> createGatewayPixelHeaderCodeHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Object>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("dataSourceId");
                        Intrinsics.checkNotNull((Object)object3);
                        String dataSourceId = (String)object3;
                        DataSourceGatewayPixelService dataSourceGatewayPixelService = DataSourceMutations.access$getDataSourceGatewayPixelService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object4 = dataSourceGatewayPixelService.createGatewayPixelHeaderCode(tenantId, dataSourceId, (Continuation<Object>)((Continuation)this));
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<Object> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<String>> deleteDataSourceHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super String>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)object3);
                        String id = (String)object3;
                        DataSourceLifecycleService dataSourceLifecycleService = DataSourceMutations.access$getDataSourceLifecycleService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object4 = dataSourceLifecycleService.deleteDataSource(tenantId, id, (Continuation<? super String>)((Continuation)this));
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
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
    public final DataFetcher<CompletionStage<Boolean>> updateSGWOBInfoForAHPPixelHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        Object object3 = env.getArgument("sourceId");
                        Intrinsics.checkNotNull((Object)object3);
                        String sgwPixelId = (String)object3;
                        Object object4 = env.getArgument("pixelId");
                        Intrinsics.checkNotNull((Object)object4);
                        String pixelId = (String)object4;
                        Object object5 = env.getArgument("businessId");
                        Intrinsics.checkNotNull((Object)object5);
                        String busId = (String)object5;
                        Object object6 = env.getArgument("accessToken");
                        Intrinsics.checkNotNull((Object)object6);
                        String token = (String)object6;
                        Object object7 = env.getArgument("fromMeta");
                        Intrinsics.checkNotNull((Object)object7);
                        boolean fromMeta = (Boolean)object7;
                        DataSourceGatewayPixelService dataSourceGatewayPixelService = DataSourceMutations.access$getDataSourceGatewayPixelService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object8 = dataSourceGatewayPixelService.updateSGWOBInfoForAHPPixel((String)var3_4, sgwPixelId, pixelId, busId, token, fromMeta, (Continuation<? super Boolean>)((Continuation)this));
                        if (object8 != object2) return object8;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object8 = $result;
                        return object8;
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
    public final DataFetcher<CompletionStage<Boolean>> updateGatewayPixelSideLoadingHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        Object object3 = env.getArgument("sourceId");
                        Intrinsics.checkNotNull((Object)object3);
                        String sgwPixelId = (String)object3;
                        Object object4 = env.getArgument("isSideLoadingEnabled");
                        Intrinsics.checkNotNull((Object)object4);
                        boolean isSideLoadingEnabled = (Boolean)object4;
                        DataSourceGatewayPixelService dataSourceGatewayPixelService = DataSourceMutations.access$getDataSourceGatewayPixelService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object5 = dataSourceGatewayPixelService.updateGatewayPixelSideLoading((String)var3_4, sgwPixelId, isSideLoadingEnabled, (Continuation<? super Boolean>)((Continuation)this));
                        if (object5 != object2) return object5;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object5 = $result;
                        return object5;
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
    public final DataFetcher<CompletionStage<Boolean>> migrateMetaCAPIPipelineToAHPHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("pipelineId");
                        Intrinsics.checkNotNull((Object)object3);
                        String pipelineId = (String)object3;
                        DataSourceMigrationService dataSourceMigrationService = DataSourceMutations.access$getDataSourceMigrationService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object4 = dataSourceMigrationService.migrateMetaCAPIPipelineToAHP(tenantId, pipelineId, (Continuation<? super Boolean>)((Continuation)this));
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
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
    public final DataFetcher<CompletionStage<DataSourceDTO>> updateRateLimitQpsHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataSourceDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("dataSourceId");
                        Intrinsics.checkNotNull((Object)object3);
                        String dataSourceId = (String)object3;
                        Object object4 = env.getArgument("qps");
                        Intrinsics.checkNotNull((Object)object4);
                        int qps = ((Number)object4).intValue();
                        DataSourceLifecycleService dataSourceLifecycleService = DataSourceMutations.access$getDataSourceLifecycleService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object5 = dataSourceLifecycleService.updateRateLimitQps(tenantId, dataSourceId, qps, (Continuation<? super DataSourceDTO>)((Continuation)this));
                        if (object5 != object2) return object5;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object5 = $result;
                        return object5;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataSourceDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> deleteRateLimitQpsHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("dataSourceId");
                        Intrinsics.checkNotNull((Object)object3);
                        String dataSourceId = (String)object3;
                        DataSourceLifecycleService dataSourceLifecycleService = DataSourceMutations.access$getDataSourceLifecycleService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object4 = dataSourceLifecycleService.deleteRateLimitQps(tenantId, dataSourceId, (Continuation<? super Boolean>)((Continuation)this));
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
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
    public final DataFetcher<CompletionStage<Map<String, Object>>> updateGatewayWebhookConfigForSourceHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Map<String, ? extends Object>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        Map input = (Map)object3;
                        DataSourceWebhookService dataSourceWebhookService = DataSourceMutations.access$getDataSourceWebhookService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object4 = dataSourceWebhookService.updateGatewayWebhookConfigForSource(tenantId, input, (Continuation<? super Map<String, ? extends Object>>)((Continuation)this));
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Map<String, ? extends Object>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<WebhookSchemaValidationDTO>> validateWebhookSchemaHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super WebhookSchemaValidationDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("schema");
                        Intrinsics.checkNotNull((Object)object3);
                        String schema = (String)object3;
                        Object object4 = env.getArgument("userJsonData");
                        Intrinsics.checkNotNull((Object)object4);
                        String userJsonData = (String)object4;
                        this.label = 1;
                        Object object5 = DataSourceMutations.access$getDataSourceWebhookService$p(this.this$0).validateWebhookSchema(schema, userJsonData, (Continuation<? super WebhookSchemaValidationDTO>)((Continuation)this));
                        if (object5 != object2) return object5;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object5 = $result;
                        return object5;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super WebhookSchemaValidationDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<GatewayWhatsAppDataSourceConfigDTO>> updateGatewayWhatsAppConfigForSourceHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super GatewayWhatsAppDataSourceConfigDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataSourceMutations this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        Map input = (Map)object3;
                        DataSourceWebhookService dataSourceWebhookService = DataSourceMutations.access$getDataSourceWebhookService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object4 = dataSourceWebhookService.updateGatewayWhatsAppConfigForSource(tenantId, input, (Continuation<? super GatewayWhatsAppDataSourceConfigDTO>)((Continuation)this));
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super GatewayWhatsAppDataSourceConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ DataSourceLifecycleService access$getDataSourceLifecycleService$p(DataSourceMutations $this) {
        return $this.dataSourceLifecycleService;
    }

    public static final /* synthetic */ DataSourceGatewayPixelService access$getDataSourceGatewayPixelService$p(DataSourceMutations $this) {
        return $this.dataSourceGatewayPixelService;
    }

    public static final /* synthetic */ DataSourceWebhookService access$getDataSourceWebhookService$p(DataSourceMutations $this) {
        return $this.dataSourceWebhookService;
    }

    public static final /* synthetic */ DataSourceMigrationService access$getDataSourceMigrationService$p(DataSourceMutations $this) {
        return $this.dataSourceMigrationService;
    }
}

