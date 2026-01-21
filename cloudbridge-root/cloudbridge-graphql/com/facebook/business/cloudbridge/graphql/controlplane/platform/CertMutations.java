/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateCreationResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO
 *  graphql.schema.DataFetcher
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO;
import graphql.schema.DataFetcher;
import java.util.concurrent.CompletionStage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u00a5\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u0003\u00a2\u0006\u0002\u0010\u0010R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/CertMutations;", "", "requestNativeCertificate", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateCreationResultDTO;", "requestWildcardCertificate", "deleteTenantCertificate", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "deletePartnerCertificate", "changeDomainSetupOptions", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO;", "requestTenantNativeCertificate", "requestHubCertificate", "setIs1PCDNDomainNeededMutation", "", "(Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;)V", "getChangeDomainSetupOptions", "()Lgraphql/schema/DataFetcher;", "getDeletePartnerCertificate", "getDeleteTenantCertificate", "getRequestHubCertificate", "getRequestNativeCertificate", "getRequestTenantNativeCertificate", "getRequestWildcardCertificate", "getSetIs1PCDNDomainNeededMutation", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class CertMutations {
    @NotNull
    private final DataFetcher<CompletionStage<CertificateCreationResultDTO>> requestNativeCertificate;
    @NotNull
    private final DataFetcher<CompletionStage<CertificateCreationResultDTO>> requestWildcardCertificate;
    @NotNull
    private final DataFetcher<CompletionStage<CertificateStatusTypeDTO>> deleteTenantCertificate;
    @NotNull
    private final DataFetcher<CompletionStage<CertificateStatusTypeDTO>> deletePartnerCertificate;
    @NotNull
    private final DataFetcher<CompletionStage<DomainSetupTypeDTO>> changeDomainSetupOptions;
    @NotNull
    private final DataFetcher<CompletionStage<CertificateCreationResultDTO>> requestTenantNativeCertificate;
    @NotNull
    private final DataFetcher<CompletionStage<CertificateCreationResultDTO>> requestHubCertificate;
    @NotNull
    private final DataFetcher<CompletionStage<Boolean>> setIs1PCDNDomainNeededMutation;

    public CertMutations(@NotNull DataFetcher<CompletionStage<CertificateCreationResultDTO>> requestNativeCertificate, @NotNull DataFetcher<CompletionStage<CertificateCreationResultDTO>> requestWildcardCertificate, @NotNull DataFetcher<CompletionStage<CertificateStatusTypeDTO>> deleteTenantCertificate, @NotNull DataFetcher<CompletionStage<CertificateStatusTypeDTO>> deletePartnerCertificate, @NotNull DataFetcher<CompletionStage<DomainSetupTypeDTO>> changeDomainSetupOptions, @NotNull DataFetcher<CompletionStage<CertificateCreationResultDTO>> requestTenantNativeCertificate, @NotNull DataFetcher<CompletionStage<CertificateCreationResultDTO>> requestHubCertificate, @NotNull DataFetcher<CompletionStage<Boolean>> setIs1PCDNDomainNeededMutation) {
        Intrinsics.checkNotNullParameter(requestNativeCertificate, (String)"requestNativeCertificate");
        Intrinsics.checkNotNullParameter(requestWildcardCertificate, (String)"requestWildcardCertificate");
        Intrinsics.checkNotNullParameter(deleteTenantCertificate, (String)"deleteTenantCertificate");
        Intrinsics.checkNotNullParameter(deletePartnerCertificate, (String)"deletePartnerCertificate");
        Intrinsics.checkNotNullParameter(changeDomainSetupOptions, (String)"changeDomainSetupOptions");
        Intrinsics.checkNotNullParameter(requestTenantNativeCertificate, (String)"requestTenantNativeCertificate");
        Intrinsics.checkNotNullParameter(requestHubCertificate, (String)"requestHubCertificate");
        Intrinsics.checkNotNullParameter(setIs1PCDNDomainNeededMutation, (String)"setIs1PCDNDomainNeededMutation");
        this.requestNativeCertificate = requestNativeCertificate;
        this.requestWildcardCertificate = requestWildcardCertificate;
        this.deleteTenantCertificate = deleteTenantCertificate;
        this.deletePartnerCertificate = deletePartnerCertificate;
        this.changeDomainSetupOptions = changeDomainSetupOptions;
        this.requestTenantNativeCertificate = requestTenantNativeCertificate;
        this.requestHubCertificate = requestHubCertificate;
        this.setIs1PCDNDomainNeededMutation = setIs1PCDNDomainNeededMutation;
    }

    @NotNull
    public final DataFetcher<CompletionStage<CertificateCreationResultDTO>> getRequestNativeCertificate() {
        return this.requestNativeCertificate;
    }

    @NotNull
    public final DataFetcher<CompletionStage<CertificateCreationResultDTO>> getRequestWildcardCertificate() {
        return this.requestWildcardCertificate;
    }

    @NotNull
    public final DataFetcher<CompletionStage<CertificateStatusTypeDTO>> getDeleteTenantCertificate() {
        return this.deleteTenantCertificate;
    }

    @NotNull
    public final DataFetcher<CompletionStage<CertificateStatusTypeDTO>> getDeletePartnerCertificate() {
        return this.deletePartnerCertificate;
    }

    @NotNull
    public final DataFetcher<CompletionStage<DomainSetupTypeDTO>> getChangeDomainSetupOptions() {
        return this.changeDomainSetupOptions;
    }

    @NotNull
    public final DataFetcher<CompletionStage<CertificateCreationResultDTO>> getRequestTenantNativeCertificate() {
        return this.requestTenantNativeCertificate;
    }

    @NotNull
    public final DataFetcher<CompletionStage<CertificateCreationResultDTO>> getRequestHubCertificate() {
        return this.requestHubCertificate;
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> getSetIs1PCDNDomainNeededMutation() {
        return this.setIs1PCDNDomainNeededMutation;
    }
}

