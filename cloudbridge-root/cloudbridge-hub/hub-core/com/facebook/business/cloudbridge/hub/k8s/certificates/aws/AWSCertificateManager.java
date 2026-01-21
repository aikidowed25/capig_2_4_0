/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.ACMManager
 *  com.facebook.business.cloudbridge.aws.ALBManager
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
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.openbridge.UpdateOBModel
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudfrontCertificateConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  io.vertx.core.Future
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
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
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  kotlinx.coroutines.DelayKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.acm.model.CertificateDetail
 *  software.amazon.awssdk.services.acm.model.CertificateStatus
 *  software.amazon.awssdk.services.acm.model.DomainValidation
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.aws.ALBManager;
import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateBootstrapTask;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AWSCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.CloudfrontHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.openbridge.UpdateOBModel;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudfrontCertificateConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import io.vertx.core.Future;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.net.ssl.HttpsURLConnection;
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
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.DelayKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.acm.model.CertificateDetail;
import software.amazon.awssdk.services.acm.model.CertificateStatus;
import software.amazon.awssdk.services.acm.model.DomainValidation;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 V2\u00020\u0001:\u0002VWBo\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u00a2\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u001eH\u0002J&\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0082@\u00a2\u0006\u0002\u0010%J&\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*H\u0082@\u00a2\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010-J\u000e\u0010.\u001a\u00020#H\u0082@\u00a2\u0006\u0002\u0010-J\u000e\u0010/\u001a\u00020#H\u0082@\u00a2\u0006\u0002\u0010-J\u000e\u00100\u001a\u00020#H\u0082@\u00a2\u0006\u0002\u0010-J\u000e\u00101\u001a\u00020#H\u0082@\u00a2\u0006\u0002\u0010-J\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020403H\u0086@\u00a2\u0006\u0002\u0010-J\u000e\u00105\u001a\u0002062\u0006\u00107\u001a\u00020#J\u0010\u00108\u001a\u0002092\u0006\u00107\u001a\u00020#H\u0002J\u0018\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020#2\u0006\u0010<\u001a\u000204H\u0002J\u000e\u0010=\u001a\u00020\u001eH\u0096@\u00a2\u0006\u0002\u0010-J&\u0010>\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020#2\u0006\u0010A\u001a\u00020#H\u0082@\u00a2\u0006\u0002\u0010BJ\u000e\u0010C\u001a\u00020\u001eH\u0096@\u00a2\u0006\u0002\u0010-J\u000e\u0010D\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010-J\u000e\u0010E\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010-J\u001c\u0010F\u001a\u00020\u001e2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H03H\u0082@\u00a2\u0006\u0002\u0010IJ\u001c\u0010J\u001a\u00020\u001e2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020H03H\u0082@\u00a2\u0006\u0002\u0010IJ*\u0010L\u001a\u00020\u001e2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020H032\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H03H\u0082@\u00a2\u0006\u0002\u0010MJ\u0016\u0010N\u001a\u0002092\u0006\u0010\"\u001a\u00020#H\u0082@\u00a2\u0006\u0002\u0010OJ\u0016\u0010P\u001a\u0002092\u0006\u0010Q\u001a\u00020#H\u0082@\u00a2\u0006\u0002\u0010OJ \u0010R\u001a\u0002092\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010S\u001a\u00020#H\u0086@\u00a2\u0006\u0002\u0010TJ \u0010U\u001a\u0002092\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010S\u001a\u00020#H\u0082@\u00a2\u0006\u0002\u0010TR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006X"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateManager;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "acmManager", "Lcom/facebook/business/cloudbridge/aws/ACMManager;", "albManager", "Lcom/facebook/business/cloudbridge/aws/ALBManager;", "certificateBootstrapTask", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateBootstrapTask;", "openBridgeClientDomainService", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "dnsValidator", "Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "cloudfrontHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontHandler;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "infraTelemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/aws/ACMManager;Lcom/facebook/business/cloudbridge/aws/ALBManager;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateBootstrapTask;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontHandler;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "addTagToSelfSignedCertificate", "", "checkAgencyDomainCertificate", "certStatus", "Lsoftware/amazon/awssdk/services/acm/model/CertificateStatus;", "certArn", "", "albUrl", "(Lsoftware/amazon/awssdk/services/acm/model/CertificateStatus;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkCloudfrontAgencyDomainCertificate", "cloudfrontCertStatus", "cloudfrontCertArn", "domainConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainConfig;", "(Lsoftware/amazon/awssdk/services/acm/model/CertificateStatus;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delay", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAgencyDomain", "getCertArn", "getCloudfrontCertArn", "getPrimaryDomainName", "getTenants", "", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "getURL", "Ljava/net/URL;", "domainName", "isCertAttachedToLB", "", "isTenantUsing3PDomain", "domainSetUpOption", "tenant", "process", "publishInfraTelemetry", "status", "tenantId", "domain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordCertificateDetail", "restoreCloudfrontDomainRelatedConfigToDefault", "restoreDomainRelatedConfigToDefault", "updateTenantDomainForFailedOrTimedOutCerts", "failedOrTimedOutCerts", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager$TenantCertToStatusMapping;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTenantDomainForIssuedOrInactiveCerts", "issuedOrInactiveCerts", "updateTenantDomainStatuses", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateCloudfrontDNSRecordsInternal", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateConnectionToInstance", "primaryDomain", "validateDNSRecords", "wildcardPrefix", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateDNSRecordsInternal", "Companion", "TenantCertToStatusMapping", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAWSCertificateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AWSCertificateManager.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,718:1\n1557#2:719\n1628#2,3:720\n774#2:723\n865#2,2:724\n774#2:726\n865#2,2:727\n1557#2:729\n1628#2,3:730\n1557#2:733\n1628#2,3:734\n1557#2:737\n1628#2,3:738\n1863#2,2:741\n1863#2,2:743\n774#2:745\n865#2,2:746\n774#2:748\n865#2,2:749\n774#2:751\n865#2,2:752\n1863#2,2:754\n*S KotlinDebug\n*F\n+ 1 AWSCertificateManager.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager\n*L\n133#1:719\n133#1:720,3\n139#1:723\n139#1:724,2\n141#1:726\n141#1:727,2\n147#1:729\n147#1:730,3\n151#1:733\n151#1:734,3\n153#1:737\n153#1:738,3\n212#1:741,2\n274#1:743,2\n300#1:745\n300#1:746,2\n301#1:748\n301#1:749,2\n523#1:751\n523#1:752,2\n535#1:754,2\n*E\n"})
public final class AWSCertificateManager
implements CertificateManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final ACMManager acmManager;
    @NotNull
    private final ALBManager albManager;
    @NotNull
    private final CertificateBootstrapTask certificateBootstrapTask;
    @NotNull
    private final OpenBridgeClientDomainService openBridgeClientDomainService;
    @NotNull
    private final DNSValidator dnsValidator;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final CloudfrontHandler cloudfrontHandler;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final InfraTelemetryPublisher infraTelemetryPublisher;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AWSCertificateManager(@NotNull ConfigDao configDao, @NotNull ACMManager acmManager, @NotNull ALBManager albManager, @NotNull CertificateBootstrapTask certificateBootstrapTask, @NotNull OpenBridgeClientDomainService openBridgeClientDomainService, @NotNull DNSValidator dnsValidator, @NotNull ClusterMetadata clusterMetadata, @NotNull WebClient webClient, @NotNull CloudfrontHandler cloudfrontHandler, @NotNull TenantDbDao tenantDbDao, @NotNull InfraTelemetryPublisher infraTelemetryPublisher, @NotNull DomainHelper domainHelper, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)acmManager, (String)"acmManager");
        Intrinsics.checkNotNullParameter((Object)albManager, (String)"albManager");
        Intrinsics.checkNotNullParameter((Object)certificateBootstrapTask, (String)"certificateBootstrapTask");
        Intrinsics.checkNotNullParameter((Object)openBridgeClientDomainService, (String)"openBridgeClientDomainService");
        Intrinsics.checkNotNullParameter((Object)dnsValidator, (String)"dnsValidator");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)cloudfrontHandler, (String)"cloudfrontHandler");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)infraTelemetryPublisher, (String)"infraTelemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        this.configDao = configDao;
        this.acmManager = acmManager;
        this.albManager = albManager;
        this.certificateBootstrapTask = certificateBootstrapTask;
        this.openBridgeClientDomainService = openBridgeClientDomainService;
        this.dnsValidator = dnsValidator;
        this.clusterMetadata = clusterMetadata;
        this.webClient = webClient;
        this.cloudfrontHandler = cloudfrontHandler;
        this.tenantDbDao = tenantDbDao;
        this.infraTelemetryPublisher = infraTelemetryPublisher;
        this.domainHelper = domainHelper;
        this.flags = flags;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object process(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof process.1)) ** GOTO lbl-1000
        var26_2 = $completion;
        if ((var26_2.label & -2147483648) != 0) {
            var26_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ AWSCertificateManager this$0;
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
        var27_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                albUrl = this.certificateBootstrapTask.getAlbUrl();
                AWSCertificateManager.logger.info("Alb URL is " + albUrl);
                var3_6 = albUrl;
                if (var3_6 == null || StringsKt.isBlank((CharSequence)var3_6) != false || Intrinsics.areEqual((Object)albUrl, (Object)"alb_url")) {
                    return Unit.INSTANCE;
                }
                this.addTagToSelfSignedCertificate();
                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.label = 1;
                v0 = this.cloudfrontHandler.updateCloudFrontHostnameForUrl(albUrl, (Continuation<? super Unit>)$continuation);
                if (v0 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl30
            }
            case 1: {
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.label = 2;
                v1 = this.certificateBootstrapTask.storeAlbUrl(albUrl, (Continuation<? super Unit>)$continuation);
                if (v1 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl42
            }
            case 2: {
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.label = 3;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v2 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl54
            }
            case 3: {
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl54:
                // 2 sources

                if (DomainSetupTypeDTO.Companion.from(domainSetupOption = (domainConfig = (DomainConfig)v2).getDomainSetUpOption()) == DomainSetupTypeDTO.CLOUDFLARE) ** GOTO lbl105
                cloudfrontDomain = domainConfig.getFallbackDomainName();
                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.L$2 = domainConfig;
                $continuation.label = 4;
                v3 = this.cloudfrontHandler.isCDNEnabled(cloudfrontDomain, (Continuation<? super Boolean>)$continuation);
                if (v3 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl70
            }
            case 4: {
                domainConfig = (DomainConfig)$continuation.L$2;
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl70:
                // 2 sources

                cdnEnabled = (Boolean)v3;
                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.L$2 = domainConfig;
                $continuation.Z$0 = cdnEnabled;
                $continuation.label = 5;
                v4 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
                if (v4 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl87
            }
            case 5: {
                cdnEnabled = $continuation.Z$0;
                domainConfig = (DomainConfig)$continuation.L$2;
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl87:
                // 2 sources

                if ((previousCdnEnabled = ((CloudfrontCertificateConfig)v4).getCdnEnabled()) == cdnEnabled) ** GOTO lbl105
                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.L$2 = domainConfig;
                $continuation.Z$0 = cdnEnabled;
                $continuation.label = 6;
                v5 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Function1)new Function1<CloudfrontCertificateConfig, CloudfrontCertificateConfig>(cdnEnabled != false){
                    final /* synthetic */ boolean $cdnEnabled;
                    {
                        this.$cdnEnabled = $cdnEnabled;
                        super(1);
                    }

                    public final CloudfrontCertificateConfig invoke(CloudfrontCertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CloudfrontCertificateConfig.copy$default((CloudfrontCertificateConfig)it, null, null, null, null, (long)0L, (long)0L, null, (boolean)this.$cdnEnabled, (int)127, null);
                    }
                }, (Continuation)$continuation);
                if (v5 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl104
            }
            case 6: {
                cdnEnabled = $continuation.Z$0;
                domainConfig = (DomainConfig)$continuation.L$2;
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl104:
                // 2 sources

                AWSCertificateManager.logger.info((Function0)new Function0<Object>(cdnEnabled != false){
                    final /* synthetic */ boolean $cdnEnabled;
                    {
                        this.$cdnEnabled = $cdnEnabled;
                        super(0);
                    }

                    public final Object invoke() {
                        return "The CDNEnabled flag was changed to " + this.$cdnEnabled;
                    }
                });
lbl105:
                // 3 sources

                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.L$2 = domainConfig;
                $continuation.label = 7;
                v6 = this.getCertArn((Continuation<? super String>)$continuation);
                if (v6 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl119
            }
            case 7: {
                domainConfig = (DomainConfig)$continuation.L$2;
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl119:
                // 2 sources

                certArn = (String)v6;
                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.L$2 = domainConfig;
                $continuation.L$3 = certArn;
                $continuation.label = 8;
                v7 = this.getCloudfrontCertArn((Continuation<? super String>)$continuation);
                if (v7 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl136
            }
            case 8: {
                certArn = (String)$continuation.L$3;
                domainConfig = (DomainConfig)$continuation.L$2;
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl136:
                // 2 sources

                cloudfrontCertArn = (String)v7;
                if (!(StringsKt.isBlank((CharSequence)certArn) == false) || Intrinsics.areEqual((Object)certArn, (Object)"alb_certificate_arn") || this.acmManager.isCertificatePresent(certArn)) ** GOTO lbl156
                AWSCertificateManager.logger.warn((Function0)process.4.INSTANCE);
                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.L$2 = domainConfig;
                $continuation.L$3 = cloudfrontCertArn;
                $continuation.label = 9;
                v8 = this.restoreDomainRelatedConfigToDefault((Continuation<? super Unit>)$continuation);
                if (v8 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl155
            }
            case 9: {
                cloudfrontCertArn = (String)$continuation.L$3;
                domainConfig = (DomainConfig)$continuation.L$2;
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl155:
                // 2 sources

                certArn = "";
lbl156:
                // 2 sources

                if (!(StringsKt.isBlank((CharSequence)cloudfrontCertArn) == false) || this.acmManager.isCertificatePresent(cloudfrontCertArn)) ** GOTO lbl175
                AWSCertificateManager.logger.warn((Function0)process.5.INSTANCE);
                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.L$2 = domainConfig;
                $continuation.L$3 = certArn;
                $continuation.label = 10;
                v9 = this.restoreCloudfrontDomainRelatedConfigToDefault((Continuation<? super Unit>)$continuation);
                if (v9 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl174
            }
            case 10: {
                certArn = (String)$continuation.L$3;
                domainConfig = (DomainConfig)$continuation.L$2;
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl174:
                // 2 sources

                cloudfrontCertArn = "";
lbl175:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.L$2 = domainConfig;
                $continuation.L$3 = certArn;
                $continuation.L$4 = cloudfrontCertArn;
                $continuation.label = 11;
                v10 = this.flags.get("enable_certificate_cron_job", (Continuation)$continuation);
                if (v10 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl193
            }
            case 11: {
                cloudfrontCertArn = (String)$continuation.L$4;
                certArn = (String)$continuation.L$3;
                domainConfig = (DomainConfig)$continuation.L$2;
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl193:
                // 2 sources

                v11 = ((CloudbridgeFlagSet)v10).getBool("enablecronJob");
                v12 = enablecronJob = v11 != null ? v11 : true;
                if (!enablecronJob) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.L$2 = domainConfig;
                $continuation.L$3 = certArn;
                $continuation.L$4 = cloudfrontCertArn;
                $continuation.label = 12;
                v13 = this.getTenants((Continuation<? super List<? extends Tenant>>)$continuation);
                if (v13 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl215
            }
            case 12: {
                cloudfrontCertArn = (String)$continuation.L$4;
                certArn = (String)$continuation.L$3;
                domainConfig = (DomainConfig)$continuation.L$2;
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v13 = $result;
lbl215:
                // 2 sources

                tenants = (List)v13;
                $this$map$iv = tenants;
                $i$f$map = false;
                var12_16 = $this$map$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    var17_34 = (Tenant)item$iv$iv;
                    var23_48 = destination$iv$iv /* !! */ ;
                    $i$a$-map-AWSCertificateManager$process$tenantCertToStatusMappings$1 = false;
                    v14 = it.getIngressDomains();
                    Intrinsics.checkNotNullExpressionValue((Object)v14, (String)"getIngressDomains(...)");
                    certificateArn = ((TenantIngressDomain)CollectionsKt.first((List)v14)).getCertificateIdentifier();
                    Intrinsics.checkNotNull((Object)certificateArn);
                    var23_48.add(new TenantCertToStatusMapping((Tenant)it, certificateArn, this.acmManager.getCertStatus(certificateArn)));
                }
                tenantCertToStatusMappings = (List)destination$iv$iv /* !! */ ;
                $this$filter$iv = tenantCertToStatusMappings;
                $i$f$filter = false;
                destination$iv$iv /* !! */  = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    it = (TenantCertToStatusMapping)element$iv$iv;
                    $i$a$-filter-AWSCertificateManager$process$tenantIssuedOrInactiveCerts$1 = false;
                    if (!(it.getStatus() == CertificateStatus.ISSUED || it.getStatus() == CertificateStatus.INACTIVE)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                tenantIssuedOrInactiveCerts = (List)destination$iv$iv;
                $this$filter$iv = tenantCertToStatusMappings;
                $i$f$filter = false;
                destination$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (E element$iv$iv : $this$filterTo$iv$iv) {
                    it = (TenantCertToStatusMapping)element$iv$iv;
                    $i$a$-filter-AWSCertificateManager$process$tenantFailedOrTimedOutCerts$1 = false;
                    if (!(it.getStatus() == CertificateStatus.FAILED || it.getStatus() == CertificateStatus.VALIDATION_TIMED_OUT)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                tenantFailedOrTimedOutCerts = (List)destination$iv$iv;
                if (StringsKt.isBlank((CharSequence)certArn) || Intrinsics.areEqual((Object)certArn, (Object)"alb_certificate_arn")) {
                    $this$map$iv = tenantIssuedOrInactiveCerts;
                    $i$f$map = false;
                    destination$iv$iv = $this$map$iv;
                    destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        $i$a$-filter-AWSCertificateManager$process$tenantFailedOrTimedOutCerts$1 = (TenantCertToStatusMapping)item$iv$iv;
                        var23_48 = destination$iv$iv /* !! */ ;
                        $i$a$-map-AWSCertificateManager$process$issuedOrInactiveCerts$1 = false;
                        var23_48.add(it.getCertArn());
                    }
                    v15 = (List)destination$iv$iv /* !! */ ;
                } else {
                    certificateStatus = this.acmManager.getCertStatus(certArn);
                    if (certificateStatus == CertificateStatus.ISSUED || certificateStatus == CertificateStatus.INACTIVE) {
                        $i$f$map = tenantIssuedOrInactiveCerts;
                        var23_48 = CollectionsKt.listOf((Object)certArn);
                        $i$f$map = false;
                        destination$iv$iv /* !! */  = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            $i$a$-map-AWSCertificateManager$process$issuedOrInactiveCerts$1 = (TenantCertToStatusMapping)item$iv$iv;
                            var24_58 = destination$iv$iv;
                            $i$a$-map-AWSCertificateManager$process$issuedOrInactiveCerts$2 = false;
                            var24_58.add(it.getCertArn());
                        }
                        v15 = CollectionsKt.plus((Collection)var23_48, (Iterable)((List)destination$iv$iv));
                    } else {
                        $this$map$iv = tenantIssuedOrInactiveCerts;
                        $i$f$map = false;
                        $this$mapTo$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            it = (TenantCertToStatusMapping)item$iv$iv;
                            var23_48 = destination$iv$iv;
                            $i$a$-map-AWSCertificateManager$process$issuedOrInactiveCerts$3 = false;
                            var23_48.add(it.getCertArn());
                        }
                        v15 = (List)destination$iv$iv;
                    }
                }
                issuedOrInactiveCerts = v15;
                if (((Collection)issuedOrInactiveCerts).isEmpty() == false) {
                    commaSeparatedCertArns = CollectionsKt.joinToString$default((Iterable)issuedOrInactiveCerts, (CharSequence)",", null, null, (int)0, null, null, (int)62, null);
                    this.albManager.associateCertificate(commaSeparatedCertArns);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = albUrl;
                $continuation.L$2 = domainConfig;
                $continuation.L$3 = certArn;
                $continuation.L$4 = cloudfrontCertArn;
                $continuation.label = 13;
                v16 = this.updateTenantDomainStatuses(tenantIssuedOrInactiveCerts, tenantFailedOrTimedOutCerts, (Continuation<? super Unit>)$continuation);
                if (v16 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl328
            }
            case 13: {
                cloudfrontCertArn = (String)$continuation.L$4;
                certArn = (String)$continuation.L$3;
                domainConfig = (DomainConfig)$continuation.L$2;
                albUrl = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v16 = $result;
lbl328:
                // 2 sources

                if (StringsKt.isBlank((CharSequence)certArn) || Intrinsics.areEqual((Object)certArn, (Object)"alb_certificate_arn")) {
                    AWSCertificateManager.logger.info("Agency Certificate ARN is null or blank");
                    return Unit.INSTANCE;
                }
                AWSCertificateManager.logger.info("Agency Certificate ARN is " + certArn);
                certStatus = this.acmManager.getCertStatus(certArn);
                AWSCertificateManager.logger.info("ACM Certificate status is " + certStatus);
                $continuation.L$0 = this;
                $continuation.L$1 = domainConfig;
                $continuation.L$2 = cloudfrontCertArn;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 14;
                v17 = this.checkAgencyDomainCertificate(certStatus, certArn, albUrl, (Continuation<? super Unit>)$continuation);
                if (v17 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl350
            }
            case 14: {
                cloudfrontCertArn = (String)$continuation.L$2;
                domainConfig = (DomainConfig)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v17 = $result;
lbl350:
                // 2 sources

                if (($this$map$iv = (CharSequence)cloudfrontCertArn) == null || $this$map$iv.length() == 0) break;
                cloudfronCertStatus = this.acmManager.getCertStatus(cloudfrontCertArn);
                AWSCertificateManager.logger.info("ACM Cloudfront Certificate status is " + cloudfronCertStatus);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 15;
                v18 = this.checkCloudfrontAgencyDomainCertificate(cloudfronCertStatus, cloudfrontCertArn, domainConfig, (Continuation<? super Unit>)$continuation);
                if (v18 == var27_4) {
                    return var27_4;
                }
                ** GOTO lbl364
            }
            case 15: {
                ResultKt.throwOnFailure((Object)$result);
                v18 = $result;
lbl364:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object publishInfraTelemetry(String status2, String tenantId, String domain, Continuation<? super Unit> $completion) {
        Object object = this.infraTelemetryPublisher.log(new InfraEvent(String.valueOf(Clock.systemUTC().millis()), "tenantACMDomainStatusChange", status2, "TenantId: " + tenantId + ", Domain: " + domain), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object delay(@NotNull Continuation<? super Unit> $completion) {
        Object object = DelayKt.delay-VtjQ1oo((long)DurationKt.toDuration((int)10, (DurationUnit)DurationUnit.SECONDS), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateTenantDomainStatuses(List<TenantCertToStatusMapping> var1_1, List<TenantCertToStatusMapping> var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateTenantDomainStatuses.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSCertificateManager.access$updateTenantDomainStatuses(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = failedOrTimedOutCerts;
                $continuation.label = 1;
                v0 = this.updateTenantDomainForIssuedOrInactiveCerts((List<TenantCertToStatusMapping>)issuedOrInactiveCerts, (Continuation<? super Unit>)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                failedOrTimedOutCerts = (List)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.updateTenantDomainForFailedOrTimedOutCerts(failedOrTimedOutCerts, (Continuation<? super Unit>)$continuation);
                if (v1 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl34
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl34:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateTenantDomainForIssuedOrInactiveCerts(List<TenantCertToStatusMapping> var1_1, Continuation<? super Unit> $completion) {
        block16: {
            if (!($completion instanceof updateTenantDomainForIssuedOrInactiveCerts.1)) ** GOTO lbl-1000
            var15_3 = $completion;
            if ((var15_3.label & -2147483648) != 0) {
                var15_3.label -= -2147483648;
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
                    final /* synthetic */ AWSCertificateManager this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return AWSCertificateManager.access$updateTenantDomainForIssuedOrInactiveCerts(this.this$0, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $this$forEach$iv = (Iterable)issuedOrInactiveCerts;
                    $i$f$forEach = false;
                    var5_8 = $this$forEach$iv.iterator();
lbl15:
                    // 5 sources

                    while (var5_8.hasNext()) {
                        element$iv = var5_8.next();
                        it = (TenantCertToStatusMapping)element$iv;
                        $i$a$-forEach-AWSCertificateManager$updateTenantDomainForIssuedOrInactiveCerts$2 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = var5_8;
                        $continuation.L$2 = it;
                        $continuation.label = 1;
                        v0 = AWSCertificateManager.validateDNSRecords$default(this, it.getCertArn(), null, (Continuation)$continuation, 2, null);
                        if (v0 == var16_5) {
                            return var16_5;
                        }
                        ** GOTO lbl36
                    }
                    break;
                }
                case 1: {
                    $i$f$forEach = false;
                    $i$a$-forEach-AWSCertificateManager$updateTenantDomainForIssuedOrInactiveCerts$2 = false;
                    it = (TenantCertToStatusMapping)$continuation.L$2;
                    var5_8 = (Iterator)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl36:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) ** GOTO lbl15
                    v1 = it.getTenant().getIngressDomains();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getIngressDomains(...)");
                    v2 = CollectionsKt.first((List)v1);
                    Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"first(...)");
                    tenantIngressDomain = (TenantIngressDomain)v2;
                    domainName = this.acmManager.getCertDetail(it.getCertArn()).domainName();
                    previousStatus = tenantIngressDomain.getDomainManageStatus();
                    if (Intrinsics.areEqual((Object)previousStatus, (Object)"CERTIFICATE_BOUND_TO_LB")) ** GOTO lbl15
                    Intrinsics.checkNotNull((Object)domainName);
                    if (!this.isCertAttachedToLB(domainName)) break;
                    tenantIngressDomain.setDomainManageStatus("CERTIFICATE_BOUND_TO_LB");
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.L$2 = it;
                    $continuation.L$3 = previousStatus;
                    $continuation.L$4 = tenantIngressDomain;
                    $continuation.label = 2;
                    v3 = this.domainHelper.getOptimalAndFallbackDomain(it.getTenant(), (Continuation)$continuation);
                    if (v3 == var16_5) {
                        return var16_5;
                    }
                    ** GOTO lbl69
                }
                case 2: {
                    $i$f$forEach = false;
                    $i$a$-forEach-AWSCertificateManager$updateTenantDomainForIssuedOrInactiveCerts$2 = false;
                    tenantIngressDomain = (TenantIngressDomain)$continuation.L$4;
                    previousStatus = (String)$continuation.L$3;
                    it = (TenantCertToStatusMapping)$continuation.L$2;
                    var5_8 = (Iterator)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl69:
                    // 2 sources

                    optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v3;
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.L$2 = it;
                    $continuation.L$3 = previousStatus;
                    $continuation.L$4 = tenantIngressDomain;
                    $continuation.label = 3;
                    v4 = this.openBridgeClientDomainService.updateOB(new UpdateOBModel(it.getTenant(), this.clusterMetadata.getInstanceId(), optimalAndFallbackDomain.getOptimalDomain()).setFallbackDomain(optimalAndFallbackDomain.getFallbackDomain()), (Continuation)$continuation);
                    if (v4 == var16_5) {
                        return var16_5;
                    }
                    ** GOTO lbl90
                }
                case 3: {
                    $i$f$forEach = false;
                    $i$a$-forEach-AWSCertificateManager$updateTenantDomainForIssuedOrInactiveCerts$2 = false;
                    tenantIngressDomain = (TenantIngressDomain)$continuation.L$4;
                    previousStatus = (String)$continuation.L$3;
                    it = (TenantCertToStatusMapping)$continuation.L$2;
                    var5_8 = (Iterator)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl90:
                    // 2 sources

                    changedStatus = "CERTIFICATE_BOUND_TO_LB";
                    break block16;
                }
            }
            tenantIngressDomain.setDomainManageStatus("CERTIFICATE_ISSUED");
            changedStatus = "CERTIFICATE_ISSUED";
        }
        if (!Intrinsics.areEqual((Object)previousStatus, (Object)changedStatus)) {
            var13_16 = it.getTenant().getId();
            Intrinsics.checkNotNullExpressionValue((Object)var13_16, (String)"getId(...)");
            v5 = var13_16;
            var13_16 = tenantIngressDomain.getIngressDomain();
            Intrinsics.checkNotNullExpressionValue((Object)var13_16, (String)"getIngressDomain(...)");
            $continuation.L$0 = this;
            $continuation.L$1 = var5_8;
            $continuation.L$2 = it;
            $continuation.L$3 = null;
            $continuation.L$4 = null;
            $continuation.label = 4;
            v6 = this.publishInfraTelemetry(changedStatus, v5, var13_16, (Continuation<? super Unit>)$continuation);
            if (v6 == var16_5) {
                return var16_5;
            }
        }
        ** GOTO lbl119
        {
            case 4: {
                $i$f$forEach = false;
                $i$a$-forEach-AWSCertificateManager$updateTenantDomainForIssuedOrInactiveCerts$2 = false;
                it = (TenantCertToStatusMapping)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl119:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 5;
                v7 = this.tenantDbDao.saveOrUpdate((Object)it.getTenant(), (Continuation)$continuation);
                if (v7 != var16_5) ** GOTO lbl15
                return var16_5;
            }
            case 5: {
                $i$f$forEach = false;
                $i$a$-forEach-AWSCertificateManager$updateTenantDomainForIssuedOrInactiveCerts$2 = false;
                var5_8 = (Iterator)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
                ** GOTO lbl15
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final boolean isCertAttachedToLB(String domainName) {
        boolean bl;
        URL url = this.getURL(domainName);
        HttpURLConnection connection = null;
        try {
            URLConnection uRLConnection = url.openConnection();
            Intrinsics.checkNotNull((Object)uRLConnection, (String)"null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
            connection = (HttpsURLConnection)uRLConnection;
            connection.connect();
            bl = true;
            connection.disconnect();
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)new Function0<Object>(domainName){
                final /* synthetic */ String $domainName;
                {
                    this.$domainName = $domainName;
                    super(0);
                }

                public final Object invoke() {
                    return "Certificate for domain " + this.$domainName + " is not attached to the load balancer.";
                }
            });
            bl = false;
        }
        finally {
            HttpURLConnection httpURLConnection = connection;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
        return bl;
    }

    @NotNull
    public final URL getURL(@NotNull String domainName) {
        Intrinsics.checkNotNullParameter((Object)domainName, (String)"domainName");
        URL uRL = new URI("https://" + domainName).toURL();
        Intrinsics.checkNotNullExpressionValue((Object)uRL, (String)"toURL(...)");
        return uRL;
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateTenantDomainForFailedOrTimedOutCerts(List<TenantCertToStatusMapping> var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateTenantDomainForFailedOrTimedOutCerts.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSCertificateManager.access$updateTenantDomainForFailedOrTimedOutCerts(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$forEach$iv = (Iterable)failedOrTimedOutCerts;
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl15:
                // 3 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    it = (TenantCertToStatusMapping)element$iv;
                    $i$a$-forEach-AWSCertificateManager$updateTenantDomainForFailedOrTimedOutCerts$2 = false;
                    certificateDetail = this.acmManager.getCertDetail(it.getCertArn());
                    if (it.getStatus() == CertificateStatus.FAILED) {
                        AWSCertificateManager.logger.warn((Function0)new Function0<Object>(it, certificateDetail){
                            final /* synthetic */ TenantCertToStatusMapping $it;
                            final /* synthetic */ CertificateDetail $certificateDetail;
                            {
                                this.$it = $it;
                                this.$certificateDetail = $certificateDetail;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Certificate " + this.$it.getCertArn() + " failed due to " + this.$certificateDetail.failureReason();
                            }
                        });
                    }
                    var10_13 = certificateDetail.domainName();
                    Intrinsics.checkNotNullExpressionValue((Object)var10_13, (String)"domainName(...)");
                    domainName = var10_13;
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.L$2 = it;
                    $continuation.label = 1;
                    v0 = this.acmManager.createCertificate(domainName, (Continuation)$continuation);
                    if (v0 == var15_5) {
                        return var15_5;
                    }
                    ** GOTO lbl42
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-AWSCertificateManager$updateTenantDomainForFailedOrTimedOutCerts$2 = false;
                it = (TenantCertToStatusMapping)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl42:
                // 2 sources

                if (Intrinsics.areEqual((Object)(latestCertArn = (String)v0), (Object)it.getCertArn())) ** GOTO lbl15
                v1 = it.getTenant().getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getIngressDomains(...)");
                v2 = CollectionsKt.first((List)v1);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"first(...)");
                tenantIngressDomain = (TenantIngressDomain)v2;
                tenantIngressDomain.setCertificateIdentifier(latestCertArn);
                tenantIngressDomain.setDomainManageStatus("DOMAIN_SELECTED");
                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = it;
                $continuation.label = 2;
                v3 = this.tenantDbDao.saveOrUpdate((Object)it.getTenant(), (Continuation)$continuation);
                if (v3 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl66
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-AWSCertificateManager$updateTenantDomainForFailedOrTimedOutCerts$2 = false;
                it = (TenantCertToStatusMapping)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl66:
                // 2 sources

                this.acmManager.deleteCertificate(it.getCertArn());
                ** GOTO lbl15
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object getTenants(@NotNull Continuation<? super List<? extends Tenant>> $completion) {
        if (!($completion instanceof getTenants.1)) ** GOTO lbl-1000
        var13_2 = $completion;
        if ((var13_2.label & -2147483648) != 0) {
            var13_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenants((Continuation<? super List<? extends Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v0 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                $this$filter$iv = (Iterable)v0;
                $i$f$filter = false;
                var4_7 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (Tenant)element$iv$iv;
                    $i$a$-filter-AWSCertificateManager$getTenants$2 = false;
                    var11_14 = it.getIngressDomains();
                    if (!((var11_14 == null || var11_14.isEmpty() != false) == false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = (List)destination$iv$iv;
                $i$f$filter = false;
                $this$filterTo$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (Tenant)element$iv$iv;
                    $i$a$-filter-AWSCertificateManager$getTenants$3 = false;
                    v1 = it.getIngressDomains();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getIngressDomains(...)");
                    v2 /* !! */  = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v1);
                    if (v2 /* !! */  != null && (v2 /* !! */  = (var11_14 = v2 /* !! */ .getCertificateIdentifier())) != null) {
                        Intrinsics.checkNotNull((Object)v2 /* !! */ );
                        v3 = !StringsKt.isBlank((CharSequence)((CharSequence)var11_14));
                    } else {
                        v3 = false;
                    }
                    if (!v3) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                return (List)destination$iv$iv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void addTagToSelfSignedCertificate() {
        try {
            String commaSeparatedCertARNs = this.albManager.getCommaSeparatedCertArns();
            String[] stringArray = new String[]{","};
            String defaultCertARN = (String)StringsKt.split$default((CharSequence)commaSeparatedCertARNs, (String[])stringArray, (boolean)false, (int)0, (int)6, null).get(0);
            this.acmManager.addTag(defaultCertARN);
        }
        catch (Exception e) {
            logger.warn((Throwable)e, (Function0)addTagToSelfSignedCertificate.1.INSTANCE);
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object recordCertificateDetail(@NotNull Continuation<? super Unit> $completion) {
        block16: {
            block15: {
                if (!($completion instanceof recordCertificateDetail.1)) ** GOTO lbl-1000
                var6_2 = $completion;
                if ((var6_2.label & -2147483648) != 0) {
                    var6_2.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        Object L$0;
                        Object L$1;
                        /* synthetic */ Object result;
                        final /* synthetic */ AWSCertificateManager this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.recordCertificateDetail((Continuation<? super Unit>)((Continuation)this));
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
                        v0 = this.getCertArn((Continuation<? super String>)$continuation);
                        if (v0 == var7_4) {
                            return var7_4;
                        }
                        ** GOTO lbl22
                    }
                    case 1: {
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl22:
                        // 2 sources

                        if (StringsKt.isBlank((CharSequence)(certArn = (String)v0)) || Intrinsics.areEqual((Object)certArn, (Object)"alb_certificate_arn")) {
                            AWSCertificateManager.logger.info("Certificate ARN is null or blank");
                            return Unit.INSTANCE;
                        }
                        AWSCertificateManager.logger.info("Certificate ARN is " + certArn);
                        certDetail = this.acmManager.getCertDetail(certArn);
                        if (certDetail.renewalEligibility() == null) break;
                        $i$a$-let-AWSCertificateManager$recordCertificateDetail$2 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = certDetail;
                        $continuation.label = 2;
                        v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Function1)new Function1<CertificateConfig, CertificateConfig>(certDetail){
                            final /* synthetic */ CertificateDetail $certDetail;
                            {
                                this.$certDetail = $certDetail;
                                super(1);
                            }

                            public final CertificateConfig invoke(CertificateConfig it) {
                                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                                String string = this.$certDetail.renewalEligibility().toString();
                                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
                                return CertificateConfig.copy$default((CertificateConfig)it, null, null, (String)string, (long)0L, (long)0L, null, (int)59, null);
                            }
                        }, (Continuation)$continuation);
                        if (v1 == var7_4) {
                            return var7_4;
                        }
                        ** GOTO lbl43
                    }
                    case 2: {
                        $i$a$-let-AWSCertificateManager$recordCertificateDetail$2 = false;
                        certDetail = (CertificateDetail)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl43:
                        // 2 sources

                        Boxing.boxBoolean((boolean)((Boolean)v1));
                        break;
                    }
                }
                if (certDetail.issuedAt() == null) break block15;
                $i$a$-let-AWSCertificateManager$recordCertificateDetail$3 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = certDetail;
                $continuation.label = 3;
                v2 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Function1)new Function1<CertificateConfig, CertificateConfig>(certDetail){
                    final /* synthetic */ CertificateDetail $certDetail;
                    {
                        this.$certDetail = $certDetail;
                        super(1);
                    }

                    public final CertificateConfig invoke(CertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CertificateConfig.copy$default((CertificateConfig)it, null, null, null, (long)this.$certDetail.issuedAt().toEpochMilli(), (long)0L, null, (int)55, null);
                    }
                }, (Continuation)$continuation);
                if (v2 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl65
                {
                    case 3: {
                        $i$a$-let-AWSCertificateManager$recordCertificateDetail$3 = false;
                        certDetail = (CertificateDetail)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl65:
                        // 2 sources

                        Boxing.boxBoolean((boolean)((Boolean)v2));
                    }
                }
            }
            if (certDetail.notAfter() == null) break block16;
            $i$a$-let-AWSCertificateManager$recordCertificateDetail$4 = false;
            $continuation.L$0 = null;
            $continuation.L$1 = null;
            $continuation.label = 4;
            v3 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Function1)new Function1<CertificateConfig, CertificateConfig>(certDetail){
                final /* synthetic */ CertificateDetail $certDetail;
                {
                    this.$certDetail = $certDetail;
                    super(1);
                }

                public final CertificateConfig invoke(CertificateConfig it) {
                    Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                    return CertificateConfig.copy$default((CertificateConfig)it, null, null, null, (long)0L, (long)this.$certDetail.notAfter().toEpochMilli(), null, (int)47, null);
                }
            }, (Continuation)$continuation);
            if (v3 == var7_4) {
                return var7_4;
            }
            ** GOTO lbl83
            {
                case 4: {
                    $i$a$-let-AWSCertificateManager$recordCertificateDetail$4 = false;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl83:
                    // 2 sources

                    Boxing.boxBoolean((boolean)((Boolean)v3));
                }
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getCertArn(Continuation<? super String> $completion) {
        if (!($completion instanceof getCertArn.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSCertificateManager.access$getCertArn(this.this$0, (Continuation)this);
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

    /*
     * Unable to fully structure code
     */
    private final Object getCloudfrontCertArn(Continuation<? super String> $completion) {
        if (!($completion instanceof getCloudfrontCertArn.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSCertificateManager.access$getCloudfrontCertArn(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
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

                return ((CloudfrontCertificateConfig)v0).getCertificateARN();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getPrimaryDomainName(Continuation<? super String> $completion) {
        if (!($completion instanceof getPrimaryDomainName.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSCertificateManager.access$getPrimaryDomainName(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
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

                return ((DomainConfig)v0).getPrimaryDomainName();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object validateDNSRecords(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof validateDNSRecords.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.validateDNSRecords(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.validateDNSRecordsInternal((String)certArn, (String)wildcardPrefix, (Continuation<? super Boolean>)$continuation);
                ** if (v0 != var8_6) goto lbl18
lbl17:
                // 1 sources

                return var8_6;
lbl18:
                // 1 sources

                ** GOTO lbl24
            }
            case 1: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    var4_7 = (Boolean)v0;
                }
                catch (Throwable e) {
                    e.printStackTrace();
                    AWSCertificateManager.logger.warn("Error while validating the DNS records: " + Unit.INSTANCE);
                    var4_7 = false;
                }
                return Boxing.boxBoolean((boolean)(var4_7 != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object validateDNSRecords$default(AWSCertificateManager aWSCertificateManager, String string, String string2, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            string2 = "";
        }
        return aWSCertificateManager.validateDNSRecords(string, string2, (Continuation<? super Boolean>)continuation);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object validateDNSRecordsInternal(String var1_1, String var2_2, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof validateDNSRecordsInternal.1)) ** GOTO lbl-1000
        var16_4 = $completion;
        if ((var16_4.label & -2147483648) != 0) {
            var16_4.label -= -2147483648;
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
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSCertificateManager.access$validateDNSRecordsInternal(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                certDetail = this.acmManager.getCertDetail((String)certArn);
                domainName = certDetail.domainName();
                if (((CharSequence)wildcardPrefix).length() > 0) {
                    domainName = (String)wildcardPrefix + "." + (String)domainName;
                }
                if ((v0 /* !! */  = (certRecord = (v1 = certDetail.domainValidationOptions()) != null && (v1 = (DomainValidation)CollectionsKt.firstOrNull((List)v1)) != null ? v1.resourceRecord() : null)) == null || (v0 /* !! */  = v0 /* !! */ .name()) == null || (v0 /* !! */  = StringsKt.dropLast((String)v0 /* !! */ , (int)1)) == null) {
                    v0 /* !! */  = cNameName = "";
                }
                if ((v2 /* !! */  = certRecord) == null || (v2 /* !! */  = v2 /* !! */ .value()) == null || (v2 /* !! */  = StringsKt.dropLast((String)v2 /* !! */ , (int)1)) == null) {
                    v2 /* !! */  = "";
                }
                cNameValue = v2 /* !! */ ;
                var10_12 = domainName;
                Intrinsics.checkNotNull((Object)var10_12);
                var13_13 = var10_12;
                var12_14 = this.dnsValidator;
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = cNameName;
                $continuation.L$3 = cNameValue;
                $continuation.L$4 = var12_14;
                $continuation.L$5 = var13_13;
                $continuation.label = 1;
                v3 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v3 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl45
            }
            case 1: {
                var13_13 = (String)$continuation.L$5;
                var12_14 = (DNSValidator)$continuation.L$4;
                cNameValue = (String)$continuation.L$3;
                cNameName = (String)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl45:
                // 2 sources

                var14_15 = v3;
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = cNameName;
                $continuation.L$3 = cNameValue;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 2;
                v4 = var12_14.cNameValidation((String)var13_13, ((CertificateConfig)var14_15).getAlbUrl(), (Continuation)$continuation);
                if (v4 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl64
            }
            case 2: {
                cNameValue = (String)$continuation.L$3;
                cNameName = (String)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl64:
                // 2 sources

                lbValidationResult = (DNSValidator.CnameStatus)v4;
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = lbValidationResult;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v5 = this.dnsValidator.cNameValidation(cNameName, cNameValue, (Continuation)$continuation);
                if (v5 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl80
            }
            case 3: {
                lbValidationResult = (DNSValidator.CnameStatus)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl80:
                // 2 sources

                if ((ownershipValidationResult = (DNSValidator.CnameStatus)v5) != DNSValidator.CnameStatus.VALIDATED) break;
                if (lbValidationResult == DNSValidator.CnameStatus.VALIDATED) ** GOTO lbl-1000
                var11_17 = domainName;
                Intrinsics.checkNotNull((Object)var11_17);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v6 = this.validateConnectionToInstance((String)var11_17, (Continuation<? super Boolean>)$continuation);
                if (v6 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl95
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl95:
                // 2 sources

                if (((Boolean)v6).booleanValue()) lbl-1000:
                // 2 sources

                {
                    v7 = true;
                } else {
                    v7 = false;
                }
                return Boxing.boxBoolean((boolean)v7);
            }
        }
        return Boxing.boxBoolean((boolean)false);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object validateDNSRecordsInternal$default(AWSCertificateManager aWSCertificateManager, String string, String string2, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            string2 = "";
        }
        return aWSCertificateManager.validateDNSRecordsInternal(string, string2, (Continuation<? super Boolean>)continuation);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object validateCloudfrontDNSRecordsInternal(String var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof validateCloudfrontDNSRecordsInternal.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSCertificateManager.access$validateCloudfrontDNSRecordsInternal(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                certArn = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                hubPrimaryDomainName = ((DomainConfig)v0).getHubPrimaryDomainName();
                certDetail = this.acmManager.getCertDetail(certArn);
                v1 = certDetail.domainValidationOptions();
                certRecord = v1 != null && (v1 = (DomainValidation)CollectionsKt.firstOrNull((List)v1)) != null ? v1.resourceRecord() : null;
                v2 /* !! */  = certRecord;
                if (v2 /* !! */  == null || (v2 /* !! */  = v2 /* !! */ .name()) == null || (v2 /* !! */  = StringsKt.dropLast((String)v2 /* !! */ , (int)1)) == null) {
                    v2 /* !! */  = cNameName = "";
                }
                if ((v3 /* !! */  = certRecord) == null || (v3 /* !! */  = v3 /* !! */ .value()) == null || (v3 /* !! */  = StringsKt.dropLast((String)v3 /* !! */ , (int)1)) == null) {
                    v3 /* !! */  = "";
                }
                cNameValue = v3 /* !! */ ;
                $continuation.L$0 = this;
                $continuation.L$1 = hubPrimaryDomainName;
                $continuation.L$2 = cNameName;
                $continuation.L$3 = cNameValue;
                $continuation.label = 2;
                v4 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v4 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl50
            }
            case 2: {
                cNameValue = (String)$continuation.L$3;
                cNameName = (String)$continuation.L$2;
                hubPrimaryDomainName = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl50:
                // 2 sources

                cloudfrontDomain = ((DomainConfig)v4).getFallbackDomainName();
                $continuation.L$0 = this;
                $continuation.L$1 = cNameName;
                $continuation.L$2 = cNameValue;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v5 = this.dnsValidator.cNameValidation((String)var3_6, cloudfrontDomain, (Continuation)$continuation);
                if (v5 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl66
            }
            case 3: {
                cNameValue = (String)$continuation.L$2;
                cNameName = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl66:
                // 2 sources

                lbValidationResult = (DNSValidator.CnameStatus)v5;
                $continuation.L$0 = lbValidationResult;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v6 = this.dnsValidator.cNameValidation(cNameName, cNameValue, (Continuation)$continuation);
                if (v6 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl79
            }
            case 4: {
                lbValidationResult = (DNSValidator.CnameStatus)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl79:
                // 2 sources

                return Boxing.boxBoolean((boolean)((ownershipValidationResult = (DNSValidator.CnameStatus)v6) == DNSValidator.CnameStatus.VALIDATED && lbValidationResult == DNSValidator.CnameStatus.VALIDATED));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object validateConnectionToInstance(String var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof validateConnectionToInstance.1)) ** GOTO lbl-1000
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
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSCertificateManager.access$validateConnectionToInstance(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.webClient.getAbs("https://" + primaryDomain + "/hub/health").send();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"send(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = primaryDomain;
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)$continuation);
                ** if (v1 != var8_5) goto lbl22
lbl21:
                // 1 sources

                return var8_5;
lbl22:
                // 1 sources

                ** GOTO lbl30
            }
            case 1: {
                primaryDomain = (String)$continuation.L$1;
                this = (AWSCertificateManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl30:
                    // 2 sources

                    if ((response = (HttpResponse)v1).statusCode() != 200) {
                        statusCode = response.statusCode();
                        message = response.statusMessage();
                        AWSCertificateManager.logger.warn("Failed to validate the instance, got status code: " + statusCode + " | message: " + message);
                        return Boxing.boxBoolean((boolean)false);
                    }
                    instanceId = response.bodyAsJsonObject().getJsonArray("checks").getJsonObject(1).getJsonObject("data").getString("instance_id");
                    return Boxing.boxBoolean((boolean)Intrinsics.areEqual((Object)instanceId, (Object)this.clusterMetadata.getInstanceId()));
                }
                catch (Exception e) {
                    AWSCertificateManager.logger.error((Throwable)e, (Function0)new Function0<Object>(primaryDomain){
                        final /* synthetic */ String $primaryDomain;
                        {
                            this.$primaryDomain = $primaryDomain;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to validate the instance id, primary_domain=" + this.$primaryDomain;
                        }
                    });
                    return Boxing.boxBoolean((boolean)false);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object restoreDomainRelatedConfigToDefault(Continuation<? super Unit> $completion) {
        if (!($completion instanceof restoreDomainRelatedConfigToDefault.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSCertificateManager.access$restoreDomainRelatedConfigToDefault(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Function1)restoreDomainRelatedConfigToDefault.2.INSTANCE, (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)restoreDomainRelatedConfigToDefault.3.INSTANCE, (Continuation)$continuation);
                if (v1 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl31
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl31:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object restoreCloudfrontDomainRelatedConfigToDefault(Continuation<? super Unit> $completion) {
        if (!($completion instanceof restoreCloudfrontDomainRelatedConfigToDefault.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSCertificateManager.access$restoreCloudfrontDomainRelatedConfigToDefault(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Function1)restoreCloudfrontDomainRelatedConfigToDefault.2.INSTANCE, (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)restoreCloudfrontDomainRelatedConfigToDefault.3.INSTANCE, (Continuation)$continuation);
                if (v1 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl31
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl31:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object checkAgencyDomainCertificate(CertificateStatus var1_1, String var2_2, String var3_3, Continuation<? super Unit> $completion) {
        block40: {
            block39: {
                if (!($completion instanceof checkAgencyDomainCertificate.1)) ** GOTO lbl-1000
                var20_5 = $completion;
                if ((var20_5.label & -2147483648) != 0) {
                    var20_5.label -= -2147483648;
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
                        final /* synthetic */ AWSCertificateManager this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return AWSCertificateManager.access$checkAgencyDomainCertificate(this.this$0, null, null, null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var21_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $continuation.L$0 = this;
                        $continuation.L$1 = certStatus;
                        $continuation.L$2 = certArn;
                        $continuation.L$3 = albUrl;
                        $continuation.label = 1;
                        v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                        if (v0 == var21_7) {
                            return var21_7;
                        }
                        ** GOTO lbl28
                    }
                    case 1: {
                        albUrl = (String)$continuation.L$3;
                        certArn = (String)$continuation.L$2;
                        certStatus = (CertificateStatus)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl28:
                        // 2 sources

                        domainConfig = (DomainConfig)v0;
                        $continuation.L$0 = this;
                        $continuation.L$1 = certStatus;
                        $continuation.L$2 = certArn;
                        $continuation.L$3 = albUrl;
                        $continuation.L$4 = domainConfig;
                        $continuation.label = 2;
                        v1 = this.getAgencyDomain((Continuation<? super String>)$continuation);
                        if (v1 == var21_7) {
                            return var21_7;
                        }
                        ** GOTO lbl47
                    }
                    case 2: {
                        domainConfig = (DomainConfig)$continuation.L$4;
                        albUrl = (String)$continuation.L$3;
                        certArn = (String)$continuation.L$2;
                        certStatus = (CertificateStatus)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl47:
                        // 2 sources

                        agencyDomain = (String)v1;
                        if (certStatus != CertificateStatus.ISSUED && certStatus != CertificateStatus.INACTIVE) break block39;
                        $continuation.L$0 = this;
                        $continuation.L$1 = certArn;
                        $continuation.L$2 = albUrl;
                        $continuation.L$3 = domainConfig;
                        $continuation.L$4 = null;
                        $continuation.label = 3;
                        v2 = this.validateConnectionToInstance(agencyDomain, (Continuation<? super Boolean>)$continuation);
                        if (v2 == var21_7) {
                            return var21_7;
                        }
                        ** GOTO lbl66
                    }
                    case 3: {
                        domainConfig = (DomainConfig)$continuation.L$3;
                        albUrl = (String)$continuation.L$2;
                        certArn = (String)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl66:
                        // 2 sources

                        if (!((Boolean)v2).booleanValue()) break;
                        var7_10 = new DomainManageStatusTypeDTO[]{DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB, DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW};
                        if (!CollectionsKt.contains((Iterable)CollectionsKt.listOf((Object[])var7_10), (Object)DomainManageStatusTypeDTO.Companion.from(domainConfig.getDomainManageStatus()))) {
                            $continuation.L$0 = this;
                            $continuation.L$1 = certArn;
                            $continuation.L$2 = albUrl;
                            $continuation.L$3 = domainConfig;
                            $continuation.label = 4;
                            v3 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)checkAgencyDomainCertificate.2.INSTANCE, (Continuation)$continuation);
                            if (v3 == var21_7) {
                                return var21_7;
                            }
                        }
                        ** GOTO lbl102
                    }
                    case 4: {
                        domainConfig = (DomainConfig)$continuation.L$3;
                        albUrl = (String)$continuation.L$2;
                        certArn = (String)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
                        ** GOTO lbl102
                    }
                }
                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.L$2 = albUrl;
                $continuation.L$3 = domainConfig;
                $continuation.label = 5;
                v4 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)checkAgencyDomainCertificate.3.INSTANCE, (Continuation)$continuation);
                if (v4 == var21_7) {
                    return var21_7;
                }
                ** GOTO lbl102
                {
                    case 5: {
                        domainConfig = (DomainConfig)$continuation.L$3;
                        albUrl = (String)$continuation.L$2;
                        certArn = (String)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl102:
                        // 4 sources

                        $continuation.L$0 = this;
                        $continuation.L$1 = certArn;
                        $continuation.L$2 = albUrl;
                        $continuation.L$3 = domainConfig;
                        $continuation.label = 6;
                        v5 = this.delay((Continuation<? super Unit>)$continuation);
                        if (v5 == var21_7) {
                            return var21_7;
                        }
                        ** GOTO lbl118
                    }
                    case 6: {
                        domainConfig = (DomainConfig)$continuation.L$3;
                        albUrl = (String)$continuation.L$2;
                        certArn = (String)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl118:
                        // 2 sources

                        $continuation.L$0 = this;
                        $continuation.L$1 = certArn;
                        $continuation.L$2 = albUrl;
                        $continuation.L$3 = domainConfig;
                        $continuation.label = 7;
                        v6 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                        if (v6 == var21_7) {
                            return var21_7;
                        }
                        ** GOTO lbl134
                    }
                    case 7: {
                        domainConfig = (DomainConfig)$continuation.L$3;
                        albUrl = (String)$continuation.L$2;
                        certArn = (String)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl134:
                        // 2 sources

                        newCertificateStatus = ((DomainConfig)v6).getDomainManageStatus();
                        if (!this.albManager.isAssociatedCert(albUrl, certArn) || DomainManageStatusTypeDTO.Companion.from(newCertificateStatus) != DomainManageStatusTypeDTO.CERTIFICATE_ISSUED) break;
                        $continuation.L$0 = this;
                        $continuation.L$1 = domainConfig;
                        $continuation.L$2 = null;
                        $continuation.L$3 = null;
                        $continuation.label = 8;
                        v7 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)checkAgencyDomainCertificate.4.INSTANCE, (Continuation)$continuation);
                        if (v7 == var21_7) {
                            return var21_7;
                        }
                        ** GOTO lbl150
                    }
                    case 8: {
                        domainConfig = (DomainConfig)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl150:
                        // 2 sources

                        $continuation.L$0 = this;
                        $continuation.L$1 = domainConfig;
                        $continuation.label = 9;
                        v8 = this.tenantDbDao.getAll((Continuation)$continuation);
                        if (v8 == var21_7) {
                            return var21_7;
                        }
                        ** GOTO lbl162
                    }
                    case 9: {
                        domainConfig = (DomainConfig)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
lbl162:
                        // 2 sources

                        $this$filter$iv = (Iterable)v8;
                        $i$f$filter = false;
                        var11_15 = $this$filter$iv;
                        destination$iv$iv = new ArrayList<E>();
                        $i$f$filterTo = false;
                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                            it = (Tenant)element$iv$iv;
                            $i$a$-filter-AWSCertificateManager$checkAgencyDomainCertificate$tenantList$1 = false;
                            if (!this.isTenantUsing3PDomain(domainConfig.getDomainSetUpOption(), it)) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        tenantList = (List)destination$iv$iv;
                        AWSCertificateManager.logger.info((Function0)checkAgencyDomainCertificate.5.INSTANCE);
                        if (!Intrinsics.areEqual((Object)domainConfig.getDomainSetUpOption(), (Object)"ACM")) ** GOTO lbl179
                        v9 = domainConfig.getPrimaryDomainName();
                        ** GOTO lbl192
lbl179:
                        // 1 sources

                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantList;
                        $continuation.label = 10;
                        v10 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                        if (v10 == var21_7) {
                            return var21_7;
                        }
                        ** GOTO lbl191
                    }
                    case 10: {
                        tenantList = (List)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl191:
                        // 2 sources

                        v9 = ((CloudflareConfig)v10).getDomain();
lbl192:
                        // 2 sources

                        domain = v9;
                        $this$forEach$iv = tenantList;
                        $i$f$forEach = false;
                        var12_17 = $this$forEach$iv.iterator();
lbl196:
                        // 2 sources

                        while (var12_17.hasNext()) {
                            element$iv = var12_17.next();
                            tenant = (Tenant)element$iv;
                            $i$a$-forEach-AWSCertificateManager$checkAgencyDomainCertificate$6 = false;
                            var16_23 = new UpdateOBModel(tenant, this.clusterMetadata.getInstanceId(), domain);
                            var17_25 = this.openBridgeClientDomainService;
                            $continuation.L$0 = this;
                            $continuation.L$1 = domain;
                            $continuation.L$2 = var12_17;
                            $continuation.L$3 = tenant;
                            $continuation.L$4 = var16_23;
                            $continuation.L$5 = var17_25;
                            $continuation.label = 11;
                            v11 = this.domainHelper.getFallbackHostDomain((Continuation)$continuation);
                            if (v11 == var21_7) {
                                return var21_7;
                            }
                            ** GOTO lbl225
                        }
                        break;
                    }
                    case 11: {
                        $i$f$forEach = false;
                        $i$a$-forEach-AWSCertificateManager$checkAgencyDomainCertificate$6 = false;
                        var17_25 = (OpenBridgeClientDomainService)$continuation.L$5;
                        var16_23 = (UpdateOBModel)$continuation.L$4;
                        tenant = (Tenant)$continuation.L$3;
                        var12_17 = (Iterator)$continuation.L$2;
                        domain = (String)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v11 = $result;
lbl225:
                        // 2 sources

                        var18_28 = v11;
                        $continuation.L$0 = this;
                        $continuation.L$1 = domain;
                        $continuation.L$2 = var12_17;
                        $continuation.L$3 = tenant;
                        $continuation.L$4 = null;
                        $continuation.L$5 = null;
                        $continuation.label = 12;
                        v12 = var17_25.updateOB(var16_23.setFallbackDomain((String)var18_28), (Continuation)$continuation);
                        if (v12 == var21_7) {
                            return var21_7;
                        }
                        ** GOTO lbl246
                    }
                    case 12: {
                        $i$f$forEach = false;
                        $i$a$-forEach-AWSCertificateManager$checkAgencyDomainCertificate$6 = false;
                        tenant = (Tenant)$continuation.L$3;
                        var12_17 = (Iterator<T>)$continuation.L$2;
                        domain = (String)$continuation.L$1;
                        this = (AWSCertificateManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v12 = $result;
lbl246:
                        // 2 sources

                        AWSCertificateManager.logger.info((Function0)new Function0<Object>(tenant){
                            final /* synthetic */ Tenant $tenant;
                            {
                                this.$tenant = $tenant;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Open bridge config setup updated to use custom domain for tenant " + this.$tenant.getId();
                            }
                        });
                        ** GOTO lbl196
                    }
                }
                return Unit.INSTANCE;
            }
            if (certStatus != CertificateStatus.VALIDATION_TIMED_OUT && certStatus != CertificateStatus.FAILED) break block40;
            if (certStatus == CertificateStatus.FAILED) {
                certificateDetail = this.acmManager.getCertDetail(certArn);
                AWSCertificateManager.logger.warn((Function0)new Function0<Object>(certificateDetail){
                    final /* synthetic */ CertificateDetail $certificateDetail;
                    {
                        this.$certificateDetail = $certificateDetail;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Certificate failed due to " + this.$certificateDetail.failureReason();
                    }
                });
            }
            $continuation.L$0 = this;
            $continuation.L$1 = certArn;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.L$4 = null;
            $continuation.label = 13;
            v13 = this.getPrimaryDomainName((Continuation<? super String>)$continuation);
            if (v13 == var21_7) {
                return var21_7;
            }
            ** GOTO lbl270
            {
                case 13: {
                    certArn = (String)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v13 = $result;
lbl270:
                    // 2 sources

                    primaryDomainName = (String)v13;
                    $continuation.L$0 = this;
                    $continuation.L$1 = certArn;
                    $continuation.label = 14;
                    v14 = this.acmManager.createCertificate(primaryDomainName, (Continuation)$continuation);
                    if (v14 == var21_7) {
                        return var21_7;
                    }
                    ** GOTO lbl283
                }
                case 14: {
                    certArn = (String)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v14 = $result;
lbl283:
                    // 2 sources

                    if (Intrinsics.areEqual((Object)(latestCertArn = (String)v14), (Object)certArn)) ** GOTO lbl297
                    $continuation.L$0 = this;
                    $continuation.L$1 = certArn;
                    $continuation.label = 15;
                    v15 = CertificateBootstrapTask.updateCertificateARN$default(this.certificateBootstrapTask, latestCertArn, null, (Continuation)$continuation, 2, null);
                    if (v15 == var21_7) {
                        return var21_7;
                    }
                    ** GOTO lbl296
                }
                case 15: {
                    certArn = (String)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v15 = $result;
lbl296:
                    // 2 sources

                    this.acmManager.deleteCertificate(certArn);
lbl297:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isTenantUsing3PDomain(String domainSetUpOption, Tenant tenant) {
        Collection collection = tenant.getIngressDomains();
        if (collection == null) return true;
        if (collection.isEmpty()) {
            return true;
        }
        boolean bl = false;
        if (bl) return true;
        if (!Intrinsics.areEqual((Object)domainSetUpOption, (Object)"ACM")) return false;
        List list = tenant.getIngressDomains();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getIngressDomains(...)");
        if (((TenantIngressDomain)CollectionsKt.first((List)list)).getDomainManageStatus() == null) return true;
        List list2 = tenant.getIngressDomains();
        Intrinsics.checkNotNullExpressionValue((Object)list2, (String)"getIngressDomains(...)");
        String string = ((TenantIngressDomain)CollectionsKt.first((List)list2)).getDomainManageStatus();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getDomainManageStatus(...)");
        if (DomainManageStatusTypeDTO.Companion.from(string) == DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB) return false;
        return true;
    }

    /*
     * Unable to fully structure code
     */
    private final Object checkCloudfrontAgencyDomainCertificate(CertificateStatus var1_1, String var2_2, DomainConfig var3_3, Continuation<? super Unit> $completion) {
        block31: {
            if (!($completion instanceof checkCloudfrontAgencyDomainCertificate.1)) ** GOTO lbl-1000
            var9_5 = $completion;
            if ((var9_5.label & -2147483648) != 0) {
                var9_5.label -= -2147483648;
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
                    final /* synthetic */ AWSCertificateManager this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return AWSCertificateManager.access$checkCloudfrontAgencyDomainCertificate(this.this$0, null, null, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    if (cloudfrontCertStatus != CertificateStatus.ISSUED && cloudfrontCertStatus != CertificateStatus.INACTIVE) break;
                    $continuation.L$0 = this;
                    $continuation.L$1 = cloudfrontCertArn;
                    $continuation.L$2 = domainConfig;
                    $continuation.label = 1;
                    v0 = this.validateCloudfrontDNSRecordsInternal(cloudfrontCertArn, (Continuation<? super Boolean>)$continuation);
                    if (v0 == var10_7) {
                        return var10_7;
                    }
                    ** GOTO lbl27
                }
                case 1: {
                    domainConfig = (DomainConfig)$continuation.L$2;
                    cloudfrontCertArn = (String)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl27:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) break;
                    var5_8 = new DomainManageStatusTypeDTO[]{DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB, DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW};
                    if (!CollectionsKt.contains((Iterable)CollectionsKt.listOf((Object[])var5_8), (Object)DomainManageStatusTypeDTO.Companion.from(domainConfig.getCloudfrontDomainManageStatus()))) {
                        $continuation.L$0 = this;
                        $continuation.L$1 = cloudfrontCertArn;
                        $continuation.L$2 = domainConfig;
                        $continuation.label = 2;
                        v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)checkCloudfrontAgencyDomainCertificate.2.INSTANCE, (Continuation)$continuation);
                        if (v1 == var10_7) {
                            return var10_7;
                        }
                    }
                    ** GOTO lbl59
                }
                case 2: {
                    domainConfig = (DomainConfig)$continuation.L$2;
                    cloudfrontCertArn = (String)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
                    ** GOTO lbl59
                }
            }
            $continuation.L$0 = this;
            $continuation.L$1 = cloudfrontCertArn;
            $continuation.L$2 = domainConfig;
            $continuation.label = 3;
            v2 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)checkCloudfrontAgencyDomainCertificate.3.INSTANCE, (Continuation)$continuation);
            if (v2 == var10_7) {
                return var10_7;
            }
            ** GOTO lbl59
            {
                case 3: {
                    domainConfig = (DomainConfig)$continuation.L$2;
                    cloudfrontCertArn = (String)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl59:
                    // 4 sources

                    $continuation.L$0 = this;
                    $continuation.L$1 = cloudfrontCertArn;
                    $continuation.L$2 = domainConfig;
                    $continuation.label = 4;
                    v3 = this.delay((Continuation<? super Unit>)$continuation);
                    if (v3 == var10_7) {
                        return var10_7;
                    }
                    ** GOTO lbl73
                }
                case 4: {
                    domainConfig = (DomainConfig)$continuation.L$2;
                    cloudfrontCertArn = (String)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl73:
                    // 2 sources

                    cdnDomain = domainConfig.getHubPrimaryDomainName();
                    cloudfrontDomain = domainConfig.getFallbackDomainName();
                    $continuation.L$0 = this;
                    $continuation.L$1 = cloudfrontCertArn;
                    $continuation.L$2 = domainConfig;
                    $continuation.L$3 = cdnDomain;
                    $continuation.L$4 = cloudfrontDomain;
                    $continuation.label = 5;
                    v4 = this.cloudfrontHandler.isCloudfront1pDomainInUse(cdnDomain, cloudfrontDomain, cloudfrontCertArn, (Continuation<? super Boolean>)$continuation);
                    if (v4 == var10_7) {
                        return var10_7;
                    }
                    ** GOTO lbl93
                }
                case 5: {
                    cloudfrontDomain = (String)$continuation.L$4;
                    cdnDomain = (String)$continuation.L$3;
                    domainConfig = (DomainConfig)$continuation.L$2;
                    cloudfrontCertArn = (String)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl93:
                    // 2 sources

                    if (!((Boolean)v4).booleanValue()) break;
                    if (DomainManageStatusTypeDTO.Companion.from(domainConfig.getCloudfrontDomainManageStatus()) == DomainManageStatusTypeDTO.CERTIFICATE_ISSUED) {
                        $continuation.L$0 = null;
                        $continuation.L$1 = null;
                        $continuation.L$2 = null;
                        $continuation.L$3 = null;
                        $continuation.L$4 = null;
                        $continuation.label = 6;
                        v5 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)checkCloudfrontAgencyDomainCertificate.4.INSTANCE, (Continuation)$continuation);
                        if (v5 == var10_7) {
                            return var10_7;
                        }
                    }
                    ** GOTO lbl149
                }
                case 6: {
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
                    ** GOTO lbl149
                }
            }
            $continuation.L$0 = this;
            $continuation.L$1 = cloudfrontCertArn;
            $continuation.L$2 = cdnDomain;
            $continuation.L$3 = cloudfrontDomain;
            $continuation.L$4 = null;
            $continuation.label = 7;
            v6 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)checkCloudfrontAgencyDomainCertificate.5.INSTANCE, (Continuation)$continuation);
            if (v6 == var10_7) {
                return var10_7;
            }
            ** GOTO lbl126
            {
                case 7: {
                    cloudfrontDomain = (String)$continuation.L$3;
                    cdnDomain = (String)$continuation.L$2;
                    cloudfrontCertArn = (String)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v6 = $result;
lbl126:
                    // 2 sources

                    $continuation.L$0 = this;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.label = 8;
                    v7 = this.cloudfrontHandler.associateDomainToCloudfront(cdnDomain, cloudfrontDomain, cloudfrontCertArn, (Continuation<? super Boolean>)$continuation);
                    if (v7 == var10_7) {
                        return var10_7;
                    }
                    ** GOTO lbl139
                }
                case 8: {
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v7 = $result;
lbl139:
                    // 2 sources

                    if (associateDomainResult = ((Boolean)v7).booleanValue()) {
                        $continuation.L$0 = null;
                        $continuation.label = 9;
                        v8 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)checkCloudfrontAgencyDomainCertificate.6.INSTANCE, (Continuation)$continuation);
                        if (v8 == var10_7) {
                            return var10_7;
                        }
                    }
                    ** GOTO lbl149
                }
                case 9: {
                    ResultKt.throwOnFailure((Object)$result);
                    v8 = $result;
lbl149:
                    // 4 sources

                    return Unit.INSTANCE;
                }
            }
            if (cloudfrontCertStatus != CertificateStatus.VALIDATION_TIMED_OUT && cloudfrontCertStatus != CertificateStatus.FAILED) break block31;
            if (cloudfrontCertStatus == CertificateStatus.FAILED) {
                certificateDetail = this.acmManager.getCertDetail(cloudfrontCertArn);
                AWSCertificateManager.logger.warn((Function0)new Function0<Object>(certificateDetail){
                    final /* synthetic */ CertificateDetail $certificateDetail;
                    {
                        this.$certificateDetail = $certificateDetail;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Certificate failed due to " + this.$certificateDetail.failureReason();
                    }
                });
            }
            primaryDomainName = domainConfig.getPrimaryDomainName();
            $continuation.L$0 = this;
            $continuation.L$1 = cloudfrontCertArn;
            $continuation.label = 10;
            v9 = this.acmManager.createCertificateInCloudfrontWithAlternativeDomain(primaryDomainName, "*." + primaryDomainName, (Continuation)$continuation);
            if (v9 == var10_7) {
                return var10_7;
            }
            ** GOTO lbl167
            {
                case 10: {
                    cloudfrontCertArn = (String)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v9 = $result;
lbl167:
                    // 2 sources

                    if (Intrinsics.areEqual((Object)(latestCertArn = (String)v9), (Object)cloudfrontCertArn)) ** GOTO lbl181
                    $continuation.L$0 = this;
                    $continuation.L$1 = cloudfrontCertArn;
                    $continuation.label = 11;
                    v10 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Function1)new Function1<CloudfrontCertificateConfig, CloudfrontCertificateConfig>(latestCertArn){
                        final /* synthetic */ String $latestCertArn;
                        {
                            this.$latestCertArn = $latestCertArn;
                            super(1);
                        }

                        public final CloudfrontCertificateConfig invoke(CloudfrontCertificateConfig it) {
                            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                            return CloudfrontCertificateConfig.copy$default((CloudfrontCertificateConfig)it, (String)this.$latestCertArn, null, null, null, (long)0L, (long)0L, null, (boolean)false, (int)254, null);
                        }
                    }, (Continuation)$continuation);
                    if (v10 == var10_7) {
                        return var10_7;
                    }
                    ** GOTO lbl180
                }
                case 11: {
                    cloudfrontCertArn = (String)$continuation.L$1;
                    this = (AWSCertificateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v10 = $result;
lbl180:
                    // 2 sources

                    this.acmManager.deleteCertificate(cloudfrontCertArn);
lbl181:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAgencyDomain(Continuation<? super String> $completion) {
        if (!($completion instanceof getAgencyDomain.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AWSCertificateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSCertificateManager.access$getAgencyDomain(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AWSCertificateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (((CharSequence)(primaryDomain = (domainConfig = (DomainConfig)v0).getPrimaryDomainName())).length() > 0) {
                    return primaryDomain;
                }
                if (!Intrinsics.areEqual((Object)domainConfig.getDomainSetUpOption(), (Object)"CLOUDFLARE")) break;
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v1 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl34
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl34:
                // 2 sources

                return ((CloudflareConfig)v1).getDomain();
            }
        }
        AWSCertificateManager.logger.error((Function0)getAgencyDomain.2.INSTANCE);
        return primaryDomain;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$publishInfraTelemetry(AWSCertificateManager $this, String status2, String tenantId, String domain, Continuation $completion) {
        return $this.publishInfraTelemetry(status2, tenantId, domain, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$updateTenantDomainStatuses(AWSCertificateManager $this, List issuedOrInactiveCerts, List failedOrTimedOutCerts, Continuation $completion) {
        return $this.updateTenantDomainStatuses(issuedOrInactiveCerts, failedOrTimedOutCerts, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$updateTenantDomainForIssuedOrInactiveCerts(AWSCertificateManager $this, List issuedOrInactiveCerts, Continuation $completion) {
        return $this.updateTenantDomainForIssuedOrInactiveCerts(issuedOrInactiveCerts, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$updateTenantDomainForFailedOrTimedOutCerts(AWSCertificateManager $this, List failedOrTimedOutCerts, Continuation $completion) {
        return $this.updateTenantDomainForFailedOrTimedOutCerts(failedOrTimedOutCerts, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getCertArn(AWSCertificateManager $this, Continuation $completion) {
        return $this.getCertArn((Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$getCloudfrontCertArn(AWSCertificateManager $this, Continuation $completion) {
        return $this.getCloudfrontCertArn((Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$getPrimaryDomainName(AWSCertificateManager $this, Continuation $completion) {
        return $this.getPrimaryDomainName((Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$validateDNSRecordsInternal(AWSCertificateManager $this, String certArn, String wildcardPrefix, Continuation $completion) {
        return $this.validateDNSRecordsInternal(certArn, wildcardPrefix, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$validateCloudfrontDNSRecordsInternal(AWSCertificateManager $this, String certArn, Continuation $completion) {
        return $this.validateCloudfrontDNSRecordsInternal(certArn, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$validateConnectionToInstance(AWSCertificateManager $this, String primaryDomain, Continuation $completion) {
        return $this.validateConnectionToInstance(primaryDomain, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$restoreDomainRelatedConfigToDefault(AWSCertificateManager $this, Continuation $completion) {
        return $this.restoreDomainRelatedConfigToDefault((Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$restoreCloudfrontDomainRelatedConfigToDefault(AWSCertificateManager $this, Continuation $completion) {
        return $this.restoreCloudfrontDomainRelatedConfigToDefault((Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$checkAgencyDomainCertificate(AWSCertificateManager $this, CertificateStatus certStatus, String certArn, String albUrl, Continuation $completion) {
        return $this.checkAgencyDomainCertificate(certStatus, certArn, albUrl, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$checkCloudfrontAgencyDomainCertificate(AWSCertificateManager $this, CertificateStatus cloudfrontCertStatus, String cloudfrontCertArn, DomainConfig domainConfig, Continuation $completion) {
        return $this.checkCloudfrontAgencyDomainCertificate(cloudfrontCertStatus, cloudfrontCertArn, domainConfig, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getAgencyDomain(AWSCertificateManager $this, Continuation $completion) {
        return $this.getAgencyDomain((Continuation<? super String>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager$TenantCertToStatusMapping;", "", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "certArn", "", "status", "Lsoftware/amazon/awssdk/services/acm/model/CertificateStatus;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Lsoftware/amazon/awssdk/services/acm/model/CertificateStatus;)V", "getCertArn", "()Ljava/lang/String;", "getStatus", "()Lsoftware/amazon/awssdk/services/acm/model/CertificateStatus;", "getTenant", "()Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class TenantCertToStatusMapping {
        @NotNull
        private final Tenant tenant;
        @NotNull
        private final String certArn;
        @NotNull
        private final CertificateStatus status;

        public TenantCertToStatusMapping(@NotNull Tenant tenant, @NotNull String certArn, @NotNull CertificateStatus status2) {
            Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
            Intrinsics.checkNotNullParameter((Object)certArn, (String)"certArn");
            Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
            this.tenant = tenant;
            this.certArn = certArn;
            this.status = status2;
        }

        @NotNull
        public final Tenant getTenant() {
            return this.tenant;
        }

        @NotNull
        public final String getCertArn() {
            return this.certArn;
        }

        @NotNull
        public final CertificateStatus getStatus() {
            return this.status;
        }

        @NotNull
        public final Tenant component1() {
            return this.tenant;
        }

        @NotNull
        public final String component2() {
            return this.certArn;
        }

        @NotNull
        public final CertificateStatus component3() {
            return this.status;
        }

        @NotNull
        public final TenantCertToStatusMapping copy(@NotNull Tenant tenant, @NotNull String certArn, @NotNull CertificateStatus status2) {
            Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
            Intrinsics.checkNotNullParameter((Object)certArn, (String)"certArn");
            Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
            return new TenantCertToStatusMapping(tenant, certArn, status2);
        }

        public static /* synthetic */ TenantCertToStatusMapping copy$default(TenantCertToStatusMapping tenantCertToStatusMapping, Tenant tenant, String string, CertificateStatus certificateStatus, int n, Object object) {
            if ((n & 1) != 0) {
                tenant = tenantCertToStatusMapping.tenant;
            }
            if ((n & 2) != 0) {
                string = tenantCertToStatusMapping.certArn;
            }
            if ((n & 4) != 0) {
                certificateStatus = tenantCertToStatusMapping.status;
            }
            return tenantCertToStatusMapping.copy(tenant, string, certificateStatus);
        }

        @NotNull
        public String toString() {
            return "TenantCertToStatusMapping(tenant=" + this.tenant + ", certArn=" + this.certArn + ", status=" + this.status + ")";
        }

        public int hashCode() {
            int result2 = this.tenant.hashCode();
            result2 = result2 * 31 + this.certArn.hashCode();
            result2 = result2 * 31 + this.status.hashCode();
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TenantCertToStatusMapping)) {
                return false;
            }
            TenantCertToStatusMapping tenantCertToStatusMapping = (TenantCertToStatusMapping)other;
            if (!Intrinsics.areEqual((Object)this.tenant, (Object)tenantCertToStatusMapping.tenant)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.certArn, (Object)tenantCertToStatusMapping.certArn)) {
                return false;
            }
            return this.status == tenantCertToStatusMapping.status;
        }
    }
}

