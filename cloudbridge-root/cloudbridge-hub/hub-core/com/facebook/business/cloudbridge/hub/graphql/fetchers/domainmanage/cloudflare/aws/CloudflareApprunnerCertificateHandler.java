/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.ACMManager
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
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
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.acm.model.CertificateStatus
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ExternalCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareSnippetCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws.CloudflareApprunnerCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStatusTypes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStep;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStepStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateBootstrapTask;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AWSCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerDomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.CloudfrontHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.acm.model.CertificateStatus;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 '2\u00020\u0001:\u0001'BO\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u000e\u0010 \u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010#\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/aws/CloudflareApprunnerCertificateHandler;", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ExternalCertificateHandler;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "acmManager", "Lcom/facebook/business/cloudbridge/aws/ACMManager;", "appRunnerDomainHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerDomainHandler;", "cloudfrontHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontHandler;", "awsCertificateManager", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager;", "cloudflareDnsRecordsCreator", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator;", "certificateBootstrapTask", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateBootstrapTask;", "cloudflareSnippetCreator", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareSnippetCreator;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;Lcom/facebook/business/cloudbridge/aws/ACMManager;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerDomainHandler;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontHandler;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateBootstrapTask;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareSnippetCreator;)V", "configureCertificate", "", "domain", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCertificate", "hubDomain", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActivateCertificateStep", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStepStatus;", "certificateId", "getCertificateId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCreateDNSRecordsStep", "performCertificateActivationCheck", "", "validateConnectionToInstance", "primaryDomain", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCloudflareApprunnerCertificateHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudflareApprunnerCertificateHandler.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/aws/CloudflareApprunnerCertificateHandler\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,328:1\n13346#2,2:329\n*S KotlinDebug\n*F\n+ 1 CloudflareApprunnerCertificateHandler.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/aws/CloudflareApprunnerCertificateHandler\n*L\n215#1:329,2\n*E\n"})
public final class CloudflareApprunnerCertificateHandler
implements ExternalCertificateHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final ClusterDataService clusterDataService;
    @NotNull
    private final ACMManager acmManager;
    @NotNull
    private final AppRunnerDomainHandler appRunnerDomainHandler;
    @NotNull
    private final CloudfrontHandler cloudfrontHandler;
    @NotNull
    private final AWSCertificateManager awsCertificateManager;
    @NotNull
    private final CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator;
    @NotNull
    private final CertificateBootstrapTask certificateBootstrapTask;
    @NotNull
    private final CloudflareSnippetCreator cloudflareSnippetCreator;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static final int SLEEP_DURATION_IN_SECONDS = 1;
    private static final int POLLING_TIME_LIMIT_IN_SECONDS = 5;

    @Inject
    public CloudflareApprunnerCertificateHandler(@NotNull ConfigDao configDao, @NotNull ClusterDataService clusterDataService, @NotNull ACMManager acmManager, @NotNull AppRunnerDomainHandler appRunnerDomainHandler, @NotNull CloudfrontHandler cloudfrontHandler, @NotNull AWSCertificateManager awsCertificateManager, @NotNull CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator, @NotNull CertificateBootstrapTask certificateBootstrapTask, @NotNull CloudflareSnippetCreator cloudflareSnippetCreator) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        Intrinsics.checkNotNullParameter((Object)acmManager, (String)"acmManager");
        Intrinsics.checkNotNullParameter((Object)appRunnerDomainHandler, (String)"appRunnerDomainHandler");
        Intrinsics.checkNotNullParameter((Object)cloudfrontHandler, (String)"cloudfrontHandler");
        Intrinsics.checkNotNullParameter((Object)awsCertificateManager, (String)"awsCertificateManager");
        Intrinsics.checkNotNullParameter((Object)cloudflareDnsRecordsCreator, (String)"cloudflareDnsRecordsCreator");
        Intrinsics.checkNotNullParameter((Object)certificateBootstrapTask, (String)"certificateBootstrapTask");
        Intrinsics.checkNotNullParameter((Object)cloudflareSnippetCreator, (String)"cloudflareSnippetCreator");
        this.configDao = configDao;
        this.clusterDataService = clusterDataService;
        this.acmManager = acmManager;
        this.appRunnerDomainHandler = appRunnerDomainHandler;
        this.cloudfrontHandler = cloudfrontHandler;
        this.awsCertificateManager = awsCertificateManager;
        this.cloudflareDnsRecordsCreator = cloudflareDnsRecordsCreator;
        this.certificateBootstrapTask = certificateBootstrapTask;
        this.cloudflareSnippetCreator = cloudflareSnippetCreator;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getActivateCertificateStep(@Nullable String var1_1, @NotNull Continuation<? super SetupDomainStepStatus> $completion) {
        if (!($completion instanceof getActivateCertificateStep.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareApprunnerCertificateHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getActivateCertificateStep(null, (Continuation<? super SetupDomainStepStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                activateCertificateStep = new SetupDomainStepStatus(SetupDomainStep.ACTIVATE_CERTIFICATE, null, null, 6, null);
                $continuation.L$0 = this;
                $continuation.L$1 = certificateId;
                $continuation.L$2 = activateCertificateStep;
                $continuation.label = 1;
                v0 = this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", (Continuation)$continuation);
                if (v0 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                activateCertificateStep = (SetupDomainStepStatus)$continuation.L$2;
                certificateId = (String)$continuation.L$1;
                this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                capigServiceArn = (String)v0;
                var5_8 = certificateId;
                if (var5_8 == null || StringsKt.isBlank((CharSequence)var5_8) != false || (var5_8 = (CharSequence)capigServiceArn) == null || StringsKt.isBlank((CharSequence)var5_8) != false) {
                    activateCertificateStep.setStatus(SetupDomainStatusTypes.NOT_STARTED);
                    return activateCertificateStep;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = certificateId;
                $continuation.L$2 = activateCertificateStep;
                $continuation.L$3 = capigServiceArn;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v1 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl48
            }
            case 2: {
                capigServiceArn = (String)$continuation.L$3;
                activateCertificateStep = (SetupDomainStepStatus)$continuation.L$2;
                certificateId = (String)$continuation.L$1;
                this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl48:
                // 2 sources

                domain = ((CloudflareConfig)v1).getDomain();
                $continuation.L$0 = this;
                $continuation.L$1 = certificateId;
                $continuation.L$2 = activateCertificateStep;
                $continuation.L$3 = domain;
                $continuation.label = 3;
                v2 = AppRunnerDomainHandler.getCustomDomainAssociationStatus$default(this.appRunnerDomainHandler, domain, capigServiceArn, false, (Continuation)$continuation, 4, null);
                if (v2 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl65
            }
            case 3: {
                domain = (String)$continuation.L$3;
                activateCertificateStep = (SetupDomainStepStatus)$continuation.L$2;
                certificateId = (String)$continuation.L$1;
                this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl65:
                // 2 sources

                capigValidationDomainManageStatus = (String)v2;
                $continuation.L$0 = this;
                $continuation.L$1 = certificateId;
                $continuation.L$2 = activateCertificateStep;
                $continuation.L$3 = capigValidationDomainManageStatus;
                $continuation.label = 4;
                v3 = this.validateConnectionToInstance(domain, (Continuation<? super Boolean>)$continuation);
                if (v3 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl82
            }
            case 4: {
                capigValidationDomainManageStatus = (String)$continuation.L$3;
                activateCertificateStep = (SetupDomainStepStatus)$continuation.L$2;
                certificateId = (String)$continuation.L$1;
                this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl82:
                // 2 sources

                capigDomainManageStatus = (Boolean)v3;
                if (!StringsKt.equals((String)"ACTIVE", (String)capigValidationDomainManageStatus, (boolean)true) || !capigDomainManageStatus) {
                    activateCertificateStep.setStatus(SetupDomainStatusTypes.IN_PROGRESS);
                    CloudflareApprunnerCertificateHandler.logger.info((Function0)new Function0<Object>(capigValidationDomainManageStatus, capigDomainManageStatus != false){
                        final /* synthetic */ String $capigValidationDomainManageStatus;
                        final /* synthetic */ boolean $capigDomainManageStatus;
                        {
                            this.$capigValidationDomainManageStatus = $capigValidationDomainManageStatus;
                            this.$capigDomainManageStatus = $capigDomainManageStatus;
                            super(0);
                        }

                        public final Object invoke() {
                            return " Capig domain DNS not complete yet, capigValidationDomainManageStatus= " + this.$capigValidationDomainManageStatus + " . capigDomainManageStatus=" + this.$capigDomainManageStatus;
                        }
                    });
                    return activateCertificateStep;
                }
                $continuation.L$0 = activateCertificateStep;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 5;
                v4 = this.awsCertificateManager.validateDNSRecords(certificateId, "web", (Continuation<? super Boolean>)$continuation);
                if (v4 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl100
            }
            case 5: {
                activateCertificateStep = (SetupDomainStepStatus)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl100:
                // 2 sources

                activateCertificateStep.setStatus((dnsRecordsValidated = ((Boolean)v4).booleanValue()) != false ? SetupDomainStatusTypes.SUCCESS : SetupDomainStatusTypes.IN_PROGRESS);
                return activateCertificateStep;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getCreateDNSRecordsStep(@Nullable String var1_1, @NotNull Continuation<? super SetupDomainStepStatus> $completion) {
        if (!($completion instanceof getCreateDNSRecordsStep.1)) ** GOTO lbl-1000
        var12_3 = $completion;
        if ((var12_3.label & -2147483648) != 0) {
            var12_3.label -= -2147483648;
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
                final /* synthetic */ CloudflareApprunnerCertificateHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCreateDNSRecordsStep(null, (Continuation<? super SetupDomainStepStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                createDNSRecordsStep = new SetupDomainStepStatus(SetupDomainStep.CREATE_DNS_RECORDS, null, null, 6, null);
                $continuation.L$0 = this;
                $continuation.L$1 = certificateId;
                $continuation.L$2 = createDNSRecordsStep;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v0 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                createDNSRecordsStep = (SetupDomainStepStatus)$continuation.L$2;
                certificateId = (String)$continuation.L$1;
                this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                cloudflareConfig = (CloudflareConfig)v0;
                domain = cloudflareConfig.getDomain();
                hubPrimaryDomain = cloudflareConfig.getHubDomain();
                $continuation.L$0 = this;
                $continuation.L$1 = certificateId;
                $continuation.L$2 = createDNSRecordsStep;
                $continuation.L$3 = domain;
                $continuation.L$4 = hubPrimaryDomain;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v1 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl48
            }
            case 2: {
                hubPrimaryDomain = (String)$continuation.L$4;
                domain = (String)$continuation.L$3;
                createDNSRecordsStep = (SetupDomainStepStatus)$continuation.L$2;
                certificateId = (String)$continuation.L$1;
                this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl48:
                // 2 sources

                cloudfrontDomain = ((DomainConfig)v1).getHubDomainName();
                var8_11 = certificateId;
                if (var8_11 == null || StringsKt.isBlank((CharSequence)var8_11) != false || (var8_11 = (CharSequence)domain) == null || StringsKt.isBlank((CharSequence)var8_11) != false || (var8_11 = (CharSequence)hubPrimaryDomain) == null || StringsKt.isBlank((CharSequence)var8_11) != false) {
                    return createDNSRecordsStep;
                }
                certStatus = this.acmManager.getCertStatus(certificateId);
                if (certStatus == CertificateStatus.PENDING_VALIDATION) {
                    createDNSRecordsStep.setStatus(SetupDomainStatusTypes.IN_PROGRESS);
                    return createDNSRecordsStep;
                }
                if (certStatus != CertificateStatus.ISSUED) break;
                $continuation.L$0 = this;
                $continuation.L$1 = certificateId;
                $continuation.L$2 = createDNSRecordsStep;
                $continuation.L$3 = hubPrimaryDomain;
                $continuation.L$4 = cloudfrontDomain;
                $continuation.label = 3;
                v2 = this.cloudfrontHandler.isCloudfront1pDomainInUse(hubPrimaryDomain, cloudfrontDomain, certificateId, (Continuation<? super Boolean>)$continuation);
                if (v2 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl75
            }
            case 3: {
                cloudfrontDomain = (String)$continuation.L$4;
                hubPrimaryDomain = (String)$continuation.L$3;
                createDNSRecordsStep = (SetupDomainStepStatus)$continuation.L$2;
                certificateId = (String)$continuation.L$1;
                this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl75:
                // 2 sources

                isAssociatedCertificate = (Boolean)v2;
                v3 = createDNSRecordsStep;
                if (!isAssociatedCertificate) break;
                var10_13 = v3;
                $continuation.L$0 = createDNSRecordsStep;
                $continuation.L$1 = var10_13;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 4;
                v4 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)new Function1<DomainConfig, DomainConfig>(hubPrimaryDomain){
                    final /* synthetic */ String $hubPrimaryDomain;
                    {
                        this.$hubPrimaryDomain = $hubPrimaryDomain;
                        super(1);
                    }

                    public final DomainConfig invoke(DomainConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return DomainConfig.copy$default((DomainConfig)it, null, null, (String)"CERTIFICATE_BOUND_TO_LB", null, null, null, (String)this.$hubPrimaryDomain, (boolean)false, (boolean)false, (boolean)false, (int)955, null);
                    }
                }, (Continuation)$continuation);
                if (v4 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl94
            }
            case 4: {
                var10_13 = (SetupDomainStepStatus)$continuation.L$1;
                createDNSRecordsStep = (SetupDomainStepStatus)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl94:
                // 2 sources

                v5 = var10_13;
                v6 = SetupDomainStatusTypes.SUCCESS;
                ** GOTO lbl136
            }
        }
        var10_14 = v3;
        $continuation.L$0 = this;
        $continuation.L$1 = certificateId;
        $continuation.L$2 = createDNSRecordsStep;
        $continuation.L$3 = hubPrimaryDomain;
        $continuation.L$4 = cloudfrontDomain;
        $continuation.L$5 = var10_14;
        $continuation.label = 5;
        v7 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)getCreateDNSRecordsStep.3.INSTANCE, (Continuation)$continuation);
        if (v7 == var13_5) {
            return var13_5;
        }
        ** GOTO lbl118
        {
            case 5: {
                var10_14 = (SetupDomainStepStatus)$continuation.L$5;
                cloudfrontDomain = (String)$continuation.L$4;
                hubPrimaryDomain = (String)$continuation.L$3;
                createDNSRecordsStep = (SetupDomainStepStatus)$continuation.L$2;
                certificateId = (String)$continuation.L$1;
                this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl118:
                // 2 sources

                $continuation.L$0 = createDNSRecordsStep;
                $continuation.L$1 = var10_14;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 6;
                v8 = this.cloudfrontHandler.associateDomainToCloudfront(hubPrimaryDomain, cloudfrontDomain, certificateId, (Continuation<? super Boolean>)$continuation);
                if (v8 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl134
            }
            case 6: {
                var10_14 = (SetupDomainStepStatus)$continuation.L$1;
                createDNSRecordsStep = (SetupDomainStepStatus)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl134:
                // 2 sources

                v5 = var10_14;
                v6 = SetupDomainStatusTypes.IN_PROGRESS;
lbl136:
                // 2 sources

                v5.setStatus(v6);
                return createDNSRecordsStep;
            }
        }
        createDNSRecordsStep.setStatus(SetupDomainStatusTypes.FAILED);
        return createDNSRecordsStep;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object configureCertificate(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 20[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object performCertificateActivationCheck(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        block11: {
            if (!($completion instanceof performCertificateActivationCheck.1)) ** GOTO lbl-1000
            var7_3 = $completion;
            if ((var7_3.label & -2147483648) != 0) {
                var7_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    /* synthetic */ Object result;
                    final /* synthetic */ CloudflareApprunnerCertificateHandler this$0;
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
            var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.label = 1;
                    v0 = this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", (Continuation)$continuation);
                    if (v0 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl22
                }
                case 1: {
                    this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl22:
                    // 2 sources

                    serviceArn = (String)v0;
                    $continuation.L$0 = this;
                    $continuation.L$1 = serviceArn;
                    $continuation.label = 2;
                    v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                    if (v1 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl35
                }
                case 2: {
                    serviceArn = (String)$continuation.L$1;
                    this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl35:
                    // 2 sources

                    if ((var5_8 = (CharSequence)(certArn = ((CertificateConfig)v1).getCertificateARN())) == null || StringsKt.isBlank((CharSequence)var5_8) != false || (var5_8 = (CharSequence)serviceArn) == null || StringsKt.isBlank((CharSequence)var5_8) != false) break;
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.label = 3;
                    v2 = this.getActivateCertificateStep(certArn, (Continuation<? super SetupDomainStepStatus>)$continuation);
                    if (v2 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl46
                }
                case 3: {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl46:
                    // 2 sources

                    v3 = ((SetupDomainStepStatus)v2).getStatus() == SetupDomainStatusTypes.SUCCESS;
                    break block11;
                }
            }
            v3 = false;
        }
        return Boxing.boxBoolean((boolean)v3);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getCertificateId(@NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getCertificateId.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareApprunnerCertificateHandler this$0;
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
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return ((CertificateConfig)v0).getCertificateARN();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object validateConnectionToInstance(String primaryDomain, Continuation<? super Boolean> $completion) {
        return this.appRunnerDomainHandler.validateConnectionToInstance(primaryDomain, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createCertificate(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof createCertificate.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareApprunnerCertificateHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createCertificate(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.L$2 = hubDomain;
                $continuation.label = 1;
                v0 = this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", (Continuation)$continuation);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                hubDomain = (String)$continuation.L$2;
                domain = (String)$continuation.L$1;
                this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                capigServiceArn = (String)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.L$2 = hubDomain;
                $continuation.label = 2;
                v1 = this.appRunnerDomainHandler.requestGeneralCert(domain, capigServiceArn, (Continuation<? super CertificateCreationResultDTO>)$continuation);
                if (v1 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl41
            }
            case 2: {
                hubDomain = (String)$continuation.L$2;
                domain = (String)$continuation.L$1;
                this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                capigCreationRes = (CertificateCreationResultDTO)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = hubDomain;
                $continuation.L$2 = capigCreationRes;
                $continuation.label = 3;
                v2 = this.acmManager.createCertificateInCloudfrontWithAlternativeDomain(domain, "*." + domain, (Continuation)$continuation);
                if (v2 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl56
            }
            case 3: {
                capigCreationRes = (CertificateCreationResultDTO)$continuation.L$2;
                hubDomain = (String)$continuation.L$1;
                this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl56:
                // 2 sources

                if (!StringsKt.isBlank((CharSequence)(certArn = (String)v2)) && capigCreationRes.getCertStatus() == CertificateStatusTypeDTO.PENDING_VALIDATION) ** GOTO lbl59
                CloudflareApprunnerCertificateHandler.logger.warn((Function0)new Function0<Object>(capigCreationRes, certArn){
                    final /* synthetic */ CertificateCreationResultDTO $capigCreationRes;
                    final /* synthetic */ String $certArn;
                    {
                        this.$capigCreationRes = $capigCreationRes;
                        this.$certArn = $certArn;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Created domain in capig is " + this.$capigCreationRes + ".  Created domain in acm with the certArn " + this.$certArn + ".";
                    }
                });
                ** GOTO lbl83
lbl59:
                // 1 sources

                $continuation.L$0 = this;
                $continuation.L$1 = hubDomain;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v3 = this.certificateBootstrapTask.updateCertificateARN(certArn, certArn, (Continuation<? super Unit>)$continuation);
                if (v3 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl72
            }
            case 4: {
                hubDomain = (String)$continuation.L$1;
                this = (CloudflareApprunnerCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl72:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 5;
                v4 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)new Function1<CloudflareConfig, CloudflareConfig>(hubDomain){
                    final /* synthetic */ String $hubDomain;
                    {
                        this.$hubDomain = $hubDomain;
                        super(1);
                    }

                    public final CloudflareConfig invoke(CloudflareConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CloudflareConfig.copy$default((CloudflareConfig)it, null, null, (boolean)false, (boolean)false, null, (String)this.$hubDomain, (boolean)false, (boolean)false, (int)223, null);
                    }
                }, (Continuation)$continuation);
                if (v4 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl82
            }
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl82:
                // 2 sources

                CloudflareApprunnerCertificateHandler.logger.info((Function0)createCertificate.4.INSTANCE);
lbl83:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$validateConnectionToInstance(CloudflareApprunnerCertificateHandler $this, String primaryDomain, Continuation $completion) {
        return $this.validateConnectionToInstance(primaryDomain, (Continuation<? super Boolean>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/aws/CloudflareApprunnerCertificateHandler$Companion;", "", "()V", "POLLING_TIME_LIMIT_IN_SECONDS", "", "SLEEP_DURATION_IN_SECONDS", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

