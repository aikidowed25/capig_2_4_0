/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/DatabaseProviders;", "", "(Ljava/lang/String;I)V", "DYNAMO_DB", "MARIA_DB", "FIRESTORE_DB", "PROVIDER_NOT_AVAILABLE", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class DatabaseProviders
extends Enum<DatabaseProviders> {
    public static final /* enum */ DatabaseProviders DYNAMO_DB = new DatabaseProviders();
    public static final /* enum */ DatabaseProviders MARIA_DB = new DatabaseProviders();
    public static final /* enum */ DatabaseProviders FIRESTORE_DB = new DatabaseProviders();
    public static final /* enum */ DatabaseProviders PROVIDER_NOT_AVAILABLE = new DatabaseProviders();
    private static final /* synthetic */ DatabaseProviders[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DatabaseProviders[] values() {
        return (DatabaseProviders[])$VALUES.clone();
    }

    public static DatabaseProviders valueOf(String value) {
        return Enum.valueOf(DatabaseProviders.class, value);
    }

    @NotNull
    public static EnumEntries<DatabaseProviders> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = databaseProvidersArray = new DatabaseProviders[]{DatabaseProviders.DYNAMO_DB, DatabaseProviders.MARIA_DB, DatabaseProviders.FIRESTORE_DB, DatabaseProviders.PROVIDER_NOT_AVAILABLE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

