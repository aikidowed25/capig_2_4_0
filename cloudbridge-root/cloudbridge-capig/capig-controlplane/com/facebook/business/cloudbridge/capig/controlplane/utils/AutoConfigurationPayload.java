/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.jwt.JWTToken
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.utils;

import com.facebook.business.cloudbridge.service.jwt.JWTToken;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\bH\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r\u00a8\u0006#"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/AutoConfigurationPayload;", "", "pixelId", "", "accessToken", "businessId", "apiVersion", "onboardPixelNew", "", "name", "sessionUUID", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getApiVersion", "getBusinessId", "getName", "getOnboardPixelNew", "()Z", "getPixelId", "getSessionUUID", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AutoConfigurationPayload {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String pixelId;
    @NotNull
    private final String accessToken;
    @NotNull
    private final String businessId;
    @NotNull
    private final String apiVersion;
    private final boolean onboardPixelNew;
    @Nullable
    private final String name;
    @Nullable
    private final String sessionUUID;

    public AutoConfigurationPayload(@NotNull String pixelId, @NotNull String accessToken, @NotNull String businessId, @NotNull String apiVersion, boolean onboardPixelNew, @Nullable String name, @Nullable String sessionUUID) {
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        Intrinsics.checkNotNullParameter((Object)businessId, (String)"businessId");
        Intrinsics.checkNotNullParameter((Object)apiVersion, (String)"apiVersion");
        this.pixelId = pixelId;
        this.accessToken = accessToken;
        this.businessId = businessId;
        this.apiVersion = apiVersion;
        this.onboardPixelNew = onboardPixelNew;
        this.name = name;
        this.sessionUUID = sessionUUID;
    }

    @NotNull
    public final String getPixelId() {
        return this.pixelId;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final String getBusinessId() {
        return this.businessId;
    }

    @NotNull
    public final String getApiVersion() {
        return this.apiVersion;
    }

    public final boolean getOnboardPixelNew() {
        return this.onboardPixelNew;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getSessionUUID() {
        return this.sessionUUID;
    }

    @NotNull
    public final String component1() {
        return this.pixelId;
    }

    @NotNull
    public final String component2() {
        return this.accessToken;
    }

    @NotNull
    public final String component3() {
        return this.businessId;
    }

    @NotNull
    public final String component4() {
        return this.apiVersion;
    }

    public final boolean component5() {
        return this.onboardPixelNew;
    }

    @Nullable
    public final String component6() {
        return this.name;
    }

    @Nullable
    public final String component7() {
        return this.sessionUUID;
    }

    @NotNull
    public final AutoConfigurationPayload copy(@NotNull String pixelId, @NotNull String accessToken, @NotNull String businessId, @NotNull String apiVersion, boolean onboardPixelNew, @Nullable String name, @Nullable String sessionUUID) {
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        Intrinsics.checkNotNullParameter((Object)businessId, (String)"businessId");
        Intrinsics.checkNotNullParameter((Object)apiVersion, (String)"apiVersion");
        return new AutoConfigurationPayload(pixelId, accessToken, businessId, apiVersion, onboardPixelNew, name, sessionUUID);
    }

    public static /* synthetic */ AutoConfigurationPayload copy$default(AutoConfigurationPayload autoConfigurationPayload, String string, String string2, String string3, String string4, boolean bl, String string5, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = autoConfigurationPayload.pixelId;
        }
        if ((n & 2) != 0) {
            string2 = autoConfigurationPayload.accessToken;
        }
        if ((n & 4) != 0) {
            string3 = autoConfigurationPayload.businessId;
        }
        if ((n & 8) != 0) {
            string4 = autoConfigurationPayload.apiVersion;
        }
        if ((n & 0x10) != 0) {
            bl = autoConfigurationPayload.onboardPixelNew;
        }
        if ((n & 0x20) != 0) {
            string5 = autoConfigurationPayload.name;
        }
        if ((n & 0x40) != 0) {
            string6 = autoConfigurationPayload.sessionUUID;
        }
        return autoConfigurationPayload.copy(string, string2, string3, string4, bl, string5, string6);
    }

    @NotNull
    public String toString() {
        return "AutoConfigurationPayload(pixelId=" + this.pixelId + ", accessToken=" + this.accessToken + ", businessId=" + this.businessId + ", apiVersion=" + this.apiVersion + ", onboardPixelNew=" + this.onboardPixelNew + ", name=" + this.name + ", sessionUUID=" + this.sessionUUID + ")";
    }

    public int hashCode() {
        int result = this.pixelId.hashCode();
        result = result * 31 + this.accessToken.hashCode();
        result = result * 31 + this.businessId.hashCode();
        result = result * 31 + this.apiVersion.hashCode();
        result = result * 31 + Boolean.hashCode(this.onboardPixelNew);
        result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
        result = result * 31 + (this.sessionUUID == null ? 0 : this.sessionUUID.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoConfigurationPayload)) {
            return false;
        }
        AutoConfigurationPayload autoConfigurationPayload = (AutoConfigurationPayload)other;
        if (!Intrinsics.areEqual((Object)this.pixelId, (Object)autoConfigurationPayload.pixelId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.accessToken, (Object)autoConfigurationPayload.accessToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.businessId, (Object)autoConfigurationPayload.businessId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.apiVersion, (Object)autoConfigurationPayload.apiVersion)) {
            return false;
        }
        if (this.onboardPixelNew != autoConfigurationPayload.onboardPixelNew) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)autoConfigurationPayload.name)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.sessionUUID, (Object)autoConfigurationPayload.sessionUUID);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/AutoConfigurationPayload$Companion;", "", "()V", "fromJWTToken", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/AutoConfigurationPayload;", "jwtToken", "Lcom/facebook/business/cloudbridge/service/jwt/JWTToken;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AutoConfigurationPayload fromJWTToken(@NotNull JWTToken jwtToken) {
            Intrinsics.checkNotNullParameter((Object)jwtToken, (String)"jwtToken");
            String string = jwtToken.getPixelId();
            Intrinsics.checkNotNull((Object)string);
            String string2 = jwtToken.getAccessToken();
            Intrinsics.checkNotNull((Object)string2);
            String string3 = jwtToken.getBusinessId();
            Intrinsics.checkNotNull((Object)string3);
            String string4 = jwtToken.getApiVersion();
            Intrinsics.checkNotNull((Object)string4);
            Boolean bl = jwtToken.getOnboardPixelNew();
            return new AutoConfigurationPayload(string, string2, string3, string4, bl != null ? bl : false, null, jwtToken.getSessionUUID());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

