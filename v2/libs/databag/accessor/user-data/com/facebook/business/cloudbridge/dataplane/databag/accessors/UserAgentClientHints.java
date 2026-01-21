/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\b\u0010\u0014\u001a\u00020\u0003H\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/UserAgentClientHints;", "", "platformVersion", "", "deviceModel", "browserFullVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBrowserFullVersion", "()Ljava/lang/String;", "getDeviceModel", "getPlatformVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.accessor.user-data.jar-java17"})
public final class UserAgentClientHints {
    @Nullable
    private final String platformVersion;
    @Nullable
    private final String deviceModel;
    @Nullable
    private final String browserFullVersion;

    public UserAgentClientHints(@JsonProperty(value="platform_version") @Nullable String platformVersion, @JsonProperty(value="device_model") @Nullable String deviceModel, @JsonProperty(value="browser_full_version") @Nullable String browserFullVersion) {
        this.platformVersion = platformVersion;
        this.deviceModel = deviceModel;
        this.browserFullVersion = browserFullVersion;
    }

    public /* synthetic */ UserAgentClientHints(String string, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        this(string, string2, string3);
    }

    @Nullable
    public final String getPlatformVersion() {
        return this.platformVersion;
    }

    @Nullable
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    public final String getBrowserFullVersion() {
        return this.browserFullVersion;
    }

    @NotNull
    public String toString() {
        return "UserAgentClientHints(platformVersion=" + this.platformVersion + ", deviceModel=" + this.deviceModel + ", browserFullVersion=" + this.browserFullVersion + ")";
    }

    @Nullable
    public final String component1() {
        return this.platformVersion;
    }

    @Nullable
    public final String component2() {
        return this.deviceModel;
    }

    @Nullable
    public final String component3() {
        return this.browserFullVersion;
    }

    @NotNull
    public final UserAgentClientHints copy(@JsonProperty(value="platform_version") @Nullable String platformVersion, @JsonProperty(value="device_model") @Nullable String deviceModel, @JsonProperty(value="browser_full_version") @Nullable String browserFullVersion) {
        return new UserAgentClientHints(platformVersion, deviceModel, browserFullVersion);
    }

    public static /* synthetic */ UserAgentClientHints copy$default(UserAgentClientHints userAgentClientHints, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = userAgentClientHints.platformVersion;
        }
        if ((n & 2) != 0) {
            string2 = userAgentClientHints.deviceModel;
        }
        if ((n & 4) != 0) {
            string3 = userAgentClientHints.browserFullVersion;
        }
        return userAgentClientHints.copy(string, string2, string3);
    }

    public int hashCode() {
        int result = this.platformVersion == null ? 0 : this.platformVersion.hashCode();
        result = result * 31 + (this.deviceModel == null ? 0 : this.deviceModel.hashCode());
        result = result * 31 + (this.browserFullVersion == null ? 0 : this.browserFullVersion.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAgentClientHints)) {
            return false;
        }
        UserAgentClientHints userAgentClientHints = (UserAgentClientHints)other;
        if (!Intrinsics.areEqual((Object)this.platformVersion, (Object)userAgentClientHints.platformVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.deviceModel, (Object)userAgentClientHints.deviceModel)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.browserFullVersion, (Object)userAgentClientHints.browserFullVersion);
    }

    public UserAgentClientHints() {
        this(null, null, null, 7, null);
    }
}

