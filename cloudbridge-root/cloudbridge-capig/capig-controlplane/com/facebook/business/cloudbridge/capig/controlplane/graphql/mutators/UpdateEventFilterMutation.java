/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventFilterDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventFilterStateDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.UpdateEventFilterResultDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineFilterManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J0\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0082@\u00a2\u0006\u0002\u0010\u0019J(\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0082@\u00a2\u0006\u0002\u0010\u001bJ0\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0082@\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/UpdateEventFilterMutation;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/UpdateEventFilterResultDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "pipelineFilterManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineFilterManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineFilterManager;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "updatePipeline", "", "tenantId", "", "dataSourceId", "eventName", "eventFilterState", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventFilterStateDTO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventFilterStateDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePipelinesForAllDataSources", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventFilterStateDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePipelinesForDataSource", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class UpdateEventFilterMutation
implements DataFetcher<CompletionStage<UpdateEventFilterResultDTO>> {
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final PipelineFilterManager pipelineFilterManager;
    @NotNull
    private final DataFetcher<CompletionStage<UpdateEventFilterResultDTO>> fetcher;

    @Inject
    public UpdateEventFilterMutation(@NotNull CloudBridgeScopes scopes, @NotNull PipelineDbDao pipelineDbDao, @NotNull DataSourceDbDao dataSourceDbDao, @NotNull PipelineFilterManager pipelineFilterManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineFilterManager, (String)"pipelineFilterManager");
        this.pipelineDbDao = pipelineDbDao;
        this.dataSourceDbDao = dataSourceDbDao;
        this.pipelineFilterManager = pipelineFilterManager;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super UpdateEventFilterResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UpdateEventFilterMutation this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var18_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        var5_5 = inputAsMap = (Map)v0;
                        key$iv = "pixelIds";
                        $i$f$getListOfType = false;
                        v1 = $this$getListOfType$iv.get(key$iv);
                        if (v1 == null) ** GOTO lbl32
                        it$iv = v1;
                        $i$a$-let-AsListOfTypeKt$getListOfType$1$iv = false;
                        $this$asListOfType$iv$iv = (List<E>)it$iv;
                        $i$f$asListOfType = false;
                        $this$all$iv$iv$iv = $this$asListOfType$iv$iv;
                        $i$f$all = false;
                        if (!($this$all$iv$iv$iv instanceof Collection) || !((Collection)$this$all$iv$iv$iv).isEmpty()) ** GOTO lbl22
                        v2 = true;
                        ** GOTO lbl30
lbl22:
                        // 1 sources

                        var14_16 = $this$all$iv$iv$iv.iterator();
                        while (var14_16.hasNext()) {
                            it$iv$iv = element$iv$iv$iv = var14_16.next();
                            $i$a$-all-AsListOfTypeKt$asListOfType$1$iv$iv = false;
                            if (it$iv$iv instanceof String) continue;
                            v2 = false;
                            ** GOTO lbl30
                        }
                        v2 = true;
lbl30:
                        // 3 sources

                        v3 = v2 ? $this$asListOfType$iv$iv : null;
                        ** GOTO lbl33
lbl32:
                        // 1 sources

                        v3 = null;
lbl33:
                        // 2 sources

                        pixelIds = v3;
                        v4 = inputAsMap.get("eventName");
                        Intrinsics.checkNotNull(v4, (String)"null cannot be cast to non-null type kotlin.String");
                        eventName = (String)v4;
                        $i$f$getListOfType = inputAsMap.get("filterState");
                        Intrinsics.checkNotNull($i$f$getListOfType, (String)"null cannot be cast to non-null type kotlin.String");
                        eventFilterState = EventFilterStateDTO.Companion.from((String)$i$f$getListOfType);
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        var8_9 = tenantId;
                        if (!((var8_9 == null || var8_9.length() == 0) == false)) {
                            $i$a$-require-UpdateEventFilterMutation$fetcher$1$1 = false;
                            var9_11 = "Null or blank tenantId passed.";
                            throw new IllegalArgumentException(var9_11.toString());
                        }
                        var8_9 = pixelIds;
                        if (!(var8_9 == null || var8_9.isEmpty() != false)) break;
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        v5 = UpdateEventFilterMutation.access$updatePipelinesForAllDataSources(this.this$0, tenantId, eventName, eventFilterState, (Continuation)this);
                        if (v5 == var18_2) {
                            return var18_2;
                        }
                        ** GOTO lbl57
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl57:
                        // 2 sources

                        v6 = (UpdateEventFilterResultDTO)v5;
                        ** GOTO lbl69
                    }
                }
                Intrinsics.checkNotNull((Object)tenantId);
                this.label = 2;
                v7 = UpdateEventFilterMutation.access$updatePipelinesForDataSource(this.this$0, tenantId, (String)pixelIds.get(0), eventName, eventFilterState, (Continuation)this);
                if (v7 == var18_2) {
                    return var18_2;
                }
                ** GOTO lbl68
                {
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl68:
                        // 2 sources

                        v6 = (UpdateEventFilterResultDTO)v7;
lbl69:
                        // 2 sources

                        return v6;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super UpdateEventFilterResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final Object updatePipelinesForAllDataSources(String tenantId, String eventName, EventFilterStateDTO eventFilterState, Continuation<? super UpdateEventFilterResultDTO> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super UpdateEventFilterResultDTO>, Object>(this, tenantId, eventFilterState, eventName, null){
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            final /* synthetic */ UpdateEventFilterMutation this$0;
            final /* synthetic */ String $tenantId;
            final /* synthetic */ EventFilterStateDTO $eventFilterState;
            final /* synthetic */ String $eventName;
            {
                this.this$0 = $receiver;
                this.$tenantId = $tenantId;
                this.$eventFilterState = $eventFilterState;
                this.$eventName = $eventName;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var14_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = UpdateEventFilterMutation.access$getDataSourceDbDao$p(this.this$0).getAllForTenant(this.$tenantId, (Continuation)this);
                        if (v0 == var14_2) {
                            return var14_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        dataSourceIds = (List)v0;
                        var3_4 = dataSourceIds;
                        var4_5 /* !! */  = this.this$0;
                        var5_6 = this.$tenantId;
                        var6_7 = this.$eventName;
                        var7_8 = this.$eventFilterState;
                        $i$f$forEach = false;
                        var9_11 = $this$forEach$iv.iterator();
lbl21:
                        // 3 sources

                        while (var9_11.hasNext()) {
                            element$iv = var9_11.next();
                            dataSourceConfig = (DataSourceConfig)element$iv;
                            $i$a$-forEach-UpdateEventFilterMutation$updatePipelinesForAllDataSources$2$1 = false;
                            this.L$0 = var4_5 /* !! */ ;
                            this.L$1 = var5_6;
                            this.L$2 = var6_7;
                            this.L$3 = var7_8;
                            this.L$4 = var9_11;
                            this.label = 2;
                            v1 = UpdateEventFilterMutation.access$updatePipeline(var4_5 /* !! */ , var5_6, dataSourceConfig.getId(), var6_7, var7_8, (Continuation)this);
                            if (v1 != var14_2) continue;
                            return var14_2;
                        }
                        break;
                    }
                    case 2: {
                        $i$f$forEach = false;
                        $i$a$-forEach-UpdateEventFilterMutation$updatePipelinesForAllDataSources$2$1 = false;
                        var9_11 = (Iterator<T>)this.L$4;
                        var7_8 = (EventFilterStateDTO)this.L$3;
                        var6_7 = (String)this.L$2;
                        var5_6 = (String)this.L$1;
                        var4_5 /* !! */  = (UpdateEventFilterMutation)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
                        ** GOTO lbl21
                    }
                }
                v2 = this.$eventFilterState;
                if (v2 != null) {
                    var4_5 /* !! */  = v2;
                    var5_6 = this.$eventName;
                    it /* !! */  = var4_5 /* !! */ ;
                    $i$a$-let-UpdateEventFilterMutation$updatePipelinesForAllDataSources$2$2 = false;
                    v3 = new EventFilterDTO(var5_6, null, (EventFilterStateDTO)it /* !! */ );
                } else {
                    v3 = null;
                }
                var13_15 = v3;
                return new UpdateEventFilterResultDTO(var13_15);
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super UpdateEventFilterResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    private final Object updatePipelinesForDataSource(String tenantId, String dataSourceId, String eventName, EventFilterStateDTO eventFilterState, Continuation<? super UpdateEventFilterResultDTO> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super UpdateEventFilterResultDTO>, Object>(this, tenantId, dataSourceId, eventName, eventFilterState, null){
            int label;
            final /* synthetic */ UpdateEventFilterMutation this$0;
            final /* synthetic */ String $tenantId;
            final /* synthetic */ String $dataSourceId;
            final /* synthetic */ String $eventName;
            final /* synthetic */ EventFilterStateDTO $eventFilterState;
            {
                this.this$0 = $receiver;
                this.$tenantId = $tenantId;
                this.$dataSourceId = $dataSourceId;
                this.$eventName = $eventName;
                this.$eventFilterState = $eventFilterState;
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
                        this.label = 1;
                        v0 = UpdateEventFilterMutation.access$updatePipeline(this.this$0, this.$tenantId, this.$dataSourceId, this.$eventName, this.$eventFilterState, (Continuation)this);
                        if (v0 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        v1 = this.$eventFilterState;
                        if (v1 != null) {
                            var2_3 = v1;
                            var3_4 = this.$eventName;
                            var4_5 = this.$dataSourceId;
                            it = var2_3;
                            $i$a$-let-UpdateEventFilterMutation$updatePipelinesForDataSource$2$1 = false;
                            v2 = new EventFilterDTO(var3_4, var4_5, it);
                        } else {
                            v2 = null;
                        }
                        var7_8 = v2;
                        return new UpdateEventFilterResultDTO(var7_8);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super UpdateEventFilterResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    private final Object updatePipeline(String tenantId, String dataSourceId, String eventName, EventFilterStateDTO eventFilterState, Continuation<? super Unit> $completion) {
        Object object = CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, tenantId, dataSourceId, eventFilterState, eventName, null){
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ UpdateEventFilterMutation this$0;
            final /* synthetic */ String $tenantId;
            final /* synthetic */ String $dataSourceId;
            final /* synthetic */ EventFilterStateDTO $eventFilterState;
            final /* synthetic */ String $eventName;
            {
                this.this$0 = $receiver;
                this.$tenantId = $tenantId;
                this.$dataSourceId = $dataSourceId;
                this.$eventFilterState = $eventFilterState;
                this.$eventName = $eventName;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var12_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = UpdateEventFilterMutation.access$getPipelineDbDao$p(this.this$0).getPipelineIdsForDataSource(this.$tenantId, this.$dataSourceId, (Continuation)this);
                        if (v0 == var12_2) {
                            return var12_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        existingPipeline = (String)CollectionsKt.first((List)((List)v0));
                        this.L$0 = existingPipeline;
                        this.label = 2;
                        v1 = UpdateEventFilterMutation.access$getPipelineDbDao$p(this.this$0).getById(this.$tenantId, existingPipeline, (Continuation)this);
                        if (v1 == var12_2) {
                            return var12_2;
                        }
                        ** GOTO lbl24
                    }
                    case 2: {
                        existingPipeline = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl24:
                        // 2 sources

                        if ((v2 /* !! */  = (existingPipeliineConfig = (PipelineConfig)v1)) == null || (v2 /* !! */  = v2 /* !! */ .getProcessorConfig()) == null) ** GOTO lbl35
                        var7_5 = (Iterable)v2 /* !! */ ;
                        for (T var9_7 : var7_5) {
                            it = (ProcessorConfig)var9_7;
                            $i$a$-find-UpdateEventFilterMutation$updatePipeline$2$existingEventFilterProcessorConfig$1 = false;
                            if (!Intrinsics.areEqual((Object)it.getName(), (Object)"P-PipelineServiceEventFilterProcessor")) continue;
                            v3 = var9_7;
                            ** GOTO lbl33
                        }
                        v3 = null;
lbl33:
                        // 2 sources

                        v4 = v3;
                        ** GOTO lbl36
lbl35:
                        // 1 sources

                        v4 = null;
lbl36:
                        // 2 sources

                        v5 = existingEventFilterProcessorConfig = v4;
                        v6 = oldCustomConfigs = v5 != null ? v5.getCustomConfigs() : null;
                        v7 = oldBlockedEventConfig = v6 != null ? (EventFilterProcessorConfig)ConversionKt.readConfig((Map)v6, (String)EventFilterProcessorConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(EventFilterProcessorConfig.class)) : null;
                        if (this.$eventFilterState == EventFilterStateDTO.PUBLISH) {
                            v8 = oldBlockedEventConfig;
                            v9 = v8 != null && (v8 = v8.getBlockedEventTypes()) != null ? v8.contains(this.$eventName) : false;
                            if (v9) {
                                types = CollectionsKt.toMutableList((Collection)oldBlockedEventConfig.getBlockedEventTypes());
                                types.remove(this.$eventName);
                                this.L$0 = existingPipeline;
                                this.L$1 = oldBlockedEventConfig;
                                this.label = 3;
                                v10 = UpdateEventFilterMutation.access$getPipelineFilterManager$p(this.this$0).updatePipelineFilterWithBlockedEventTypes(this.$tenantId, existingPipeline, (List<String>)types, (Continuation<? super Unit>)((Continuation)this));
                                if (v10 == var12_2) {
                                    return var12_2;
                                }
                            }
                        }
                        ** GOTO lbl58
                    }
                    case 3: {
                        oldBlockedEventConfig = (EventFilterProcessorConfig)this.L$1;
                        existingPipeline = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl58:
                        // 2 sources

                        if (this.$eventFilterState == EventFilterStateDTO.DROP) {
                            v11 = oldBlockedEventConfig;
                            if (!(v11 != null && (v11 = v11.getBlockedEventTypes()) != null ? v11.contains(this.$eventName) : false)) {
                                v12 = oldBlockedEventConfig;
                                if (v12 == null || (v12 = v12.getBlockedEventTypes()) == null || (v12 = CollectionsKt.toMutableList((Collection)((Collection)v12))) == null) {
                                    v12 = new ArrayList<E>();
                                }
                                types = v12;
                                types.add(this.$eventName);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 4;
                                v13 = UpdateEventFilterMutation.access$getPipelineFilterManager$p(this.this$0).updatePipelineFilterWithBlockedEventTypes(this.$tenantId, (String)var2_3, (List<String>)types, (Continuation<? super Unit>)((Continuation)this));
                                if (v13 == var12_2) {
                                    return var12_2;
                                }
                            }
                        }
                        ** GOTO lbl77
                    }
                    case 4: {
                        ResultKt.throwOnFailure((Object)$result);
                        v13 = $result;
lbl77:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public CompletionStage<UpdateEventFilterResultDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$updatePipelinesForAllDataSources(UpdateEventFilterMutation $this, String tenantId, String eventName, EventFilterStateDTO eventFilterState, Continuation $completion) {
        return $this.updatePipelinesForAllDataSources(tenantId, eventName, eventFilterState, (Continuation<? super UpdateEventFilterResultDTO>)$completion);
    }

    public static final /* synthetic */ DataSourceDbDao access$getDataSourceDbDao$p(UpdateEventFilterMutation $this) {
        return $this.dataSourceDbDao;
    }

    public static final /* synthetic */ Object access$updatePipeline(UpdateEventFilterMutation $this, String tenantId, String dataSourceId, String eventName, EventFilterStateDTO eventFilterState, Continuation $completion) {
        return $this.updatePipeline(tenantId, dataSourceId, eventName, eventFilterState, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$updatePipelinesForDataSource(UpdateEventFilterMutation $this, String tenantId, String dataSourceId, String eventName, EventFilterStateDTO eventFilterState, Continuation $completion) {
        return $this.updatePipelinesForDataSource(tenantId, dataSourceId, eventName, eventFilterState, (Continuation<? super UpdateEventFilterResultDTO>)$completion);
    }

    public static final /* synthetic */ PipelineDbDao access$getPipelineDbDao$p(UpdateEventFilterMutation $this) {
        return $this.pipelineDbDao;
    }

    public static final /* synthetic */ PipelineFilterManager access$getPipelineFilterManager$p(UpdateEventFilterMutation $this) {
        return $this.pipelineFilterManager;
    }
}

