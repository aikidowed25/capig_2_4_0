/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.updates.featurerollouts.model;

import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.EnabledComponentFeatureConfigs;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\b\u0010\r\u001a\u00020\u000eH\u0017J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u000eH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/StorageComponentFeatureConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "rolloutComponentFeatures", "Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/EnabledComponentFeatureConfigs;", "(Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/EnabledComponentFeatureConfigs;)V", "getRolloutComponentFeatures", "()Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/EnabledComponentFeatureConfigs;", "component1", "copy", "equals", "", "other", "", "getKey", "", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.storage-component-feature-config.jar-java17"})
public final class StorageComponentFeatureConfig
extends ConfigObject {
    @NotNull
    private final EnabledComponentFeatureConfigs rolloutComponentFeatures;

    public StorageComponentFeatureConfig(@JsonProperty(value="ROLLOUT_COMPONENT_FEATURES") @NotNull EnabledComponentFeatureConfigs rolloutComponentFeatures) {
        Intrinsics.checkNotNullParameter((Object)rolloutComponentFeatures, (String)"rolloutComponentFeatures");
        this.rolloutComponentFeatures = rolloutComponentFeatures;
    }

    public /* synthetic */ StorageComponentFeatureConfig(EnabledComponentFeatureConfigs enabledComponentFeatureConfigs, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            enabledComponentFeatureConfigs = new EnabledComponentFeatureConfigs(null, 1, null);
        }
        this(enabledComponentFeatureConfigs);
    }

    @NotNull
    public final EnabledComponentFeatureConfigs getRolloutComponentFeatures() {
        return this.rolloutComponentFeatures;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "STORAGE_COMPONENT_FEATURE_CONFIG";
    }

    @NotNull
    public final EnabledComponentFeatureConfigs component1() {
        return this.rolloutComponentFeatures;
    }

    @NotNull
    public final StorageComponentFeatureConfig copy(@JsonProperty(value="ROLLOUT_COMPONENT_FEATURES") @NotNull EnabledComponentFeatureConfigs rolloutComponentFeatures) {
        Intrinsics.checkNotNullParameter((Object)rolloutComponentFeatures, (String)"rolloutComponentFeatures");
        return new StorageComponentFeatureConfig(rolloutComponentFeatures);
    }

    public static /* synthetic */ StorageComponentFeatureConfig copy$default(StorageComponentFeatureConfig storageComponentFeatureConfig, EnabledComponentFeatureConfigs enabledComponentFeatureConfigs, int n, Object object) {
        if ((n & 1) != 0) {
            enabledComponentFeatureConfigs = storageComponentFeatureConfig.rolloutComponentFeatures;
        }
        return storageComponentFeatureConfig.copy(enabledComponentFeatureConfigs);
    }

    @NotNull
    public String toString() {
        return "StorageComponentFeatureConfig(rolloutComponentFeatures=" + this.rolloutComponentFeatures + ")";
    }

    public int hashCode() {
        return this.rolloutComponentFeatures.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorageComponentFeatureConfig)) {
            return false;
        }
        StorageComponentFeatureConfig storageComponentFeatureConfig = (StorageComponentFeatureConfig)((Object)other);
        return Intrinsics.areEqual((Object)this.rolloutComponentFeatures, (Object)storageComponentFeatureConfig.rolloutComponentFeatures);
    }

    public StorageComponentFeatureConfig() {
        this(null, 1, null);
    }
}

