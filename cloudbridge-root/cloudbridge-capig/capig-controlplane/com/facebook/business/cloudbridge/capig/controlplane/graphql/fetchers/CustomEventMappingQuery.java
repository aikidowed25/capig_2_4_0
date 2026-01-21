/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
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
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.CustomEventMappingDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.CustomEventMappingManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0096\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/CustomEventMappingQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/CustomEventMappingDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "authManager", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;", "customEventMappingManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/CustomEventMappingManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/CustomEventMappingManager;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class CustomEventMappingQuery
implements DataFetcher<CompletionStage<CustomEventMappingDTO>> {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AuthManager authManager;
    @NotNull
    private final CustomEventMappingManager customEventMappingManager;
    @NotNull
    private final DataFetcher<CompletionStage<CustomEventMappingDTO>> fetcher;

    @Inject
    public CustomEventMappingQuery(@NotNull CloudBridgeScopes scopes, @NotNull AuthManager authManager, @NotNull CustomEventMappingManager customEventMappingManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)authManager, (String)"authManager");
        Intrinsics.checkNotNullParameter((Object)customEventMappingManager, (String)"customEventMappingManager");
        this.scopes = scopes;
        this.authManager = authManager;
        this.customEventMappingManager = customEventMappingManager;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CustomEventMappingDTO>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CustomEventMappingQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("mappingId");
                        Intrinsics.checkNotNull((Object)v0);
                        mappingId = (String)v0;
                        v1 = CustomEventMappingQuery.access$getAuthManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = tenantId;
                        this.L$1 = mappingId;
                        this.label = 1;
                        v2 = AuthManager.isAuthOnTenant$default((AuthManager)v1, (String)tenantId, (RoleAction)RoleAction.MANAGE, (DataFetchingEnvironment)env, (boolean)false, (boolean)false, (Continuation)((Continuation)this), (int)24, null);
                        if (v2 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl24
                    }
                    case 1: {
                        mappingId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl24:
                        // 2 sources

                        v3 = CustomEventMappingQuery.access$getCustomEventMappingManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        v4 = v3.getCustomEventMapping(tenantId, mappingId, (Continuation<? super CustomEventMappingDTO>)((Continuation)this));
                        if (v4 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl36
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl36:
                        // 2 sources

                        return v4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CustomEventMappingDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public CompletionStage<CustomEventMappingDTO> get(@NotNull DataFetchingEnvironment environment) {
        Intrinsics.checkNotNullParameter((Object)environment, (String)"environment");
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ AuthManager access$getAuthManager$p(CustomEventMappingQuery $this) {
        return $this.authManager;
    }

    public static final /* synthetic */ CustomEventMappingManager access$getCustomEventMappingManager$p(CustomEventMappingQuery $this) {
        return $this.customEventMappingManager;
    }
}

