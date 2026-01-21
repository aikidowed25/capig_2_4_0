/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.random.Random
 *  org.jetbrains.annotations.NotNull
 */
package com.meta.business.cloudbridge.idgenerator.impl;

import com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016\u00a8\u0006\r"}, d2={"Lcom/meta/business/cloudbridge/idgenerator/impl/PipelineServiceIdGeneratorImpl;", "Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;", "()V", "generateID", "", "type", "generateIdForDataDestination", "generateIdForDataSource", "generateIdForEventMapping", "generateIdForPipeline", "generateIdForProcessorConfig", "generateLongIdForDataSource", "Constants", "signals.cloudbridge.v2.libs.cb-id-generator.jar-java17"})
public final class PipelineServiceIdGeneratorImpl
implements PipelineServiceIdGenerator {
    @NotNull
    public static final Constants Constants = new Constants(null);
    @NotNull
    public static final String SIGNALS_GATEWAY = "sg";
    @NotNull
    public static final String VERSION = "v1";
    @NotNull
    public static final String DATA_SOURCE = "ds";
    @NotNull
    public static final String PIPELINE = "pl";
    @NotNull
    public static final String DATA_DESTINATION = "dd";
    @NotNull
    public static final String PROCESSOR_CONFIG = "pc";
    @NotNull
    public static final String EVENT_MAPPING = "em";
    @NotNull
    public static final String SEPARATOR = "_";

    @Inject
    public PipelineServiceIdGeneratorImpl() {
    }

    @NotNull
    public String generateIdForDataSource() {
        return this.generateID(DATA_SOURCE);
    }

    @NotNull
    public String generateLongIdForDataSource() {
        long minID = (long)Math.pow(2.0, 43.0);
        long maxID = 0x7FFFFFFFFFFFFFFEL;
        return String.valueOf(Random.Default.nextLong(minID, maxID));
    }

    @NotNull
    public String generateIdForPipeline() {
        return this.generateID(PIPELINE);
    }

    @NotNull
    public String generateIdForDataDestination() {
        return this.generateID(DATA_DESTINATION);
    }

    @NotNull
    public String generateIdForProcessorConfig() {
        return this.generateID(PROCESSOR_CONFIG);
    }

    @NotNull
    public String generateIdForEventMapping() {
        return this.generateID(EVENT_MAPPING);
    }

    private final String generateID(String type) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        String uuid = string;
        return "sg_v1_" + type + SEPARATOR + uuid;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/meta/business/cloudbridge/idgenerator/impl/PipelineServiceIdGeneratorImpl$Constants;", "", "()V", "DATA_DESTINATION", "", "DATA_SOURCE", "EVENT_MAPPING", "PIPELINE", "PROCESSOR_CONFIG", "SEPARATOR", "SIGNALS_GATEWAY", "VERSION", "signals.cloudbridge.v2.libs.cb-id-generator.jar-java17"})
    public static final class Constants {
        private Constants() {
        }

        public /* synthetic */ Constants(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

