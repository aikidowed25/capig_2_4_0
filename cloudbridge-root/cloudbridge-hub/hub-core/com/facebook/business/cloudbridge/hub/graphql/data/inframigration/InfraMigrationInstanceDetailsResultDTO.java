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
package com.facebook.business.cloudbridge.hub.graphql.data.inframigration;

import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.PartnerFeatureMigrationConsentRequestDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/InfraMigrationInstanceDetailsResultDTO;", "", "migrationId", "", "partnerFeatureMigrationConsentRequest", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/PartnerFeatureMigrationConsentRequestDTO;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/PartnerFeatureMigrationConsentRequestDTO;)V", "getMigrationId", "()Ljava/lang/String;", "getPartnerFeatureMigrationConsentRequest", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/PartnerFeatureMigrationConsentRequestDTO;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class InfraMigrationInstanceDetailsResultDTO {
    @NotNull
    private final String migrationId;
    @NotNull
    private final PartnerFeatureMigrationConsentRequestDTO partnerFeatureMigrationConsentRequest;

    public InfraMigrationInstanceDetailsResultDTO(@NotNull String migrationId, @NotNull PartnerFeatureMigrationConsentRequestDTO partnerFeatureMigrationConsentRequest2) {
        Intrinsics.checkNotNullParameter((Object)migrationId, (String)"migrationId");
        Intrinsics.checkNotNullParameter((Object)partnerFeatureMigrationConsentRequest2, (String)"partnerFeatureMigrationConsentRequest");
        this.migrationId = migrationId;
        this.partnerFeatureMigrationConsentRequest = partnerFeatureMigrationConsentRequest2;
    }

    public /* synthetic */ InfraMigrationInstanceDetailsResultDTO(String string, PartnerFeatureMigrationConsentRequestDTO partnerFeatureMigrationConsentRequestDTO, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            partnerFeatureMigrationConsentRequestDTO = new PartnerFeatureMigrationConsentRequestDTO(false, false, 3, null);
        }
        this(string, partnerFeatureMigrationConsentRequestDTO);
    }

    @NotNull
    public final String getMigrationId() {
        return this.migrationId;
    }

    @NotNull
    public final PartnerFeatureMigrationConsentRequestDTO getPartnerFeatureMigrationConsentRequest() {
        return this.partnerFeatureMigrationConsentRequest;
    }

    @NotNull
    public final String component1() {
        return this.migrationId;
    }

    @NotNull
    public final PartnerFeatureMigrationConsentRequestDTO component2() {
        return this.partnerFeatureMigrationConsentRequest;
    }

    @NotNull
    public final InfraMigrationInstanceDetailsResultDTO copy(@NotNull String migrationId, @NotNull PartnerFeatureMigrationConsentRequestDTO partnerFeatureMigrationConsentRequest2) {
        Intrinsics.checkNotNullParameter((Object)migrationId, (String)"migrationId");
        Intrinsics.checkNotNullParameter((Object)partnerFeatureMigrationConsentRequest2, (String)"partnerFeatureMigrationConsentRequest");
        return new InfraMigrationInstanceDetailsResultDTO(migrationId, partnerFeatureMigrationConsentRequest2);
    }

    public static /* synthetic */ InfraMigrationInstanceDetailsResultDTO copy$default(InfraMigrationInstanceDetailsResultDTO infraMigrationInstanceDetailsResultDTO, String string, PartnerFeatureMigrationConsentRequestDTO partnerFeatureMigrationConsentRequestDTO, int n, Object object) {
        if ((n & 1) != 0) {
            string = infraMigrationInstanceDetailsResultDTO.migrationId;
        }
        if ((n & 2) != 0) {
            partnerFeatureMigrationConsentRequestDTO = infraMigrationInstanceDetailsResultDTO.partnerFeatureMigrationConsentRequest;
        }
        return infraMigrationInstanceDetailsResultDTO.copy(string, partnerFeatureMigrationConsentRequestDTO);
    }

    @NotNull
    public String toString() {
        return "InfraMigrationInstanceDetailsResultDTO(migrationId=" + this.migrationId + ", partnerFeatureMigrationConsentRequest=" + this.partnerFeatureMigrationConsentRequest + ")";
    }

    public int hashCode() {
        int result2 = this.migrationId.hashCode();
        result2 = result2 * 31 + this.partnerFeatureMigrationConsentRequest.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfraMigrationInstanceDetailsResultDTO)) {
            return false;
        }
        InfraMigrationInstanceDetailsResultDTO infraMigrationInstanceDetailsResultDTO = (InfraMigrationInstanceDetailsResultDTO)other;
        if (!Intrinsics.areEqual((Object)this.migrationId, (Object)infraMigrationInstanceDetailsResultDTO.migrationId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.partnerFeatureMigrationConsentRequest, (Object)infraMigrationInstanceDetailsResultDTO.partnerFeatureMigrationConsentRequest);
    }
}

