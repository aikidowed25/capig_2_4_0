/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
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
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.AutomaticSystemOptimizationsMutationsKt;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/AutomaticSystemOptimizationsMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;)V", "updateAutomaticSystemOptimizations", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class AutomaticSystemOptimizationsMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AuthzEngine authzEngine;

    @Inject
    public AutomaticSystemOptimizationsMutations(@NotNull CloudBridgeScopes scopes, @NotNull ConfigDao configDao, @NotNull AuthzEngine authzEngine) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        this.scopes = scopes;
        this.configDao = configDao;
        this.authzEngine = authzEngine;
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> updateAutomaticSystemOptimizations() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AutomaticSystemOptimizationsMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        this.L$0 = env;
                        this.label = 1;
                        v0 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)AutomaticSystemOptimizationsMutations.access$getAuthzEngine$p(this.this$0), (RoleAction)RoleAction.ADMIN, (RoleStore)((RoleStore)new RoutingContextRoleStore(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env))), (boolean)false, (Continuation)((Continuation)this), (int)4, null);
                        if (v0 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) {
                            throw new ForbiddenSGException("User is not authorized to change automatic system optimizations", null, 2, null);
                        }
                        v1 = env.getArgument("enabled");
                        Intrinsics.checkNotNull((Object)v1);
                        enabled = (Boolean)v1;
                        AutomaticSystemOptimizationsMutationsKt.access$getLogger$p().info("Setting Automatic System Optimizations Status to " + (enabled != false));
                        this.L$0 = null;
                        this.label = 2;
                        v2 = AutomaticSystemOptimizationsMutations.access$getConfigDao$p(this.this$0).mutateConfig(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Function1)new Function1<SolutionsHubConfig, SolutionsHubConfig>(enabled != false){
                            final /* synthetic */ boolean $enabled;
                            {
                                this.$enabled = $enabled;
                                super(1);
                            }

                            public final SolutionsHubConfig invoke(SolutionsHubConfig config) {
                                Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                                return SolutionsHubConfig.copy$default((SolutionsHubConfig)config, null, (boolean)false, null, null, (boolean)false, (boolean)this.$enabled, (boolean)false, (int)0, (int)0, (boolean)false, (boolean)false, (boolean)false, (boolean)false, (int)8159, null);
                            }
                        }, (Continuation)this);
                        if (v2 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl31
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl31:
                        // 2 sources

                        return v2;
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

    public static final /* synthetic */ AuthzEngine access$getAuthzEngine$p(AutomaticSystemOptimizationsMutations $this) {
        return $this.authzEngine;
    }

    public static final /* synthetic */ ConfigDao access$getConfigDao$p(AutomaticSystemOptimizationsMutations $this) {
        return $this.configDao;
    }
}

