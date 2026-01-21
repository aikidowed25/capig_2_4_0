/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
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

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.DomainFilterDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.DomainFilterStateDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.UpdateDomainFilterResultDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineFilterManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ6\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0013H\u0082@\u00a2\u0006\u0002\u0010\u0014J\u0019\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J*\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0013H\u0002J*\u0010\u001c\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0013H\u0002J6\u0010\u001d\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0013H\u0082@\u00a2\u0006\u0002\u0010\u0014J(\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0082@\u00a2\u0006\u0002\u0010\u001fR\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/UpdateDomainFilterMutation;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/UpdateDomainFilterResultDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "pipelineFilterManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineFilterManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineFilterManager;)V", "fetcher", "blockDomain", "", "tenantId", "", "pipelineConfigId", "domain", "blockedDomains", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "shouldBlock", "", "domainFilterState", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterStateDTO;", "shouldUnblock", "unblockDomain", "updateAllPipelinesForTenant", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterStateDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class UpdateDomainFilterMutation
implements DataFetcher<CompletionStage<UpdateDomainFilterResultDTO>> {
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final PipelineFilterManager pipelineFilterManager;
    @NotNull
    private final DataFetcher<CompletionStage<UpdateDomainFilterResultDTO>> fetcher;

    @Inject
    public UpdateDomainFilterMutation(@NotNull CloudBridgeScopes scopes, @NotNull PipelineManager pipelineManager, @NotNull PipelineFilterManager pipelineFilterManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)pipelineFilterManager, (String)"pipelineFilterManager");
        this.pipelineManager = pipelineManager;
        this.pipelineFilterManager = pipelineFilterManager;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super UpdateDomainFilterResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UpdateDomainFilterMutation this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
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
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        Map inputAsMap = (Map)object3;
                        V v = inputAsMap.get("domain");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String domain = (String)v;
                        V v2 = inputAsMap.get("filterState");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        DomainFilterStateDTO domainFilterState = DomainFilterStateDTO.Companion.from((String)v2);
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        CharSequence charSequence = tenantId;
                        if (!(!(charSequence == null || charSequence.length() == 0))) {
                            boolean bl = false;
                            String string = "Null or blank tenantId passed.";
                            throw new IllegalArgumentException(string.toString());
                        }
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object4 = UpdateDomainFilterMutation.access$updateAllPipelinesForTenant(this.this$0, tenantId, domain, domainFilterState, (Continuation)this);
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super UpdateDomainFilterResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final Object updateAllPipelinesForTenant(String tenantId, String domain, DomainFilterStateDTO domainFilterState, Continuation<? super UpdateDomainFilterResultDTO> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super UpdateDomainFilterResultDTO>, Object>(this, tenantId, domain, domainFilterState, null){
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            int label;
            final /* synthetic */ UpdateDomainFilterMutation this$0;
            final /* synthetic */ String $tenantId;
            final /* synthetic */ String $domain;
            final /* synthetic */ DomainFilterStateDTO $domainFilterState;
            {
                this.this$0 = $receiver;
                this.$tenantId = $tenantId;
                this.$domain = $domain;
                this.$domainFilterState = $domainFilterState;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var24_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                block0 : switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = UpdateDomainFilterMutation.access$getPipelineManager$p(this.this$0).getPipelineConfigs(this.$tenantId, (Continuation<? super List<PipelineConfig>>)((Continuation)this));
                        if (v0 == var24_2) {
                            return var24_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        var2_3 = (Iterable)v0;
                        var3_4 = this.this$0;
                        var4_5 = this.$domainFilterState;
                        var5_6 = this.$domain;
                        var6_7 = this.$tenantId;
                        $i$f$map = false;
                        var8_9 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        var11_12 = $this$mapTo$iv$iv.iterator();
lbl23:
                        // 2 sources

                        while (var11_12.hasNext()) {
                            item$iv$iv = var11_12.next();
                            var13_14 = (PipelineConfig)item$iv$iv;
                            var23_26 = destination$iv$iv;
                            $i$a$-map-UpdateDomainFilterMutation$updateAllPipelinesForTenant$2$1 = false;
                            var16_18 = pipelineConfig.getProcessorConfig();
                            for (T var18_20 : var16_18) {
                                it = (ProcessorConfig)var18_20;
                                $i$a$-find-UpdateDomainFilterMutation$updateAllPipelinesForTenant$2$1$blockedDomains$1 = false;
                                if (!Intrinsics.areEqual((Object)it.getName(), (Object)"P-PipelineServiceEventFilterProcessor")) continue;
                                v1 = var18_20;
                                ** GOTO lbl36
                            }
                            v1 = null;
lbl36:
                            // 2 sources

                            var21_24 = v1;
                            blockedDomains = var21_24 != null && (var15_17 = var21_24.getCustomConfigs()) != null && (var16_18 = (EventFilterProcessorConfig)ConversionKt.readConfig((Map)var15_17, (String)EventFilterProcessorConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(EventFilterProcessorConfig.class))) != null ? var16_18.getBlockedDomains() : null;
                            shouldUnblock = UpdateDomainFilterMutation.access$shouldUnblock(var3_4, var4_5, var5_6, blockedDomains);
                            shouldBlock = UpdateDomainFilterMutation.access$shouldBlock(var3_4, var4_5, var5_6, blockedDomains);
                            if (!shouldUnblock) break block0;
                            this.L$0 = var3_4;
                            this.L$1 = var4_5;
                            this.L$2 = var5_6;
                            this.L$3 = var6_7;
                            this.L$4 = destination$iv$iv;
                            this.L$5 = var11_12;
                            this.L$6 = var23_26;
                            this.label = 2;
                            v2 = UpdateDomainFilterMutation.access$unblockDomain(var3_4, var6_7, pipelineConfig.getId(), var5_6, blockedDomains, (Continuation)this);
                            if (v2 == var24_2) {
                                return var24_2;
                            }
                            ** GOTO lbl94
                        }
                        break;
                    }
                    case 2: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-UpdateDomainFilterMutation$updateAllPipelinesForTenant$2$1 = false;
                        var23_26 = (Collection)this.L$6;
                        var11_12 = (Iterator<T>)this.L$5;
                        destination$iv$iv = (Collection)this.L$4;
                        var6_7 = (String)this.L$3;
                        var5_6 = (String)this.L$2;
                        var4_5 = (DomainFilterStateDTO)this.L$1;
                        var3_4 = (UpdateDomainFilterMutation)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
                        ** GOTO lbl94
                    }
                }
                if (shouldBlock) {
                    this.L$0 = var3_4;
                    this.L$1 = var4_5;
                    this.L$2 = var5_6;
                    this.L$3 = var6_7;
                    this.L$4 = destination$iv$iv;
                    this.L$5 = var11_12;
                    this.L$6 = var23_26;
                    this.label = 3;
                    v3 = UpdateDomainFilterMutation.access$blockDomain(var3_4, var6_7, pipelineConfig.getId(), var5_6, blockedDomains, (Continuation)this);
                    if (v3 == var24_2) {
                        return var24_2;
                    }
                }
                ** GOTO lbl94
                {
                    case 3: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-UpdateDomainFilterMutation$updateAllPipelinesForTenant$2$1 = false;
                        var23_26 = (Collection)this.L$6;
                        var11_12 = (Iterator)this.L$5;
                        destination$iv$iv = (Collection)this.L$4;
                        var6_7 = (String)this.L$3;
                        var5_6 = (String)this.L$2;
                        var4_5 = (DomainFilterStateDTO)this.L$1;
                        var3_4 = (UpdateDomainFilterMutation)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl94:
                        // 4 sources

                        var23_26.add(Unit.INSTANCE);
                        ** GOTO lbl23
                    }
                }
                (List)destination$iv$iv;
                v4 = this.$domainFilterState;
                Intrinsics.checkNotNull((Object)v4);
                return new UpdateDomainFilterResultDTO(new DomainFilterDTO(this.$domain, null, v4));
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super UpdateDomainFilterResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    private final boolean shouldUnblock(DomainFilterStateDTO domainFilterState, String domain, List<String> blockedDomains) {
        return domainFilterState == DomainFilterStateDTO.PUBLISH && blockedDomains != null && blockedDomains.contains(domain);
    }

    private final boolean shouldBlock(DomainFilterStateDTO domainFilterState, String domain, List<String> blockedDomains) {
        return domainFilterState == DomainFilterStateDTO.DROP && (blockedDomains == null || !blockedDomains.contains(domain));
    }

    private final Object unblockDomain(String tenantId, String pipelineConfigId, String domain, List<String> blockedDomains, Continuation<? super Unit> $completion) {
        List list = blockedDomains;
        if (list == null || (list = CollectionsKt.toMutableList((Collection)list)) == null) {
            list = new ArrayList();
        }
        List domains = list;
        domains.remove(domain);
        Object object = this.pipelineFilterManager.updatePipelineFilterWithBlockedDomains(tenantId, pipelineConfigId, domains, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Object blockDomain(String tenantId, String pipelineConfigId, String domain, List<String> blockedDomains, Continuation<? super Unit> $completion) {
        List list = blockedDomains;
        if (list == null || (list = CollectionsKt.toMutableList((Collection)list)) == null) {
            list = new ArrayList();
        }
        List domains = list;
        domains.add(domain);
        Object object = this.pipelineFilterManager.updatePipelineFilterWithBlockedDomains(tenantId, pipelineConfigId, domains, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public CompletionStage<UpdateDomainFilterResultDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$updateAllPipelinesForTenant(UpdateDomainFilterMutation $this, String tenantId, String domain, DomainFilterStateDTO domainFilterState, Continuation $completion) {
        return $this.updateAllPipelinesForTenant(tenantId, domain, domainFilterState, (Continuation<? super UpdateDomainFilterResultDTO>)$completion);
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(UpdateDomainFilterMutation $this) {
        return $this.pipelineManager;
    }

    public static final /* synthetic */ boolean access$shouldUnblock(UpdateDomainFilterMutation $this, DomainFilterStateDTO domainFilterState, String domain, List blockedDomains) {
        return $this.shouldUnblock(domainFilterState, domain, blockedDomains);
    }

    public static final /* synthetic */ boolean access$shouldBlock(UpdateDomainFilterMutation $this, DomainFilterStateDTO domainFilterState, String domain, List blockedDomains) {
        return $this.shouldBlock(domainFilterState, domain, blockedDomains);
    }

    public static final /* synthetic */ Object access$unblockDomain(UpdateDomainFilterMutation $this, String tenantId, String pipelineConfigId, String domain, List blockedDomains, Continuation $completion) {
        return $this.unblockDomain(tenantId, pipelineConfigId, domain, blockedDomains, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$blockDomain(UpdateDomainFilterMutation $this, String tenantId, String pipelineConfigId, String domain, List blockedDomains, Continuation $completion) {
        return $this.blockDomain(tenantId, pipelineConfigId, domain, blockedDomains, (Continuation<? super Unit>)$completion);
    }
}

