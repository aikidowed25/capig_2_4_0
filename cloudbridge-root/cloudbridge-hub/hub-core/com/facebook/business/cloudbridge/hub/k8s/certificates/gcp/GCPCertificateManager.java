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
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper$OptimalAndFallbackDomain
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.openbridge.UpdateOBModel
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.google.api.gax.core.CredentialsProvider
 *  com.google.api.gax.core.FixedCredentialsProvider
 *  com.google.api.gax.rpc.ClientSettings$Builder
 *  com.google.auth.Credentials
 *  com.google.auth.oauth2.GoogleCredentials
 *  com.google.cloud.ServiceOptions
 *  com.google.cloud.compute.v1.SslCertificate
 *  com.google.cloud.compute.v1.SslCertificatesClient
 *  com.google.cloud.compute.v1.SslCertificatesSettings
 *  com.google.cloud.compute.v1.SslCertificatesSettings$Builder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jdk7.AutoCloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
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
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.CertificateAndDomainStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.CertificateStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.DomainStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCloudRunManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.openbridge.UpdateOBModel;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.google.api.gax.core.CredentialsProvider;
import com.google.api.gax.core.FixedCredentialsProvider;
import com.google.api.gax.rpc.ClientSettings;
import com.google.auth.Credentials;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.ServiceOptions;
import com.google.cloud.compute.v1.SslCertificate;
import com.google.cloud.compute.v1.SslCertificatesClient;
import com.google.cloud.compute.v1.SslCertificatesSettings;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 ;2\u00020\u0001:\u0001;BW\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aJ\u0016\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001bJ\u0010\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u001bJ\u0016\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001bH\u0082@\u00a2\u0006\u0002\u0010$J\u0010\u0010%\u001a\u0004\u0018\u00010\u001b2\u0006\u0010&\u001a\u00020\u001bJ\u0012\u0010'\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002J\u0010\u0010(\u001a\u00020)2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001bJ\u0016\u0010*\u001a\u00020+2\u0006\u0010#\u001a\u00020\u001bH\u0082@\u00a2\u0006\u0002\u0010$J\u000e\u0010,\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010-J$\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u001b2\f\u00100\u001a\b\u0012\u0004\u0012\u0002010\u001aH\u0082@\u00a2\u0006\u0002\u00102J&\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001bH\u0082@\u00a2\u0006\u0002\u00106J\u000e\u00107\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010-J\u000e\u00108\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001bJ\u001c\u00109\u001a\u00020\u00182\f\u00100\u001a\b\u0012\u0004\u0012\u0002010\u001aH\u0082@\u00a2\u0006\u0002\u0010:R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006<"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCertificateManager;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateManager;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "dnsValidator", "Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;", "gcpCloudrunManager", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCloudRunManager;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "openBridgeClientDomainService", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "infraTelemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCloudRunManager;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "associateCertificateWithIngress", "", "certificateNames", "", "", "createCertificate", "domainName", "certificateName", "getCertificateAndDomainStatus", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/CertificateAndDomainStatus;", "certificateId", "getCertificateDomain", "primaryDomain", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCertificateId", "domain", "getDomainAssociatedWithCertificate", "getSslCertificateFromName", "Lcom/google/cloud/compute/v1/SslCertificate;", "isCertificateActive", "", "process", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processTenantsCertificateSetup", "agencyDomain", "tenants", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishInfraTelemetry", "status", "tenantId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordCertificateDetail", "removeCertificate", "updateOBRecordsWhenAgencySetupIsComplete", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGcpCertificateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GcpCertificateManager.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCertificateManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,398:1\n774#2:399\n865#2,2:400\n774#2:402\n865#2,2:403\n1863#2,2:405\n1863#2,2:407\n1863#2,2:409\n*S KotlinDebug\n*F\n+ 1 GcpCertificateManager.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCertificateManager\n*L\n184#1:399\n184#1:400,2\n185#1:402\n185#1:403,2\n189#1:405,2\n291#1:407,2\n381#1:409,2\n*E\n"})
public final class GCPCertificateManager
implements CertificateManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final IngressDomainService ingressDomainService;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final DNSValidator dnsValidator;
    @NotNull
    private final GCPCloudRunManager gcpCloudrunManager;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final OpenBridgeClientDomainService openBridgeClientDomainService;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final InfraTelemetryPublisher infraTelemetryPublisher;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final String INGRESS_NAME = "gce-ingress";
    @NotNull
    public static final String AGENCY_CERTIFICATE_NAME = "ingress-certificate-agency-native-lb";

    @Inject
    public GCPCertificateManager(@NotNull IngressDomainService ingressDomainService, @NotNull ConfigDao configDao, @NotNull DNSValidator dnsValidator, @NotNull GCPCloudRunManager gcpCloudrunManager, @NotNull ClusterMetadata clusterMetadata, @NotNull DomainHelper domainHelper, @NotNull OpenBridgeClientDomainService openBridgeClientDomainService, @NotNull TenantDbDao tenantDbDao, @NotNull InfraTelemetryPublisher infraTelemetryPublisher, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)dnsValidator, (String)"dnsValidator");
        Intrinsics.checkNotNullParameter((Object)gcpCloudrunManager, (String)"gcpCloudrunManager");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)openBridgeClientDomainService, (String)"openBridgeClientDomainService");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)infraTelemetryPublisher, (String)"infraTelemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        this.ingressDomainService = ingressDomainService;
        this.configDao = configDao;
        this.dnsValidator = dnsValidator;
        this.gcpCloudrunManager = gcpCloudrunManager;
        this.clusterMetadata = clusterMetadata;
        this.domainHelper = domainHelper;
        this.openBridgeClientDomainService = openBridgeClientDomainService;
        this.tenantDbDao = tenantDbDao;
        this.infraTelemetryPublisher = infraTelemetryPublisher;
        this.flags = flags;
    }

    public final void createCertificate(@NotNull String domainName, @NotNull String certificateName) {
        Intrinsics.checkNotNullParameter((Object)domainName, (String)"domainName");
        Intrinsics.checkNotNullParameter((Object)certificateName, (String)"certificateName");
        GCPCertificateManager gCPCertificateManager = this;
        try {
            GCPCertificateManager $this$createCertificate_u24lambda_u240 = gCPCertificateManager;
            boolean bl = false;
            ServiceOptions.getDefaultProjectId();
            $this$createCertificate_u24lambda_u240.ingressDomainService.createCertificate(certificateName, domainName);
            Object object = Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Object object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
    }

    public final void associateCertificateWithIngress(@NotNull List<String> certificateNames) {
        Intrinsics.checkNotNullParameter(certificateNames, (String)"certificateNames");
        GCPCertificateManager gCPCertificateManager = this;
        try {
            GCPCertificateManager $this$associateCertificateWithIngress_u24lambda_u241 = gCPCertificateManager;
            boolean bl = false;
            $this$associateCertificateWithIngress_u24lambda_u241.ingressDomainService.associateCertificateWithIngress(INGRESS_NAME, certificateNames);
            Object object = Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Object object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
    }

    public final void removeCertificate(@NotNull String certificateName) {
        Intrinsics.checkNotNullParameter((Object)certificateName, (String)"certificateName");
        GCPCertificateManager gCPCertificateManager = this;
        try {
            GCPCertificateManager $this$removeCertificate_u24lambda_u242 = gCPCertificateManager;
            boolean bl = false;
            $this$removeCertificate_u24lambda_u242.ingressDomainService.removeCertificate(certificateName, INGRESS_NAME);
            Object object = Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Object object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object process(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof process.1)) ** GOTO lbl-1000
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
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ GCPCertificateManager this$0;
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
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                domainConfig = (DomainConfig)v0;
                primaryDomain = domainConfig.getPrimaryDomainName();
                domainSetupOption = domainConfig.getDomainSetUpOption();
                if (!(StringsKt.isBlank((CharSequence)primaryDomain) == false) || !Intrinsics.areEqual((Object)domainSetupOption, (Object)"EMPTY")) ** GOTO lbl69
                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.L$2 = domainSetupOption;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v1 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl40
            }
            case 2: {
                domainSetupOption = (String)$continuation.L$2;
                primaryDomain = (String)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl40:
                // 2 sources

                if (!(cloudflareSetupComplete = (cloudflareConfig = (CloudflareConfig)v1).isSetupComplete())) ** GOTO lbl69
                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.L$2 = domainSetupOption;
                $continuation.label = 3;
                v2 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)process.2.INSTANCE, (Continuation)$continuation);
                if (v2 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl55
            }
            case 3: {
                domainSetupOption = (String)$continuation.L$2;
                primaryDomain = (String)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl55:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.L$2 = domainSetupOption;
                $continuation.label = 4;
                v3 = this.infraTelemetryPublisher.log(new InfraEvent(String.valueOf(Clock.systemUTC().millis()), "GKEDomainSetupOptionBackfillForUpgradedInstance", "CLOUDFLARE", "backfill " + primaryDomain + " with domain setup option to CLOUDFLARE"), (Continuation)$continuation);
                if (v3 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl69
            }
            case 4: {
                domainSetupOption = (String)$continuation.L$2;
                primaryDomain = (String)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl69:
                // 4 sources

                GCPCertificateManager.logger.info((Function0)new Function0<Object>(primaryDomain){
                    final /* synthetic */ String $primaryDomain;
                    {
                        this.$primaryDomain = $primaryDomain;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Primary domain is " + this.$primaryDomain;
                    }
                });
                if (!(StringsKt.isBlank((CharSequence)primaryDomain) == false)) ** GOTO lbl207
                lbIPv4 = this.ingressDomainService.getIngressLoadBalancerIP("gce-ingress");
                lbIPv6 = this.ingressDomainService.getIngressLoadBalancerIPv6();
                GCPCertificateManager.logger.info((Function0)new Function0<Object>(lbIPv4, lbIPv6){
                    final /* synthetic */ String $lbIPv4;
                    final /* synthetic */ String $lbIPv6;
                    {
                        this.$lbIPv4 = $lbIPv4;
                        this.$lbIPv6 = $lbIPv6;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Load balancer IPv4 is " + this.$lbIPv4 + " , load balancer IPv6 is " + this.$lbIPv6;
                    }
                });
                if (!Intrinsics.areEqual((Object)domainSetupOption, (Object)"GCP_LB")) ** GOTO lbl108
                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.L$2 = lbIPv6;
                $continuation.label = 5;
                v4 = this.dnsValidator.aValidation(primaryDomain, lbIPv4, (Continuation)$continuation);
                if (v4 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl89
            }
            case 5: {
                lbIPv6 = (String)$continuation.L$2;
                primaryDomain = (String)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl89:
                // 2 sources

                lbValidationResultIPv4 = (DNSValidator.CnameStatus)v4;
                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.L$2 = lbValidationResultIPv4;
                $continuation.label = 6;
                v5 = this.dnsValidator.aaaaValidation(primaryDomain, lbIPv6, (Continuation)$continuation);
                if (v5 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl104
            }
            case 6: {
                lbValidationResultIPv4 = (DNSValidator.CnameStatus)$continuation.L$2;
                primaryDomain = (String)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl104:
                // 2 sources

                lbValidationResultIPv6 = (DNSValidator.CnameStatus)v5;
                GCPCertificateManager.logger.info((Function0)new Function0<Object>(lbValidationResultIPv4, lbValidationResultIPv6){
                    final /* synthetic */ DNSValidator.CnameStatus $lbValidationResultIPv4;
                    final /* synthetic */ DNSValidator.CnameStatus $lbValidationResultIPv6;
                    {
                        this.$lbValidationResultIPv4 = $lbValidationResultIPv4;
                        this.$lbValidationResultIPv6 = $lbValidationResultIPv6;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Load balancer IPv4 DNS validation is " + this.$lbValidationResultIPv4 + " , load balancer IPv6 DNS validation is " + this.$lbValidationResultIPv6;
                    }
                });
                if (lbValidationResultIPv4 == DNSValidator.CnameStatus.VALIDATED && lbValidationResultIPv6 == DNSValidator.CnameStatus.VALIDATED) {
                    this.associateCertificateWithIngress(CollectionsKt.listOf((Object)"ingress-certificate-agency-native-lb"));
                }
lbl108:
                // 4 sources

                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.L$2 = null;
                $continuation.label = 7;
                v6 = this.isCertificateActive(primaryDomain, (Continuation<? super Boolean>)$continuation);
                if (v6 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl121
            }
            case 7: {
                primaryDomain = (String)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl121:
                // 2 sources

                if (!((Boolean)v6).booleanValue()) ** GOTO lbl207
                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.label = 8;
                v7 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)process.6.INSTANCE, (Continuation)$continuation);
                if (v7 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl134
            }
            case 8: {
                primaryDomain = (String)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl134:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.label = 9;
                v8 = this.flags.get("enable_certificate_cron_job", (Continuation)$continuation);
                if (v8 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl146
            }
            case 9: {
                primaryDomain = (String)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl146:
                // 2 sources

                v9 = ((CloudbridgeFlagSet)v8).getBool("enableAgencyDomainCheck");
                agencyCertificateCronJobFlag = (int)(v9 != null ? v9 : true);
                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.I$0 = agencyCertificateCronJobFlag;
                $continuation.label = 10;
                v10 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v10 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl162
            }
            case 10: {
                agencyCertificateCronJobFlag = $continuation.I$0;
                primaryDomain = (String)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl162:
                // 2 sources

                tenants = (List)v10;
                if (agencyCertificateCronJobFlag != 0) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = primaryDomain;
                    $continuation.L$2 = tenants;
                    $continuation.label = 11;
                    v11 = this.updateOBRecordsWhenAgencySetupIsComplete(tenants, (Continuation<? super Unit>)$continuation);
                    if (v11 == var12_4) {
                        return var12_4;
                    }
                }
                ** GOTO lbl178
            }
            case 11: {
                tenants = (List)$continuation.L$2;
                primaryDomain = (String)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v11 = $result;
lbl178:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.L$2 = tenants;
                $continuation.label = 12;
                v12 = this.flags.get("enable_certificate_cron_job", (Continuation)$continuation);
                if (v12 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl192
            }
            case 12: {
                tenants = (List)$continuation.L$2;
                primaryDomain = (String)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v12 = $result;
lbl192:
                // 2 sources

                v13 = ((CloudbridgeFlagSet)v12).getBool("enableTenantDomainCheck");
                v14 = tenantCertificateCronJobFlag = v13 != null ? v13 : true;
                if (tenantCertificateCronJobFlag) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.label = 13;
                    v15 = this.processTenantsCertificateSetup(primaryDomain, tenants, (Continuation<? super Unit>)$continuation);
                    if (v15 == var12_4) {
                        return var12_4;
                    }
                }
                ** GOTO lbl207
            }
            case 13: {
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v15 = $result;
lbl207:
                // 4 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 14;
                v16 = this.gcpCloudrunManager.updateFallbackDomain((Continuation<? super Unit>)$continuation);
                if (v16 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl218
            }
            case 14: {
                ResultKt.throwOnFailure((Object)$result);
                v16 = $result;
lbl218:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object processTenantsCertificateSetup(String var1_1, List<? extends Tenant> var2_2, Continuation<? super Unit> $completion) {
        block25: {
            if (!($completion instanceof processTenantsCertificateSetup.1)) ** GOTO lbl-1000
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
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
                    Object L$8;
                    /* synthetic */ Object result;
                    final /* synthetic */ GCPCertificateManager this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return GCPCertificateManager.access$processTenantsCertificateSetup(this.this$0, null, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var20_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $this$filter$iv = (Iterable)tenants;
                    $i$f$filter = false;
                    var7_10 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        it = (Tenant)element$iv$iv;
                        $i$a$-filter-GCPCertificateManager$processTenantsCertificateSetup$tenantsWithDomainSetup$1 = false;
                        var14_21 = it.getIngressDomains();
                        if (!((var14_21 == null || var14_21.isEmpty() != false) == false)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filter$iv = (List)destination$iv$iv;
                    $i$f$filter = false;
                    $this$filterTo$iv$iv = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        it = (Tenant)element$iv$iv;
                        $i$a$-filter-GCPCertificateManager$processTenantsCertificateSetup$tenantsWithDomainSetup$2 = false;
                        v0 = it.getIngressDomains();
                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getIngressDomains(...)");
                        v1 /* !! */  = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v0);
                        if (v1 /* !! */  != null && (v1 /* !! */  = (var14_21 = v1 /* !! */ .getCertificateIdentifier())) != null) {
                            Intrinsics.checkNotNull((Object)v1 /* !! */ );
                            v2 = !StringsKt.isBlank((CharSequence)((CharSequence)var14_21));
                        } else {
                            v2 = false;
                        }
                        if (!v2) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    tenantsWithDomainSetup = (List)destination$iv$iv;
                    certificatesForTenantsToBeAttached = new ArrayList<E>();
                    $this$forEach$iv = tenantsWithDomainSetup;
                    $i$f$forEach = false;
                    var8_12 = $this$forEach$iv.iterator();
lbl50:
                    // 4 sources

                    while (var8_12.hasNext()) {
                        element$iv = var8_12.next();
                        tenant = (Tenant)element$iv;
                        $i$a$-forEach-GCPCertificateManager$processTenantsCertificateSetup$2 = false;
                        v3 = tenant.getIngressDomains();
                        Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getIngressDomains(...)");
                        tenantIngressDomain = (TenantIngressDomain)CollectionsKt.first((List)v3);
                        tenant1PDomain = tenantIngressDomain.getIngressDomain();
                        GCPCertificateManager.logger.info((Function0)new Function0<Object>(tenant, tenant1PDomain){
                            final /* synthetic */ Tenant $tenant;
                            final /* synthetic */ String $tenant1PDomain;
                            {
                                this.$tenant = $tenant;
                                this.$tenant1PDomain = $tenant1PDomain;
                                super(0);
                            }

                            public final Object invoke() {
                                return this.$tenant.getName() + ":" + this.$tenant.getId() + ":" + this.$tenant1PDomain + " Tenant Ingress Domain setup is in progress";
                            }
                        });
                        Intrinsics.checkNotNull((Object)tenant1PDomain);
                        $continuation.L$0 = this;
                        $continuation.L$1 = agencyDomain;
                        $continuation.L$2 = certificatesForTenantsToBeAttached;
                        $continuation.L$3 = var8_12;
                        $continuation.L$4 = tenant;
                        $continuation.L$5 = tenant1PDomain;
                        $continuation.L$6 = tenantIngressDomain;
                        $continuation.L$7 = null;
                        $continuation.L$8 = null;
                        $continuation.label = 1;
                        v4 = this.dnsValidator.cNameValidation(tenant1PDomain, agencyDomain, (Continuation)$continuation);
                        if (v4 == var20_6) {
                            return var20_6;
                        }
                        ** GOTO lbl87
                    }
                    break;
                }
                case 1: {
                    $i$f$forEach = false;
                    $i$a$-forEach-GCPCertificateManager$processTenantsCertificateSetup$2 = false;
                    tenantIngressDomain = (TenantIngressDomain)$continuation.L$6;
                    tenant1PDomain = (String)$continuation.L$5;
                    tenant = (Tenant)$continuation.L$4;
                    var8_12 = (Iterator)$continuation.L$3;
                    certificatesForTenantsToBeAttached = (List)$continuation.L$2;
                    agencyDomain = (String)$continuation.L$1;
                    this = (GCPCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl87:
                    // 2 sources

                    cnameValidation = (DNSValidator.CnameStatus)v4;
                    GCPCertificateManager.logger.info((Function0)new Function0<Object>(tenant, tenant1PDomain, cnameValidation){
                        final /* synthetic */ Tenant $tenant;
                        final /* synthetic */ String $tenant1PDomain;
                        final /* synthetic */ DNSValidator.CnameStatus $cnameValidation;
                        {
                            this.$tenant = $tenant;
                            this.$tenant1PDomain = $tenant1PDomain;
                            this.$cnameValidation = $cnameValidation;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$tenant.getName() + ":" + this.$tenant.getId() + ":" + this.$tenant1PDomain + " Cname validation is " + this.$cnameValidation;
                        }
                    });
                    previousStatus = tenantIngressDomain.getDomainManageStatus();
                    Intrinsics.checkNotNull((Object)previousStatus);
                    changedStatus = previousStatus;
                    if (cnameValidation != DNSValidator.CnameStatus.VALIDATED) break;
                    GCPCertificateManager.logger.info((Function0)new Function0<Object>(tenant, tenant1PDomain){
                        final /* synthetic */ Tenant $tenant;
                        final /* synthetic */ String $tenant1PDomain;
                        {
                            this.$tenant = $tenant;
                            this.$tenant1PDomain = $tenant1PDomain;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$tenant.getName() + ":" + this.$tenant.getId() + ":" + this.$tenant1PDomain + " CNAME validation is successful, associating certificate with ingress";
                        }
                    });
                    v5 = tenantIngressDomain.getCertificateIdentifier();
                    Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"getCertificateIdentifier(...)");
                    certificatesForTenantsToBeAttached.add(v5);
                    if (Intrinsics.areEqual((Object)previousStatus, (Object)"CERTIFICATE_BOUND_TO_LB")) break block25;
                    Intrinsics.checkNotNull((Object)tenant1PDomain);
                    $continuation.L$0 = this;
                    $continuation.L$1 = agencyDomain;
                    $continuation.L$2 = certificatesForTenantsToBeAttached;
                    $continuation.L$3 = var8_12;
                    $continuation.L$4 = tenant;
                    $continuation.L$5 = tenant1PDomain;
                    $continuation.L$6 = tenantIngressDomain;
                    $continuation.L$7 = previousStatus;
                    $continuation.label = 2;
                    v6 = this.isCertificateActive(tenant1PDomain, (Continuation<? super Boolean>)$continuation);
                    if (v6 == var20_6) {
                        return var20_6;
                    }
                    ** GOTO lbl126
                }
                case 2: {
                    $i$f$forEach = false;
                    $i$a$-forEach-GCPCertificateManager$processTenantsCertificateSetup$2 = false;
                    previousStatus = (String)$continuation.L$7;
                    tenantIngressDomain = (TenantIngressDomain)$continuation.L$6;
                    tenant1PDomain = (String)$continuation.L$5;
                    tenant = (Tenant)$continuation.L$4;
                    var8_12 = (Iterator)$continuation.L$3;
                    certificatesForTenantsToBeAttached = (List)$continuation.L$2;
                    agencyDomain = (String)$continuation.L$1;
                    this = (GCPCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v6 = $result;
lbl126:
                    // 2 sources

                    if (!((Boolean)v6).booleanValue()) break;
                    tenantIngressDomain.setDomainManageStatus("CERTIFICATE_BOUND_TO_LB");
                    changedStatus = "CERTIFICATE_BOUND_TO_LB";
                    $continuation.L$0 = this;
                    $continuation.L$1 = agencyDomain;
                    $continuation.L$2 = certificatesForTenantsToBeAttached;
                    $continuation.L$3 = var8_12;
                    $continuation.L$4 = tenant;
                    $continuation.L$5 = tenant1PDomain;
                    $continuation.L$6 = tenantIngressDomain;
                    $continuation.L$7 = previousStatus;
                    $continuation.L$8 = changedStatus;
                    $continuation.label = 3;
                    v7 = this.tenantDbDao.saveOrUpdate((Object)tenant, (Continuation)$continuation);
                    if (v7 == var20_6) {
                        return var20_6;
                    }
                    ** GOTO lbl157
                }
                case 3: {
                    $i$f$forEach = false;
                    $i$a$-forEach-GCPCertificateManager$processTenantsCertificateSetup$2 = false;
                    changedStatus = (String)$continuation.L$8;
                    previousStatus = (String)$continuation.L$7;
                    tenantIngressDomain = (TenantIngressDomain)$continuation.L$6;
                    tenant1PDomain = (String)$continuation.L$5;
                    tenant = (Tenant)$continuation.L$4;
                    var8_12 = (Iterator)$continuation.L$3;
                    certificatesForTenantsToBeAttached = (List)$continuation.L$2;
                    agencyDomain = (String)$continuation.L$1;
                    this = (GCPCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v7 = $result;
lbl157:
                    // 2 sources

                    GCPCertificateManager.logger.info((Function0)new Function0<Object>(tenant, tenant1PDomain){
                        final /* synthetic */ Tenant $tenant;
                        final /* synthetic */ String $tenant1PDomain;
                        {
                            this.$tenant = $tenant;
                            this.$tenant1PDomain = $tenant1PDomain;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$tenant.getName() + ":" + this.$tenant.getId() + ":" + this.$tenant1PDomain + " Certificate is active, updating ob";
                        }
                    });
                    $continuation.L$0 = this;
                    $continuation.L$1 = agencyDomain;
                    $continuation.L$2 = certificatesForTenantsToBeAttached;
                    $continuation.L$3 = var8_12;
                    $continuation.L$4 = tenant;
                    $continuation.L$5 = tenant1PDomain;
                    $continuation.L$6 = tenantIngressDomain;
                    $continuation.L$7 = previousStatus;
                    $continuation.L$8 = changedStatus;
                    $continuation.label = 4;
                    v8 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                    if (v8 == var20_6) {
                        return var20_6;
                    }
                    ** GOTO lbl186
                }
                case 4: {
                    $i$f$forEach = false;
                    $i$a$-forEach-GCPCertificateManager$processTenantsCertificateSetup$2 = false;
                    changedStatus = (String)$continuation.L$8;
                    previousStatus = (String)$continuation.L$7;
                    tenantIngressDomain = (TenantIngressDomain)$continuation.L$6;
                    tenant1PDomain = (String)$continuation.L$5;
                    tenant = (Tenant)$continuation.L$4;
                    var8_12 = (Iterator)$continuation.L$3;
                    certificatesForTenantsToBeAttached = (List)$continuation.L$2;
                    agencyDomain = (String)$continuation.L$1;
                    this = (GCPCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v8 = $result;
lbl186:
                    // 2 sources

                    optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v8;
                    $continuation.L$0 = this;
                    $continuation.L$1 = agencyDomain;
                    $continuation.L$2 = certificatesForTenantsToBeAttached;
                    $continuation.L$3 = var8_12;
                    $continuation.L$4 = tenant;
                    $continuation.L$5 = tenant1PDomain;
                    $continuation.L$6 = tenantIngressDomain;
                    $continuation.L$7 = previousStatus;
                    $continuation.L$8 = changedStatus;
                    $continuation.label = 5;
                    v9 = this.openBridgeClientDomainService.updateOB(new UpdateOBModel(tenant, this.clusterMetadata.getInstanceId(), optimalAndFallbackDomain.getOptimalDomain()).setFallbackDomain(optimalAndFallbackDomain.getFallbackDomain()), (Continuation)$continuation);
                    if (v9 == var20_6) {
                        return var20_6;
                    }
                    ** GOTO lbl215
                }
                case 5: {
                    $i$f$forEach = false;
                    $i$a$-forEach-GCPCertificateManager$processTenantsCertificateSetup$2 = false;
                    changedStatus = (String)$continuation.L$8;
                    previousStatus = (String)$continuation.L$7;
                    tenantIngressDomain = (TenantIngressDomain)$continuation.L$6;
                    tenant1PDomain = (String)$continuation.L$5;
                    tenant = (Tenant)$continuation.L$4;
                    var8_12 = (Iterator)$continuation.L$3;
                    certificatesForTenantsToBeAttached = (List)$continuation.L$2;
                    agencyDomain = (String)$continuation.L$1;
                    this = (GCPCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v9 = $result;
lbl215:
                    // 2 sources

                    if (((Boolean)v9).booleanValue()) {
                        GCPCertificateManager.logger.info((Function0)new Function0<Object>(tenant, tenant1PDomain){
                            final /* synthetic */ Tenant $tenant;
                            final /* synthetic */ String $tenant1PDomain;
                            {
                                this.$tenant = $tenant;
                                this.$tenant1PDomain = $tenant1PDomain;
                                super(0);
                            }

                            public final Object invoke() {
                                return this.$tenant.getName() + ":" + this.$tenant.getId() + ":" + this.$tenant1PDomain + " Ob update is successful";
                            }
                        });
                    } else {
                        GCPCertificateManager.logger.info((Function0)new Function0<Object>(tenant, tenant1PDomain){
                            final /* synthetic */ Tenant $tenant;
                            final /* synthetic */ String $tenant1PDomain;
                            {
                                this.$tenant = $tenant;
                                this.$tenant1PDomain = $tenant1PDomain;
                                super(0);
                            }

                            public final Object invoke() {
                                return this.$tenant.getName() + ":" + this.$tenant.getId() + ":" + this.$tenant1PDomain + " Ob failed to update";
                            }
                        });
                    }
                    break block25;
                }
            }
            tenantIngressDomain.setDomainManageStatus("CERTIFICATE_ISSUED");
            changedStatus = "CERTIFICATE_ISSUED";
            $continuation.L$0 = this;
            $continuation.L$1 = agencyDomain;
            $continuation.L$2 = certificatesForTenantsToBeAttached;
            $continuation.L$3 = var8_12;
            $continuation.L$4 = tenant;
            $continuation.L$5 = tenantIngressDomain;
            $continuation.L$6 = previousStatus;
            $continuation.L$7 = changedStatus;
            $continuation.label = 6;
            v10 = this.tenantDbDao.saveOrUpdate((Object)tenant, (Continuation)$continuation);
            if (v10 == var20_6) {
                return var20_6;
            }
            break block25;
            {
                case 6: {
                    $i$f$forEach = false;
                    $i$a$-forEach-GCPCertificateManager$processTenantsCertificateSetup$2 = false;
                    changedStatus = (String)$continuation.L$7;
                    previousStatus = (String)$continuation.L$6;
                    tenantIngressDomain = (TenantIngressDomain)$continuation.L$5;
                    tenant = (Tenant)$continuation.L$4;
                    var8_12 = (Iterator)$continuation.L$3;
                    certificatesForTenantsToBeAttached = (List)$continuation.L$2;
                    agencyDomain = (String)$continuation.L$1;
                    this = (GCPCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v10 = $result;
                    break block25;
                }
            }
            tenantIngressDomain.setDomainManageStatus("DOMAIN_SELECTED");
            changedStatus = "DOMAIN_SELECTED";
        }
        if (Intrinsics.areEqual((Object)previousStatus, (Object)changedStatus)) ** GOTO lbl50
        var17_25 = tenant.getId();
        Intrinsics.checkNotNullExpressionValue((Object)var17_25, (String)"getId(...)");
        v11 = var17_25;
        var17_25 = tenantIngressDomain.getIngressDomain();
        Intrinsics.checkNotNullExpressionValue((Object)var17_25, (String)"getIngressDomain(...)");
        $continuation.L$0 = this;
        $continuation.L$1 = agencyDomain;
        $continuation.L$2 = certificatesForTenantsToBeAttached;
        $continuation.L$3 = var8_12;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.L$7 = null;
        $continuation.L$8 = null;
        $continuation.label = 7;
        v12 = this.publishInfraTelemetry(changedStatus, v11, var17_25, (Continuation<? super Unit>)$continuation);
        if (v12 != var20_6) ** GOTO lbl50
        return var20_6;
        {
            case 7: {
                $i$f$forEach = false;
                $i$a$-forEach-GCPCertificateManager$processTenantsCertificateSetup$2 = false;
                var8_12 = (Iterator<T>)$continuation.L$3;
                certificatesForTenantsToBeAttached = (List)$continuation.L$2;
                agencyDomain = (String)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v12 = $result;
                ** GOTO lbl50
            }
        }
        this.associateCertificateWithIngress(certificatesForTenantsToBeAttached);
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object isCertificateActive(String var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isCertificateActive.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ GCPCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return GCPCertificateManager.access$isCertificateActive(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getCertificateDomain((String)primaryDomain, (Continuation<? super String>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                return Boxing.boxBoolean((boolean)((certificateAndDomainStatus = this.getCertificateAndDomainStatus(certificateName = this.getCertificateId(certificateDomain = (String)v0))).getCertificateStatus() == CertificateStatus.ACTIVE && certificateAndDomainStatus.getDomainStatus() == DomainStatus.ACTIVE));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getCertificateDomain(String var1_1, Continuation<? super String> $completion) {
        if (!($completion instanceof getCertificateDomain.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ GCPCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return GCPCertificateManager.access$getCertificateDomain(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = primaryDomain;
                $continuation.label = 1;
                v0 = this.domainHelper.isCloudflareEnabled((Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                primaryDomain = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                return (isCloudflare = ((Boolean)v0).booleanValue()) != false ? "cf-" + primaryDomain : var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final String getCertificateId(@NotNull String domain) {
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        try {
            List associatedCerts = this.ingressDomainService.getAssociatedCertificates(INGRESS_NAME);
            String certificateName = null;
            Iterable $this$forEach$iv = associatedCerts;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                String it = (String)element$iv;
                boolean bl = false;
                logger.info((Function0)new Function0<Object>(it){
                    final /* synthetic */ String $it;
                    {
                        this.$it = $it;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Certificate name is " + this.$it;
                    }
                });
                String domainAssociatedWithCert = this.getDomainAssociatedWithCertificate(it);
                if (!Intrinsics.areEqual((Object)domain, (Object)domainAssociatedWithCert)) continue;
                certificateName = it;
            }
            return certificateName;
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)getCertificateId.2.INSTANCE);
            return null;
        }
    }

    @NotNull
    public final CertificateAndDomainStatus getCertificateAndDomainStatus(@Nullable String certificateId) {
        if (certificateId == null) {
            return new CertificateAndDomainStatus(CertificateStatus.NOT_AVAILABLE, DomainStatus.NOT_AVAILABLE);
        }
        SslCertificate certificate = this.getSslCertificateFromName(certificateId);
        String domain = this.getDomainAssociatedWithCertificate(certificateId);
        String certificateStatus = certificate.getManaged().getStatus();
        String string = certificate.getManaged().getDomainStatusOrDefault(domain, "PROVISIONING");
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getDomainStatusOrDefault(...)");
        String domainStatus = string;
        logger.info((Function0)new Function0<Object>(certificateId, certificateStatus, domainStatus){
            final /* synthetic */ String $certificateId;
            final /* synthetic */ String $certificateStatus;
            final /* synthetic */ String $domainStatus;
            {
                this.$certificateId = $certificateId;
                this.$certificateStatus = $certificateStatus;
                this.$domainStatus = $domainStatus;
                super(0);
            }

            public final Object invoke() {
                return "Certificate " + this.$certificateId + " statuses are certificateStatus: " + this.$certificateStatus + " domainStatus: " + this.$domainStatus;
            }
        });
        Intrinsics.checkNotNull((Object)certificateStatus);
        return new CertificateAndDomainStatus(CertificateStatus.Companion.from(certificateStatus), DomainStatus.Companion.from(domainStatus));
    }

    private final String getDomainAssociatedWithCertificate(String certificateName) {
        SslCertificate certificate = this.getSslCertificateFromName(certificateName);
        return certificate.getManaged() == null || certificate.getManaged().getDomainsList() == null || certificate.getManaged().getDomainsList().isEmpty() ? null : certificate.getManaged().getDomains(0);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public final SslCertificate getSslCertificateFromName(@Nullable String certificateName) {
        SslCertificate certificate = null;
        GoogleCredentials googleCredentials = GoogleCredentials.getApplicationDefault();
        Intrinsics.checkNotNullExpressionValue((Object)googleCredentials, (String)"getApplicationDefault(...)");
        GoogleCredentials credentials = googleCredentials;
        credentials.refreshIfExpired();
        ClientSettings.Builder builder = SslCertificatesSettings.newBuilder().setCredentialsProvider((CredentialsProvider)FixedCredentialsProvider.create((Credentials)((Credentials)credentials)));
        Intrinsics.checkNotNullExpressionValue((Object)builder, (String)"setCredentialsProvider(...)");
        SslCertificatesSettings.Builder settings = (SslCertificatesSettings.Builder)builder;
        SslCertificatesClient sslCertificatesClient = SslCertificatesClient.create((SslCertificatesSettings)settings.build());
        Intrinsics.checkNotNullExpressionValue((Object)sslCertificatesClient, (String)"create(...)");
        SslCertificatesClient sslCertificatesClient2 = sslCertificatesClient;
        AutoCloseable autoCloseable = (AutoCloseable)sslCertificatesClient2;
        Throwable throwable = null;
        try {
            SslCertificatesClient it = (SslCertificatesClient)autoCloseable;
            boolean bl = false;
            SslCertificate sslCertificate = it.get(this.clusterMetadata.getProjectID(), certificateName);
            Intrinsics.checkNotNullExpressionValue((Object)sslCertificate, (String)"get(...)");
            certificate = sslCertificate;
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
        }
        return certificate;
    }

    private final Object publishInfraTelemetry(String status2, String tenantId, String domain, Continuation<? super Unit> $completion) {
        Object object = this.infraTelemetryPublisher.log(new InfraEvent(String.valueOf(Clock.systemUTC().millis()), "tenantGCPNatoveDomainStatusChange", status2, "TenantId: " + tenantId + ", Domain: " + domain), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object recordCertificateDetail(@NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateOBRecordsWhenAgencySetupIsComplete(List<? extends Tenant> var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateOBRecordsWhenAgencySetupIsComplete.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ GCPCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return GCPCertificateManager.access$updateOBRecordsWhenAgencySetupIsComplete(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$forEach$iv = (Iterable)tenants;
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl15:
                // 4 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    tenant = (Tenant)element$iv;
                    $i$a$-forEach-GCPCertificateManager$updateOBRecordsWhenAgencySetupIsComplete$2 = false;
                    var9_12 = tenant.getIngressDomains();
                    if (!(var9_12 == null || var9_12.isEmpty() != false)) continue;
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.L$2 = tenant;
                    $continuation.label = 1;
                    v0 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                    if (v0 == var12_5) {
                        return var12_5;
                    }
                    ** GOTO lbl38
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-GCPCertificateManager$updateOBRecordsWhenAgencySetupIsComplete$2 = false;
                tenant = (Tenant)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl38:
                // 2 sources

                optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.openBridgeClientDomainService.updateOB(new UpdateOBModel(tenant, this.clusterMetadata.getInstanceId(), optimalAndFallbackDomain.getOptimalDomain()).setFallbackDomain(optimalAndFallbackDomain.getFallbackDomain()), (Continuation)$continuation);
                if (v1 != var12_5) ** GOTO lbl15
                return var12_5;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-GCPCertificateManager$updateOBRecordsWhenAgencySetupIsComplete$2 = false;
                var5_8 = (Iterator)$continuation.L$1;
                this = (GCPCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
                ** GOTO lbl15
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$processTenantsCertificateSetup(GCPCertificateManager $this, String agencyDomain, List tenants, Continuation $completion) {
        return $this.processTenantsCertificateSetup(agencyDomain, tenants, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$isCertificateActive(GCPCertificateManager $this, String primaryDomain, Continuation $completion) {
        return $this.isCertificateActive(primaryDomain, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$getCertificateDomain(GCPCertificateManager $this, String primaryDomain, Continuation $completion) {
        return $this.getCertificateDomain(primaryDomain, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$publishInfraTelemetry(GCPCertificateManager $this, String status2, String tenantId, String domain, Continuation $completion) {
        return $this.publishInfraTelemetry(status2, tenantId, domain, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$updateOBRecordsWhenAgencySetupIsComplete(GCPCertificateManager $this, List tenants, Continuation $completion) {
        return $this.updateOBRecordsWhenAgencySetupIsComplete(tenants, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCertificateManager$Companion;", "", "()V", "AGENCY_CERTIFICATE_NAME", "", "INGRESS_NAME", "logger", "Lmu/KLogger;", "generateTenantCertificateName", "domainName", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String generateTenantCertificateName(@NotNull String domainName) {
            Intrinsics.checkNotNullParameter((Object)domainName, (String)"domainName");
            String string = StringsKt.replace$default((String)domainName, (String)".", (String)"-", (boolean)false, (int)4, null).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
            String domainNameHyphenSeparated = string;
            return "ingress-cert-" + domainNameHyphenSeparated + "-native-lb";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

