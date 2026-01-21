/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator$DefaultImpls
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient$DefaultImpls
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType
 *  com.facebook.business.cloudbridge.telemetry.FunnelEvent
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventError
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticResult;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiAccessTokenStatusCheck;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType;
import com.facebook.business.cloudbridge.telemetry.FunnelEvent;
import com.facebook.business.cloudbridge.telemetry.FunnelEventError;
import com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00014B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0002H\u0086@\u00a2\u0006\u0002\u0010#JH\u0010$\u001a\u00020%2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u00022\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u001c2\u0010\b\u0002\u0010(\u001a\n\u0018\u00010)j\u0004\u0018\u0001`*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001cH\u0086@\u00a2\u0006\u0002\u0010,J*\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u00100\u001a\u0002012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020.H\u0096@\u00a2\u0006\u0002\u00103R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0094D\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u0014X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001cX\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00065"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiAccessTokenStatusCheck;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "openBridgeConfigurationClient", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "(Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;)V", "isEventNotification", "", "()Z", "notificationApplication", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getNotificationApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "systemLevelNotificationCode", "", "getSystemLevelNotificationCode", "()Ljava/lang/String;", "genCapiAccessTokenStatusCheck", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "tenantId", "dataDestinationDTO", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logError", "", "dataDestination", "metaDatasetId", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorMessage", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;Ljava/lang/String;Ljava/lang/Exception;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runImpl", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticResult;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "subjects", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCapiAccessTokenStatusCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapiAccessTokenStatusCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiAccessTokenStatusCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n774#2:166\n865#2,2:167\n1557#2:169\n1628#2,3:170\n535#3:173\n520#3,6:174\n1#4:180\n*S KotlinDebug\n*F\n+ 1 CapiAccessTokenStatusCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiAccessTokenStatusCheck\n*L\n59#1:166\n59#1:167,2\n60#1:169\n60#1:170,3\n108#1:173\n108#1:174,6\n*E\n"})
public final class CapiAccessTokenStatusCheck
extends CapigNotificationDiagnosticRule<DataDestinationDTO> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final OpenBridgeClient openBridgeConfigurationClient;
    @NotNull
    private final DataDestinationDbDao dataDestinationDbDao;
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final NotificationApplication notificationApplication;
    private final boolean isEventNotification;
    @NotNull
    private final String systemLevelNotificationCode;
    @NotNull
    private final NotificationSubjectType subjectType;
    @NotNull
    private final NotificationSeverity severity;
    @NotNull
    private static final Set<String> CAPI_TOKEN_ERROR_CODES;

    @Inject
    public CapiAccessTokenStatusCheck(@NotNull OpenBridgeClient openBridgeConfigurationClient, @NotNull DataDestinationDbDao dataDestinationDbDao, @NotNull MetricsAggregator metricsAggregator, @NotNull InfraTelemetryPublisher telemetryLogger) {
        Intrinsics.checkNotNullParameter((Object)openBridgeConfigurationClient, (String)"openBridgeConfigurationClient");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        this.openBridgeConfigurationClient = openBridgeConfigurationClient;
        this.dataDestinationDbDao = dataDestinationDbDao;
        this.metricsAggregator = metricsAggregator;
        this.telemetryLogger = telemetryLogger;
        this.notificationApplication = NotificationApplication.CAPIG;
        this.systemLevelNotificationCode = DiagnosticCode.CAPI_ACCESS_TOKEN_ISSUE.toString();
        this.subjectType = NotificationSubjectType.DATA_DESTINATION;
        this.severity = NotificationSeverity.ERROR;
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
    protected String getSystemLevelNotificationCode() {
        return this.systemLevelNotificationCode;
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
                final /* synthetic */ CapiAccessTokenStatusCheck this$0;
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
                $this$filter$iv = (Iterable)subjects;
                $i$f$filter = false;
                var7_9 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (DataDestinationDTO)element$iv$iv;
                    $i$a$-filter-CapiAccessTokenStatusCheck$runImpl$results$1 = false;
                    if (!(it.getType() == DataDestinationType.META_CONVERSIONS_API)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$map$iv = (List)destination$iv$iv;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var10_12 = $this$mapTo$iv$iv.iterator();
lbl30:
                // 2 sources

                while (var10_12.hasNext()) {
                    item$iv$iv = var10_12.next();
                    it = (DataDestinationDTO)item$iv$iv;
                    var20_22 = destination$iv$iv;
                    $i$a$-map-CapiAccessTokenStatusCheck$runImpl$results$2 = false;
                    v0 = tenant.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var10_12;
                    $continuation.L$4 = subject;
                    $continuation.L$5 = var20_22;
                    $continuation.label = 1;
                    v1 = this.genCapiAccessTokenStatusCheck(v0, subject, (Continuation<? super DiagnosticResultStatus>)$continuation);
                    if (v1 == var23_6) {
                        return var23_6;
                    }
                    ** GOTO lbl61
                }
                break;
            }
            case 1: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-CapiAccessTokenStatusCheck$runImpl$results$2 = false;
                var20_22 = (Collection)$continuation.L$5;
                subject = (DataDestinationDTO)$continuation.L$4;
                var10_12 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (CapiAccessTokenStatusCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl61:
                // 2 sources

                status = (DiagnosticResultStatus)v1;
                var14_16 = this.getName();
                var16_18 = subject.getName();
                var17_19 = subject.getId();
                var18_20 = this.getSubjectType();
                var19_21 = this.getSeverity();
                var20_22.add(new CapigDiagnosticResult(tenant, var16_18, null, var14_16, var17_19, var18_20, var19_21, status, 4, null));
                ** GOTO lbl30
            }
        }
        results = (List)destination$iv$iv;
        return results;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    public final Object genCapiAccessTokenStatusCheck(@NotNull String var1_1, @NotNull DataDestinationDTO var2_2, @NotNull Continuation<? super DiagnosticResultStatus> $completion) {
        if (!($completion instanceof genCapiAccessTokenStatusCheck.1)) ** GOTO lbl-1000
        var21_4 = $completion;
        if ((var21_4.label & -2147483648) != 0) {
            var21_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ CapiAccessTokenStatusCheck this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.genCapiAccessTokenStatusCheck(null, null, (Continuation<? super DiagnosticResultStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var22_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataDestinationDTO;
                $continuation.label = 1;
                v0 = this.dataDestinationDbDao.getById(tenantId, dataDestinationDTO.getId(), (Continuation)$continuation);
                if (v0 == var22_6) {
                    return var22_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                dataDestinationDTO = (DataDestinationDTO)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapiAccessTokenStatusCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                destinationConfig = (DataDestinationConfig)v0;
                v1 = capiConfig = (MetaCAPIConfig)ConversionKt.readConfig((Map)destinationConfig.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                accessToken = v1 != null ? v1.getAccessToken() : null;
                v2 = capiConfig;
                metaDatasetId = v2 != null ? v2.getDestinationId() : null;
                var8_11 = accessToken;
                if (var8_11 == null || var8_11.length() == 0 || (var8_11 = (CharSequence)metaDatasetId) == null || var8_11.length() == 0) {
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.label = 2;
                    v3 = CapiAccessTokenStatusCheck.logError$default(this, tenantId, dataDestinationDTO, metaDatasetId, null, "Access token is null or empty", (Continuation)$continuation, 8, null);
                    v4 = v3;
                    if (v3 != var22_6) return DiagnosticResultStatus.FAIL;
                    return var22_6;
                }
                ** GOTO lbl47
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
                return DiagnosticResultStatus.FAIL;
            }
lbl47:
            // 1 sources

            $continuation.L$0 = this;
            $continuation.L$1 = tenantId;
            $continuation.L$2 = dataDestinationDTO;
            $continuation.L$3 = metaDatasetId;
            $continuation.label = 3;
            v5 = MetricsAggregator.DefaultImpls.fetchEventDataFromKey$default((MetricsAggregator)this.metricsAggregator, (String)dataDestinationDTO.getId(), (String)"capi_response_error", (int)0, (long)0L, (Continuation)$continuation, (int)12, null);
            if (v5 == var22_6) {
                return var22_6;
            }
            ** GOTO lbl63
            case 3: {
                metaDatasetId = (String)$continuation.L$3;
                dataDestinationDTO = (DataDestinationDTO)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapiAccessTokenStatusCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl63:
                // 2 sources

                $this$filter$iv = ((EventDataSnapshot)v5).getEventsCountBreakdown();
                $i$f$filter = false;
                var11_15 = $this$filter$iv;
                destination$iv$iv = new LinkedHashMap<K, V>();
                $i$f$filterTo = false;
                var14_18 = $this$filterTo$iv$iv.entrySet().iterator();
                while (var14_18.hasNext()) {
                    it = element$iv$iv = var14_18.next();
                    $i$a$-filter-CapiAccessTokenStatusCheck$genCapiAccessTokenStatusCheck$accessTokenErrorsBreakdown$1 = false;
                    var18_22 = new String[]{"."};
                    errorCode = (String)StringsKt.split$default((CharSequence)((CharSequence)it.getKey()), (String[])var18_22, (boolean)false, (int)0, (int)6, null).get(0);
                    if (!(CapiAccessTokenStatusCheck.CAPI_TOKEN_ERROR_CODES.contains(errorCode) != false && ((EventCounter)it.getValue()).getCount() > 0L)) continue;
                    destination$iv$iv.put(element$iv$iv.getKey(), element$iv$iv.getValue());
                }
                accessTokenErrorsBreakdown = destination$iv$iv;
                if (accessTokenErrorsBreakdown.isEmpty() == false) {
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.label = 4;
                    v6 = CapiAccessTokenStatusCheck.logError$default(this, tenantId, dataDestinationDTO, metaDatasetId, null, null, (Continuation)$continuation, 24, null);
                    v7 = v6;
                    if (v6 != var22_6) return DiagnosticResultStatus.FAIL;
                    return var22_6;
                }
                ** GOTO lbl94
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
                return DiagnosticResultStatus.FAIL;
            }
lbl94:
            // 1 sources

            try {
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataDestinationDTO;
                $continuation.L$3 = metaDatasetId;
                $continuation.label = 5;
                v8 = OpenBridgeClient.DefaultImpls.getOpenBridgeForPixel$default((OpenBridgeClient)this.openBridgeConfigurationClient, (String)tenantId, (String)metaDatasetId, null, null, (Continuation)$continuation, (int)12, null);
            }
            catch (Exception e) {
                this.getLogger().error((Throwable)e, (Function0)new Function0<Object>(metaDatasetId){
                    final /* synthetic */ String $metaDatasetId;
                    {
                        this.$metaDatasetId = $metaDatasetId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Unable to get access token status for meta dataset " + this.$metaDatasetId;
                    }
                });
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 6;
                v9 = CapiAccessTokenStatusCheck.logError$default(this, tenantId, dataDestinationDTO, metaDatasetId, e, null, (Continuation)$continuation, 16, null);
                v10 = v9;
                if (v9 != var22_6) return DiagnosticResultStatus.FAIL;
                return var22_6;
            }
            v11 = v8;
            if (v8 != var22_6) return DiagnosticResultStatus.PASS;
            return var22_6;
            case 5: {
                metaDatasetId = (String)$continuation.L$3;
                dataDestinationDTO = (DataDestinationDTO)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapiAccessTokenStatusCheck)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)$result);
                    v11 = $result;
                    return DiagnosticResultStatus.PASS;
                }
            }
            case 6: {
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
                return DiagnosticResultStatus.FAIL;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object logError(@NotNull String tenantId, @NotNull DataDestinationDTO dataDestination, @Nullable String metaDatasetId, @Nullable Exception exception, @Nullable String errorMessage, @NotNull Continuation<? super Unit> $completion) {
        FunnelEventError error;
        Exception exception2 = exception;
        if (exception2 != null) {
            Exception it = exception2;
            boolean bl = false;
            v1 = new FunnelEventError(it);
        } else {
            v1 = error = null;
        }
        if (error == null && errorMessage != null) {
            error = new FunnelEventError(null, errorMessage, 1, null);
        }
        Object object = this.telemetryLogger.logFunnelEvent(new FunnelEvent("diagnostic_capi_access_token_error", "diagnostic", tenantId, error, new FunnelEventPipelineData(null, null, dataDestination.getId(), dataDestination.getType().toString(), null, PipelineType.META_CAPI_PIPELINE.toString(), metaDatasetId, null, 147, null), null, 32, null), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object logError$default(CapiAccessTokenStatusCheck capiAccessTokenStatusCheck, String string, DataDestinationDTO dataDestinationDTO, String string2, Exception exception, String string3, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            string2 = null;
        }
        if ((n & 8) != 0) {
            exception = null;
        }
        if ((n & 0x10) != 0) {
            string3 = null;
        }
        return capiAccessTokenStatusCheck.logError(string, dataDestinationDTO, string2, exception, string3, (Continuation<? super Unit>)continuation);
    }

    static {
        Object[] objectArray = new String[]{"100", "190"};
        CAPI_TOKEN_ERROR_CODES = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiAccessTokenStatusCheck$Companion;", "", "()V", "CAPI_TOKEN_ERROR_CODES", "", "", "getCAPI_TOKEN_ERROR_CODES", "()Ljava/util/Set;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Set<String> getCAPI_TOKEN_ERROR_CODES() {
            return CAPI_TOKEN_ERROR_CODES;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

