/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventSourceTenantAwareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventTaskState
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
 *  kotlin.jvm.internal.Reflection
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.data.FileEventSourceConfigDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.FileEventSourceConfigDTOKt;
import com.facebook.business.cloudbridge.hub.graphql.data.FileEventTaskStateDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.FileEventSourceQueries;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventSourceTenantAwareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventTaskState;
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
import kotlin.jvm.internal.Reflection;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f0\u000eJ\u0014\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000f0\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/FileEventSourceQueries;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;)V", "getConfigDao", "()Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "logger", "Lmu/KLogger;", "getScopes", "()Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "sourceConfigFetcher", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/FileEventSourceConfigDTO;", "taskStateFetcher", "Lcom/facebook/business/cloudbridge/hub/graphql/data/FileEventTaskStateDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class FileEventSourceQueries {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final TenantAwareConfigDao configDao;
    @NotNull
    private final KLogger logger;

    @Inject
    public FileEventSourceQueries(@NotNull CloudBridgeScopes scopes, @NotNull TenantAwareConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.scopes = scopes;
        this.configDao = configDao;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    @NotNull
    public final CloudBridgeScopes getScopes() {
        return this.scopes;
    }

    @NotNull
    public final TenantAwareConfigDao getConfigDao() {
        return this.configDao;
    }

    @NotNull
    public final DataFetcher<CompletionStage<FileEventSourceConfigDTO>> sourceConfigFetcher() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super FileEventSourceConfigDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ FileEventSourceQueries this$0;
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
                        v0 = env.getArgument("tenantId");
                        Intrinsics.checkNotNull((Object)v0);
                        tenantId = (String)v0;
                        this.label = 1;
                        v1 = this.this$0.getConfigDao().forTenant(tenantId).readConfig(Reflection.getOrCreateKotlinClass(FileEventSourceTenantAwareConfig.class), (Continuation)this);
                        ** if (v1 != var5_2) goto lbl15
lbl14:
                        // 1 sources

                        return var5_2;
lbl15:
                        // 1 sources

                        ** GOTO lbl21
                    }
                    case 1: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v1 = $result;
lbl21:
                            // 2 sources

                            fileEventSourceConfig = (FileEventSourceTenantAwareConfig)v1;
                            var3_4 = FileEventSourceConfigDTOKt.fromConfig(fileEventSourceConfig);
                        }
                        catch (Exception e) {
                            FileEventSourceQueries.access$getLogger$p(this.this$0).error((Throwable)e, (Function0)new Function0<Object>(e){
                                final /* synthetic */ Exception $e;
                                {
                                    this.$e = $e;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Could not query file event source config. " + this.$e.getMessage();
                                }
                            });
                            var3_4 = null;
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super FileEventSourceConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<FileEventTaskStateDTO>> taskStateFetcher() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super FileEventTaskStateDTO>, Object>(this, null){
            int label;
            final /* synthetic */ FileEventSourceQueries this$0;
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
                        this.label = 1;
                        v0 = this.this$0.getConfigDao().readConfig(Reflection.getOrCreateKotlinClass(FileEventTaskState.class), (Continuation)this);
                        ** if (v0 != var4_2) goto lbl11
lbl10:
                        // 1 sources

                        return var4_2;
lbl11:
                        // 1 sources

                        ** GOTO lbl17
                    }
                    case 1: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl17:
                            // 2 sources

                            state = (FileEventTaskState)v0;
                            var2_3 = new FileEventTaskStateDTO(state.getStatus(), state.getStartTime());
                        }
                        catch (Exception e) {
                            FileEventSourceQueries.access$getLogger$p(this.this$0).error((Throwable)e, (Function0)new Function0<Object>(e){
                                final /* synthetic */ Exception $e;
                                {
                                    this.$e = $e;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Could not query FileEventTaskState. " + this.$e.getMessage();
                                }
                            });
                            var2_3 = null;
                        }
                        return var2_3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super FileEventTaskStateDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ KLogger access$getLogger$p(FileEventSourceQueries $this) {
        return $this.logger;
    }
}

