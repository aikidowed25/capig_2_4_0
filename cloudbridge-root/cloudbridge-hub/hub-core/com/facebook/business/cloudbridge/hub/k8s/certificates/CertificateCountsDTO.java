/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates;

import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateCountsFetchStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateCountsDTO;", "", "usedCertificatesCount", "", "maxAllowedCertificatesCount", "certificateCountsFetchStatus", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateCountsFetchStatus;", "(IILcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateCountsFetchStatus;)V", "getCertificateCountsFetchStatus", "()Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateCountsFetchStatus;", "getMaxAllowedCertificatesCount", "()I", "getUsedCertificatesCount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CertificateCountsDTO {
    private final int usedCertificatesCount;
    private final int maxAllowedCertificatesCount;
    @NotNull
    private final CertificateCountsFetchStatus certificateCountsFetchStatus;

    public CertificateCountsDTO(int usedCertificatesCount, int maxAllowedCertificatesCount2, @NotNull CertificateCountsFetchStatus certificateCountsFetchStatus) {
        Intrinsics.checkNotNullParameter((Object)((Object)certificateCountsFetchStatus), (String)"certificateCountsFetchStatus");
        this.usedCertificatesCount = usedCertificatesCount;
        this.maxAllowedCertificatesCount = maxAllowedCertificatesCount2;
        this.certificateCountsFetchStatus = certificateCountsFetchStatus;
    }

    public final int getUsedCertificatesCount() {
        return this.usedCertificatesCount;
    }

    public final int getMaxAllowedCertificatesCount() {
        return this.maxAllowedCertificatesCount;
    }

    @NotNull
    public final CertificateCountsFetchStatus getCertificateCountsFetchStatus() {
        return this.certificateCountsFetchStatus;
    }

    public final int component1() {
        return this.usedCertificatesCount;
    }

    public final int component2() {
        return this.maxAllowedCertificatesCount;
    }

    @NotNull
    public final CertificateCountsFetchStatus component3() {
        return this.certificateCountsFetchStatus;
    }

    @NotNull
    public final CertificateCountsDTO copy(int usedCertificatesCount, int maxAllowedCertificatesCount2, @NotNull CertificateCountsFetchStatus certificateCountsFetchStatus) {
        Intrinsics.checkNotNullParameter((Object)((Object)certificateCountsFetchStatus), (String)"certificateCountsFetchStatus");
        return new CertificateCountsDTO(usedCertificatesCount, maxAllowedCertificatesCount2, certificateCountsFetchStatus);
    }

    public static /* synthetic */ CertificateCountsDTO copy$default(CertificateCountsDTO certificateCountsDTO, int n, int n2, CertificateCountsFetchStatus certificateCountsFetchStatus, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = certificateCountsDTO.usedCertificatesCount;
        }
        if ((n3 & 2) != 0) {
            n2 = certificateCountsDTO.maxAllowedCertificatesCount;
        }
        if ((n3 & 4) != 0) {
            certificateCountsFetchStatus = certificateCountsDTO.certificateCountsFetchStatus;
        }
        return certificateCountsDTO.copy(n, n2, certificateCountsFetchStatus);
    }

    @NotNull
    public String toString() {
        return "CertificateCountsDTO(usedCertificatesCount=" + this.usedCertificatesCount + ", maxAllowedCertificatesCount=" + this.maxAllowedCertificatesCount + ", certificateCountsFetchStatus=" + this.certificateCountsFetchStatus + ")";
    }

    public int hashCode() {
        int result2 = Integer.hashCode(this.usedCertificatesCount);
        result2 = result2 * 31 + Integer.hashCode(this.maxAllowedCertificatesCount);
        result2 = result2 * 31 + this.certificateCountsFetchStatus.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertificateCountsDTO)) {
            return false;
        }
        CertificateCountsDTO certificateCountsDTO = (CertificateCountsDTO)other;
        if (this.usedCertificatesCount != certificateCountsDTO.usedCertificatesCount) {
            return false;
        }
        if (this.maxAllowedCertificatesCount != certificateCountsDTO.maxAllowedCertificatesCount) {
            return false;
        }
        return this.certificateCountsFetchStatus == certificateCountsDTO.certificateCountsFetchStatus;
    }
}

