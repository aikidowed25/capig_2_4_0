/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.gatewaypixel;

import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001-Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\fH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\bH\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\fH\u00c6\u0003J\t\u0010&\u001a\u00020\fH\u00c6\u0003Jm\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u00c6\u0001J\u0013\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020+H\u00d6\u0001J\t\u0010,\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006."}, d2={"Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/BrowserSdkConfig;", "", "sdkName", "", "remoteURL", "iwlName", "sdkRoot", "useExternalOverride", "", "externalS3Url", "externalS3UrlForIWL", "overrideLegacyCacheExpiryInSec", "", "overrideCacheExpiryInSec", "overrideCacheRequestFrequencyInMiliSec", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;JJJ)V", "getExternalS3Url", "()Ljava/lang/String;", "getExternalS3UrlForIWL", "getIwlName", "getOverrideCacheExpiryInSec", "()J", "getOverrideCacheRequestFrequencyInMiliSec", "getOverrideLegacyCacheExpiryInSec", "getRemoteURL", "getSdkName", "getSdkRoot", "getUseExternalOverride", "()Z", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class BrowserSdkConfig {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String sdkName;
    @NotNull
    private final String remoteURL;
    @NotNull
    private final String iwlName;
    @NotNull
    private final String sdkRoot;
    private final boolean useExternalOverride;
    @NotNull
    private final String externalS3Url;
    @NotNull
    private final String externalS3UrlForIWL;
    private final long overrideLegacyCacheExpiryInSec;
    private final long overrideCacheExpiryInSec;
    private final long overrideCacheRequestFrequencyInMiliSec;
    @NotNull
    public static final String BROWSER_SDK_ROUTE = "/sdk/capig-events.js";
    @NotNull
    public static final String BROWSER_SDK_SGW_ROUTE = "/sdk/events.js";
    @NotNull
    public static final String BROWSER_SDK_ROUTE_WITH_CONFIG = "/sdk/:pixel_id/capig-events.js";
    @NotNull
    public static final String BROWSER_SDK_SGW_ROUTE_WITH_CONFIG = "/sdk/:pixel_id/events.js";
    @NotNull
    public static final String BROWSER_SDK_CONFIG_ROUTE = "/sdk/:pixel_id/capig-events-config.js";
    @NotNull
    public static final String BROWSER_SDK_SGW_CONFIG_ROUTE = "/sdk/:pixel_id/events-config.js";
    @NotNull
    public static final String BROWSER_SDK_IWL_ROUTE = "/sdk/:pixel_id/iwl.js";
    @NotNull
    public static final String BROWSER_SDK_ERROR = "/sdk/error";
    @NotNull
    public static final String BROWSER_EVENT_RULES_ROUTE = "/sdk/:pixel_id/event_rules";
    @NotNull
    public static final String BROWSER_EVENT_RULE_ID_ROUTE = "/sdk/:pixel_id/:rule_id/event_rules";
    @NotNull
    public static final String BROWSER_IWL_PARAMS_ROUTE = "/sdk/:pixel_id/iwl_params";
    @NotNull
    public static final String BROWSER_IWL_PARAM_ID_ROUTE = "/sdk/:pixel_id/:parameter_id/iwl_params";
    @NotNull
    private static final String IWL_REQUEST_PREFIX = "https://connect.facebook.net/signals/signals_gateway/iwl.js?pixel_id=";

    public BrowserSdkConfig(@NotNull String sdkName, @NotNull String remoteURL, @NotNull String iwlName, @NotNull String sdkRoot, boolean useExternalOverride, @NotNull String externalS3Url, @NotNull String externalS3UrlForIWL, long overrideLegacyCacheExpiryInSec, long overrideCacheExpiryInSec, long overrideCacheRequestFrequencyInMiliSec) {
        Intrinsics.checkNotNullParameter((Object)sdkName, (String)"sdkName");
        Intrinsics.checkNotNullParameter((Object)remoteURL, (String)"remoteURL");
        Intrinsics.checkNotNullParameter((Object)iwlName, (String)"iwlName");
        Intrinsics.checkNotNullParameter((Object)sdkRoot, (String)"sdkRoot");
        Intrinsics.checkNotNullParameter((Object)externalS3Url, (String)"externalS3Url");
        Intrinsics.checkNotNullParameter((Object)externalS3UrlForIWL, (String)"externalS3UrlForIWL");
        this.sdkName = sdkName;
        this.remoteURL = remoteURL;
        this.iwlName = iwlName;
        this.sdkRoot = sdkRoot;
        this.useExternalOverride = useExternalOverride;
        this.externalS3Url = externalS3Url;
        this.externalS3UrlForIWL = externalS3UrlForIWL;
        this.overrideLegacyCacheExpiryInSec = overrideLegacyCacheExpiryInSec;
        this.overrideCacheExpiryInSec = overrideCacheExpiryInSec;
        this.overrideCacheRequestFrequencyInMiliSec = overrideCacheRequestFrequencyInMiliSec;
    }

    public /* synthetic */ BrowserSdkConfig(String string, String string2, String string3, String string4, boolean bl, String string5, String string6, long l, long l2, long l3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "events.js";
        }
        if ((n & 2) != 0) {
            string2 = "https://connect.facebook.net/en_US/signals/sgwevents.js";
        }
        if ((n & 4) != 0) {
            string3 = "iwl.js";
        }
        if ((n & 8) != 0) {
            string4 = "webroot";
        }
        if ((n & 0x10) != 0) {
            bl = true;
        }
        if ((n & 0x20) != 0) {
            string5 = "https://independent-pixel-sdk.s3.us-west-2.amazonaws.com/capig-events.js";
        }
        if ((n & 0x40) != 0) {
            string6 = "https://independent-pixel-sdk.s3.us-west-2.amazonaws.com/iwl.js";
        }
        if ((n & 0x80) != 0) {
            l = Duration.ofMinutes(60L).toSeconds();
        }
        if ((n & 0x100) != 0) {
            l2 = Duration.ofSeconds(10L).toSeconds();
        }
        if ((n & 0x200) != 0) {
            l3 = Duration.ofSeconds(5L).toMillis();
        }
        this(string, string2, string3, string4, bl, string5, string6, l, l2, l3);
    }

    @NotNull
    public final String getSdkName() {
        return this.sdkName;
    }

    @NotNull
    public final String getRemoteURL() {
        return this.remoteURL;
    }

    @NotNull
    public final String getIwlName() {
        return this.iwlName;
    }

    @NotNull
    public final String getSdkRoot() {
        return this.sdkRoot;
    }

    public final boolean getUseExternalOverride() {
        return this.useExternalOverride;
    }

    @NotNull
    public final String getExternalS3Url() {
        return this.externalS3Url;
    }

    @NotNull
    public final String getExternalS3UrlForIWL() {
        return this.externalS3UrlForIWL;
    }

    public final long getOverrideLegacyCacheExpiryInSec() {
        return this.overrideLegacyCacheExpiryInSec;
    }

    public final long getOverrideCacheExpiryInSec() {
        return this.overrideCacheExpiryInSec;
    }

    public final long getOverrideCacheRequestFrequencyInMiliSec() {
        return this.overrideCacheRequestFrequencyInMiliSec;
    }

    @NotNull
    public final String component1() {
        return this.sdkName;
    }

    @NotNull
    public final String component2() {
        return this.remoteURL;
    }

    @NotNull
    public final String component3() {
        return this.iwlName;
    }

    @NotNull
    public final String component4() {
        return this.sdkRoot;
    }

    public final boolean component5() {
        return this.useExternalOverride;
    }

    @NotNull
    public final String component6() {
        return this.externalS3Url;
    }

    @NotNull
    public final String component7() {
        return this.externalS3UrlForIWL;
    }

    public final long component8() {
        return this.overrideLegacyCacheExpiryInSec;
    }

    public final long component9() {
        return this.overrideCacheExpiryInSec;
    }

    public final long component10() {
        return this.overrideCacheRequestFrequencyInMiliSec;
    }

    @NotNull
    public final BrowserSdkConfig copy(@NotNull String sdkName, @NotNull String remoteURL, @NotNull String iwlName, @NotNull String sdkRoot, boolean useExternalOverride, @NotNull String externalS3Url, @NotNull String externalS3UrlForIWL, long overrideLegacyCacheExpiryInSec, long overrideCacheExpiryInSec, long overrideCacheRequestFrequencyInMiliSec) {
        Intrinsics.checkNotNullParameter((Object)sdkName, (String)"sdkName");
        Intrinsics.checkNotNullParameter((Object)remoteURL, (String)"remoteURL");
        Intrinsics.checkNotNullParameter((Object)iwlName, (String)"iwlName");
        Intrinsics.checkNotNullParameter((Object)sdkRoot, (String)"sdkRoot");
        Intrinsics.checkNotNullParameter((Object)externalS3Url, (String)"externalS3Url");
        Intrinsics.checkNotNullParameter((Object)externalS3UrlForIWL, (String)"externalS3UrlForIWL");
        return new BrowserSdkConfig(sdkName, remoteURL, iwlName, sdkRoot, useExternalOverride, externalS3Url, externalS3UrlForIWL, overrideLegacyCacheExpiryInSec, overrideCacheExpiryInSec, overrideCacheRequestFrequencyInMiliSec);
    }

    public static /* synthetic */ BrowserSdkConfig copy$default(BrowserSdkConfig browserSdkConfig, String string, String string2, String string3, String string4, boolean bl, String string5, String string6, long l, long l2, long l3, int n, Object object) {
        if ((n & 1) != 0) {
            string = browserSdkConfig.sdkName;
        }
        if ((n & 2) != 0) {
            string2 = browserSdkConfig.remoteURL;
        }
        if ((n & 4) != 0) {
            string3 = browserSdkConfig.iwlName;
        }
        if ((n & 8) != 0) {
            string4 = browserSdkConfig.sdkRoot;
        }
        if ((n & 0x10) != 0) {
            bl = browserSdkConfig.useExternalOverride;
        }
        if ((n & 0x20) != 0) {
            string5 = browserSdkConfig.externalS3Url;
        }
        if ((n & 0x40) != 0) {
            string6 = browserSdkConfig.externalS3UrlForIWL;
        }
        if ((n & 0x80) != 0) {
            l = browserSdkConfig.overrideLegacyCacheExpiryInSec;
        }
        if ((n & 0x100) != 0) {
            l2 = browserSdkConfig.overrideCacheExpiryInSec;
        }
        if ((n & 0x200) != 0) {
            l3 = browserSdkConfig.overrideCacheRequestFrequencyInMiliSec;
        }
        return browserSdkConfig.copy(string, string2, string3, string4, bl, string5, string6, l, l2, l3);
    }

    @NotNull
    public String toString() {
        return "BrowserSdkConfig(sdkName=" + this.sdkName + ", remoteURL=" + this.remoteURL + ", iwlName=" + this.iwlName + ", sdkRoot=" + this.sdkRoot + ", useExternalOverride=" + this.useExternalOverride + ", externalS3Url=" + this.externalS3Url + ", externalS3UrlForIWL=" + this.externalS3UrlForIWL + ", overrideLegacyCacheExpiryInSec=" + this.overrideLegacyCacheExpiryInSec + ", overrideCacheExpiryInSec=" + this.overrideCacheExpiryInSec + ", overrideCacheRequestFrequencyInMiliSec=" + this.overrideCacheRequestFrequencyInMiliSec + ")";
    }

    public int hashCode() {
        int result = this.sdkName.hashCode();
        result = result * 31 + this.remoteURL.hashCode();
        result = result * 31 + this.iwlName.hashCode();
        result = result * 31 + this.sdkRoot.hashCode();
        result = result * 31 + Boolean.hashCode(this.useExternalOverride);
        result = result * 31 + this.externalS3Url.hashCode();
        result = result * 31 + this.externalS3UrlForIWL.hashCode();
        result = result * 31 + Long.hashCode(this.overrideLegacyCacheExpiryInSec);
        result = result * 31 + Long.hashCode(this.overrideCacheExpiryInSec);
        result = result * 31 + Long.hashCode(this.overrideCacheRequestFrequencyInMiliSec);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowserSdkConfig)) {
            return false;
        }
        BrowserSdkConfig browserSdkConfig = (BrowserSdkConfig)other;
        if (!Intrinsics.areEqual((Object)this.sdkName, (Object)browserSdkConfig.sdkName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.remoteURL, (Object)browserSdkConfig.remoteURL)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.iwlName, (Object)browserSdkConfig.iwlName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sdkRoot, (Object)browserSdkConfig.sdkRoot)) {
            return false;
        }
        if (this.useExternalOverride != browserSdkConfig.useExternalOverride) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.externalS3Url, (Object)browserSdkConfig.externalS3Url)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.externalS3UrlForIWL, (Object)browserSdkConfig.externalS3UrlForIWL)) {
            return false;
        }
        if (this.overrideLegacyCacheExpiryInSec != browserSdkConfig.overrideLegacyCacheExpiryInSec) {
            return false;
        }
        if (this.overrideCacheExpiryInSec != browserSdkConfig.overrideCacheExpiryInSec) {
            return false;
        }
        return this.overrideCacheRequestFrequencyInMiliSec == browserSdkConfig.overrideCacheRequestFrequencyInMiliSec;
    }

    public BrowserSdkConfig() {
        this(null, null, null, null, false, null, null, 0L, 0L, 0L, 1023, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/BrowserSdkConfig$Companion;", "", "()V", "BROWSER_EVENT_RULES_ROUTE", "", "BROWSER_EVENT_RULE_ID_ROUTE", "BROWSER_IWL_PARAMS_ROUTE", "BROWSER_IWL_PARAM_ID_ROUTE", "BROWSER_SDK_CONFIG_ROUTE", "BROWSER_SDK_ERROR", "BROWSER_SDK_IWL_ROUTE", "BROWSER_SDK_ROUTE", "BROWSER_SDK_ROUTE_WITH_CONFIG", "BROWSER_SDK_SGW_CONFIG_ROUTE", "BROWSER_SDK_SGW_ROUTE", "BROWSER_SDK_SGW_ROUTE_WITH_CONFIG", "IWL_REQUEST_PREFIX", "getIWLTargetUrl", "pixelId", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getIWLTargetUrl(@NotNull String pixelId) {
            Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
            return BrowserSdkConfig.IWL_REQUEST_PREFIX + pixelId;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

