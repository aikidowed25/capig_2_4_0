/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CookieSettings
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CookiesConfig
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.browsertags;

import com.facebook.business.cloudbridge.dataplane.browsertags.BrowserTagsMiddleware;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CookieSettings;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CookiesConfig;
import com.facebook.business.cloudbridge.util.SignedCookieHandler;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/browsertags/BrowserTagsMiddleware;", "Lcom/facebook/business/cloudbridge/util/SignedCookieHandler;", "cookiesConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CookiesConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CookiesConfig;)V", "readCookie", "", "cookieValue", "", "event", "Lio/vertx/ext/web/RoutingContext;", "writeCookie", "Companion", "signals.cloudbridge.v2.libs.browser-middleware.jar-java17"})
public final class BrowserTagsMiddleware
extends SignedCookieHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String FB_CLICK_ID_BROWSER_TAG_KEY = "fbclid";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public BrowserTagsMiddleware(@NotNull CookiesConfig cookiesConfig) {
        Intrinsics.checkNotNullParameter((Object)cookiesConfig, (String)"cookiesConfig");
        CookieSettings cookieSettings = (CookieSettings)cookiesConfig.getCookieSettings().get("BROWSER_TAGS");
        if (cookieSettings == null) {
            cookieSettings = new CookieSettings(null, false, null, null, null, false, null, null, 253, null);
        }
        super(cookieSettings, cookiesConfig.getSigningSecret());
    }

    @Override
    public void readCookie(@Nullable String cookieValue, @NotNull RoutingContext event) {
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        JsonObject tagJson = cookieValue != null ? new JsonObject(Buffer.buffer((String)cookieValue)) : new JsonObject();
        try {
            String latestClickID = event.body().asJsonObject().getString("fb.clickID");
            CharSequence charSequence = latestClickID;
            if (!(charSequence == null || charSequence.length() == 0)) {
                tagJson.put(FB_CLICK_ID_BROWSER_TAG_KEY, (Object)latestClickID);
            }
        }
        catch (Exception e) {
            logger.debug((Throwable)e, (Function0)readCookie.1.INSTANCE);
        }
        event.put("BROWSER_TAGS", (Object)tagJson);
    }

    @Override
    @Nullable
    public String writeCookie(@NotNull RoutingContext event) {
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        JsonObject tags = (JsonObject)event.get("BROWSER_TAGS");
        return !tags.isEmpty() ? tags.encode() : null;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/browsertags/BrowserTagsMiddleware$Companion;", "", "()V", "FB_CLICK_ID_BROWSER_TAG_KEY", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.browser-middleware.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

