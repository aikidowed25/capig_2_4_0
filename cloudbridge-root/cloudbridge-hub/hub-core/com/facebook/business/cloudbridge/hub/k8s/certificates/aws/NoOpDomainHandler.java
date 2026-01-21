/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator$CnameStatus
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateDetailDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CloudflareSnippetCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.DNSValidationStatusTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.DomainRecordsDTO;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateCountsDTO;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateCountsFetchStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.TenantDataRoutingEnabledStatusDTO;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.NoOpDomainHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO;
import java.util.Collection;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\u0012\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u0015\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ&\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u001fH\u0096@\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"H\u0096@\u00a2\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u001e\u0010)\u001a\u00020%2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010*J\u001e\u0010+\u001a\u00020%2\u0006\u0010&\u001a\u00020\n2\u0006\u0010,\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/NoOpDomainHandler;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "deleteCertificate", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTenantCertificate", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCertStatus", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateDetailDTO;", "getCertificateCounts", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateCountsDTO;", "getDNSRecords", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DomainRecordsDTO;", "getDomainManageStatus", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainManageStatusTypeDTO;", "getTenantDNSRecords", "getTenantDomainManageStatus", "isAuthorizedToIssueCertificate", "", "domain", "isCloudflareSnippetAvailable", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CloudflareSnippetCreationResultDTO;", "token", "zoneId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isTenantDataRoutingEnabled", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/TenantDataRoutingEnabledStatusDTO;", "isTenantDomainActive", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestCert", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateCreationResultDTO;", "domainName", "requestHubCert", "hubDomainName", "requestTenantCert", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestWildcardCert", "cdnDomainName", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class NoOpDomainHandler
implements DomainHandler {
    @NotNull
    private final ConfigDao configDao;

    @Inject
    public NoOpDomainHandler(@NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.configDao = configDao;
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
                /* synthetic */ Object result;
                final /* synthetic */ NoOpDomainHandler this$0;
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
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)new Function1<DomainConfig, DomainConfig>((String)domainName){
                    final /* synthetic */ String $domainName;
                    {
                        this.$domainName = $domainName;
                        super(1);
                    }

                    public final DomainConfig invoke(DomainConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return DomainConfig.copy$default((DomainConfig)it, (String)this.$domainName, null, (String)"CERTIFICATE_BOUND_TO_LB", null, null, null, null, (boolean)false, (boolean)false, (boolean)false, (int)1018, null);
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var6_5) goto lbl18
lbl17:
                // 1 sources

                return var6_5;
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

                    return new CertificateCreationResultDTO(CertificateStatusTypeDTO.ISSUED, null, 2, null);
                }
                catch (Exception var3_6) {
                    return new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, null, 2, null);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object getDomainManageStatus(@NotNull Continuation<? super DomainManageStatusTypeDTO> $completion) {
        return DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED;
    }

    @Override
    @Nullable
    public Object getDNSRecords(@NotNull Continuation<? super DomainRecordsDTO> $completion) {
        return new DomainRecordsDTO(null, 1, null);
    }

    @Override
    @Nullable
    public Object getCertStatus(@NotNull Continuation<? super CertificateDetailDTO> $completion) {
        return new CertificateDetailDTO(CertificateStatusTypeDTO.NOT_CREATED, false, 0);
    }

    @Override
    @Nullable
    public Object deleteCertificate(@NotNull Continuation<? super CertificateStatusTypeDTO> $completion) {
        return CertificateStatusTypeDTO.NOT_CREATED;
    }

    @Override
    @Nullable
    public Object deleteTenantCertificate(@NotNull String tenantId, @NotNull Continuation<? super CertificateStatusTypeDTO> $completion) {
        return CertificateStatusTypeDTO.NOT_CREATED;
    }

    @Override
    @Nullable
    public Object isAuthorizedToIssueCertificate(@NotNull String domain, @NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)true);
    }

    @Override
    @Nullable
    public Object requestTenantCert(@NotNull String tenantId, @NotNull String domainName, @NotNull Continuation<? super CertificateCreationResultDTO> $completion) {
        return new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, null, 2, null);
    }

    @Override
    @Nullable
    public Object getTenantDNSRecords(@NotNull String tenantId, @NotNull Continuation<? super DomainRecordsDTO> $completion) {
        return new DomainRecordsDTO(null, 1, null);
    }

    @Override
    @Nullable
    public Object getTenantDomainManageStatus(@NotNull String tenantId, @NotNull Continuation<? super DomainManageStatusTypeDTO> $completion) {
        return DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED;
    }

    @Override
    @Nullable
    public Object getCertificateCounts(@NotNull Continuation<? super CertificateCountsDTO> $completion) {
        return new CertificateCountsDTO(0, 0, CertificateCountsFetchStatus.SUCCESS);
    }

    @Override
    @Nullable
    public Object isTenantDataRoutingEnabled(@NotNull Continuation<? super TenantDataRoutingEnabledStatusDTO> $completion) {
        return TenantDataRoutingEnabledStatusDTO.ENABLED;
    }

    @Override
    @Nullable
    public Object isCloudflareSnippetAvailable(@NotNull String token, @NotNull String zoneId, @NotNull String domain, @NotNull Continuation<? super CloudflareSnippetCreationResultDTO> $completion) {
        return new CloudflareSnippetCreationResultDTO(false, null, 3, null);
    }

    @Override
    @Nullable
    public Object isTenantDomainActive(@NotNull Tenant tenant, @NotNull Continuation<? super Boolean> $completion) {
        Collection collection = tenant.getIngressDomains();
        return Boxing.boxBoolean((!(collection == null || collection.isEmpty()) ? 1 : 0) != 0);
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
}

