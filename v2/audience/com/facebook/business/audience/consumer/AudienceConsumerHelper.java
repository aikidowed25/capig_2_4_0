/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.ArraysKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer;

import com.facebook.business.audience.consumer.AudienceConsumerHelper;
import java.security.MessageDigest;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\f\u0010\b\u001a\u00020\u0007*\u00020\tH\u0002\u00a8\u0006\n"}, d2={"Lcom/facebook/business/audience/consumer/AudienceConsumerHelper;", "", "()V", "encodeSingleIdentifier", "", "key", "isHashed", "", "isHexDigit", "", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceConsumerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceConsumerHelper.kt\ncom/facebook/business/audience/consumer/AudienceConsumerHelper\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,22:1\n1069#2,2:23\n*S KotlinDebug\n*F\n+ 1 AudienceConsumerHelper.kt\ncom/facebook/business/audience/consumer/AudienceConsumerHelper\n*L\n15#1:23,2\n*E\n"})
public final class AudienceConsumerHelper {
    @Inject
    public AudienceConsumerHelper() {
    }

    @NotNull
    public final String encodeSingleIdentifier(@Nullable String key) {
        if (key == null || this.isHashed(key)) {
            String string = key;
            if (string == null) {
                string = "";
            }
            return string;
        }
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        String string = key;
        byte[] byArray = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
        byte[] byArray2 = md.digest(byArray);
        Intrinsics.checkNotNullExpressionValue((Object)byArray2, (String)"digest(...)");
        return ArraysKt.joinToString$default((byte[])byArray2, (CharSequence)"", null, null, (int)0, null, (Function1)encodeSingleIdentifier.1.INSTANCE, (int)30, null);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isHashed(String key) {
        if (key.length() != 64) return false;
        CharSequence $this$all$iv = key;
        boolean $i$f$all = false;
        int n = 0;
        while (n < $this$all$iv.length()) {
            char element$iv;
            char it = element$iv = $this$all$iv.charAt(n);
            boolean bl = false;
            if (!this.isHexDigit(it)) {
                return false;
            }
            ++n;
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isHexDigit(char $this$isHexDigit) {
        boolean bl;
        boolean bl2;
        if ('0' <= $this$isHexDigit) {
            if ($this$isHexDigit < ':') {
                return true;
            }
            bl2 = false;
        } else {
            bl2 = false;
        }
        if (bl2) return true;
        if ('a' <= $this$isHexDigit) {
            if ($this$isHexDigit < 'g') {
                return true;
            }
            bl = false;
        } else {
            bl = false;
        }
        if (bl) return true;
        if ('A' > $this$isHexDigit) return false;
        if ($this$isHexDigit >= 'G') return false;
        return true;
    }
}

