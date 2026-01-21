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
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigVO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode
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
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.SelectedEventTrafficCheck;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticEventData;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigVO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J0\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001d2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u001e\u0010!\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0002H\u0082@\u00a2\u0006\u0002\u0010\"J*\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0096@\u00a2\u0006\u0002\u0010%R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0094D\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006&"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/SelectedEventTrafficCheck;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "ahSdkService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;)V", "isEventNotification", "", "()Z", "notificationApplication", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getNotificationApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getDiagnosticResult", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticResult;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "dataSourceDTO", "status", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "eventData", "", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticEventData;", "getSelectedEventTrafficStatus", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runImpl", "subjects", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSelectedEventTrafficCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectedEventTrafficCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/SelectedEventTrafficCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1557#2:107\n1628#2,3:108\n774#2:111\n865#2,2:112\n1#3:114\n*S KotlinDebug\n*F\n+ 1 SelectedEventTrafficCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/SelectedEventTrafficCheck\n*L\n42#1:107\n42#1:108,3\n71#1:111\n71#1:112,2\n*E\n"})
public final class SelectedEventTrafficCheck
extends CapigNotificationDiagnosticRule<DataSourceDTO> {
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final AhSdkService ahSdkService;
    @NotNull
    private final NotificationApplication notificationApplication;
    private final boolean isEventNotification;
    @NotNull
    private final NotificationSubjectType subjectType;
    @NotNull
    private final NotificationSeverity severity;

    @Inject
    public SelectedEventTrafficCheck(@NotNull MetricsAggregator metricsAggregator, @NotNull AhSdkService ahSdkService) {
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)ahSdkService, (String)"ahSdkService");
        this.metricsAggregator = metricsAggregator;
        this.ahSdkService = ahSdkService;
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
                final /* synthetic */ SelectedEventTrafficCheck this$0;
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
                    $i$a$-map-SelectedEventTrafficCheck$runImpl$results$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var10_12;
                    $continuation.L$4 = var14_16;
                    $continuation.label = 1;
                    v0 = this.getSelectedEventTrafficStatus(tenant, (DataSourceDTO)subject, (Continuation<? super CapigDiagnosticResult>)$continuation);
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
                $i$a$-map-SelectedEventTrafficCheck$runImpl$results$1 = false;
                var14_16 = (Collection)$continuation.L$4;
                var10_12 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (SelectedEventTrafficCheck)$continuation.L$0;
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
     * Could not resolve type clashes
     */
    private final Object getSelectedEventTrafficStatus(Tenant var1_1, DataSourceDTO var2_2, Continuation<? super CapigDiagnosticResult> $completion) {
        if (!($completion instanceof getSelectedEventTrafficStatus.1)) ** GOTO lbl-1000
        var19_4 = $completion;
        if ((var19_4.label & -2147483648) != 0) {
            var19_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ SelectedEventTrafficCheck this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return SelectedEventTrafficCheck.access$getSelectedEventTrafficStatus(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var20_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (dataSourceDTO.getType() != DataSourceType.ADVERTISER_HOSTED_SDK || !dataSourceDTO.getActive()) {
                    return SelectedEventTrafficCheck.getDiagnosticResult$default(this, tenant, dataSourceDTO, DiagnosticResultStatus.SKIP, null, 8, null);
                }
                v0 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = dataSourceDTO;
                $continuation.label = 1;
                v1 = this.ahSdkService.fetchSdkConfig(v0, dataSourceDTO.getId(), "default", "1.0", (Continuation)$continuation);
                if (v1 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl30
            }
            case 1: {
                dataSourceDTO = (DataSourceDTO)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (SelectedEventTrafficCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl30:
                // 2 sources

                if ((v2 /* !! */  = (appConfig = (AhSdkConfigVO)v1)) == null || (v2 /* !! */  = v2 /* !! */ .getSelectedEvents()) == null) {
                    return SelectedEventTrafficCheck.getDiagnosticResult$default(this, tenant, dataSourceDTO, DiagnosticResultStatus.PASS, null, 8, null);
                }
                selectedEvents = v2 /* !! */ ;
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = dataSourceDTO;
                $continuation.L$3 = selectedEvents;
                $continuation.label = 2;
                v3 = MetricsAggregator.DefaultImpls.fetchEventDataFromKey$default((MetricsAggregator)this.metricsAggregator, (String)dataSourceDTO.getId(), (String)"received", (int)0, (long)0L, (Continuation)$continuation, (int)12, null);
                if (v3 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl49
            }
            case 2: {
                selectedEvents = (List)$continuation.L$3;
                dataSourceDTO = (DataSourceDTO)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (SelectedEventTrafficCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl49:
                // 2 sources

                eventsCountBreakdown = ((EventDataSnapshot)v3).getEventsCountBreakdown();
                $this$filter$iv = selectedEvents;
                $i$f$filter = false;
                var11_13 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    event = (String)element$iv$iv;
                    $i$a$-filter-SelectedEventTrafficCheck$getSelectedEventTrafficStatus$diagnosticEventData$1 = false;
                    v4 = (EventCounter)eventsCountBreakdown.get(event);
                    if (!((v4 != null ? v4.getCount() : 0L) == 0L)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                it = var9_10 = (List<E>)destination$iv$iv;
                $i$a$-takeIf-SelectedEventTrafficCheck$getSelectedEventTrafficStatus$diagnosticEventData$2 = false;
                v5 = var8_21 = !((Collection)it).isEmpty() != false ? var9_10 : null;
                if (var8_21 != null) {
                    problematicEvents = var8_21;
                    $i$a$-let-SelectedEventTrafficCheck$getSelectedEventTrafficStatus$diagnosticEventData$3 = false;
                    v6 = new DiagnosticEventData(CollectionsKt.joinToString$default((Iterable)problematicEvents, (CharSequence)", ", null, null, (int)0, null, null, (int)62, null), DiagnosticCode.CONFIGURED_EVENT_NOT_RECEIVED.toString(), 0L, Instant.now().getEpochSecond());
                } else {
                    v6 = null;
                }
                diagnosticEventData = CollectionsKt.listOfNotNull(v6);
                return diagnosticEventData.isEmpty() != false ? SelectedEventTrafficCheck.getDiagnosticResult$default(this, tenant, dataSourceDTO, DiagnosticResultStatus.PASS, null, 8, null) : this.getDiagnosticResult(tenant, dataSourceDTO, DiagnosticResultStatus.FAIL, diagnosticEventData);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final CapigDiagnosticResult getDiagnosticResult(Tenant tenant, DataSourceDTO dataSourceDTO, DiagnosticResultStatus status, List<DiagnosticEventData> eventData) {
        String string = this.getName();
        String string2 = dataSourceDTO.getName();
        String string3 = dataSourceDTO.getId();
        NotificationSubjectType notificationSubjectType = this.getSubjectType();
        NotificationSeverity notificationSeverity = this.getSeverity();
        return new CapigDiagnosticResult(tenant, string2, eventData, string, string3, notificationSubjectType, notificationSeverity, status);
    }

    static /* synthetic */ CapigDiagnosticResult getDiagnosticResult$default(SelectedEventTrafficCheck selectedEventTrafficCheck, Tenant tenant, DataSourceDTO dataSourceDTO, DiagnosticResultStatus diagnosticResultStatus, List list, int n, Object object) {
        if ((n & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return selectedEventTrafficCheck.getDiagnosticResult(tenant, dataSourceDTO, diagnosticResultStatus, list);
    }

    public static final /* synthetic */ Object access$getSelectedEventTrafficStatus(SelectedEventTrafficCheck $this, Tenant tenant, DataSourceDTO dataSourceDTO, Continuation $completion) {
        return $this.getSelectedEventTrafficStatus(tenant, dataSourceDTO, (Continuation<? super CapigDiagnosticResult>)$completion);
    }
}

