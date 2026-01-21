/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PluginProcessorInfo
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.facebook.business.pltv.daos.interfaces.PltvService
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.pipeline.core;

import com.facebook.business.cloudbridge.storage.config.dataobjects.PluginProcessorInfo;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.facebook.business.pltv.daos.interfaces.PltvService;
import com.meta.business.pipeline.core.plugin.processor.PltvFileProcessor;
import com.meta.business.pipeline.core.plugin.processor.StorageBasedEnrichmentProcessor;
import com.meta.business.pipeline.core.plugin.processor.StorageBasedExtractionProcessor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002J\u001e\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/meta/business/pipeline/core/SourcePluginProcessorService;", "", "pltvService", "Lcom/facebook/business/pltv/daos/interfaces/PltvService;", "(Lcom/facebook/business/pltv/daos/interfaces/PltvService;)V", "processors", "", "", "Lcom/facebook/business/pipeline/api/PipelineProcessor;", "getProcessors", "()Ljava/util/Map;", "executeWithProcessors", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "request", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadProcessors", "runPluginProcessor", "pluginInfo", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PluginProcessorInfo;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PluginProcessorInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSourcePluginProcessorService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SourcePluginProcessorService.kt\ncom/meta/business/pipeline/core/SourcePluginProcessorService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1202#2,2:59\n1230#2,4:61\n1797#2,3:65\n1#3:68\n*S KotlinDebug\n*F\n+ 1 SourcePluginProcessorService.kt\ncom/meta/business/pipeline/core/SourcePluginProcessorService\n*L\n28#1:59,2\n28#1:61,4\n41#1:65,3\n*E\n"})
public class SourcePluginProcessorService {
    @NotNull
    private final PltvService pltvService;
    @NotNull
    private final Map<String, PipelineProcessor> processors;

    public SourcePluginProcessorService(@NotNull PltvService pltvService) {
        Intrinsics.checkNotNullParameter((Object)pltvService, (String)"pltvService");
        this.pltvService = pltvService;
        this.processors = this.loadProcessors();
    }

    @NotNull
    public Map<String, PipelineProcessor> getProcessors() {
        return this.processors;
    }

    /*
     * WARNING - void declaration
     */
    private final Map<String, PipelineProcessor> loadProcessors() {
        void $this$associateByTo$iv$iv;
        Object[] objectArray = new PipelineProcessor[]{new PltvFileProcessor(this.pltvService), new StorageBasedEnrichmentProcessor(), new StorageBasedExtractionProcessor()};
        List processors = CollectionsKt.listOf((Object[])objectArray);
        Iterable $this$associateBy$iv = processors;
        boolean $i$f$associateBy = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
        Iterable iterable = $this$associateBy$iv;
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv : $this$associateByTo$iv$iv) {
            void it;
            PipelineProcessor pipelineProcessor = (PipelineProcessor)element$iv$iv;
            Map map2 = destination$iv$iv;
            boolean bl = false;
            map2.put(it.getName(), element$iv$iv);
        }
        return destination$iv$iv;
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object executeWithProcessors(@NotNull PipelineDataRequestVO var1_1, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 7[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private final Object runPluginProcessor(PipelineDataRequestVO request, PluginProcessorInfo pluginInfo, Continuation<? super PipelineDataRequestVO> $completion) {
        PipelineProcessor pipelineProcessor = this.getProcessors().get(pluginInfo.getName());
        if (pipelineProcessor == null) {
            return request;
        }
        PipelineProcessor processor = pipelineProcessor;
        return processor.processWithConfig(request, pluginInfo.getConfigurationJSON(), $completion);
    }

    public static final /* synthetic */ Object access$runPluginProcessor(SourcePluginProcessorService $this, PipelineDataRequestVO request, PluginProcessorInfo pluginInfo, Continuation $completion) {
        return $this.runPluginProcessor(request, pluginInfo, (Continuation<? super PipelineDataRequestVO>)$completion);
    }
}

