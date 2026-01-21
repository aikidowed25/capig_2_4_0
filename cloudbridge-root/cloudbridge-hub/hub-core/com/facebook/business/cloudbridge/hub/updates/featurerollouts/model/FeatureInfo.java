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
package com.facebook.business.cloudbridge.hub.updates.featurerollouts.model;

import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeatureProperty;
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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J%\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/FeatureInfo;", "", "component", "", "properties", "", "Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/FeatureProperty;", "(Ljava/lang/String;Ljava/util/List;)V", "getComponent", "()Ljava/lang/String;", "getProperties", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class FeatureInfo {
    @Nullable
    private final String component;
    @NotNull
    private final List<FeatureProperty> properties;

    public FeatureInfo(@JsonProperty(value="component") @Nullable String component, @JsonProperty(value="properties") @NotNull List<FeatureProperty> properties) {
        Intrinsics.checkNotNullParameter(properties, (String)"properties");
        this.component = component;
        this.properties = properties;
    }

    public /* synthetic */ FeatureInfo(String string, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(string, list);
    }

    @Nullable
    public final String getComponent() {
        return this.component;
    }

    @NotNull
    public final List<FeatureProperty> getProperties() {
        return this.properties;
    }

    @Nullable
    public final String component1() {
        return this.component;
    }

    @NotNull
    public final List<FeatureProperty> component2() {
        return this.properties;
    }

    @NotNull
    public final FeatureInfo copy(@JsonProperty(value="component") @Nullable String component, @JsonProperty(value="properties") @NotNull List<FeatureProperty> properties) {
        Intrinsics.checkNotNullParameter(properties, (String)"properties");
        return new FeatureInfo(component, properties);
    }

    public static /* synthetic */ FeatureInfo copy$default(FeatureInfo featureInfo, String string, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = featureInfo.component;
        }
        if ((n & 2) != 0) {
            list = featureInfo.properties;
        }
        return featureInfo.copy(string, list);
    }

    @NotNull
    public String toString() {
        return "FeatureInfo(component=" + this.component + ", properties=" + this.properties + ")";
    }

    public int hashCode() {
        int result2 = this.component == null ? 0 : this.component.hashCode();
        result2 = result2 * 31 + ((Object)this.properties).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureInfo)) {
            return false;
        }
        FeatureInfo featureInfo = (FeatureInfo)other;
        if (!Intrinsics.areEqual((Object)this.component, (Object)featureInfo.component)) {
            return false;
        }
        return Intrinsics.areEqual(this.properties, featureInfo.properties);
    }

    public FeatureInfo() {
        this(null, null, 3, null);
    }
}

