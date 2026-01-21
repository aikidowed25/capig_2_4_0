/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  graphql.schema.DataFetchingEnvironment
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.vertx;

import graphql.schema.DataFetchingEnvironment;
import io.vertx.ext.web.RoutingContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2={"vertxRoutingContext", "Lio/vertx/ext/web/RoutingContext;", "Lgraphql/schema/DataFetchingEnvironment;", "getVertxRoutingContext", "(Lgraphql/schema/DataFetchingEnvironment;)Lio/vertx/ext/web/RoutingContext;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class VertxRoutingContextKt {
    @NotNull
    public static final RoutingContext getVertxRoutingContext(@NotNull DataFetchingEnvironment $this$vertxRoutingContext) {
        Intrinsics.checkNotNullParameter((Object)$this$vertxRoutingContext, (String)"<this>");
        Object object = $this$vertxRoutingContext.getGraphQlContext().get(RoutingContext.class);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (RoutingContext)object;
    }
}

