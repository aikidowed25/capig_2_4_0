/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.data;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/MigrationOperationStatus;", "", "status", "", "(Ljava/lang/String;II)V", "getStatus", "()I", "SUCCESS", "FAILURE", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class MigrationOperationStatus
extends Enum<MigrationOperationStatus> {
    @NotNull
    public static final Companion Companion;
    private final int status;
    public static final /* enum */ MigrationOperationStatus SUCCESS;
    public static final /* enum */ MigrationOperationStatus FAILURE;
    private static final /* synthetic */ MigrationOperationStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private MigrationOperationStatus(int status2) {
        this.status = status2;
    }

    public final int getStatus() {
        return this.status;
    }

    public static MigrationOperationStatus[] values() {
        return (MigrationOperationStatus[])$VALUES.clone();
    }

    public static MigrationOperationStatus valueOf(String value) {
        return Enum.valueOf(MigrationOperationStatus.class, value);
    }

    @NotNull
    public static EnumEntries<MigrationOperationStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        SUCCESS = new MigrationOperationStatus(1);
        FAILURE = new MigrationOperationStatus(0);
        $VALUES = migrationOperationStatusArray = new MigrationOperationStatus[]{MigrationOperationStatus.SUCCESS, MigrationOperationStatus.FAILURE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/MigrationOperationStatus$Companion;", "", "()V", "fromInt", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/MigrationOperationStatus;", "value", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nMigrationOperationResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrationOperationResult.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/data/MigrationOperationStatus$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,11:1\n1137#2,2:12\n*S KotlinDebug\n*F\n+ 1 MigrationOperationResult.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/data/MigrationOperationStatus$Companion\n*L\n8#1:12,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final MigrationOperationStatus fromInt(int value) {
            MigrationOperationStatus element$iv;
            block2: {
                MigrationOperationStatus[] $this$first$iv = MigrationOperationStatus.values();
                boolean $i$f$first = false;
                int n = $this$first$iv.length;
                for (int i = 0; i < n; ++i) {
                    MigrationOperationStatus it = element$iv = $this$first$iv[i];
                    boolean bl = false;
                    if (!(it.getStatus() == value)) {
                        continue;
                    }
                    break block2;
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
            return element$iv;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

