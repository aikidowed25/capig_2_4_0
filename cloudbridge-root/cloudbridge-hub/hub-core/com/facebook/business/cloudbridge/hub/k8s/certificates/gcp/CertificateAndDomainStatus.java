/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.gcp;

import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.CertificateStatus;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.DomainStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/CertificateAndDomainStatus;", "", "certificateStatus", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/CertificateStatus;", "domainStatus", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/DomainStatus;", "(Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/CertificateStatus;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/DomainStatus;)V", "getCertificateStatus", "()Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/CertificateStatus;", "getDomainStatus", "()Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/DomainStatus;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CertificateAndDomainStatus {
    @NotNull
    private final CertificateStatus certificateStatus;
    @NotNull
    private final DomainStatus domainStatus;

    public CertificateAndDomainStatus(@NotNull CertificateStatus certificateStatus, @NotNull DomainStatus domainStatus) {
        Intrinsics.checkNotNullParameter((Object)((Object)certificateStatus), (String)"certificateStatus");
        Intrinsics.checkNotNullParameter((Object)((Object)domainStatus), (String)"domainStatus");
        this.certificateStatus = certificateStatus;
        this.domainStatus = domainStatus;
    }

    public /* synthetic */ CertificateAndDomainStatus(CertificateStatus certificateStatus, DomainStatus domainStatus, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            certificateStatus = CertificateStatus.NOT_AVAILABLE;
        }
        if ((n & 2) != 0) {
            domainStatus = DomainStatus.NOT_AVAILABLE;
        }
        this(certificateStatus, domainStatus);
    }

    @NotNull
    public final CertificateStatus getCertificateStatus() {
        return this.certificateStatus;
    }

    @NotNull
    public final DomainStatus getDomainStatus() {
        return this.domainStatus;
    }

    @NotNull
    public final CertificateStatus component1() {
        return this.certificateStatus;
    }

    @NotNull
    public final DomainStatus component2() {
        return this.domainStatus;
    }

    @NotNull
    public final CertificateAndDomainStatus copy(@NotNull CertificateStatus certificateStatus, @NotNull DomainStatus domainStatus) {
        Intrinsics.checkNotNullParameter((Object)((Object)certificateStatus), (String)"certificateStatus");
        Intrinsics.checkNotNullParameter((Object)((Object)domainStatus), (String)"domainStatus");
        return new CertificateAndDomainStatus(certificateStatus, domainStatus);
    }

    public static /* synthetic */ CertificateAndDomainStatus copy$default(CertificateAndDomainStatus certificateAndDomainStatus, CertificateStatus certificateStatus, DomainStatus domainStatus, int n, Object object) {
        if ((n & 1) != 0) {
            certificateStatus = certificateAndDomainStatus.certificateStatus;
        }
        if ((n & 2) != 0) {
            domainStatus = certificateAndDomainStatus.domainStatus;
        }
        return certificateAndDomainStatus.copy(certificateStatus, domainStatus);
    }

    @NotNull
    public String toString() {
        return "CertificateAndDomainStatus(certificateStatus=" + this.certificateStatus + ", domainStatus=" + this.domainStatus + ")";
    }

    public int hashCode() {
        int result2 = this.certificateStatus.hashCode();
        result2 = result2 * 31 + this.domainStatus.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertificateAndDomainStatus)) {
            return false;
        }
        CertificateAndDomainStatus certificateAndDomainStatus = (CertificateAndDomainStatus)other;
        if (this.certificateStatus != certificateAndDomainStatus.certificateStatus) {
            return false;
        }
        return this.domainStatus == certificateAndDomainStatus.domainStatus;
    }

    public CertificateAndDomainStatus() {
        this(null, null, 3, null);
    }
}

