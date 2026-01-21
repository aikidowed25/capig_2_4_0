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
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionGroupType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "ALL", "ANY", "NONE", "Companion", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class ConditionGroupType
extends Enum<ConditionGroupType> {
    @NotNull
    public static final Companion Companion;
    private final int value;
    public static final /* enum */ ConditionGroupType ALL;
    public static final /* enum */ ConditionGroupType ANY;
    public static final /* enum */ ConditionGroupType NONE;
    private static final /* synthetic */ ConditionGroupType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private ConditionGroupType(int value) {
        this.value = value;
    }

    public final int getValue() {
        return this.value;
    }

    public static ConditionGroupType[] values() {
        return (ConditionGroupType[])$VALUES.clone();
    }

    public static ConditionGroupType valueOf(String value) {
        return Enum.valueOf(ConditionGroupType.class, value);
    }

    @NotNull
    public static EnumEntries<ConditionGroupType> getEntries() {
        return $ENTRIES;
    }

    static {
        ALL = new ConditionGroupType(1);
        ANY = new ConditionGroupType(2);
        NONE = new ConditionGroupType(3);
        $VALUES = conditionGroupTypeArray = new ConditionGroupType[]{ConditionGroupType.ALL, ConditionGroupType.ANY, ConditionGroupType.NONE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionGroupType$Companion;", "", "()V", "fromInt", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionGroupType;", "value", "", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nEventRuleGroups.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventRuleGroups.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionGroupType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,114:1\n1137#2,2:115\n*S KotlinDebug\n*F\n+ 1 EventRuleGroups.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionGroupType$Companion\n*L\n38#1:115,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ConditionGroupType fromInt(int value) {
            ConditionGroupType element$iv;
            block2: {
                ConditionGroupType[] $this$first$iv = ConditionGroupType.values();
                boolean $i$f$first = false;
                int n = $this$first$iv.length;
                for (int i = 0; i < n; ++i) {
                    ConditionGroupType it = element$iv = $this$first$iv[i];
                    boolean bl = false;
                    if (!(it.getValue() == value)) {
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

