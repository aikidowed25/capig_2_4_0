/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  kotlin.text.Regex
 *  org.apache.commons.codec.binary.Hex
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors;

import java.security.MessageDigest;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.apache.commons.codec.binary.Hex;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextHasher;", "", "()V", "hashIfNotHashed", "", "value", "hashValue", "isHashedValue", "", "Companion", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
public final class TextHasher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final Regex HASH_REGEX = new Regex("(^[A-Fa-f0-9]{64}|^[A-Fa-f0-9]{32})(,[A-Fa-f0-9]{64}|,[A-Fa-f0-9]{32})*$");

    @Inject
    public TextHasher() {
    }

    @NotNull
    public final String hashValue(@NotNull String value) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        String string = value;
        byte[] byArray = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
        String string2 = Hex.encodeHexString((byte[])digest.digest(byArray));
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"encodeHexString(...)");
        return string2;
    }

    public final boolean isHashedValue(@NotNull String value) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        return HASH_REGEX.matches((CharSequence)value);
    }

    @NotNull
    public final String hashIfNotHashed(@NotNull String value) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        return this.isHashedValue(value) ? value : this.hashValue(value);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextHasher$Companion;", "", "()V", "HASH_REGEX", "Lkotlin/text/Regex;", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

