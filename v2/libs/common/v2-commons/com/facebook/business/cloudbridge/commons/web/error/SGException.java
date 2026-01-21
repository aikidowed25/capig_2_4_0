/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  graphql.GraphqlErrorException
 *  graphql.GraphqlErrorException$Builder
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.commons.web.error;

import com.facebook.business.cloudbridge.commons.web.error.GraphQLExceptionSeverity;
import graphql.GraphqlErrorException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/error/SGException;", "Lgraphql/GraphqlErrorException;", "message", "", "code", "", "type", "severity", "Lcom/facebook/business/cloudbridge/commons/web/error/GraphQLExceptionSeverity;", "e", "", "(Ljava/lang/String;ILjava/lang/String;Lcom/facebook/business/cloudbridge/commons/web/error/GraphQLExceptionSeverity;Ljava/lang/Throwable;)V", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public class SGException
extends GraphqlErrorException {
    public SGException(@NotNull String message, int code, @NotNull String type, @NotNull GraphQLExceptionSeverity severity, @Nullable Throwable e) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)((Object)severity), (String)"severity");
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"severity", (Object)severity.name()), TuplesKt.to((Object)"code", (Object)code), TuplesKt.to((Object)"type", (Object)type), TuplesKt.to((Object)"message", (Object)message)};
        super(((GraphqlErrorException.Builder)((GraphqlErrorException.Builder)new GraphqlErrorException.Builder().message(message)).cause(e)).extensions(MapsKt.mapOf((Pair[])pairArray)));
    }

    public /* synthetic */ SGException(String string, int n, String string2, GraphQLExceptionSeverity graphQLExceptionSeverity, Throwable throwable, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 8) != 0) {
            graphQLExceptionSeverity = GraphQLExceptionSeverity.ERROR;
        }
        if ((n2 & 0x10) != 0) {
            throwable = null;
        }
        this(string, n, string2, graphQLExceptionSeverity, throwable);
    }
}

