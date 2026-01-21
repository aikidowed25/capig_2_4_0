/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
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
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.gcp;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ExternalCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsHelper;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.gcp.CloudflareGcpCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareDnsParameters;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStatusTypes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStep;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStepStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.CertificateAndDomainStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.CertificateStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.DomainStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCertificateManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u0006\u0010\u001a\u001a\u00020\u0012J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/gcp/CloudflareGcpCertificateHandler;", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ExternalCertificateHandler;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "cloudflareDnsRecordsCreator", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator;", "cloudflareDnsRecordsHelper", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsHelper;", "gcpCertificateManager", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCertificateManager;", "(Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsHelper;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCertificateManager;)V", "configureCertificate", "", "domain", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActivateCertificateStep", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStepStatus;", "certificateId", "getCertificateId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCreateDNSRecordsStep", "getLoadBalancerIP", "performCertificateActivationCheck", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareGcpCertificateHandler
implements ExternalCertificateHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final IngressDomainService ingressDomainService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator;
    @NotNull
    private final CloudflareDnsRecordsHelper cloudflareDnsRecordsHelper;
    @NotNull
    private final GCPCertificateManager gcpCertificateManager;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final String INGRESS_NAME = "gce-ingress";
    @NotNull
    private static final String CERTIFICATE_NAME = "ingress-certificate";

    @Inject
    public CloudflareGcpCertificateHandler(@NotNull IngressDomainService ingressDomainService, @NotNull ClusterMetadata clusterMetadata, @NotNull ConfigDao configDao, @NotNull CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator, @NotNull CloudflareDnsRecordsHelper cloudflareDnsRecordsHelper, @NotNull GCPCertificateManager gcpCertificateManager) {
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)cloudflareDnsRecordsCreator, (String)"cloudflareDnsRecordsCreator");
        Intrinsics.checkNotNullParameter((Object)cloudflareDnsRecordsHelper, (String)"cloudflareDnsRecordsHelper");
        Intrinsics.checkNotNullParameter((Object)gcpCertificateManager, (String)"gcpCertificateManager");
        this.ingressDomainService = ingressDomainService;
        this.clusterMetadata = clusterMetadata;
        this.configDao = configDao;
        this.cloudflareDnsRecordsCreator = cloudflareDnsRecordsCreator;
        this.cloudflareDnsRecordsHelper = cloudflareDnsRecordsHelper;
        this.gcpCertificateManager = gcpCertificateManager;
    }

    @NotNull
    public final String getLoadBalancerIP() {
        return this.ingressDomainService.getIngressLoadBalancerIP(INGRESS_NAME);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getCertificateId(@NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getCertificateId.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareGcpCertificateHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCertificateId((Continuation<? super String>)((Continuation)this));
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
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CloudflareGcpCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                cloudflareConfig = (CloudflareConfig)v0;
                domain = cloudflareConfig.getDomain();
                domainForCertificate = "cf-" + domain;
                return this.gcpCertificateManager.getCertificateId(domainForCertificate);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object getCreateDNSRecordsStep(@Nullable String certificateId, @NotNull Continuation<? super SetupDomainStepStatus> $completion) {
        return this.cloudflareDnsRecordsCreator.getCreateDNSRecordsStep($completion);
    }

    @Override
    @Nullable
    public Object getActivateCertificateStep(@Nullable String certificateId, @NotNull Continuation<? super SetupDomainStepStatus> $completion) {
        SetupDomainStepStatus activateCertificateStep = new SetupDomainStepStatus(SetupDomainStep.ACTIVATE_CERTIFICATE, null, null, 6, null);
        if (certificateId == null) {
            return activateCertificateStep;
        }
        CertificateAndDomainStatus certificateAndDomainStatus = this.gcpCertificateManager.getCertificateAndDomainStatus(certificateId);
        if (certificateAndDomainStatus.getCertificateStatus() == CertificateStatus.ACTIVE && certificateAndDomainStatus.getDomainStatus() == DomainStatus.ACTIVE) {
            activateCertificateStep.setStatus(SetupDomainStatusTypes.SUCCESS);
        } else if (certificateAndDomainStatus.getCertificateStatus() == CertificateStatus.PROVISIONING_FAILED_PERMANENTLY) {
            activateCertificateStep.setStatus(SetupDomainStatusTypes.FAILED);
        } else {
            activateCertificateStep.setStatus(SetupDomainStatusTypes.IN_PROGRESS);
        }
        return activateCertificateStep;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object configureCertificate(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof configureCertificate.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareGcpCertificateHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.configureCertificate(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                domainForCertificate = "cf-" + domain;
                this.gcpCertificateManager.createCertificate((String)domainForCertificate, "ingress-certificate");
                this.gcpCertificateManager.associateCertificateWithIngress(CollectionsKt.listOf((Object)"ingress-certificate"));
                ip = this.getLoadBalancerIP();
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.L$2 = domainForCertificate;
                $continuation.L$3 = ip;
                $continuation.label = 1;
                v0 = this.cloudflareDnsRecordsHelper.getParameters((Continuation<? super CloudflareDnsParameters>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl32
            }
            case 1: {
                ip = (String)$continuation.L$3;
                domainForCertificate = (String)$continuation.L$2;
                domain = (String)$continuation.L$1;
                this = (CloudflareGcpCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                cloudflareDnsParameters = (CloudflareDnsParameters)v0;
                this.cloudflareDnsRecordsCreator.createRecord(cloudflareDnsParameters.getToken(), cloudflareDnsParameters.getZoneId(), (String)domainForCertificate, ip, "A", false);
                this.cloudflareDnsRecordsCreator.createRecord(cloudflareDnsParameters.getToken(), cloudflareDnsParameters.getZoneId(), domain, (String)domainForCertificate, "CNAME", true);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object performCertificateActivationCheck(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof performCertificateActivationCheck.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareGcpCertificateHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.performCertificateActivationCheck(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getCertificateId((Continuation<? super String>)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CloudflareGcpCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((certificateName = (String)v0) == null) ** GOTO lbl34
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.getActivateCertificateStep(certificateName, (Continuation<? super SetupDomainStepStatus>)$continuation);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                if ((activateCertificateStep = (SetupDomainStepStatus)v1).getStatus() == SetupDomainStatusTypes.SUCCESS) {
                    return Boxing.boxBoolean((boolean)true);
                }
lbl34:
                // 3 sources

                return Boxing.boxBoolean((boolean)false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/gcp/CloudflareGcpCertificateHandler$Companion;", "", "()V", "CERTIFICATE_NAME", "", "INGRESS_NAME", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

