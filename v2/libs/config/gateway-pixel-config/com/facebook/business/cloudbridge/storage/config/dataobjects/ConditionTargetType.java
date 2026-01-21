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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionTargetType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "BUTTON", "PAGE", "JS_VARIABLE", "EVENT", "ELEMENT", "Companion", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class ConditionTargetType
extends Enum<ConditionTargetType> {
    @NotNull
    public static final Companion Companion;
    private final int value;
    public static final /* enum */ ConditionTargetType BUTTON;
    public static final /* enum */ ConditionTargetType PAGE;
    public static final /* enum */ ConditionTargetType JS_VARIABLE;
    public static final /* enum */ ConditionTargetType EVENT;
    public static final /* enum */ ConditionTargetType ELEMENT;
    private static final /* synthetic */ ConditionTargetType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private ConditionTargetType(int value) {
        this.value = value;
    }

    public final int getValue() {
        return this.value;
    }

    public static ConditionTargetType[] values() {
        return (ConditionTargetType[])$VALUES.clone();
    }

    public static ConditionTargetType valueOf(String value) {
        return Enum.valueOf(ConditionTargetType.class, value);
    }

    @NotNull
    public static EnumEntries<ConditionTargetType> getEntries() {
        return $ENTRIES;
    }

    static {
        BUTTON = new ConditionTargetType(1);
        PAGE = new ConditionTargetType(2);
        JS_VARIABLE = new ConditionTargetType(3);
        EVENT = new ConditionTargetType(4);
        ELEMENT = new ConditionTargetType(5);
        $VALUES = conditionTargetTypeArray = new ConditionTargetType[]{ConditionTargetType.BUTTON, ConditionTargetType.PAGE, ConditionTargetType.JS_VARIABLE, ConditionTargetType.EVENT, ConditionTargetType.ELEMENT};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionTargetType$Companion;", "", "()V", "fromInt", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionTargetType;", "value", "", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nEventRuleGroups.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventRuleGroups.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionTargetType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,114:1\n1137#2,2:115\n*S KotlinDebug\n*F\n+ 1 EventRuleGroups.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionTargetType$Companion\n*L\n90#1:115,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ConditionTargetType fromInt(int value) {
            ConditionTargetType element$iv;
            block2: {
                ConditionTargetType[] $this$first$iv = ConditionTargetType.values();
                boolean $i$f$first = false;
                int n = $this$first$iv.length;
                for (int i = 0; i < n; ++i) {
                    ConditionTargetType it = element$iv = $this$first$iv[i];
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

