/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticEventData
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  com.meta.business.cloudbridge.pipeline.observers.DiagnosticEventCode
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticResult;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.PurchaseEventCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils.DiagnosticHelper;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticEventData;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import com.meta.business.cloudbridge.pipeline.observers.DiagnosticEventCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0002H\u0082@\u00a2\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020!H\u0002J0\u0010\"\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010#\u001a\u00020$2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J*\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0096@\u00a2\u0006\u0002\u0010(R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0094D\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006)"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/PurchaseEventCheck;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "diagnosticHelper", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/DiagnosticHelper;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/DiagnosticHelper;)V", "isEventNotification", "", "()Z", "notificationApplication", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getNotificationApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "genPurchaseEventDiagnosticResult", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticResult;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "dataSourceDTO", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDiagnosticEventData", "", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticEventData;", "eventDataSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventDataSnapshot;", "getDiagnosticResult", "status", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "eventData", "runImpl", "subjects", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPurchaseEventCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PurchaseEventCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/PurchaseEventCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n1557#2:126\n1628#2,3:127\n136#3,9:130\n216#3:139\n217#3:141\n145#3:142\n1#4:140\n*S KotlinDebug\n*F\n+ 1 PurchaseEventCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/PurchaseEventCheck\n*L\n40#1:126\n40#1:127,3\n91#1:130,9\n91#1:139\n91#1:141\n91#1:142\n91#1:140\n*E\n"})
public final class PurchaseEventCheck
extends CapigNotificationDiagnosticRule<DataSourceDTO> {
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final DiagnosticHelper diagnosticHelper;
    @NotNull
    private final NotificationApplication notificationApplication;
    private final boolean isEventNotification;
    @NotNull
    private final NotificationSubjectType subjectType;
    @NotNull
    private final NotificationSeverity severity;

    @Inject
    public PurchaseEventCheck(@NotNull MetricsAggregator metricsAggregator, @NotNull DiagnosticHelper diagnosticHelper) {
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)diagnosticHelper, (String)"diagnosticHelper");
        this.metricsAggregator = metricsAggregator;
        this.diagnosticHelper = diagnosticHelper;
        this.notificationApplication = NotificationApplication.CAPIG;
        this.isEventNotification = true;
        this.subjectType = NotificationSubjectType.DATA_SOURCE;
        this.severity = NotificationSeverity.WARNING;
    }

    @Override
    @NotNull
    protected NotificationApplication getNotificationApplication() {
        return this.notificationApplication;
    }

    @Override
    protected boolean isEventNotification() {
        return this.isEventNotification;
    }

    @Override
    @NotNull
    protected NotificationSubjectType getSubjectType() {
        return this.subjectType;
    }

    @Override
    @NotNull
    protected NotificationSeverity getSeverity() {
        return this.severity;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object runImpl(@NotNull Tenant var1_1, @NotNull List<DataSourceDTO> var2_2, @NotNull Continuation<? super List<CapigDiagnosticResult>> $completion) {
        if (!($completion instanceof runImpl.1)) ** GOTO lbl-1000
        var16_4 = $completion;
        if ((var16_4.label & -2147483648) != 0) {
            var16_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ PurchaseEventCheck this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.runImpl((Tenant)null, (List<DataSourceDTO>)null, (Continuation<? super List<CapigDiagnosticResult>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$map$iv = (Iterable)subjects;
                $i$f$map = false;
                var7_9 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var10_12 = $this$mapTo$iv$iv.iterator();
lbl18:
                // 2 sources

                while (var10_12.hasNext()) {
                    item$iv$iv = var10_12.next();
                    var12_14 = (DataSourceDTO)item$iv$iv;
                    var14_16 = destination$iv$iv;
                    $i$a$-map-PurchaseEventCheck$runImpl$results$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var10_12;
                    $continuation.L$4 = var14_16;
                    $continuation.label = 1;
                    v0 = this.genPurchaseEventDiagnosticResult(tenant, (DataSourceDTO)subject, (Continuation<? super CapigDiagnosticResult>)$continuation);
                    if (v0 == var17_6) {
                        return var17_6;
                    }
                    ** GOTO lbl45
                }
                break;
            }
            case 1: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-PurchaseEventCheck$runImpl$results$1 = false;
                var14_16 = (Collection)$continuation.L$4;
                var10_12 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (PurchaseEventCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl45:
                // 2 sources

                var14_16.add((CapigDiagnosticResult)v0);
                ** GOTO lbl18
            }
        }
        results = (List)destination$iv$iv;
        return results;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object genPurchaseEventDiagnosticResult(Tenant var1_1, DataSourceDTO var2_2, Continuation<? super CapigDiagnosticResult> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[CASE]], but top level block is 5[SWITCH]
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

    /*
     * WARNING - void declaration
     */
    private final List<DiagnosticEventData> getDiagnosticEventData(EventDataSnapshot eventDataSnapshot) {
        void $this$mapNotNullTo$iv$iv;
        Map breakDown;
        Map $this$mapNotNull$iv = breakDown = eventDataSnapshot.getEventsCountBreakdown();
        boolean $i$f$mapNotNull = false;
        Map map = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            DiagnosticEventData it$iv$iv;
            Map.Entry element$iv$iv$iv;
            Map.Entry element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            Map.Entry entry = element$iv$iv;
            boolean bl2 = false;
            String key = (String)entry.getKey();
            EventCounter counter = (EventCounter)entry.getValue();
            String eventName = this.diagnosticHelper.getEventName(key);
            DiagnosticEventCode code = this.diagnosticHelper.getDiagnosticEventCode(key);
            if (((code == DiagnosticEventCode.PURCHASE_EVENT_MISSING_VALUE || code == DiagnosticEventCode.PURCHASE_EVENT_WITH_INVALID_VALUE) && counter.getCount() > 0L ? new DiagnosticEventData(eventName, code.toString(), counter.getCount(), counter.getTimestamp()) : null) == null) continue;
            it$iv$iv = it$iv$iv;
            boolean bl3 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        List diagnosticEventData = (List)destination$iv$iv;
        return diagnosticEventData;
    }

    private final CapigDiagnosticResult getDiagnosticResult(Tenant tenant, DataSourceDTO dataSourceDTO, DiagnosticResultStatus status, List<DiagnosticEventData> eventData) {
        String string = this.getName();
        String string2 = dataSourceDTO.getName();
        String string3 = dataSourceDTO.getId();
        NotificationSubjectType notificationSubjectType = this.getSubjectType();
        NotificationSeverity notificationSeverity = this.getSeverity();
        return new CapigDiagnosticResult(tenant, string2, eventData, string, string3, notificationSubjectType, notificationSeverity, status);
    }

    static /* synthetic */ CapigDiagnosticResult getDiagnosticResult$default(PurchaseEventCheck purchaseEventCheck, Tenant tenant, DataSourceDTO dataSourceDTO, DiagnosticResultStatus diagnosticResultStatus, List list, int n, Object object) {
        if ((n & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return purchaseEventCheck.getDiagnosticResult(tenant, dataSourceDTO, diagnosticResultStatus, list);
    }

    public static final /* synthetic */ Object access$genPurchaseEventDiagnosticResult(PurchaseEventCheck $this, Tenant tenant, DataSourceDTO dataSourceDTO, Continuation $completion) {
        return $this.genPurchaseEventDiagnosticResult(tenant, dataSourceDTO, (Continuation<? super CapigDiagnosticResult>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DataSourceType.values().length];
            try {
                nArray[DataSourceType.ADVERTISER_HOSTED_SDK.ordinal()] = 1;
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
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

