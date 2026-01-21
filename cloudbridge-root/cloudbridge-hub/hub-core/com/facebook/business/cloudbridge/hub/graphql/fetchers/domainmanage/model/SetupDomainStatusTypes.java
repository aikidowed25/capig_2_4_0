/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStatusTypes;", "", "(Ljava/lang/String;I)V", "NOT_STARTED", "IN_PROGRESS", "SUCCESS", "FAILED", "STATUS_NOT_AVAILABLE", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SetupDomainStatusTypes
extends Enum<SetupDomainStatusTypes> {
    public static final /* enum */ SetupDomainStatusTypes NOT_STARTED = new SetupDomainStatusTypes();
    public static final /* enum */ SetupDomainStatusTypes IN_PROGRESS = new SetupDomainStatusTypes();
    public static final /* enum */ SetupDomainStatusTypes SUCCESS = new SetupDomainStatusTypes();
    public static final /* enum */ SetupDomainStatusTypes FAILED = new SetupDomainStatusTypes();
    public static final /* enum */ SetupDomainStatusTypes STATUS_NOT_AVAILABLE = new SetupDomainStatusTypes();
    private static final /* synthetic */ SetupDomainStatusTypes[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static SetupDomainStatusTypes[] values() {
        return (SetupDomainStatusTypes[])$VALUES.clone();
    }

    public static SetupDomainStatusTypes valueOf(String value) {
        return Enum.valueOf(SetupDomainStatusTypes.class, value);
    }

    @NotNull
    public static EnumEntries<SetupDomainStatusTypes> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = setupDomainStatusTypesArray = new SetupDomainStatusTypes[]{SetupDomainStatusTypes.NOT_STARTED, SetupDomainStatusTypes.IN_PROGRESS, SetupDomainStatusTypes.SUCCESS, SetupDomainStatusTypes.FAILED, SetupDomainStatusTypes.STATUS_NOT_AVAILABLE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

