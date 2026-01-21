/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerConsentSettings
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.data;

import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerConsentSettings;
import java.util.HashSet;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0005j\b\u0012\u0004\u0012\u00020\u0004`\u00060\u0003\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0005j\b\u0012\u0004\u0012\u00020\u0004`\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ%\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0005j\b\u0012\u0004\u0012\u00020\u0004`\u00060\u0003H\u00c6\u0003J\u0019\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0005j\b\u0012\u0004\u0012\u00020\u0004`\u0006H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\tH\u00c6\u0003JS\u0010\u0014\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0005j\b\u0012\u0004\u0012\u00020\u0004`\u00060\u00032\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0005j\b\u0012\u0004\u0012\u00020\u0004`\u00062\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0004H\u00d6\u0001R!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0005j\b\u0012\u0004\u0012\u00020\u0004`\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0005j\b\u0012\u0004\u0012\u00020\u0004`\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/AccountAndSettingsMigrationState;", "", "excludedTenantsDatasets", "", "", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "excludedTenants", "partnerConsentSettings", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerConsentSettings;", "(Ljava/util/Map;Ljava/util/HashSet;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerConsentSettings;)V", "getExcludedTenants", "()Ljava/util/HashSet;", "getExcludedTenantsDatasets", "()Ljava/util/Map;", "getPartnerConsentSettings", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerConsentSettings;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class AccountAndSettingsMigrationState {
    @NotNull
    private final Map<String, HashSet<String>> excludedTenantsDatasets;
    @NotNull
    private final HashSet<String> excludedTenants;
    @NotNull
    private final PartnerConsentSettings partnerConsentSettings;

    public AccountAndSettingsMigrationState(@NotNull Map<String, ? extends HashSet<String>> excludedTenantsDatasets, @NotNull HashSet<String> excludedTenants, @NotNull PartnerConsentSettings partnerConsentSettings) {
        Intrinsics.checkNotNullParameter(excludedTenantsDatasets, (String)"excludedTenantsDatasets");
        Intrinsics.checkNotNullParameter(excludedTenants, (String)"excludedTenants");
        Intrinsics.checkNotNullParameter((Object)partnerConsentSettings, (String)"partnerConsentSettings");
        this.excludedTenantsDatasets = excludedTenantsDatasets;
        this.excludedTenants = excludedTenants;
        this.partnerConsentSettings = partnerConsentSettings;
    }

    public /* synthetic */ AccountAndSettingsMigrationState(Map map, HashSet hashSet, PartnerConsentSettings partnerConsentSettings, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((n & 2) != 0) {
            hashSet = new HashSet<String>();
        }
        if ((n & 4) != 0) {
            partnerConsentSettings = new PartnerConsentSettings(false, false, false, 7, null);
        }
        this(map, hashSet, partnerConsentSettings);
    }

    @NotNull
    public final Map<String, HashSet<String>> getExcludedTenantsDatasets() {
        return this.excludedTenantsDatasets;
    }

    @NotNull
    public final HashSet<String> getExcludedTenants() {
        return this.excludedTenants;
    }

    @NotNull
    public final PartnerConsentSettings getPartnerConsentSettings() {
        return this.partnerConsentSettings;
    }

    @NotNull
    public final Map<String, HashSet<String>> component1() {
        return this.excludedTenantsDatasets;
    }

    @NotNull
    public final HashSet<String> component2() {
        return this.excludedTenants;
    }

    @NotNull
    public final PartnerConsentSettings component3() {
        return this.partnerConsentSettings;
    }

    @NotNull
    public final AccountAndSettingsMigrationState copy(@NotNull Map<String, ? extends HashSet<String>> excludedTenantsDatasets, @NotNull HashSet<String> excludedTenants, @NotNull PartnerConsentSettings partnerConsentSettings) {
        Intrinsics.checkNotNullParameter(excludedTenantsDatasets, (String)"excludedTenantsDatasets");
        Intrinsics.checkNotNullParameter(excludedTenants, (String)"excludedTenants");
        Intrinsics.checkNotNullParameter((Object)partnerConsentSettings, (String)"partnerConsentSettings");
        return new AccountAndSettingsMigrationState(excludedTenantsDatasets, excludedTenants, partnerConsentSettings);
    }

    public static /* synthetic */ AccountAndSettingsMigrationState copy$default(AccountAndSettingsMigrationState accountAndSettingsMigrationState, Map map, HashSet hashSet, PartnerConsentSettings partnerConsentSettings, int n, Object object) {
        if ((n & 1) != 0) {
            map = accountAndSettingsMigrationState.excludedTenantsDatasets;
        }
        if ((n & 2) != 0) {
            hashSet = accountAndSettingsMigrationState.excludedTenants;
        }
        if ((n & 4) != 0) {
            partnerConsentSettings = accountAndSettingsMigrationState.partnerConsentSettings;
        }
        return accountAndSettingsMigrationState.copy(map, hashSet, partnerConsentSettings);
    }

    @NotNull
    public String toString() {
        return "AccountAndSettingsMigrationState(excludedTenantsDatasets=" + this.excludedTenantsDatasets + ", excludedTenants=" + this.excludedTenants + ", partnerConsentSettings=" + this.partnerConsentSettings + ")";
    }

    public int hashCode() {
        int result2 = ((Object)this.excludedTenantsDatasets).hashCode();
        result2 = result2 * 31 + this.excludedTenants.hashCode();
        result2 = result2 * 31 + this.partnerConsentSettings.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountAndSettingsMigrationState)) {
            return false;
        }
        AccountAndSettingsMigrationState accountAndSettingsMigrationState = (AccountAndSettingsMigrationState)other;
        if (!Intrinsics.areEqual(this.excludedTenantsDatasets, accountAndSettingsMigrationState.excludedTenantsDatasets)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.excludedTenants, accountAndSettingsMigrationState.excludedTenants)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.partnerConsentSettings, (Object)accountAndSettingsMigrationState.partnerConsentSettings);
    }

    public AccountAndSettingsMigrationState() {
        this(null, null, null, 7, null);
    }
}

