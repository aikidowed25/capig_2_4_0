/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.data.domainmanage;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/ContentSecurityPolicy;", "", "(Ljava/lang/String;I)V", "CONNECT_ALLOWED", "CONNECT_DENIED", "REQUEST_FAILED", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ContentSecurityPolicy
extends Enum<ContentSecurityPolicy> {
    public static final /* enum */ ContentSecurityPolicy CONNECT_ALLOWED = new ContentSecurityPolicy();
    public static final /* enum */ ContentSecurityPolicy CONNECT_DENIED = new ContentSecurityPolicy();
    public static final /* enum */ ContentSecurityPolicy REQUEST_FAILED = new ContentSecurityPolicy();
    private static final /* synthetic */ ContentSecurityPolicy[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static ContentSecurityPolicy[] values() {
        return (ContentSecurityPolicy[])$VALUES.clone();
    }

    public static ContentSecurityPolicy valueOf(String value) {
        return Enum.valueOf(ContentSecurityPolicy.class, value);
    }

    @NotNull
    public static EnumEntries<ContentSecurityPolicy> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = contentSecurityPolicyArray = new ContentSecurityPolicy[]{ContentSecurityPolicy.CONNECT_ALLOWED, ContentSecurityPolicy.CONNECT_DENIED, ContentSecurityPolicy.REQUEST_FAILED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

