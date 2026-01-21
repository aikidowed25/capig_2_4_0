/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/profileTelemetry/ProfileTelemetryPayload;", "", "session", "", "targetApp", "systemVersion", "instanceId", "profileTime", "resourceName", "profileData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInstanceId", "()Ljava/lang/String;", "getProfileData", "getProfileTime", "getResourceName", "getSession", "getSystemVersion", "getTargetApp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class ProfileTelemetryPayload {
    @NotNull
    private final String session;
    @NotNull
    private final String targetApp;
    @NotNull
    private final String systemVersion;
    @NotNull
    private final String instanceId;
    @NotNull
    private final String profileTime;
    @NotNull
    private final String resourceName;
    @NotNull
    private final String profileData;

    public ProfileTelemetryPayload(@JsonProperty(value="session") @NotNull String session, @JsonProperty(value="target_app") @NotNull String targetApp, @JsonProperty(value="system_version") @NotNull String systemVersion, @JsonProperty(value="instance_id") @NotNull String instanceId, @JsonProperty(value="profile_time") @NotNull String profileTime, @JsonProperty(value="resource_name") @NotNull String resourceName, @JsonProperty(value="profile_data") @NotNull String profileData) {
        Intrinsics.checkNotNullParameter((Object)session, (String)"session");
        Intrinsics.checkNotNullParameter((Object)targetApp, (String)"targetApp");
        Intrinsics.checkNotNullParameter((Object)systemVersion, (String)"systemVersion");
        Intrinsics.checkNotNullParameter((Object)instanceId, (String)"instanceId");
        Intrinsics.checkNotNullParameter((Object)profileTime, (String)"profileTime");
        Intrinsics.checkNotNullParameter((Object)resourceName, (String)"resourceName");
        Intrinsics.checkNotNullParameter((Object)profileData, (String)"profileData");
        this.session = session;
        this.targetApp = targetApp;
        this.systemVersion = systemVersion;
        this.instanceId = instanceId;
        this.profileTime = profileTime;
        this.resourceName = resourceName;
        this.profileData = profileData;
    }

    @NotNull
    public final String getSession() {
        return this.session;
    }

    @NotNull
    public final String getTargetApp() {
        return this.targetApp;
    }

    @NotNull
    public final String getSystemVersion() {
        return this.systemVersion;
    }

    @NotNull
    public final String getInstanceId() {
        return this.instanceId;
    }

    @NotNull
    public final String getProfileTime() {
        return this.profileTime;
    }

    @NotNull
    public final String getResourceName() {
        return this.resourceName;
    }

    @NotNull
    public final String getProfileData() {
        return this.profileData;
    }

    @NotNull
    public final String component1() {
        return this.session;
    }

    @NotNull
    public final String component2() {
        return this.targetApp;
    }

    @NotNull
    public final String component3() {
        return this.systemVersion;
    }

    @NotNull
    public final String component4() {
        return this.instanceId;
    }

    @NotNull
    public final String component5() {
        return this.profileTime;
    }

    @NotNull
    public final String component6() {
        return this.resourceName;
    }

    @NotNull
    public final String component7() {
        return this.profileData;
    }

    @NotNull
    public final ProfileTelemetryPayload copy(@JsonProperty(value="session") @NotNull String session, @JsonProperty(value="target_app") @NotNull String targetApp, @JsonProperty(value="system_version") @NotNull String systemVersion, @JsonProperty(value="instance_id") @NotNull String instanceId, @JsonProperty(value="profile_time") @NotNull String profileTime, @JsonProperty(value="resource_name") @NotNull String resourceName, @JsonProperty(value="profile_data") @NotNull String profileData) {
        Intrinsics.checkNotNullParameter((Object)session, (String)"session");
        Intrinsics.checkNotNullParameter((Object)targetApp, (String)"targetApp");
        Intrinsics.checkNotNullParameter((Object)systemVersion, (String)"systemVersion");
        Intrinsics.checkNotNullParameter((Object)instanceId, (String)"instanceId");
        Intrinsics.checkNotNullParameter((Object)profileTime, (String)"profileTime");
        Intrinsics.checkNotNullParameter((Object)resourceName, (String)"resourceName");
        Intrinsics.checkNotNullParameter((Object)profileData, (String)"profileData");
        return new ProfileTelemetryPayload(session, targetApp, systemVersion, instanceId, profileTime, resourceName, profileData);
    }

    public static /* synthetic */ ProfileTelemetryPayload copy$default(ProfileTelemetryPayload profileTelemetryPayload, String string, String string2, String string3, String string4, String string5, String string6, String string7, int n, Object object) {
        if ((n & 1) != 0) {
            string = profileTelemetryPayload.session;
        }
        if ((n & 2) != 0) {
            string2 = profileTelemetryPayload.targetApp;
        }
        if ((n & 4) != 0) {
            string3 = profileTelemetryPayload.systemVersion;
        }
        if ((n & 8) != 0) {
            string4 = profileTelemetryPayload.instanceId;
        }
        if ((n & 0x10) != 0) {
            string5 = profileTelemetryPayload.profileTime;
        }
        if ((n & 0x20) != 0) {
            string6 = profileTelemetryPayload.resourceName;
        }
        if ((n & 0x40) != 0) {
            string7 = profileTelemetryPayload.profileData;
        }
        return profileTelemetryPayload.copy(string, string2, string3, string4, string5, string6, string7);
    }

    @NotNull
    public String toString() {
        return "ProfileTelemetryPayload(session=" + this.session + ", targetApp=" + this.targetApp + ", systemVersion=" + this.systemVersion + ", instanceId=" + this.instanceId + ", profileTime=" + this.profileTime + ", resourceName=" + this.resourceName + ", profileData=" + this.profileData + ")";
    }

    public int hashCode() {
        int result = this.session.hashCode();
        result = result * 31 + this.targetApp.hashCode();
        result = result * 31 + this.systemVersion.hashCode();
        result = result * 31 + this.instanceId.hashCode();
        result = result * 31 + this.profileTime.hashCode();
        result = result * 31 + this.resourceName.hashCode();
        result = result * 31 + this.profileData.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileTelemetryPayload)) {
            return false;
        }
        ProfileTelemetryPayload profileTelemetryPayload = (ProfileTelemetryPayload)other;
        if (!Intrinsics.areEqual((Object)this.session, (Object)profileTelemetryPayload.session)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.targetApp, (Object)profileTelemetryPayload.targetApp)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.systemVersion, (Object)profileTelemetryPayload.systemVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.instanceId, (Object)profileTelemetryPayload.instanceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.profileTime, (Object)profileTelemetryPayload.profileTime)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.resourceName, (Object)profileTelemetryPayload.resourceName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.profileData, (Object)profileTelemetryPayload.profileData);
    }
}

