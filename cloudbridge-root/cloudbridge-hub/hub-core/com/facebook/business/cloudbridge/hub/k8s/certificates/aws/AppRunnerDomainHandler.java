/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.ACMManager
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator$CnameStatus
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper$OptimalAndFallbackDomain
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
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
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  io.vertx.core.Future
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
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
 *  software.amazon.awssdk.core.exception.SdkServiceException
 *  software.amazon.awssdk.services.acm.model.CertificateDetail
 *  software.amazon.awssdk.services.acm.model.RenewalEligibility
 *  software.amazon.awssdk.services.apprunner.AppRunnerClient
 *  software.amazon.awssdk.services.apprunner.model.AssociateCustomDomainRequest
 *  software.amazon.awssdk.services.apprunner.model.CustomDomain
 *  software.amazon.awssdk.services.apprunner.model.CustomDomainAssociationStatus
 *  software.amazon.awssdk.services.apprunner.model.DescribeCustomDomainsRequest
 *  software.amazon.awssdk.services.apprunner.model.DescribeCustomDomainsResponse
 *  software.amazon.awssdk.services.apprunner.model.DisassociateCustomDomainRequest
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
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
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareSnippetCreator;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateCountsDTO;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateCountsFetchStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.TenantDataRoutingEnabledStatusDTO;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerDomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.CloudfrontHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSDomainHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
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
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.vertx.core.Future;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.time.Clock;
import java.time.Duration;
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
import software.amazon.awssdk.core.exception.SdkServiceException;
import software.amazon.awssdk.services.acm.model.CertificateDetail;
import software.amazon.awssdk.services.acm.model.RenewalEligibility;
import software.amazon.awssdk.services.apprunner.AppRunnerClient;
import software.amazon.awssdk.services.apprunner.model.AssociateCustomDomainRequest;
import software.amazon.awssdk.services.apprunner.model.CustomDomain;
import software.amazon.awssdk.services.apprunner.model.CustomDomainAssociationStatus;
import software.amazon.awssdk.services.apprunner.model.DescribeCustomDomainsRequest;
import software.amazon.awssdk.services.apprunner.model.DescribeCustomDomainsResponse;
import software.amazon.awssdk.services.apprunner.model.DisassociateCustomDomainRequest;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00cc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 a2\u00020\u0001:\u0001aBw\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\u0002\u0010\u001eJ\u001e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020!H\u0082@\u00a2\u0006\u0002\u0010'J\u000e\u0010(\u001a\u00020)H\u0096@\u00a2\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020!H\u0096@\u00a2\u0006\u0002\u0010-J\u000e\u0010.\u001a\u00020/H\u0086@\u00a2\u0006\u0002\u0010*J \u00100\u001a\u00020/2\u0006\u0010&\u001a\u00020!2\b\b\u0002\u00101\u001a\u000202H\u0082@\u00a2\u0006\u0002\u00103J(\u00104\u001a\u0002052\u0006\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020!2\b\b\u0002\u00106\u001a\u000202H\u0086@\u00a2\u0006\u0002\u00107J\u000e\u00108\u001a\u000209H\u0096@\u00a2\u0006\u0002\u0010*J\u000e\u0010:\u001a\u00020;H\u0096@\u00a2\u0006\u0002\u0010*J(\u0010<\u001a\u00020!2\u0006\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020!2\b\b\u0002\u00106\u001a\u000202H\u0086@\u00a2\u0006\u0002\u00107J\u000e\u0010=\u001a\u00020/H\u0096@\u00a2\u0006\u0002\u0010*J\u000e\u0010>\u001a\u00020?H\u0082@\u00a2\u0006\u0002\u0010*J\u000e\u0010@\u001a\u000205H\u0096@\u00a2\u0006\u0002\u0010*J\u000e\u0010A\u001a\u00020/H\u0082@\u00a2\u0006\u0002\u0010*J\u000e\u0010B\u001a\u000205H\u0082@\u00a2\u0006\u0002\u0010*J\u0016\u0010C\u001a\u00020/2\u0006\u0010,\u001a\u00020!H\u0096@\u00a2\u0006\u0002\u0010-J\u0016\u0010D\u001a\u0002052\u0006\u0010,\u001a\u00020!H\u0096@\u00a2\u0006\u0002\u0010-J\u0016\u0010E\u001a\u0002022\u0006\u0010F\u001a\u00020!H\u0096@\u00a2\u0006\u0002\u0010-J&\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020!2\u0006\u0010J\u001a\u00020!2\u0006\u0010F\u001a\u00020!H\u0096@\u00a2\u0006\u0002\u0010KJ\u000e\u0010L\u001a\u00020MH\u0096@\u00a2\u0006\u0002\u0010*J\u0016\u0010N\u001a\u0002022\u0006\u0010O\u001a\u00020PH\u0096@\u00a2\u0006\u0002\u0010QJ&\u0010R\u001a\u00020$2\u0006\u0010S\u001a\u00020!2\u0006\u0010,\u001a\u00020!2\u0006\u0010F\u001a\u00020!H\u0082@\u00a2\u0006\u0002\u0010KJ\u001e\u0010T\u001a\u00020!2\u0006\u0010&\u001a\u00020!2\u0006\u0010U\u001a\u00020!H\u0082@\u00a2\u0006\u0002\u0010'J\u0016\u0010V\u001a\u00020W2\u0006\u0010&\u001a\u00020!H\u0096@\u00a2\u0006\u0002\u0010-J\u001e\u0010X\u001a\u00020W2\u0006\u0010&\u001a\u00020!2\u0006\u0010U\u001a\u00020!H\u0086@\u00a2\u0006\u0002\u0010'J\u0016\u0010Y\u001a\u00020W2\u0006\u0010Z\u001a\u00020!H\u0096@\u00a2\u0006\u0002\u0010-J\u001e\u0010[\u001a\u00020W2\u0006\u0010,\u001a\u00020!2\u0006\u0010&\u001a\u00020!H\u0096@\u00a2\u0006\u0002\u0010'J\u001e\u0010\\\u001a\u00020W2\u0006\u0010&\u001a\u00020!2\u0006\u0010]\u001a\u00020!H\u0096@\u00a2\u0006\u0002\u0010'J\u001e\u0010^\u001a\u00020W2\u0006\u0010,\u001a\u00020!2\u0006\u0010&\u001a\u00020!H\u0082@\u00a2\u0006\u0002\u0010'J\u0016\u0010_\u001a\u0002022\u0006\u0010`\u001a\u00020!H\u0086@\u00a2\u0006\u0002\u0010-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006b"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerDomainHandler;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;", "cloudfrontHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontHandler;", "acmManager", "Lcom/facebook/business/cloudbridge/aws/ACMManager;", "eksDomainHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/EKSDomainHandler;", "appRunnerClient", "Lsoftware/amazon/awssdk/services/apprunner/AppRunnerClient;", "openBridgeClientDomainService", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "infraTelemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "dnsValidator", "Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "cloudflareSnippetCreator", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareSnippetCreator;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "(Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontHandler;Lcom/facebook/business/cloudbridge/aws/ACMManager;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/EKSDomainHandler;Lsoftware/amazon/awssdk/services/apprunner/AppRunnerClient;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareSnippetCreator;Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;)V", "dnsRecordExistsCache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DNSValidationStatusTypeDTO;", "cleanUpPrimaryDomain", "", "capigServiceArn", "domainName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCertificate", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTenantCertificate", "tenantId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCapigDNSRecords", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DomainRecordsDTO;", "getCapigDNSRecordsInternal", "isTenant", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCapigDomainManageStatus", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainManageStatusTypeDTO;", "isCloudflareTenant", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCertStatus", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateDetailDTO;", "getCertificateCounts", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateCountsDTO;", "getCustomDomainAssociationStatus", "getDNSRecords", "getDescribeCustomDomainsResult", "Lsoftware/amazon/awssdk/services/apprunner/model/DescribeCustomDomainsResponse;", "getDomainManageStatus", "getHubDNSRecords", "getHubDomainManageStatus", "getTenantDNSRecords", "getTenantDomainManageStatus", "isAuthorizedToIssueCertificate", "domain", "isCloudflareSnippetAvailable", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CloudflareSnippetCreationResultDTO;", "token", "zoneId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isTenantDataRoutingEnabled", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/TenantDataRoutingEnabledStatusDTO;", "isTenantDomainActive", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishInfraTelemetry", "status", "requestApprunnerCertficateInternal", "serviceArn", "requestCert", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateCreationResultDTO;", "requestGeneralCert", "requestHubCert", "hubDomainName", "requestTenantCert", "requestWildcardCert", "cdnDomainName", "updateIngressDomainForTenant", "validateConnectionToInstance", "primaryDomain", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAppRunnerDomainHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppRunnerDomainHandler.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerDomainHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,937:1\n774#2:938\n865#2,2:939\n295#2,2:941\n774#2:943\n865#2,2:944\n1557#2:946\n1628#2,3:947\n1557#2:950\n1628#2,3:951\n774#2:956\n865#2,2:957\n37#3,2:954\n*S KotlinDebug\n*F\n+ 1 AppRunnerDomainHandler.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerDomainHandler\n*L\n157#1:938\n157#1:939,2\n296#1:941,2\n468#1:943\n468#1:944,2\n479#1:946\n479#1:947,3\n487#1:950\n487#1:951,3\n654#1:956\n654#1:957,2\n515#1:954,2\n*E\n"})
public final class AppRunnerDomainHandler
implements DomainHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudfrontHandler cloudfrontHandler;
    @NotNull
    private final ACMManager acmManager;
    @NotNull
    private final EKSDomainHandler eksDomainHandler;
    @NotNull
    private final AppRunnerClient appRunnerClient;
    @NotNull
    private final OpenBridgeClientDomainService openBridgeClientDomainService;
    @NotNull
    private final InfraTelemetryPublisher infraTelemetryPublisher;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final DNSValidator dnsValidator;
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final ClusterDataService clusterDataService;
    @NotNull
    private final CloudflareSnippetCreator cloudflareSnippetCreator;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final AsyncLoadingCache<String, DNSValidationStatusTypeDTO> dnsRecordExistsCache;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static long SLEEP_DURATION_IN_MILLIS = 1000L;
    private static int POLLING_TIME_LIMIT_IN_MILLIS = 20000;
    private static final long DNS_CACHE_TIMEOUT_SECONDS = 600L;
    private static final int APPRUNNER_MAX_DOMAINS = 5;
    private static final int RESERVED_CERTIFICATE_COUNT = 2;

    @Inject
    public AppRunnerDomainHandler(@NotNull CloudfrontHandler cloudfrontHandler, @NotNull ACMManager acmManager, @NotNull EKSDomainHandler eksDomainHandler, @NotNull AppRunnerClient appRunnerClient, @NotNull OpenBridgeClientDomainService openBridgeClientDomainService, @NotNull InfraTelemetryPublisher infraTelemetryPublisher, @NotNull ConfigDao configDao, @NotNull DNSValidator dnsValidator, @NotNull TenantManager tenantManager, @NotNull ClusterMetadata clusterMetadata, @NotNull ClusterDataService clusterDataService, @NotNull CloudflareSnippetCreator cloudflareSnippetCreator, @NotNull WebClient webClient, @NotNull DomainHelper domainHelper) {
        Intrinsics.checkNotNullParameter((Object)cloudfrontHandler, (String)"cloudfrontHandler");
        Intrinsics.checkNotNullParameter((Object)acmManager, (String)"acmManager");
        Intrinsics.checkNotNullParameter((Object)eksDomainHandler, (String)"eksDomainHandler");
        Intrinsics.checkNotNullParameter((Object)appRunnerClient, (String)"appRunnerClient");
        Intrinsics.checkNotNullParameter((Object)openBridgeClientDomainService, (String)"openBridgeClientDomainService");
        Intrinsics.checkNotNullParameter((Object)infraTelemetryPublisher, (String)"infraTelemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)dnsValidator, (String)"dnsValidator");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        Intrinsics.checkNotNullParameter((Object)cloudflareSnippetCreator, (String)"cloudflareSnippetCreator");
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        this.cloudfrontHandler = cloudfrontHandler;
        this.acmManager = acmManager;
        this.eksDomainHandler = eksDomainHandler;
        this.appRunnerClient = appRunnerClient;
        this.openBridgeClientDomainService = openBridgeClientDomainService;
        this.infraTelemetryPublisher = infraTelemetryPublisher;
        this.configDao = configDao;
        this.dnsValidator = dnsValidator;
        this.tenantManager = tenantManager;
        this.clusterMetadata = clusterMetadata;
        this.clusterDataService = clusterDataService;
        this.cloudflareSnippetCreator = cloudflareSnippetCreator;
        this.webClient = webClient;
        this.domainHelper = domainHelper;
        Caffeine caffeine = Caffeine.newBuilder().expireAfterWrite(Duration.ofSeconds(600L));
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"expireAfterWrite(...)");
        this.dnsRecordExistsCache = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ AppRunnerDomainHandler this$0;
            {
                this.this$0 = $receiver;
            }

            /*
             * Unable to fully structure code
             */
            public final Object load(String var1_1, Continuation<? super DNSValidationStatusTypeDTO> $completion) {
                if (!($completion instanceof dnsRecordExistsCache.load.1)) ** GOTO lbl-1000
                var7_3 = $completion;
                if ((var7_3.label & -2147483648) != 0) {
                    var7_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        Object L$0;
                        /* synthetic */ Object result;
                        final /* synthetic */ dnsRecordExistsCache.1<K, V> this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        public final Object invokeSuspend(Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.load(null, (Continuation<DNSValidationStatusTypeDTO>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var4_6 = new String[]{":"};
                        concatenatedRecordsList = StringsKt.split$default((CharSequence)((CharSequence)concatenatedRecords), (String[])var4_6, (boolean)false, (int)0, (int)6, null);
                        var5_8 = this.this$0;
                        $continuation.L$0 = var5_8;
                        $continuation.label = 1;
                        v0 = AppRunnerDomainHandler.access$getDnsValidator$p(this.this$0).cNameValidation((String)concatenatedRecordsList.get(0), (String)concatenatedRecordsList.get(1), (Continuation)$continuation);
                        if (v0 == var8_5) {
                            return var8_5;
                        }
                        ** GOTO lbl25
                    }
                    case 1: {
                        var5_8 = (AppRunnerDomainHandler)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl25:
                        // 2 sources

                        return var5_8.toDTO((DNSValidator.CnameStatus)v0);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object requestCert(@NotNull String var1_1, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        if (!($completion instanceof requestCert.1)) ** GOTO lbl-1000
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
                final /* synthetic */ AppRunnerDomainHandler this$0;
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
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.label = 1;
                v0 = this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                serviceArn = (String)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.label = 2;
                v1 = this.requestGeneralCert(domainName, serviceArn, (Continuation<? super CertificateCreationResultDTO>)$continuation);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl37
            }
            case 2: {
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                if ((certificateCreationResultDTO = (CertificateCreationResultDTO)v1).getCertStatus() == CertificateStatusTypeDTO.PENDING_VALIDATION) {
                    $continuation.L$0 = certificateCreationResultDTO;
                    $continuation.L$1 = null;
                    $continuation.label = 3;
                    v2 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)new Function1<DomainConfig, DomainConfig>(domainName){
                        final /* synthetic */ String $domainName;
                        {
                            this.$domainName = $domainName;
                            super(1);
                        }

                        public final DomainConfig invoke(DomainConfig it) {
                            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                            return DomainConfig.copy$default((DomainConfig)it, (String)this.$domainName, null, null, null, null, null, null, (boolean)false, (boolean)false, (boolean)false, (int)1022, null);
                        }
                    }, (Continuation)$continuation);
                    if (v2 == var7_5) {
                        return var7_5;
                    }
                }
                ** GOTO lbl49
            }
            case 3: {
                certificateCreationResultDTO = (CertificateCreationResultDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl49:
                // 2 sources

                return certificateCreationResultDTO;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object requestHubCert(@NotNull String var1_1, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        if (!($completion instanceof requestHubCert.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.requestHubCert(null, (Continuation<? super CertificateCreationResultDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = hubDomainName.substring(StringsKt.indexOf$default((CharSequence)hubDomainName, (char)'.', (int)0, (boolean)false, (int)6, null));
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"substring(...)");
                root = v0;
                var5_8 = 42;
                wildCardDomain = (char)var5_8 + root;
                v1 = root.substring(1);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"substring(...)");
                rootDomain = v1;
                $continuation.L$0 = this;
                $continuation.L$1 = hubDomainName;
                $continuation.label = 1;
                v2 = this.acmManager.createCertificateInCloudfrontWithAlternativeDomain(wildCardDomain, rootDomain, (Continuation)$continuation);
                ** if (v2 != var9_5) goto lbl28
lbl27:
                // 1 sources

                return var9_5;
lbl28:
                // 1 sources

                ** GOTO lbl36
            }
            case 1: {
                hubDomainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl36:
                // 2 sources

                certArn = (String)v2;
                $continuation.L$0 = this;
                $continuation.L$1 = hubDomainName;
                $continuation.label = 2;
                v3 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Function1)new Function1<CloudfrontCertificateConfig, CloudfrontCertificateConfig>(certArn){
                    final /* synthetic */ String $certArn;
                    {
                        this.$certArn = $certArn;
                        super(1);
                    }

                    public final CloudfrontCertificateConfig invoke(CloudfrontCertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CloudfrontCertificateConfig.copy$default((CloudfrontCertificateConfig)it, (String)this.$certArn, null, null, null, (long)0L, (long)0L, null, (boolean)false, (int)254, null);
                    }
                }, (Continuation)$continuation);
                ** if (v3 != var9_5) goto lbl43
lbl42:
                // 1 sources

                return var9_5;
lbl43:
                // 1 sources

                ** GOTO lbl51
            }
            case 2: {
                hubDomainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl51:
                // 2 sources

                $continuation.L$0 = hubDomainName;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v4 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)new Function1<DomainConfig, DomainConfig>(hubDomainName){
                    final /* synthetic */ String $hubDomainName;
                    {
                        this.$hubDomainName = $hubDomainName;
                        super(1);
                    }

                    public final DomainConfig invoke(DomainConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        String string = DomainManageStatusTypeDTO.DOMAIN_SELECTED.toString();
                        return DomainConfig.copy$default((DomainConfig)it, null, null, null, null, (String)string, null, (String)this.$hubDomainName, (boolean)false, (boolean)false, (boolean)false, (int)943, null);
                    }
                }, (Continuation)$continuation);
                ** if (v4 != var9_5) goto lbl57
lbl56:
                // 1 sources

                return var9_5;
lbl57:
                // 1 sources

                ** GOTO lbl64
            }
            case 3: {
                hubDomainName = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl64:
                    // 2 sources

                    return new CertificateCreationResultDTO(CertificateStatusTypeDTO.PENDING_VALIDATION, null, 2, null);
                }
                catch (Exception e) {
                    AppRunnerDomainHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(hubDomainName, e){
                        final /* synthetic */ String $hubDomainName;
                        final /* synthetic */ Exception $e;
                        {
                            this.$hubDomainName = $hubDomainName;
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to link domain " + this.$hubDomainName + " with Service, with error message " + this.$e.getMessage();
                        }
                    });
                    statusType = CertificateStatusTypeDTO.NOT_CREATED;
                    v5 = e.getMessage();
                    if (v5 == null) {
                        v5 = "";
                    }
                    failureReason = v5;
                    return new CertificateCreationResultDTO(statusType, failureReason);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object requestWildcardCert(@NotNull String domainName, @NotNull String cdnDomainName, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        return new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, null, 2, null);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object requestGeneralCert(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        if (!($completion instanceof requestGeneralCert.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.requestGeneralCert(null, null, (Continuation<? super CertificateCreationResultDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                customDomainList = this.appRunnerClient.describeCustomDomains((DescribeCustomDomainsRequest)DescribeCustomDomainsRequest.builder().serviceArn(serviceArn).build());
                var6_10 = customDomainList.customDomains();
                Intrinsics.checkNotNullExpressionValue((Object)var6_10, (String)"customDomains(...)");
                $this$filter$iv = var6_10;
                $i$f$filter = false;
                var8_14 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (CustomDomain)element$iv$iv;
                    $i$a$-filter-AppRunnerDomainHandler$requestGeneralCert$customDomains$1 = false;
                    if (!it.domainName().equals(domainName)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                customDomains = (List)destination$iv$iv;
                if (!customDomains.isEmpty()) {
                    statusType = CertificateStatusTypeDTO.PENDING_VALIDATION;
                    return new CertificateCreationResultDTO(statusType, null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = serviceArn;
                $continuation.label = 1;
                v0 = this.requestApprunnerCertficateInternal(domainName, serviceArn, (Continuation<? super String>)$continuation);
                ** if (v0 != var17_6) goto lbl40
lbl39:
                // 1 sources

                return var17_6;
lbl40:
                // 1 sources

                ** GOTO lbl49
            }
            case 1: {
                serviceArn = (String)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl49:
                // 2 sources

                customDomainStatus = (String)v0;
                if (!StringsKt.equals((String)CustomDomainAssociationStatus.PENDING_CERTIFICATE_DNS_VALIDATION.toString(), (String)customDomainStatus, (boolean)true) && !StringsKt.equals((String)CustomDomainAssociationStatus.ACTIVE.toString(), (String)customDomainStatus, (boolean)true)) ** GOTO lbl54
                statusType = CertificateStatusTypeDTO.PENDING_VALIDATION;
                v1 = new CertificateCreationResultDTO(statusType, null, 2, null);
                ** GOTO lbl72
lbl54:
                // 1 sources

                statusType = CertificateStatusTypeDTO.NOT_CREATED;
                $continuation.L$0 = domainName;
                $continuation.L$1 = serviceArn;
                $continuation.L$2 = statusType;
                $continuation.label = 2;
                v2 = this.cleanUpPrimaryDomain(serviceArn, domainName, (Continuation<? super Unit>)$continuation);
                ** if (v2 != var17_6) goto lbl62
lbl61:
                // 1 sources

                return var17_6;
lbl62:
                // 1 sources

                ** GOTO lbl71
            }
            case 2: {
                statusType = (CertificateStatusTypeDTO)$continuation.L$2;
                serviceArn = (String)$continuation.L$1;
                domainName = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl71:
                    // 2 sources

                    v1 = new CertificateCreationResultDTO(statusType, "Network time out. Please try again");
lbl72:
                    // 2 sources

                    return v1;
                }
                catch (SdkServiceException e) {
                    AppRunnerDomainHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(domainName, serviceArn){
                        final /* synthetic */ String $domainName;
                        final /* synthetic */ String $serviceArn;
                        {
                            this.$domainName = $domainName;
                            this.$serviceArn = $serviceArn;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to link domain " + this.$domainName + " with " + this.$serviceArn + " Service";
                        }
                    });
                    statusType = CertificateStatusTypeDTO.NOT_CREATED;
                    v3 = e.getMessage();
                    if (v3 == null) {
                        v3 = "";
                    }
                    return new CertificateCreationResultDTO(statusType, v3);
                }
                catch (Exception e) {
                    AppRunnerDomainHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(domainName, serviceArn){
                        final /* synthetic */ String $domainName;
                        final /* synthetic */ String $serviceArn;
                        {
                            this.$domainName = $domainName;
                            this.$serviceArn = $serviceArn;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to link domain " + this.$domainName + " with " + this.$serviceArn + "$ Service";
                        }
                    });
                    statusType = CertificateStatusTypeDTO.NOT_CREATED;
                    return new CertificateCreationResultDTO(statusType, null, 2, null);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object requestApprunnerCertficateInternal(String var1_1, String var2_2, Continuation<? super String> $completion) {
        if (!($completion instanceof requestApprunnerCertficateInternal.1)) ** GOTO lbl-1000
        var12_4 = $completion;
        if ((var12_4.label & -2147483648) != 0) {
            var12_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                long J$0;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppRunnerDomainHandler.access$requestApprunnerCertficateInternal(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                associateCustomDomainRequest = (AssociateCustomDomainRequest)AssociateCustomDomainRequest.builder().domainName(domainName).serviceArn(serviceArn).enableWWWSubdomain(Boxing.boxBoolean((boolean)false)).build();
                associateCustomDomainResult = this.appRunnerClient.associateCustomDomain(associateCustomDomainRequest);
                customDomainStatus = associateCustomDomainResult.customDomain().statusAsString();
                pollingCountLimit = (long)AppRunnerDomainHandler.POLLING_TIME_LIMIT_IN_MILLIS / AppRunnerDomainHandler.SLEEP_DURATION_IN_MILLIS;
lbl16:
                // 2 sources

                while (!StringsKt.equals((String)CustomDomainAssociationStatus.PENDING_CERTIFICATE_DNS_VALIDATION.toString(), (String)customDomainStatus, (boolean)true) && pollingCountLimit > 0L) {
                    Thread.sleep(AppRunnerDomainHandler.SLEEP_DURATION_IN_MILLIS);
                    var9_11 = pollingCountLimit;
                    pollingCountLimit = var9_11 + -1L;
                    $continuation.L$0 = this;
                    $continuation.L$1 = domainName;
                    $continuation.L$2 = serviceArn;
                    $continuation.J$0 = pollingCountLimit;
                    $continuation.label = 1;
                    v0 = AppRunnerDomainHandler.getCustomDomainAssociationStatus$default(this, domainName, serviceArn, false, (Continuation)$continuation, 4, null);
                    if (v0 == var13_6) {
                        return var13_6;
                    }
                    ** GOTO lbl37
                }
                break;
            }
            case 1: {
                pollingCountLimit = $continuation.J$0;
                serviceArn = (String)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl37:
                // 2 sources

                customDomainStatus = (String)v0;
                ** GOTO lbl16
            }
        }
        var9_12 = customDomainStatus;
        Intrinsics.checkNotNull((Object)var9_12);
        return var9_12;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getHubDomainManageStatus(Continuation<? super DomainManageStatusTypeDTO> $completion) {
        if (!($completion instanceof getHubDomainManageStatus.1)) ** GOTO lbl-1000
        var9_2 = $completion;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppRunnerDomainHandler.access$getHubDomainManageStatus(this.this$0, (Continuation)this);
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
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                hubDomainName = ((DomainConfig)v0).getHubPrimaryDomainName();
                $continuation.L$0 = this;
                $continuation.L$1 = hubDomainName;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v1 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                hubDomainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                hubFallbackDomain = ((DomainConfig)v1).getHubDomainName();
                $continuation.L$0 = this;
                $continuation.L$1 = hubDomainName;
                $continuation.L$2 = hubFallbackDomain;
                $continuation.label = 3;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
                if (v2 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl50
            }
            case 3: {
                hubFallbackDomain = (String)$continuation.L$2;
                hubDomainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl50:
                // 2 sources

                hubServiceArn = ((CloudfrontCertificateConfig)v2).getCertificateARN();
                if (StringsKt.isBlank((CharSequence)hubDomainName) || (var5_8 = (CharSequence)hubServiceArn) == null || StringsKt.isBlank((CharSequence)var5_8) != false) {
                    return DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED;
                }
                cloudfrontCertDetail = this.acmManager.getCertDetail(hubServiceArn);
                v3 = cloudfrontCertDetail.statusAsString();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"statusAsString(...)");
                if (CertificateStatusTypeDTO.Companion.from(v3) == CertificateStatusTypeDTO.NOT_CREATED) {
                    return DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED;
                }
                v4 = cloudfrontCertDetail.statusAsString();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"statusAsString(...)");
                if (CertificateStatusTypeDTO.Companion.from(v4) == CertificateStatusTypeDTO.PENDING_VALIDATION) {
                    return DomainManageStatusTypeDTO.DOMAIN_SELECTED;
                }
                v5 = cloudfrontCertDetail.statusAsString();
                Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"statusAsString(...)");
                if (CertificateStatusTypeDTO.Companion.from(v5) != CertificateStatusTypeDTO.ISSUED) break;
                $continuation.L$0 = this;
                $continuation.L$1 = hubDomainName;
                $continuation.L$2 = hubFallbackDomain;
                $continuation.L$3 = cloudfrontCertDetail;
                $continuation.label = 4;
                v6 = this.cloudfrontHandler.associateDomainToCloudfront(hubDomainName, hubFallbackDomain, hubServiceArn, (Continuation<? super Boolean>)$continuation);
                if (v6 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl81
            }
            case 4: {
                cloudfrontCertDetail = (CertificateDetail)$continuation.L$3;
                hubFallbackDomain = (String)$continuation.L$2;
                hubDomainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl81:
                // 2 sources

                var7_9 = this.dnsRecordExistsCache.get((Object)(hubDomainName + ":" + hubFallbackDomain));
                Intrinsics.checkNotNullExpressionValue((Object)var7_9, (String)"get(...)");
                $continuation.L$0 = cloudfrontCertDetail;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 5;
                v7 = FutureKt.await((CompletionStage)var7_9, (Continuation)$continuation);
                if (v7 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl96
            }
            case 5: {
                cloudfrontCertDetail = (CertificateDetail)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl96:
                // 2 sources

                if ((dnsValidationStatusTypeDTO = (DNSValidationStatusTypeDTO)v7) == DNSValidationStatusTypeDTO.VALIDATED && Intrinsics.areEqual((Object)cloudfrontCertDetail.renewalEligibility().toString(), (Object)RenewalEligibility.ELIGIBLE.toString())) {
                    return DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW;
                }
                return DomainManageStatusTypeDTO.DOMAIN_SELECTED;
            }
        }
        AppRunnerDomainHandler.logger.info((Function0)new Function0<Object>(cloudfrontCertDetail){
            final /* synthetic */ CertificateDetail $cloudfrontCertDetail;
            {
                this.$cloudfrontCertDetail = $cloudfrontCertDetail;
                super(0);
            }

            public final Object invoke() {
                return "Failed to get the hub domain management status, certArn Status is " + this.$cloudfrontCertDetail.status();
            }
        });
        return DomainManageStatusTypeDTO.DOMAIN_SELECTED;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCustomDomainAssociationStatus(@NotNull String var1_1, @NotNull String var2_2, boolean var3_3, @NotNull Continuation<? super String> $completion) {
        block9: {
            if (!($completion instanceof getCustomDomainAssociationStatus.1)) ** GOTO lbl-1000
            var16_5 = $completion;
            if ((var16_5.label & -2147483648) != 0) {
                var16_5.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    /* synthetic */ Object result;
                    final /* synthetic */ AppRunnerDomainHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.getCustomDomainAssociationStatus(null, null, false, (Continuation<? super String>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var17_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    describeCustomDomainsRequest = (DescribeCustomDomainsRequest)DescribeCustomDomainsRequest.builder().serviceArn((String)capigServiceArn).build();
                    if (isCloudflareTenant == false) break;
                    $continuation.label = 1;
                    v0 = this.validateConnectionToInstance((String)domainName, (Continuation<? super Boolean>)$continuation);
                    if (v0 == var17_7) {
                        return var17_7;
                    }
                    ** GOTO lbl22
                }
                case 1: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl22:
                    // 2 sources

                    if (tenantDomainStatus = ((Boolean)v0).booleanValue()) {
                        v1 = CustomDomainAssociationStatus.ACTIVE.toString();
                        Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toString(...)");
                        return v1;
                    }
                    v2 = CustomDomainAssociationStatus.PENDING_CERTIFICATE_DNS_VALIDATION.toString();
                    Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"toString(...)");
                    return v2;
                }
            }
            describeCustomDomainsResult = this.appRunnerClient.describeCustomDomains(describeCustomDomainsRequest);
            v3 = describeCustomDomainsResult.customDomains();
            Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"customDomains(...)");
            $this$firstOrNull$iv = v3;
            $i$f$firstOrNull = false;
            for (T element$iv : $this$firstOrNull$iv) {
                it = (CustomDomain)element$iv;
                $i$a$-firstOrNull-AppRunnerDomainHandler$getCustomDomainAssociationStatus$2 = false;
                if (!Intrinsics.areEqual((Object)it.domainName(), (Object)domainName)) continue;
                v4 = element$iv;
                break block9;
            }
            v4 = null;
        }
        var8_17 = v4;
        var7_18 = var8_17 != null ? var8_17.statusAsString() : null;
        return var7_18 == null ? "NOT_CREATED" : var7_18;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getCustomDomainAssociationStatus$default(AppRunnerDomainHandler appRunnerDomainHandler, String string, String string2, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            bl = false;
        }
        return appRunnerDomainHandler.getCustomDomainAssociationStatus(string, string2, bl, (Continuation<? super String>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getDomainManageStatus(@NotNull Continuation<? super DomainManageStatusTypeDTO> $completion) {
        if (!($completion instanceof getDomainManageStatus.1)) ** GOTO lbl-1000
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
                final /* synthetic */ AppRunnerDomainHandler this$0;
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
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                domainName = ((DomainConfig)v0).getPrimaryDomainName();
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.label = 2;
                v1 = this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", (Continuation)$continuation);
                if (v1 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                capigServiceArn = (String)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = AppRunnerDomainHandler.getCapigDomainManageStatus$default(this, domainName, capigServiceArn, false, (Continuation)$continuation, 4, null);
                if (v2 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl47
            }
            case 3: {
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl47:
                // 2 sources

                capigDomainStatus = (DomainManageStatusTypeDTO)v2;
                $continuation.L$0 = capigDomainStatus;
                $continuation.label = 4;
                v3 = this.getHubDomainManageStatus((Continuation<? super DomainManageStatusTypeDTO>)$continuation);
                if (v3 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl58
            }
            case 4: {
                capigDomainStatus = (DomainManageStatusTypeDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl58:
                // 2 sources

                hubDomainStatus = (DomainManageStatusTypeDTO)v3;
                if (capigDomainStatus == DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED || hubDomainStatus == DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED) {
                    return DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED;
                }
                if (capigDomainStatus == DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW && hubDomainStatus == DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW) {
                    return DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW;
                }
                return DomainManageStatusTypeDTO.DOMAIN_SELECTED;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object getCapigDomainManageStatus(@NotNull String var1_1, @NotNull String var2_2, boolean var3_3, @NotNull Continuation<? super DomainManageStatusTypeDTO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[SWITCH], 11[CASE]], but top level block is 4[TRYBLOCK]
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

    public static /* synthetic */ Object getCapigDomainManageStatus$default(AppRunnerDomainHandler appRunnerDomainHandler, String string, String string2, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            bl = false;
        }
        return appRunnerDomainHandler.getCapigDomainManageStatus(string, string2, bl, (Continuation<? super DomainManageStatusTypeDTO>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object cleanUpPrimaryDomain(String var1_1, String var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof cleanUpPrimaryDomain.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppRunnerDomainHandler.access$cleanUpPrimaryDomain(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                try {
                    disassociateCustomDomainRequest = (DisassociateCustomDomainRequest)DisassociateCustomDomainRequest.builder().serviceArn((String)capigServiceArn).domainName((String)domainName).build();
                    this.appRunnerClient.disassociateCustomDomain(disassociateCustomDomainRequest);
                }
                catch (SdkServiceException e) {
                    AppRunnerDomainHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                        final /* synthetic */ SdkServiceException $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Apprunner disassociation failed with the error " + this.$e.getMessage();
                        }
                    });
                }
                AppRunnerDomainHandler.logger.info((Function0)new Function0<Object>((String)domainName, (String)capigServiceArn){
                    final /* synthetic */ String $domainName;
                    final /* synthetic */ String $capigServiceArn;
                    {
                        this.$domainName = $domainName;
                        this.$capigServiceArn = $capigServiceArn;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Domain " + this.$domainName + " with serviceArn " + this.$capigServiceArn + " has been cleaned";
                    }
                });
                var5_9 = domainName;
                $continuation.L$0 = this;
                $continuation.L$1 = var5_9;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl34
            }
            case 1: {
                var5_9 = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl34:
                // 2 sources

                if (!Intrinsics.areEqual((Object)var5_9, (Object)((DomainConfig)v0).getPrimaryDomainName())) break;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)cleanUpPrimaryDomain.4.INSTANCE, (Continuation)$continuation);
                if (v1 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl45
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl45:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getDNSRecords(@NotNull Continuation<? super DomainRecordsDTO> $completion) {
        if (!($completion instanceof getDNSRecords.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerDomainHandler this$0;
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
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getCapigDNSRecords((Continuation<? super DomainRecordsDTO>)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                capigRecords = (DomainRecordsDTO)v0;
                $continuation.L$0 = capigRecords;
                $continuation.label = 2;
                v1 = this.getHubDNSRecords((Continuation<? super DomainRecordsDTO>)$continuation);
                if (v1 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl33
            }
            case 2: {
                capigRecords = (DomainRecordsDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                hubRecords = (DomainRecordsDTO)v1;
                return new DomainRecordsDTO((DomainRecordDTO[])ArraysKt.plus((Object[])capigRecords.getDomainRecords(), (Object[])hubRecords.getDomainRecords()));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getHubDNSRecords(Continuation<? super DomainRecordsDTO> $completion) {
        block18: {
            if (!($completion instanceof getHubDNSRecords.1)) ** GOTO lbl-1000
            var10_2 = $completion;
            if ((var10_2.label & -2147483648) != 0) {
                var10_2.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    /* synthetic */ Object result;
                    final /* synthetic */ AppRunnerDomainHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return AppRunnerDomainHandler.access$getHubDNSRecords(this.this$0, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.label = 1;
                    v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                    if (v0 == var11_4) {
                        return var11_4;
                    }
                    ** GOTO lbl22
                }
                case 1: {
                    this = (AppRunnerDomainHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl22:
                    // 2 sources

                    if (DomainSetupTypeDTO.Companion.from(domainSetupOption = (domainConfig = (DomainConfig)v0).getDomainSetUpOption()) != DomainSetupTypeDTO.CLOUDFLARE) break;
                    $continuation.L$0 = this;
                    $continuation.label = 2;
                    v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                    if (v1 == var11_4) {
                        return var11_4;
                    }
                    ** GOTO lbl33
                }
                case 2: {
                    this = (AppRunnerDomainHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl33:
                    // 2 sources

                    v2 = ((CloudflareConfig)v1).getHubDomain();
                    break block18;
                }
            }
            v2 = domainConfig.getHubPrimaryDomainName();
        }
        hubPrimaryDomainName = v2;
        $continuation.L$0 = this;
        $continuation.L$1 = hubPrimaryDomainName;
        $continuation.label = 3;
        v3 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
        if (v3 == var11_4) {
            return var11_4;
        }
        ** GOTO lbl50
        {
            case 3: {
                hubPrimaryDomainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl50:
                // 2 sources

                hubDomainName = ((DomainConfig)v3).getHubDomainName();
                $continuation.L$0 = this;
                $continuation.L$1 = hubPrimaryDomainName;
                $continuation.L$2 = hubDomainName;
                $continuation.label = 4;
                v4 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
                if (v4 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl65
            }
            case 4: {
                hubDomainName = (String)$continuation.L$2;
                hubPrimaryDomainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl65:
                // 2 sources

                if ((var7_10 = (CharSequence)(certArn = ((CloudfrontCertificateConfig)v4).getCertificateARN())) == null || StringsKt.isBlank((CharSequence)var7_10) != false) break;
                certDetail = this.acmManager.getCertDetail(certArn);
                certStatus = certDetail.statusAsString();
                Intrinsics.checkNotNull((Object)certStatus);
                if (CertificateStatusTypeDTO.Companion.from(certStatus) == CertificateStatusTypeDTO.ISSUED) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = hubPrimaryDomainName;
                    $continuation.L$2 = hubDomainName;
                    $continuation.L$3 = certDetail;
                    $continuation.label = 5;
                    v5 = this.cloudfrontHandler.associateDomainToCloudfront(hubPrimaryDomainName, hubDomainName, certArn, (Continuation<? super Boolean>)$continuation);
                    if (v5 == var11_4) {
                        return var11_4;
                    }
                }
                ** GOTO lbl86
            }
            case 5: {
                certDetail = (CertificateDetail)$continuation.L$3;
                hubDomainName = (String)$continuation.L$2;
                hubPrimaryDomainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl86:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 6;
                v6 = this.eksDomainHandler.getDNSRecordsFromCertDetail(hubDomainName, certDetail, hubPrimaryDomainName, (Continuation<? super DomainRecordsDTO>)$continuation);
                if (v6 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl98
            }
            case 6: {
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl98:
                // 2 sources

                return v6;
            }
        }
        return new DomainRecordsDTO(null, 1, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCapigDNSRecords(@NotNull Continuation<? super DomainRecordsDTO> $completion) {
        block11: {
            if (!($completion instanceof getCapigDNSRecords.1)) ** GOTO lbl-1000
            var6_2 = $completion;
            if ((var6_2.label & -2147483648) != 0) {
                var6_2.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ AppRunnerDomainHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.getCapigDNSRecords((Continuation<? super DomainRecordsDTO>)((Continuation)this));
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
                    this = (AppRunnerDomainHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl22:
                    // 2 sources

                    if (DomainSetupTypeDTO.Companion.from(domainSetupOption = (domainConfig = (DomainConfig)v0).getDomainSetUpOption()) != DomainSetupTypeDTO.CLOUDFLARE) break;
                    $continuation.L$0 = this;
                    $continuation.label = 2;
                    v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                    if (v1 == var7_4) {
                        return var7_4;
                    }
                    ** GOTO lbl33
                }
                case 2: {
                    this = (AppRunnerDomainHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl33:
                    // 2 sources

                    v2 = ((CloudflareConfig)v1).getDomain();
                    break block11;
                }
            }
            v2 = domainConfig.getPrimaryDomainName();
        }
        domainName = v2;
        $continuation.L$0 = null;
        $continuation.label = 3;
        v3 = AppRunnerDomainHandler.getCapigDNSRecordsInternal$default(this, domainName, false, (Continuation)$continuation, 2, null);
        if (v3 == var7_4) {
            return var7_4;
        }
        ** GOTO lbl47
        {
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl47:
                // 2 sources

                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object getCapigDNSRecordsInternal(String var1_1, boolean var2_2, Continuation<? super DomainRecordsDTO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[SWITCH], 8[CASE]], but top level block is 2[TRYBLOCK]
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

    static /* synthetic */ Object getCapigDNSRecordsInternal$default(AppRunnerDomainHandler appRunnerDomainHandler, String string, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        return appRunnerDomainHandler.getCapigDNSRecordsInternal(string, bl, (Continuation<? super DomainRecordsDTO>)continuation);
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object getCertStatus(@NotNull Continuation<? super CertificateDetailDTO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [13[CASE], 6[SWITCH]], but top level block is 5[TRYBLOCK]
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
    public Object deleteCertificate(@NotNull Continuation<? super CertificateStatusTypeDTO> $completion) {
        if (!($completion instanceof deleteCertificate.1)) ** GOTO lbl-1000
        var10_2 = $completion;
        if ((var10_2.label & -2147483648) != 0) {
            var10_2.label -= -2147483648;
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
                final /* synthetic */ AppRunnerDomainHandler this$0;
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
        var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                domainConfig = (DomainConfig)v0;
                domainName = domainConfig.getPrimaryDomainName();
                hubDomainName = domainConfig.getHubDomainName();
                hubPrimaryDomainName = domainConfig.getHubPrimaryDomainName();
                domainSetupOption = domainConfig.getDomainSetUpOption();
                if (StringsKt.isBlank((CharSequence)domainName) && StringsKt.isBlank((CharSequence)hubPrimaryDomainName)) {
                    return CertificateStatusTypeDTO.DELETED;
                }
                if (!(StringsKt.isBlank((CharSequence)domainName) == false)) ** GOTO lbl70
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = hubDomainName;
                $continuation.L$3 = hubPrimaryDomainName;
                $continuation.L$4 = domainSetupOption;
                $continuation.label = 2;
                v1 = this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", (Continuation)$continuation);
                if (v1 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl48
            }
            case 2: {
                domainSetupOption = (String)$continuation.L$4;
                hubPrimaryDomainName = (String)$continuation.L$3;
                hubDomainName = (String)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl48:
                // 2 sources

                capigServiceArn = (String)v1;
                disassociateCustomDomainRequest = (DisassociateCustomDomainRequest)DisassociateCustomDomainRequest.builder().domainName(domainName).serviceArn(capigServiceArn).build();
                this.appRunnerClient.disassociateCustomDomain(disassociateCustomDomainRequest);
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = hubDomainName;
                $continuation.L$3 = hubPrimaryDomainName;
                $continuation.L$4 = domainSetupOption;
                $continuation.label = 3;
                v2 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)deleteCertificate.2.INSTANCE, (Continuation)$continuation);
                if (v2 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl70
            }
            case 3: {
                domainSetupOption = (String)$continuation.L$4;
                hubPrimaryDomainName = (String)$continuation.L$3;
                hubDomainName = (String)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl70:
                // 3 sources

                if (StringsKt.isBlank((CharSequence)hubPrimaryDomainName) == false) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = domainName;
                    $continuation.L$2 = domainSetupOption;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.label = 4;
                    v3 = this.cloudfrontHandler.deleteAlias(hubDomainName, (Continuation<? super Boolean>)$continuation);
                    if (v3 == var11_4) {
                        return var11_4;
                    }
                }
                ** GOTO lbl87
            }
            case 4: {
                domainSetupOption = (String)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl87:
                // 2 sources

                if (Intrinsics.areEqual((Object)domainSetupOption, (Object)"CLOUDFLARE")) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = domainName;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.label = 5;
                    v4 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)deleteCertificate.3.INSTANCE, (Continuation)$continuation);
                    if (v4 == var11_4) {
                        return var11_4;
                    }
                }
                ** GOTO lbl103
            }
            case 5: {
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl103:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 6;
                v5 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Function1)deleteCertificate.4.INSTANCE, (Continuation)$continuation);
                if (v5 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl118
            }
            case 6: {
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl118:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.label = 7;
                v6 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Function1)deleteCertificate.5.INSTANCE, (Continuation)$continuation);
                if (v6 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl130
            }
            case 7: {
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl130:
                // 2 sources

                $continuation.L$0 = domainName;
                $continuation.L$1 = null;
                $continuation.label = 8;
                v7 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)deleteCertificate.6.INSTANCE, (Continuation)$continuation);
                if (v7 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl141
            }
            case 8: {
                domainName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl141:
                // 2 sources

                AppRunnerDomainHandler.logger.info((Function0)new Function0<Object>(domainName){
                    final /* synthetic */ String $domainName;
                    {
                        this.$domainName = $domainName;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Certificate delete successfully for primary domain " + this.$domainName;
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
        var25_3 = $completion;
        if ((var25_3.label & -2147483648) != 0) {
            var25_3.label -= -2147483648;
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
                final /* synthetic */ AppRunnerDomainHandler this$0;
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
        var29_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", (Continuation)$continuation);
                if (v0 == var29_5) {
                    return var29_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                capigServiceArn = (String)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = capigServiceArn;
                $continuation.label = 2;
                v1 = this.tenantManager.getRawTenant(tenantId, (Continuation)$continuation);
                if (v1 == var29_5) {
                    return var29_5;
                }
                ** GOTO lbl39
            }
            case 2: {
                capigServiceArn = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                if ((tenant = (Tenant)v1).getIngressDomains() == null || tenant.getIngressDomains().isEmpty()) {
                    AppRunnerDomainHandler.logger.warn((Function0)new Function0<Object>(tenantId){
                        final /* synthetic */ String $tenantId;
                        {
                            this.$tenantId = $tenantId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "No ingressDomains with ID " + this.$tenantId + " present";
                        }
                    });
                    return CertificateStatusTypeDTO.NOT_CREATED;
                }
                v2 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"getIngressDomains(...)");
                tenantIngressDomain = (TenantIngressDomain)CollectionsKt.first((List)v2);
                domainName = tenantIngressDomain.getIngressDomain();
                customDomainList = this.appRunnerClient.describeCustomDomains((DescribeCustomDomainsRequest)DescribeCustomDomainsRequest.builder().serviceArn(capigServiceArn).build());
                var9_11 = customDomainList.customDomains();
                Intrinsics.checkNotNullExpressionValue((Object)var9_11, (String)"customDomains(...)");
                $this$filter$iv = var9_11;
                $i$f$filter = false;
                var11_14 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (CustomDomain)element$iv$iv;
                    $i$a$-filter-AppRunnerDomainHandler$deleteTenantCertificate$customDomains$1 = false;
                    if (!it.domainName().equals(domainName)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                customDomains = (List)destination$iv$iv;
                if (!customDomains.isEmpty()) {
                    disassociateCustomDomainRequest = (DisassociateCustomDomainRequest)DisassociateCustomDomainRequest.builder().domainName(domainName).serviceArn(capigServiceArn).build();
                    this.appRunnerClient.disassociateCustomDomain(disassociateCustomDomainRequest);
                }
                tenantIngressDomain.setCertificateIdentifier(null);
                tenantIngressDomain.setDomainManageStatus(null);
                tenantIngressDomain.setIngressDomain("");
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = domainName;
                $continuation.label = 3;
                v3 = this.tenantManager.updateRawTenant(tenant, (Continuation)$continuation);
                if (v3 == var29_5) {
                    return var29_5;
                }
                ** GOTO lbl83
            }
            case 3: {
                domainName = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl83:
                // 2 sources

                v4 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getId(...)");
                Intrinsics.checkNotNull((Object)domainName);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = domainName;
                $continuation.label = 4;
                v5 = this.publishInfraTelemetry("DOMAIN_DELETED", v4, domainName, (Continuation<? super Unit>)$continuation);
                if (v5 == var29_5) {
                    return var29_5;
                }
                ** GOTO lbl100
            }
            case 4: {
                domainName = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl100:
                // 2 sources

                var22_22 = this.clusterMetadata.getInstanceId();
                var21_23 = tenant;
                var18_24 = this.openBridgeClientDomainService;
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = var18_24;
                $continuation.L$3 = var21_23;
                $continuation.L$4 = var22_22;
                $continuation.label = 5;
                v6 = this.domainHelper.getOptimalHostDomain((Continuation)$continuation);
                if (v6 == var29_5) {
                    return var29_5;
                }
                ** GOTO lbl121
            }
            case 5: {
                var22_22 = (String)$continuation.L$4;
                var21_23 = (Tenant)$continuation.L$3;
                var18_24 = (OpenBridgeClientDomainService)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl121:
                // 2 sources

                var23_25 = v6;
                var26_26 = (String)var23_25;
                var27_27 = var22_22;
                var28_28 = var21_23;
                var19_29 = new UpdateOBModel(var28_28, var27_27, var26_26);
                $continuation.L$0 = domainName;
                $continuation.L$1 = var18_24;
                $continuation.L$2 = var19_29;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 6;
                v7 = this.domainHelper.getFallbackHostDomain((Continuation)$continuation);
                if (v7 == var29_5) {
                    return var29_5;
                }
                ** GOTO lbl142
            }
            case 6: {
                var19_29 = (UpdateOBModel)$continuation.L$2;
                var18_24 = (OpenBridgeClientDomainService)$continuation.L$1;
                domainName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl142:
                // 2 sources

                var20_30 = v7;
                $continuation.L$0 = domainName;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 7;
                v8 = var18_24.updateOB(var19_29.setFallbackDomain((String)var20_30), (Continuation)$continuation);
                if (v8 == var29_5) {
                    return var29_5;
                }
                ** GOTO lbl155
            }
            case 7: {
                domainName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl155:
                // 2 sources

                if (!(updated = ((Boolean)v8).booleanValue())) {
                    return CertificateStatusTypeDTO.FAILED;
                }
                AppRunnerDomainHandler.logger.info((Function0)new Function0<Object>(domainName){
                    final /* synthetic */ String $domainName;
                    {
                        this.$domainName = $domainName;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Certificate delete successfully for primary domain " + this.$domainName;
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
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerDomainHandler this$0;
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
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = domainName;
                $continuation.label = 1;
                v0 = this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", (Continuation)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                domainName = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                serviceArn = (String)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = domainName;
                $continuation.L$3 = serviceArn;
                $continuation.label = 2;
                v1 = AppRunnerDomainHandler.getCustomDomainAssociationStatus$default(this, domainName, serviceArn, false, (Continuation)$continuation, 4, null);
                if (v1 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl43
            }
            case 2: {
                serviceArn = (String)$continuation.L$3;
                domainName = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl43:
                // 2 sources

                if (!Intrinsics.areEqual((Object)(tenantDomainStatus = (String)v1), (Object)"NOT_CREATED")) {
                    return new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, "Tenant domain already exists. Choose a different domain.");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = domainName;
                $continuation.L$3 = serviceArn;
                $continuation.label = 3;
                v2 = this.requestApprunnerCertficateInternal(domainName, serviceArn, (Continuation<? super String>)$continuation);
                if (v2 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl61
            }
            case 3: {
                serviceArn = (String)$continuation.L$3;
                domainName = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl61:
                // 2 sources

                customDomainStatus = (String)v2;
                if (!StringsKt.equals((String)CustomDomainAssociationStatus.PENDING_CERTIFICATE_DNS_VALIDATION.toString(), (String)customDomainStatus, (boolean)true) && !StringsKt.equals((String)CustomDomainAssociationStatus.ACTIVE.toString(), (String)customDomainStatus, (boolean)true)) break;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v3 = this.updateIngressDomainForTenant(tenantId, domainName, (Continuation<? super CertificateCreationResultDTO>)$continuation);
                if (v3 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl75
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl75:
                // 2 sources

                return v3;
            }
        }
        statusType = CertificateStatusTypeDTO.NOT_CREATED;
        $continuation.L$0 = statusType;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.label = 5;
        v4 = this.cleanUpPrimaryDomain(serviceArn, domainName, (Continuation<? super Unit>)$continuation);
        if (v4 == var10_6) {
            return var10_6;
        }
        ** GOTO lbl90
        {
            case 5: {
                statusType = (CertificateStatusTypeDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl90:
                // 2 sources

                return new CertificateCreationResultDTO(statusType, "Network time out. Please try again");
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateIngressDomainForTenant(String var1_1, String var2_2, Continuation<? super CertificateCreationResultDTO> $completion) {
        if (!($completion instanceof updateIngressDomainForTenant.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppRunnerDomainHandler.access$updateIngressDomainForTenant(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.label = 1;
                v0 = this.tenantManager.getRawTenant((String)tenantId, (Continuation)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((tenant = (Tenant)v0).getIngressDomains() != null && tenant.getIngressDomains().size() != 0) ** GOTO lbl29
                copiedTenant = new Tenant(tenant.getId(), tenant.getName(), tenant.getStatus(), tenant.getCanPartnerManage(), tenant.getIsSGWTermsAccepted());
                tenantIngressDomain = new TenantIngressDomain(domainName, copiedTenant, "", "DOMAIN_SELECTED");
                tenant.setIngressDomains(CollectionsKt.listOf((Object)tenantIngressDomain));
                ** GOTO lbl68
lbl29:
                // 1 sources

                v1 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getIngressDomains(...)");
                v2 = CollectionsKt.first((List)v1);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"first(...)");
                tenantIngressDomain = (TenantIngressDomain)v2;
                tenantIngressDomain.setIngressDomain(domainName);
                tenantIngressDomain.setCertificateIdentifier("");
                tenantIngressDomain.setDomainManageStatus("DOMAIN_SELECTED");
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = tenant;
                $continuation.label = 2;
                v3 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                if (v3 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl51
            }
            case 2: {
                tenant = (Tenant)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl51:
                // 2 sources

                optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v3;
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = tenant;
                $continuation.label = 3;
                v4 = this.openBridgeClientDomainService.updateOB(new UpdateOBModel(tenant, this.clusterMetadata.getInstanceId(), optimalAndFallbackDomain.getOptimalDomain()).setFallbackDomain(optimalAndFallbackDomain.getFallbackDomain()), (Continuation)$continuation);
                if (v4 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl66
            }
            case 3: {
                tenant = (Tenant)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl66:
                // 2 sources

                if (!(updated = ((Boolean)v4).booleanValue())) {
                    return new CertificateCreationResultDTO(CertificateStatusTypeDTO.FAILED, "Could not update the OpenBridge record");
                }
lbl68:
                // 3 sources

                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = tenant;
                $continuation.label = 4;
                v5 = this.tenantManager.updateRawTenant(tenant, (Continuation)$continuation);
                if (v5 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl82
            }
            case 4: {
                tenant = (Tenant)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl82:
                // 2 sources

                var5_8 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)var5_8, (String)"getId(...)");
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 5;
                v6 = this.publishInfraTelemetry("DOMAIN_SELECTED", var5_8, domainName, (Continuation<? super Unit>)$continuation);
                if (v6 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl95
            }
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl95:
                // 2 sources

                return new CertificateCreationResultDTO(CertificateStatusTypeDTO.PENDING_VALIDATION, null, 2, null);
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
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerDomainHandler this$0;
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
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.tenantManager.getRawTenant((String)tenantId, (Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((var4_7 = (Collection)(tenant = (Tenant)v0).getIngressDomains()) == null || var4_7.isEmpty() != false) {
                    return new DomainRecordsDTO(null, 1, null);
                }
                var5_8 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)var5_8, (String)"getIngressDomains(...)");
                tenantIngressDomain = (TenantIngressDomain)CollectionsKt.first((List)var5_8);
                domainName = tenantIngressDomain.getIngressDomain();
                Intrinsics.checkNotNull((Object)domainName);
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.getCapigDNSRecordsInternal(domainName, true, (Continuation<? super DomainRecordsDTO>)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl38
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl38:
                // 2 sources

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
    public Object getTenantDomainManageStatus(@NotNull String var1_1, @NotNull Continuation<? super DomainManageStatusTypeDTO> $completion) {
        if (!($completion instanceof getTenantDomainManageStatus.1)) ** GOTO lbl-1000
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
                final /* synthetic */ AppRunnerDomainHandler this$0;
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
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", (Continuation)$continuation);
                if (v0 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                serviceArn = (String)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = serviceArn;
                $continuation.label = 2;
                v1 = this.tenantManager.getRawTenant(tenantId, (Continuation)$continuation);
                if (v1 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl39
            }
            case 2: {
                serviceArn = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                tenant = (Tenant)v1;
                v2 = tenant.getIngressDomains();
                v3 = tenantIngressDomain = v2 != null ? (TenantIngressDomain)CollectionsKt.firstOrNull((List)v2) : null;
                tenantDomain = v3 != null ? v3.getIngressDomain() : null;
                var7_10 = tenantDomain;
                if (var7_10 == null || var7_10.length() == 0) {
                    return DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = serviceArn;
                $continuation.L$3 = tenantDomain;
                $continuation.label = 3;
                v4 = this.domainHelper.isCloudflareEnabled((Continuation)$continuation);
                if (v4 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl62
            }
            case 3: {
                tenantDomain = (String)$continuation.L$3;
                serviceArn = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl62:
                // 2 sources

                v5 = (isCloudflare = ((Boolean)v4).booleanValue()) != false;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v6 = this.getCapigDomainManageStatus(tenantDomain, serviceArn, v5, (Continuation<? super DomainManageStatusTypeDTO>)$continuation);
                if (v6 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl77
            }
            case 4: {
                tenantId = (String)$continuation.L$1;
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl77:
                // 2 sources

                domainStatusType = (DomainManageStatusTypeDTO)v6;
                if (((CharSequence)tenantId).length() > 0 && domainStatusType == DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED) {
                    $continuation.L$0 = domainStatusType;
                    $continuation.L$1 = null;
                    $continuation.label = 5;
                    v7 = this.deleteTenantCertificate(tenantId, (Continuation<? super CertificateStatusTypeDTO>)$continuation);
                    if (v7 == var11_5) {
                        return var11_5;
                    }
                }
                ** GOTO lbl90
            }
            case 5: {
                domainStatusType = (DomainManageStatusTypeDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl90:
                // 2 sources

                return domainStatusType;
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
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerDomainHandler this$0;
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
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", (Continuation)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((var3_6 = (CharSequence)(capigServiceArn = (String)v0)) == null || var3_6.length() == 0) {
                    return new CertificateCountsDTO(0, 0, CertificateCountsFetchStatus.FAILED);
                }
                customDomainList = this.appRunnerClient.describeCustomDomains((DescribeCustomDomainsRequest)DescribeCustomDomainsRequest.builder().serviceArn(capigServiceArn).build());
                existingDomainNum = customDomainList.customDomains().size();
                return new CertificateCountsDTO(existingDomainNum, 3, CertificateCountsFetchStatus.SUCCESS);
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
                final /* synthetic */ AppRunnerDomainHandler this$0;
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
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getDomainManageStatus((Continuation<? super DomainManageStatusTypeDTO>)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((domainManageStatus = (DomainManageStatusTypeDTO)v0) != DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW) {
                    return TenantDataRoutingEnabledStatusDTO.AGENCY_DOMAIN_NOT_SETUP;
                }
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.getCertificateCounts((Continuation<? super CertificateCountsDTO>)$continuation);
                if (v1 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl34
            }
            case 2: {
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl34:
                // 2 sources

                certificateCountsDTO = (CertificateCountsDTO)v1;
                $continuation.L$0 = certificateCountsDTO;
                $continuation.label = 3;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v2 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl45
            }
            case 3: {
                certificateCountsDTO = (CertificateCountsDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl45:
                // 2 sources

                if (DomainSetupTypeDTO.CLOUDFLARE == DomainSetupTypeDTO.Companion.from(domainSetupType = ((DomainConfig)v2).getDomainSetUpOption())) {
                    return TenantDataRoutingEnabledStatusDTO.ENABLED;
                }
                if (certificateCountsDTO.getUsedCertificatesCount() >= certificateCountsDTO.getMaxAllowedCertificatesCount()) {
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
        return this.cloudflareSnippetCreator.hasSnippetOrCreate(token, zoneId, domain, $completion);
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
            if (((TenantIngressDomain)CollectionsKt.first((List)list)).getDomainManageStatus().equals("CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW")) {
                bl = true;
                return Boxing.boxBoolean((boolean)bl);
            }
        }
        bl = false;
        return Boxing.boxBoolean((boolean)bl);
    }

    /*
     * Unable to fully structure code
     */
    private final Object getDescribeCustomDomainsResult(Continuation<? super DescribeCustomDomainsResponse> $completion) {
        if (!($completion instanceof getDescribeCustomDomainsResult.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppRunnerDomainHandler.access$getDescribeCustomDomainsResult(this.this$0, (Continuation)this);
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
                v0 = this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", (Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AppRunnerDomainHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                serviceArn = (String)v0;
                describeCustomDomainsRequest = (DescribeCustomDomainsRequest)DescribeCustomDomainsRequest.builder().serviceArn(serviceArn).build();
                v1 = this.appRunnerClient.describeCustomDomains(describeCustomDomainsRequest);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"describeCustomDomains(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object publishInfraTelemetry(String status2, String tenantId, String domain, Continuation<? super Unit> $completion) {
        Object object = this.infraTelemetryPublisher.log(new InfraEvent(String.valueOf(Clock.systemUTC().millis()), "TENANT_DOMAIN_CHANGE", status2, "TenantId: " + tenantId + ", Domain: " + domain), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object validateConnectionToInstance(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof validateConnectionToInstance.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerDomainHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.validateConnectionToInstance(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = this.webClient.getAbs("https://" + (String)primaryDomain + "/capig/health").send();
                Intrinsics.checkNotNullExpressionValue((Object)var4_6, (String)"send(...)");
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var4_6, (Continuation)$continuation);
                ** if (v0 != var8_5) goto lbl20
lbl19:
                // 1 sources

                return var8_5;
lbl20:
                // 1 sources

                ** GOTO lbl26
            }
            case 1: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl26:
                    // 2 sources

                    if ((response = (HttpResponse)v0).statusCode() != 200) {
                        statusCode = response.statusCode();
                        message = response.statusMessage();
                        AppRunnerDomainHandler.logger.warn("Failed to validate the instance, got status code: " + statusCode + " | message: " + message);
                        return Boxing.boxBoolean((boolean)false);
                    }
                    return Boxing.boxBoolean((boolean)true);
                }
                catch (Exception e) {
                    AppRunnerDomainHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                        final /* synthetic */ Exception $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to validate the instance id, get error with " + this.$e.getMessage();
                        }
                    });
                    return Boxing.boxBoolean((boolean)false);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @NotNull
    public DNSValidationStatusTypeDTO toDTO(@NotNull DNSValidator.CnameStatus $this$toDTO) {
        return DomainHandler.DefaultImpls.toDTO(this, $this$toDTO);
    }

    public static final /* synthetic */ Object access$requestApprunnerCertficateInternal(AppRunnerDomainHandler $this, String domainName, String serviceArn, Continuation $completion) {
        return $this.requestApprunnerCertficateInternal(domainName, serviceArn, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$getHubDomainManageStatus(AppRunnerDomainHandler $this, Continuation $completion) {
        return $this.getHubDomainManageStatus((Continuation<? super DomainManageStatusTypeDTO>)$completion);
    }

    public static final /* synthetic */ Object access$cleanUpPrimaryDomain(AppRunnerDomainHandler $this, String capigServiceArn, String domainName, Continuation $completion) {
        return $this.cleanUpPrimaryDomain(capigServiceArn, domainName, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getHubDNSRecords(AppRunnerDomainHandler $this, Continuation $completion) {
        return $this.getHubDNSRecords((Continuation<? super DomainRecordsDTO>)$completion);
    }

    public static final /* synthetic */ Object access$getCapigDNSRecordsInternal(AppRunnerDomainHandler $this, String domainName, boolean isTenant, Continuation $completion) {
        return $this.getCapigDNSRecordsInternal(domainName, isTenant, (Continuation<? super DomainRecordsDTO>)$completion);
    }

    public static final /* synthetic */ Object access$updateIngressDomainForTenant(AppRunnerDomainHandler $this, String tenantId, String domainName, Continuation $completion) {
        return $this.updateIngressDomainForTenant(tenantId, domainName, (Continuation<? super CertificateCreationResultDTO>)$completion);
    }

    public static final /* synthetic */ Object access$getDescribeCustomDomainsResult(AppRunnerDomainHandler $this, Continuation $completion) {
        return $this.getDescribeCustomDomainsResult((Continuation<? super DescribeCustomDomainsResponse>)$completion);
    }

    public static final /* synthetic */ Object access$publishInfraTelemetry(AppRunnerDomainHandler $this, String status2, String tenantId, String domain, Continuation $completion) {
        return $this.publishInfraTelemetry(status2, tenantId, domain, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ DNSValidator access$getDnsValidator$p(AppRunnerDomainHandler $this) {
        return $this.dnsValidator;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerDomainHandler$Companion;", "", "()V", "APPRUNNER_MAX_DOMAINS", "", "DNS_CACHE_TIMEOUT_SECONDS", "", "POLLING_TIME_LIMIT_IN_MILLIS", "RESERVED_CERTIFICATE_COUNT", "SLEEP_DURATION_IN_MILLIS", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

