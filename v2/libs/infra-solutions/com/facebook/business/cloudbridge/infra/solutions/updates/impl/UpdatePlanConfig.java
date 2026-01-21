/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B%\u0012\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u0006\u0010\u0013\u001a\u00020\u000fJ\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdatePlanConfig;", "", "updatePlans", "", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdatePlanConfig$UpdatePlan;", "bundleLocations", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdatePlanConfig$BundleLocation;", "(Ljava/util/List;Ljava/util/List;)V", "getBundleLocations", "()Ljava/util/List;", "getUpdatePlans", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "isEmpty", "toString", "", "BundleLocation", "UpdatePlan", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class UpdatePlanConfig {
    @NotNull
    private final List<UpdatePlan> updatePlans;
    @NotNull
    private final List<BundleLocation> bundleLocations;

    public UpdatePlanConfig(@JsonProperty(value="update_plans") @NotNull List<UpdatePlan> updatePlans, @JsonProperty(value="bundle_locations") @NotNull List<BundleLocation> bundleLocations) {
        Intrinsics.checkNotNullParameter(updatePlans, (String)"updatePlans");
        Intrinsics.checkNotNullParameter(bundleLocations, (String)"bundleLocations");
        this.updatePlans = updatePlans;
        this.bundleLocations = bundleLocations;
    }

    public /* synthetic */ UpdatePlanConfig(List list, List list2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        this(list, list2);
    }

    @NotNull
    public final List<UpdatePlan> getUpdatePlans() {
        return this.updatePlans;
    }

    @NotNull
    public final List<BundleLocation> getBundleLocations() {
        return this.bundleLocations;
    }

    public final boolean isEmpty() {
        return this.updatePlans.isEmpty();
    }

    @NotNull
    public final List<UpdatePlan> component1() {
        return this.updatePlans;
    }

    @NotNull
    public final List<BundleLocation> component2() {
        return this.bundleLocations;
    }

    @NotNull
    public final UpdatePlanConfig copy(@JsonProperty(value="update_plans") @NotNull List<UpdatePlan> updatePlans, @JsonProperty(value="bundle_locations") @NotNull List<BundleLocation> bundleLocations) {
        Intrinsics.checkNotNullParameter(updatePlans, (String)"updatePlans");
        Intrinsics.checkNotNullParameter(bundleLocations, (String)"bundleLocations");
        return new UpdatePlanConfig(updatePlans, bundleLocations);
    }

    public static /* synthetic */ UpdatePlanConfig copy$default(UpdatePlanConfig updatePlanConfig, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            list = updatePlanConfig.updatePlans;
        }
        if ((n & 2) != 0) {
            list2 = updatePlanConfig.bundleLocations;
        }
        return updatePlanConfig.copy(list, list2);
    }

    @NotNull
    public String toString() {
        return "UpdatePlanConfig(updatePlans=" + this.updatePlans + ", bundleLocations=" + this.bundleLocations + ")";
    }

    public int hashCode() {
        int result = ((Object)this.updatePlans).hashCode();
        result = result * 31 + ((Object)this.bundleLocations).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdatePlanConfig)) {
            return false;
        }
        UpdatePlanConfig updatePlanConfig = (UpdatePlanConfig)other;
        if (!Intrinsics.areEqual(this.updatePlans, updatePlanConfig.updatePlans)) {
            return false;
        }
        return Intrinsics.areEqual(this.bundleLocations, updatePlanConfig.bundleLocations);
    }

    public UpdatePlanConfig() {
        this(null, null, 3, null);
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdatePlanConfig$BundleLocation;", "", "updateVersion", "", "location", "(Ljava/lang/String;Ljava/lang/String;)V", "getLocation", "()Ljava/lang/String;", "getUpdateVersion", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class BundleLocation {
        @NotNull
        private final String updateVersion;
        @NotNull
        private final String location;

        public BundleLocation(@JsonProperty(value="update_version") @NotNull String updateVersion, @JsonProperty(value="location") @NotNull String location) {
            Intrinsics.checkNotNullParameter((Object)updateVersion, (String)"updateVersion");
            Intrinsics.checkNotNullParameter((Object)location, (String)"location");
            this.updateVersion = updateVersion;
            this.location = location;
        }

        public /* synthetic */ BundleLocation(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                string = "";
            }
            if ((n & 2) != 0) {
                string2 = "";
            }
            this(string, string2);
        }

        @NotNull
        public final String getUpdateVersion() {
            return this.updateVersion;
        }

        @NotNull
        public final String getLocation() {
            return this.location;
        }

        @NotNull
        public final String component1() {
            return this.updateVersion;
        }

        @NotNull
        public final String component2() {
            return this.location;
        }

        @NotNull
        public final BundleLocation copy(@JsonProperty(value="update_version") @NotNull String updateVersion, @JsonProperty(value="location") @NotNull String location) {
            Intrinsics.checkNotNullParameter((Object)updateVersion, (String)"updateVersion");
            Intrinsics.checkNotNullParameter((Object)location, (String)"location");
            return new BundleLocation(updateVersion, location);
        }

        public static /* synthetic */ BundleLocation copy$default(BundleLocation bundleLocation, String string, String string2, int n, Object object) {
            if ((n & 1) != 0) {
                string = bundleLocation.updateVersion;
            }
            if ((n & 2) != 0) {
                string2 = bundleLocation.location;
            }
            return bundleLocation.copy(string, string2);
        }

        @NotNull
        public String toString() {
            return "BundleLocation(updateVersion=" + this.updateVersion + ", location=" + this.location + ")";
        }

        public int hashCode() {
            int result = this.updateVersion.hashCode();
            result = result * 31 + this.location.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleLocation)) {
                return false;
            }
            BundleLocation bundleLocation = (BundleLocation)other;
            if (!Intrinsics.areEqual((Object)this.updateVersion, (Object)bundleLocation.updateVersion)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.location, (Object)bundleLocation.location);
        }

        public BundleLocation() {
            this(null, null, 3, null);
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdatePlanConfig$UpdatePlan;", "", "baseVersion", "", "updateVersion", "(Ljava/lang/String;Ljava/lang/String;)V", "getBaseVersion", "()Ljava/lang/String;", "getUpdateVersion", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class UpdatePlan {
        @NotNull
        private final String baseVersion;
        @NotNull
        private final String updateVersion;

        public UpdatePlan(@JsonProperty(value="base_version") @NotNull String baseVersion, @JsonProperty(value="update_version") @NotNull String updateVersion) {
            Intrinsics.checkNotNullParameter((Object)baseVersion, (String)"baseVersion");
            Intrinsics.checkNotNullParameter((Object)updateVersion, (String)"updateVersion");
            this.baseVersion = baseVersion;
            this.updateVersion = updateVersion;
        }

        public /* synthetic */ UpdatePlan(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                string = "";
            }
            if ((n & 2) != 0) {
                string2 = "";
            }
            this(string, string2);
        }

        @NotNull
        public final String getBaseVersion() {
            return this.baseVersion;
        }

        @NotNull
        public final String getUpdateVersion() {
            return this.updateVersion;
        }

        @NotNull
        public final String component1() {
            return this.baseVersion;
        }

        @NotNull
        public final String component2() {
            return this.updateVersion;
        }

        @NotNull
        public final UpdatePlan copy(@JsonProperty(value="base_version") @NotNull String baseVersion, @JsonProperty(value="update_version") @NotNull String updateVersion) {
            Intrinsics.checkNotNullParameter((Object)baseVersion, (String)"baseVersion");
            Intrinsics.checkNotNullParameter((Object)updateVersion, (String)"updateVersion");
            return new UpdatePlan(baseVersion, updateVersion);
        }

        public static /* synthetic */ UpdatePlan copy$default(UpdatePlan updatePlan, String string, String string2, int n, Object object) {
            if ((n & 1) != 0) {
                string = updatePlan.baseVersion;
            }
            if ((n & 2) != 0) {
                string2 = updatePlan.updateVersion;
            }
            return updatePlan.copy(string, string2);
        }

        @NotNull
        public String toString() {
            return "UpdatePlan(baseVersion=" + this.baseVersion + ", updateVersion=" + this.updateVersion + ")";
        }

        public int hashCode() {
            int result = this.baseVersion.hashCode();
            result = result * 31 + this.updateVersion.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatePlan)) {
                return false;
            }
            UpdatePlan updatePlan = (UpdatePlan)other;
            if (!Intrinsics.areEqual((Object)this.baseVersion, (Object)updatePlan.baseVersion)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.updateVersion, (Object)updatePlan.updateVersion);
        }

        public UpdatePlan() {
            this(null, null, 3, null);
        }
    }
}

