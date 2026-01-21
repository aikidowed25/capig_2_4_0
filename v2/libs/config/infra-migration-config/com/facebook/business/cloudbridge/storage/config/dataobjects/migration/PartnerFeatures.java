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
package com.facebook.business.cloudbridge.storage.config.dataobjects.migration;

import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerFeatureMigrationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerFeatures;", "", "smtp", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerFeatureMigrationStatus;", "cloudflare", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerFeatureMigrationStatus;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerFeatureMigrationStatus;)V", "getCloudflare", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerFeatureMigrationStatus;", "getSmtp", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class PartnerFeatures {
    @NotNull
    private final PartnerFeatureMigrationStatus smtp;
    @NotNull
    private final PartnerFeatureMigrationStatus cloudflare;

    public PartnerFeatures(@NotNull PartnerFeatureMigrationStatus smtp, @NotNull PartnerFeatureMigrationStatus cloudflare) {
        Intrinsics.checkNotNullParameter((Object)smtp, (String)"smtp");
        Intrinsics.checkNotNullParameter((Object)cloudflare, (String)"cloudflare");
        this.smtp = smtp;
        this.cloudflare = cloudflare;
    }

    public /* synthetic */ PartnerFeatures(PartnerFeatureMigrationStatus partnerFeatureMigrationStatus, PartnerFeatureMigrationStatus partnerFeatureMigrationStatus2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            partnerFeatureMigrationStatus = new PartnerFeatureMigrationStatus(null, 1, null);
        }
        if ((n & 2) != 0) {
            partnerFeatureMigrationStatus2 = new PartnerFeatureMigrationStatus(null, 1, null);
        }
        this(partnerFeatureMigrationStatus, partnerFeatureMigrationStatus2);
    }

    @NotNull
    public final PartnerFeatureMigrationStatus getSmtp() {
        return this.smtp;
    }

    @NotNull
    public final PartnerFeatureMigrationStatus getCloudflare() {
        return this.cloudflare;
    }

    @NotNull
    public final PartnerFeatureMigrationStatus component1() {
        return this.smtp;
    }

    @NotNull
    public final PartnerFeatureMigrationStatus component2() {
        return this.cloudflare;
    }

    @NotNull
    public final PartnerFeatures copy(@NotNull PartnerFeatureMigrationStatus smtp, @NotNull PartnerFeatureMigrationStatus cloudflare) {
        Intrinsics.checkNotNullParameter((Object)smtp, (String)"smtp");
        Intrinsics.checkNotNullParameter((Object)cloudflare, (String)"cloudflare");
        return new PartnerFeatures(smtp, cloudflare);
    }

    public static /* synthetic */ PartnerFeatures copy$default(PartnerFeatures partnerFeatures, PartnerFeatureMigrationStatus partnerFeatureMigrationStatus, PartnerFeatureMigrationStatus partnerFeatureMigrationStatus2, int n, Object object) {
        if ((n & 1) != 0) {
            partnerFeatureMigrationStatus = partnerFeatures.smtp;
        }
        if ((n & 2) != 0) {
            partnerFeatureMigrationStatus2 = partnerFeatures.cloudflare;
        }
        return partnerFeatures.copy(partnerFeatureMigrationStatus, partnerFeatureMigrationStatus2);
    }

    @NotNull
    public String toString() {
        return "PartnerFeatures(smtp=" + this.smtp + ", cloudflare=" + this.cloudflare + ")";
    }

    public int hashCode() {
        int result = this.smtp.hashCode();
        result = result * 31 + this.cloudflare.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerFeatures)) {
            return false;
        }
        PartnerFeatures partnerFeatures = (PartnerFeatures)other;
        if (!Intrinsics.areEqual((Object)this.smtp, (Object)partnerFeatures.smtp)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.cloudflare, (Object)partnerFeatures.cloudflare);
    }

    public PartnerFeatures() {
        this(null, null, 3, null);
    }
}

