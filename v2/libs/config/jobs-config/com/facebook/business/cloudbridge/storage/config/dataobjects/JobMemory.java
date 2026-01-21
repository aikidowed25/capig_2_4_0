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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobMemory;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "HALF_GB", "ONE_GB", "TWO_GB", "THREE_GB", "FOUR_GB", "FIVE_GB", "SIX_GB", "SEVEN_GB", "EIGHT_GB", "signals.cloudbridge.v2.libs.config.jobs-config.jar-java17"})
public final class JobMemory
extends Enum<JobMemory> {
    private final int value;
    public static final /* enum */ JobMemory HALF_GB = new JobMemory(512);
    public static final /* enum */ JobMemory ONE_GB = new JobMemory(1024);
    public static final /* enum */ JobMemory TWO_GB = new JobMemory(2048);
    public static final /* enum */ JobMemory THREE_GB = new JobMemory(3072);
    public static final /* enum */ JobMemory FOUR_GB = new JobMemory(4096);
    public static final /* enum */ JobMemory FIVE_GB = new JobMemory(5120);
    public static final /* enum */ JobMemory SIX_GB = new JobMemory(6144);
    public static final /* enum */ JobMemory SEVEN_GB = new JobMemory(7168);
    public static final /* enum */ JobMemory EIGHT_GB = new JobMemory(8192);
    private static final /* synthetic */ JobMemory[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private JobMemory(int value) {
        this.value = value;
    }

    public final int getValue() {
        return this.value;
    }

    public static JobMemory[] values() {
        return (JobMemory[])$VALUES.clone();
    }

    public static JobMemory valueOf(String value) {
        return Enum.valueOf(JobMemory.class, value);
    }

    @NotNull
    public static EnumEntries<JobMemory> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = jobMemoryArray = new JobMemory[]{JobMemory.HALF_GB, JobMemory.ONE_GB, JobMemory.TWO_GB, JobMemory.THREE_GB, JobMemory.FOUR_GB, JobMemory.FIVE_GB, JobMemory.SIX_GB, JobMemory.SEVEN_GB, JobMemory.EIGHT_GB};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

