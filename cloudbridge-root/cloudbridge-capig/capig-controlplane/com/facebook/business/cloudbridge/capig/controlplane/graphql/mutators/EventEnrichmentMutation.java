/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig
 *  com.facebook.business.cloudbridge.util.EnhanceAdvancedMatchingUtil
 *  com.facebook.business.cloudbridge.util.EventEnrichmentDTO
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig;
import com.facebook.business.cloudbridge.util.EnhanceAdvancedMatchingUtil;
import com.facebook.business.cloudbridge.util.EventEnrichmentDTO;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/EventEnrichmentMutation;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/util/EventEnrichmentDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "enhanceAdvancedMatchingUtil", "Lcom/facebook/business/cloudbridge/util/EnhanceAdvancedMatchingUtil;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;Lcom/facebook/business/cloudbridge/util/EnhanceAdvancedMatchingUtil;)V", "fetcher", "get", "env", "Lgraphql/schema/DataFetchingEnvironment;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class EventEnrichmentMutation
implements DataFetcher<CompletionStage<EventEnrichmentDTO>> {
    @NotNull
    private final TenantAwareConfigDao configDao;
    @NotNull
    private final EnhanceAdvancedMatchingUtil enhanceAdvancedMatchingUtil;
    @NotNull
    private final DataFetcher<CompletionStage<EventEnrichmentDTO>> fetcher;

    @Inject
    public EventEnrichmentMutation(@NotNull CloudBridgeScopes scopes, @NotNull TenantAwareConfigDao configDao, @NotNull EnhanceAdvancedMatchingUtil enhanceAdvancedMatchingUtil) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)enhanceAdvancedMatchingUtil, (String)"enhanceAdvancedMatchingUtil");
        this.configDao = configDao;
        this.enhanceAdvancedMatchingUtil = enhanceAdvancedMatchingUtil;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super EventEnrichmentDTO>, Object>(this, null){
            boolean Z$0;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ EventEnrichmentMutation this$0;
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
                        v0 = (Boolean)env.getArgument("eventEnrichmentInput");
                        if (v0 == null) {
                            throw new IllegalArgumentSGException("eventEnrichmentInput is missing", null, 2, null);
                        }
                        updateEventEnrichment = v0;
                        v1 = EventEnrichmentMutation.access$getConfigDao$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = tenantId;
                        this.Z$0 = updateEventEnrichment;
                        this.label = 1;
                        v2 = v1.forTenant(tenantId).mutateConfig(Reflection.getOrCreateKotlinClass(EventBridgeConfig.class), (Function1)new Function1<EventBridgeConfig, EventBridgeConfig>(updateEventEnrichment != false){
                            final /* synthetic */ boolean $updateEventEnrichment;
                            {
                                this.$updateEventEnrichment = $updateEventEnrichment;
                                super(1);
                            }

                            public final EventBridgeConfig invoke(EventBridgeConfig config) {
                                Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                                return EventBridgeConfig.copy$default((EventBridgeConfig)config, null, (boolean)false, (boolean)this.$updateEventEnrichment, null, (int)11, null);
                            }
                        }, (Continuation)this);
                        if (v2 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl25
                    }
                    case 1: {
                        updateEventEnrichment = this.Z$0;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl25:
                        // 2 sources

                        v3 = EventEnrichmentMutation.access$getEnhanceAdvancedMatchingUtil$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = null;
                        this.label = 2;
                        v4 = v3.getEventEnrichmentDTO((String)var3_4, Boxing.boxBoolean((boolean)(updateEventEnrichment != false)), (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super EventEnrichmentDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public CompletionStage<EventEnrichmentDTO> get(@Nullable DataFetchingEnvironment env) {
        Object object = this.fetcher.get(env);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ TenantAwareConfigDao access$getConfigDao$p(EventEnrichmentMutation $this) {
        return $this.configDao;
    }

    public static final /* synthetic */ EnhanceAdvancedMatchingUtil access$getEnhanceAdvancedMatchingUtil$p(EventEnrichmentMutation $this) {
        return $this.enhanceAdvancedMatchingUtil;
    }
}

