/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u00028\u0000\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/common/EdgeDTO;", "T", "", "node", "cursor", "", "(Ljava/lang/Object;Ljava/lang/String;)V", "getCursor", "()Ljava/lang/String;", "getNode", "()Ljava/lang/Object;", "Ljava/lang/Object;", "signals.cloudbridge.v2.libs.common.v2-common-pagination.jar-java17"})
public final class EdgeDTO<T> {
    private final T node;
    @NotNull
    private final String cursor;

    public EdgeDTO(T node, @NotNull String cursor) {
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        this.node = node;
        this.cursor = cursor;
    }

    public final T getNode() {
        return this.node;
    }

    @NotNull
    public final String getCursor() {
        return this.cursor;
    }
}

