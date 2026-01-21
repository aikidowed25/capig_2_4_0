/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebUtils
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode
 *  com.meta.business.cloudbridge.util.GraphVersionKt
 *  io.vertx.core.Future
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  javax.inject.Named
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
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticResult;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiDestinationStatusCheck;
import com.facebook.business.cloudbridge.commons.web.WebUtils;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode;
import com.meta.business.cloudbridge.util.GraphVersionKt;
import io.vertx.core.Future;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0002\u0010\"J*\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0096@\u00a2\u0006\u0002\u0010)R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0094D\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u0014X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u0006X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiDestinationStatusCheck;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "graphApiBaseUrl", "", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "(Lio/vertx/ext/web/client/WebClient;Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;)V", "isEventNotification", "", "()Z", "notificationApplication", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getNotificationApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "systemLevelNotificationCode", "getSystemLevelNotificationCode", "()Ljava/lang/String;", "getMetaDatasetHasAppAssociatedStatus", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "tenantId", "dataDestinationId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runImpl", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticResult;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "subjects", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCapiDestinationStatusCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapiDestinationStatusCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiDestinationStatusCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n774#2:143\n865#2,2:144\n1557#2:146\n1628#2,3:147\n774#2:150\n865#2:151\n295#2,2:152\n866#2:154\n774#2:155\n865#2:156\n295#2,2:157\n866#2:159\n*S KotlinDebug\n*F\n+ 1 CapiDestinationStatusCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiDestinationStatusCheck\n*L\n52#1:143\n52#1:144,2\n53#1:146\n53#1:147,3\n76#1:150\n76#1:151\n77#1:152,2\n76#1:154\n79#1:155\n79#1:156\n80#1:157,2\n79#1:159\n*E\n"})
public final class CapiDestinationStatusCheck
extends CapigNotificationDiagnosticRule<DataDestinationDTO> {
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final String graphApiBaseUrl;
    @NotNull
    private final PipelineManager pipelineManager;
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

    @Inject
    public CapiDestinationStatusCheck(@NotNull WebClient webClient, @Named(value="graph api base url") @NotNull String graphApiBaseUrl, @NotNull PipelineManager pipelineManager, @NotNull DataDestinationDbDao dataDestinationDbDao) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)graphApiBaseUrl, (String)"graphApiBaseUrl");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        this.webClient = webClient;
        this.graphApiBaseUrl = graphApiBaseUrl;
        this.pipelineManager = pipelineManager;
        this.dataDestinationDbDao = dataDestinationDbDao;
        this.subjectType = NotificationSubjectType.DATA_DESTINATION;
        this.severity = NotificationSeverity.WARNING;
        this.systemLevelNotificationCode = DiagnosticCode.META_DATASET_NOT_ASSOCIATED_WITH_APP.toString();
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
                final /* synthetic */ CapiDestinationStatusCheck this$0;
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
                    $i$a$-filter-CapiDestinationStatusCheck$runImpl$results$1 = false;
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
                    $i$a$-map-CapiDestinationStatusCheck$runImpl$results$2 = false;
                    v0 = tenant.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var10_12;
                    $continuation.L$4 = subject;
                    $continuation.L$5 = var20_22;
                    $continuation.label = 1;
                    v1 = this.getMetaDatasetHasAppAssociatedStatus(v0, subject.getId(), (Continuation<? super DiagnosticResultStatus>)$continuation);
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
                $i$a$-map-CapiDestinationStatusCheck$runImpl$results$2 = false;
                var20_22 = (Collection)$continuation.L$5;
                subject = (DataDestinationDTO)$continuation.L$4;
                var10_12 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (CapiDestinationStatusCheck)$continuation.L$0;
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
    public final Object getMetaDatasetHasAppAssociatedStatus(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super DiagnosticResultStatus> $completion) {
        if (!($completion instanceof getMetaDatasetHasAppAssociatedStatus.1)) ** GOTO lbl-1000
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
                final /* synthetic */ CapiDestinationStatusCheck this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMetaDatasetHasAppAssociatedStatus(null, null, (Continuation<? super DiagnosticResultStatus>)((Continuation)this));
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
                $continuation.L$2 = dataDestinationId;
                $continuation.label = 1;
                v0 = this.pipelineManager.getPipelines(tenantId, (Continuation<? super List<PipelineDTO>>)$continuation);
                if (v0 == var22_6) {
                    return var22_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                dataDestinationId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapiDestinationStatusCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                $this$filter$iv = (Iterable)v0;
                $i$f$filter = false;
                var7_10 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    pipelineDTO = (PipelineDTO)element$iv$iv;
                    $i$a$-filter-CapiDestinationStatusCheck$getMetaDatasetHasAppAssociatedStatus$pipelines$1 = false;
                    $this$firstOrNull$iv = pipelineDTO.getDataDestinations();
                    $i$f$firstOrNull = false;
                    for (T element$iv : $this$firstOrNull$iv) {
                        it = (DataDestinationDTO)element$iv;
                        $i$a$-firstOrNull-CapiDestinationStatusCheck$getMetaDatasetHasAppAssociatedStatus$pipelines$1$1 = false;
                        if (!Intrinsics.areEqual((Object)it.getId(), (Object)dataDestinationId)) continue;
                        v1 = element$iv;
                        ** GOTO lbl43
                    }
                    v1 = null;
lbl43:
                    // 2 sources

                    if (!(v1 != null)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = (List)destination$iv$iv;
                $i$f$filter = false;
                $this$filterTo$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (PipelineDTO)element$iv$iv;
                    $i$a$-filter-CapiDestinationStatusCheck$getMetaDatasetHasAppAssociatedStatus$pipelines$2 = false;
                    $this$firstOrNull$iv = it.getDataSources();
                    $i$f$firstOrNull = false;
                    for (T element$iv : $this$firstOrNull$iv) {
                        it = (DataSourceDTO)element$iv;
                        $i$a$-firstOrNull-CapiDestinationStatusCheck$getMetaDatasetHasAppAssociatedStatus$pipelines$2$1 = false;
                        if (!(it.getType() == DataSourceType.ADVERTISER_HOSTED_SDK)) continue;
                        v2 = element$iv;
                        ** GOTO lbl64
                    }
                    v2 = null;
lbl64:
                    // 2 sources

                    if (!(v2 != null)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                pipelines = (List)destination$iv$iv;
                if (pipelines.isEmpty()) {
                    return DiagnosticResultStatus.SKIP;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v3 = this.dataDestinationDbDao.getById(tenantId, dataDestinationId, (Continuation)$continuation);
                if (v3 == var22_6) {
                    return var22_6;
                }
                ** GOTO lbl83
            }
            case 2: {
                this = (CapiDestinationStatusCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl83:
                // 2 sources

                Intrinsics.checkNotNull((Object)v3);
                destinationConfig = (DataDestinationConfig)v3;
                v4 = customConfigs = (MetaCAPIConfig)ConversionKt.readConfig((Map)destinationConfig.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                accessToken = v4 != null ? v4.getAccessToken() : null;
                v5 = customConfigs;
                metaDatasetId = v5 != null ? v5.getDestinationId() : null;
                v6 = customConfigs;
                apiVersion = GraphVersionKt.getSupportedGraphVersion((String)(v6 != null ? v6.getApiVersion() : null));
                var10_14 = accessToken;
                if (var10_14 == null || var10_14.length() == 0 || (var10_14 = (CharSequence)metaDatasetId) == null || var10_14.length() == 0) {
                    return DiagnosticResultStatus.FAIL;
                }
                v7 = this.webClient.getAbs(this.graphApiBaseUrl + "/" + apiVersion + "/533664028219413/sgw_dataset_status").addQueryParam("access_token", accessToken).addQueryParam("dataset_id", metaDatasetId).send();
                Intrinsics.checkNotNullExpressionValue((Object)v7, (String)"send(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = accessToken;
                $continuation.L$2 = metaDatasetId;
                $continuation.L$3 = apiVersion;
                $continuation.label = 3;
                v8 = VertxCoroutineKt.coAwait((Future)v7, (Continuation)$continuation);
                if (v8 == var22_6) {
                    return var22_6;
                }
                ** GOTO lbl112
            }
            case 3: {
                apiVersion = (String)$continuation.L$3;
                metaDatasetId = (String)$continuation.L$2;
                accessToken = (String)$continuation.L$1;
                this = (CapiDestinationStatusCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl112:
                // 2 sources

                if (WebUtils.INSTANCE.isSuccessResponse((response = (HttpResponse)v8).statusCode())) ** GOTO lbl128
                v9 = this.webClient.getAbs(this.graphApiBaseUrl + "/" + apiVersion + "/" + metaDatasetId + "/cloudbridge_dataset_status").addQueryParam("access_token", accessToken).send();
                Intrinsics.checkNotNullExpressionValue((Object)v9, (String)"send(...)");
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v10 = VertxCoroutineKt.coAwait((Future)v9, (Continuation)$continuation);
                if (v10 == var22_6) {
                    return var22_6;
                }
                ** GOTO lbl127
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl127:
                // 2 sources

                response = (HttpResponse)v10;
lbl128:
                // 2 sources

                if (WebUtils.INSTANCE.isSuccessResponse(response.statusCode()) && (responseBodyData = (responseBody = response.bodyAsJsonObject()).getJsonArray("data")).getJsonObject(0).containsKey("has_app_associated")) {
                    isAppAssociated = responseBodyData.getJsonObject(0).getBoolean("has_app_associated");
                    Intrinsics.checkNotNull((Object)isAppAssociated);
                    return isAppAssociated != false ? DiagnosticResultStatus.PASS : DiagnosticResultStatus.FAIL;
                }
                return DiagnosticResultStatus.SKIP;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

