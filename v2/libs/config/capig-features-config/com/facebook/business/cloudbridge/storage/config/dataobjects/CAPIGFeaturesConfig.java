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
package com.facebook.business.cloudbridge.storage.config.dataobjects;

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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\tH\u00c6\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u00d6\u0003J\b\u0010\u001d\u001a\u00020\tH\u0017J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\tH\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CAPIGFeaturesConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "displayPublishingErrors", "", "displayDomainsList", "displayDownloadLogs", "fbeOnboardingEnabled", "dataRoutingEnabled", "eventNameValidationRegex", "", "(ZZZZZLjava/lang/String;)V", "getDataRoutingEnabled", "()Z", "getDisplayDomainsList", "getDisplayDownloadLogs", "getDisplayPublishingErrors", "getEventNameValidationRegex", "()Ljava/lang/String;", "getFbeOnboardingEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.capig-features-config.jar-java17"})
public final class CAPIGFeaturesConfig
extends ConfigObject {
    private final boolean displayPublishingErrors;
    private final boolean displayDomainsList;
    private final boolean displayDownloadLogs;
    private final boolean fbeOnboardingEnabled;
    private final boolean dataRoutingEnabled;
    @NotNull
    private final String eventNameValidationRegex;

    public CAPIGFeaturesConfig(@JsonProperty(value="DISPLAY_PUBLISHING_ERRORS") boolean displayPublishingErrors, @JsonProperty(value="DISPLAY_DOMAINS_LIST") boolean displayDomainsList, @JsonProperty(value="DISPLAY_DOWNLOAD_LOGS") boolean displayDownloadLogs, @JsonProperty(value="FBE_ENABLED") boolean fbeOnboardingEnabled, @JsonProperty(value="DATA_ROUTING_ENABLED") boolean dataRoutingEnabled, @JsonProperty(value="EVENT_NAME_VALIDATION_REGEX") @NotNull String eventNameValidationRegex) {
        Intrinsics.checkNotNullParameter((Object)eventNameValidationRegex, (String)"eventNameValidationRegex");
        this.displayPublishingErrors = displayPublishingErrors;
        this.displayDomainsList = displayDomainsList;
        this.displayDownloadLogs = displayDownloadLogs;
        this.fbeOnboardingEnabled = fbeOnboardingEnabled;
        this.dataRoutingEnabled = dataRoutingEnabled;
        this.eventNameValidationRegex = eventNameValidationRegex;
    }

    public /* synthetic */ CAPIGFeaturesConfig(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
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
            bl4 = false;
        }
        if ((n & 0x10) != 0) {
            bl5 = false;
        }
        if ((n & 0x20) != 0) {
            string = "";
        }
        this(bl, bl2, bl3, bl4, bl5, string);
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

    @NotNull
    public final String getEventNameValidationRegex() {
        return this.eventNameValidationRegex;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "CAPI_G_FEATURES_CONFIG";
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
    public final String component6() {
        return this.eventNameValidationRegex;
    }

    @NotNull
    public final CAPIGFeaturesConfig copy(@JsonProperty(value="DISPLAY_PUBLISHING_ERRORS") boolean displayPublishingErrors, @JsonProperty(value="DISPLAY_DOMAINS_LIST") boolean displayDomainsList, @JsonProperty(value="DISPLAY_DOWNLOAD_LOGS") boolean displayDownloadLogs, @JsonProperty(value="FBE_ENABLED") boolean fbeOnboardingEnabled, @JsonProperty(value="DATA_ROUTING_ENABLED") boolean dataRoutingEnabled, @JsonProperty(value="EVENT_NAME_VALIDATION_REGEX") @NotNull String eventNameValidationRegex) {
        Intrinsics.checkNotNullParameter((Object)eventNameValidationRegex, (String)"eventNameValidationRegex");
        return new CAPIGFeaturesConfig(displayPublishingErrors, displayDomainsList, displayDownloadLogs, fbeOnboardingEnabled, dataRoutingEnabled, eventNameValidationRegex);
    }

    public static /* synthetic */ CAPIGFeaturesConfig copy$default(CAPIGFeaturesConfig cAPIGFeaturesConfig, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, String string, int n, Object object) {
        if ((n & 1) != 0) {
            bl = cAPIGFeaturesConfig.displayPublishingErrors;
        }
        if ((n & 2) != 0) {
            bl2 = cAPIGFeaturesConfig.displayDomainsList;
        }
        if ((n & 4) != 0) {
            bl3 = cAPIGFeaturesConfig.displayDownloadLogs;
        }
        if ((n & 8) != 0) {
            bl4 = cAPIGFeaturesConfig.fbeOnboardingEnabled;
        }
        if ((n & 0x10) != 0) {
            bl5 = cAPIGFeaturesConfig.dataRoutingEnabled;
        }
        if ((n & 0x20) != 0) {
            string = cAPIGFeaturesConfig.eventNameValidationRegex;
        }
        return cAPIGFeaturesConfig.copy(bl, bl2, bl3, bl4, bl5, string);
    }

    @NotNull
    public String toString() {
        return "CAPIGFeaturesConfig(displayPublishingErrors=" + this.displayPublishingErrors + ", displayDomainsList=" + this.displayDomainsList + ", displayDownloadLogs=" + this.displayDownloadLogs + ", fbeOnboardingEnabled=" + this.fbeOnboardingEnabled + ", dataRoutingEnabled=" + this.dataRoutingEnabled + ", eventNameValidationRegex=" + this.eventNameValidationRegex + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.displayPublishingErrors);
        result = result * 31 + Boolean.hashCode(this.displayDomainsList);
        result = result * 31 + Boolean.hashCode(this.displayDownloadLogs);
        result = result * 31 + Boolean.hashCode(this.fbeOnboardingEnabled);
        result = result * 31 + Boolean.hashCode(this.dataRoutingEnabled);
        result = result * 31 + this.eventNameValidationRegex.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CAPIGFeaturesConfig)) {
            return false;
        }
        CAPIGFeaturesConfig cAPIGFeaturesConfig = (CAPIGFeaturesConfig)((Object)other);
        if (this.displayPublishingErrors != cAPIGFeaturesConfig.displayPublishingErrors) {
            return false;
        }
        if (this.displayDomainsList != cAPIGFeaturesConfig.displayDomainsList) {
            return false;
        }
        if (this.displayDownloadLogs != cAPIGFeaturesConfig.displayDownloadLogs) {
            return false;
        }
        if (this.fbeOnboardingEnabled != cAPIGFeaturesConfig.fbeOnboardingEnabled) {
            return false;
        }
        if (this.dataRoutingEnabled != cAPIGFeaturesConfig.dataRoutingEnabled) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.eventNameValidationRegex, (Object)cAPIGFeaturesConfig.eventNameValidationRegex);
    }

    public CAPIGFeaturesConfig() {
        this(false, false, false, false, false, null, 63, null);
    }
}

