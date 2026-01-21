/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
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
package com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.SetIsMigratingInstanceResultDTO;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/SetIsMigratingInstanceMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "authManager", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;)V", "set", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/SetIsMigratingInstanceResultDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SetIsMigratingInstanceMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AuthManager authManager;

    @Inject
    public SetIsMigratingInstanceMutations(@NotNull CloudBridgeScopes scopes, @NotNull ConfigDao configDao, @NotNull AuthManager authManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)authManager, (String)"authManager");
        this.scopes = scopes;
        this.configDao = configDao;
        this.authManager = authManager;
    }

    @NotNull
    public final DataFetcher<CompletionStage<SetIsMigratingInstanceResultDTO>> set() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super SetIsMigratingInstanceResultDTO>, Object>(this, null){
            boolean Z$0;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ SetIsMigratingInstanceMutations this$0;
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
                        this.L$0 = env;
                        this.label = 1;
                        v0 = AuthManager.isAuthOnPartner$default((AuthManager)SetIsMigratingInstanceMutations.access$getAuthManager$p(this.this$0), (RoleAction)RoleAction.ADMIN, (DataFetchingEnvironment)env, (boolean)false, (Continuation)((Continuation)this), (int)4, null);
                        if (v0 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        v1 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v1);
                        inputMap = (Map)v1;
                        var5_5 = inputMap.get("isMigratingInstance");
                        Intrinsics.checkNotNull(var5_5, (String)"null cannot be cast to non-null type kotlin.Boolean");
                        isMigratingInstance = (Boolean)var5_5;
                        this.L$0 = null;
                        this.Z$0 = isMigratingInstance;
                        this.label = 2;
                        v2 = SetIsMigratingInstanceMutations.access$getConfigDao$p(this.this$0).mutateConfig(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Function1)new Function1<SolutionsHubConfig, SolutionsHubConfig>(isMigratingInstance != false){
                            final /* synthetic */ boolean $isMigratingInstance;
                            {
                                this.$isMigratingInstance = $isMigratingInstance;
                                super(1);
                            }

                            public final SolutionsHubConfig invoke(SolutionsHubConfig it) {
                                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                                return SolutionsHubConfig.copy$default((SolutionsHubConfig)it, null, (boolean)false, null, null, (boolean)false, (boolean)false, (boolean)false, (int)0, (int)0, (boolean)false, (boolean)this.$isMigratingInstance, (boolean)false, (boolean)false, (int)7167, null);
                            }
                        }, (Continuation)this);
                        if (v2 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl33
                    }
                    case 2: {
                        isMigratingInstance = this.Z$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl33:
                        // 2 sources

                        return new SetIsMigratingInstanceResultDTO(isMigratingInstance != false);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super SetIsMigratingInstanceResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ AuthManager access$getAuthManager$p(SetIsMigratingInstanceMutations $this) {
        return $this.authManager;
    }

    public static final /* synthetic */ ConfigDao access$getConfigDao$p(SetIsMigratingInstanceMutations $this) {
        return $this.configDao;
    }
}

