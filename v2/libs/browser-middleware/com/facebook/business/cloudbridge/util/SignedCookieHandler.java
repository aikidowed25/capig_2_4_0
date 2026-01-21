/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CookieSettings
 *  io.vertx.core.http.Cookie
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.util;

import com.facebook.business.cloudbridge.storage.config.dataobjects.CookieSettings;
import com.facebook.business.cloudbridge.util.CreateCookieKt;
import io.vertx.core.http.Cookie;
import io.vertx.ext.web.RoutingContext;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u001a\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/util/SignedCookieHandler;", "", "settings", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CookieSettings;", "signingSecret", "", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CookieSettings;Ljava/lang/String;)V", "handle", "", "event", "Lio/vertx/ext/web/RoutingContext;", "handleHeadersEnd", "readCookie", "cookieValue", "removeCookie", "setCookie", "value", "writeCookie", "Companion", "signals.cloudbridge.v2.libs.browser-middleware.jar-java17"})
public abstract class SignedCookieHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CookieSettings settings;
    @Nullable
    private final String signingSecret;
    @NotNull
    private static final String SIGNING_ALGORITHM = "HmacSHA256";
    @NotNull
    public static final String EVENTS_PATH = "/events";

    public SignedCookieHandler(@NotNull CookieSettings settings, @Nullable String signingSecret) {
        Intrinsics.checkNotNullParameter((Object)settings, (String)"settings");
        this.settings = settings;
        this.signingSecret = signingSecret;
    }

    public final void handle(@NotNull RoutingContext event) {
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        if (!this.settings.getEnabled() || this.signingSecret == null) {
            return;
        }
        Cookie cookie = CreateCookieKt.getCookieBySettings(event, this.settings);
        String string = cookie != null ? cookie.getValue() : null;
        if (string == null) {
            string = "";
        }
        String rawValue = string;
        String cookieValue = Companion.tryValidateAndGetCookieValue(rawValue, this.signingSecret);
        this.readCookie(cookieValue, event);
        CreateCookieKt.clearOldCookiesFor(event, this.settings);
    }

    public final void handleHeadersEnd(@NotNull RoutingContext event) {
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        if (!this.settings.getEnabled() || this.signingSecret == null) {
            return;
        }
        Cookie cookie = CreateCookieKt.getCookieBySettings(event, this.settings);
        String oldCookie = cookie != null ? cookie.getValue() : null;
        CharSequence charSequence = oldCookie;
        boolean didExist = !(charSequence == null || StringsKt.isBlank((CharSequence)charSequence));
        String newValue = this.writeCookie(event);
        if (newValue != null) {
            this.setCookie(event, newValue);
        } else if (didExist) {
            this.removeCookie(event);
        }
    }

    private final void setCookie(RoutingContext event, String value) {
        if (this.signingSecret == null) {
            return;
        }
        String encodedValue = Companion.signCookie(value, this.signingSecret);
        String path = null;
        String domain = event.pathParam("domain");
        if (domain != null) {
            path = "/events/" + domain;
        }
        event.response().addCookie(CreateCookieKt.createCookie(this.settings, encodedValue, event.request().authority().host(), path));
    }

    private final void removeCookie(RoutingContext event) {
        event.response().removeCookie(this.settings.getName());
    }

    public abstract void readCookie(@Nullable String var1, @NotNull RoutingContext var2);

    @Nullable
    public abstract String writeCookie(@NotNull RoutingContext var1);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/util/SignedCookieHandler$Companion;", "", "()V", "EVENTS_PATH", "", "SIGNING_ALGORITHM", "signCookie", "value", "secret", "tryValidateAndGetCookieValue", "signedValue", "signals.cloudbridge.v2.libs.browser-middleware.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final String tryValidateAndGetCookieValue(@Nullable String signedValue, @NotNull String secret) {
            Intrinsics.checkNotNullParameter((Object)secret, (String)"secret");
            String string = signedValue;
            if (string == null) {
                string = "";
            }
            String decodedValue = URLDecoder.decode(string, StandardCharsets.UTF_8.toString());
            Intrinsics.checkNotNull((Object)decodedValue);
            String[] stringArray = new String[]{"."};
            List parts = StringsKt.split$default((CharSequence)decodedValue, (String[])stringArray, (boolean)false, (int)2, (int)2, null);
            return ((Collection)parts).size() != 2 ? null : (!Intrinsics.areEqual((Object)signedValue, (Object)this.signCookie((String)parts.get(1), secret)) ? null : (String)parts.get(1));
        }

        @NotNull
        public final String signCookie(@NotNull String value, @NotNull String secret) {
            Intrinsics.checkNotNullParameter((Object)value, (String)"value");
            Intrinsics.checkNotNullParameter((Object)secret, (String)"secret");
            String string = secret;
            byte[] byArray = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            SecretKeySpec keySpec = new SecretKeySpec(byArray, SignedCookieHandler.SIGNING_ALGORITHM);
            Mac mac = Mac.getInstance(SignedCookieHandler.SIGNING_ALGORITHM);
            mac.init(keySpec);
            Base64.Encoder encoder = Base64.getEncoder();
            String string2 = value;
            byte[] byArray2 = string2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray2, (String)"getBytes(...)");
            String digest = encoder.encodeToString(mac.doFinal(byArray2));
            String string3 = URLEncoder.encode(digest + "." + value, StandardCharsets.UTF_8.toString());
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"encode(...)");
            return string3;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

