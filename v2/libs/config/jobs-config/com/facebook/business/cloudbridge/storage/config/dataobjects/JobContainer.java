/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobContainer;", "", "value", "", "deploymentName", "entryPoint", "", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDeploymentName", "()Ljava/lang/String;", "getEntryPoint", "()Ljava/util/List;", "getValue", "CAPIG", "HUB", "SWAKOPS", "NOOLM_UPDATER", "RECOVERY", "signals.cloudbridge.v2.libs.config.jobs-config.jar-java17"})
public final class JobContainer
extends Enum<JobContainer> {
    @NotNull
    private final String value;
    @NotNull
    private final String deploymentName;
    @NotNull
    private final List<String> entryPoint;
    public static final /* enum */ JobContainer CAPIG;
    public static final /* enum */ JobContainer HUB;
    public static final /* enum */ JobContainer SWAKOPS;
    public static final /* enum */ JobContainer NOOLM_UPDATER;
    public static final /* enum */ JobContainer RECOVERY;
    private static final /* synthetic */ JobContainer[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private JobContainer(String value, String deploymentName, List<String> entryPoint) {
        this.value = value;
        this.deploymentName = deploymentName;
        this.entryPoint = entryPoint;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final String getDeploymentName() {
        return this.deploymentName;
    }

    @NotNull
    public final List<String> getEntryPoint() {
        return this.entryPoint;
    }

    public static JobContainer[] values() {
        return (JobContainer[])$VALUES.clone();
    }

    public static JobContainer valueOf(String value) {
        return Enum.valueOf(JobContainer.class, value);
    }

    @NotNull
    public static EnumEntries<JobContainer> getEntries() {
        return $ENTRIES;
    }

    static {
        Object[] objectArray = new String[]{"sh", "-c", "cd /app/libs && java -cp @/app/classpath com.facebook.business.cloudbridge.capig.jobs.CapigJobsMainKt"};
        CAPIG = new JobContainer("capig", "capig", CollectionsKt.listOf((Object[])objectArray));
        objectArray = new String[]{"sh", "-c", "cd /app/libs && java -cp @/app/classpath com.facebook.business.cloudbridge.hub.jobs.ControlPlaneJobsMainKt"};
        HUB = new JobContainer("hub", "hub", CollectionsKt.listOf((Object[])objectArray));
        SWAKOPS = new JobContainer("swakops", "hub", CollectionsKt.emptyList());
        objectArray = new String[]{"python", "scripts/noolm-update.py"};
        NOOLM_UPDATER = new JobContainer("swakops", "hub", CollectionsKt.listOf((Object[])objectArray));
        objectArray = new String[]{"python", "scripts/capig-recovery.py"};
        RECOVERY = new JobContainer("swakops", "hub", CollectionsKt.listOf((Object[])objectArray));
        $VALUES = jobContainerArray = new JobContainer[]{JobContainer.CAPIG, JobContainer.HUB, JobContainer.SWAKOPS, JobContainer.NOOLM_UPDATER, JobContainer.RECOVERY};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

