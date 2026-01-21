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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u0012\b\b\u0003\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u00d6\u0003J\b\u0010\u001d\u001a\u00020\u0007H\u0017J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AutomaticUpdatesConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "hubEnabled", "", "capigEnabled", "plEnabled", "baseConfigUrl", "", "baseUpdateUrl", "configEndpoint", "(ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBaseConfigUrl", "()Ljava/lang/String;", "getBaseUpdateUrl", "getCapigEnabled", "()Z", "getConfigEndpoint", "getHubEnabled", "getPlEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.automatic-updates-config.jar-java17"})
public final class AutomaticUpdatesConfig
extends ConfigObject {
    private final boolean hubEnabled;
    private final boolean capigEnabled;
    private final boolean plEnabled;
    @NotNull
    private final String baseConfigUrl;
    @NotNull
    private final String baseUpdateUrl;
    @NotNull
    private final String configEndpoint;

    public AutomaticUpdatesConfig(@JsonProperty(value="HUB_ENABLED") boolean hubEnabled, @JsonProperty(value="CAPIG_ENABLED") boolean capigEnabled, @JsonProperty(value="PL_ENABLED") boolean plEnabled, @JsonProperty(value="BASE_CONFIG_URL") @NotNull String baseConfigUrl, @JsonProperty(value="BASE_UPDATE_URL") @NotNull String baseUpdateUrl, @JsonProperty(value="BUILD_TOPIC_CONFIG_ENDPOINT") @NotNull String configEndpoint) {
        Intrinsics.checkNotNullParameter((Object)baseConfigUrl, (String)"baseConfigUrl");
        Intrinsics.checkNotNullParameter((Object)baseUpdateUrl, (String)"baseUpdateUrl");
        Intrinsics.checkNotNullParameter((Object)configEndpoint, (String)"configEndpoint");
        this.hubEnabled = hubEnabled;
        this.capigEnabled = capigEnabled;
        this.plEnabled = plEnabled;
        this.baseConfigUrl = baseConfigUrl;
        this.baseUpdateUrl = baseUpdateUrl;
        this.configEndpoint = configEndpoint;
    }

    public /* synthetic */ AutomaticUpdatesConfig(boolean bl, boolean bl2, boolean bl3, String string, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = true;
        }
        if ((n & 2) != 0) {
            bl2 = true;
        }
        if ((n & 4) != 0) {
            bl3 = true;
        }
        if ((n & 8) != 0) {
            string = "https://conversions-api-gateway-release-production.s3.us-west-2.amazonaws.com/";
        }
        if ((n & 0x10) != 0) {
            string2 = "";
        }
        if ((n & 0x20) != 0) {
            string3 = "";
        }
        this(bl, bl2, bl3, string, string2, string3);
    }

    public final boolean getHubEnabled() {
        return this.hubEnabled;
    }

    public final boolean getCapigEnabled() {
        return this.capigEnabled;
    }

    public final boolean getPlEnabled() {
        return this.plEnabled;
    }

    @NotNull
    public final String getBaseConfigUrl() {
        return this.baseConfigUrl;
    }

    @NotNull
    public final String getBaseUpdateUrl() {
        return this.baseUpdateUrl;
    }

    @NotNull
    public final String getConfigEndpoint() {
        return this.configEndpoint;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "AUTOMATIC_UPDATES_CONFIG";
    }

    public final boolean component1() {
        return this.hubEnabled;
    }

    public final boolean component2() {
        return this.capigEnabled;
    }

    public final boolean component3() {
        return this.plEnabled;
    }

    @NotNull
    public final String component4() {
        return this.baseConfigUrl;
    }

    @NotNull
    public final String component5() {
        return this.baseUpdateUrl;
    }

    @NotNull
    public final String component6() {
        return this.configEndpoint;
    }

    @NotNull
    public final AutomaticUpdatesConfig copy(@JsonProperty(value="HUB_ENABLED") boolean hubEnabled, @JsonProperty(value="CAPIG_ENABLED") boolean capigEnabled, @JsonProperty(value="PL_ENABLED") boolean plEnabled, @JsonProperty(value="BASE_CONFIG_URL") @NotNull String baseConfigUrl, @JsonProperty(value="BASE_UPDATE_URL") @NotNull String baseUpdateUrl, @JsonProperty(value="BUILD_TOPIC_CONFIG_ENDPOINT") @NotNull String configEndpoint) {
        Intrinsics.checkNotNullParameter((Object)baseConfigUrl, (String)"baseConfigUrl");
        Intrinsics.checkNotNullParameter((Object)baseUpdateUrl, (String)"baseUpdateUrl");
        Intrinsics.checkNotNullParameter((Object)configEndpoint, (String)"configEndpoint");
        return new AutomaticUpdatesConfig(hubEnabled, capigEnabled, plEnabled, baseConfigUrl, baseUpdateUrl, configEndpoint);
    }

    public static /* synthetic */ AutomaticUpdatesConfig copy$default(AutomaticUpdatesConfig automaticUpdatesConfig, boolean bl, boolean bl2, boolean bl3, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            bl = automaticUpdatesConfig.hubEnabled;
        }
        if ((n & 2) != 0) {
            bl2 = automaticUpdatesConfig.capigEnabled;
        }
        if ((n & 4) != 0) {
            bl3 = automaticUpdatesConfig.plEnabled;
        }
        if ((n & 8) != 0) {
            string = automaticUpdatesConfig.baseConfigUrl;
        }
        if ((n & 0x10) != 0) {
            string2 = automaticUpdatesConfig.baseUpdateUrl;
        }
        if ((n & 0x20) != 0) {
            string3 = automaticUpdatesConfig.configEndpoint;
        }
        return automaticUpdatesConfig.copy(bl, bl2, bl3, string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "AutomaticUpdatesConfig(hubEnabled=" + this.hubEnabled + ", capigEnabled=" + this.capigEnabled + ", plEnabled=" + this.plEnabled + ", baseConfigUrl=" + this.baseConfigUrl + ", baseUpdateUrl=" + this.baseUpdateUrl + ", configEndpoint=" + this.configEndpoint + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.hubEnabled);
        result = result * 31 + Boolean.hashCode(this.capigEnabled);
        result = result * 31 + Boolean.hashCode(this.plEnabled);
        result = result * 31 + this.baseConfigUrl.hashCode();
        result = result * 31 + this.baseUpdateUrl.hashCode();
        result = result * 31 + this.configEndpoint.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutomaticUpdatesConfig)) {
            return false;
        }
        AutomaticUpdatesConfig automaticUpdatesConfig = (AutomaticUpdatesConfig)((Object)other);
        if (this.hubEnabled != automaticUpdatesConfig.hubEnabled) {
            return false;
        }
        if (this.capigEnabled != automaticUpdatesConfig.capigEnabled) {
            return false;
        }
        if (this.plEnabled != automaticUpdatesConfig.plEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.baseConfigUrl, (Object)automaticUpdatesConfig.baseConfigUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.baseUpdateUrl, (Object)automaticUpdatesConfig.baseUpdateUrl)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.configEndpoint, (Object)automaticUpdatesConfig.configEndpoint);
    }

    public AutomaticUpdatesConfig() {
        this(false, false, false, null, null, null, 63, null);
    }
}

