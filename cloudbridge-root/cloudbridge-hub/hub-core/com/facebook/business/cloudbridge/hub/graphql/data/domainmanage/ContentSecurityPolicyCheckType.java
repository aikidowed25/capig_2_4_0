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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/ContentSecurityPolicyCheckType;", "", "(Ljava/lang/String;I)V", "HTTP_HEADER_CHECK", "META_TAG_CHECK", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ContentSecurityPolicyCheckType
extends Enum<ContentSecurityPolicyCheckType> {
    public static final /* enum */ ContentSecurityPolicyCheckType HTTP_HEADER_CHECK = new ContentSecurityPolicyCheckType();
    public static final /* enum */ ContentSecurityPolicyCheckType META_TAG_CHECK = new ContentSecurityPolicyCheckType();
    private static final /* synthetic */ ContentSecurityPolicyCheckType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static ContentSecurityPolicyCheckType[] values() {
        return (ContentSecurityPolicyCheckType[])$VALUES.clone();
    }

    public static ContentSecurityPolicyCheckType valueOf(String value) {
        return Enum.valueOf(ContentSecurityPolicyCheckType.class, value);
    }

    @NotNull
    public static EnumEntries<ContentSecurityPolicyCheckType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = contentSecurityPolicyCheckTypeArray = new ContentSecurityPolicyCheckType[]{ContentSecurityPolicyCheckType.HTTP_HEADER_CHECK, ContentSecurityPolicyCheckType.META_TAG_CHECK};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

