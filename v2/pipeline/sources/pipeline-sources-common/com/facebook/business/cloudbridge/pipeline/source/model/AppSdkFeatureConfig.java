/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_EMPTY)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0016\b\u0003\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0016\b\u0003\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0016\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\bJ\u0017\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u00c6\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u00c6\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u00c6\u0003JQ\u0010\u0014\u001a\u00020\u00002\u0016\b\u0003\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0016\b\u0003\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0016\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0004H\u00d6\u0001R*\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR*\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR*\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\f\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkFeatureConfig;", "", "telemetryConfig", "", "", "", "crashShieldConfig", "featureConfig", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getCrashShieldConfig", "()Ljava/util/Map;", "setCrashShieldConfig", "(Ljava/util/Map;)V", "getFeatureConfig", "setFeatureConfig", "getTelemetryConfig", "setTelemetryConfig", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AppSdkFeatureConfig {
    @Nullable
    private Map<String, Boolean> telemetryConfig;
    @Nullable
    private Map<String, Boolean> crashShieldConfig;
    @Nullable
    private Map<String, Boolean> featureConfig;

    public AppSdkFeatureConfig(@JsonProperty(value="telemetry") @Nullable Map<String, Boolean> telemetryConfig, @JsonProperty(value="crash_shield") @Nullable Map<String, Boolean> crashShieldConfig, @JsonProperty(value="features") @Nullable Map<String, Boolean> featureConfig) {
        this.telemetryConfig = telemetryConfig;
        this.crashShieldConfig = crashShieldConfig;
        this.featureConfig = featureConfig;
    }

    public /* synthetic */ AppSdkFeatureConfig(Map map, Map map2, Map map3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            map = null;
        }
        if ((n & 2) != 0) {
            map2 = null;
        }
        if ((n & 4) != 0) {
            map3 = null;
        }
        this(map, map2, map3);
    }

    @JsonProperty(value="telemetry")
    @Nullable
    public final Map<String, Boolean> getTelemetryConfig() {
        return this.telemetryConfig;
    }

    public final void setTelemetryConfig(@Nullable Map<String, Boolean> map) {
        this.telemetryConfig = map;
    }

    @JsonProperty(value="crash_shield")
    @Nullable
    public final Map<String, Boolean> getCrashShieldConfig() {
        return this.crashShieldConfig;
    }

    public final void setCrashShieldConfig(@Nullable Map<String, Boolean> map) {
        this.crashShieldConfig = map;
    }

    @JsonProperty(value="features")
    @Nullable
    public final Map<String, Boolean> getFeatureConfig() {
        return this.featureConfig;
    }

    public final void setFeatureConfig(@Nullable Map<String, Boolean> map) {
        this.featureConfig = map;
    }

    @Nullable
    public final Map<String, Boolean> component1() {
        return this.telemetryConfig;
    }

    @Nullable
    public final Map<String, Boolean> component2() {
        return this.crashShieldConfig;
    }

    @Nullable
    public final Map<String, Boolean> component3() {
        return this.featureConfig;
    }

    @NotNull
    public final AppSdkFeatureConfig copy(@JsonProperty(value="telemetry") @Nullable Map<String, Boolean> telemetryConfig, @JsonProperty(value="crash_shield") @Nullable Map<String, Boolean> crashShieldConfig, @JsonProperty(value="features") @Nullable Map<String, Boolean> featureConfig) {
        return new AppSdkFeatureConfig(telemetryConfig, crashShieldConfig, featureConfig);
    }

    public static /* synthetic */ AppSdkFeatureConfig copy$default(AppSdkFeatureConfig appSdkFeatureConfig, Map map, Map map2, Map map3, int n, Object object) {
        if ((n & 1) != 0) {
            map = appSdkFeatureConfig.telemetryConfig;
        }
        if ((n & 2) != 0) {
            map2 = appSdkFeatureConfig.crashShieldConfig;
        }
        if ((n & 4) != 0) {
            map3 = appSdkFeatureConfig.featureConfig;
        }
        return appSdkFeatureConfig.copy(map, map2, map3);
    }

    @NotNull
    public String toString() {
        return "AppSdkFeatureConfig(telemetryConfig=" + this.telemetryConfig + ", crashShieldConfig=" + this.crashShieldConfig + ", featureConfig=" + this.featureConfig + ")";
    }

    public int hashCode() {
        int result = this.telemetryConfig == null ? 0 : ((Object)this.telemetryConfig).hashCode();
        result = result * 31 + (this.crashShieldConfig == null ? 0 : ((Object)this.crashShieldConfig).hashCode());
        result = result * 31 + (this.featureConfig == null ? 0 : ((Object)this.featureConfig).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppSdkFeatureConfig)) {
            return false;
        }
        AppSdkFeatureConfig appSdkFeatureConfig = (AppSdkFeatureConfig)other;
        if (!Intrinsics.areEqual(this.telemetryConfig, appSdkFeatureConfig.telemetryConfig)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.crashShieldConfig, appSdkFeatureConfig.crashShieldConfig)) {
            return false;
        }
        return Intrinsics.areEqual(this.featureConfig, appSdkFeatureConfig.featureConfig);
    }

    public AppSdkFeatureConfig() {
        this(null, null, null, 7, null);
    }
}

