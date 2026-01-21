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
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.DomainFilterConnectionDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.DomainFilterDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.DomainFilterStateDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DomainFiltersQuery;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0082@\u00a2\u0006\u0002\u0010\rJ\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\u0012\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0012*\u00020\u0013H\u0002R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DomainFiltersQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterConnectionDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;)V", "fetcher", "domainFiltersForAllPipelines", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getBlockedDomains", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDomainFiltersQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DomainFiltersQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DomainFiltersQuery\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1#2:58\n1368#3:59\n1454#3,5:60\n1557#3:65\n1628#3,3:66\n*S KotlinDebug\n*F\n+ 1 DomainFiltersQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DomainFiltersQuery\n*L\n40#1:59\n40#1:60,5\n42#1:65\n42#1:66,3\n*E\n"})
public final class DomainFiltersQuery
implements DataFetcher<CompletionStage<DomainFilterConnectionDTO>> {
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final DataFetcher<CompletionStage<DomainFilterConnectionDTO>> fetcher;

    @Inject
    public DomainFiltersQuery(@NotNull CloudBridgeScopes scopes, @NotNull PipelineManager pipelineManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        this.pipelineManager = pipelineManager;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DomainFilterConnectionDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DomainFiltersQuery this$0;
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
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        this.label = 1;
                        Object object3 = DomainFiltersQuery.access$domainFiltersForAllPipelines(this.this$0, tenantId, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DomainFilterConnectionDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object domainFiltersForAllPipelines(String var1_1, Continuation<? super DomainFilterConnectionDTO> $completion) {
        if (!($completion instanceof domainFiltersForAllPipelines.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DomainFiltersQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DomainFiltersQuery.access$domainFiltersForAllPipelines(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = (CharSequence)tenantId;
                if (!((var3_6 == null || var3_6.length() == 0) == false)) {
                    $i$a$-require-DomainFiltersQuery$domainFiltersForAllPipelines$2 = false;
                    $i$a$-require-DomainFiltersQuery$domainFiltersForAllPipelines$2 = "Null or blank tenantId passed.";
                    throw new IllegalArgumentException($i$a$-require-DomainFiltersQuery$domainFiltersForAllPipelines$2.toString());
                }
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.pipelineManager.getPipelineConfigs((String)tenantId, (Continuation<? super List<PipelineConfig>>)$continuation);
                if (v0 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                this = (DomainFiltersQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                pipelineConfigs = (List)v0;
                $this$flatMap$iv = pipelineConfigs;
                $i$f$flatMap = false;
                var7_12 = $this$flatMap$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$flatMapTo = false;
                for (T element$iv$iv : $this$flatMapTo$iv$iv) {
                    it = (PipelineConfig)element$iv$iv;
                    $i$a$-flatMap-DomainFiltersQuery$domainFiltersForAllPipelines$blockedDomains$1 = false;
                    list$iv$iv = this.getBlockedDomains(it);
                    CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                }
                $this$map$iv = CollectionsKt.distinct((Iterable)((List)destination$iv$iv));
                $i$f$map = false;
                $this$flatMapTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    list$iv$iv = (String)item$iv$iv;
                    var14_19 = destination$iv$iv;
                    $i$a$-map-DomainFiltersQuery$domainFiltersForAllPipelines$blockedDomains$2 = false;
                    var14_19.add(new DomainFilterDTO((String)it, null, DomainFilterStateDTO.DROP));
                }
                blockedDomains = (List)destination$iv$iv;
                return new DomainFilterConnectionDTO(blockedDomains);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<DomainFilterConnectionDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    private final List<String> getBlockedDomains(PipelineConfig $this$getBlockedDomains) {
        Map map;
        Object v0;
        Object object;
        Iterable iterable;
        block1: {
            iterable = $this$getBlockedDomains.getProcessorConfig();
            object = iterable.iterator();
            while (object.hasNext()) {
                Object t = object.next();
                ProcessorConfig it = (ProcessorConfig)t;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)it.getName(), (Object)"P-PipelineServiceEventFilterProcessor")) continue;
                v0 = t;
                break block1;
            }
            v0 = null;
        }
        ProcessorConfig processorConfig = v0;
        return processorConfig != null && (map = processorConfig.getCustomConfigs()) != null && (iterable = (EventFilterProcessorConfig)ConversionKt.readConfig((Map)map, (String)EventFilterProcessorConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(EventFilterProcessorConfig.class))) != null && (object = iterable.getBlockedDomains()) != null ? object : CollectionsKt.emptyList();
    }

    public static final /* synthetic */ Object access$domainFiltersForAllPipelines(DomainFiltersQuery $this, String tenantId, Continuation $completion) {
        return $this.domainFiltersForAllPipelines(tenantId, (Continuation<? super DomainFilterConnectionDTO>)$completion);
    }
}

