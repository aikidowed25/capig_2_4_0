/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function1
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextNormalizer;", "", "operation", "Lkotlin/Function1;", "", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "getOperation", "()Lkotlin/jvm/functions/Function1;", "TRIM", "TO_LOWERCASE", "REMOVE_LEADING_ZEROS", "RETAIN_ALPHABETIC", "RETAIN_NUMERIC", "STANDARDIZE_ZIP_CODE", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
public final class TextNormalizer
extends Enum<TextNormalizer> {
    @NotNull
    private final Function1<String, String> operation;
    public static final /* enum */ TextNormalizer TRIM = new TextNormalizer((Function1<? super String, String>)((Function1)1.INSTANCE));
    public static final /* enum */ TextNormalizer TO_LOWERCASE = new TextNormalizer((Function1<? super String, String>)((Function1)2.INSTANCE));
    public static final /* enum */ TextNormalizer REMOVE_LEADING_ZEROS = new TextNormalizer((Function1<? super String, String>)((Function1)3.INSTANCE));
    public static final /* enum */ TextNormalizer RETAIN_ALPHABETIC = new TextNormalizer((Function1<? super String, String>)((Function1)4.INSTANCE));
    public static final /* enum */ TextNormalizer RETAIN_NUMERIC = new TextNormalizer((Function1<? super String, String>)((Function1)5.INSTANCE));
    public static final /* enum */ TextNormalizer STANDARDIZE_ZIP_CODE = new TextNormalizer((Function1<? super String, String>)((Function1)6.INSTANCE));
    private static final /* synthetic */ TextNormalizer[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private TextNormalizer(Function1<? super String, String> operation) {
        this.operation = operation;
    }

    @NotNull
    public final Function1<String, String> getOperation() {
        return this.operation;
    }

    public static TextNormalizer[] values() {
        return (TextNormalizer[])$VALUES.clone();
    }

    public static TextNormalizer valueOf(String value) {
        return Enum.valueOf(TextNormalizer.class, value);
    }

    @NotNull
    public static EnumEntries<TextNormalizer> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = textNormalizerArray = new TextNormalizer[]{TextNormalizer.TRIM, TextNormalizer.TO_LOWERCASE, TextNormalizer.REMOVE_LEADING_ZEROS, TextNormalizer.RETAIN_ALPHABETIC, TextNormalizer.RETAIN_NUMERIC, TextNormalizer.STANDARDIZE_ZIP_CODE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

