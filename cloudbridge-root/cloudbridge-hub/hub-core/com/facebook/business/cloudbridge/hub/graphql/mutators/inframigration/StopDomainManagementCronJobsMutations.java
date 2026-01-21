/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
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
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.StopDomainManagementCronJobsResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.StopDomainManagementCronJobsMutations;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/StopDomainManagementCronJobsMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "authManager", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "stop", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/StopDomainManagementCronJobsResultDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class StopDomainManagementCronJobsMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AuthManager authManager;
    @NotNull
    private final ConfigDao configDao;

    @Inject
    public StopDomainManagementCronJobsMutations(@NotNull CloudBridgeScopes scopes, @NotNull AuthManager authManager, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)authManager, (String)"authManager");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.scopes = scopes;
        this.authManager = authManager;
        this.configDao = configDao;
    }

    @NotNull
    public final DataFetcher<CompletionStage<StopDomainManagementCronJobsResultDTO>> stop() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super StopDomainManagementCronJobsResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ StopDomainManagementCronJobsMutations this$0;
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
                        this.label = 1;
                        v0 = AuthManager.isAuthOnPartner$default((AuthManager)StopDomainManagementCronJobsMutations.access$getAuthManager$p(this.this$0), (RoleAction)RoleAction.ADMIN, (DataFetchingEnvironment)env, (boolean)false, (Continuation)((Continuation)this), (int)4, null);
                        ** if (v0 != var5_2) goto lbl12
lbl11:
                        // 1 sources

                        return var5_2;
lbl12:
                        // 1 sources

                        ** GOTO lbl18
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl18:
                        // 2 sources

                        this.label = 2;
                        v1 = StopDomainManagementCronJobsMutations.access$getConfigDao$p(this.this$0).readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)this);
                        ** if (v1 != var5_2) goto lbl22
lbl21:
                        // 1 sources

                        return var5_2;
lbl22:
                        // 1 sources

                        ** GOTO lbl28
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl28:
                        // 2 sources

                        if (!(config = (CloudflareConfig)v1).isMigrated()) ** GOTO lbl31
                        v2 = new StopDomainManagementCronJobsResultDTO(true);
                        ** GOTO lbl42
lbl31:
                        // 1 sources

                        this.label = 3;
                        v3 = StopDomainManagementCronJobsMutations.access$getConfigDao$p(this.this$0).mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)stop.result.1.INSTANCE, (Continuation)this);
                        ** if (v3 != var5_2) goto lbl35
lbl34:
                        // 1 sources

                        return var5_2;
lbl35:
                        // 1 sources

                        ** GOTO lbl41
                    }
                    case 3: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl41:
                            // 2 sources

                            v2 = new StopDomainManagementCronJobsResultDTO((result = ((Boolean)v3).booleanValue()) != false);
lbl42:
                            // 2 sources

                            var3_4 = v2;
                        }
                        catch (Exception var4_6) {
                            var3_4 = new StopDomainManagementCronJobsResultDTO(false);
                        }
                        return var3_4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super StopDomainManagementCronJobsResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ AuthManager access$getAuthManager$p(StopDomainManagementCronJobsMutations $this) {
        return $this.authManager;
    }

    public static final /* synthetic */ ConfigDao access$getConfigDao$p(StopDomainManagementCronJobsMutations $this) {
        return $this.configDao;
    }
}

