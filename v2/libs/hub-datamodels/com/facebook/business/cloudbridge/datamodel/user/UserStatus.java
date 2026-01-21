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
package com.facebook.business.cloudbridge.datamodel.user;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/user/UserStatus;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "DEACTIVATED", "ACTIVATED", "PENDING", "Companion", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
public final class UserStatus
extends Enum<UserStatus> {
    @NotNull
    public static final Companion Companion;
    private final int type;
    public static final /* enum */ UserStatus DEACTIVATED;
    public static final /* enum */ UserStatus ACTIVATED;
    public static final /* enum */ UserStatus PENDING;
    private static final /* synthetic */ UserStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private UserStatus(int type) {
        this.type = type;
    }

    public final int getType() {
        return this.type;
    }

    public static UserStatus[] values() {
        return (UserStatus[])$VALUES.clone();
    }

    public static UserStatus valueOf(String value) {
        return Enum.valueOf(UserStatus.class, value);
    }

    @NotNull
    public static EnumEntries<UserStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        DEACTIVATED = new UserStatus(0);
        ACTIVATED = new UserStatus(1);
        PENDING = new UserStatus(2);
        $VALUES = userStatusArray = new UserStatus[]{UserStatus.DEACTIVATED, UserStatus.ACTIVATED, UserStatus.PENDING};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/user/UserStatus$Companion;", "", "()V", "fromInt", "Lcom/facebook/business/cloudbridge/datamodel/user/UserStatus;", "type", "", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nUserStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserStatus.kt\ncom/facebook/business/cloudbridge/datamodel/user/UserStatus$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,12:1\n1137#2,2:13\n*S KotlinDebug\n*F\n+ 1 UserStatus.kt\ncom/facebook/business/cloudbridge/datamodel/user/UserStatus$Companion\n*L\n9#1:13,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final UserStatus fromInt(int type) {
            UserStatus element$iv;
            block2: {
                UserStatus[] $this$first$iv = UserStatus.values();
                boolean $i$f$first = false;
                int n = $this$first$iv.length;
                for (int i = 0; i < n; ++i) {
                    UserStatus it = element$iv = $this$first$iv[i];
                    boolean bl = false;
                    if (!(it.getType() == type)) {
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

