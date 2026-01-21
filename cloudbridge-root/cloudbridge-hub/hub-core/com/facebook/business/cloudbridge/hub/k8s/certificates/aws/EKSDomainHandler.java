/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.ACMManager
 *  com.facebook.business.cloudbridge.aws.ALBManager
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator$CnameStatus
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.openbridge.UpdateOBModel
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudfrontCertificateConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO$Companion
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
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
 *  software.amazon.awssdk.awscore.exception.AwsServiceException
 *  software.amazon.awssdk.services.acm.model.CertificateDetail
 *  software.amazon.awssdk.services.acm.model.DomainValidation
 *  software.amazon.awssdk.services.acm.model.RenewalEligibility
 *  software.amazon.awssdk.services.acm.model.ResourceRecord
 *  software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2Client
 *  software.amazon.awssdk.services.elasticloadbalancingv2.model.DescribeAccountLimitsRequest
 *  software.amazon.awssdk.services.elasticloadbalancingv2.model.ElasticLoadBalancingV2Exception
 *  software.amazon.awssdk.services.elasticloadbalancingv2.model.Limit
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.aws.ALBManager;
import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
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
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AWSCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.CloudfrontHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSDomainHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.openbridge.UpdateOBModel;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudfrontCertificateConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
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
import software.amazon.awssdk.awscore.exception.AwsServiceException;
import software.amazon.awssdk.services.acm.model.CertificateDetail;
import software.amazon.awssdk.services.acm.model.DomainValidation;
import software.amazon.awssdk.services.acm.model.RenewalEligibility;
import software.amazon.awssdk.services.acm.model.ResourceRecord;
import software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2Client;
import software.amazon.awssdk.services.elasticloadbalancingv2.model.DescribeAccountLimitsRequest;
import software.amazon.awssdk.services.elasticloadbalancingv2.model.ElasticLoadBalancingV2Exception;
import software.amazon.awssdk.services.elasticloadbalancingv2.model.Limit;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00d8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0001`B\u007f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u00a2\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020#H\u0096@\u00a2\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010(J\u0010\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020'H\u0002J\u000e\u0010+\u001a\u00020,H\u0096@\u00a2\u0006\u0002\u0010$J\u000e\u0010-\u001a\u00020.H\u0096@\u00a2\u0006\u0002\u0010$J\u000e\u0010/\u001a\u000200H\u0096@\u00a2\u0006\u0002\u0010$J2\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010'2\u0006\u00102\u001a\u00020'2\b\b\u0002\u00103\u001a\u000204H\u0082@\u00a2\u0006\u0002\u00105J&\u00106\u001a\u0002002\u0006\u00101\u001a\u00020'2\u0006\u00107\u001a\u0002082\u0006\u00102\u001a\u00020'H\u0086@\u00a2\u0006\u0002\u00109J\u000e\u0010:\u001a\u00020;H\u0096@\u00a2\u0006\u0002\u0010$J\u001c\u0010:\u001a\u00020;2\b\u0010*\u001a\u0004\u0018\u00010'2\b\u0010<\u001a\u0004\u0018\u00010'H\u0002J\u000e\u0010=\u001a\u00020'H\u0082@\u00a2\u0006\u0002\u0010$J\u0016\u0010>\u001a\u0002002\u0006\u0010&\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010(J\u0016\u0010?\u001a\u00020;2\u0006\u0010&\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010(J\"\u0010@\u001a\u00020A2\n\u0010B\u001a\u00060Cj\u0002`D2\u0006\u0010E\u001a\u00020'H\u0082@\u00a2\u0006\u0002\u0010FJ \u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020'2\u0006\u0010J\u001a\u00020'2\u0006\u0010K\u001a\u00020'H\u0002J\u0016\u0010L\u001a\u0002042\u0006\u0010M\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010(J&\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020'2\u0006\u0010Q\u001a\u00020'2\u0006\u0010M\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010RJ\u000e\u0010S\u001a\u00020TH\u0096@\u00a2\u0006\u0002\u0010$J\u0016\u0010U\u001a\u0002042\u0006\u0010V\u001a\u00020WH\u0096@\u00a2\u0006\u0002\u0010XJ\u0016\u0010Y\u001a\u00020A2\u0006\u00102\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010(J\u0016\u0010Z\u001a\u00020A2\u0006\u0010[\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010(J\u001e\u0010\\\u001a\u00020A2\u0006\u0010&\u001a\u00020'2\u0006\u00102\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010]J\u001e\u0010^\u001a\u00020A2\u0006\u00102\u001a\u00020'2\u0006\u0010_\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010]R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006a"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/EKSDomainHandler;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandlerBaseService;", "cloudfrontHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontHandler;", "acmManager", "Lcom/facebook/business/cloudbridge/aws/ACMManager;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "dnsValidator", "Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "openBridgeClientDomainService", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "albManager", "Lcom/facebook/business/cloudbridge/aws/ALBManager;", "infraTelemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "awsCertificateManager", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager;", "elbClient", "Lsoftware/amazon/awssdk/services/elasticloadbalancingv2/ElasticLoadBalancingV2Client;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "(Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontHandler;Lcom/facebook/business/cloudbridge/aws/ACMManager;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;Lcom/facebook/business/cloudbridge/aws/ALBManager;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager;Lsoftware/amazon/awssdk/services/elasticloadbalancingv2/ElasticLoadBalancingV2Client;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;)V", "deleteCertificate", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTenantCertificate", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCacheKeyForOwnershipRecord", "certArn", "getCertStatus", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateDetailDTO;", "getCertificateCounts", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateCountsDTO;", "getDNSRecords", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DomainRecordsDTO;", "targetDNSRecordValue", "domainName", "isTenant", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDNSRecordsFromCertDetail", "certDetail", "Lsoftware/amazon/awssdk/services/acm/model/CertificateDetail;", "(Ljava/lang/String;Lsoftware/amazon/awssdk/services/acm/model/CertificateDetail;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDomainManageStatus", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainManageStatusTypeDTO;", "domainManageStatus", "getMissingPermissions", "getTenantDNSRecords", "getTenantDomainManageStatus", "handleRequestCertException", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateCreationResultDTO;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorMessage", "(Ljava/lang/Exception;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidateCache", "", "ingressDomain", "targetDomain", "cacheKeyForOwnershipRecord", "isAuthorizedToIssueCertificate", "domain", "isCloudflareSnippetAvailable", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CloudflareSnippetCreationResultDTO;", "token", "zoneId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isTenantDataRoutingEnabled", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/TenantDataRoutingEnabledStatusDTO;", "isTenantDomainActive", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestCert", "requestHubCert", "hubDomainName", "requestTenantCert", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestWildcardCert", "cdnDomainName", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEKSDomainHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EKSDomainHandler.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/aws/EKSDomainHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,735:1\n1755#2,3:736\n774#2:739\n865#2,2:740\n37#3,2:742\n37#3,2:744\n*S KotlinDebug\n*F\n+ 1 EKSDomainHandler.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/aws/EKSDomainHandler\n*L\n249#1:736,3\n346#1:739\n346#1:740,2\n487#1:742,2\n541#1:744,2\n*E\n"})
public final class EKSDomainHandler
extends DomainHandlerBaseService
implements DomainHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudfrontHandler cloudfrontHandler;
    @NotNull
    private final ACMManager acmManager;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final DNSValidator dnsValidator;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final OpenBridgeClientDomainService openBridgeClientDomainService;
    @NotNull
    private final ALBManager albManager;
    @NotNull
    private final InfraTelemetryPublisher infraTelemetryPublisher;
    @NotNull
    private final IngressDomainService ingressDomainService;
    @NotNull
    private final AWSCertificateManager awsCertificateManager;
    @NotNull
    private final ElasticLoadBalancingV2Client elbClient;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String CAA_FAILURE_MSG = "The domain or its parent domain has a CAA record that disallows certificate issuance. Please either remove the CAA record or add an exception for amazon.com.";
    public static final int DEFAULT_MAX_ALLOWED_CERT_COUNT = 22;
    public static final int RESERVED_CERTIFICATE_COUNT = 3;
    public static final int ACCESS_DENIED_STATUS_CODE = 403;
    @NotNull
    public static final String CERTIFICATES_PER_ALB = "certificates-per-application-load-balancer";
    @NotNull
    public static final String US_EAST_ONE = "us-east-1";

    @Inject
    public EKSDomainHandler(@NotNull CloudfrontHandler cloudfrontHandler, @NotNull ACMManager acmManager, @NotNull ConfigDao configDao, @NotNull DNSValidator dnsValidator, @NotNull TenantDbDao tenantDbDao, @NotNull OpenBridgeClientDomainService openBridgeClientDomainService, @NotNull ALBManager albManager, @NotNull InfraTelemetryPublisher infraTelemetryPublisher, @NotNull IngressDomainService ingressDomainService, @NotNull AWSCertificateManager awsCertificateManager, @NotNull ElasticLoadBalancingV2Client elbClient, @NotNull ClusterMetadata clusterMetadata, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull CloudbridgeFlags flags, @NotNull DomainHelper domainHelper) {
        Intrinsics.checkNotNullParameter((Object)cloudfrontHandler, (String)"cloudfrontHandler");
        Intrinsics.checkNotNullParameter((Object)acmManager, (String)"acmManager");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)dnsValidator, (String)"dnsValidator");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)openBridgeClientDomainService, (String)"openBridgeClientDomainService");
        Intrinsics.checkNotNullParameter((Object)albManager, (String)"albManager");
        Intrinsics.checkNotNullParameter((Object)infraTelemetryPublisher, (String)"infraTelemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        Intrinsics.checkNotNullParameter((Object)awsCertificateManager, (String)"awsCertificateManager");
        Intrinsics.checkNotNullParameter((Object)elbClient, (String)"elbClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        super(tenantDbDao, openBridgeClientDomainService, infraTelemetryPublisher, clusterMetadata, domainHelper, dnsValidator);
        this.cloudfrontHandler = cloudfrontHandler;
        this.acmManager = acmManager;
        this.configDao = configDao;
        this.dnsValidator = dnsValidator;
        this.tenantDbDao = tenantDbDao;
        this.openBridgeClientDomainService = openBridgeClientDomainService;
        this.albManager = albManager;
        this.infraTelemetryPublisher = infraTelemetryPublisher;
        this.ingressDomainService = ingressDomainService;
        this.awsCertificateManager = awsCertificateManager;
        this.elbClient = elbClient;
        this.clusterMetadata = clusterMetadata;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.flags = flags;
        this.domainHelper = domainHelper;
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object requestCert(@NotNull String var1_1, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[SWITCH], 9[CASE]], but top level block is 2[TRYBLOCK]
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
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object requestWildcardCert(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [16[CASE], 13[SWITCH]], but top level block is 2[TRYBLOCK]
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
    private final Object handleRequestCertException(Exception var1_1, String var2_2, Continuation<? super CertificateCreationResultDTO> $completion) {
        if (!($completion instanceof handleRequestCertException.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return EKSDomainHandler.access$handleRequestCertException(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                EKSDomainHandler.logger.error((Throwable)e, (Function0)handleRequestCertException.2.INSTANCE);
                $continuation.L$0 = errorMessage;
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)handleRequestCertException.3.INSTANCE, (Continuation)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                errorMessage = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                statusType = CertificateStatusTypeDTO.NOT_CREATED;
                return new CertificateCreationResultDTO(statusType, errorMessage);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ EKSDomainHandler this$0;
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
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = domainName;
                $continuation.label = 1;
                v0 = this.isAuthorizedToIssueCertificate(domainName, (Continuation<? super Boolean>)$continuation);
                ** if (v0 != var7_6) goto lbl21
lbl20:
                // 1 sources

                return var7_6;
lbl21:
                // 1 sources

                ** GOTO lbl30
            }
            case 1: {
                domainName = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    EKSDomainHandler.logger.warn((Function0)new Function0<Object>(domainName){
                        final /* synthetic */ String $domainName;
                        {
                            this.$domainName = $domainName;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Amazon is not authorized to issue certificate for domain " + this.$domainName;
                        }
                    });
                    return new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, "The domain or its parent domain has a CAA record that disallows certificate issuance. Please either remove the CAA record or add an exception for amazon.com.");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = domainName;
                $continuation.label = 2;
                v1 = this.acmManager.createCertificate(domainName, (Continuation)$continuation);
                ** if (v1 != var7_6) goto lbl40
lbl39:
                // 1 sources

                return var7_6;
lbl40:
                // 1 sources

                ** GOTO lbl49
            }
            case 2: {
                domainName = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl49:
                // 2 sources

                certArn = (String)v1;
                $continuation.L$0 = domainName;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = this.updateIngressDomainForTenant(tenantId, domainName, certArn, (Continuation<? super CertificateCreationResultDTO>)$continuation);
                ** if (v2 != var7_6) goto lbl57
lbl56:
                // 1 sources

                return var7_6;
lbl57:
                // 1 sources

                ** GOTO lbl64
            }
            case 3: {
                domainName = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl64:
                    // 2 sources

                    return v2;
                }
                catch (AwsServiceException e) {
                    EKSDomainHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(domainName){
                        final /* synthetic */ String $domainName;
                        {
                            this.$domainName = $domainName;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to create a tenant certificate for domain " + this.$domainName;
                        }
                    });
                    v3 = e.getMessage();
                    if (v3 == null) {
                        v3 = "";
                    }
                    return new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, v3);
                }
                catch (Exception e) {
                    EKSDomainHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(domainName){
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
    public Object isAuthorizedToIssueCertificate(@NotNull String domain, @NotNull Continuation<? super Boolean> $completion) {
        block5: {
            certificateAuthorities = this.dnsValidator.getCAARecords(domain);
            var5_4 = new String[]{"amazon.com", "amazontrust.com", "awstrust.com", "amazonaws.com"};
            valuesToCheck = CollectionsKt.listOf((Object[])var5_4);
            if (certificateAuthorities.isEmpty()) ** GOTO lbl-1000
            $this$any$iv = certificateAuthorities;
            $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                v0 = false;
            } else {
                for (T element$iv : $this$any$iv) {
                    it = (String)element$iv;
                    $i$a$-any-EKSDomainHandler$isAuthorizedToIssueCertificate$amazonIsAuthorized$1 = false;
                    if (!valuesToCheck.contains(it)) continue;
                    v0 = true;
                    break block5;
                }
                v0 = false;
            }
        }
        if (v0) lbl-1000:
        // 2 sources

        {
            v1 = true;
        } else {
            v1 = false;
        }
        amazonIsAuthorized = v1;
        return Boxing.boxBoolean((boolean)amazonIsAuthorized);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getDomainManageStatus(@NotNull Continuation<? super DomainManageStatusTypeDTO> $completion) {
        if (!($completion instanceof getDomainManageStatus.1)) ** GOTO lbl-1000
        var16_2 = $completion;
        if ((var16_2.label & -2147483648) != 0) {
            var16_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                boolean Z$0;
                boolean Z$1;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSDomainHandler this$0;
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
        var17_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v0 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                certArn = ((CertificateConfig)v0).getCertificateARN();
                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v1 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                domainConfig = (DomainConfig)v1;
                domainManageStatus = domainConfig.getDomainManageStatus();
                capigDomainStatus = this.getDomainManageStatus(certArn, domainManageStatus);
                $continuation.L$0 = this;
                $continuation.L$1 = domainConfig;
                $continuation.L$2 = capigDomainStatus;
                $continuation.label = 3;
                v2 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v2 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl52
            }
            case 3: {
                capigDomainStatus = (DomainManageStatusTypeDTO)$continuation.L$2;
                domainConfig = (DomainConfig)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl52:
                // 2 sources

                isAHP = (Boolean)v2;
                var14_10 = DomainSetupTypeDTO.Companion;
                $continuation.L$0 = this;
                $continuation.L$1 = domainConfig;
                $continuation.L$2 = capigDomainStatus;
                $continuation.L$3 = var14_10;
                $continuation.Z$0 = isAHP;
                $continuation.label = 4;
                v3 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v3 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl72
            }
            case 4: {
                isAHP = $continuation.Z$0;
                var14_10 = (DomainSetupTypeDTO.Companion)$continuation.L$3;
                capigDomainStatus = (DomainManageStatusTypeDTO)$continuation.L$2;
                domainConfig = (DomainConfig)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl72:
                // 2 sources

                isACM = var14_10.from(((DomainConfig)v3).getDomainSetUpOption()) == DomainSetupTypeDTO.ACM ? 1 : 0;
                isALBInUse = this.ingressDomainService.isALBInUse();
                $continuation.L$0 = this;
                $continuation.L$1 = domainConfig;
                $continuation.L$2 = capigDomainStatus;
                $continuation.L$3 = null;
                $continuation.Z$0 = isAHP;
                $continuation.I$0 = isACM;
                $continuation.Z$1 = isALBInUse;
                $continuation.label = 5;
                v4 = this.flags.get("enforce_ahp_1p_staic_domain", (Continuation)$continuation);
                if (v4 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl95
            }
            case 5: {
                isALBInUse = $continuation.Z$1;
                isACM = $continuation.I$0;
                isAHP = $continuation.Z$0;
                capigDomainStatus = (DomainManageStatusTypeDTO)$continuation.L$2;
                domainConfig = (DomainConfig)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl95:
                // 2 sources

                v5 = ((CloudbridgeFlagSet)v4).getBool("enabled");
                v6 = enforceAHP1pStaticDomainFeatureFlag = v5 != null ? v5 : true;
                v7 = domainConfig.is1PCDNDomainNeeded() != false || ((CharSequence)domainConfig.getHubPrimaryDomainName()).length() > 0 != false ? true : (isNeeds1PCDNDomainSetup = false);
                if (!isAHP || !enforceAHP1pStaticDomainFeatureFlag || isACM == 0 || !isALBInUse || !isNeeds1PCDNDomainSetup) break;
                $continuation.L$0 = this;
                $continuation.L$1 = capigDomainStatus;
                $continuation.L$2 = null;
                $continuation.label = 6;
                v8 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
                if (v8 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl112
            }
            case 6: {
                capigDomainStatus = (DomainManageStatusTypeDTO)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl112:
                // 2 sources

                cloudfrontCertArn = ((CloudfrontCertificateConfig)v8).getCertificateARN();
                $continuation.L$0 = this;
                $continuation.L$1 = capigDomainStatus;
                $continuation.L$2 = cloudfrontCertArn;
                $continuation.label = 7;
                v9 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v9 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl127
            }
            case 7: {
                cloudfrontCertArn = (String)$continuation.L$2;
                capigDomainStatus = (DomainManageStatusTypeDTO)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl127:
                // 2 sources

                if (capigDomainStatus == (cloudfrontDomainStatus = this.getDomainManageStatus(cloudfrontCertArn, cloudfrontDomainManageStatus = ((DomainConfig)v9).getCloudfrontDomainManageStatus()))) {
                    return capigDomainStatus;
                }
                if (capigDomainStatus == DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED || cloudfrontDomainStatus == DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED) {
                    return DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED;
                }
                return DomainManageStatusTypeDTO.DOMAIN_SELECTED;
            }
        }
        return capigDomainStatus;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getDNSRecords(@NotNull Continuation<? super DomainRecordsDTO> $completion) {
        if (!($completion instanceof getDNSRecords.1)) ** GOTO lbl-1000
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
                final /* synthetic */ EKSDomainHandler this$0;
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
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                certArn = ((CertificateConfig)v0).getCertificateARN();
                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v1 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                domainName = ((DomainConfig)v1).getPrimaryDomainName();
                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.L$2 = domainName;
                $continuation.label = 3;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v2 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl50
            }
            case 3: {
                domainName = (String)$continuation.L$2;
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl50:
                // 2 sources

                targetDNSRecordValue = ((CertificateConfig)v2).getAlbUrl();
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v3 = EKSDomainHandler.getDNSRecords$default(this, targetDNSRecordValue, (String)var2_5, (String)var3_6, false, (Continuation)$continuation, 8, null);
                if (v3 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl62
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl62:
                // 2 sources

                return v3;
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
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ EKSDomainHandler this$0;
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
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((tenant = (Tenant)v0) == null) {
                    EKSDomainHandler.logger.warn((Function0)new Function0<Object>(tenantId){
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
                certArn = tenantIngressDomain.getCertificateIdentifier();
                domainName = tenantIngressDomain.getIngressDomain();
                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.L$2 = domainName;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v1 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl49
            }
            case 2: {
                domainName = (String)$continuation.L$2;
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl49:
                // 2 sources

                targetDNSRecordValue = ((DomainConfig)v1).getPrimaryDomainName();
                Intrinsics.checkNotNull((Object)domainName);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = this.getDNSRecords(targetDNSRecordValue, certArn, domainName, true, (Continuation<? super DomainRecordsDTO>)$continuation);
                if (v2 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl62
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl62:
                // 2 sources

                return v2;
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
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSDomainHandler this$0;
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
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = tenantIngressDomain = (v2 /* !! */  = (tenant = (Tenant)v0)) != null && (v2 /* !! */  = v2 /* !! */ .getIngressDomains()) != null ? (TenantIngressDomain)CollectionsKt.firstOrNull((List)v2 /* !! */ ) : null;
                certArn = v1 != null ? v1.getCertificateIdentifier() : null;
                v3 = tenantIngressDomain;
                domainManageStatus = v3 != null ? v3.getDomainManageStatus() : null;
                return this.getDomainManageStatus(certArn, domainManageStatus);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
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
                Object L$1;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSDomainHandler this$0;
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
                certificateCountsFetchStatus = CertificateCountsFetchStatus.SUCCESS;
                try {
                    describeAccountLimitsResult = this.elbClient.describeAccountLimits((DescribeAccountLimitsRequest)DescribeAccountLimitsRequest.builder().build());
                    var6_9 = describeAccountLimitsResult.limits();
                    Intrinsics.checkNotNullExpressionValue((Object)var6_9, (String)"limits(...)");
                    $this$filter$iv = var6_9;
                    $i$f$filter = false;
                    var8_12 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        it = (Limit)element$iv$iv;
                        $i$a$-filter-EKSDomainHandler$getCertificateCounts$maxAllowedCertificatesCount$limit$1 = false;
                        if (!Intrinsics.areEqual((Object)it.name(), (Object)"certificates-per-application-load-balancer")) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    limit = (Limit)((List)destination$iv$iv).get(0);
                    v0 = limit.max();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"max(...)");
                    describeAccountLimitsResult = Integer.parseInt(v0) - 3;
                }
                catch (Exception e) {
                    EKSDomainHandler.logger.error((Throwable)e, (Function0)getCertificateCounts.maxAllowedCertificatesCount.1.INSTANCE);
                    certificateCountsFetchStatus = e instanceof ElasticLoadBalancingV2Exception != false && ((ElasticLoadBalancingV2Exception)e).statusCode() == 403 ? CertificateCountsFetchStatus.ACCESS_DENIED : CertificateCountsFetchStatus.FAILED;
                    describeAccountLimitsResult = 22;
                }
                maxAllowedCertificatesCount = describeAccountLimitsResult;
                $continuation.L$0 = this;
                $continuation.L$1 = certificateCountsFetchStatus;
                $continuation.I$0 = maxAllowedCertificatesCount;
                $continuation.label = 1;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v1 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl54
            }
            case 1: {
                maxAllowedCertificatesCount = $continuation.I$0;
                certificateCountsFetchStatus = (CertificateCountsFetchStatus)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl54:
                // 2 sources

                if (StringsKt.isBlank((CharSequence)(certArn = ((CertificateConfig)v1).getCertificateARN())) || Intrinsics.areEqual((Object)certArn, (Object)"alb_certificate_arn")) {
                    return new CertificateCountsDTO(0, maxAllowedCertificatesCount, certificateCountsFetchStatus);
                }
                $continuation.L$0 = certificateCountsFetchStatus;
                $continuation.L$1 = null;
                $continuation.I$0 = maxAllowedCertificatesCount;
                $continuation.label = 2;
                v2 = this.awsCertificateManager.getTenants((Continuation<? super List<? extends Tenant>>)$continuation);
                if (v2 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl69
            }
            case 2: {
                maxAllowedCertificatesCount = $continuation.I$0;
                certificateCountsFetchStatus = (CertificateCountsFetchStatus)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl69:
                // 2 sources

                tenantsWithDomainRegistered = (List)v2;
                usedCertificatesCount = 1 + tenantsWithDomainRegistered.size();
                return new CertificateCountsDTO(usedCertificatesCount, maxAllowedCertificatesCount, certificateCountsFetchStatus);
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
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSDomainHandler this$0;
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
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!this.ingressDomainService.isALBInUse()) {
                    return TenantDataRoutingEnabledStatusDTO.ENABLED;
                }
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl24
            }
            case 1: {
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (DomainManageStatusTypeDTO.Companion.from(domainManageStatus = ((DomainConfig)v0).getDomainManageStatus()) != DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB) {
                    return TenantDataRoutingEnabledStatusDTO.AGENCY_DOMAIN_NOT_SETUP;
                }
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v1 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl36
            }
            case 2: {
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                if (DomainSetupTypeDTO.CLOUDFLARE == DomainSetupTypeDTO.Companion.from(domainSetupType = ((DomainConfig)v1).getDomainSetUpOption())) {
                    return TenantDataRoutingEnabledStatusDTO.ENABLED;
                }
                $continuation.L$0 = null;
                $continuation.label = 3;
                v2 = this.getCertificateCounts((Continuation<? super CertificateCountsDTO>)$continuation);
                if (v2 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl47
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl47:
                // 2 sources

                if ((certificateCountsDTO = (CertificateCountsDTO)v2).getUsedCertificatesCount() >= certificateCountsDTO.getMaxAllowedCertificatesCount()) {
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

    /*
     * Enabled aggressive block sorting
     */
    @Override
    @Nullable
    public Object isTenantDomainActive(@NotNull Tenant tenant, @NotNull Continuation<? super Boolean> $completion) {
        boolean bl;
        Collection collection = tenant.getIngressDomains();
        if (!(collection == null || collection.isEmpty())) {
            List list = tenant.getIngressDomains();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getIngressDomains(...)");
            if (((TenantIngressDomain)CollectionsKt.first((List)list)).getDomainManageStatus().equals("CERTIFICATE_BOUND_TO_LB")) {
                bl = true;
                return Boxing.boxBoolean((boolean)bl);
            }
        }
        bl = false;
        return Boxing.boxBoolean((boolean)bl);
    }

    private final DomainManageStatusTypeDTO getDomainManageStatus(String certArn, String domainManageStatus) {
        DomainManageStatusTypeDTO domainManageStatusTypeDTO;
        CharSequence charSequence = certArn;
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence) || (charSequence = (CharSequence)domainManageStatus) == null || StringsKt.isBlank((CharSequence)charSequence)) {
            return DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED;
        }
        CertificateDetail certDetail = this.acmManager.getCertDetail(certArn);
        if (Intrinsics.areEqual((Object)certDetail.renewalEligibility().toString(), (Object)RenewalEligibility.ELIGIBLE.toString()) && DomainManageStatusTypeDTO.Companion.from(domainManageStatus) == DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB) {
            domainManageStatusTypeDTO = DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW;
        } else {
            domainManageStatusTypeDTO = DomainManageStatusTypeDTO.Companion.from(domainManageStatus);
            if (domainManageStatusTypeDTO == null) {
                domainManageStatusTypeDTO = DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED;
            }
        }
        return domainManageStatusTypeDTO;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getDNSRecords(String var1_1, String var2_2, String var3_3, boolean var4_4, Continuation<? super DomainRecordsDTO> $completion) {
        if (!($completion instanceof getDNSRecords.2)) ** GOTO lbl-1000
        var16_6 = $completion;
        if ((var16_6.label & -2147483648) != 0) {
            var16_6.label -= -2147483648;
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
                final /* synthetic */ EKSDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return EKSDomainHandler.access$getDNSRecords(this.this$0, null, null, null, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var6_9 = (CharSequence)certArn;
                if (var6_9 == null || StringsKt.isBlank((CharSequence)var6_9) != false) break;
                certDetail = this.acmManager.getCertDetail((String)certArn);
                $continuation.L$0 = this;
                $continuation.Z$0 = isTenant;
                $continuation.label = 1;
                v0 = this.getDNSRecordsFromCertDetail((String)targetDNSRecordValue, certDetail, (String)domainName, (Continuation<? super DomainRecordsDTO>)$continuation);
                if (v0 == var17_8) {
                    return var17_8;
                }
                ** GOTO lbl27
            }
            case 1: {
                isTenant = $continuation.Z$0;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                dnsRecords = (DomainRecordsDTO)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = dnsRecords;
                $continuation.Z$0 = isTenant;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v1 == var17_8) {
                    return var17_8;
                }
                ** GOTO lbl42
            }
            case 2: {
                isTenant = $continuation.Z$0;
                dnsRecords = (DomainRecordsDTO)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 2 sources

                if ((var9_12 = (CharSequence)(cdnDomainName = ((DomainConfig)v1).getHubPrimaryDomainName())) == null || StringsKt.isBlank((CharSequence)var9_12) != false || isTenant) ** GOTO lbl118
                $continuation.L$0 = this;
                $continuation.L$1 = dnsRecords;
                $continuation.L$2 = cdnDomainName;
                $continuation.label = 3;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v2 == var17_8) {
                    return var17_8;
                }
                ** GOTO lbl57
            }
            case 3: {
                cdnDomainName = (String)$continuation.L$2;
                dnsRecords = (DomainRecordsDTO)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl57:
                // 2 sources

                targetCdnDNSRecordValue = ((DomainConfig)v2).getFallbackDomainName();
                dnsRecordsDTO = ArraysKt.toMutableList((Object[])dnsRecords.getDomainRecords());
                v3 = this.getDnsRecordExistsCache().get((Object)("CNAME:" + cdnDomainName + ":" + targetCdnDNSRecordValue));
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = cdnDomainName;
                $continuation.L$2 = targetCdnDNSRecordValue;
                $continuation.L$3 = dnsRecordsDTO;
                $continuation.label = 4;
                v4 = FutureKt.await((CompletionStage)v3, (Continuation)$continuation);
                if (v4 == var17_8) {
                    return var17_8;
                }
                ** GOTO lbl77
            }
            case 4: {
                dnsRecordsDTO = (List)$continuation.L$3;
                targetCdnDNSRecordValue = (String)$continuation.L$2;
                cdnDomainName = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl77:
                // 2 sources

                cdnValidationResult = (DNSValidationStatusTypeDTO)v4;
                Intrinsics.checkNotNull((Object)cdnValidationResult);
                dnsRecordsDTO.add(1, new DomainRecordDTO("CNAME", cdnDomainName, targetCdnDNSRecordValue, "LB", true, cdnValidationResult));
                $this$toTypedArray$iv = dnsRecordsDTO;
                $i$f$toTypedArray = false;
                thisCollection$iv = $this$toTypedArray$iv;
                dnsRecords = new DomainRecordsDTO(thisCollection$iv.toArray(new DomainRecordDTO[0]));
                $continuation.L$0 = this;
                $continuation.L$1 = dnsRecords;
                $continuation.L$2 = cdnDomainName;
                $continuation.L$3 = targetCdnDNSRecordValue;
                $continuation.label = 5;
                v5 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
                if (v5 == var17_8) {
                    return var17_8;
                }
                ** GOTO lbl100
            }
            case 5: {
                targetCdnDNSRecordValue = (String)$continuation.L$3;
                cdnDomainName = (String)$continuation.L$2;
                dnsRecords = (DomainRecordsDTO)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl100:
                // 2 sources

                cloudfrontCertArn = ((CloudfrontCertificateConfig)v5).getCertificateARN();
                cloudfrontCertDetail = this.acmManager.getCertDetail(cloudfrontCertArn);
                var14_18 = cloudfrontCertDetail.statusAsString();
                Intrinsics.checkNotNullExpressionValue((Object)var14_18, (String)"statusAsString(...)");
                if (CertificateStatusTypeDTO.Companion.from(var14_18) == CertificateStatusTypeDTO.ISSUED) {
                    $continuation.L$0 = dnsRecords;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.label = 6;
                    v6 = this.cloudfrontHandler.associateDomainToCloudfront(cdnDomainName, targetCdnDNSRecordValue, cloudfrontCertArn, (Continuation<? super Boolean>)$continuation);
                    if (v6 == var17_8) {
                        return var17_8;
                    }
                }
                ** GOTO lbl118
            }
            case 6: {
                dnsRecords = (DomainRecordsDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl118:
                // 3 sources

                return dnsRecords;
            }
        }
        return new DomainRecordsDTO(null, 1, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object getDNSRecords$default(EKSDomainHandler eKSDomainHandler, String string, String string2, String string3, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 8) != 0) {
            bl = false;
        }
        return eKSDomainHandler.getDNSRecords(string, string2, string3, bl, (Continuation<? super DomainRecordsDTO>)continuation);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object getDNSRecordsFromCertDetail(@NotNull String var1_1, @NotNull CertificateDetail var2_2, @NotNull String var3_3, @NotNull Continuation<? super DomainRecordsDTO> $completion) {
        if (!($completion instanceof getDNSRecordsFromCertDetail.1)) ** GOTO lbl-1000
        var15_5 = $completion;
        if ((var15_5.label & -2147483648) != 0) {
            var15_5.label -= -2147483648;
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
                final /* synthetic */ EKSDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDNSRecordsFromCertDetail(null, null, null, (Continuation<? super DomainRecordsDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = certDetail.domainValidationOptions();
                certRecord = v0 != null && (v0 = (DomainValidation)CollectionsKt.firstOrNull((List)v0)) != null ? v0.resourceRecord() : null;
                v1 /* !! */  = certRecord;
                if (v1 /* !! */  == null || (v1 /* !! */  = v1 /* !! */ .name()) == null || (v1 /* !! */  = StringsKt.dropLast((String)v1 /* !! */ , (int)1)) == null) {
                    v1 /* !! */  = cNameName = "";
                }
                if ((v2 /* !! */  = certRecord) == null || (v2 /* !! */  = v2 /* !! */ .value()) == null || (v2 /* !! */  = StringsKt.dropLast((String)v2 /* !! */ , (int)1)) == null) {
                    v2 /* !! */  = "";
                }
                cNameValue = v2 /* !! */ ;
                v3 = this.getDnsRecordExistsCache().get((Object)("CNAME:" + domainName + ":" + targetDNSRecordValue));
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = targetDNSRecordValue;
                $continuation.L$2 = domainName;
                $continuation.L$3 = cNameName;
                $continuation.L$4 = cNameValue;
                $continuation.label = 1;
                v4 = FutureKt.await((CompletionStage)v3, (Continuation)$continuation);
                if (v4 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl40
            }
            case 1: {
                cNameValue = (String)$continuation.L$4;
                cNameName = (String)$continuation.L$3;
                domainName = (String)$continuation.L$2;
                targetDNSRecordValue = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl40:
                // 2 sources

                lbValidationResult = (DNSValidationStatusTypeDTO)v4;
                var10_12 = this.getDnsRecordExistsCache().get((Object)("CNAME:" + cNameName + ":" + cNameValue));
                Intrinsics.checkNotNullExpressionValue((Object)var10_12, (String)"get(...)");
                $continuation.L$0 = targetDNSRecordValue;
                $continuation.L$1 = domainName;
                $continuation.L$2 = cNameName;
                $continuation.L$3 = cNameValue;
                $continuation.L$4 = lbValidationResult;
                $continuation.label = 2;
                v5 = FutureKt.await((CompletionStage)var10_12, (Continuation)$continuation);
                if (v5 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl61
            }
            case 2: {
                lbValidationResult = (DNSValidationStatusTypeDTO)$continuation.L$4;
                cNameValue = (String)$continuation.L$3;
                cNameName = (String)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                targetDNSRecordValue = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl61:
                // 2 sources

                ownershipValidationResult = (DNSValidationStatusTypeDTO)v5;
                var11_14 = new DomainRecordDTO[2];
                Intrinsics.checkNotNull((Object)lbValidationResult);
                var11_14[0] = new DomainRecordDTO("CNAME", domainName, targetDNSRecordValue, "LB", true, lbValidationResult);
                Intrinsics.checkNotNull((Object)ownershipValidationResult);
                var11_14[1] = new DomainRecordDTO("CNAME", cNameName, cNameValue, "DOMAIN_OWNERSHIP", true, ownershipValidationResult);
                domainRecords = CollectionsKt.listOf((Object[])var11_14);
                $this$toTypedArray$iv = domainRecords;
                $i$f$toTypedArray = false;
                thisCollection$iv = $this$toTypedArray$iv;
                return new DomainRecordsDTO(thisCollection$iv.toArray(new DomainRecordDTO[0]));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getCertStatus(@NotNull Continuation<? super CertificateDetailDTO> $completion) {
        if (!($completion instanceof getCertStatus.1)) ** GOTO lbl-1000
        var9_2 = $completion;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCertStatus((Continuation<? super CertificateDetailDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v0 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (StringsKt.isBlank((CharSequence)(certArn = ((CertificateConfig)v0).getCertificateARN())) || Intrinsics.areEqual((Object)certArn, (Object)"alb_certificate_arn")) {
                    v1 = new CertificateDetailDTO(CertificateStatusTypeDTO.NOT_CREATED, false, 0);
                } else {
                    certDetail = this.acmManager.getCertDetail(certArn);
                    expiredDate = certDetail.notAfter();
                    if (expiredDate == null) {
                        var6_8 = this.acmManager.getCertStatus(certArn).toString();
                        Intrinsics.checkNotNullExpressionValue((Object)var6_8, (String)"toString(...)");
                        v2 = new CertificateDetailDTO(CertificateStatusTypeDTO.Companion.from(var6_8), false, 0);
                        v1 = v2;
                    } else {
                        expiredLocalDate = Instant.ofEpochMilli(expiredDate.toEpochMilli()).atZone(ZoneId.systemDefault()).toLocalDate();
                        var7_9 = this.acmManager.getCertStatus(certArn).toString();
                        Intrinsics.checkNotNullExpressionValue((Object)var7_9, (String)"toString(...)");
                        v3 = CertificateStatusTypeDTO.Companion.from(var7_9);
                        v4 = certDetail.renewalEligibility();
                        v1 = new CertificateDetailDTO(v3, Intrinsics.areEqual((Object)(v4 != null ? v4.toString() : null), (Object)RenewalEligibility.ELIGIBLE.toString()), (int)ChronoUnit.DAYS.between(LocalDate.now(), expiredLocalDate));
                    }
                }
                certResult = v1;
                return certResult;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object deleteCertificate(@NotNull Continuation<? super CertificateStatusTypeDTO> $completion) {
        if (!($completion instanceof deleteCertificate.1)) ** GOTO lbl-1000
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
                final /* synthetic */ EKSDomainHandler this$0;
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
        var12_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v0 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                certArn = ((CertificateConfig)v0).getCertificateARN();
                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v1 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                domainConfig = (DomainConfig)v1;
                domainName = domainConfig.getPrimaryDomainName();
                hubPrimaryDomainName = domainConfig.getHubPrimaryDomainName();
                domainSetupOption = domainConfig.getDomainSetUpOption();
                cacheKeyForOwnershipRecord = this.getCacheKeyForOwnershipRecord(certArn);
                this.albManager.removeCertificate(certArn);
                var8_11 = hubPrimaryDomainName;
                if (var8_11 == null || StringsKt.isBlank((CharSequence)var8_11) != false) ** GOTO lbl80
                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.L$2 = domainName;
                $continuation.L$3 = domainSetupOption;
                $continuation.L$4 = cacheKeyForOwnershipRecord;
                $continuation.label = 3;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v2 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl61
            }
            case 3: {
                cacheKeyForOwnershipRecord = (String)$continuation.L$4;
                domainSetupOption = (String)$continuation.L$3;
                domainName = (String)$continuation.L$2;
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl61:
                // 2 sources

                cloudfrontDomain = ((DomainConfig)v2).getFallbackDomainName();
                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.L$2 = domainName;
                $continuation.L$3 = domainSetupOption;
                $continuation.L$4 = cacheKeyForOwnershipRecord;
                $continuation.label = 4;
                v3 = this.cloudfrontHandler.deleteAlias(cloudfrontDomain, (Continuation<? super Boolean>)$continuation);
                if (v3 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl80
            }
            case 4: {
                cacheKeyForOwnershipRecord = (String)$continuation.L$4;
                domainSetupOption = (String)$continuation.L$3;
                domainName = (String)$continuation.L$2;
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl80:
                // 3 sources

                if (Intrinsics.areEqual((Object)domainSetupOption, (Object)"CLOUDFLARE")) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = certArn;
                    $continuation.L$2 = domainName;
                    $continuation.L$3 = cacheKeyForOwnershipRecord;
                    $continuation.L$4 = null;
                    $continuation.label = 5;
                    v4 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)deleteCertificate.2.INSTANCE, (Continuation)$continuation);
                    if (v4 == var12_4) {
                        return var12_4;
                    }
                }
                ** GOTO lbl98
            }
            case 5: {
                cacheKeyForOwnershipRecord = (String)$continuation.L$3;
                domainName = (String)$continuation.L$2;
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl98:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.L$2 = domainName;
                $continuation.L$3 = cacheKeyForOwnershipRecord;
                $continuation.L$4 = null;
                $continuation.label = 6;
                v5 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)deleteCertificate.3.INSTANCE, (Continuation)$continuation);
                if (v5 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl115
            }
            case 6: {
                cacheKeyForOwnershipRecord = (String)$continuation.L$3;
                domainName = (String)$continuation.L$2;
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl115:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.L$2 = domainName;
                $continuation.L$3 = cacheKeyForOwnershipRecord;
                $continuation.label = 7;
                v6 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v6 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl131
            }
            case 7: {
                cacheKeyForOwnershipRecord = (String)$continuation.L$3;
                domainName = (String)$continuation.L$2;
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl131:
                // 2 sources

                certificatesForDeletion = CollectionsKt.plus((Collection)((CertificateConfig)v6).getCertificatesForDeletion(), (Object)certArn);
                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.L$2 = domainName;
                $continuation.L$3 = cacheKeyForOwnershipRecord;
                $continuation.L$4 = certificatesForDeletion;
                $continuation.label = 8;
                v7 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Function1)new Function1<CertificateConfig, CertificateConfig>((List<String>)certificatesForDeletion){
                    final /* synthetic */ List<String> $certificatesForDeletion;
                    {
                        this.$certificatesForDeletion = $certificatesForDeletion;
                        super(1);
                    }

                    public final CertificateConfig invoke(CertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CertificateConfig.copy$default((CertificateConfig)it, (String)"", null, null, (long)0L, (long)0L, this.$certificatesForDeletion, (int)30, null);
                    }
                }, (Continuation)$continuation);
                if (v7 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl150
            }
            case 8: {
                certificatesForDeletion = (List)$continuation.L$4;
                cacheKeyForOwnershipRecord = (String)$continuation.L$3;
                domainName = (String)$continuation.L$2;
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl150:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.L$2 = domainName;
                $continuation.L$3 = cacheKeyForOwnershipRecord;
                $continuation.L$4 = null;
                $continuation.label = 9;
                v8 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Function1)new Function1<CloudfrontCertificateConfig, CloudfrontCertificateConfig>((List<String>)certificatesForDeletion){
                    final /* synthetic */ List<String> $certificatesForDeletion;
                    {
                        this.$certificatesForDeletion = $certificatesForDeletion;
                        super(1);
                    }

                    public final CloudfrontCertificateConfig invoke(CloudfrontCertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CloudfrontCertificateConfig.copy$default((CloudfrontCertificateConfig)it, (String)"", null, null, null, (long)0L, (long)0L, this.$certificatesForDeletion, (boolean)false, (int)190, null);
                    }
                }, (Continuation)$continuation);
                if (v8 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl167
            }
            case 9: {
                cacheKeyForOwnershipRecord = (String)$continuation.L$3;
                domainName = (String)$continuation.L$2;
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl167:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = certArn;
                $continuation.L$2 = domainName;
                $continuation.L$3 = cacheKeyForOwnershipRecord;
                $continuation.label = 10;
                v9 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v9 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl183
            }
            case 10: {
                cacheKeyForOwnershipRecord = (String)$continuation.L$3;
                domainName = (String)$continuation.L$2;
                certArn = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl183:
                // 2 sources

                targetDomain = ((CertificateConfig)v9).getAlbUrl();
                this.invalidateCache(domainName, targetDomain, cacheKeyForOwnershipRecord);
                EKSDomainHandler.logger.info((Function0)new Function0<Object>(certArn){
                    final /* synthetic */ String $certArn;
                    {
                        this.$certArn = $certArn;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Certificate (" + this.$certArn + ") delete successfully";
                    }
                });
                return CertificateStatusTypeDTO.DELETED;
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
        var19_3 = $completion;
        if ((var19_3.label & -2147483648) != 0) {
            var19_3.label -= -2147483648;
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
                final /* synthetic */ EKSDomainHandler this$0;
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
        var23_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var23_5) {
                    return var23_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((tenant = (Tenant)v0) == null) {
                    EKSDomainHandler.logger.warn((Function0)new Function0<Object>(tenantId){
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
                var16_7 = this.clusterMetadata.getInstanceId();
                var15_8 = tenant;
                var12_9 = this.openBridgeClientDomainService;
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = var12_9;
                $continuation.L$3 = var15_8;
                $continuation.L$4 = var16_7;
                $continuation.label = 2;
                v1 = this.domainHelper.getOptimalHostDomain((Continuation)$continuation);
                if (v1 == var23_5) {
                    return var23_5;
                }
                ** GOTO lbl50
            }
            case 2: {
                var16_7 = (String)$continuation.L$4;
                var15_8 = (Tenant)$continuation.L$3;
                var12_9 = (OpenBridgeClientDomainService)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl50:
                // 2 sources

                var17_10 = v1;
                var20_11 = (String)var17_10;
                var21_12 = var16_7;
                var22_13 = var15_8;
                var13_14 = new UpdateOBModel(var22_13, var21_12, var20_11);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = var12_9;
                $continuation.L$3 = var13_14;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v2 = this.domainHelper.getFallbackHostDomain((Continuation)$continuation);
                if (v2 == var23_5) {
                    return var23_5;
                }
                ** GOTO lbl72
            }
            case 3: {
                var13_14 = (UpdateOBModel)$continuation.L$3;
                var12_9 = (OpenBridgeClientDomainService)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl72:
                // 2 sources

                var14_15 = v2;
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v3 = var12_9.updateOB(var13_14.setFallbackDomain((String)var14_15), (Continuation)$continuation);
                if (v3 == var23_5) {
                    return var23_5;
                }
                ** GOTO lbl87
            }
            case 4: {
                tenant = (Tenant)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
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
                certArn = tenantIngressDomain.getCertificateIdentifier();
                domainName = tenantIngressDomain.getIngressDomain();
                Intrinsics.checkNotNull((Object)certArn);
                cacheKeyForOwnershipRecord = this.getCacheKeyForOwnershipRecord(certArn);
                this.albManager.removeCertificate(certArn);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = tenantIngressDomain;
                $continuation.L$3 = certArn;
                $continuation.L$4 = domainName;
                $continuation.L$5 = cacheKeyForOwnershipRecord;
                $continuation.label = 5;
                v5 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v5 == var23_5) {
                    return var23_5;
                }
                ** GOTO lbl117
            }
            case 5: {
                cacheKeyForOwnershipRecord = (String)$continuation.L$5;
                domainName = (String)$continuation.L$4;
                certArn = (String)$continuation.L$3;
                tenantIngressDomain = (TenantIngressDomain)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl117:
                // 2 sources

                certificatesForDeletion = CollectionsKt.plus((Collection)((CertificateConfig)v5).getCertificatesForDeletion(), (Object)certArn);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = tenantIngressDomain;
                $continuation.L$3 = certArn;
                $continuation.L$4 = domainName;
                $continuation.L$5 = cacheKeyForOwnershipRecord;
                $continuation.label = 6;
                v6 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Function1)new Function1<CertificateConfig, CertificateConfig>((List<String>)certificatesForDeletion){
                    final /* synthetic */ List<String> $certificatesForDeletion;
                    {
                        this.$certificatesForDeletion = $certificatesForDeletion;
                        super(1);
                    }

                    public final CertificateConfig invoke(CertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CertificateConfig.copy$default((CertificateConfig)it, null, null, null, (long)0L, (long)0L, this.$certificatesForDeletion, (int)31, null);
                    }
                }, (Continuation)$continuation);
                if (v6 == var23_5) {
                    return var23_5;
                }
                ** GOTO lbl138
            }
            case 6: {
                cacheKeyForOwnershipRecord = (String)$continuation.L$5;
                domainName = (String)$continuation.L$4;
                certArn = (String)$continuation.L$3;
                tenantIngressDomain = (TenantIngressDomain)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl138:
                // 2 sources

                tenantIngressDomain.setCertificateIdentifier(null);
                tenantIngressDomain.setDomainManageStatus(null);
                tenantIngressDomain.setIngressDomain("");
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = certArn;
                $continuation.L$3 = domainName;
                $continuation.L$4 = cacheKeyForOwnershipRecord;
                $continuation.L$5 = null;
                $continuation.label = 7;
                v7 = this.tenantDbDao.saveOrUpdate((Object)tenant, (Continuation)$continuation);
                if (v7 == var23_5) {
                    return var23_5;
                }
                ** GOTO lbl160
            }
            case 7: {
                cacheKeyForOwnershipRecord = (String)$continuation.L$4;
                domainName = (String)$continuation.L$3;
                certArn = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl160:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = certArn;
                $continuation.L$3 = domainName;
                $continuation.L$4 = cacheKeyForOwnershipRecord;
                $continuation.label = 8;
                v8 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v8 == var23_5) {
                    return var23_5;
                }
                ** GOTO lbl178
            }
            case 8: {
                cacheKeyForOwnershipRecord = (String)$continuation.L$4;
                domainName = (String)$continuation.L$3;
                certArn = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl178:
                // 2 sources

                targetDomain = ((DomainConfig)v8).getPrimaryDomainName();
                Intrinsics.checkNotNull((Object)domainName);
                this.invalidateCache(domainName, targetDomain, cacheKeyForOwnershipRecord);
                var11_23 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)var11_23, (String)"getId(...)");
                $continuation.L$0 = certArn;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 9;
                v9 = this.publishInfraTelemetry("DOMAIN_NOT_SELECTED", var11_23, domainName, (Continuation<? super Unit>)$continuation);
                if (v9 == var23_5) {
                    return var23_5;
                }
                ** GOTO lbl197
            }
            case 9: {
                certArn = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl197:
                // 2 sources

                EKSDomainHandler.logger.info((Function0)new Function0<Object>(certArn){
                    final /* synthetic */ String $certArn;
                    {
                        this.$certArn = $certArn;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Certificate (" + this.$certArn + ") delete successfully";
                    }
                });
                return CertificateStatusTypeDTO.DELETED;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void invalidateCache(String ingressDomain, String targetDomain, String cacheKeyForOwnershipRecord) {
        this.getDnsRecordExistsCache().synchronous().invalidate((Object)(ingressDomain + ":" + targetDomain));
        this.getDnsRecordExistsCache().synchronous().invalidate((Object)cacheKeyForOwnershipRecord);
    }

    private final String getCacheKeyForOwnershipRecord(String certArn) {
        Object object;
        Object cNameName;
        CertificateDetail certDetail = this.acmManager.getCertDetail(certArn);
        List list = certDetail.domainValidationOptions();
        ResourceRecord certRecord = list != null && (list = (DomainValidation)CollectionsKt.firstOrNull((List)list)) != null ? list.resourceRecord() : null;
        Object object2 = certRecord;
        if (object2 == null || (object2 = object2.name()) == null || (object2 = StringsKt.dropLast((String)object2, (int)1)) == null) {
            object2 = cNameName = "";
        }
        if ((object = certRecord) == null || (object = object.value()) == null || (object = StringsKt.dropLast((String)object, (int)1)) == null) {
            object = "";
        }
        Object cNameValue = object;
        return (String)cNameName + ":" + (String)cNameValue;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getMissingPermissions(Continuation<? super String> $completion) {
        if (!($completion instanceof getMissingPermissions.1)) ** GOTO lbl-1000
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
                final /* synthetic */ EKSDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return EKSDomainHandler.access$getMissingPermissions(this.this$0, (Continuation)this);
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
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                cloudfrontDomain = ((DomainConfig)v0).getFallbackDomainName();
                $continuation.L$0 = this;
                $continuation.L$1 = cloudfrontDomain;
                $continuation.label = 2;
                v1 = this.acmManager.getMissingACMPermissions((Continuation)$continuation);
                if (v1 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                cloudfrontDomain = (String)$continuation.L$1;
                this = (EKSDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                missingACMPermissions = (String)v1;
                $continuation.L$0 = missingACMPermissions;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = this.cloudfrontHandler.getMissingCloudfrontPermission(cloudfrontDomain, (Continuation<? super String>)$continuation);
                if (v2 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl47
            }
            case 3: {
                missingACMPermissions = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl47:
                // 2 sources

                missingCloudfrontPermissions = (String)v2;
                return missingACMPermissions + missingCloudfrontPermissions;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object requestHubCert(@NotNull String hubDomainName, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        return new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, null, 2, null);
    }

    @Override
    @NotNull
    public DNSValidationStatusTypeDTO toDTO(@NotNull DNSValidator.CnameStatus $this$toDTO) {
        return DomainHandler.DefaultImpls.toDTO(this, $this$toDTO);
    }

    public static final /* synthetic */ Object access$handleRequestCertException(EKSDomainHandler $this, Exception e, String errorMessage, Continuation $completion) {
        return $this.handleRequestCertException(e, errorMessage, (Continuation<? super CertificateCreationResultDTO>)$completion);
    }

    public static final /* synthetic */ Object access$getDNSRecords(EKSDomainHandler $this, String targetDNSRecordValue, String certArn, String domainName, boolean isTenant, Continuation $completion) {
        return $this.getDNSRecords(targetDNSRecordValue, certArn, domainName, isTenant, (Continuation<? super DomainRecordsDTO>)$completion);
    }

    public static final /* synthetic */ Object access$getMissingPermissions(EKSDomainHandler $this, Continuation $completion) {
        return $this.getMissingPermissions((Continuation<? super String>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/EKSDomainHandler$Companion;", "", "()V", "ACCESS_DENIED_STATUS_CODE", "", "CAA_FAILURE_MSG", "", "CERTIFICATES_PER_ALB", "DEFAULT_MAX_ALLOWED_CERT_COUNT", "RESERVED_CERTIFICATE_COUNT", "US_EAST_ONE", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

