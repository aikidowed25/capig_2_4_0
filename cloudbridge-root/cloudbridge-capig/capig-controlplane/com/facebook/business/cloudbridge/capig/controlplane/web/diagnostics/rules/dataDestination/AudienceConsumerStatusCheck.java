/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService
 *  com.facebook.business.audience.services.interfaces.AudienceService
 *  com.facebook.business.audience.vos.AudienceRuleVO
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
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
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination;

import com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.audience.vos.AudienceRuleVO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationAudienceStorageConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticResult;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.AudienceConsumerStatusCheck;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020#H\u0002J*\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0%2\u0006\u0010\u001f\u001a\u00020 2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020%H\u0096@\u00a2\u0006\u0002\u0010'R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0094D\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001aX\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/AudienceConsumerStatusCheck;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "audienceConsumerService", "Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;", "dataDestinationManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;", "audienceService", "Lcom/facebook/business/audience/services/interfaces/AudienceService;", "(Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;Lcom/facebook/business/audience/services/interfaces/AudienceService;)V", "isEventNotification", "", "()Z", "notificationApplication", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getNotificationApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "systemLevelNotificationCode", "", "getSystemLevelNotificationCode", "()Ljava/lang/String;", "createDiagnosticResult", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticResult;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "subject", "status", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "runImpl", "", "subjects", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceConsumerStatusCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceConsumerStatusCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/AudienceConsumerStatusCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n774#2:82\n865#2,2:83\n1557#2:85\n1628#2,2:86\n1734#2,2:88\n1734#2,3:90\n1736#2:93\n1630#2:94\n*S KotlinDebug\n*F\n+ 1 AudienceConsumerStatusCheck.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/AudienceConsumerStatusCheck\n*L\n42#1:82\n42#1:83,2\n43#1:85\n43#1:86,2\n54#1:88,2\n55#1:90,3\n54#1:93\n43#1:94\n*E\n"})
public final class AudienceConsumerStatusCheck
extends CapigNotificationDiagnosticRule<DataDestinationDTO> {
    @NotNull
    private final AudienceConsumerService audienceConsumerService;
    @NotNull
    private final DataDestinationManager dataDestinationManager;
    @NotNull
    private final AudienceService audienceService;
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
    public AudienceConsumerStatusCheck(@NotNull AudienceConsumerService audienceConsumerService, @NotNull DataDestinationManager dataDestinationManager, @NotNull AudienceService audienceService) {
        Intrinsics.checkNotNullParameter((Object)audienceConsumerService, (String)"audienceConsumerService");
        Intrinsics.checkNotNullParameter((Object)dataDestinationManager, (String)"dataDestinationManager");
        Intrinsics.checkNotNullParameter((Object)audienceService, (String)"audienceService");
        this.audienceConsumerService = audienceConsumerService;
        this.dataDestinationManager = dataDestinationManager;
        this.audienceService = audienceService;
        this.notificationApplication = NotificationApplication.CAPIG;
        this.systemLevelNotificationCode = DiagnosticCode.CUSTOM_AUDIENCE_INACTIVE.toString();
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
        block15: {
            block16: {
                block17: {
                    block18: {
                        block14: {
                            if (!($completion instanceof runImpl.1)) ** GOTO lbl-1000
                            var31_4 = $completion;
                            if ((var31_4.label & -2147483648) != 0) {
                                var31_4.label -= -2147483648;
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
                                    Object L$6;
                                    Object L$7;
                                    Object L$8;
                                    /* synthetic */ Object result;
                                    final /* synthetic */ AudienceConsumerStatusCheck this$0;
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
                            var32_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            block0 : switch ($continuation.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    $this$filter$iv = (Iterable)subjects;
                                    $i$f$filter = false;
                                    var6_9 = $this$filter$iv;
                                    destination$iv$iv = new ArrayList<E>();
                                    $i$f$filterTo = false;
                                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                                        it = (DataDestinationDTO)element$iv$iv;
                                        $i$a$-filter-AudienceConsumerStatusCheck$runImpl$2 = false;
                                        if (!(it.getType() == DataDestinationType.AUDIENCE_STORAGE)) continue;
                                        destination$iv$iv.add(element$iv$iv);
                                    }
                                    $this$map$iv = (List)destination$iv$iv;
                                    $i$f$map = false;
                                    $this$filterTo$iv$iv = $this$map$iv;
                                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                    $i$f$mapTo = false;
                                    var9_12 = $this$mapTo$iv$iv.iterator();
lbl30:
                                    // 2 sources

                                    while (var9_12.hasNext()) {
                                        item$iv$iv = var9_12.next();
                                        it = (DataDestinationDTO)item$iv$iv;
                                        var29_32 = destination$iv$iv;
                                        $i$a$-map-AudienceConsumerStatusCheck$runImpl$3 = false;
                                        v0 = tenant.getId();
                                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                                        $continuation.L$0 = this;
                                        $continuation.L$1 = tenant;
                                        $continuation.L$2 = destination$iv$iv;
                                        $continuation.L$3 = var9_12;
                                        $continuation.L$4 = subject;
                                        $continuation.L$5 = var29_32;
                                        $continuation.L$6 = null;
                                        $continuation.L$7 = null;
                                        $continuation.L$8 = null;
                                        $continuation.label = 1;
                                        v1 = this.dataDestinationManager.getDataDestinationAudienceStorageConfig(v0, subject.getId(), (Continuation<? super DataDestinationAudienceStorageConfigDTO>)$continuation);
                                        if (v1 == var32_6) {
                                            return var32_6;
                                        }
                                        ** GOTO lbl64
                                    }
                                    break block15;
                                }
                                case 1: {
                                    $i$f$map = false;
                                    $i$f$mapTo = false;
                                    $i$a$-map-AudienceConsumerStatusCheck$runImpl$3 = false;
                                    var29_32 = (Collection)$continuation.L$5;
                                    subject = (DataDestinationDTO)$continuation.L$4;
                                    var9_12 = (Iterator<T>)$continuation.L$3;
                                    destination$iv$iv = (Collection)$continuation.L$2;
                                    tenant = (Tenant)$continuation.L$1;
                                    this = (AudienceConsumerStatusCheck)$continuation.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v1 = $result;
lbl64:
                                    // 2 sources

                                    if ((v2 = (audienceConfig = (DataDestinationAudienceStorageConfigDTO)v1)) != null && (v2 = v2.getStorageId()) != null) ** GOTO lbl67
                                    v3 = this.createDiagnosticResult(tenant, subject, DiagnosticResultStatus.SKIP);
                                    break block16;
lbl67:
                                    // 1 sources

                                    storeId = v2;
                                    $this$all$iv = this.audienceService.getRulesByStoreId((String)storeId);
                                    $i$f$all = false;
                                    if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) ** GOTO lbl73
                                    v4 = true;
                                    break block17;
lbl73:
                                    // 1 sources

                                    var18_21 = $this$all$iv.iterator();
lbl74:
                                    // 2 sources

                                    while (var18_21.hasNext()) {
                                        element$iv = var18_21.next();
                                        rule = (AudienceRuleVO)element$iv;
                                        $i$a$-all-AudienceConsumerStatusCheck$runImpl$3$result$1 = false;
                                        $this$all$iv = rule.getConsumerIds();
                                        $i$f$all = false;
                                        if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                                            v5 = true;
                                            break block14;
                                        }
                                        var24_27 = $this$all$iv.iterator();
lbl84:
                                        // 2 sources

                                        while (var24_27.hasNext()) {
                                            element$iv = var24_27.next();
                                            consumerId = (String)element$iv;
                                            $i$a$-all-AudienceConsumerStatusCheck$runImpl$3$result$1$1 = false;
                                            var28_31 = this.audienceConsumerService;
                                            $continuation.L$0 = this;
                                            $continuation.L$1 = tenant;
                                            $continuation.L$2 = destination$iv$iv;
                                            $continuation.L$3 = var9_12;
                                            $continuation.L$4 = subject;
                                            $continuation.L$5 = var18_21;
                                            $continuation.L$6 = rule;
                                            $continuation.L$7 = var24_27;
                                            $continuation.L$8 = var29_32;
                                            $continuation.label = 2;
                                            v6 = var28_31.checkHealth(rule.getId(), consumerId, (Continuation)$continuation);
                                            if (v6 == var32_6) {
                                                return var32_6;
                                            }
                                            ** GOTO lbl124
                                        }
                                        break block0;
                                    }
                                    break block18;
                                }
                                case 2: {
                                    $i$f$map = false;
                                    $i$f$mapTo = false;
                                    $i$a$-map-AudienceConsumerStatusCheck$runImpl$3 = false;
                                    $i$f$all = false;
                                    $i$a$-all-AudienceConsumerStatusCheck$runImpl$3$result$1 = false;
                                    $i$f$all = false;
                                    $i$a$-all-AudienceConsumerStatusCheck$runImpl$3$result$1$1 = false;
                                    var29_32 = (Collection)$continuation.L$8;
                                    var24_27 = (Iterator<T>)$continuation.L$7;
                                    rule = (AudienceRuleVO)$continuation.L$6;
                                    var18_21 = (Iterator<T>)$continuation.L$5;
                                    subject = (DataDestinationDTO)$continuation.L$4;
                                    var9_12 = (Iterator<T>)$continuation.L$3;
                                    destination$iv$iv = (Collection)$continuation.L$2;
                                    tenant = (Tenant)$continuation.L$1;
                                    this = (AudienceConsumerStatusCheck)$continuation.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v6 = $result;
lbl124:
                                    // 2 sources

                                    if (((Boolean)v6).booleanValue()) ** GOTO lbl84
                                    v5 = false;
                                    break block14;
                                }
                            }
                            v5 = true;
                        }
                        if (v5) ** GOTO lbl74
                        v4 = false;
                        break block17;
                    }
                    v4 = true;
                }
                result = v4;
                status = result != false ? DiagnosticResultStatus.PASS : DiagnosticResultStatus.FAIL;
                v3 = this.createDiagnosticResult(tenant, subject, status);
            }
            var29_32.add(v3);
            ** GOTO lbl30
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final CapigDiagnosticResult createDiagnosticResult(Tenant tenant, DataDestinationDTO subject, DiagnosticResultStatus status) {
        String string = this.getName();
        String string2 = subject.getName();
        String string3 = subject.getId();
        NotificationSubjectType notificationSubjectType = this.getSubjectType();
        NotificationSeverity notificationSeverity = this.getSeverity();
        return new CapigDiagnosticResult(tenant, string2, null, string, string3, notificationSubjectType, notificationSeverity, status, 4, null);
    }
}

