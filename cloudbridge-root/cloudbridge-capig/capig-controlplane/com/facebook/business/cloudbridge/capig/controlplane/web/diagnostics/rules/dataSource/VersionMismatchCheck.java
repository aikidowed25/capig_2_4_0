/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticEventData
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator$DefaultImpls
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
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.VersionMismatchCheck;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0002H\u0082@\u00a2\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J0\u0010 \u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\"2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J*\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0096@\u00a2\u0006\u0002\u0010&R\u0014\u0010\u0006\u001a\u00020\u00078TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00128TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/VersionMismatchCheck;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;)V", "isEventNotification", "", "()Z", "notificationApplication", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getNotificationApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "genVersionMismatchResult", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticResult;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "dataSourceDTO", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDiagnosticEventData", "", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticEventData;", "eventDataSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventDataSnapshot;", "getDiagnosticResult", "status", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "eventData", "runImpl", "subjects", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nVersionMismatchCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VersionMismatchCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/VersionMismatchCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1557#2:112\n1628#2,3:113\n136#3,9:116\n216#3:125\n217#3:127\n145#3:128\n1#4:126\n*S KotlinDebug\n*F\n+ 1 VersionMismatchCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/VersionMismatchCheck\n*L\n42#1:112\n42#1:113,3\n79#1:116,9\n79#1:125\n79#1:127\n79#1:128\n79#1:126\n*E\n"})
public final class VersionMismatchCheck
extends CapigNotificationDiagnosticRule<DataSourceDTO> {
    @NotNull
    private final MetricsAggregator metricsAggregator;

    @Inject
    public VersionMismatchCheck(@NotNull MetricsAggregator metricsAggregator) {
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        this.metricsAggregator = metricsAggregator;
    }

    @Override
    @NotNull
    protected NotificationApplication getNotificationApplication() {
        return NotificationApplication.CAPIG;
    }

    @Override
    protected boolean isEventNotification() {
        return false;
    }

    @Override
    @NotNull
    protected NotificationSubjectType getSubjectType() {
        return NotificationSubjectType.DATA_SOURCE;
    }

    @Override
    @NotNull
    protected NotificationSeverity getSeverity() {
        return NotificationSeverity.WARNING;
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
                final /* synthetic */ VersionMismatchCheck this$0;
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
                    $i$a$-map-VersionMismatchCheck$runImpl$results$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var10_12;
                    $continuation.L$4 = var14_16;
                    $continuation.label = 1;
                    v0 = this.genVersionMismatchResult(tenant, (DataSourceDTO)subject, (Continuation<? super CapigDiagnosticResult>)$continuation);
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
                $i$a$-map-VersionMismatchCheck$runImpl$results$1 = false;
                var14_16 = (Collection)$continuation.L$4;
                var10_12 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (VersionMismatchCheck)$continuation.L$0;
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
     * Unable to fully structure code
     */
    private final Object genVersionMismatchResult(Tenant var1_1, DataSourceDTO var2_2, Continuation<? super CapigDiagnosticResult> $completion) {
        if (!($completion instanceof genVersionMismatchResult.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ VersionMismatchCheck this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return VersionMismatchCheck.access$genVersionMismatchResult(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!dataSourceDTO.getActive()) {
                    return VersionMismatchCheck.getDiagnosticResult$default(this, tenant, dataSourceDTO, DiagnosticResultStatus.SKIP, null, 8, null);
                }
                if (WhenMappings.$EnumSwitchMapping$0[dataSourceDTO.getType().ordinal()] != 1) break;
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = dataSourceDTO;
                $continuation.label = 1;
                v0 = MetricsAggregator.DefaultImpls.fetchEventDataFromKey$default((MetricsAggregator)this.metricsAggregator, (String)dataSourceDTO.getId(), (String)"sdk_source_error", (int)1440, (long)0L, (Continuation)$continuation, (int)8, null);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl30
            }
            case 1: {
                dataSourceDTO = (DataSourceDTO)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (VersionMismatchCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                status = (diagnosticEventData = this.getDiagnosticEventData(eventSnapshot = (EventDataSnapshot)v0)).isEmpty() != false ? DiagnosticResultStatus.PASS : DiagnosticResultStatus.FAIL;
                return this.getDiagnosticResult(tenant, dataSourceDTO, status, diagnosticEventData);
            }
        }
        return VersionMismatchCheck.getDiagnosticResult$default(this, tenant, dataSourceDTO, DiagnosticResultStatus.SKIP, null, 8, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
            if (((Intrinsics.areEqual((Object)key, (Object)String.valueOf(DiagnosticEventCode.SDK_VERSION_OUTDATED.getCode())) || Intrinsics.areEqual((Object)key, (Object)String.valueOf(DiagnosticEventCode.SERVER_VERSION_OUTDATED.getCode()))) && counter.getCount() > 0L ? new DiagnosticEventData("", key, counter.getCount(), counter.getTimestamp()) : null) == null) continue;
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

    static /* synthetic */ CapigDiagnosticResult getDiagnosticResult$default(VersionMismatchCheck versionMismatchCheck, Tenant tenant, DataSourceDTO dataSourceDTO, DiagnosticResultStatus diagnosticResultStatus, List list, int n, Object object) {
        if ((n & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return versionMismatchCheck.getDiagnosticResult(tenant, dataSourceDTO, diagnosticResultStatus, list);
    }

    public static final /* synthetic */ Object access$genVersionMismatchResult(VersionMismatchCheck $this, Tenant tenant, DataSourceDTO dataSourceDTO, Continuation $completion) {
        return $this.genVersionMismatchResult(tenant, dataSourceDTO, (Continuation<? super CapigDiagnosticResult>)$completion);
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
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

