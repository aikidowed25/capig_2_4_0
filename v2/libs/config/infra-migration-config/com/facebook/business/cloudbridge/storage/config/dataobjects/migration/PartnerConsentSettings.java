/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonAlias
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects.migration;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerConsentSettings;", "", "shouldMigrateSmtpSettings", "", "shouldMigrateUsers", "shouldMigrateCloudflare", "(ZZZ)V", "getShouldMigrateCloudflare", "()Z", "getShouldMigrateSmtpSettings", "getShouldMigrateUsers", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class PartnerConsentSettings {
    private final boolean shouldMigrateSmtpSettings;
    private final boolean shouldMigrateUsers;
    private final boolean shouldMigrateCloudflare;

    public PartnerConsentSettings(@JsonProperty(value="shouldMigrateSmtpSettings") @JsonAlias(value={"shouldMigrateSmtp"}) boolean shouldMigrateSmtpSettings, @JsonProperty(value="shouldMigrateUsers") @JsonAlias(value={"shouldMigrateTenantUsers"}) boolean shouldMigrateUsers, @JsonProperty(value="shouldMigrateCloudflare") boolean shouldMigrateCloudflare) {
        this.shouldMigrateSmtpSettings = shouldMigrateSmtpSettings;
        this.shouldMigrateUsers = shouldMigrateUsers;
        this.shouldMigrateCloudflare = shouldMigrateCloudflare;
    }

    public /* synthetic */ PartnerConsentSettings(boolean bl, boolean bl2, boolean bl3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            bl2 = false;
        }
        if ((n & 4) != 0) {
            bl3 = false;
        }
        this(bl, bl2, bl3);
    }

    public final boolean getShouldMigrateSmtpSettings() {
        return this.shouldMigrateSmtpSettings;
    }

    public final boolean getShouldMigrateUsers() {
        return this.shouldMigrateUsers;
    }

    public final boolean getShouldMigrateCloudflare() {
        return this.shouldMigrateCloudflare;
    }

    public final boolean component1() {
        return this.shouldMigrateSmtpSettings;
    }

    public final boolean component2() {
        return this.shouldMigrateUsers;
    }

    public final boolean component3() {
        return this.shouldMigrateCloudflare;
    }

    @NotNull
    public final PartnerConsentSettings copy(@JsonProperty(value="shouldMigrateSmtpSettings") @JsonAlias(value={"shouldMigrateSmtp"}) boolean shouldMigrateSmtpSettings, @JsonProperty(value="shouldMigrateUsers") @JsonAlias(value={"shouldMigrateTenantUsers"}) boolean shouldMigrateUsers, @JsonProperty(value="shouldMigrateCloudflare") boolean shouldMigrateCloudflare) {
        return new PartnerConsentSettings(shouldMigrateSmtpSettings, shouldMigrateUsers, shouldMigrateCloudflare);
    }

    public static /* synthetic */ PartnerConsentSettings copy$default(PartnerConsentSettings partnerConsentSettings, boolean bl, boolean bl2, boolean bl3, int n, Object object) {
        if ((n & 1) != 0) {
            bl = partnerConsentSettings.shouldMigrateSmtpSettings;
        }
        if ((n & 2) != 0) {
            bl2 = partnerConsentSettings.shouldMigrateUsers;
        }
        if ((n & 4) != 0) {
            bl3 = partnerConsentSettings.shouldMigrateCloudflare;
        }
        return partnerConsentSettings.copy(bl, bl2, bl3);
    }

    @NotNull
    public String toString() {
        return "PartnerConsentSettings(shouldMigrateSmtpSettings=" + this.shouldMigrateSmtpSettings + ", shouldMigrateUsers=" + this.shouldMigrateUsers + ", shouldMigrateCloudflare=" + this.shouldMigrateCloudflare + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.shouldMigrateSmtpSettings);
        result = result * 31 + Boolean.hashCode(this.shouldMigrateUsers);
        result = result * 31 + Boolean.hashCode(this.shouldMigrateCloudflare);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerConsentSettings)) {
            return false;
        }
        PartnerConsentSettings partnerConsentSettings = (PartnerConsentSettings)other;
        if (this.shouldMigrateSmtpSettings != partnerConsentSettings.shouldMigrateSmtpSettings) {
            return false;
        }
        if (this.shouldMigrateUsers != partnerConsentSettings.shouldMigrateUsers) {
            return false;
        }
        return this.shouldMigrateCloudflare == partnerConsentSettings.shouldMigrateCloudflare;
    }

    public PartnerConsentSettings() {
        this(false, false, false, 7, null);
    }
}

