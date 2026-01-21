/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "", "label", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "INSTANCE", "TENANT", "DATA_SOURCE", "DATA_DESTINATION", "signals.cloudbridge.v2.libs.config.notification-config.jar-java17"})
public final class NotificationSubjectType
extends Enum<NotificationSubjectType> {
    @NotNull
    private final String label;
    public static final /* enum */ NotificationSubjectType INSTANCE = new NotificationSubjectType("Instance");
    public static final /* enum */ NotificationSubjectType TENANT = new NotificationSubjectType("Tenant");
    public static final /* enum */ NotificationSubjectType DATA_SOURCE = new NotificationSubjectType("Data Source");
    public static final /* enum */ NotificationSubjectType DATA_DESTINATION = new NotificationSubjectType("Data Destination");
    private static final /* synthetic */ NotificationSubjectType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private NotificationSubjectType(String label) {
        this.label = label;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public static NotificationSubjectType[] values() {
        return (NotificationSubjectType[])$VALUES.clone();
    }

    public static NotificationSubjectType valueOf(String value) {
        return Enum.valueOf(NotificationSubjectType.class, value);
    }

    @NotNull
    public static EnumEntries<NotificationSubjectType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = notificationSubjectTypeArray = new NotificationSubjectType[]{NotificationSubjectType.INSTANCE, NotificationSubjectType.TENANT, NotificationSubjectType.DATA_SOURCE, NotificationSubjectType.DATA_DESTINATION};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

