/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator$DefaultImpls
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticResult;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.PublishErrorRateCheck;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0002H\u0082@\u00a2\u0006\u0002\u0010\u001fJ*\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020!H\u0096@\u00a2\u0006\u0002\u0010&R\u0014\u0010\u0006\u001a\u00020\u0007X\u0094D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u0019X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/PublishErrorRateCheck;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;)V", "isEventNotification", "", "()Z", "notificationApplication", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getNotificationApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "supportedDestinationTypes", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "systemLevelNotificationCode", "", "getSystemLevelNotificationCode", "()Ljava/lang/String;", "getErrorRateStatus", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "dataDestinationDTO", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runImpl", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticResult;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "subjects", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPublishErrorRateCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublishErrorRateCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/PublishErrorRateCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1557#2:125\n1628#2,3:126\n*S KotlinDebug\n*F\n+ 1 PublishErrorRateCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/PublishErrorRateCheck\n*L\n67#1:125\n67#1:126,3\n*E\n"})
public final class PublishErrorRateCheck
extends CapigNotificationDiagnosticRule<DataDestinationDTO> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final Set<DataDestinationType> supportedDestinationTypes;
    @NotNull
    private final NotificationApplication notificationApplication;
    private final boolean isEventNotification;
    @NotNull
    private final NotificationSubjectType subjectType;
    @NotNull
    private final String systemLevelNotificationCode;
    @NotNull
    private final NotificationSeverity severity;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    public static final double ERROR_RATE_THRESHOLD = 0.05;

    @Inject
    public PublishErrorRateCheck(@NotNull MetricsAggregator metricsAggregator) {
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        this.metricsAggregator = metricsAggregator;
        Object[] objectArray = new DataDestinationType[]{DataDestinationType.META_CONVERSIONS_API, DataDestinationType.CUSTOM_HTTP_API, DataDestinationType.AUDIENCE_STORAGE, DataDestinationType.GOOGLE_BIGQUERY_API};
        this.supportedDestinationTypes = SetsKt.setOf((Object[])objectArray);
        this.notificationApplication = NotificationApplication.CAPIG;
        this.subjectType = NotificationSubjectType.DATA_DESTINATION;
        this.systemLevelNotificationCode = DiagnosticCode.PUBLISH_ERROR_RATE_HIGH.toString();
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
    protected String getSystemLevelNotificationCode() {
        return this.systemLevelNotificationCode;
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
    public Object runImpl(@NotNull Tenant var1_1, @NotNull List<DataDestinationDTO> var2_2, @NotNull Continuation<? super List<CapigDiagnosticResult>> $completion) {
        if (!($completion instanceof runImpl.1)) ** GOTO lbl-1000
        var22_4 = $completion;
        if ((var22_4.label & -2147483648) != 0) {
            var22_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                /* synthetic */ Object result;
                final /* synthetic */ PublishErrorRateCheck this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.runImpl((Tenant)null, (List<DataDestinationDTO>)null, (Continuation<? super List<CapigDiagnosticResult>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var23_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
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
                    var12_14 = (DataDestinationDTO)item$iv$iv;
                    var20_22 = destination$iv$iv;
                    $i$a$-map-PublishErrorRateCheck$runImpl$results$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var10_12;
                    $continuation.L$4 = subject;
                    $continuation.L$5 = var20_22;
                    $continuation.label = 1;
                    v0 = this.getErrorRateStatus(subject, (Continuation<? super DiagnosticResultStatus>)$continuation);
                    if (v0 == var23_6) {
                        return var23_6;
                    }
                    ** GOTO lbl47
                }
                break;
            }
            case 1: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-PublishErrorRateCheck$runImpl$results$1 = false;
                var20_22 = (Collection)$continuation.L$5;
                subject = (DataDestinationDTO)$continuation.L$4;
                var10_12 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (PublishErrorRateCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl47:
                // 2 sources

                status = (DiagnosticResultStatus)v0;
                var15_17 = this.getName();
                var16_18 = subject.getName();
                var17_19 = subject.getId();
                var18_20 = this.getSubjectType();
                var19_21 = this.getSeverity();
                var20_22.add(new CapigDiagnosticResult(tenant, var16_18, null, var15_17, var17_19, var18_20, var19_21, status, 4, null));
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
    private final Object getErrorRateStatus(DataDestinationDTO var1_1, Continuation<? super DiagnosticResultStatus> $completion) {
        if (!($completion instanceof getErrorRateStatus.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                long J$0;
                /* synthetic */ Object result;
                final /* synthetic */ PublishErrorRateCheck this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PublishErrorRateCheck.access$getErrorRateStatus(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!dataDestinationDTO.getActive() || !this.supportedDestinationTypes.contains(dataDestinationDTO.getType())) {
                    return DiagnosticResultStatus.SKIP;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = dataDestinationDTO;
                $continuation.label = 1;
                v0 = MetricsAggregator.DefaultImpls.fetchEventDataFromKey$default((MetricsAggregator)this.metricsAggregator, (String)dataDestinationDTO.getId(), (String)"sent", (int)0, (long)0L, (Continuation)$continuation, (int)12, null);
                ** if (v0 != var11_5) goto lbl22
lbl21:
                // 1 sources

                return var11_5;
lbl22:
                // 1 sources

                ** GOTO lbl30
            }
            case 1: {
                dataDestinationDTO = (DataDestinationDTO)$continuation.L$1;
                this = (PublishErrorRateCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                if ((eventsSent = ((EventDataSnapshot)v0).getEventsCount().getCount()) <= 0L) {
                    return DiagnosticResultStatus.SKIP;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = dataDestinationDTO;
                $continuation.J$0 = eventsSent;
                $continuation.label = 2;
                v1 = MetricsAggregator.DefaultImpls.fetchEventDataFromKey$default((MetricsAggregator)this.metricsAggregator, (String)dataDestinationDTO.getId(), (String)"publish_failed", (int)0, (long)0L, (Continuation)$continuation, (int)12, null);
                ** if (v1 != var11_5) goto lbl39
lbl38:
                // 1 sources

                return var11_5;
lbl39:
                // 1 sources

                ** GOTO lbl48
            }
            case 2: {
                eventsSent = $continuation.J$0;
                dataDestinationDTO = (DataDestinationDTO)$continuation.L$1;
                this = (PublishErrorRateCheck)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl48:
                    // 2 sources

                    if ((errorRate = PublishErrorRateCheck.Companion.calculateErrorRate(eventsSent, eventsError = ((EventDataSnapshot)v1).getEventsCount().getCount())) > 0.05) {
                        this.getLogger().info((Function0)new Function0<Object>(dataDestinationDTO, errorRate){
                            final /* synthetic */ DataDestinationDTO $dataDestinationDTO;
                            final /* synthetic */ double $errorRate;
                            {
                                this.$dataDestinationDTO = $dataDestinationDTO;
                                this.$errorRate = $errorRate;
                                super(0);
                            }

                            public final Object invoke() {
                                String string = this.$dataDestinationDTO.getId();
                                String string2 = "%.2f";
                                Object[] objectArray = new Object[]{this.$errorRate * (double)100};
                                String string3 = String.format(string2, Arrays.copyOf(objectArray, objectArray.length));
                                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"format(...)");
                                return "Publish error rate for " + string + " is above threshold: " + string3 + "%";
                            }
                        });
                    }
                }
                catch (Exception e) {
                    this.getLogger().error((Throwable)e, (Function0)new Function0<Object>(dataDestinationDTO){
                        final /* synthetic */ DataDestinationDTO $dataDestinationDTO;
                        {
                            this.$dataDestinationDTO = $dataDestinationDTO;
                            super(0);
                        }

                        public final Object invoke() {
                            return "[Diagnostics][PublishErrorRate] Error calculating error rate for " + this.$dataDestinationDTO.getId();
                        }
                    });
                }
                return DiagnosticResultStatus.SKIP;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getErrorRateStatus(PublishErrorRateCheck $this, DataDestinationDTO dataDestinationDTO, Continuation $completion) {
        return $this.getErrorRateStatus(dataDestinationDTO, (Continuation<? super DiagnosticResultStatus>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/PublishErrorRateCheck$Companion;", "", "()V", "ERROR_RATE_THRESHOLD", "", "logger", "Lmu/KLogger;", "calculateErrorRate", "eventsSent", "", "eventsError", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nPublishErrorRateCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublishErrorRateCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/PublishErrorRateCheck$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        public final double calculateErrorRate(long eventsSent, long eventsError) {
            if (!(eventsSent >= 0L && eventsError >= 0L)) {
                boolean bl = false;
                String string = "Negative metrics are not valid";
                throw new IllegalArgumentException(string.toString());
            }
            double numerator = eventsError;
            double denominator = eventsSent + eventsError;
            if (!(denominator > 0.0)) {
                boolean bl = false;
                String string = "Invalid metrics leading to zero or negative denominator";
                throw new IllegalArgumentException(string.toString());
            }
            return numerator / denominator;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

