/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Handler
 *  io.vertx.core.VertxException
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.impl.Origin
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.CorsInvalidOriginFailureHandler;
import io.vertx.core.Handler;
import io.vertx.core.VertxException;
import io.vertx.core.http.HttpHeaders;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.impl.Origin;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/CorsInvalidOriginFailureHandler;", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/RoutingContext;", "()V", "handle", "", "ctx", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class CorsInvalidOriginFailureHandler
implements Handler<RoutingContext> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CorsInvalidOriginFailureHandler() {
    }

    public void handle(@NotNull RoutingContext ctx) {
        Intrinsics.checkNotNullParameter((Object)ctx, (String)"ctx");
        Throwable failure = ctx.failure();
        if (failure instanceof VertxException && Intrinsics.areEqual((Object)failure.getMessage(), (Object)"CORS Rejected - Invalid origin")) {
            logger.debug((Function0)new Function0<Object>(ctx){
                final /* synthetic */ RoutingContext $ctx;
                {
                    this.$ctx = $ctx;
                    super(0);
                }

                public final Object invoke() {
                    boolean bl;
                    String origin;
                    String string = origin = this.$ctx.request().headers().get(HttpHeaders.ORIGIN);
                    if (string != null) {
                        String it = string;
                        boolean bl2 = false;
                        bl = Origin.isValid((String)it);
                    } else {
                        bl = false;
                    }
                    boolean valid = bl;
                    return "Saw CORS Reject for origin: " + origin + " (valid: " + valid + ")";
                }
            });
            ctx.response().setStatusCode(ctx.statusCode()).end();
        } else {
            ctx.next();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/CorsInvalidOriginFailureHandler$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

