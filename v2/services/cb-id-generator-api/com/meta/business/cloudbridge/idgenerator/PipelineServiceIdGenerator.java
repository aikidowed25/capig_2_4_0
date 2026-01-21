/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.meta.business.cloudbridge.idgenerator;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&\u00a8\u0006\t"}, d2={"Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;", "", "generateIdForDataDestination", "", "generateIdForDataSource", "generateIdForEventMapping", "generateIdForPipeline", "generateIdForProcessorConfig", "generateLongIdForDataSource", "signals.cloudbridge.v2.services.cb-id-generator-api.jar-java17"})
public interface PipelineServiceIdGenerator {
    @NotNull
    public String generateIdForDataSource();

    @NotNull
    public String generateLongIdForDataSource();

    @NotNull
    public String generateIdForPipeline();

    @NotNull
    public String generateIdForDataDestination();

    @NotNull
    public String generateIdForProcessorConfig();

    @NotNull
    public String generateIdForEventMapping();
}

