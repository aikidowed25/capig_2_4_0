/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper$OptimalAndFallbackDomain
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.openbridge.UpdateOBModel
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerDomainHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.openbridge.UpdateOBModel;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u0015\u001a\u00020\u0016H\u0082@\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u0017\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerCertificateManager;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateManager;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "openBridgeClientDomainService", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "appRunnerDomainHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerDomainHandler;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerDomainHandler;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "process", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordCertificateDetail", "updateDomainManageStatus", "", "updateOBRecords", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAppRunnerCertificateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppRunnerCertificateManager.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerCertificateManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n1863#2,2:143\n1863#2,2:145\n*S KotlinDebug\n*F\n+ 1 AppRunnerCertificateManager.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerCertificateManager\n*L\n61#1:143,2\n125#1:145,2\n*E\n"})
public final class AppRunnerCertificateManager
implements CertificateManager {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final OpenBridgeClientDomainService openBridgeClientDomainService;
    @NotNull
    private final AppRunnerDomainHandler appRunnerDomainHandler;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final CloudbridgeFlags flags;

    @Inject
    public AppRunnerCertificateManager(@NotNull ConfigDao configDao, @NotNull TenantManager tenantManager, @NotNull OpenBridgeClientDomainService openBridgeClientDomainService, @NotNull AppRunnerDomainHandler appRunnerDomainHandler, @NotNull ClusterMetadata clusterMetadata, @NotNull DomainHelper domainHelper, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)openBridgeClientDomainService, (String)"openBridgeClientDomainService");
        Intrinsics.checkNotNullParameter((Object)appRunnerDomainHandler, (String)"appRunnerDomainHandler");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        this.configDao = configDao;
        this.tenantManager = tenantManager;
        this.openBridgeClientDomainService = openBridgeClientDomainService;
        this.appRunnerDomainHandler = appRunnerDomainHandler;
        this.clusterMetadata = clusterMetadata;
        this.domainHelper = domainHelper;
        this.flags = flags;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object process(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof process.1)) ** GOTO lbl-1000
        var18_2 = $completion;
        if ((var18_2.label & -2147483648) != 0) {
            var18_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.process((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var19_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.flags.get("enable_certificate_cron_job", (Continuation)$continuation);
                if (v0 == var19_4) {
                    return var19_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = ((CloudbridgeFlagSet)v0).getBool("enablecronJob");
                v2 = enablecronJob = v1 != null ? v1 : true;
                if (!enablecronJob) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.label = 2;
                v3 = this.updateDomainManageStatus((Continuation<? super Boolean>)$continuation);
                if (v3 == var19_4) {
                    return var19_4;
                }
                ** GOTO lbl36
            }
            case 2: {
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl36:
                // 2 sources

                updated = (Boolean)v3;
                $continuation.L$0 = this;
                $continuation.Z$0 = updated;
                $continuation.label = 3;
                v4 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v4 == var19_4) {
                    return var19_4;
                }
                ** GOTO lbl49
            }
            case 3: {
                updated = $continuation.Z$0;
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl49:
                // 2 sources

                domainConfig = (DomainConfig)v4;
                if (!updated) break;
                var16_8 = domainConfig.getPrimaryDomainName();
                $continuation.L$0 = this;
                $continuation.L$1 = domainConfig;
                $continuation.L$2 = var16_8;
                $continuation.label = 4;
                v5 = this.domainHelper.getOptimalHostDomain((Continuation)$continuation);
                if (v5 == var19_4) {
                    return var19_4;
                }
                ** GOTO lbl66
            }
            case 4: {
                var16_8 = (String)$continuation.L$2;
                domainConfig = (DomainConfig)$continuation.L$1;
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl66:
                // 2 sources

                if (!Intrinsics.areEqual((Object)var16_8, (Object)v5)) ** GOTO lbl114
                $continuation.L$0 = this;
                $continuation.L$1 = domainConfig;
                $continuation.L$2 = null;
                $continuation.label = 5;
                v6 = this.updateOBRecords((Continuation<? super Unit>)$continuation);
                if (v6 == var19_4) {
                    return var19_4;
                }
                ** GOTO lbl80
            }
            case 5: {
                domainConfig = (DomainConfig)$continuation.L$1;
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl80:
                // 2 sources

                if (domainConfig.isNeedsOBDomainBootstrap()) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = null;
                    $continuation.label = 6;
                    v7 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)process.2.INSTANCE, (Continuation)$continuation);
                    if (v7 == var19_4) {
                        return var19_4;
                    }
                }
                ** GOTO lbl114
            }
            case 6: {
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
                ** GOTO lbl114
            }
        }
        if (!domainConfig.isNeedsOBDomainBootstrap() || !(((CharSequence)domainConfig.getFallbackDomainName()).length() > 0)) ** GOTO lbl114
        $continuation.L$0 = this;
        $continuation.label = 7;
        v8 = this.updateOBRecords((Continuation<? super Unit>)$continuation);
        if (v8 == var19_4) {
            return var19_4;
        }
        ** GOTO lbl104
        {
            case 7: {
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl104:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.label = 8;
                v9 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)process.3.INSTANCE, (Continuation)$continuation);
                if (v9 == var19_4) {
                    return var19_4;
                }
                ** GOTO lbl114
            }
            case 8: {
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl114:
                // 6 sources

                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 9;
                v10 = this.tenantManager.getRawAllTenant((Continuation)$continuation);
                if (v10 == var19_4) {
                    return var19_4;
                }
                ** GOTO lbl126
            }
            case 9: {
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl126:
                // 2 sources

                tenants = (List)v10;
                $this$forEach$iv = tenants;
                $i$f$forEach = false;
                var8_12 = $this$forEach$iv.iterator();
lbl130:
                // 5 sources

                while (var8_12.hasNext()) {
                    element$iv = var8_12.next();
                    tenant = (Tenant)element$iv;
                    $i$a$-forEach-AppRunnerCertificateManager$process$4 = false;
                    var12_16 = tenant.getIngressDomains();
                    if (var12_16 == null || var12_16.isEmpty() != false) continue;
                    v11 = tenant.getIngressDomains();
                    Intrinsics.checkNotNullExpressionValue((Object)v11, (String)"getIngressDomains(...)");
                    v12 = CollectionsKt.first((List)v11);
                    Intrinsics.checkNotNullExpressionValue((Object)v12, (String)"first(...)");
                    tenantIngressDomain = (TenantIngressDomain)v12;
                    tenantId = tenant.getId();
                    Intrinsics.checkNotNull((Object)tenantId);
                    $continuation.L$0 = this;
                    $continuation.L$1 = var8_12;
                    $continuation.L$2 = tenant;
                    $continuation.L$3 = tenantIngressDomain;
                    $continuation.label = 10;
                    v13 = this.appRunnerDomainHandler.getTenantDomainManageStatus(tenantId, (Continuation<? super DomainManageStatusTypeDTO>)$continuation);
                    if (v13 == var19_4) {
                        return var19_4;
                    }
                    ** GOTO lbl162
                }
                break;
            }
            case 10: {
                $i$f$forEach = false;
                $i$a$-forEach-AppRunnerCertificateManager$process$4 = false;
                tenantIngressDomain = (TenantIngressDomain)$continuation.L$3;
                tenant = (Tenant)$continuation.L$2;
                var8_12 = (Iterator)$continuation.L$1;
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v13 = $result;
lbl162:
                // 2 sources

                if (Intrinsics.areEqual((Object)(tenantDomainStatus = (DomainManageStatusTypeDTO)v13).name(), (Object)tenantIngressDomain.getDomainManageStatus())) ** GOTO lbl130
                tenantIngressDomain.setDomainManageStatus(tenantDomainStatus.name());
                $continuation.L$0 = this;
                $continuation.L$1 = var8_12;
                $continuation.L$2 = tenant;
                $continuation.L$3 = null;
                $continuation.label = 11;
                v14 = this.tenantManager.updateRawTenant(tenant, (Continuation)$continuation);
                if (v14 == var19_4) {
                    return var19_4;
                }
                ** GOTO lbl181
            }
            case 11: {
                $i$f$forEach = false;
                $i$a$-forEach-AppRunnerCertificateManager$process$4 = false;
                tenant = (Tenant)$continuation.L$2;
                var8_12 = (Iterator)$continuation.L$1;
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v14 = $result;
lbl181:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = var8_12;
                $continuation.L$2 = tenant;
                $continuation.label = 12;
                v15 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                if (v15 == var19_4) {
                    return var19_4;
                }
                ** GOTO lbl197
            }
            case 12: {
                $i$f$forEach = false;
                $i$a$-forEach-AppRunnerCertificateManager$process$4 = false;
                tenant = (Tenant)$continuation.L$2;
                var8_12 = (Iterator)$continuation.L$1;
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v15 = $result;
lbl197:
                // 2 sources

                optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v15;
                $continuation.L$0 = this;
                $continuation.L$1 = var8_12;
                $continuation.L$2 = null;
                $continuation.label = 13;
                v16 = this.openBridgeClientDomainService.updateOB(new UpdateOBModel(tenant, this.clusterMetadata.getInstanceId(), optimalAndFallbackDomain.getOptimalDomain()).setFallbackDomain(optimalAndFallbackDomain.getFallbackDomain()), (Continuation)$continuation);
                if (v16 != var19_4) ** GOTO lbl130
                return var19_4;
            }
            case 13: {
                $i$f$forEach = false;
                $i$a$-forEach-AppRunnerCertificateManager$process$4 = false;
                var8_12 = (Iterator<T>)$continuation.L$1;
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v16 = $result;
                ** GOTO lbl130
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateDomainManageStatus(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof updateDomainManageStatus.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppRunnerCertificateManager.access$updateDomainManageStatus(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                previousCustomDomainStatus = ((DomainConfig)v0).getDomainManageStatus();
                $continuation.L$0 = this;
                $continuation.L$1 = previousCustomDomainStatus;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v1 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                previousCustomDomainStatus = (String)$continuation.L$1;
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                primaryDomainName = ((DomainConfig)v1).getPrimaryDomainName();
                $continuation.L$0 = this;
                $continuation.L$1 = previousCustomDomainStatus;
                $continuation.L$2 = primaryDomainName;
                $continuation.label = 3;
                v2 = this.appRunnerDomainHandler.getDomainManageStatus((Continuation<? super DomainManageStatusTypeDTO>)$continuation);
                if (v2 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl50
            }
            case 3: {
                primaryDomainName = (String)$continuation.L$2;
                previousCustomDomainStatus = (String)$continuation.L$1;
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl50:
                // 2 sources

                customDomainStatus = (DomainManageStatusTypeDTO)v2;
                if (DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW == DomainManageStatusTypeDTO.Companion.from(previousCustomDomainStatus) || DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW != customDomainStatus) break;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v3 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)updateDomainManageStatus.2.INSTANCE, (Continuation)$continuation);
                if (v3 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl63
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl63:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        if (((CharSequence)primaryDomainName).length() > 0 && DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW != customDomainStatus) {
            $continuation.L$0 = null;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.label = 5;
            v4 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)updateDomainManageStatus.3.INSTANCE, (Continuation)$continuation);
            if (v4 == var7_4) {
                return var7_4;
            }
        }
        ** GOTO lbl76
        {
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl76:
                // 2 sources

                return Boxing.boxBoolean((boolean)false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object recordCertificateDetail(@NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateOBRecords(Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateOBRecords.1)) ** GOTO lbl-1000
        var11_2 = $completion;
        if ((var11_2.label & -2147483648) != 0) {
            var11_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppRunnerCertificateManager.access$updateOBRecords(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var12_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.tenantManager.getRawAllTenant((Continuation)$continuation);
                if (v0 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                tenants = (List)v0;
                $this$forEach$iv = tenants;
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl26:
                // 4 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    tenant = (Tenant)element$iv;
                    $i$a$-forEach-AppRunnerCertificateManager$updateOBRecords$2 = false;
                    var9_12 = tenant.getIngressDomains();
                    if (!(var9_12 == null || var9_12.isEmpty() != false)) continue;
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.L$2 = tenant;
                    $continuation.label = 2;
                    v1 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                    if (v1 == var12_4) {
                        return var12_4;
                    }
                    ** GOTO lbl49
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-AppRunnerCertificateManager$updateOBRecords$2 = false;
                tenant = (Tenant)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl49:
                // 2 sources

                optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = this.openBridgeClientDomainService.updateOB(new UpdateOBModel(tenant, this.clusterMetadata.getInstanceId(), optimalAndFallbackDomain.getOptimalDomain()).setFallbackDomain(optimalAndFallbackDomain.getFallbackDomain()), (Continuation)$continuation);
                if (v2 != var12_4) ** GOTO lbl26
                return var12_4;
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-AppRunnerCertificateManager$updateOBRecords$2 = false;
                var5_8 = (Iterator<T>)$continuation.L$1;
                this = (AppRunnerCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
                ** GOTO lbl26
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$updateDomainManageStatus(AppRunnerCertificateManager $this, Continuation $completion) {
        return $this.updateDomainManageStatus((Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$updateOBRecords(AppRunnerCertificateManager $this, Continuation $completion) {
        return $this.updateOBRecords((Continuation<? super Unit>)$completion);
    }
}

