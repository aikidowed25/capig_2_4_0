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

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u0015\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u001f\u0010\t\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/FeatureProperties;", "", "featureProperties", "", "", "(Ljava/util/Map;)V", "getFeatureProperties", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.storage-component-feature-config.jar-java17"})
public final class FeatureProperties {
    @NotNull
    private final Map<String, String> featureProperties;

    public FeatureProperties(@NotNull Map<String, String> featureProperties) {
        Intrinsics.checkNotNullParameter(featureProperties, (String)"featureProperties");
        this.featureProperties = featureProperties;
    }

    public /* synthetic */ FeatureProperties(Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        this(map);
    }

    @NotNull
    public final Map<String, String> getFeatureProperties() {
        return this.featureProperties;
    }

    @NotNull
    public final Map<String, String> component1() {
        return this.featureProperties;
    }

    @NotNull
    public final FeatureProperties copy(@NotNull Map<String, String> featureProperties) {
        Intrinsics.checkNotNullParameter(featureProperties, (String)"featureProperties");
        return new FeatureProperties(featureProperties);
    }

    public static /* synthetic */ FeatureProperties copy$default(FeatureProperties featureProperties, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            map = featureProperties.featureProperties;
        }
        return featureProperties.copy(map);
    }

    @NotNull
    public String toString() {
        return "FeatureProperties(featureProperties=" + this.featureProperties + ")";
    }

    public int hashCode() {
        return ((Object)this.featureProperties).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureProperties)) {
            return false;
        }
        FeatureProperties featureProperties = (FeatureProperties)other;
        return Intrinsics.areEqual(this.featureProperties, featureProperties.featureProperties);
    }

    public FeatureProperties() {
        this(null, 1, null);
    }
}

