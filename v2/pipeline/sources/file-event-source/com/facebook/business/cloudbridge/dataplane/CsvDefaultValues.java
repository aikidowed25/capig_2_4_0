/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  kotlin.Metadata
 *  kotlin.text.Regex
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0010\u001a\u00020\u0011R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/CsvDefaultValues;", "", "()V", "actionSource", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ActionSource;", "getActionSource", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/ActionSource;", "currency", "", "customDataPrefix", "epochTimeRegex", "Lkotlin/text/Regex;", "getEpochTimeRegex", "()Lkotlin/text/Regex;", "originalEventDataPrefix", "value", "eventTime", "", "signals.cloudbridge.v2.pipeline.sources.file-event-source.jar-java17"})
public final class CsvDefaultValues {
    @NotNull
    public static final CsvDefaultValues INSTANCE = new CsvDefaultValues();
    @NotNull
    private static final Regex epochTimeRegex = new Regex("^[1-9]\\d{8,12}$");
    @NotNull
    private static final ActionSource actionSource = ActionSource.PHYSICAL_STORE;
    @NotNull
    public static final String value = "0.0";
    @NotNull
    public static final String currency = "USD";
    @NotNull
    public static final String customDataPrefix = "custom_data.";
    @NotNull
    public static final String originalEventDataPrefix = "original_event_data.";

    private CsvDefaultValues() {
    }

    @NotNull
    public final Regex getEpochTimeRegex() {
        return epochTimeRegex;
    }

    @NotNull
    public final ActionSource getActionSource() {
        return actionSource;
    }

    public final long eventTime() {
        return Instant.now().getEpochSecond();
    }
}

