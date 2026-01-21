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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "ERROR", "WARNING", "NOTIFICATION", "signals.cloudbridge.v2.libs.config.notification-config.jar-java17"})
public final class NotificationSeverity
extends Enum<NotificationSeverity> {
    private final int value;
    public static final /* enum */ NotificationSeverity ERROR = new NotificationSeverity(60);
    public static final /* enum */ NotificationSeverity WARNING = new NotificationSeverity(50);
    public static final /* enum */ NotificationSeverity NOTIFICATION = new NotificationSeverity(30);
    private static final /* synthetic */ NotificationSeverity[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private NotificationSeverity(int value) {
        this.value = value;
    }

    public final int getValue() {
        return this.value;
    }

    public static NotificationSeverity[] values() {
        return (NotificationSeverity[])$VALUES.clone();
    }

    public static NotificationSeverity valueOf(String value) {
        return Enum.valueOf(NotificationSeverity.class, value);
    }

    @NotNull
    public static EnumEntries<NotificationSeverity> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = notificationSeverityArray = new NotificationSeverity[]{NotificationSeverity.ERROR, NotificationSeverity.WARNING, NotificationSeverity.NOTIFICATION};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

