/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator$CnameStatus
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.openbridge.UpdateOBModel
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates;

import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.DNSValidationStatusTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.DomainDNSQueriesKt;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandlerBaseService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.openbridge.UpdateOBModel;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.io.Serializable;
import java.time.Clock;
import java.time.Duration;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \"2\u00020\u0001:\u0001\"B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0018J&\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u001dJ&\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u001dR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandlerBaseService;", "", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "openBridgeClientDomainService", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "infraTelemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "dnsValidator", "Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;", "(Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;)V", "dnsRecordExistsCache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DNSValidationStatusTypeDTO;", "getDnsRecordExistsCache", "()Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "getTenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "tenantId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishInfraTelemetry", "", "status", "domain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateIngressDomainForTenant", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateCreationResultDTO;", "domainName", "certificateName", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public abstract class DomainHandlerBaseService {
    @NotNull
    public static final Companion Companion = new Companion(null);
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
    private final DNSValidator dnsValidator;
    @NotNull
    private final AsyncLoadingCache<String, DNSValidationStatusTypeDTO> dnsRecordExistsCache;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static final long DNS_TARGET_CNAME_CACHE_TIMEOUT_SECONDS = 600L;

    public DomainHandlerBaseService(@NotNull TenantDbDao tenantDbDao, @NotNull OpenBridgeClientDomainService openBridgeClientDomainService, @NotNull InfraTelemetryPublisher infraTelemetryPublisher, @NotNull ClusterMetadata clusterMetadata, @NotNull DomainHelper domainHelper, @NotNull DNSValidator dnsValidator) {
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)openBridgeClientDomainService, (String)"openBridgeClientDomainService");
        Intrinsics.checkNotNullParameter((Object)infraTelemetryPublisher, (String)"infraTelemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)dnsValidator, (String)"dnsValidator");
        this.tenantDbDao = tenantDbDao;
        this.openBridgeClientDomainService = openBridgeClientDomainService;
        this.infraTelemetryPublisher = infraTelemetryPublisher;
        this.clusterMetadata = clusterMetadata;
        this.domainHelper = domainHelper;
        this.dnsValidator = dnsValidator;
        Caffeine caffeine = Caffeine.newBuilder().expireAfterWrite(Duration.ofSeconds(600L));
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"expireAfterWrite(...)");
        this.dnsRecordExistsCache = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ DomainHandlerBaseService this$0;
            {
                this.this$0 = $receiver;
            }

            /*
             * Unable to fully structure code
             */
            public final Object load(String var1_1, Continuation<? super DNSValidationStatusTypeDTO> $completion) {
                block11: {
                    if (!($completion instanceof dnsRecordExistsCache.load.1)) ** GOTO lbl-1000
                    var6_3 = $completion;
                    if ((var6_3.label & -2147483648) != 0) {
                        var6_3.label -= -2147483648;
                    } else lbl-1000:
                    // 2 sources

                    {
                        $continuation = new ContinuationImpl(this, $completion){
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
                    var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch ($continuation.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            var4_6 = new String[]{":"};
                            concatenatedRecordsList = StringsKt.split$default((CharSequence)((CharSequence)concatenatedRecords), (String[])var4_6, (boolean)false, (int)3, (int)2, null);
                            if (!Intrinsics.areEqual(concatenatedRecordsList.get(0), (Object)"A")) break;
                            $continuation.label = 1;
                            v0 = DomainHandlerBaseService.access$getDnsValidator$p(this.this$0).aValidation((String)concatenatedRecordsList.get(1), (String)concatenatedRecordsList.get(2), (Continuation)$continuation);
                            if (v0 == var7_5) {
                                return var7_5;
                            }
                            ** GOTO lbl23
                        }
                        case 1: {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl23:
                            // 2 sources

                            v1 = DomainDNSQueriesKt.toDTO((DNSValidator.CnameStatus)v0);
                            ** GOTO lbl46
                        }
                    }
                    if (!Intrinsics.areEqual(concatenatedRecordsList.get(0), (Object)"AAAA")) break block11;
                    $continuation.label = 2;
                    v2 = DomainHandlerBaseService.access$getDnsValidator$p(this.this$0).aaaaValidation((String)concatenatedRecordsList.get(1), (String)concatenatedRecordsList.get(2), (Continuation)$continuation);
                    if (v2 == var7_5) {
                        return var7_5;
                    }
                    ** GOTO lbl34
                    {
                        case 2: {
                            ResultKt.throwOnFailure((Object)$result);
                            v2 = $result;
lbl34:
                            // 2 sources

                            v1 = DomainDNSQueriesKt.toDTO((DNSValidator.CnameStatus)v2);
                            ** GOTO lbl46
                        }
                    }
                }
                $continuation.label = 3;
                v3 = DomainHandlerBaseService.access$getDnsValidator$p(this.this$0).cNameValidation((String)concatenatedRecordsList.get(1), (String)concatenatedRecordsList.get(2), (Continuation)$continuation);
                if (v3 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl45
                {
                    case 3: {
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl45:
                        // 2 sources

                        v1 = DomainDNSQueriesKt.toDTO((DNSValidator.CnameStatus)v3);
lbl46:
                        // 3 sources

                        return v1;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
    }

    @NotNull
    public final AsyncLoadingCache<String, DNSValidationStatusTypeDTO> getDnsRecordExistsCache() {
        return this.dnsRecordExistsCache;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateIngressDomainForTenant(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        if (!($completion instanceof updateIngressDomainForTenant.1)) ** GOTO lbl-1000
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
                Object L$5;
                /* synthetic */ Object result;
                final /* synthetic */ DomainHandlerBaseService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateIngressDomainForTenant(null, null, null, (Continuation<? super CertificateCreationResultDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var19_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = certificateName;
                $continuation.label = 1;
                v0 = this.getTenant((String)tenantId, (Continuation<? super Tenant>)$continuation);
                if (v0 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                certificateName = (String)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (DomainHandlerBaseService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                if ((tenant = (Tenant)v0).getIngressDomains() != null && tenant.getIngressDomains().size() != 0) ** GOTO lbl30
                tenantIngressDomain = new TenantIngressDomain(domainName, tenant, certificateName, "DOMAIN_SELECTED");
                tenant.setIngressDomains(CollectionsKt.listOf((Object)tenantIngressDomain));
                ** GOTO lbl104
lbl30:
                // 1 sources

                v1 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getIngressDomains(...)");
                v2 = CollectionsKt.first((List)v1);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"first(...)");
                tenantIngressDomain = (TenantIngressDomain)v2;
                tenantIngressDomain.setIngressDomain(domainName);
                tenantIngressDomain.setCertificateIdentifier(certificateName);
                tenantIngressDomain.setDomainManageStatus("DOMAIN_SELECTED");
                var12_10 = this.clusterMetadata.getInstanceId();
                var11_11 = tenant;
                var8_12 = this.openBridgeClientDomainService;
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = tenant;
                $continuation.L$3 = var8_12;
                $continuation.L$4 = var11_11;
                $continuation.L$5 = var12_10;
                $continuation.label = 2;
                v3 = this.domainHelper.getOptimalHostDomain((Continuation)$continuation);
                if (v3 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl61
            }
            case 2: {
                var12_10 = (String)$continuation.L$5;
                var11_11 = (Tenant)$continuation.L$4;
                var8_12 = (OpenBridgeClientDomainService)$continuation.L$3;
                tenant = (Tenant)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (DomainHandlerBaseService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl61:
                // 2 sources

                var13_13 = v3;
                var16_14 = (String)var13_13;
                var17_15 = var12_10;
                var18_16 = var11_11;
                var9_17 = new UpdateOBModel(var18_16, var17_15, var16_14);
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = tenant;
                $continuation.L$3 = var8_12;
                $continuation.L$4 = var9_17;
                $continuation.L$5 = null;
                $continuation.label = 3;
                v4 = this.domainHelper.getFallbackHostDomain((Continuation)$continuation);
                if (v4 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl85
            }
            case 3: {
                var9_17 = (UpdateOBModel)$continuation.L$4;
                var8_12 = (OpenBridgeClientDomainService)$continuation.L$3;
                tenant = (Tenant)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (DomainHandlerBaseService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl85:
                // 2 sources

                var10_18 = v4;
                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = tenant;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 4;
                v5 = var8_12.updateOB(var9_17.setFallbackDomain((String)var10_18), (Continuation)$continuation);
                if (v5 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl102
            }
            case 4: {
                tenant = (Tenant)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (DomainHandlerBaseService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl102:
                // 2 sources

                if (!(updated = ((Boolean)v5).booleanValue())) {
                    return new CertificateCreationResultDTO(CertificateStatusTypeDTO.FAILED, "Could not update the OpenBridge record");
                }
lbl104:
                // 3 sources

                $continuation.L$0 = this;
                $continuation.L$1 = domainName;
                $continuation.L$2 = tenant;
                $continuation.label = 5;
                v6 = this.tenantDbDao.saveOrUpdate((Object)tenant, (Continuation)$continuation);
                if (v6 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl118
            }
            case 5: {
                tenant = (Tenant)$continuation.L$2;
                domainName = (String)$continuation.L$1;
                this = (DomainHandlerBaseService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl118:
                // 2 sources

                var6_9 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)var6_9, (String)"getId(...)");
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 6;
                v7 = this.publishInfraTelemetry("DOMAIN_SELECTED", var6_9, domainName, (Continuation<? super Unit>)$continuation);
                if (v7 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl131
            }
            case 6: {
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl131:
                // 2 sources

                return new CertificateCreationResultDTO(CertificateStatusTypeDTO.PENDING_VALIDATION, null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object publishInfraTelemetry(@NotNull String status2, @NotNull String tenantId, @NotNull String domain, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.infraTelemetryPublisher.log(new InfraEvent(String.valueOf(Clock.systemUTC().millis()), "tenantACMDomainStatusChange", status2, "TenantId: " + tenantId + ", Domain: " + domain), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getTenant(@NotNull String var1_1, @NotNull Continuation<? super Tenant> $completion) {
        if (!($completion instanceof getTenant.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DomainHandlerBaseService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenant(null, (Continuation<? super Tenant>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ DNSValidator access$getDnsValidator$p(DomainHandlerBaseService $this) {
        return $this.dnsValidator;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandlerBaseService$Companion;", "", "()V", "DNS_TARGET_CNAME_CACHE_TIMEOUT_SECONDS", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

