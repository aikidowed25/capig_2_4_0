/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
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
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiEventMatchQualityScoreCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils.CapiEmqUtils;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode;
import io.vertx.ext.web.client.WebClient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u001e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0002H\u0086@\u00a2\u0006\u0002\u0010%J*\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u001f2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0096@\u00a2\u0006\u0002\u0010+R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0094D\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u0006X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiEventMatchQualityScoreCheck;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "graphApiBaseUrl", "", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "(Lio/vertx/ext/web/client/WebClient;Ljava/lang/String;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;)V", "isEventNotification", "", "()Z", "notificationApplication", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getNotificationApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "systemLevelNotificationCode", "getSystemLevelNotificationCode", "()Ljava/lang/String;", "emqPolicy", "", "scoreDataList", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/CapiEmqUtils$EmqScoreData;", "fetchEmqScore", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "tenantId", "dataDestinationDTO", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runImpl", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticResult;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "subjects", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCapiEventMatchQualityScoreCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapiEventMatchQualityScoreCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiEventMatchQualityScoreCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n774#2:97\n865#2,2:98\n1557#2:100\n1628#2,3:101\n1557#2:104\n1628#2,3:105\n*S KotlinDebug\n*F\n+ 1 CapiEventMatchQualityScoreCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiEventMatchQualityScoreCheck\n*L\n52#1:97\n52#1:98,2\n53#1:100\n53#1:101,3\n93#1:104\n93#1:105,3\n*E\n"})
public final class CapiEventMatchQualityScoreCheck
extends CapigNotificationDiagnosticRule<DataDestinationDTO> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final String graphApiBaseUrl;
    @NotNull
    private final DataDestinationDbDao dataDestinationDbDao;
    @NotNull
    private final NotificationSubjectType subjectType;
    @NotNull
    private final NotificationSeverity severity;
    private final boolean isEventNotification;
    @NotNull
    private final String systemLevelNotificationCode;
    @NotNull
    private final NotificationApplication notificationApplication;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static final double EMQ_THRESHOLD = 5.0;

    @Inject
    public CapiEventMatchQualityScoreCheck(@NotNull WebClient webClient, @Named(value="graph api base url") @NotNull String graphApiBaseUrl, @NotNull DataDestinationDbDao dataDestinationDbDao) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)graphApiBaseUrl, (String)"graphApiBaseUrl");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        this.webClient = webClient;
        this.graphApiBaseUrl = graphApiBaseUrl;
        this.dataDestinationDbDao = dataDestinationDbDao;
        this.subjectType = NotificationSubjectType.DATA_DESTINATION;
        this.severity = NotificationSeverity.WARNING;
        this.systemLevelNotificationCode = DiagnosticCode.CAPI_EVENT_MATCH_QUALITY_LOW.toString();
        this.notificationApplication = NotificationApplication.CAPIG;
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
    protected NotificationApplication getNotificationApplication() {
        return this.notificationApplication;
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
                final /* synthetic */ CapiEventMatchQualityScoreCheck this$0;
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
                    $i$a$-filter-CapiEventMatchQualityScoreCheck$runImpl$results$1 = false;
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
                    $i$a$-map-CapiEventMatchQualityScoreCheck$runImpl$results$2 = false;
                    v0 = tenant.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var10_12;
                    $continuation.L$4 = subject;
                    $continuation.L$5 = var20_22;
                    $continuation.label = 1;
                    v1 = this.fetchEmqScore(v0, subject, (Continuation<? super DiagnosticResultStatus>)$continuation);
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
                $i$a$-map-CapiEventMatchQualityScoreCheck$runImpl$results$2 = false;
                var20_22 = (Collection)$continuation.L$5;
                subject = (DataDestinationDTO)$continuation.L$4;
                var10_12 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (CapiEventMatchQualityScoreCheck)$continuation.L$0;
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
     * Unable to fully structure code
     */
    @Nullable
    public final Object fetchEmqScore(@NotNull String var1_1, @NotNull DataDestinationDTO var2_2, @NotNull Continuation<? super DiagnosticResultStatus> $completion) {
        if (!($completion instanceof fetchEmqScore.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CapiEventMatchQualityScoreCheck this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchEmqScore(null, null, (Continuation<? super DiagnosticResultStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = dataDestinationDTO;
                $continuation.label = 1;
                v0 = CapiEmqUtils.INSTANCE.getCapiDestinationData((String)tenantId, dataDestinationDTO, this.dataDestinationDbDao, (Continuation<? super CapiEmqUtils.CapiDestinationData>)$continuation);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                dataDestinationDTO = (DataDestinationDTO)$continuation.L$1;
                this = (CapiEventMatchQualityScoreCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = (CapiEmqUtils.CapiDestinationData)v0;
                if (v1 == null) {
                    return DiagnosticResultStatus.SKIP;
                }
                config = v1;
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v2 = CapiEmqUtils.INSTANCE.fetchEmqData(this.webClient, this.graphApiBaseUrl, config, dataDestinationDTO.getId(), (Continuation<? super CapiEmqUtils.EmqApiResponse>)$continuation);
                if (v2 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl39
            }
            case 2: {
                this = (CapiEventMatchQualityScoreCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl39:
                // 2 sources

                apiResponse = (CapiEmqUtils.EmqApiResponse)v2;
                $continuation.L$0 = this;
                $continuation.L$1 = apiResponse;
                $continuation.label = 3;
                v3 = CapiEmqUtils.INSTANCE.getCapiEmqScores(apiResponse.getWebArray(), (Continuation<? super List<CapiEmqUtils.EmqScoreData>>)$continuation);
                if (v3 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl52
            }
            case 3: {
                apiResponse = (CapiEmqUtils.EmqApiResponse)$continuation.L$1;
                this = (CapiEventMatchQualityScoreCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl52:
                // 2 sources

                emqScoreList = (List)v3;
                return apiResponse.getSuccess() == false ? DiagnosticResultStatus.SKIP : (emqScoreList.size() <= 0 ? DiagnosticResultStatus.SKIP : (this.emqPolicy(emqScoreList) < 5.0 ? DiagnosticResultStatus.FAIL : DiagnosticResultStatus.PASS));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final double emqPolicy(List<CapiEmqUtils.EmqScoreData> scoreDataList) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = scoreDataList;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            CapiEmqUtils.EmqScoreData emqScoreData = (CapiEmqUtils.EmqScoreData)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.getCompositeScore());
        }
        return CollectionsKt.averageOfDouble((Iterable)((List)destination$iv$iv));
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiEventMatchQualityScoreCheck$Companion;", "", "()V", "EMQ_THRESHOLD", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

