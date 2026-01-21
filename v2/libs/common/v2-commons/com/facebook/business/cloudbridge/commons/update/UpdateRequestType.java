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
package com.facebook.business.cloudbridge.commons.update;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/commons/update/UpdateRequestType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "FIRST_PARTY_PIXEL", "Companion", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class UpdateRequestType
extends Enum<UpdateRequestType> {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String value;
    public static final /* enum */ UpdateRequestType FIRST_PARTY_PIXEL;
    private static final /* synthetic */ UpdateRequestType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private UpdateRequestType(String value) {
        this.value = value;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public static UpdateRequestType[] values() {
        return (UpdateRequestType[])$VALUES.clone();
    }

    public static UpdateRequestType valueOf(String value) {
        return Enum.valueOf(UpdateRequestType.class, value);
    }

    @NotNull
    public static EnumEntries<UpdateRequestType> getEntries() {
        return $ENTRIES;
    }

    static {
        FIRST_PARTY_PIXEL = new UpdateRequestType("first_party_pixel");
        $VALUES = updateRequestTypeArray = new UpdateRequestType[]{UpdateRequestType.FIRST_PARTY_PIXEL};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/commons/update/UpdateRequestType$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/commons/update/UpdateRequestType;", "value", "", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nUpdateRequestType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateRequestType.kt\ncom/facebook/business/cloudbridge/commons/update/UpdateRequestType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,10:1\n1#2:11\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final UpdateRequestType from(@NotNull String value) {
            UpdateRequestType updateRequestType;
            block1: {
                Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                UpdateRequestType[] updateRequestTypeArray = UpdateRequestType.values();
                int n = updateRequestTypeArray.length;
                for (int i = 0; i < n; ++i) {
                    UpdateRequestType updateRequestType2;
                    UpdateRequestType it = updateRequestType2 = updateRequestTypeArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.getValue(), (Object)value)) continue;
                    updateRequestType = updateRequestType2;
                    break block1;
                }
                updateRequestType = null;
            }
            return updateRequestType;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

