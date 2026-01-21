/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.kotlin.core.json.JsonKt
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.browsertags;

import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import io.vertx.kotlin.core.json.JsonKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u001f\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\u0004\b\u0000\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u00a2\u0006\u0002\u0010\u0006\u001a\u001a\u0010\u0007\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n\u001a\u0012\u0010\u000b\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"BROWSER_TAGS_CONTEXT_KEY", "", "getBrowserTag", "T", "Lio/vertx/ext/web/RoutingContext;", "key", "(Lio/vertx/ext/web/RoutingContext;Ljava/lang/String;)Ljava/lang/Object;", "putBrowserTag", "", "value", "", "removeBrowserTag", "signals.cloudbridge.v2.libs.browser-middleware.jar-java17"})
public final class BrowserTagsMiddlewareKt {
    @NotNull
    private static final String BROWSER_TAGS_CONTEXT_KEY = "BROWSER_TAGS";

    @Nullable
    public static final <T> T getBrowserTag(@NotNull RoutingContext $this$getBrowserTag, @NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)$this$getBrowserTag, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        JsonObject jsonObject = (JsonObject)$this$getBrowserTag.get(BROWSER_TAGS_CONTEXT_KEY);
        return (T)(jsonObject != null ? JsonKt.get((JsonObject)jsonObject, (String)key) : null);
    }

    public static final void putBrowserTag(@NotNull RoutingContext $this$putBrowserTag, @NotNull String key, @NotNull Object value) {
        Intrinsics.checkNotNullParameter((Object)$this$putBrowserTag, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        JsonObject existingTags = (JsonObject)$this$putBrowserTag.get(BROWSER_TAGS_CONTEXT_KEY);
        existingTags.put(key, value);
    }

    public static final void removeBrowserTag(@NotNull RoutingContext $this$removeBrowserTag, @NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)$this$removeBrowserTag, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        JsonObject existingTags = (JsonObject)$this$removeBrowserTag.get(BROWSER_TAGS_CONTEXT_KEY);
        existingTags.remove(key);
    }
}

