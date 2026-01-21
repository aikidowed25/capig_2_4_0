/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.expediagroup.graphql.generator.annotations.GraphQLName
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.expediagroup.graphql.generator.annotations.GraphQLName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@GraphQLName(value="FeaturesConfig")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/CAPIGFeatureConfigDTO;", "", "displayPublishingErrors", "", "displayDomainsList", "displayDownloadLogs", "fbeOnboardingEnabled", "dataRoutingEnabled", "(ZZZZZ)V", "getDataRoutingEnabled", "()Z", "getDisplayDomainsList", "getDisplayDownloadLogs", "getDisplayPublishingErrors", "getFbeOnboardingEnabled", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class CAPIGFeatureConfigDTO {
    private final boolean displayPublishingErrors;
    private final boolean displayDomainsList;
    private final boolean displayDownloadLogs;
    private final boolean fbeOnboardingEnabled;
    private final boolean dataRoutingEnabled;

    public CAPIGFeatureConfigDTO(boolean displayPublishingErrors, boolean displayDomainsList, boolean displayDownloadLogs, boolean fbeOnboardingEnabled, boolean dataRoutingEnabled) {
        this.displayPublishingErrors = displayPublishingErrors;
        this.displayDomainsList = displayDomainsList;
        this.displayDownloadLogs = displayDownloadLogs;
        this.fbeOnboardingEnabled = fbeOnboardingEnabled;
        this.dataRoutingEnabled = dataRoutingEnabled;
    }

    public /* synthetic */ CAPIGFeatureConfigDTO(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = true;
        }
        if ((n & 2) != 0) {
            bl2 = false;
        }
        if ((n & 4) != 0) {
            bl3 = false;
        }
        if ((n & 8) != 0) {
            bl4 = true;
        }
        if ((n & 0x10) != 0) {
            bl5 = true;
        }
        this(bl, bl2, bl3, bl4, bl5);
    }

    public final boolean getDisplayPublishingErrors() {
        return this.displayPublishingErrors;
    }

    public final boolean getDisplayDomainsList() {
        return this.displayDomainsList;
    }

    public final boolean getDisplayDownloadLogs() {
        return this.displayDownloadLogs;
    }

    public final boolean getFbeOnboardingEnabled() {
        return this.fbeOnboardingEnabled;
    }

    public final boolean getDataRoutingEnabled() {
        return this.dataRoutingEnabled;
    }

    public final boolean component1() {
        return this.displayPublishingErrors;
    }

    public final boolean component2() {
        return this.displayDomainsList;
    }

    public final boolean component3() {
        return this.displayDownloadLogs;
    }

    public final boolean component4() {
        return this.fbeOnboardingEnabled;
    }

    public final boolean component5() {
        return this.dataRoutingEnabled;
    }

    @NotNull
    public final CAPIGFeatureConfigDTO copy(boolean displayPublishingErrors, boolean displayDomainsList, boolean displayDownloadLogs, boolean fbeOnboardingEnabled, boolean dataRoutingEnabled) {
        return new CAPIGFeatureConfigDTO(displayPublishingErrors, displayDomainsList, displayDownloadLogs, fbeOnboardingEnabled, dataRoutingEnabled);
    }

    public static /* synthetic */ CAPIGFeatureConfigDTO copy$default(CAPIGFeatureConfigDTO cAPIGFeatureConfigDTO, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, int n, Object object) {
        if ((n & 1) != 0) {
            bl = cAPIGFeatureConfigDTO.displayPublishingErrors;
        }
        if ((n & 2) != 0) {
            bl2 = cAPIGFeatureConfigDTO.displayDomainsList;
        }
        if ((n & 4) != 0) {
            bl3 = cAPIGFeatureConfigDTO.displayDownloadLogs;
        }
        if ((n & 8) != 0) {
            bl4 = cAPIGFeatureConfigDTO.fbeOnboardingEnabled;
        }
        if ((n & 0x10) != 0) {
            bl5 = cAPIGFeatureConfigDTO.dataRoutingEnabled;
        }
        return cAPIGFeatureConfigDTO.copy(bl, bl2, bl3, bl4, bl5);
    }

    @NotNull
    public String toString() {
        return "CAPIGFeatureConfigDTO(displayPublishingErrors=" + this.displayPublishingErrors + ", displayDomainsList=" + this.displayDomainsList + ", displayDownloadLogs=" + this.displayDownloadLogs + ", fbeOnboardingEnabled=" + this.fbeOnboardingEnabled + ", dataRoutingEnabled=" + this.dataRoutingEnabled + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.displayPublishingErrors);
        result = result * 31 + Boolean.hashCode(this.displayDomainsList);
        result = result * 31 + Boolean.hashCode(this.displayDownloadLogs);
        result = result * 31 + Boolean.hashCode(this.fbeOnboardingEnabled);
        result = result * 31 + Boolean.hashCode(this.dataRoutingEnabled);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CAPIGFeatureConfigDTO)) {
            return false;
        }
        CAPIGFeatureConfigDTO cAPIGFeatureConfigDTO = (CAPIGFeatureConfigDTO)other;
        if (this.displayPublishingErrors != cAPIGFeatureConfigDTO.displayPublishingErrors) {
            return false;
        }
        if (this.displayDomainsList != cAPIGFeatureConfigDTO.displayDomainsList) {
            return false;
        }
        if (this.displayDownloadLogs != cAPIGFeatureConfigDTO.displayDownloadLogs) {
            return false;
        }
        if (this.fbeOnboardingEnabled != cAPIGFeatureConfigDTO.fbeOnboardingEnabled) {
            return false;
        }
        return this.dataRoutingEnabled == cAPIGFeatureConfigDTO.dataRoutingEnabled;
    }

    public CAPIGFeatureConfigDTO() {
        this(false, false, false, false, false, 31, null);
    }
}

