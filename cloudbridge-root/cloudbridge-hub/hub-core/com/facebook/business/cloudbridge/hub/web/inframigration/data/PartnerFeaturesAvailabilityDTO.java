/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.data;

import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\t\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/PartnerFeaturesAvailabilityDTO;", "", "isSMTPSetup", "", "domainSetupType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO;", "(ZLcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO;)V", "getDomainSetupType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PartnerFeaturesAvailabilityDTO {
    private final boolean isSMTPSetup;
    @NotNull
    private final DomainSetupTypeDTO domainSetupType;

    public PartnerFeaturesAvailabilityDTO(boolean isSMTPSetup, @NotNull DomainSetupTypeDTO domainSetupType) {
        Intrinsics.checkNotNullParameter((Object)domainSetupType, (String)"domainSetupType");
        this.isSMTPSetup = isSMTPSetup;
        this.domainSetupType = domainSetupType;
    }

    public final boolean isSMTPSetup() {
        return this.isSMTPSetup;
    }

    @NotNull
    public final DomainSetupTypeDTO getDomainSetupType() {
        return this.domainSetupType;
    }

    public final boolean component1() {
        return this.isSMTPSetup;
    }

    @NotNull
    public final DomainSetupTypeDTO component2() {
        return this.domainSetupType;
    }

    @NotNull
    public final PartnerFeaturesAvailabilityDTO copy(boolean isSMTPSetup, @NotNull DomainSetupTypeDTO domainSetupType) {
        Intrinsics.checkNotNullParameter((Object)domainSetupType, (String)"domainSetupType");
        return new PartnerFeaturesAvailabilityDTO(isSMTPSetup, domainSetupType);
    }

    public static /* synthetic */ PartnerFeaturesAvailabilityDTO copy$default(PartnerFeaturesAvailabilityDTO partnerFeaturesAvailabilityDTO, boolean bl, DomainSetupTypeDTO domainSetupTypeDTO, int n, Object object) {
        if ((n & 1) != 0) {
            bl = partnerFeaturesAvailabilityDTO.isSMTPSetup;
        }
        if ((n & 2) != 0) {
            domainSetupTypeDTO = partnerFeaturesAvailabilityDTO.domainSetupType;
        }
        return partnerFeaturesAvailabilityDTO.copy(bl, domainSetupTypeDTO);
    }

    @NotNull
    public String toString() {
        return "PartnerFeaturesAvailabilityDTO(isSMTPSetup=" + this.isSMTPSetup + ", domainSetupType=" + this.domainSetupType + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.isSMTPSetup);
        result2 = result2 * 31 + this.domainSetupType.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerFeaturesAvailabilityDTO)) {
            return false;
        }
        PartnerFeaturesAvailabilityDTO partnerFeaturesAvailabilityDTO = (PartnerFeaturesAvailabilityDTO)other;
        if (this.isSMTPSetup != partnerFeaturesAvailabilityDTO.isSMTPSetup) {
            return false;
        }
        return this.domainSetupType == partnerFeaturesAvailabilityDTO.domainSetupType;
    }
}

