/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CreationSourcePlatform;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "META_CREATION_SOURCE", "EST_FROM_SIGNALS_GATEWAY_SOURCE", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class CreationSourcePlatform
extends Enum<CreationSourcePlatform> {
    @NotNull
    private final String value;
    public static final /* enum */ CreationSourcePlatform META_CREATION_SOURCE = new CreationSourcePlatform("META");
    public static final /* enum */ CreationSourcePlatform EST_FROM_SIGNALS_GATEWAY_SOURCE = new CreationSourcePlatform("EST_FROM_SGW");
    private static final /* synthetic */ CreationSourcePlatform[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private CreationSourcePlatform(String value) {
        this.value = value;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public static CreationSourcePlatform[] values() {
        return (CreationSourcePlatform[])$VALUES.clone();
    }

    public static CreationSourcePlatform valueOf(String value) {
        return Enum.valueOf(CreationSourcePlatform.class, value);
    }

    @NotNull
    public static EnumEntries<CreationSourcePlatform> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = creationSourcePlatformArray = new CreationSourcePlatform[]{CreationSourcePlatform.META_CREATION_SOURCE, CreationSourcePlatform.EST_FROM_SIGNALS_GATEWAY_SOURCE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

