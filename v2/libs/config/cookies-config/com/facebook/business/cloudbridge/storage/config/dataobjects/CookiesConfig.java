/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CookieSettings
 *  com.fasterxml.jackson.annotation.JsonGetter
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  com.fasterxml.jackson.annotation.JsonSetter
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.apache.commons.lang3.RandomStringUtils
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CookieSettings;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import java.time.Duration;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.RandomStringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B'\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0003\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005J\b\u0010\r\u001a\u00020\u0003H\u0017J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0007R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u00020\u00038G\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CookiesConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "signingSecret", "", "cookieSettings", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CookieSettings;", "(Ljava/lang/String;Ljava/util/Map;)V", "getCookieSettings", "()Ljava/util/Map;", "getSigningSecret", "()Ljava/lang/String;", "copy", "getKey", "nameFor", "cookieID", "Companion", "signals.cloudbridge.v2.libs.config.cookies-config.jar-java17"})
public final class CookiesConfig
extends ConfigObject {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Map<String, CookieSettings> cookieSettings;
    @NotNull
    private final String signingSecret;
    @NotNull
    public static final String BROWSER_TAGS_COOKIE_ID = "BROWSER_TAGS";
    @NotNull
    public static final String EVENT_ENRICHMENT_COOKIE_ID = "EVENT_ENRICHMENT";
    @NotNull
    public static final String EVENT_ENRICHMENT_COOKIE_NAME = "cee";

    public CookiesConfig(@JsonSetter(value="SIGNING_SECRET") @Nullable String signingSecret, @JsonProperty(value="COOKIE_SETTINGS") @NotNull Map<String, CookieSettings> cookieSettings) {
        Intrinsics.checkNotNullParameter(cookieSettings, (String)"cookieSettings");
        this.cookieSettings = cookieSettings;
        String string = signingSecret;
        if (string == null) {
            string = Companion.generateSigningSecret();
        }
        this.signingSecret = string;
    }

    public /* synthetic */ CookiesConfig(String string, Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)BROWSER_TAGS_COOKIE_ID, (Object)new CookieSettings("browser_tags", false, null, Long.valueOf(Duration.ofDays(90L).getSeconds()), null, false, null, null, 246, null)), TuplesKt.to((Object)EVENT_ENRICHMENT_COOKIE_ID, (Object)new CookieSettings(EVENT_ENRICHMENT_COOKIE_NAME, false, null, Long.valueOf(Duration.ofDays(90L).getSeconds()), null, false, null, null, 246, null))};
            map = MapsKt.mapOf((Pair[])pairArray);
        }
        this(string, map);
    }

    @NotNull
    public final Map<String, CookieSettings> getCookieSettings() {
        return this.cookieSettings;
    }

    @JsonGetter(value="SIGNING_SECRET")
    @NotNull
    public final String getSigningSecret() {
        return this.signingSecret;
    }

    @JsonIgnore
    @NotNull
    public final String nameFor(@NotNull String cookieID) {
        Intrinsics.checkNotNullParameter((Object)cookieID, (String)"cookieID");
        CookieSettings cookieSettings = this.cookieSettings.get(cookieID);
        Intrinsics.checkNotNull((Object)cookieSettings);
        return cookieSettings.getName();
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "COOKIE_CONFIG";
    }

    @NotNull
    public final CookiesConfig copy(@Nullable String signingSecret, @NotNull Map<String, CookieSettings> cookieSettings) {
        Intrinsics.checkNotNullParameter(cookieSettings, (String)"cookieSettings");
        return new CookiesConfig(signingSecret, cookieSettings);
    }

    public static /* synthetic */ CookiesConfig copy$default(CookiesConfig cookiesConfig, String string, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            string = cookiesConfig.signingSecret;
        }
        if ((n & 2) != 0) {
            map = cookiesConfig.cookieSettings;
        }
        return cookiesConfig.copy(string, map);
    }

    public CookiesConfig() {
        this(null, null, 3, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CookiesConfig$Companion;", "", "()V", "BROWSER_TAGS_COOKIE_ID", "", "EVENT_ENRICHMENT_COOKIE_ID", "EVENT_ENRICHMENT_COOKIE_NAME", "generateSigningSecret", "signals.cloudbridge.v2.libs.config.cookies-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String generateSigningSecret() {
            String string = RandomStringUtils.secureStrong().nextAlphanumeric(64);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"nextAlphanumeric(...)");
            return string;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

