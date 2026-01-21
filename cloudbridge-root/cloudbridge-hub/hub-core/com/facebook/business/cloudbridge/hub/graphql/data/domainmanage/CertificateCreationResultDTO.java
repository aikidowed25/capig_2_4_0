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
package com.facebook.business.cloudbridge.hub.graphql.data.domainmanage;

import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateCreationResultDTO;", "", "certStatus", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "failureReason", "", "(Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;Ljava/lang/String;)V", "getCertStatus", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "getFailureReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CertificateCreationResultDTO {
    @NotNull
    private final CertificateStatusTypeDTO certStatus;
    @NotNull
    private final String failureReason;

    public CertificateCreationResultDTO(@NotNull CertificateStatusTypeDTO certStatus, @NotNull String failureReason) {
        Intrinsics.checkNotNullParameter((Object)((Object)certStatus), (String)"certStatus");
        Intrinsics.checkNotNullParameter((Object)failureReason, (String)"failureReason");
        this.certStatus = certStatus;
        this.failureReason = failureReason;
    }

    public /* synthetic */ CertificateCreationResultDTO(CertificateStatusTypeDTO certificateStatusTypeDTO, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = "";
        }
        this(certificateStatusTypeDTO, string);
    }

    @NotNull
    public final CertificateStatusTypeDTO getCertStatus() {
        return this.certStatus;
    }

    @NotNull
    public final String getFailureReason() {
        return this.failureReason;
    }

    @NotNull
    public final CertificateStatusTypeDTO component1() {
        return this.certStatus;
    }

    @NotNull
    public final String component2() {
        return this.failureReason;
    }

    @NotNull
    public final CertificateCreationResultDTO copy(@NotNull CertificateStatusTypeDTO certStatus, @NotNull String failureReason) {
        Intrinsics.checkNotNullParameter((Object)((Object)certStatus), (String)"certStatus");
        Intrinsics.checkNotNullParameter((Object)failureReason, (String)"failureReason");
        return new CertificateCreationResultDTO(certStatus, failureReason);
    }

    public static /* synthetic */ CertificateCreationResultDTO copy$default(CertificateCreationResultDTO certificateCreationResultDTO, CertificateStatusTypeDTO certificateStatusTypeDTO, String string, int n, Object object) {
        if ((n & 1) != 0) {
            certificateStatusTypeDTO = certificateCreationResultDTO.certStatus;
        }
        if ((n & 2) != 0) {
            string = certificateCreationResultDTO.failureReason;
        }
        return certificateCreationResultDTO.copy(certificateStatusTypeDTO, string);
    }

    @NotNull
    public String toString() {
        return "CertificateCreationResultDTO(certStatus=" + this.certStatus + ", failureReason=" + this.failureReason + ")";
    }

    public int hashCode() {
        int result2 = this.certStatus.hashCode();
        result2 = result2 * 31 + this.failureReason.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertificateCreationResultDTO)) {
            return false;
        }
        CertificateCreationResultDTO certificateCreationResultDTO = (CertificateCreationResultDTO)other;
        if (this.certStatus != certificateCreationResultDTO.certStatus) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.failureReason, (Object)certificateCreationResultDTO.failureReason);
    }
}

