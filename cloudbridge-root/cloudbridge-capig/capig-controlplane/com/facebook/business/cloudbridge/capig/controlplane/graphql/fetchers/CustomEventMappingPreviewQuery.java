/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.pipeline.source.customEventMapping.CustomEventMapper
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.vertx.core.json.JsonObject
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
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.CustomEventMappingPreviewQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.pipeline.source.customEventMapping.CustomEventMapper;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.core.json.JsonObject;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0096\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00030\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/CustomEventMappingPreviewQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "authManager", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;", "customEventMapper", "Lcom/facebook/business/cloudbridge/pipeline/source/customEventMapping/CustomEventMapper;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;Lcom/facebook/business/cloudbridge/pipeline/source/customEventMapping/CustomEventMapper;)V", "fetcher", "kotlin.jvm.PlatformType", "logger", "Lmu/KLogger;", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class CustomEventMappingPreviewQuery
implements DataFetcher<CompletionStage<String>> {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AuthManager authManager;
    @NotNull
    private final CustomEventMapper customEventMapper;
    @NotNull
    private final KLogger logger;
    @NotNull
    private final DataFetcher<CompletionStage<String>> fetcher;

    @Inject
    public CustomEventMappingPreviewQuery(@NotNull CloudBridgeScopes scopes, @NotNull AuthManager authManager, @NotNull CustomEventMapper customEventMapper) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)authManager, (String)"authManager");
        Intrinsics.checkNotNullParameter((Object)customEventMapper, (String)"customEventMapper");
        this.scopes = scopes;
        this.authManager = authManager;
        this.customEventMapper = customEventMapper;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super String>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CustomEventMappingPreviewQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("mappingId");
                        Intrinsics.checkNotNull((Object)v0);
                        mappingId = (String)v0;
                        v1 = env.getArgument("payload");
                        Intrinsics.checkNotNull((Object)v1);
                        payload = (String)v1;
                        v2 = CustomEventMappingPreviewQuery.access$getAuthManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = mappingId;
                        this.L$1 = payload;
                        this.label = 1;
                        v3 = AuthManager.isAuthOnTenant$default((AuthManager)v2, (String)tenantId, (RoleAction)RoleAction.MANAGE, (DataFetchingEnvironment)env, (boolean)false, (boolean)false, (Continuation)((Continuation)this), (int)24, null);
                        if (v3 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl28
                    }
                    case 1: {
                        payload = (String)this.L$1;
                        mappingId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl28:
                        // 3 sources

                        this.L$0 = mappingId;
                        this.L$1 = payload;
                        this.label = 2;
                        v4 = CustomEventMappingPreviewQuery.access$getCustomEventMapper$p(this.this$0).createServerSideEventFromPayload(mappingId, payload, (Continuation)this);
                        ** if (v4 != var8_2) goto lbl35
lbl34:
                        // 1 sources

                        return var8_2;
lbl35:
                        // 1 sources

                        ** GOTO lbl43
                    }
                    case 2: {
                        payload = (String)this.L$1;
                        mappingId = (String)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v4 = $result;
lbl43:
                            // 2 sources

                            serverSideEvent = (ServerSideEvent)v4;
                            var6_7 = new JsonObject(serverSideEvent.toMap()).encodePrettily();
                        }
                        catch (Exception var7_8) {
                            CustomEventMappingPreviewQuery.access$getLogger$p(this.this$0).warn("Failed to preview mapping " + mappingId + " on payload " + payload);
                            var6_7 = "";
                        }
                        return var6_7;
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
    public CompletionStage<String> get(@NotNull DataFetchingEnvironment environment) {
        Intrinsics.checkNotNullParameter((Object)environment, (String)"environment");
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ AuthManager access$getAuthManager$p(CustomEventMappingPreviewQuery $this) {
        return $this.authManager;
    }

    public static final /* synthetic */ CustomEventMapper access$getCustomEventMapper$p(CustomEventMappingPreviewQuery $this) {
        return $this.customEventMapper;
    }

    public static final /* synthetic */ KLogger access$getLogger$p(CustomEventMappingPreviewQuery $this) {
        return $this.logger;
    }
}

