/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.json.JsonSanitizer
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RequestBody
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool;

import com.facebook.business.cloudbridge.dataplane.exceptions.UnsafeJsonException;
import com.google.json.JsonSanitizer;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RequestBody;
import io.vertx.ext.web.RoutingContext;
import java.net.MalformedURLException;
import java.net.URI;
import java.util.Collection;
import java.util.Set;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/ESTUtils;", "", "()V", "isValidDomainURI", "", "domainURI", "", "isValidInputString", "input", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nESTUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ESTUtils.kt\ncom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/ESTUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1755#2,3:65\n*S KotlinDebug\n*F\n+ 1 ESTUtils.kt\ncom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/ESTUtils\n*L\n61#1:65,3\n*E\n"})
public final class ESTUtils {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final Set<String> INVALID_STRINGS;

    @Inject
    public ESTUtils() {
    }

    public final boolean isValidDomainURI(@NotNull String domainURI) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)domainURI, (String)"domainURI");
        try {
            new URI(domainURI);
            bl = true;
        }
        catch (MalformedURLException ex) {
            bl = false;
        }
        return bl;
    }

    public final boolean isValidInputString(@Nullable String input) {
        boolean bl;
        block4: {
            if (input == null) {
                return true;
            }
            Iterable $this$any$iv = INVALID_STRINGS;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    String it = (String)element$iv;
                    boolean bl2 = false;
                    if (!StringsKt.contains$default((CharSequence)input, (CharSequence)it, (boolean)false, (int)2, null)) continue;
                    bl = true;
                    break block4;
                }
                bl = false;
            }
        }
        return !bl;
    }

    static {
        Object[] objectArray = new String[]{"console.log", "console.alert", "<script>", "<iframe", "window."};
        INVALID_STRINGS = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/ESTUtils$Companion;", "", "()V", "INVALID_STRINGS", "", "", "getINVALID_STRINGS", "()Ljava/util/Set;", "isValidHostName", "", "domain", "isValidJson", "inputJson", "safeGetJsonObject", "Lio/vertx/core/json/JsonObject;", "ctx", "Lio/vertx/ext/web/RoutingContext;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Set<String> getINVALID_STRINGS() {
            return INVALID_STRINGS;
        }

        @Nullable
        public final JsonObject safeGetJsonObject(@NotNull RoutingContext ctx) {
            Intrinsics.checkNotNullParameter((Object)ctx, (String)"ctx");
            RequestBody body = ctx.body();
            if (body == null) {
                return null;
            }
            String bodyString = body.asString();
            if (bodyString == null) {
                return null;
            }
            if (!this.isValidJson(bodyString)) {
                throw new UnsafeJsonException("Invalid/Unsafe JSON found while decoding JSON from body");
            }
            return body.asJsonObject();
        }

        public final boolean isValidJson(@NotNull String inputJson) {
            Intrinsics.checkNotNullParameter((Object)inputJson, (String)"inputJson");
            if (Intrinsics.areEqual((Object)inputJson, (Object)"")) {
                return true;
            }
            return Intrinsics.areEqual((Object)inputJson, (Object)JsonSanitizer.sanitize((String)inputJson));
        }

        public final boolean isValidHostName(@NotNull String domain) {
            Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
            Pattern pattern = Pattern.compile("^([a-zA-Z0-9]([a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?\\.)+[a-zA-Z]{2,}$");
            return pattern.matcher(domain).matches();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

