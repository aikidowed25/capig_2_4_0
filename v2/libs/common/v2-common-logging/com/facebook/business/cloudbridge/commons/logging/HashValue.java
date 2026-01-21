/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.logging;

import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016R\u001c\u0010\u0003\u001a\u00028\u0000X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/commons/logging/HashValue;", "T", "", "value", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "setValue", "Ljava/lang/Object;", "toString", "", "signals.cloudbridge.v2.libs.common.v2-common-logging.jar-java17"})
@SourceDebugExtension(value={"SMAP\nHashValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HashValue.kt\ncom/facebook/business/cloudbridge/commons/logging/HashValue\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,13:1\n12771#2,3:14\n*S KotlinDebug\n*F\n+ 1 HashValue.kt\ncom/facebook/business/cloudbridge/commons/logging/HashValue\n*L\n7#1:14,3\n*E\n"})
public final class HashValue<T> {
    private T value;

    public HashValue(T value) {
        this.value = value;
    }

    public final T getValue() {
        return this.value;
    }

    public final void setValue(T t) {
        this.value = t;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public String toString() {
        void $this$fold$iv;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        String string = String.valueOf(this.value);
        byte[] byArray = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
        byte[] byArray2 = messageDigest.digest(byArray);
        Intrinsics.checkNotNullExpressionValue((Object)byArray2, (String)"digest(...)");
        byte[] byArray3 = byArray2;
        String initial$iv = "";
        boolean $i$f$fold = false;
        Object accumulator$iv = initial$iv;
        int n = ((void)$this$fold$iv).length;
        for (int i = 0; i < n; ++i) {
            void segment;
            void element$iv;
            void var8_8 = element$iv = $this$fold$iv[i];
            String str = accumulator$iv;
            boolean bl = false;
            String string2 = "%02x";
            Object[] objectArray = new Object[]{(byte)segment};
            String string3 = String.format(string2, Arrays.copyOf(objectArray, objectArray.length));
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"format(...)");
            accumulator$iv = str + string3;
        }
        return accumulator$iv;
    }
}

