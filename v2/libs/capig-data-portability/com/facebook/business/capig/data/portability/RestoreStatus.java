/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonValue
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.capig.data.portability;

import com.fasterxml.jackson.annotation.JsonValue;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\n"}, d2={"Lcom/facebook/business/capig/data/portability/RestoreStatus;", "", "status", "", "(Ljava/lang/String;II)V", "getStatus", "()I", "SUCCESS", "FAILURE", "Companion", "signals.cloudbridge.v2.libs.capig-data-portability.jar-java17"})
public final class RestoreStatus
extends Enum<RestoreStatus> {
    @NotNull
    public static final Companion Companion;
    @JsonValue
    private final int status;
    public static final /* enum */ RestoreStatus SUCCESS;
    public static final /* enum */ RestoreStatus FAILURE;
    private static final /* synthetic */ RestoreStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private RestoreStatus(int status) {
        this.status = status;
    }

    public final int getStatus() {
        return this.status;
    }

    public static RestoreStatus[] values() {
        return (RestoreStatus[])$VALUES.clone();
    }

    public static RestoreStatus valueOf(String value) {
        return Enum.valueOf(RestoreStatus.class, value);
    }

    @NotNull
    public static EnumEntries<RestoreStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        SUCCESS = new RestoreStatus(1);
        FAILURE = new RestoreStatus(0);
        $VALUES = restoreStatusArray = new RestoreStatus[]{RestoreStatus.SUCCESS, RestoreStatus.FAILURE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/capig/data/portability/RestoreStatus$Companion;", "", "()V", "fromInt", "Lcom/facebook/business/capig/data/portability/RestoreStatus;", "value", "", "signals.cloudbridge.v2.libs.capig-data-portability.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nRestoreResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestoreResult.kt\ncom/facebook/business/capig/data/portability/RestoreStatus$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,19:1\n1137#2,2:20\n*S KotlinDebug\n*F\n+ 1 RestoreResult.kt\ncom/facebook/business/capig/data/portability/RestoreStatus$Companion\n*L\n16#1:20,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final RestoreStatus fromInt(int value) {
            RestoreStatus element$iv;
            block2: {
                RestoreStatus[] $this$first$iv = RestoreStatus.values();
                boolean $i$f$first = false;
                int n = $this$first$iv.length;
                for (int i = 0; i < n; ++i) {
                    RestoreStatus it = element$iv = $this$first$iv[i];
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

