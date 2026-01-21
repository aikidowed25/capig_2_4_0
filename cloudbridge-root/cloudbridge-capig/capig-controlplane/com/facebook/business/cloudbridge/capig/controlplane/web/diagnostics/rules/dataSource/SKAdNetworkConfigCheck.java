/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.ConversionBitsConfig
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigVO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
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
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticResult;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.SKAdNetworkConfigCheck;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.ConversionBitsConfig;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigVO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0002H\u0082@\u00a2\u0006\u0002\u0010!J*\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020#H\u0096@\u00a2\u0006\u0002\u0010(R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0094D\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u0012X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001aX\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006)"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/SKAdNetworkConfigCheck;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "sdkManager", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "appConfigMetaClient", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AppConfigMetaClient;", "(Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AppConfigMetaClient;)V", "isEventNotification", "", "()Z", "notificationApplication", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getNotificationApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "systemLevelNotificationCode", "", "getSystemLevelNotificationCode", "()Ljava/lang/String;", "getSKAdNetworkConfigStatus", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "tenantId", "dataSourceDTO", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runImpl", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticResult;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "subjects", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSKAdNetworkConfigCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SKAdNetworkConfigCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/SKAdNetworkConfigCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1557#2:85\n1628#2,3:86\n*S KotlinDebug\n*F\n+ 1 SKAdNetworkConfigCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/SKAdNetworkConfigCheck\n*L\n40#1:85\n40#1:86,3\n*E\n"})
public final class SKAdNetworkConfigCheck
extends CapigNotificationDiagnosticRule<DataSourceDTO> {
    @NotNull
    private final AhSdkService sdkManager;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final AppConfigMetaClient appConfigMetaClient;
    @NotNull
    private final NotificationApplication notificationApplication;
    private final boolean isEventNotification;
    @NotNull
    private final String systemLevelNotificationCode;
    @NotNull
    private final NotificationSubjectType subjectType;
    @NotNull
    private final NotificationSeverity severity;

    @Inject
    public SKAdNetworkConfigCheck(@NotNull AhSdkService sdkManager, @NotNull PipelineManager pipelineManager, @NotNull AppConfigMetaClient appConfigMetaClient) {
        Intrinsics.checkNotNullParameter((Object)sdkManager, (String)"sdkManager");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)appConfigMetaClient, (String)"appConfigMetaClient");
        this.sdkManager = sdkManager;
        this.pipelineManager = pipelineManager;
        this.appConfigMetaClient = appConfigMetaClient;
        this.notificationApplication = NotificationApplication.CAPIG;
        this.systemLevelNotificationCode = DiagnosticCode.SKAN_CONFIG_NOT_VALID.toString();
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
    public Object runImpl(@NotNull Tenant var1_1, @NotNull List<DataSourceDTO> var2_2, @NotNull Continuation<? super List<CapigDiagnosticResult>> $completion) {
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
                final /* synthetic */ SKAdNetworkConfigCheck this$0;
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
                    var12_14 = (DataSourceDTO)item$iv$iv;
                    var20_22 = destination$iv$iv;
                    $i$a$-map-SKAdNetworkConfigCheck$runImpl$results$1 = false;
                    v0 = tenant.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var10_12;
                    $continuation.L$4 = subject;
                    $continuation.L$5 = var20_22;
                    $continuation.label = 1;
                    v1 = this.getSKAdNetworkConfigStatus(v0, subject, (Continuation<? super DiagnosticResultStatus>)$continuation);
                    if (v1 == var23_6) {
                        return var23_6;
                    }
                    ** GOTO lbl49
                }
                break;
            }
            case 1: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-SKAdNetworkConfigCheck$runImpl$results$1 = false;
                var20_22 = (Collection)$continuation.L$5;
                subject = (DataSourceDTO)$continuation.L$4;
                var10_12 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (SKAdNetworkConfigCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl49:
                // 2 sources

                status = (DiagnosticResultStatus)v1;
                var14_16 = this.getName();
                var16_18 = subject.getName();
                var17_19 = subject.getId();
                var18_20 = this.getSubjectType();
                var19_21 = this.getSeverity();
                var20_22.add(new CapigDiagnosticResult(tenant, var16_18, null, var14_16, var17_19, var18_20, var19_21, status, 4, null));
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
    private final Object getSKAdNetworkConfigStatus(String var1_1, DataSourceDTO var2_2, Continuation<? super DiagnosticResultStatus> $completion) {
        if (!($completion instanceof getSKAdNetworkConfigStatus.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ SKAdNetworkConfigCheck this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return SKAdNetworkConfigCheck.access$getSKAdNetworkConfigStatus(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!dataSourceDTO.getActive() || dataSourceDTO.getType() != DataSourceType.ADVERTISER_HOSTED_SDK) {
                    return DiagnosticResultStatus.SKIP;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceDTO;
                $continuation.label = 1;
                v0 = this.sdkManager.fetchSdkConfig(tenantId, dataSourceDTO.getId(), "default", "1.0", (Continuation)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl28
            }
            case 1: {
                dataSourceDTO = (DataSourceDTO)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (SKAdNetworkConfigCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                v1 = (AhSdkConfigVO)v0;
                if (v1 == null) {
                    return DiagnosticResultStatus.SKIP;
                }
                sdkConfig = v1;
                if (!sdkConfig.isSkAdNetworkReportingEnabled().booleanValue()) {
                    return DiagnosticResultStatus.SKIP;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v2 = this.pipelineManager.getCAPIConfigFromDataSource(tenantId, dataSourceDTO.getId(), (Continuation<? super MetaCAPIConfig>)$continuation);
                ** if (v2 != var8_6) goto lbl43
lbl42:
                // 1 sources

                return var8_6;
lbl43:
                // 1 sources

                ** GOTO lbl50
            }
            case 2: {
                this = (SKAdNetworkConfigCheck)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl50:
                // 2 sources

                v3 = (MetaCAPIConfig)v2;
                v4 = metaDatasetId = v3 != null ? v3.getDestinationId() : null;
                Intrinsics.checkNotNull((Object)v4);
                $continuation.L$0 = null;
                $continuation.label = 3;
                v5 = this.appConfigMetaClient.loadSkanConversionBitsConfig(v4, (Continuation)$continuation);
                ** if (v5 != var8_6) goto lbl58
lbl57:
                // 1 sources

                return var8_6;
lbl58:
                // 1 sources

                ** GOTO lbl64
            }
            case 3: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl64:
                    // 2 sources

                    if ((ConversionBitsConfig)v5 == null) {
                        return DiagnosticResultStatus.FAIL;
                    }
                }
                catch (Exception var5_9) {
                    return DiagnosticResultStatus.SKIP;
                }
                return DiagnosticResultStatus.PASS;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getSKAdNetworkConfigStatus(SKAdNetworkConfigCheck $this, String tenantId, DataSourceDTO dataSourceDTO, Continuation $completion) {
        return $this.getSKAdNetworkConfigStatus(tenantId, dataSourceDTO, (Continuation<? super DiagnosticResultStatus>)$completion);
    }
}

