/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.domainmanage;

import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0007H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateDetailDTO;", "", "certStatus", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "autoRenewEligibility", "", "daysLeft", "", "(Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;ZI)V", "getAutoRenewEligibility", "()Z", "getCertStatus", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "getDaysLeft", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CertificateDetailDTO {
    @NotNull
    private final CertificateStatusTypeDTO certStatus;
    private final boolean autoRenewEligibility;
    private final int daysLeft;

    public CertificateDetailDTO(@NotNull CertificateStatusTypeDTO certStatus, boolean autoRenewEligibility, int daysLeft) {
        Intrinsics.checkNotNullParameter((Object)((Object)certStatus), (String)"certStatus");
        this.certStatus = certStatus;
        this.autoRenewEligibility = autoRenewEligibility;
        this.daysLeft = daysLeft;
    }

    @NotNull
    public final CertificateStatusTypeDTO getCertStatus() {
        return this.certStatus;
    }

    public final boolean getAutoRenewEligibility() {
        return this.autoRenewEligibility;
    }

    public final int getDaysLeft() {
        return this.daysLeft;
    }

    @NotNull
    public final CertificateStatusTypeDTO component1() {
        return this.certStatus;
    }

    public final boolean component2() {
        return this.autoRenewEligibility;
    }

    public final int component3() {
        return this.daysLeft;
    }

    @NotNull
    public final CertificateDetailDTO copy(@NotNull CertificateStatusTypeDTO certStatus, boolean autoRenewEligibility, int daysLeft) {
        Intrinsics.checkNotNullParameter((Object)((Object)certStatus), (String)"certStatus");
        return new CertificateDetailDTO(certStatus, autoRenewEligibility, daysLeft);
    }

    public static /* synthetic */ CertificateDetailDTO copy$default(CertificateDetailDTO certificateDetailDTO, CertificateStatusTypeDTO certificateStatusTypeDTO, boolean bl, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            certificateStatusTypeDTO = certificateDetailDTO.certStatus;
        }
        if ((n2 & 2) != 0) {
            bl = certificateDetailDTO.autoRenewEligibility;
        }
        if ((n2 & 4) != 0) {
            n = certificateDetailDTO.daysLeft;
        }
        return certificateDetailDTO.copy(certificateStatusTypeDTO, bl, n);
    }

    @NotNull
    public String toString() {
        return "CertificateDetailDTO(certStatus=" + this.certStatus + ", autoRenewEligibility=" + this.autoRenewEligibility + ", daysLeft=" + this.daysLeft + ")";
    }

    public int hashCode() {
        int result2 = this.certStatus.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.autoRenewEligibility);
        result2 = result2 * 31 + Integer.hashCode(this.daysLeft);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertificateDetailDTO)) {
            return false;
        }
        CertificateDetailDTO certificateDetailDTO = (CertificateDetailDTO)other;
        if (this.certStatus != certificateDetailDTO.certStatus) {
            return false;
        }
        if (this.autoRenewEligibility != certificateDetailDTO.autoRenewEligibility) {
            return false;
        }
        return this.daysLeft == certificateDetailDTO.daysLeft;
    }
}

