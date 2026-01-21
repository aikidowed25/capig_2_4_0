/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.web.error;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/error/GraphQLExceptionSeverity;", "", "(Ljava/lang/String;I)V", "WARNING", "ERROR", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class GraphQLExceptionSeverity
extends Enum<GraphQLExceptionSeverity> {
    public static final /* enum */ GraphQLExceptionSeverity WARNING = new GraphQLExceptionSeverity();
    public static final /* enum */ GraphQLExceptionSeverity ERROR = new GraphQLExceptionSeverity();
    private static final /* synthetic */ GraphQLExceptionSeverity[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static GraphQLExceptionSeverity[] values() {
        return (GraphQLExceptionSeverity[])$VALUES.clone();
    }

    public static GraphQLExceptionSeverity valueOf(String value) {
        return Enum.valueOf(GraphQLExceptionSeverity.class, value);
    }

    @NotNull
    public static EnumEntries<GraphQLExceptionSeverity> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = graphQLExceptionSeverityArray = new GraphQLExceptionSeverity[]{GraphQLExceptionSeverity.WARNING, GraphQLExceptionSeverity.ERROR};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

