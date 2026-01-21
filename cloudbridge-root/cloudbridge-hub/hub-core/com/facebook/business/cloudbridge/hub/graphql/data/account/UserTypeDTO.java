/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserTypeDTO;", "", "(Ljava/lang/String;I)V", "AGENCY", "ADVERTISER", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class UserTypeDTO
extends Enum<UserTypeDTO> {
    @NotNull
    public static final Companion Companion;
    public static final /* enum */ UserTypeDTO AGENCY;
    public static final /* enum */ UserTypeDTO ADVERTISER;
    private static final /* synthetic */ UserTypeDTO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static UserTypeDTO[] values() {
        return (UserTypeDTO[])$VALUES.clone();
    }

    public static UserTypeDTO valueOf(String value) {
        return Enum.valueOf(UserTypeDTO.class, value);
    }

    @NotNull
    public static EnumEntries<UserTypeDTO> getEntries() {
        return $ENTRIES;
    }

    static {
        AGENCY = new UserTypeDTO();
        ADVERTISER = new UserTypeDTO();
        $VALUES = userTypeDTOArray = new UserTypeDTO[]{UserTypeDTO.AGENCY, UserTypeDTO.ADVERTISER};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserTypeDTO$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserTypeDTO;", "name", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nUserTypeDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserTypeDTO.kt\ncom/facebook/business/cloudbridge/hub/graphql/data/account/UserTypeDTO$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,11:1\n1#2:12\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final UserTypeDTO from(@NotNull String name) {
            UserTypeDTO userTypeDTO;
            block1: {
                Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                UserTypeDTO[] userTypeDTOArray = UserTypeDTO.values();
                int n = userTypeDTOArray.length;
                for (int i = 0; i < n; ++i) {
                    UserTypeDTO userTypeDTO2;
                    UserTypeDTO it = userTypeDTO2 = userTypeDTOArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)name)) continue;
                    userTypeDTO = userTypeDTO2;
                    break block1;
                }
                userTypeDTO = null;
            }
            return userTypeDTO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

