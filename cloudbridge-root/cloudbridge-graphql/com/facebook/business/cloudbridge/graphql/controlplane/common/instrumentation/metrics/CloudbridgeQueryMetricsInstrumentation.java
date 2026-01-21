/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  graphql.ExecutionResult
 *  graphql.execution.instrumentation.InstrumentationContext
 *  graphql.execution.instrumentation.InstrumentationState
 *  graphql.execution.instrumentation.SimpleInstrumentationContext
 *  graphql.execution.instrumentation.SimplePerformantInstrumentation
 *  graphql.execution.instrumentation.parameters.InstrumentationExecuteOperationParameters
 *  graphql.execution.instrumentation.parameters.InstrumentationFieldParameters
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.graphql.controlplane.common.instrumentation.metrics;

import com.facebook.business.cloudbridge.graphql.controlplane.common.instrumentation.metrics.CloudbridgeQueryMetricsInstrumentationContext;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import graphql.ExecutionResult;
import graphql.execution.instrumentation.InstrumentationContext;
import graphql.execution.instrumentation.InstrumentationState;
import graphql.execution.instrumentation.SimpleInstrumentationContext;
import graphql.execution.instrumentation.SimplePerformantInstrumentation;
import graphql.execution.instrumentation.parameters.InstrumentationExecuteOperationParameters;
import graphql.execution.instrumentation.parameters.InstrumentationFieldParameters;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0006\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/common/instrumentation/metrics/CloudbridgeQueryMetricsInstrumentation;", "Lgraphql/execution/instrumentation/SimplePerformantInstrumentation;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "beginExecuteOperation", "Lgraphql/execution/instrumentation/InstrumentationContext;", "Lgraphql/ExecutionResult;", "parameters", "Lgraphql/execution/instrumentation/parameters/InstrumentationExecuteOperationParameters;", "state", "Lgraphql/execution/instrumentation/InstrumentationState;", "beginFieldExecution", "", "Lgraphql/execution/instrumentation/parameters/InstrumentationFieldParameters;", "getInstrumentationContext", "T", "tracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class CloudbridgeQueryMetricsInstrumentation
extends SimplePerformantInstrumentation {
    @NotNull
    private final CloudbridgeMetrics metrics;

    @Inject
    public CloudbridgeQueryMetricsInstrumentation(@NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.metrics = metrics;
    }

    @NotNull
    public InstrumentationContext<ExecutionResult> beginExecuteOperation(@Nullable InstrumentationExecuteOperationParameters parameters, @Nullable InstrumentationState state) {
        String string;
        InstrumentationExecuteOperationParameters instrumentationExecuteOperationParameters = parameters;
        if ((instrumentationExecuteOperationParameters != null && (instrumentationExecuteOperationParameters = instrumentationExecuteOperationParameters.getExecutionContext()) != null && (instrumentationExecuteOperationParameters = instrumentationExecuteOperationParameters.getOperationDefinition()) != null ? instrumentationExecuteOperationParameters.getName() : (string = null)) == null) {
            string = "unnamed";
        }
        String queryName = string;
        CloudbridgeMetricsTracker tracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)("graphql_query_" + queryName), (boolean)false, (int)2, null);
        return this.getInstrumentationContext(tracker);
    }

    @NotNull
    public InstrumentationContext<Object> beginFieldExecution(@Nullable InstrumentationFieldParameters parameters, @Nullable InstrumentationState state) {
        InstrumentationFieldParameters instrumentationFieldParameters = parameters;
        String fieldName = instrumentationFieldParameters != null && (instrumentationFieldParameters = instrumentationFieldParameters.getField()) != null ? instrumentationFieldParameters.getName() : null;
        CloudbridgeMetricsTracker tracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)("graphql_field_" + fieldName), (boolean)false, (int)2, null);
        return this.getInstrumentationContext(tracker);
    }

    private final <T> InstrumentationContext<T> getInstrumentationContext(CloudbridgeMetricsTracker tracker) {
        InstrumentationContext instrumentationContext;
        if (((Boolean)tracker.isEnabled().invoke()).booleanValue()) {
            instrumentationContext = new CloudbridgeQueryMetricsInstrumentationContext(tracker);
        } else {
            InstrumentationContext instrumentationContext2 = SimpleInstrumentationContext.noOp();
            Intrinsics.checkNotNull((Object)instrumentationContext2);
            instrumentationContext = instrumentationContext2;
        }
        return instrumentationContext;
    }
}

