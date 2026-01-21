/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.queue;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u001a\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"PUB_SUB_DELAY_THRESHOLD_MS", "", "PUB_SUB_ELEMENT_COUNT_THRESHOLD", "PUB_SUB_OPERATION_TIMEOUT_SEC", "PUB_SUB_QUEUE_POLLING_BATCH_SIZE", "", "PUB_SUB_REQUEST_BYTE_THRESHOLD", "PUB_SUB_SUBSCRIPTION_SUFFIX", "", "PUB_SUB_TOPIC_SUFFIX", "SQS_LONG_POLLING_WAIT_TIME_SEC", "SQS_OPERATION_TIMEOUT_SEC", "SQS_QUEUE_POLLING_BATCH_SIZE", "SQS_QUEUE_SUFFIX", "signals.cloudbridge.v2.libs.cb-queue.jar-java17"})
public final class QueueConstsKt {
    @NotNull
    public static final String PUB_SUB_TOPIC_SUFFIX = "-event-topic";
    @NotNull
    public static final String PUB_SUB_SUBSCRIPTION_SUFFIX = "-event-subscription";
    public static final long PUB_SUB_ELEMENT_COUNT_THRESHOLD = 10L;
    public static final long PUB_SUB_REQUEST_BYTE_THRESHOLD = 10240L;
    public static final long PUB_SUB_DELAY_THRESHOLD_MS = 50L;
    public static final long PUB_SUB_OPERATION_TIMEOUT_SEC = 30L;
    public static final int PUB_SUB_QUEUE_POLLING_BATCH_SIZE = 100;
    @NotNull
    public static final String SQS_QUEUE_SUFFIX = "-event-queue";
    public static final long SQS_OPERATION_TIMEOUT_SEC = 30L;
    public static final int SQS_QUEUE_POLLING_BATCH_SIZE = 10;
    public static final int SQS_LONG_POLLING_WAIT_TIME_SEC = 20;
}

