/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator$CnameStatus
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.openbridge.UpdateOBModel
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.gcp;

import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateDetailDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CloudflareSnippetCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.DNSValidationStatusTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.DomainRecordDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.DomainRecordsDTO;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateCountsDTO;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateCountsFetchStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandlerBaseService;
import com.facebook.business.cloudbridge.hub.k8s.certificates.TenantDataRoutingEnabledStatusDTO;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPDomainHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.openbridge.UpdateOBModel;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001>BO\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u001eH\u0096@\u00a2\u0006\u0002\u0010\u0018J\u000e\u0010\u001f\u001a\u00020 H\u0096@\u00a2\u0006\u0002\u0010\u0018J\u000e\u0010!\u001a\u00020\"H\u0096@\u00a2\u0006\u0002\u0010\u0018J\u000e\u0010#\u001a\u00020$H\u0096@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010%\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u0016\u0010&\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ&\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010.J\u000e\u0010/\u001a\u000200H\u0096@\u00a2\u0006\u0002\u0010\u0018J\u0016\u00101\u001a\u00020(2\u0006\u00102\u001a\u000203H\u0096@\u00a2\u0006\u0002\u00104J\u0016\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u0016\u00108\u001a\u0002062\u0006\u00109\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u001e\u0010:\u001a\u0002062\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00107\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010;J\u001e\u0010<\u001a\u0002062\u0006\u00107\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010;R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006?"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPDomainHandler;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandlerBaseService;", "gcpCertificateManager", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCertificateManager;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "dnsValidator", "Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "openBridgeClientDomainService", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "infraTelemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "(Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCertificateManager;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;)V", "deleteCertificate", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTenantCertificate", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCertStatus", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateDetailDTO;", "getCertificateCounts", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateCountsDTO;", "getDNSRecords", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DomainRecordsDTO;", "getDomainManageStatus", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainManageStatusTypeDTO;", "getTenantDNSRecords", "getTenantDomainManageStatus", "isAuthorizedToIssueCertificate", "", "domain", "isCloudflareSnippetAvailable", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CloudflareSnippetCreationResultDTO;", "token", "zoneId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isTenantDataRoutingEnabled", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/TenantDataRoutingEnabledStatusDTO;", "isTenantDomainActive", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestCert", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateCreationResultDTO;", "domainName", "requestHubCert", "hubDomainName", "requestTenantCert", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestWildcardCert", "cdnDomainName", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGCPDomainHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GCPDomainHandler.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPDomainHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,382:1\n774#2:383\n865#2,2:384\n774#2:386\n865#2,2:387\n*S KotlinDebug\n*F\n+ 1 GCPDomainHandler.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPDomainHandler\n*L\n299#1:383\n299#1:384,2\n300#1:386\n300#1:387,2\n*E\n"})
public final class GCPDomainHandler
extends DomainHandlerBaseService
implements DomainHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final GCPCertificateManager gcpCertificateManager;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final DNSValidator dnsValidator;
    @NotNull
    private final IngressDomainService ingressDomainService;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final OpenBridgeClientDomainService openBridgeClientDomainService;
    @NotNull
    private final InfraTelemetryPublisher infraTelemetryPublisher;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final String CERTIFICATE_NAME = "ingress-certificate-agency-native-lb";
    @NotNull
    private static final String INGRESS_NAME = "gce-ingress";
    private static final int DEFAULT_MAX_ALLOWED_CERT_COUNT = 15;
    private static final int RESERVED_CERTIFICATE_COUNT = 2;

    @Inject
    public GCPDomainHandler(@NotNull GCPCertificateManager gcpCertificateManager, @NotNull ConfigDao configDao, @NotNull DNSValidator dnsValidator, @NotNull IngressDomainService ingressDomainService, @NotNull TenantDbDao tenantDbDao, @NotNull OpenBridgeClientDomainService openBridgeClientDomainService, @NotNull InfraTelemetryPublisher infraTelemetryPublisher, @NotNull ClusterMetadata clusterMetadata, @NotNull DomainHelper domainHelper) {
        Intrinsics.checkNotNullParameter((Object)gcpCertificateManager, (String)"gcpCertificateManager");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)dnsValidator, (String)"dnsValidator");
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)openBridgeClientDomainService, (String)"openBridgeClientDomainService");
        Intrinsics.checkNotNullParameter((Object)infraTelemetryPublisher, (String)"infraTelemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        super(tenantDbDao, openBridgeClientDomainService, infraTelemetryPublisher, clusterMetadata, domainHelper, dnsValidator);
        this.gcpCertificateManager = gcpCertificateManager;
        this.configDao = configDao;
        this.dnsValidator = dnsValidator;
        this.ingressDomainService = ingressDomainService;
        this.tenantDbDao = tenantDbDao;
        this.openBridgeClientDomainService = openBridgeClientDomainService;
        this.infraTelemetryPublisher = infraTelemetryPublisher;
        this.clusterMetadata = clusterMetadata;
        this.domainHelper = domainHelper;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object requestCert(@NotNull String var1_1, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        if (!($completion instanceof requestCert.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ GCPDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.requestCert(null, (Continuation<? super CertificateCreationResultDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                GCPDomainHandler.logger.info((Function0)new Function0<Object>(domainName){
                    final /* synthetic */ String $domainName;
                    {
                        this.$domainName = $domainName;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Requesting certificate for domain " + this.$domainName;
                    }
                });
                this.gcpCertificateManager.createCertificate(domainName, "ingress-certificate-agency-native-lb");
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)new Function1<DomainConfig, DomainConfig>(domainName){
                    final /* synthetic */ String $domainName;
                    {
                        this.$domainName = $domainName;
                        super(1);
                    }

                    public final DomainConfig invoke(DomainConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return DomainConfig.copy$default((DomainConfig)it, (String)this.$domainName, null, (String)"DOMAIN_SELECTED", null, null, null, null, (boolean)false, (boolean)false, (boolean)false, (int)1018, null);
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var6_5) goto lbl22
lbl21:
                // 1 sources

                return var6_5;
lbl22:
                // 1 sources

                ** GOTO lbl30
            }
            case 1: {
                domainName = (String)$continuation.L$1;
                this = (GCPDomainHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl30:
                    // 2 sources

                    return new CertificateCreationResultDTO(CertificateStatusTypeDTO.PENDING_VALIDATION, null, 2, null);
                }
                catch (Exception e) {
                    GCPDomainHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(domainName){
                        final /* synthetic */ String $domainName;
                        {
                            this.$domainName = $domainName;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to create a certificate for domain " + this.$domainName;
                        }
                    });
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.label = 2;
                    v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)requestCert.5.INSTANCE, (Continuation)$continuation);
                    if (v1 == var6_5) {
                        return var6_5;
                    }
                    ** GOTO lbl43
                }
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl43:
                // 2 sources

                return new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getDomainManageStatus(@NotNull Continuation<? super DomainManageStatusTypeDTO> $completion) {
        if (!($completion instanceof getDomainManageStatus.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GCPDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDomainManageStatus((Continuation<? super DomainManageStatusTypeDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if (DomainManageStatusTypeDTO.Companion.from(domainManageStatus = ((DomainConfig)v0).getDomainManageStatus()) == DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB) {
                    v1 = DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW;
                } else {
                    v1 = DomainManageStatusTypeDTO.Companion.from(domainManageStatus);
                    if (v1 == null) {
                        v1 = DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED;
                    }
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getDNSRecords(@NotNull Continuation<? super DomainRecordsDTO> $completion) {
        if (!($completion instanceof getDNSRecords.1)) ** GOTO lbl-1000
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
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ GCPDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDNSRecords((Continuation<? super DomainRecordsDTO>)((Continuation)this));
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
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                primaryDomain = ((DomainConfig)v0).getPrimaryDomainName();
                lbIPv4 = this.ingressDomainService.getIngressLoadBalancerIP("gce-ingress");
                lbIPv6 = this.ingressDomainService.getIngressLoadBalancerIPv6();
                v1 = this.getDnsRecordExistsCache().get((Object)("A:" + primaryDomain + ":" + lbIPv4));
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"get(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.L$2 = lbIPv4;
                $continuation.L$3 = lbIPv6;
                $continuation.label = 2;
                v2 = FutureKt.await((CompletionStage)v1, (Continuation)$continuation);
                if (v2 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl43
            }
            case 2: {
                lbIPv6 = (String)$continuation.L$3;
                lbIPv4 = (String)$continuation.L$2;
                primaryDomain = (String)$continuation.L$1;
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl43:
                // 2 sources

                dnsValidationResultIPv4 = (DNSValidationStatusTypeDTO)v2;
                v3 = this.getDnsRecordExistsCache().get((Object)("AAAA:" + primaryDomain + ":" + lbIPv6));
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.L$2 = lbIPv4;
                $continuation.L$3 = lbIPv6;
                $continuation.L$4 = dnsValidationResultIPv4;
                $continuation.label = 3;
                v4 = FutureKt.await((CompletionStage)v3, (Continuation)$continuation);
                if (v4 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl64
            }
            case 3: {
                dnsValidationResultIPv4 = (DNSValidationStatusTypeDTO)$continuation.L$4;
                lbIPv6 = (String)$continuation.L$3;
                lbIPv4 = (String)$continuation.L$2;
                primaryDomain = (String)$continuation.L$1;
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl64:
                // 2 sources

                dnsValidationResultIPv6 = (DNSValidationStatusTypeDTO)v4;
                if (dnsValidationResultIPv4 != DNSValidationStatusTypeDTO.VALIDATED) {
                    this.getDnsRecordExistsCache().synchronous().invalidate((Object)(primaryDomain + ":" + lbIPv4));
                }
                if (dnsValidationResultIPv6 != DNSValidationStatusTypeDTO.VALIDATED) {
                    this.getDnsRecordExistsCache().synchronous().invalidate((Object)(primaryDomain + ":" + lbIPv6));
                }
                Intrinsics.checkNotNull((Object)dnsValidationResultIPv4);
                domainRecordDTOIPv4 = new DomainRecordDTO("A", primaryDomain, lbIPv4, "LB", true, dnsValidationResultIPv4);
                Intrinsics.checkNotNull((Object)dnsValidationResultIPv6);
                domainRecordDTOIPv6 = new DomainRecordDTO("AAAA", primaryDomain, lbIPv6, "LB", true, dnsValidationResultIPv6);
                var9_12 = new DomainRecordDTO[]{domainRecordDTOIPv4, domainRecordDTOIPv6};
                return new DomainRecordsDTO(var9_12);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object getCertStatus(@NotNull Continuation<? super CertificateDetailDTO> $completion) {
        return new CertificateDetailDTO(CertificateStatusTypeDTO.NOT_CREATED, false, 0);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object deleteCertificate(@NotNull Continuation<? super CertificateStatusTypeDTO> $completion) {
        if (!($completion instanceof deleteCertificate.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GCPDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteCertificate((Continuation<? super CertificateStatusTypeDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this.gcpCertificateManager.removeCertificate("ingress-certificate-agency-native-lb");
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)deleteCertificate.2.INSTANCE, (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl21:
                // 2 sources

                return CertificateStatusTypeDTO.NOT_CREATED;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object deleteTenantCertificate(@NotNull String var1_1, @NotNull Continuation<? super CertificateStatusTypeDTO> $completion) {
        if (!($completion instanceof deleteTenantCertificate.1)) ** GOTO lbl-1000
        var17_3 = $completion;
        if ((var17_3.label & -2147483648) != 0) {
            var17_3.label -= -2147483648;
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
                final /* synthetic */ GCPDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteTenantCertificate(null, (Continuation<? super CertificateStatusTypeDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var21_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var21_5) {
                    return var21_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((tenant = (Tenant)v0) == null) {
                    GCPDomainHandler.logger.warn((Function0)new Function0<Object>(tenantId){
                        final /* synthetic */ String $tenantId;
                        {
                            this.$tenantId = $tenantId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "No tenant with ID " + this.$tenantId + " present";
                        }
                    });
                    return CertificateStatusTypeDTO.NOT_CREATED;
                }
                if (tenant.getIngressDomains() == null || tenant.getIngressDomains().isEmpty()) {
                    return CertificateStatusTypeDTO.NOT_CREATED;
                }
                var14_7 = this.clusterMetadata.getInstanceId();
                var13_8 = tenant;
                var10_9 = this.openBridgeClientDomainService;
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = var10_9;
                $continuation.L$3 = var13_8;
                $continuation.L$4 = var14_7;
                $continuation.label = 2;
                v1 = this.domainHelper.getOptimalHostDomain((Continuation)$continuation);
                if (v1 == var21_5) {
                    return var21_5;
                }
                ** GOTO lbl50
            }
            case 2: {
                var14_7 = (String)$continuation.L$4;
                var13_8 = (Tenant)$continuation.L$3;
                var10_9 = (OpenBridgeClientDomainService)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl50:
                // 2 sources

                var15_10 = v1;
                var18_11 = (String)var15_10;
                var19_12 = var14_7;
                var20_13 = var13_8;
                var11_14 = new UpdateOBModel(var20_13, var19_12, var18_11);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = var10_9;
                $continuation.L$3 = var11_14;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v2 = this.domainHelper.getFallbackHostDomain((Continuation)$continuation);
                if (v2 == var21_5) {
                    return var21_5;
                }
                ** GOTO lbl72
            }
            case 3: {
                var11_14 = (UpdateOBModel)$continuation.L$3;
                var10_9 = (OpenBridgeClientDomainService)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl72:
                // 2 sources

                var12_15 = v2;
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v3 = var10_9.updateOB(var11_14.setFallbackDomain((String)var12_15), (Continuation)$continuation);
                if (v3 == var21_5) {
                    return var21_5;
                }
                ** GOTO lbl87
            }
            case 4: {
                tenant = (Tenant)$continuation.L$1;
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl87:
                // 2 sources

                if (!(updated = ((Boolean)v3).booleanValue())) {
                    return CertificateStatusTypeDTO.FAILED;
                }
                v4 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getIngressDomains(...)");
                tenantIngressDomain = (TenantIngressDomain)CollectionsKt.first((List)v4);
                certificateName = tenantIngressDomain.getCertificateIdentifier();
                domainName = tenantIngressDomain.getIngressDomain();
                Intrinsics.checkNotNull((Object)certificateName);
                this.gcpCertificateManager.removeCertificate(certificateName);
                tenantIngressDomain.setCertificateIdentifier(null);
                tenantIngressDomain.setDomainManageStatus(null);
                tenantIngressDomain.setIngressDomain("");
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = certificateName;
                $continuation.L$3 = domainName;
                $continuation.label = 5;
                v5 = this.tenantDbDao.saveOrUpdate((Object)tenant, (Continuation)$continuation);
                if (v5 == var21_5) {
                    return var21_5;
                }
                ** GOTO lbl115
            }
            case 5: {
                domainName = (String)$continuation.L$3;
                certificateName = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl115:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = certificateName;
                $continuation.L$3 = domainName;
                $continuation.label = 6;
                v6 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v6 == var21_5) {
                    return var21_5;
                }
                ** GOTO lbl131
            }
            case 6: {
                domainName = (String)$continuation.L$3;
                certificateName = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl131:
                // 2 sources

                targetDomain = ((DomainConfig)v6).getPrimaryDomainName();
                this.getDnsRecordExistsCache().synchronous().invalidate((Object)(domainName + ":" + targetDomain));
                var9_21 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)var9_21, (String)"getId(...)");
                Intrinsics.checkNotNull((Object)domainName);
                $continuation.L$0 = certificateName;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 7;
                v7 = this.publishInfraTelemetry("DOMAIN_NOT_SELECTED", var9_21, domainName, (Continuation<? super Unit>)$continuation);
                if (v7 == var21_5) {
                    return var21_5;
                }
                ** GOTO lbl149
            }
            case 7: {
                certificateName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl149:
                // 2 sources

                GCPDomainHandler.logger.info((Function0)new Function0<Object>(certificateName){
                    final /* synthetic */ String $certificateName;
                    {
                        this.$certificateName = $certificateName;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Certificate (" + this.$certificateName + ") delete successfully";
                    }
                });
                return CertificateStatusTypeDTO.DELETED;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object isAuthorizedToIssueCertificate(@NotNull String domain, @NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)true);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object requestTenantCert(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        if (!($completion instanceof requestTenantCert.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ GCPDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.requestTenantCert(null, null, (Continuation<? super CertificateCreationResultDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                certificateName = GCPCertificateManager.Companion.generateTenantCertificateName(domainName);
                this.gcpCertificateManager.createCertificate(domainName, certificateName);
                $continuation.L$0 = domainName;
                $continuation.label = 1;
                v0 = this.updateIngressDomainForTenant((String)tenantId, domainName, certificateName, (Continuation<? super CertificateCreationResultDTO>)$continuation);
                ** if (v0 != var7_6) goto lbl21
lbl20:
                // 1 sources

                return var7_6;
lbl21:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                domainName = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl28:
                    // 2 sources

                    return v0;
                }
                catch (Exception e) {
                    GCPDomainHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(domainName){
                        final /* synthetic */ String $domainName;
                        {
                            this.$domainName = $domainName;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to create a tenant certificate for domain " + this.$domainName;
                        }
                    });
                    return new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, null, 2, null);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getTenantDNSRecords(@NotNull String var1_1, @NotNull Continuation<? super DomainRecordsDTO> $completion) {
        if (!($completion instanceof getTenantDNSRecords.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ GCPDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantDNSRecords(null, (Continuation<? super DomainRecordsDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((tenant = (Tenant)v0) == null) {
                    GCPDomainHandler.logger.warn((Function0)new Function0<Object>(tenantId){
                        final /* synthetic */ String $tenantId;
                        {
                            this.$tenantId = $tenantId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "No tenant with ID " + this.$tenantId + " present";
                        }
                    });
                    return new DomainRecordsDTO(null, 1, null);
                }
                var4_7 = tenant.getIngressDomains();
                if (var4_7 == null || var4_7.isEmpty() != false) {
                    return new DomainRecordsDTO(null, 1, null);
                }
                var5_8 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)var5_8, (String)"getIngressDomains(...)");
                tenantIngressDomain = (TenantIngressDomain)CollectionsKt.first((List)var5_8);
                domainName = tenantIngressDomain.getIngressDomain();
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v1 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl46
            }
            case 2: {
                domainName = (String)$continuation.L$1;
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl46:
                // 2 sources

                primaryDomain = ((DomainConfig)v1).getPrimaryDomainName();
                var8_10 = this.getDnsRecordExistsCache().get((Object)("CNAME:" + domainName + ":" + primaryDomain));
                Intrinsics.checkNotNullExpressionValue((Object)var8_10, (String)"get(...)");
                $continuation.L$0 = domainName;
                $continuation.L$1 = primaryDomain;
                $continuation.label = 3;
                v2 = FutureKt.await((CompletionStage)((CompletionStage)var8_10), (Continuation)$continuation);
                if (v2 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl61
            }
            case 3: {
                primaryDomain = (String)$continuation.L$1;
                domainName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl61:
                // 2 sources

                cNameRecordStatus = (DNSValidationStatusTypeDTO)v2;
                var8_10 = new DomainRecordDTO[1];
                Intrinsics.checkNotNull((Object)domainName);
                Intrinsics.checkNotNull((Object)cNameRecordStatus);
                var8_10[0] = new DomainRecordDTO("CNAME", domainName, primaryDomain, "LB", true, cNameRecordStatus);
                return new DomainRecordsDTO(var8_10);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object getTenantDomainManageStatus(@NotNull String var1_1, @NotNull Continuation<? super DomainManageStatusTypeDTO> $completion) {
        if (!($completion instanceof getTenantDomainManageStatus.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GCPDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantDomainManageStatus(null, (Continuation<? super DomainManageStatusTypeDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                v1 = tenantIngressDomain = (v2 /* !! */  = (tenant = (Tenant)v0)) != null && (v2 /* !! */  = v2 /* !! */ .getIngressDomains()) != null ? (TenantIngressDomain)CollectionsKt.firstOrNull((List)v2 /* !! */ ) : null;
                domainManageStatus = v1 != null ? v1.getDomainManageStatus() : null;
                v3 = tenantIngressDomain;
                tenantDomain = v3 != null ? v3.getIngressDomain() : null;
                var7_10 = tenantDomain;
                if (var7_10 == null || var7_10.length() == 0 || (var7_10 = (CharSequence)domainManageStatus) == null || var7_10.length() == 0) {
                    return DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED;
                }
                v4 = DomainManageStatusTypeDTO.Companion.from(domainManageStatus);
                if (v4 == null) {
                    v4 = DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED;
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object getCertificateCounts(@NotNull Continuation<? super CertificateCountsDTO> $completion) {
        if (!($completion instanceof getCertificateCounts.1)) ** GOTO lbl-1000
        var16_2 = $completion;
        if ((var16_2.label & -2147483648) != 0) {
            var16_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                final /* synthetic */ GCPDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCertificateCounts((Continuation<? super CertificateCountsDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                maxAllowedCertificatesCount = 13;
                $continuation.L$0 = this;
                $continuation.I$0 = maxAllowedCertificatesCount;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl25
            }
            case 1: {
                maxAllowedCertificatesCount = $continuation.I$0;
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                certificatesConsumedByPrimaryDomain = ((CharSequence)((DomainConfig)v0).getPrimaryDomainName()).length() > 0 ? 1 : 0;
                $continuation.L$0 = null;
                $continuation.I$0 = maxAllowedCertificatesCount;
                $continuation.I$1 = certificatesConsumedByPrimaryDomain;
                $continuation.label = 2;
                v1 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v1 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl39
            }
            case 2: {
                certificatesConsumedByPrimaryDomain = $continuation.I$1;
                maxAllowedCertificatesCount = $continuation.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                $this$filter$iv = (Iterable)v1;
                $i$f$filter = false;
                var7_10 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (Tenant)element$iv$iv;
                    $i$a$-filter-GCPDomainHandler$getCertificateCounts$tenantsWithDomainRegistered$1 = false;
                    var14_17 = it.getIngressDomains();
                    if (!((var14_17 == null || var14_17.isEmpty() != false) == false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = (List)destination$iv$iv;
                $i$f$filter = false;
                $this$filterTo$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (Tenant)element$iv$iv;
                    $i$a$-filter-GCPDomainHandler$getCertificateCounts$tenantsWithDomainRegistered$2 = false;
                    v2 = it.getIngressDomains();
                    Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"getIngressDomains(...)");
                    v3 /* !! */  = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v2);
                    if (v3 /* !! */  != null && (v3 /* !! */  = (var14_17 = v3 /* !! */ .getCertificateIdentifier())) != null) {
                        Intrinsics.checkNotNull((Object)v3 /* !! */ );
                        v4 = !StringsKt.isBlank((CharSequence)((CharSequence)var14_17));
                    } else {
                        v4 = false;
                    }
                    if (!v4) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                tenantsWithDomainRegistered = (List)destination$iv$iv;
                usedCertificatesCount = tenantsWithDomainRegistered.size() + (certificatesConsumedByPrimaryDomain != 0 ? 1 : 0);
                return new CertificateCountsDTO(usedCertificatesCount, maxAllowedCertificatesCount, CertificateCountsFetchStatus.SUCCESS);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object isTenantDataRoutingEnabled(@NotNull Continuation<? super TenantDataRoutingEnabledStatusDTO> $completion) {
        if (!($completion instanceof isTenantDataRoutingEnabled.1)) ** GOTO lbl-1000
        var7_2 = $completion;
        if ((var7_2.label & -2147483648) != 0) {
            var7_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ GCPDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isTenantDataRoutingEnabled((Continuation<? super TenantDataRoutingEnabledStatusDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                domainManageStatus = ((DomainConfig)v0).getDomainManageStatus();
                $continuation.L$0 = this;
                $continuation.L$1 = domainManageStatus;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v1 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                domainManageStatus = (String)$continuation.L$1;
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                if (cloudflareSetupComplete = ((CloudflareConfig)v1).isSetupComplete()) {
                    return TenantDataRoutingEnabledStatusDTO.ENABLED;
                }
                if (DomainManageStatusTypeDTO.Companion.from(domainManageStatus) != DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB) {
                    return TenantDataRoutingEnabledStatusDTO.AGENCY_DOMAIN_NOT_SETUP;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v2 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl50
            }
            case 3: {
                this = (GCPDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl50:
                // 2 sources

                if (DomainSetupTypeDTO.CLOUDFLARE == DomainSetupTypeDTO.Companion.from(domainSetupType = ((DomainConfig)v2).getDomainSetUpOption())) {
                    return TenantDataRoutingEnabledStatusDTO.ENABLED;
                }
                $continuation.L$0 = null;
                $continuation.label = 4;
                v3 = this.getCertificateCounts((Continuation<? super CertificateCountsDTO>)$continuation);
                if (v3 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl61
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl61:
                // 2 sources

                if ((certificateCountsDTO = (CertificateCountsDTO)v3).getUsedCertificatesCount() >= certificateCountsDTO.getMaxAllowedCertificatesCount()) {
                    return TenantDataRoutingEnabledStatusDTO.CERTIFICATES_LIMIT_REACHED;
                }
                return TenantDataRoutingEnabledStatusDTO.ENABLED;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object isCloudflareSnippetAvailable(@NotNull String token, @NotNull String zoneId, @NotNull String domain, @NotNull Continuation<? super CloudflareSnippetCreationResultDTO> $completion) {
        return new CloudflareSnippetCreationResultDTO(false, null, 3, null);
    }

    @Override
    @Nullable
    public Object isTenantDomainActive(@NotNull Tenant tenant, @NotNull Continuation<? super Boolean> $completion) {
        List tenantIngressDomain = tenant.getIngressDomains();
        Collection collection = tenantIngressDomain;
        if (collection == null || collection.isEmpty()) {
            return Boxing.boxBoolean((boolean)false);
        }
        Intrinsics.checkNotNull((Object)tenantIngressDomain);
        return Boxing.boxBoolean((boolean)((TenantIngressDomain)CollectionsKt.first((List)tenantIngressDomain)).getDomainManageStatus().equals("CERTIFICATE_BOUND_TO_LB"));
    }

    @Override
    @Nullable
    public Object requestHubCert(@NotNull String hubDomainName, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        return new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, null, 2, null);
    }

    @Override
    @Nullable
    public Object requestWildcardCert(@NotNull String domainName, @NotNull String cdnDomainName, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        return new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, null, 2, null);
    }

    @Override
    @NotNull
    public DNSValidationStatusTypeDTO toDTO(@NotNull DNSValidator.CnameStatus $this$toDTO) {
        return DomainHandler.DefaultImpls.toDTO(this, $this$toDTO);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPDomainHandler$Companion;", "", "()V", "CERTIFICATE_NAME", "", "DEFAULT_MAX_ALLOWED_CERT_COUNT", "", "INGRESS_NAME", "RESERVED_CERTIFICATE_COUNT", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

