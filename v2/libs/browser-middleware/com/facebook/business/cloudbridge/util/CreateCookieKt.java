/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CookieSettings
 *  io.vertx.core.http.Cookie
 *  io.vertx.core.http.CookieSameSite
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.util;

import com.facebook.business.cloudbridge.storage.config.dataobjects.CookieSettings;
import com.facebook.business.cloudbridge.util.CreateCookieKt;
import io.vertx.core.http.Cookie;
import io.vertx.core.http.CookieSameSite;
import io.vertx.ext.web.RoutingContext;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a*\u0010\u0007\u001a\u00020\b*\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u001a\u0014\u0010\r\u001a\u0004\u0018\u00010\b*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"logger", "Lmu/KLogger;", "clearOldCookiesFor", "", "Lio/vertx/ext/web/RoutingContext;", "cookieSettings", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CookieSettings;", "createCookie", "Lio/vertx/core/http/Cookie;", "value", "", "domainOverride", "path", "getCookieBySettings", "signals.cloudbridge.v2.libs.browser-middleware.jar-java17"})
@SourceDebugExtension(value={"SMAP\ncreateCookie.kt\nKotlin\n*S Kotlin\n*F\n+ 1 createCookie.kt\ncom/facebook/business/cloudbridge/util/CreateCookieKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1137#2,2:67\n295#3,2:69\n1863#3,2:71\n*S KotlinDebug\n*F\n+ 1 createCookie.kt\ncom/facebook/business/cloudbridge/util/CreateCookieKt\n*L\n31#1:67,2\n50#1:69,2\n60#1:71,2\n*E\n"})
public final class CreateCookieKt {
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final Cookie createCookie(@NotNull CookieSettings $this$createCookie, @NotNull String value, @Nullable String domainOverride, @Nullable String path) {
        void element$iv;
        Cookie cookie;
        Cookie cookie2;
        CookieSettings settings;
        block9: {
            void $this$first$iv;
            Intrinsics.checkNotNullParameter((Object)$this$createCookie, (String)"<this>");
            Intrinsics.checkNotNullParameter((Object)value, (String)"value");
            settings = $this$createCookie;
            cookie2 = Cookie.cookie((String)$this$createCookie.getName(), (String)value);
            if (settings.getMaxAge() != null) {
                Long l = settings.getMaxAge();
                Intrinsics.checkNotNull((Object)l);
                cookie2.setMaxAge(l.longValue());
            }
            if (domainOverride != null) {
                cookie2.setDomain(domainOverride);
            } else if (settings.getDomain() != null) {
                String string = settings.getDomain();
                Intrinsics.checkNotNull((Object)string);
                cookie2.setDomain(string);
            }
            cookie2.setHttpOnly(settings.getHttpOnly());
            cookie2.setSecure(true);
            CookieSameSite[] cookieSameSiteArray = CookieSameSite.values();
            cookie = cookie2;
            boolean $i$f$first = false;
            int n = ((void)$this$first$iv).length;
            for (int i = 0; i < n; ++i) {
                void it = element$iv = $this$first$iv[i];
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)it.toString(), (Object)settings.getSameSite())) {
                    continue;
                }
                break block9;
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        cookie.setSameSite((CookieSameSite)element$iv);
        cookie2.setPath(settings.getPath());
        if (path != null) {
            try {
                cookie2.setPath(path);
                cookie2.setSameSite(CookieSameSite.NONE);
            }
            catch (Exception ex) {
                logger.error((Throwable)ex, (Function0)createCookie.2.INSTANCE);
            }
        }
        Intrinsics.checkNotNull((Object)cookie2);
        return cookie2;
    }

    public static /* synthetic */ Cookie createCookie$default(CookieSettings cookieSettings, String string, String string2, String string3, int n, Object object) {
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        return CreateCookieKt.createCookie(cookieSettings, string, string2, string3);
    }

    @Nullable
    public static final Cookie getCookieBySettings(@NotNull RoutingContext $this$getCookieBySettings, @NotNull CookieSettings cookieSettings) {
        Object v2;
        block1: {
            Intrinsics.checkNotNullParameter((Object)$this$getCookieBySettings, (String)"<this>");
            Intrinsics.checkNotNullParameter((Object)cookieSettings, (String)"cookieSettings");
            Iterable $this$firstOrNull$iv = CollectionsKt.plus((Collection)CollectionsKt.listOf((Object)cookieSettings.getName()), (Iterable)cookieSettings.getPreviousNames());
            boolean $i$f$firstOrNull = false;
            for (Object element$iv : $this$firstOrNull$iv) {
                String it = (String)element$iv;
                boolean bl = false;
                Set set = $this$getCookieBySettings.request().cookies(it);
                Intrinsics.checkNotNullExpressionValue((Object)set, (String)"cookies(...)");
                boolean bl2 = !((Collection)set).isEmpty();
                if (!bl2) continue;
                v2 = element$iv;
                break block1;
            }
            v2 = null;
        }
        String name = v2;
        return name != null ? $this$getCookieBySettings.request().getCookie(name) : null;
    }

    public static final void clearOldCookiesFor(@NotNull RoutingContext $this$clearOldCookiesFor, @NotNull CookieSettings cookieSettings) {
        Intrinsics.checkNotNullParameter((Object)$this$clearOldCookiesFor, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)cookieSettings, (String)"cookieSettings");
        Iterable $this$forEach$iv = cookieSettings.getPreviousNames();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            String it = (String)element$iv;
            boolean bl = false;
            if (Intrinsics.areEqual((Object)it, (Object)cookieSettings.getName())) continue;
            Set set = $this$clearOldCookiesFor.request().cookies(it);
            Intrinsics.checkNotNullExpressionValue((Object)set, (String)"cookies(...)");
            if (!(!((Collection)set).isEmpty())) continue;
            $this$clearOldCookiesFor.response().removeCookie(it);
        }
    }
}

