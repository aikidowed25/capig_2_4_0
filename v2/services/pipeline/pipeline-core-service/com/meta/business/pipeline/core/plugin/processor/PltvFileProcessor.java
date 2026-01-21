/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$CustomData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$OriginalEventData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineProcessor$DefaultImpls
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.facebook.business.pltv.daos.interfaces.PltvService
 *  com.facebook.business.pltv.vos.PltvAmount
 *  com.facebook.business.pltv.vos.PltvAppendValueEvent
 *  com.facebook.business.pltv.vos.PltvEvent
 *  kotlin.Metadata
 *  kotlin.NotImplementedError
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.pipeline.core.plugin.processor;

import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.facebook.business.pltv.daos.interfaces.PltvService;
import com.facebook.business.pltv.vos.PltvAmount;
import com.facebook.business.pltv.vos.PltvAppendValueEvent;
import com.facebook.business.pltv.vos.PltvEvent;
import com.meta.business.pipeline.core.plugin.processor.PltvFileProcessor;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\u0011H\u0002J\f\u0010\u0014\u001a\u00020\u0011*\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/meta/business/pipeline/core/plugin/processor/PltvFileProcessor;", "Lcom/facebook/business/pipeline/api/PipelineProcessor;", "pltvService", "Lcom/facebook/business/pltv/daos/interfaces/PltvService;", "(Lcom/facebook/business/pltv/daos/interfaces/PltvService;)V", "currentTimeForEvent", "", "process", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "data", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processWithConfig", "config", "", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toPltvAmount", "Lcom/facebook/business/pltv/vos/PltvAmount;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "toPltvEvent", "Lcom/facebook/business/pltv/vos/PltvEvent;", "toServerSideEvent", "Lcom/facebook/business/pltv/vos/PltvAppendValueEvent;", "Companion", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPltvFileProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PltvFileProcessor.kt\ncom/meta/business/pipeline/core/plugin/processor/PltvFileProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n295#2,2:127\n295#2,2:129\n1611#2,9:131\n1863#2:140\n1864#2:142\n1620#2:143\n1611#2,9:144\n1863#2:153\n1864#2:155\n1620#2:156\n1557#2:157\n1628#2,3:158\n1#3:141\n1#3:154\n*S KotlinDebug\n*F\n+ 1 PltvFileProcessor.kt\ncom/meta/business/pipeline/core/plugin/processor/PltvFileProcessor\n*L\n40#1:127,2\n42#1:129,2\n49#1:131,9\n49#1:140\n49#1:142\n49#1:143\n56#1:144,9\n56#1:153\n56#1:155\n56#1:156\n62#1:157\n62#1:158,3\n49#1:141\n56#1:154\n*E\n"})
public final class PltvFileProcessor
implements PipelineProcessor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final PltvService pltvService;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final Set<String> acquisitionEventNames;

    public PltvFileProcessor(@NotNull PltvService pltvService) {
        Intrinsics.checkNotNullParameter((Object)pltvService, (String)"pltvService");
        this.pltvService = pltvService;
    }

    @Nullable
    public Object process(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
        throw new NotImplementedError("Please call processWithConfig instead.");
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public Object processWithConfig(@NotNull PipelineDataRequestVO var1_1, @NotNull String var2_2, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[CASE]], but top level block is 6[SWITCH]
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

    private final PltvEvent toPltvEvent(ServerSideEvent $this$toPltvEvent) {
        PltvEvent pltvEvent;
        if (CollectionsKt.contains((Iterable)acquisitionEventNames, (Object)$this$toPltvEvent.getEventName())) {
            Object object;
            String string = $this$toPltvEvent.getEventTime();
            ServerSideEvent.CustomData customData = $this$toPltvEvent.getCustomData();
            pltvEvent = new PltvEvent(string != null ? Long.parseLong(string) : this.currentTimeForEvent(), $this$toPltvEvent.getEventId(), customData != null ? customData.getOrderId() : null, $this$toPltvEvent.getEventName(), (object = $this$toPltvEvent.getUserData()) != null && (object = object.getExternalId()) != null ? (String)CollectionsKt.firstOrNull((List)object) : null, null, null, null, null, null);
        } else {
            pltvEvent = null;
        }
        return pltvEvent;
    }

    private final PltvAmount toPltvAmount(ServerSideEvent $this$toPltvAmount) {
        PltvAmount pltvAmount;
        Object pltv;
        Object object = $this$toPltvAmount.getCustomData();
        if (object == null || (object = object.getPredictedLtv()) == null) {
            ServerSideEvent.CustomData customData = $this$toPltvAmount.getCustomData();
            object = customData != null ? customData.getValue() : null;
        }
        if ((pltv = object) != null) {
            Object object2;
            String string = $this$toPltvAmount.getEventTime();
            ServerSideEvent.CustomData customData = $this$toPltvAmount.getCustomData();
            pltvAmount = new PltvAmount(string != null ? Long.parseLong(string) : this.currentTimeForEvent(), (object2 = $this$toPltvAmount.getUserData()) != null && (object2 = object2.getExternalId()) != null ? (String)CollectionsKt.firstOrNull((List)object2) : null, $this$toPltvAmount.getEventName(), Float.parseFloat((String)pltv), customData != null ? customData.getCurrency() : null);
        } else {
            pltvAmount = null;
        }
        return pltvAmount;
    }

    private final ServerSideEvent toServerSideEvent(PltvAppendValueEvent $this$toServerSideEvent) {
        String string = String.valueOf(this.currentTimeForEvent());
        String string2 = $this$toServerSideEvent.getPltvEvent().getEventName();
        String string3 = $this$toServerSideEvent.getPltvEvent().getEventId();
        String string4 = $this$toServerSideEvent.getPltvEvent().getOrderId();
        ServerSideEvent.OriginalEventData originalEventData = new ServerSideEvent.OriginalEventData(string2, null, string4, string3, 2, null);
        string3 = String.valueOf($this$toServerSideEvent.getPltvAmount().getAmount());
        String string5 = $this$toServerSideEvent.getPltvAmount().getCurrency();
        if (string5 == null) {
            string5 = "USD";
        }
        string4 = string5;
        string2 = new ServerSideEvent.CustomData(null, string4, null, null, null, null, null, null, string3, null, null, null, null, null, null, null, null, 130813, null);
        return new ServerSideEvent("AppendValue", null, (ServerSideEvent.CustomData)string2, null, null, Boolean.valueOf(false), null, null, null, null, null, null, null, null, null, null, null, null, null, originalEventData, null, string, false, null, 14155738, null);
    }

    private final long currentTimeForEvent() {
        return System.currentTimeMillis() / 1000L;
    }

    @NotNull
    public String getName() {
        return PipelineProcessor.DefaultImpls.getName((PipelineProcessor)this);
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineProcessor.DefaultImpls.stop((PipelineProcessor)this, $completion);
    }

    static {
        Object[] objectArray = new String[]{"Purchase", "Subscribe", "StartTrial", "CompleteRegistration", "AddPaymentInfo"};
        acquisitionEventNames = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/meta/business/pipeline/core/plugin/processor/PltvFileProcessor$Companion;", "", "()V", "acquisitionEventNames", "", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DataSourceType.values().length];
            try {
                nArray[DataSourceType.META_PIXEL.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DataSourceType.ADVERTISER_HOSTED_PIXEL.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DataSourceType.FILE_PLTV.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

