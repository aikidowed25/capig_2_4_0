/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.jobs.AsyncJob
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobContainer
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobName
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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.MigratePartnerFeaturesResultDTO;
import com.facebook.business.cloudbridge.jobs.AsyncJob;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobContainer;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobName;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.core.json.JsonObject;
import java.time.Duration;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/MigratePartnerFeaturesMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "authManager", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;", "asyncJobTriggerService", "Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerService;)V", "migrate", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/MigratePartnerFeaturesResultDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class MigratePartnerFeaturesMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AuthManager authManager;
    @NotNull
    private final AsyncJobTriggerService asyncJobTriggerService;

    @Inject
    public MigratePartnerFeaturesMutations(@NotNull CloudBridgeScopes scopes, @NotNull AuthManager authManager, @NotNull AsyncJobTriggerService asyncJobTriggerService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)authManager, (String)"authManager");
        Intrinsics.checkNotNullParameter((Object)asyncJobTriggerService, (String)"asyncJobTriggerService");
        this.scopes = scopes;
        this.authManager = authManager;
        this.asyncJobTriggerService = asyncJobTriggerService;
    }

    @NotNull
    public final DataFetcher<CompletionStage<MigratePartnerFeaturesResultDTO>> migrate() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super MigratePartnerFeaturesResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ MigratePartnerFeaturesMutations this$0;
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
                        this.L$0 = env;
                        this.label = 1;
                        v0 = AuthManager.isAuthOnPartner$default((AuthManager)MigratePartnerFeaturesMutations.access$getAuthManager$p(this.this$0), (RoleAction)RoleAction.ADMIN, (DataFetchingEnvironment)env, (boolean)false, (Continuation)((Continuation)this), (int)4, null);
                        if (v0 == var10_2) {
                            return var10_2;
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
                        var5_5 = inputMap.get("migrationId");
                        Intrinsics.checkNotNull(var5_5, (String)"null cannot be cast to non-null type kotlin.String");
                        migrationId = (String)var5_5;
                        jobParam = new JsonObject().put("migrationId", (Object)migrationId);
                        v2 = MigratePartnerFeaturesMutations.access$getAsyncJobTriggerService$p(this.this$0);
                        var6_7 = JobName.DOMAIN_MIGRATION;
                        var7_8 = JobContainer.HUB;
                        var8_9 = jobParam.encode();
                        var9_10 = Duration.ofMinutes(130L);
                        Intrinsics.checkNotNull((Object)var9_10);
                        Intrinsics.checkNotNull((Object)var8_9);
                        this.L$0 = migrationId;
                        this.label = 2;
                        v3 = v2.triggerAsyncJob(new AsyncJob(var6_7, var7_8, null, null, var9_10, var8_9, null, false, 204, null), (Continuation)this);
                        if (v3 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl40
                    }
                    case 2: {
                        migrationId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl40:
                        // 2 sources

                        return new MigratePartnerFeaturesResultDTO(migrationId);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super MigratePartnerFeaturesResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ AuthManager access$getAuthManager$p(MigratePartnerFeaturesMutations $this) {
        return $this.authManager;
    }

    public static final /* synthetic */ AsyncJobTriggerService access$getAsyncJobTriggerService$p(MigratePartnerFeaturesMutations $this) {
        return $this.asyncJobTriggerService;
    }
}

