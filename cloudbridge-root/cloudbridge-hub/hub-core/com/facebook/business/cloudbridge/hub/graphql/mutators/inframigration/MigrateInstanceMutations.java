/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager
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
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.MigrateInstanceResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.MigrateInstanceMutations;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/MigrateInstanceMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "infraMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationService;", "dataMigrationAuthManager", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationService;Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;)V", "logger", "Lmu/KLogger;", "migrateInstance", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/MigrateInstanceResultDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class MigrateInstanceMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final InfraMigrationService infraMigrationService;
    @NotNull
    private final DataMigrationAuthManager dataMigrationAuthManager;
    @NotNull
    private final KLogger logger;

    @Inject
    public MigrateInstanceMutations(@NotNull CloudBridgeScopes scopes, @NotNull InfraMigrationService infraMigrationService, @NotNull DataMigrationAuthManager dataMigrationAuthManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)infraMigrationService, (String)"infraMigrationService");
        Intrinsics.checkNotNullParameter((Object)dataMigrationAuthManager, (String)"dataMigrationAuthManager");
        this.scopes = scopes;
        this.infraMigrationService = infraMigrationService;
        this.dataMigrationAuthManager = dataMigrationAuthManager;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    @NotNull
    public final DataFetcher<CompletionStage<MigrateInstanceResultDTO>> migrateInstance() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super MigrateInstanceResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ MigrateInstanceMutations this$0;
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
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputMap = (Map)v0;
                        var5_5 = inputMap.get("migrationId");
                        Intrinsics.checkNotNull(var5_5, (String)"null cannot be cast to non-null type kotlin.String");
                        migrationId = (String)var5_5;
                        this.L$0 = migrationId;
                        this.label = 1;
                        v1 = MigrateInstanceMutations.access$getDataMigrationAuthManager$p(this.this$0).canUserAdminMigration(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), migrationId, (Continuation)this);
                        if (v1 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl22
                    }
                    case 1: {
                        migrationId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl22:
                        // 2 sources

                        if (!((Boolean)v1).booleanValue()) {
                            throw new ForbiddenSGException("You do not have the permissions to migrate account", null, 2, null);
                        }
                        this.L$0 = migrationId;
                        this.label = 2;
                        v2 = MigrateInstanceMutations.access$getScopes$p(this.this$0).runWithTimeout-rnQQ1Ag(DurationKt.toDuration((int)2, (DurationUnit)DurationUnit.HOURS), (Function1)new Function1<Continuation<? super Unit>, Object>(this.this$0, migrationId, null){
                            int label;
                            final /* synthetic */ MigrateInstanceMutations this$0;
                            final /* synthetic */ String $migrationId;
                            {
                                this.this$0 = $receiver;
                                this.$migrationId = $migrationId;
                                super(1, $completion);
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
                                        this.label = 1;
                                        Object object3 = MigrateInstanceMutations.access$getInfraMigrationService$p(this.this$0).migrateInstance(this.$migrationId, (Continuation<? super Unit>)((Continuation)this));
                                        if (object3 != object2) return Unit.INSTANCE;
                                        return object2;
                                    }
                                    case 1: {
                                        void $result;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object3 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(Continuation<? super Unit> p1) {
                                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                            }
                        }, (Function1)new Function1<Continuation<? super Unit>, Object>(this.this$0, migrationId, null){
                            int label;
                            final /* synthetic */ MigrateInstanceMutations this$0;
                            final /* synthetic */ String $migrationId;
                            {
                                this.this$0 = $receiver;
                                this.$migrationId = $migrationId;
                                super(1, $completion);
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
                                        MigrateInstanceMutations.access$getLogger$p(this.this$0).error((Function0)migrateInstance.1.INSTANCE);
                                        this.label = 1;
                                        Object object3 = MigrateInstanceMutations.access$getInfraMigrationService$p(this.this$0).setMigrationStatusFailed(this.$migrationId, "Migration timed out", (Continuation<? super Unit>)((Continuation)this));
                                        if (object3 != object2) return Unit.INSTANCE;
                                        return object2;
                                    }
                                    case 1: {
                                        void $result;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object3 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(Continuation<? super Unit> p1) {
                                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                            }
                        }, (Continuation)this);
                        if (v2 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl34
                    }
                    case 2: {
                        migrationId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl34:
                        // 2 sources

                        return new MigrateInstanceResultDTO(migrationId);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super MigrateInstanceResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ DataMigrationAuthManager access$getDataMigrationAuthManager$p(MigrateInstanceMutations $this) {
        return $this.dataMigrationAuthManager;
    }

    public static final /* synthetic */ CloudBridgeScopes access$getScopes$p(MigrateInstanceMutations $this) {
        return $this.scopes;
    }

    public static final /* synthetic */ InfraMigrationService access$getInfraMigrationService$p(MigrateInstanceMutations $this) {
        return $this.infraMigrationService;
    }

    public static final /* synthetic */ KLogger access$getLogger$p(MigrateInstanceMutations $this) {
        return $this.logger;
    }
}

