/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineDestinationEventFilterConfigs
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineFilterManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineDestinationEventFilterConfigs;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig;
import com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ4\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011J,\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0015J,\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineFilterManager;", "", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "idGenerator", "Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "(Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;)V", "updatePipelineDestinationFilterWithBlockedEvents", "", "tenantId", "", "pipelineId", "destinationId", "blockedEventTypes", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePipelineFilterWithBlockedDomains", "id", "blockedDomains", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePipelineFilterWithBlockedEventTypes", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineFilterManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineFilterManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineFilterManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,151:1\n1#2:152\n230#3,2:153\n*S KotlinDebug\n*F\n+ 1 PipelineFilterManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineFilterManager\n*L\n130#1:153,2\n*E\n"})
public final class PipelineFilterManager {
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final PipelineServiceIdGenerator idGenerator;
    @NotNull
    private final PipelineManager pipelineManager;

    @Inject
    public PipelineFilterManager(@NotNull PipelineDbDao pipelineDbDao, @NotNull PipelineServiceIdGenerator idGenerator, @NotNull PipelineManager pipelineManager) {
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)idGenerator, (String)"idGenerator");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        this.pipelineDbDao = pipelineDbDao;
        this.idGenerator = idGenerator;
        this.pipelineManager = pipelineManager;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object updatePipelineFilterWithBlockedEventTypes(@NotNull String var1_1, @NotNull String var2_2, @NotNull List<String> var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updatePipelineFilterWithBlockedEventTypes.1)) ** GOTO lbl-1000
        var15_5 = $completion;
        if ((var15_5.label & -2147483648) != 0) {
            var15_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineFilterManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updatePipelineFilterWithBlockedEventTypes(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = blockedEventTypes;
                $continuation.label = 1;
                v0 = this.pipelineManager.getPipelineConfig(tenantId, (String)id, (Continuation<? super PipelineConfig>)$continuation);
                if (v0 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                blockedEventTypes = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineFilterManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                pipelineConfig = (PipelineConfig)v0;
                processorConfig = pipelineConfig.getProcessorConfig();
                var9_10 = processorConfig;
                var10_11 = var9_10.iterator();
                while (var10_11.hasNext()) {
                    var11_12 /* !! */  = var10_11.next();
                    it = (ProcessorConfig)var11_12 /* !! */ ;
                    $i$a$-find-PipelineFilterManager$updatePipelineFilterWithBlockedEventTypes$eventFilterProcessorConfig$1 = false;
                    if (!Intrinsics.areEqual((Object)it.getName(), (Object)"P-PipelineServiceEventFilterProcessor")) continue;
                    v1 = var11_12 /* !! */ ;
                    ** GOTO lbl38
                }
                v1 = null;
lbl38:
                // 2 sources

                eventFilterProcessorConfig = v1;
                v2 = hasEventFilterProcessorConfig = eventFilterProcessorConfig != null;
                if (hasEventFilterProcessorConfig) {
                    blockedDomains = eventFilterProcessorConfig != null && (var10_11 = eventFilterProcessorConfig.getCustomConfigs()) != null && (var11_12 /* !! */  = (EventFilterProcessorConfig)ConversionKt.readConfig((Map)var10_11, (String)EventFilterProcessorConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(EventFilterProcessorConfig.class))) != null ? var11_12 /* !! */ .getBlockedDomains() : null;
                    v3 = blockedDomains;
                    if (v3 == null) {
                        v3 = CollectionsKt.emptyList();
                    }
                    newEventFilterProcessorConfig = new EventFilterProcessorConfig(blockedEventTypes, v3);
                    if (eventFilterProcessorConfig != null && (var11_12 /* !! */  = eventFilterProcessorConfig.getCustomConfigs()) != null) {
                        ConversionKt.writeConfig(var11_12 /* !! */ , (String)EventFilterProcessorConfig.Companion.getKey(), (Object)newEventFilterProcessorConfig);
                    }
                } else {
                    newEventFilterProcessorConfig = new EventFilterProcessorConfig(blockedEventTypes, null, 2, null);
                    processorConfigId = this.idGenerator.generateIdForProcessorConfig();
                    newProcessorConfig = new ProcessorConfig(processorConfigId, "P-PipelineServiceEventFilterProcessor", null, 4, null);
                    ConversionKt.writeConfig((Map)newProcessorConfig.getCustomConfigs(), (String)EventFilterProcessorConfig.Companion.getKey(), (Object)newEventFilterProcessorConfig);
                    newProcessorConfigs = new ArrayList<E>();
                    newProcessorConfigs.addAll(processorConfig);
                    newProcessorConfigs.add(newProcessorConfig);
                    pipelineConfig.setProcessorConfig(newProcessorConfigs);
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v4 = this.pipelineDbDao.update(tenantId, pipelineConfig, (Continuation)$continuation);
                if (v4 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl70
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl70:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object updatePipelineFilterWithBlockedDomains(@NotNull String var1_1, @NotNull String var2_2, @NotNull List<String> var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updatePipelineFilterWithBlockedDomains.1)) ** GOTO lbl-1000
        var15_5 = $completion;
        if ((var15_5.label & -2147483648) != 0) {
            var15_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineFilterManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updatePipelineFilterWithBlockedDomains(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = blockedDomains;
                $continuation.label = 1;
                v0 = this.pipelineManager.getPipelineConfig(tenantId, (String)id, (Continuation<? super PipelineConfig>)$continuation);
                if (v0 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                blockedDomains = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineFilterManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                pipelineConfig = (PipelineConfig)v0;
                processorConfig = pipelineConfig.getProcessorConfig();
                var9_10 = processorConfig;
                var10_11 = var9_10.iterator();
                while (var10_11.hasNext()) {
                    var11_12 /* !! */  = var10_11.next();
                    it = (ProcessorConfig)var11_12 /* !! */ ;
                    $i$a$-find-PipelineFilterManager$updatePipelineFilterWithBlockedDomains$eventFilterProcessorConfig$1 = false;
                    if (!Intrinsics.areEqual((Object)it.getName(), (Object)"P-PipelineServiceEventFilterProcessor")) continue;
                    v1 = var11_12 /* !! */ ;
                    ** GOTO lbl38
                }
                v1 = null;
lbl38:
                // 2 sources

                eventFilterProcessorConfig = v1;
                v2 = hasEventFilterProcessorConfig = eventFilterProcessorConfig != null;
                if (hasEventFilterProcessorConfig) {
                    blockedEventTypes = eventFilterProcessorConfig != null && (var10_11 = eventFilterProcessorConfig.getCustomConfigs()) != null && (var11_12 /* !! */  = (EventFilterProcessorConfig)ConversionKt.readConfig((Map)var10_11, (String)EventFilterProcessorConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(EventFilterProcessorConfig.class))) != null ? var11_12 /* !! */ .getBlockedEventTypes() : null;
                    v3 = blockedEventTypes;
                    if (v3 == null) {
                        v3 = CollectionsKt.emptyList();
                    }
                    newEventFilterProcessorConfig = new EventFilterProcessorConfig(v3, blockedDomains);
                    if (eventFilterProcessorConfig != null && (var11_12 /* !! */  = eventFilterProcessorConfig.getCustomConfigs()) != null) {
                        ConversionKt.writeConfig(var11_12 /* !! */ , (String)EventFilterProcessorConfig.Companion.getKey(), (Object)newEventFilterProcessorConfig);
                    }
                } else {
                    newEventFilterProcessorConfig = new EventFilterProcessorConfig(null, var3_3, 1, null);
                    newProcessorConfigId = this.idGenerator.generateIdForProcessorConfig();
                    newProcessorConfig = new ProcessorConfig(newProcessorConfigId, "P-PipelineServiceEventFilterProcessor", null, 4, null);
                    ConversionKt.writeConfig((Map)newProcessorConfig.getCustomConfigs(), (String)EventFilterProcessorConfig.Companion.getKey(), (Object)newEventFilterProcessorConfig);
                    newProcessorConfigs = new ArrayList<E>();
                    newProcessorConfigs.addAll(processorConfig);
                    newProcessorConfigs.add(newProcessorConfig);
                    pipelineConfig.setProcessorConfig(newProcessorConfigs);
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v4 = this.pipelineDbDao.update(tenantId, pipelineConfig, (Continuation)$continuation);
                if (v4 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl70
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl70:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updatePipelineDestinationFilterWithBlockedEvents(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull List<String> var4_4, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updatePipelineDestinationFilterWithBlockedEvents.1)) ** GOTO lbl-1000
        var16_6 = $completion;
        if ((var16_6.label & -2147483648) != 0) {
            var16_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineFilterManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updatePipelineDestinationFilterWithBlockedEvents(null, null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = destinationId;
                $continuation.L$3 = blockedEventTypes;
                $continuation.label = 1;
                v0 = this.pipelineManager.getPipelineConfig(tenantId, (String)pipelineId, (Continuation<? super PipelineConfig>)$continuation);
                if (v0 == var17_8) {
                    return var17_8;
                }
                ** GOTO lbl28
            }
            case 1: {
                blockedEventTypes = (List)$continuation.L$3;
                destinationId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineFilterManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                pipelineConfig = (PipelineConfig)v0;
                pipelineDestinations = pipelineConfig.getDestinationConfig();
                $this$first$iv = pipelineDestinations;
                $i$f$first = false;
                for (T element$iv : $this$first$iv) {
                    destination = (DestinationConfig)element$iv;
                    $i$a$-first-PipelineFilterManager$updatePipelineDestinationFilterWithBlockedEvents$destinationConfig$1 = false;
                    if (!Intrinsics.areEqual((Object)destination.getId(), (Object)destinationId)) continue;
                    ** GOTO lbl38
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
lbl38:
                // 1 sources

                destinationConfig = (DestinationConfig)element$iv;
                newPipelineDestinationFilter = new PipelineDestinationEventFilterConfigs(blockedEventTypes);
                if (blockedEventTypes.isEmpty()) {
                    destinationConfig.getCustomConfigs().remove(PipelineDestinationEventFilterConfigs.Companion.getKey());
                } else {
                    ConversionKt.writeConfig((Map)destinationConfig.getCustomConfigs(), (String)PipelineDestinationEventFilterConfigs.Companion.getKey(), (Object)newPipelineDestinationFilter);
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.pipelineDbDao.update(tenantId, pipelineConfig, (Continuation)$continuation);
                if (v1 == var17_8) {
                    return var17_8;
                }
                ** GOTO lbl57
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl57:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

