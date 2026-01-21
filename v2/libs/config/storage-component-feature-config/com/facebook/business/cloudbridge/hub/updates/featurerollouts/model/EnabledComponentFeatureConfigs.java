/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.updates.featurerollouts.model;

import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeatureProperties;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/EnabledComponentFeatureConfigs;", "", "enabledComponentFeatureConfigs", "", "", "Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/FeatureProperties;", "(Ljava/util/Map;)V", "getEnabledComponentFeatureConfigs", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.storage-component-feature-config.jar-java17"})
public final class EnabledComponentFeatureConfigs {
    @NotNull
    private final Map<String, FeatureProperties> enabledComponentFeatureConfigs;

    public EnabledComponentFeatureConfigs(@NotNull Map<String, FeatureProperties> enabledComponentFeatureConfigs) {
        Intrinsics.checkNotNullParameter(enabledComponentFeatureConfigs, (String)"enabledComponentFeatureConfigs");
        this.enabledComponentFeatureConfigs = enabledComponentFeatureConfigs;
    }

    public /* synthetic */ EnabledComponentFeatureConfigs(Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        this(map);
    }

    @NotNull
    public final Map<String, FeatureProperties> getEnabledComponentFeatureConfigs() {
        return this.enabledComponentFeatureConfigs;
    }

    @NotNull
    public final Map<String, FeatureProperties> component1() {
        return this.enabledComponentFeatureConfigs;
    }

    @NotNull
    public final EnabledComponentFeatureConfigs copy(@NotNull Map<String, FeatureProperties> enabledComponentFeatureConfigs) {
        Intrinsics.checkNotNullParameter(enabledComponentFeatureConfigs, (String)"enabledComponentFeatureConfigs");
        return new EnabledComponentFeatureConfigs(enabledComponentFeatureConfigs);
    }

    public static /* synthetic */ EnabledComponentFeatureConfigs copy$default(EnabledComponentFeatureConfigs enabledComponentFeatureConfigs, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            map = enabledComponentFeatureConfigs.enabledComponentFeatureConfigs;
        }
        return enabledComponentFeatureConfigs.copy(map);
    }

    @NotNull
    public String toString() {
        return "EnabledComponentFeatureConfigs(enabledComponentFeatureConfigs=" + this.enabledComponentFeatureConfigs + ")";
    }

    public int hashCode() {
        return ((Object)this.enabledComponentFeatureConfigs).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnabledComponentFeatureConfigs)) {
            return false;
        }
        EnabledComponentFeatureConfigs enabledComponentFeatureConfigs = (EnabledComponentFeatureConfigs)other;
        return Intrinsics.areEqual(this.enabledComponentFeatureConfigs, enabledComponentFeatureConfigs.enabledComponentFeatureConfigs);
    }

    public EnabledComponentFeatureConfigs() {
        this(null, 1, null);
    }
}

