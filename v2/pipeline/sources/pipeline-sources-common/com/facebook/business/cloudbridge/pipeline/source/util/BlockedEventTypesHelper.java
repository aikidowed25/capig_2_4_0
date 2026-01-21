/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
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
package com.facebook.business.cloudbridge.pipeline.source.util;

import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.pipeline.source.util.BlockedEventTypesHelper;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/util/BlockedEventTypesHelper;", "", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDaoCacheWrapper;", "(Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDaoCacheWrapper;)V", "getBlockedEventTypesForDataSource", "", "", "tenantId", "datasourceId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nBlockedEventTypesHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockedEventTypesHelper.kt\ncom/facebook/business/cloudbridge/pipeline/source/util/BlockedEventTypesHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1863#2:46\n1863#2,2:48\n1864#2:50\n1#3:47\n*S KotlinDebug\n*F\n+ 1 BlockedEventTypesHelper.kt\ncom/facebook/business/cloudbridge/pipeline/source/util/BlockedEventTypesHelper\n*L\n29#1:46\n35#1:48,2\n29#1:50\n*E\n"})
public final class BlockedEventTypesHelper {
    @NotNull
    private final PipelineDbDaoCacheWrapper pipelineDbDao;

    @Inject
    public BlockedEventTypesHelper(@NotNull PipelineDbDaoCacheWrapper pipelineDbDao) {
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        this.pipelineDbDao = pipelineDbDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getBlockedEventTypesForDataSource(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super List<String>> $completion) {
        if (!($completion instanceof getBlockedEventTypesForDataSource.1)) ** GOTO lbl-1000
        var23_4 = $completion;
        if ((var23_4.label & -2147483648) != 0) {
            var23_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ BlockedEventTypesHelper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getBlockedEventTypesForDataSource(null, null, (Continuation<? super List<String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var24_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.pipelineDbDao.getPipelinesForDataSource(var1_1, (String)datasourceId, (Continuation)$continuation);
                if (v0 == var24_6) {
                    return var24_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if ((var5_8 = (Collection)(pipelines = (List)v0)) == null || var5_8.isEmpty() != false) {
                    return null;
                }
                blockedEventTypes = new LinkedHashSet<E>();
                $this$forEach$iv = pipelines;
                $i$f$forEach = false;
                for (T element$iv : $this$forEach$iv) {
                    pipeline = (PipelineConfig)element$iv;
                    $i$a$-forEach-BlockedEventTypesHelper$getBlockedEventTypesForDataSource$2 = false;
                    var12_15 = pipeline.getProcessorConfig();
                    var13_16 = var12_15.iterator();
                    while (var13_16.hasNext()) {
                        var14_17 = var13_16.next();
                        it = (ProcessorConfig)var14_17;
                        $i$a$-find-BlockedEventTypesHelper$getBlockedEventTypesForDataSource$2$1 = false;
                        if (!Intrinsics.areEqual((Object)it.getName(), (Object)"P-PipelineServiceEventFilterProcessor")) continue;
                        v1 = var14_17;
                        ** GOTO lbl38
                    }
                    v1 = null;
lbl38:
                    // 2 sources

                    if ((var17_22 = (ProcessorConfig)v1) == null || (var18_23 = var17_22.getCustomConfigs()) == null || (var12_15 = (EventFilterProcessorConfig)ConversionKt.readConfig((Map)var18_23, (String)EventFilterProcessorConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(EventFilterProcessorConfig.class))) == null || (var13_16 = var12_15.getBlockedEventTypes()) == null) continue;
                    $this$forEach$iv = (Iterable)var13_16;
                    $i$f$forEach = false;
                    for (T element$iv : $this$forEach$iv) {
                        blockedEventType = (String)element$iv;
                        $i$a$-forEach-BlockedEventTypesHelper$getBlockedEventTypesForDataSource$2$2 = false;
                        if (blockedEventTypes.contains(blockedEventType)) continue;
                        blockedEventTypes.add(blockedEventType);
                    }
                }
                return CollectionsKt.toList((Iterable)blockedEventTypes);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

