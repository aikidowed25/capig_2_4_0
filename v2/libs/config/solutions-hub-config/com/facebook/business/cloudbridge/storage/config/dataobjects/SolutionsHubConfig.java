/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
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
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Tested in root")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\u0005\u0012\b\b\u0003\u0010\t\u001a\u00020\u0005\u0012\b\b\u0003\u0010\n\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u000b\u001a\u00020\f\u0012\b\b\u0003\u0010\r\u001a\u00020\f\u0012\b\b\u0003\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0011\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0012J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J\t\u0010$\u001a\u00020\u0005H\u00c6\u0003J\t\u0010%\u001a\u00020\u0005H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\t\u0010)\u001a\u00020\u0005H\u00c6\u0003J\t\u0010*\u001a\u00020\u0005H\u00c6\u0003J\t\u0010+\u001a\u00020\fH\u00c6\u0003J\t\u0010,\u001a\u00020\fH\u00c6\u0003J\u008b\u0001\u0010-\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00052\b\b\u0003\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\n\u001a\u00020\u00052\b\b\u0003\u0010\u000b\u001a\u00020\f2\b\b\u0003\u0010\r\u001a\u00020\f2\b\b\u0003\u0010\u000e\u001a\u00020\u00052\b\b\u0003\u0010\u000f\u001a\u00020\u00052\b\b\u0003\u0010\u0010\u001a\u00020\u00052\b\b\u0003\u0010\u0011\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010.\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u000100H\u00d6\u0003J\b\u00101\u001a\u00020\u0003H\u0017J\t\u00102\u001a\u00020\fH\u00d6\u0001J\t\u00103\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0010\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016\u00a8\u00064"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/SolutionsHubConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "defaultLandingPagePath", "", "shouldUseActiveTelemetry", "", "telemetryPublishServiceUrl", "featureBasedRolloutsServiceUrl", "shouldUseAutomaticBackup", "shouldUseFeatureBasedRollouts", "scaleInProtectionApplied", "gkeMaxEventPerSecond", "", "gkeMaxTenant", "isSignalsGatewayInstance", "isMigratingInstance", "automaticMigrationDetected", "isCapigDeprecated", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZZZIIZZZZ)V", "getAutomaticMigrationDetected", "()Z", "getDefaultLandingPagePath", "()Ljava/lang/String;", "getFeatureBasedRolloutsServiceUrl", "getGkeMaxEventPerSecond", "()I", "getGkeMaxTenant", "getScaleInProtectionApplied", "getShouldUseActiveTelemetry", "getShouldUseAutomaticBackup", "getShouldUseFeatureBasedRollouts", "getTelemetryPublishServiceUrl", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "getKey", "hashCode", "toString", "signals.cloudbridge.v2.libs.config.solutions-hub-config.jar-java17"})
public final class SolutionsHubConfig
extends ConfigObject {
    @NotNull
    private final String defaultLandingPagePath;
    private final boolean shouldUseActiveTelemetry;
    @NotNull
    private final String telemetryPublishServiceUrl;
    @NotNull
    private final String featureBasedRolloutsServiceUrl;
    private final boolean shouldUseAutomaticBackup;
    private final boolean shouldUseFeatureBasedRollouts;
    private final boolean scaleInProtectionApplied;
    private final int gkeMaxEventPerSecond;
    private final int gkeMaxTenant;
    private final boolean isSignalsGatewayInstance;
    private final boolean isMigratingInstance;
    private final boolean automaticMigrationDetected;
    private final boolean isCapigDeprecated;

    public SolutionsHubConfig(@JsonProperty(value="DEFAULT_LANDING_PAGE_PATH") @NotNull String defaultLandingPagePath, @JsonProperty(value="SHOULD_USE_ACTIVE_TELEMETRY") boolean shouldUseActiveTelemetry, @JsonProperty(value="TELEMETRY_PUBLISH_SERVICE_URL") @NotNull String telemetryPublishServiceUrl, @JsonProperty(value="FEATURE_BASED_ROLLOUTS_SERVICE_URL") @NotNull String featureBasedRolloutsServiceUrl, @JsonProperty(value="SHOULD_USE_AUTOMATIC_BACKUP") boolean shouldUseAutomaticBackup, @JsonProperty(value="SHOULD_USE_FEATURE_BASED_ROLLOUTS") boolean shouldUseFeatureBasedRollouts, @JsonProperty(value="SCALE_IN_PROTECTION_APPLIED") boolean scaleInProtectionApplied, @JsonProperty(value="GKE_MAX_EVENT_PER_SECOND") int gkeMaxEventPerSecond, @JsonProperty(value="GKE_MAX_TENANT") int gkeMaxTenant, @JsonProperty(value="IS_SIGNALS_GATEWAY_INSTANCE") boolean isSignalsGatewayInstance, @JsonProperty(value="IS_MIGRATING_INSTANCE") boolean isMigratingInstance, @JsonProperty(value="AUTOMATIC_MIGRATION_DETECTED") boolean automaticMigrationDetected, @JsonProperty(value="IS_CAPIG_DEPRECATED") boolean isCapigDeprecated) {
        Intrinsics.checkNotNullParameter((Object)defaultLandingPagePath, (String)"defaultLandingPagePath");
        Intrinsics.checkNotNullParameter((Object)telemetryPublishServiceUrl, (String)"telemetryPublishServiceUrl");
        Intrinsics.checkNotNullParameter((Object)featureBasedRolloutsServiceUrl, (String)"featureBasedRolloutsServiceUrl");
        this.defaultLandingPagePath = defaultLandingPagePath;
        this.shouldUseActiveTelemetry = shouldUseActiveTelemetry;
        this.telemetryPublishServiceUrl = telemetryPublishServiceUrl;
        this.featureBasedRolloutsServiceUrl = featureBasedRolloutsServiceUrl;
        this.shouldUseAutomaticBackup = shouldUseAutomaticBackup;
        this.shouldUseFeatureBasedRollouts = shouldUseFeatureBasedRollouts;
        this.scaleInProtectionApplied = scaleInProtectionApplied;
        this.gkeMaxEventPerSecond = gkeMaxEventPerSecond;
        this.gkeMaxTenant = gkeMaxTenant;
        this.isSignalsGatewayInstance = isSignalsGatewayInstance;
        this.isMigratingInstance = isMigratingInstance;
        this.automaticMigrationDetected = automaticMigrationDetected;
        this.isCapigDeprecated = isCapigDeprecated;
    }

    public /* synthetic */ SolutionsHubConfig(String string, boolean bl, String string2, String string3, boolean bl2, boolean bl3, boolean bl4, int n, int n2, boolean bl5, boolean bl6, boolean bl7, boolean bl8, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n3 & 1) != 0) {
            string = "/hub/";
        }
        if ((n3 & 2) != 0) {
            bl = false;
        }
        if ((n3 & 4) != 0) {
            string2 = "";
        }
        if ((n3 & 8) != 0) {
            string3 = "";
        }
        if ((n3 & 0x10) != 0) {
            bl2 = true;
        }
        if ((n3 & 0x20) != 0) {
            bl3 = true;
        }
        if ((n3 & 0x40) != 0) {
            bl4 = false;
        }
        if ((n3 & 0x80) != 0) {
            n = 100;
        }
        if ((n3 & 0x100) != 0) {
            n2 = 100;
        }
        if ((n3 & 0x200) != 0) {
            bl5 = false;
        }
        if ((n3 & 0x400) != 0) {
            bl6 = false;
        }
        if ((n3 & 0x800) != 0) {
            bl7 = false;
        }
        if ((n3 & 0x1000) != 0) {
            bl8 = false;
        }
        this(string, bl, string2, string3, bl2, bl3, bl4, n, n2, bl5, bl6, bl7, bl8);
    }

    @NotNull
    public final String getDefaultLandingPagePath() {
        return this.defaultLandingPagePath;
    }

    public final boolean getShouldUseActiveTelemetry() {
        return this.shouldUseActiveTelemetry;
    }

    @NotNull
    public final String getTelemetryPublishServiceUrl() {
        return this.telemetryPublishServiceUrl;
    }

    @NotNull
    public final String getFeatureBasedRolloutsServiceUrl() {
        return this.featureBasedRolloutsServiceUrl;
    }

    public final boolean getShouldUseAutomaticBackup() {
        return this.shouldUseAutomaticBackup;
    }

    public final boolean getShouldUseFeatureBasedRollouts() {
        return this.shouldUseFeatureBasedRollouts;
    }

    public final boolean getScaleInProtectionApplied() {
        return this.scaleInProtectionApplied;
    }

    public final int getGkeMaxEventPerSecond() {
        return this.gkeMaxEventPerSecond;
    }

    public final int getGkeMaxTenant() {
        return this.gkeMaxTenant;
    }

    public final boolean isSignalsGatewayInstance() {
        return this.isSignalsGatewayInstance;
    }

    public final boolean isMigratingInstance() {
        return this.isMigratingInstance;
    }

    public final boolean getAutomaticMigrationDetected() {
        return this.automaticMigrationDetected;
    }

    public final boolean isCapigDeprecated() {
        return this.isCapigDeprecated;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "SOLUTIONS_HUB_CONFIG";
    }

    @NotNull
    public final String component1() {
        return this.defaultLandingPagePath;
    }

    public final boolean component2() {
        return this.shouldUseActiveTelemetry;
    }

    @NotNull
    public final String component3() {
        return this.telemetryPublishServiceUrl;
    }

    @NotNull
    public final String component4() {
        return this.featureBasedRolloutsServiceUrl;
    }

    public final boolean component5() {
        return this.shouldUseAutomaticBackup;
    }

    public final boolean component6() {
        return this.shouldUseFeatureBasedRollouts;
    }

    public final boolean component7() {
        return this.scaleInProtectionApplied;
    }

    public final int component8() {
        return this.gkeMaxEventPerSecond;
    }

    public final int component9() {
        return this.gkeMaxTenant;
    }

    public final boolean component10() {
        return this.isSignalsGatewayInstance;
    }

    public final boolean component11() {
        return this.isMigratingInstance;
    }

    public final boolean component12() {
        return this.automaticMigrationDetected;
    }

    public final boolean component13() {
        return this.isCapigDeprecated;
    }

    @NotNull
    public final SolutionsHubConfig copy(@JsonProperty(value="DEFAULT_LANDING_PAGE_PATH") @NotNull String defaultLandingPagePath, @JsonProperty(value="SHOULD_USE_ACTIVE_TELEMETRY") boolean shouldUseActiveTelemetry, @JsonProperty(value="TELEMETRY_PUBLISH_SERVICE_URL") @NotNull String telemetryPublishServiceUrl, @JsonProperty(value="FEATURE_BASED_ROLLOUTS_SERVICE_URL") @NotNull String featureBasedRolloutsServiceUrl, @JsonProperty(value="SHOULD_USE_AUTOMATIC_BACKUP") boolean shouldUseAutomaticBackup, @JsonProperty(value="SHOULD_USE_FEATURE_BASED_ROLLOUTS") boolean shouldUseFeatureBasedRollouts, @JsonProperty(value="SCALE_IN_PROTECTION_APPLIED") boolean scaleInProtectionApplied, @JsonProperty(value="GKE_MAX_EVENT_PER_SECOND") int gkeMaxEventPerSecond, @JsonProperty(value="GKE_MAX_TENANT") int gkeMaxTenant, @JsonProperty(value="IS_SIGNALS_GATEWAY_INSTANCE") boolean isSignalsGatewayInstance, @JsonProperty(value="IS_MIGRATING_INSTANCE") boolean isMigratingInstance, @JsonProperty(value="AUTOMATIC_MIGRATION_DETECTED") boolean automaticMigrationDetected, @JsonProperty(value="IS_CAPIG_DEPRECATED") boolean isCapigDeprecated) {
        Intrinsics.checkNotNullParameter((Object)defaultLandingPagePath, (String)"defaultLandingPagePath");
        Intrinsics.checkNotNullParameter((Object)telemetryPublishServiceUrl, (String)"telemetryPublishServiceUrl");
        Intrinsics.checkNotNullParameter((Object)featureBasedRolloutsServiceUrl, (String)"featureBasedRolloutsServiceUrl");
        return new SolutionsHubConfig(defaultLandingPagePath, shouldUseActiveTelemetry, telemetryPublishServiceUrl, featureBasedRolloutsServiceUrl, shouldUseAutomaticBackup, shouldUseFeatureBasedRollouts, scaleInProtectionApplied, gkeMaxEventPerSecond, gkeMaxTenant, isSignalsGatewayInstance, isMigratingInstance, automaticMigrationDetected, isCapigDeprecated);
    }

    public static /* synthetic */ SolutionsHubConfig copy$default(SolutionsHubConfig solutionsHubConfig, String string, boolean bl, String string2, String string3, boolean bl2, boolean bl3, boolean bl4, int n, int n2, boolean bl5, boolean bl6, boolean bl7, boolean bl8, int n3, Object object) {
        if ((n3 & 1) != 0) {
            string = solutionsHubConfig.defaultLandingPagePath;
        }
        if ((n3 & 2) != 0) {
            bl = solutionsHubConfig.shouldUseActiveTelemetry;
        }
        if ((n3 & 4) != 0) {
            string2 = solutionsHubConfig.telemetryPublishServiceUrl;
        }
        if ((n3 & 8) != 0) {
            string3 = solutionsHubConfig.featureBasedRolloutsServiceUrl;
        }
        if ((n3 & 0x10) != 0) {
            bl2 = solutionsHubConfig.shouldUseAutomaticBackup;
        }
        if ((n3 & 0x20) != 0) {
            bl3 = solutionsHubConfig.shouldUseFeatureBasedRollouts;
        }
        if ((n3 & 0x40) != 0) {
            bl4 = solutionsHubConfig.scaleInProtectionApplied;
        }
        if ((n3 & 0x80) != 0) {
            n = solutionsHubConfig.gkeMaxEventPerSecond;
        }
        if ((n3 & 0x100) != 0) {
            n2 = solutionsHubConfig.gkeMaxTenant;
        }
        if ((n3 & 0x200) != 0) {
            bl5 = solutionsHubConfig.isSignalsGatewayInstance;
        }
        if ((n3 & 0x400) != 0) {
            bl6 = solutionsHubConfig.isMigratingInstance;
        }
        if ((n3 & 0x800) != 0) {
            bl7 = solutionsHubConfig.automaticMigrationDetected;
        }
        if ((n3 & 0x1000) != 0) {
            bl8 = solutionsHubConfig.isCapigDeprecated;
        }
        return solutionsHubConfig.copy(string, bl, string2, string3, bl2, bl3, bl4, n, n2, bl5, bl6, bl7, bl8);
    }

    @NotNull
    public String toString() {
        return "SolutionsHubConfig(defaultLandingPagePath=" + this.defaultLandingPagePath + ", shouldUseActiveTelemetry=" + this.shouldUseActiveTelemetry + ", telemetryPublishServiceUrl=" + this.telemetryPublishServiceUrl + ", featureBasedRolloutsServiceUrl=" + this.featureBasedRolloutsServiceUrl + ", shouldUseAutomaticBackup=" + this.shouldUseAutomaticBackup + ", shouldUseFeatureBasedRollouts=" + this.shouldUseFeatureBasedRollouts + ", scaleInProtectionApplied=" + this.scaleInProtectionApplied + ", gkeMaxEventPerSecond=" + this.gkeMaxEventPerSecond + ", gkeMaxTenant=" + this.gkeMaxTenant + ", isSignalsGatewayInstance=" + this.isSignalsGatewayInstance + ", isMigratingInstance=" + this.isMigratingInstance + ", automaticMigrationDetected=" + this.automaticMigrationDetected + ", isCapigDeprecated=" + this.isCapigDeprecated + ")";
    }

    public int hashCode() {
        int result = this.defaultLandingPagePath.hashCode();
        result = result * 31 + Boolean.hashCode(this.shouldUseActiveTelemetry);
        result = result * 31 + this.telemetryPublishServiceUrl.hashCode();
        result = result * 31 + this.featureBasedRolloutsServiceUrl.hashCode();
        result = result * 31 + Boolean.hashCode(this.shouldUseAutomaticBackup);
        result = result * 31 + Boolean.hashCode(this.shouldUseFeatureBasedRollouts);
        result = result * 31 + Boolean.hashCode(this.scaleInProtectionApplied);
        result = result * 31 + Integer.hashCode(this.gkeMaxEventPerSecond);
        result = result * 31 + Integer.hashCode(this.gkeMaxTenant);
        result = result * 31 + Boolean.hashCode(this.isSignalsGatewayInstance);
        result = result * 31 + Boolean.hashCode(this.isMigratingInstance);
        result = result * 31 + Boolean.hashCode(this.automaticMigrationDetected);
        result = result * 31 + Boolean.hashCode(this.isCapigDeprecated);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SolutionsHubConfig)) {
            return false;
        }
        SolutionsHubConfig solutionsHubConfig = (SolutionsHubConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.defaultLandingPagePath, (Object)solutionsHubConfig.defaultLandingPagePath)) {
            return false;
        }
        if (this.shouldUseActiveTelemetry != solutionsHubConfig.shouldUseActiveTelemetry) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.telemetryPublishServiceUrl, (Object)solutionsHubConfig.telemetryPublishServiceUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.featureBasedRolloutsServiceUrl, (Object)solutionsHubConfig.featureBasedRolloutsServiceUrl)) {
            return false;
        }
        if (this.shouldUseAutomaticBackup != solutionsHubConfig.shouldUseAutomaticBackup) {
            return false;
        }
        if (this.shouldUseFeatureBasedRollouts != solutionsHubConfig.shouldUseFeatureBasedRollouts) {
            return false;
        }
        if (this.scaleInProtectionApplied != solutionsHubConfig.scaleInProtectionApplied) {
            return false;
        }
        if (this.gkeMaxEventPerSecond != solutionsHubConfig.gkeMaxEventPerSecond) {
            return false;
        }
        if (this.gkeMaxTenant != solutionsHubConfig.gkeMaxTenant) {
            return false;
        }
        if (this.isSignalsGatewayInstance != solutionsHubConfig.isSignalsGatewayInstance) {
            return false;
        }
        if (this.isMigratingInstance != solutionsHubConfig.isMigratingInstance) {
            return false;
        }
        if (this.automaticMigrationDetected != solutionsHubConfig.automaticMigrationDetected) {
            return false;
        }
        return this.isCapigDeprecated == solutionsHubConfig.isCapigDeprecated;
    }

    public SolutionsHubConfig() {
        this(null, false, null, null, false, false, false, 0, 0, false, false, false, false, 8191, null);
    }
}

