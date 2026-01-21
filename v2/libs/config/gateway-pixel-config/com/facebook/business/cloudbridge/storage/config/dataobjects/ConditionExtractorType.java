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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionExtractorType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "URL", "TOKENIZED_TEXT_V1", "TOKENIZED_TEXT_V2", "TEXT", "CLASS_NAME", "ELEMENT_ID", "EVENT_NAME", "DESTINATION_URL", "DOMAIN", "PAGE_TITLE", "IMAGE_URL", "Companion", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class ConditionExtractorType
extends Enum<ConditionExtractorType> {
    @NotNull
    public static final Companion Companion;
    private final int value;
    public static final /* enum */ ConditionExtractorType URL;
    public static final /* enum */ ConditionExtractorType TOKENIZED_TEXT_V1;
    public static final /* enum */ ConditionExtractorType TOKENIZED_TEXT_V2;
    public static final /* enum */ ConditionExtractorType TEXT;
    public static final /* enum */ ConditionExtractorType CLASS_NAME;
    public static final /* enum */ ConditionExtractorType ELEMENT_ID;
    public static final /* enum */ ConditionExtractorType EVENT_NAME;
    public static final /* enum */ ConditionExtractorType DESTINATION_URL;
    public static final /* enum */ ConditionExtractorType DOMAIN;
    public static final /* enum */ ConditionExtractorType PAGE_TITLE;
    public static final /* enum */ ConditionExtractorType IMAGE_URL;
    private static final /* synthetic */ ConditionExtractorType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private ConditionExtractorType(int value) {
        this.value = value;
    }

    public final int getValue() {
        return this.value;
    }

    public static ConditionExtractorType[] values() {
        return (ConditionExtractorType[])$VALUES.clone();
    }

    public static ConditionExtractorType valueOf(String value) {
        return Enum.valueOf(ConditionExtractorType.class, value);
    }

    @NotNull
    public static EnumEntries<ConditionExtractorType> getEntries() {
        return $ENTRIES;
    }

    static {
        URL = new ConditionExtractorType(1);
        TOKENIZED_TEXT_V1 = new ConditionExtractorType(2);
        TOKENIZED_TEXT_V2 = new ConditionExtractorType(3);
        TEXT = new ConditionExtractorType(4);
        CLASS_NAME = new ConditionExtractorType(5);
        ELEMENT_ID = new ConditionExtractorType(6);
        EVENT_NAME = new ConditionExtractorType(7);
        DESTINATION_URL = new ConditionExtractorType(8);
        DOMAIN = new ConditionExtractorType(9);
        PAGE_TITLE = new ConditionExtractorType(10);
        IMAGE_URL = new ConditionExtractorType(11);
        $VALUES = conditionExtractorTypeArray = new ConditionExtractorType[]{ConditionExtractorType.URL, ConditionExtractorType.TOKENIZED_TEXT_V1, ConditionExtractorType.TOKENIZED_TEXT_V2, ConditionExtractorType.TEXT, ConditionExtractorType.CLASS_NAME, ConditionExtractorType.ELEMENT_ID, ConditionExtractorType.EVENT_NAME, ConditionExtractorType.DESTINATION_URL, ConditionExtractorType.DOMAIN, ConditionExtractorType.PAGE_TITLE, ConditionExtractorType.IMAGE_URL};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionExtractorType$Companion;", "", "()V", "fromInt", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionExtractorType;", "value", "", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nEventRuleGroups.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventRuleGroups.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionExtractorType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,114:1\n1137#2,2:115\n*S KotlinDebug\n*F\n+ 1 EventRuleGroups.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionExtractorType$Companion\n*L\n67#1:115,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ConditionExtractorType fromInt(int value) {
            ConditionExtractorType element$iv;
            block2: {
                ConditionExtractorType[] $this$first$iv = ConditionExtractorType.values();
                boolean $i$f$first = false;
                int n = $this$first$iv.length;
                for (int i = 0; i < n; ++i) {
                    ConditionExtractorType it = element$iv = $this$first$iv[i];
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

