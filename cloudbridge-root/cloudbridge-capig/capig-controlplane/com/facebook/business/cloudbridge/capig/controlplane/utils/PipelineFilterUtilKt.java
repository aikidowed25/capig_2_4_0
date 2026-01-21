/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.utils;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001\u00a8\u0006\u0005"}, d2={"getBlockedDomainsForAllPipelines", "", "", "pipelineConfigs", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineFilterUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineFilterUtil.kt\ncom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineFilterUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1863#2:25\n1863#2,2:27\n1864#2:29\n1#3:26\n*S KotlinDebug\n*F\n+ 1 PipelineFilterUtil.kt\ncom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineFilterUtilKt\n*L\n10#1:25\n16#1:27,2\n10#1:29\n*E\n"})
public final class PipelineFilterUtilKt {
    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final List<String> getBlockedDomainsForAllPipelines(@NotNull List<PipelineConfig> pipelineConfigs2) {
        Intrinsics.checkNotNullParameter(pipelineConfigs2, (String)"pipelineConfigs");
        List blockedDomains = new ArrayList();
        Iterable $this$forEach$iv = pipelineConfigs2;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            void $this$forEach$iv2;
            Map map;
            ProcessorConfig processorConfig;
            Object v0;
            Object object;
            Object object2;
            Iterable iterable;
            block3: {
                PipelineConfig pipelineConfig = (PipelineConfig)element$iv;
                boolean bl = false;
                iterable = pipelineConfig.getProcessorConfig();
                object2 = iterable.iterator();
                while (object2.hasNext()) {
                    object = object2.next();
                    ProcessorConfig it = (ProcessorConfig)object;
                    boolean bl2 = false;
                    if (!Intrinsics.areEqual((Object)it.getName(), (Object)"P-PipelineServiceEventFilterProcessor")) continue;
                    v0 = object;
                    break block3;
                }
                v0 = null;
            }
            if ((processorConfig = (ProcessorConfig)v0) == null || (map = processorConfig.getCustomConfigs()) == null || (iterable = (EventFilterProcessorConfig)ConversionKt.readConfig((Map)map, (String)EventFilterProcessorConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(EventFilterProcessorConfig.class))) == null || (object2 = iterable.getBlockedDomains()) == null) continue;
            object = (Iterable)object2;
            boolean $i$f$forEach2 = false;
            for (Object element$iv2 : $this$forEach$iv2) {
                String domain = (String)element$iv2;
                boolean bl = false;
                if (blockedDomains.contains(domain)) continue;
                blockedDomains.add(domain);
            }
        }
        return blockedDomains;
    }
}

