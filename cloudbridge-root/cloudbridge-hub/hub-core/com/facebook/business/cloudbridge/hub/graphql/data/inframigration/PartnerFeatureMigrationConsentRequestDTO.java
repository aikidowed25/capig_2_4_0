/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.inframigration;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/PartnerFeatureMigrationConsentRequestDTO;", "", "requestConsentForSmtpSettingsMigration", "", "requestConsentForCloudflareMigration", "(ZZ)V", "getRequestConsentForCloudflareMigration", "()Z", "getRequestConsentForSmtpSettingsMigration", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PartnerFeatureMigrationConsentRequestDTO {
    private final boolean requestConsentForSmtpSettingsMigration;
    private final boolean requestConsentForCloudflareMigration;

    public PartnerFeatureMigrationConsentRequestDTO(boolean requestConsentForSmtpSettingsMigration, boolean requestConsentForCloudflareMigration) {
        this.requestConsentForSmtpSettingsMigration = requestConsentForSmtpSettingsMigration;
        this.requestConsentForCloudflareMigration = requestConsentForCloudflareMigration;
    }

    public /* synthetic */ PartnerFeatureMigrationConsentRequestDTO(boolean bl, boolean bl2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            bl2 = false;
        }
        this(bl, bl2);
    }

    public final boolean getRequestConsentForSmtpSettingsMigration() {
        return this.requestConsentForSmtpSettingsMigration;
    }

    public final boolean getRequestConsentForCloudflareMigration() {
        return this.requestConsentForCloudflareMigration;
    }

    public final boolean component1() {
        return this.requestConsentForSmtpSettingsMigration;
    }

    public final boolean component2() {
        return this.requestConsentForCloudflareMigration;
    }

    @NotNull
    public final PartnerFeatureMigrationConsentRequestDTO copy(boolean requestConsentForSmtpSettingsMigration, boolean requestConsentForCloudflareMigration) {
        return new PartnerFeatureMigrationConsentRequestDTO(requestConsentForSmtpSettingsMigration, requestConsentForCloudflareMigration);
    }

    public static /* synthetic */ PartnerFeatureMigrationConsentRequestDTO copy$default(PartnerFeatureMigrationConsentRequestDTO partnerFeatureMigrationConsentRequestDTO, boolean bl, boolean bl2, int n, Object object) {
        if ((n & 1) != 0) {
            bl = partnerFeatureMigrationConsentRequestDTO.requestConsentForSmtpSettingsMigration;
        }
        if ((n & 2) != 0) {
            bl2 = partnerFeatureMigrationConsentRequestDTO.requestConsentForCloudflareMigration;
        }
        return partnerFeatureMigrationConsentRequestDTO.copy(bl, bl2);
    }

    @NotNull
    public String toString() {
        return "PartnerFeatureMigrationConsentRequestDTO(requestConsentForSmtpSettingsMigration=" + this.requestConsentForSmtpSettingsMigration + ", requestConsentForCloudflareMigration=" + this.requestConsentForCloudflareMigration + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.requestConsentForSmtpSettingsMigration);
        result2 = result2 * 31 + Boolean.hashCode(this.requestConsentForCloudflareMigration);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerFeatureMigrationConsentRequestDTO)) {
            return false;
        }
        PartnerFeatureMigrationConsentRequestDTO partnerFeatureMigrationConsentRequestDTO = (PartnerFeatureMigrationConsentRequestDTO)other;
        if (this.requestConsentForSmtpSettingsMigration != partnerFeatureMigrationConsentRequestDTO.requestConsentForSmtpSettingsMigration) {
            return false;
        }
        return this.requestConsentForCloudflareMigration == partnerFeatureMigrationConsentRequestDTO.requestConsentForCloudflareMigration;
    }

    public PartnerFeatureMigrationConsentRequestDTO() {
        this(false, false, 3, null);
    }
}

