/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator$CnameStatus
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates;

import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateDetailDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CloudflareSnippetCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.DNSValidationStatusTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.DomainRecordsDTO;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateCountsDTO;
import com.facebook.business.cloudbridge.hub.k8s.certificates.TenantDataRoutingEnabledStatusDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainManageStatusTypeDTO;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\r\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000f\u001a\u00020\u0010H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ&\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u001cH\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u001fH\u00a6@\u00a2\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u001e\u0010&\u001a\u00020\"2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010'J\u001e\u0010(\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010'J\f\u0010*\u001a\u00020+*\u00020,H\u0016\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;", "", "deleteCertificate", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTenantCertificate", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCertStatus", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateDetailDTO;", "getCertificateCounts", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateCountsDTO;", "getDNSRecords", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DomainRecordsDTO;", "getDomainManageStatus", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainManageStatusTypeDTO;", "getTenantDNSRecords", "getTenantDomainManageStatus", "isAuthorizedToIssueCertificate", "", "domain", "isCloudflareSnippetAvailable", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CloudflareSnippetCreationResultDTO;", "token", "zoneId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isTenantDataRoutingEnabled", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/TenantDataRoutingEnabledStatusDTO;", "isTenantDomainActive", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestCert", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateCreationResultDTO;", "domainName", "requestHubCert", "hubDomainName", "requestTenantCert", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestWildcardCert", "cdnDomainName", "toDTO", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DNSValidationStatusTypeDTO;", "Lcom/facebook/business/cloudbridge/commons/web/DNSValidator$CnameStatus;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface DomainHandler {
    @Nullable
    public Object requestCert(@NotNull String var1, @NotNull Continuation<? super CertificateCreationResultDTO> var2);

    @Nullable
    public Object requestHubCert(@NotNull String var1, @NotNull Continuation<? super CertificateCreationResultDTO> var2);

    @Nullable
    public Object requestWildcardCert(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super CertificateCreationResultDTO> var3);

    @Nullable
    public Object getDomainManageStatus(@NotNull Continuation<? super DomainManageStatusTypeDTO> var1);

    @Nullable
    public Object getDNSRecords(@NotNull Continuation<? super DomainRecordsDTO> var1);

    @Nullable
    public Object getCertStatus(@NotNull Continuation<? super CertificateDetailDTO> var1);

    @Nullable
    public Object deleteCertificate(@NotNull Continuation<? super CertificateStatusTypeDTO> var1);

    @Nullable
    public Object deleteTenantCertificate(@NotNull String var1, @NotNull Continuation<? super CertificateStatusTypeDTO> var2);

    @Nullable
    public Object isAuthorizedToIssueCertificate(@NotNull String var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object requestTenantCert(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super CertificateCreationResultDTO> var3);

    @Nullable
    public Object getTenantDNSRecords(@NotNull String var1, @NotNull Continuation<? super DomainRecordsDTO> var2);

    @Nullable
    public Object getTenantDomainManageStatus(@NotNull String var1, @NotNull Continuation<? super DomainManageStatusTypeDTO> var2);

    @Nullable
    public Object getCertificateCounts(@NotNull Continuation<? super CertificateCountsDTO> var1);

    @Nullable
    public Object isTenantDataRoutingEnabled(@NotNull Continuation<? super TenantDataRoutingEnabledStatusDTO> var1);

    @Nullable
    public Object isCloudflareSnippetAvailable(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull Continuation<? super CloudflareSnippetCreationResultDTO> var4);

    @Nullable
    public Object isTenantDomainActive(@NotNull Tenant var1, @NotNull Continuation<? super Boolean> var2);

    @NotNull
    public DNSValidationStatusTypeDTO toDTO(@NotNull DNSValidator.CnameStatus var1);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        @NotNull
        public static DNSValidationStatusTypeDTO toDTO(@NotNull DomainHandler $this, @NotNull DNSValidator.CnameStatus $receiver) {
            Intrinsics.checkNotNullParameter((Object)$receiver, (String)"$receiver");
            return switch (WhenMappings.$EnumSwitchMapping$0[$receiver.ordinal()]) {
                case 1 -> DNSValidationStatusTypeDTO.PENDING_CONFIGURATION;
                case 2 -> DNSValidationStatusTypeDTO.VALIDATED;
                case 3 -> DNSValidationStatusTypeDTO.FAILED;
                default -> throw new NoWhenBranchMatchedException();
            };
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DNSValidator.CnameStatus.values().length];
            try {
                nArray[DNSValidator.CnameStatus.PENDING_CONFIGURATION.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DNSValidator.CnameStatus.VALIDATED.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DNSValidator.CnameStatus.FAILED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

