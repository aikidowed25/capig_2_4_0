/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.ACMManager
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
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
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.acm.model.CertificateStatus
 *  software.amazon.awssdk.services.acm.model.DomainValidation
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ExternalCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsHelper;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws.CloudflareAwsCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareDnsParameters;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.CertificateCreationResponse;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStatusTypes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStep;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStepStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateBootstrapTask;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AWSCertificateManager;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.acm.model.CertificateStatus;
import software.amazon.awssdk.services.acm.model.DomainValidation;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0001!B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u0019\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u001e\u001a\u00020\u001fH\u0082@\u00a2\u0006\u0002\u0010\u001aJ\u0016\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/aws/CloudflareAwsCertificateHandler;", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ExternalCertificateHandler;", "acmManager", "Lcom/facebook/business/cloudbridge/aws/ACMManager;", "certificateBootstrapTask", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateBootstrapTask;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "awsCertificateManager", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager;", "cloudflareDnsRecordsCreator", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator;", "cloudflareDnsRecordsHelper", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsHelper;", "(Lcom/facebook/business/cloudbridge/aws/ACMManager;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateBootstrapTask;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsHelper;)V", "configureCertificate", "", "domain", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCertificate", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/CertificateCreationResponse;", "getActivateCertificateStep", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStepStatus;", "certificateId", "getCertificateId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCreateDNSRecordsStep", "getDnsValidationRecords", "certArn", "isCertificateAssociatedWithALB", "", "performCertificateActivationCheck", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareAwsCertificateHandler
implements ExternalCertificateHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ACMManager acmManager;
    @NotNull
    private final CertificateBootstrapTask certificateBootstrapTask;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AWSCertificateManager awsCertificateManager;
    @NotNull
    private final CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator;
    @NotNull
    private final CloudflareDnsRecordsHelper cloudflareDnsRecordsHelper;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static final long SLEEP_DURATION_IN_MILLIS = 1000L;
    private static final int POLLING_TIME_LIMIT_IN_MILLIS = 5000;

    @Inject
    public CloudflareAwsCertificateHandler(@NotNull ACMManager acmManager, @NotNull CertificateBootstrapTask certificateBootstrapTask, @NotNull ConfigDao configDao, @NotNull AWSCertificateManager awsCertificateManager, @NotNull CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator, @NotNull CloudflareDnsRecordsHelper cloudflareDnsRecordsHelper) {
        Intrinsics.checkNotNullParameter((Object)acmManager, (String)"acmManager");
        Intrinsics.checkNotNullParameter((Object)certificateBootstrapTask, (String)"certificateBootstrapTask");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)awsCertificateManager, (String)"awsCertificateManager");
        Intrinsics.checkNotNullParameter((Object)cloudflareDnsRecordsCreator, (String)"cloudflareDnsRecordsCreator");
        Intrinsics.checkNotNullParameter((Object)cloudflareDnsRecordsHelper, (String)"cloudflareDnsRecordsHelper");
        this.acmManager = acmManager;
        this.certificateBootstrapTask = certificateBootstrapTask;
        this.configDao = configDao;
        this.awsCertificateManager = awsCertificateManager;
        this.cloudflareDnsRecordsCreator = cloudflareDnsRecordsCreator;
        this.cloudflareDnsRecordsHelper = cloudflareDnsRecordsHelper;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createCertificate(@NotNull String var1_1, @NotNull Continuation<? super CertificateCreationResponse> $completion) {
        if (!($completion instanceof createCertificate.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareAwsCertificateHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createCertificate(null, (Continuation<? super CertificateCreationResponse>)((Continuation)this));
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
                v0 = this.acmManager.createCertificate((String)domain, (Continuation)$continuation);
                ** if (v0 != var7_5) goto lbl19
lbl18:
                // 1 sources

                return var7_5;
lbl19:
                // 1 sources

                ** GOTO lbl26
            }
            case 1: {
                this = (CloudflareAwsCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                if (StringsKt.isBlank((CharSequence)(certArn = (String)v0))) {
                    return new CertificateCreationResponse(false, new CloudflareDnsParameters(null, null, null, null, null, 31, null));
                }
                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.label = 2;
                v1 = this.getDnsValidationRecords(certArn, (Continuation<? super CertificateCreationResponse>)$continuation);
                ** if (v1 != var7_5) goto lbl34
lbl33:
                // 1 sources

                return var7_5;
lbl34:
                // 1 sources

                ** GOTO lbl42
            }
            case 2: {
                certArn = (String)$continuation.L$1;
                this = (CloudflareAwsCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 2 sources

                if (!(certificateCreationResponse = (CertificateCreationResponse)v1).getSuccess()) ** GOTO lbl57
                $continuation.L$0 = certArn;
                $continuation.L$1 = certificateCreationResponse;
                $continuation.label = 3;
                v2 = CertificateBootstrapTask.updateCertificateARN$default(this.certificateBootstrapTask, certArn, null, (Continuation)$continuation, 2, null);
                ** if (v2 != var7_5) goto lbl49
lbl48:
                // 1 sources

                return var7_5;
lbl49:
                // 1 sources

                ** GOTO lbl57
            }
            case 3: {
                certificateCreationResponse = (CertificateCreationResponse)$continuation.L$1;
                certArn = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl57:
                    // 3 sources

                    CloudflareAwsCertificateHandler.logger.info((Function0)new Function0<Object>(certArn){
                        final /* synthetic */ String $certArn;
                        {
                            this.$certArn = $certArn;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Created certificate " + this.$certArn + " and updated in CertificateConfig";
                        }
                    });
                    return certificateCreationResponse;
                }
                catch (Exception e) {
                    CloudflareAwsCertificateHandler.logger.error((Throwable)e, (Function0)createCertificate.3.INSTANCE);
                    return new CertificateCreationResponse(false, new CloudflareDnsParameters(null, null, null, null, null, 31, null));
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object getDnsValidationRecords(@NotNull String var1_1, @NotNull Continuation<? super CertificateCreationResponse> $completion) {
        if (!($completion instanceof getDnsValidationRecords.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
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
                final /* synthetic */ CloudflareAwsCertificateHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDnsValidationRecords(null, (Continuation<? super CertificateCreationResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                cloudflareDnsParameters = new CloudflareDnsParameters(null, null, null, null, null, 31, null);
                certDetail = this.acmManager.getCertDetail(certArn);
                var7_9 = certDetail.domainValidationOptions();
                Intrinsics.checkNotNullExpressionValue((Object)var7_9, (String)"domainValidationOptions(...)");
                domainValidation = (DomainValidation)CollectionsKt.firstOrNull((List)var7_9);
                pollingCountLimit = 5L;
                while (true) {
                    v0 = domainValidation;
                    if ((v0 != null ? v0.resourceRecord() : null) != null || pollingCountLimit <= 0L) break;
                    Thread.sleep(1000L);
                    var9_13 = pollingCountLimit;
                    pollingCountLimit = var9_13 + -1L;
                    certDetail = this.acmManager.getCertDetail(certArn);
                    var9_12 = certDetail.domainValidationOptions();
                    Intrinsics.checkNotNullExpressionValue((Object)var9_12, (String)"domainValidationOptions(...)");
                    domainValidation = (DomainValidation)CollectionsKt.firstOrNull((List)var9_12);
                }
                v1 = domainValidation;
                if ((v1 != null ? v1.resourceRecord() : null) == null) {
                    CloudflareAwsCertificateHandler.logger.error((Function0)getDnsValidationRecords.2.INSTANCE);
                    return new CertificateCreationResponse(false, null, 2, null);
                }
                certRecord = domainValidation.resourceRecord();
                v2 /* !! */  = certRecord;
                if (v2 /* !! */  == null || (v2 /* !! */  = v2 /* !! */ .name()) == null || (v2 /* !! */  = StringsKt.dropLast((String)v2 /* !! */ , (int)1)) == null) {
                    v2 /* !! */  = cNameName = "";
                }
                if ((v3 /* !! */  = certRecord) == null || (v3 /* !! */  = v3 /* !! */ .value()) == null || (v3 /* !! */  = StringsKt.dropLast((String)v3 /* !! */ , (int)1)) == null) {
                    v3 /* !! */  = "";
                }
                cNameValue = v3 /* !! */ ;
                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.L$2 = cloudflareDnsParameters;
                $continuation.L$3 = cNameName;
                $continuation.L$4 = cNameValue;
                $continuation.label = 1;
                v4 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                ** if (v4 != var17_5) goto lbl52
lbl51:
                // 1 sources

                return var17_5;
lbl52:
                // 1 sources

                ** GOTO lbl63
            }
            case 1: {
                cNameValue = (String)$continuation.L$4;
                cNameName = (String)$continuation.L$3;
                cloudflareDnsParameters = (CloudflareDnsParameters)$continuation.L$2;
                certArn = (String)$continuation.L$1;
                this = (CloudflareAwsCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl63:
                // 2 sources

                cloudflareConfig = (CloudflareConfig)v4;
                token = cloudflareConfig.getToken();
                zoneId = cloudflareConfig.getZoneId();
                cloudflareDnsParameters = new CloudflareDnsParameters(token, zoneId, cNameValue, "CNAME", cNameName);
                $continuation.L$0 = certArn;
                $continuation.L$1 = cloudflareDnsParameters;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v5 = CertificateBootstrapTask.updateCertificateARN$default(this.certificateBootstrapTask, certArn, null, (Continuation)$continuation, 2, null);
                ** if (v5 != var17_5) goto lbl76
lbl75:
                // 1 sources

                return var17_5;
lbl76:
                // 1 sources

                ** GOTO lbl84
            }
            case 2: {
                cloudflareDnsParameters = (CloudflareDnsParameters)$continuation.L$1;
                certArn = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl84:
                    // 2 sources

                    obtainedDnsValidationRecords = true;
                }
                catch (Exception e) {
                    obtainedDnsValidationRecords = false;
                    CloudflareAwsCertificateHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(certArn){
                        final /* synthetic */ String $certArn;
                        {
                            this.$certArn = $certArn;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Could not get DNS validation records for certificate " + this.$certArn;
                        }
                    });
                }
                return new CertificateCreationResponse(obtainedDnsValidationRecords != false, cloudflareDnsParameters);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getActivateCertificateStep(@Nullable String var1_1, @NotNull Continuation<? super SetupDomainStepStatus> $completion) {
        if (!($completion instanceof getActivateCertificateStep.1)) ** GOTO lbl-1000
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
                final /* synthetic */ CloudflareAwsCertificateHandler this$0;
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
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                activateCertificateStep = new SetupDomainStepStatus(SetupDomainStep.ACTIVATE_CERTIFICATE, null, null, 6, null);
                var4_7 = (CharSequence)certificateId;
                if (var4_7 == null || StringsKt.isBlank((CharSequence)var4_7) != false || Intrinsics.areEqual((Object)certificateId, (Object)"alb_certificate_arn")) {
                    return activateCertificateStep;
                }
                certStatus = this.acmManager.getCertStatus((String)certificateId);
                if (certStatus == CertificateStatus.PENDING_VALIDATION) {
                    activateCertificateStep.setStatus(SetupDomainStatusTypes.IN_PROGRESS);
                    return activateCertificateStep;
                }
                if (certStatus != CertificateStatus.ISSUED) break;
                var5_8 = activateCertificateStep;
                $continuation.L$0 = activateCertificateStep;
                $continuation.L$1 = var5_8;
                $continuation.label = 1;
                v0 = this.isCertificateAssociatedWithALB((Continuation<? super Boolean>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl34
            }
            case 1: {
                var5_8 = (SetupDomainStepStatus)$continuation.L$1;
                activateCertificateStep = (SetupDomainStepStatus)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl34:
                // 2 sources

                var5_8.setStatus((Boolean)v0 != false ? SetupDomainStatusTypes.SUCCESS : SetupDomainStatusTypes.IN_PROGRESS);
                return activateCertificateStep;
            }
        }
        activateCertificateStep.setStatus(SetupDomainStatusTypes.FAILED);
        return activateCertificateStep;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object isCertificateAssociatedWithALB(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isCertificateAssociatedWithALB.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareAwsCertificateHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CloudflareAwsCertificateHandler.access$isCertificateAssociatedWithALB(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                domainManageStatus = ((DomainConfig)v0).getDomainManageStatus();
                var3_6 = new DomainManageStatusTypeDTO[]{DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB, DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW};
                return Boxing.boxBoolean((boolean)CollectionsKt.contains((Iterable)CollectionsKt.listOf((Object[])var3_6), (Object)DomainManageStatusTypeDTO.Companion.from(domainManageStatus)));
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
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareAwsCertificateHandler this$0;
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
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                createDNSRecordsStep = new SetupDomainStepStatus(SetupDomainStep.CREATE_DNS_RECORDS, null, null, 6, null);
                var4_7 = (CharSequence)certificateId;
                if (var4_7 == null || StringsKt.isBlank((CharSequence)var4_7) != false || Intrinsics.areEqual((Object)certificateId, (Object)"alb_certificate_arn")) {
                    return createDNSRecordsStep;
                }
                $continuation.L$0 = createDNSRecordsStep;
                $continuation.label = 1;
                v0 = AWSCertificateManager.validateDNSRecords$default(this.awsCertificateManager, (String)certificateId, null, (Continuation)$continuation, 2, null);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl26
            }
            case 1: {
                createDNSRecordsStep = (SetupDomainStepStatus)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                if (dnsRecordsValidated = ((Boolean)v0).booleanValue()) {
                    createDNSRecordsStep.setStatus(SetupDomainStatusTypes.SUCCESS);
                }
                return createDNSRecordsStep;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareAwsCertificateHandler this$0;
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
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                domain = (String)$continuation.L$1;
                this = (CloudflareAwsCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!StringsKt.isBlank((CharSequence)(certArn = ((CertificateConfig)v0).getCertificateARN())) && !Intrinsics.areEqual((Object)certArn, (Object)"alb_certificate_arn")) break;
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.label = 2;
                v1 = this.createCertificate(domain, (Continuation<? super CertificateCreationResponse>)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl37
            }
            case 2: {
                domain = (String)$continuation.L$1;
                this = (CloudflareAwsCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                v2 = (CertificateCreationResponse)v1;
                ** GOTO lbl52
            }
        }
        $continuation.L$0 = this;
        $continuation.L$1 = domain;
        $continuation.label = 3;
        v3 = this.getDnsValidationRecords(certArn, (Continuation<? super CertificateCreationResponse>)$continuation);
        if (v3 == var8_5) {
            return var8_5;
        }
        ** GOTO lbl51
        {
            case 3: {
                domain = (String)$continuation.L$1;
                this = (CloudflareAwsCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl51:
                // 2 sources

                v2 = certificateCreationResponse = (CertificateCreationResponse)v3;
lbl52:
                // 2 sources

                if (!certificateCreationResponse.getSuccess()) ** GOTO lbl70
                this.cloudflareDnsRecordsCreator.createRecord(certificateCreationResponse.getCloudflareDnsParameters().getToken(), certificateCreationResponse.getCloudflareDnsParameters().getZoneId(), certificateCreationResponse.getCloudflareDnsParameters().getRecordKey(), certificateCreationResponse.getCloudflareDnsParameters().getRecordValue(), certificateCreationResponse.getCloudflareDnsParameters().getRecordType(), false);
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.label = 4;
                v4 = this.cloudflareDnsRecordsHelper.getParameters((Continuation<? super CloudflareDnsParameters>)$continuation);
                if (v4 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl67
            }
            case 4: {
                domain = (String)$continuation.L$1;
                this = (CloudflareAwsCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl67:
                // 2 sources

                cloudflareDnsParameters = (CloudflareDnsParameters)v4;
                this.cloudflareDnsRecordsCreator.createRecord(cloudflareDnsParameters.getToken(), cloudflareDnsParameters.getZoneId(), var1_1, cloudflareDnsParameters.getRecordValue(), cloudflareDnsParameters.getRecordType(), true);
lbl70:
                // 2 sources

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
                final /* synthetic */ CloudflareAwsCertificateHandler this$0;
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
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CloudflareAwsCertificateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((var4_7 = (CharSequence)(certArn = ((CertificateConfig)v0).getCertificateARN())) == null || StringsKt.isBlank((CharSequence)var4_7) != false) ** GOTO lbl34
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.getActivateCertificateStep(certArn, (Continuation<? super SetupDomainStepStatus>)$continuation);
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
                final /* synthetic */ CloudflareAwsCertificateHandler this$0;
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

    public static final /* synthetic */ Object access$isCertificateAssociatedWithALB(CloudflareAwsCertificateHandler $this, Continuation $completion) {
        return $this.isCertificateAssociatedWithALB((Continuation<? super Boolean>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/aws/CloudflareAwsCertificateHandler$Companion;", "", "()V", "POLLING_TIME_LIMIT_IN_MILLIS", "", "SLEEP_DURATION_IN_MILLIS", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

