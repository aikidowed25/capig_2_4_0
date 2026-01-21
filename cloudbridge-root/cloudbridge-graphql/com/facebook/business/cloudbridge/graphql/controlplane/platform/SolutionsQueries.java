/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.data.RoutesDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.SolutionVersionsDTO
 *  graphql.schema.DataFetcher
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.hub.graphql.data.RoutesDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.SolutionVersionsDTO;
import graphql.schema.DataFetcher;
import java.util.List;
import java.util.concurrent.CompletionStage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001BG\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\u00040\u0003\u00a2\u0006\u0002\u0010\nR#\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/SolutionsQueries;", "", "routesQuery", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/RoutesDTO;", "solutionVersionsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/data/SolutionVersionsDTO;", "combinedSolutionVersionsQuery", "", "(Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;)V", "getCombinedSolutionVersionsQuery", "()Lgraphql/schema/DataFetcher;", "getRoutesQuery", "getSolutionVersionsQuery", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class SolutionsQueries {
    @NotNull
    private final DataFetcher<CompletionStage<RoutesDTO>> routesQuery;
    @NotNull
    private final DataFetcher<CompletionStage<SolutionVersionsDTO>> solutionVersionsQuery;
    @NotNull
    private final DataFetcher<CompletionStage<List<SolutionVersionsDTO>>> combinedSolutionVersionsQuery;

    public SolutionsQueries(@NotNull DataFetcher<CompletionStage<RoutesDTO>> routesQuery, @NotNull DataFetcher<CompletionStage<SolutionVersionsDTO>> solutionVersionsQuery, @NotNull DataFetcher<CompletionStage<List<SolutionVersionsDTO>>> combinedSolutionVersionsQuery) {
        Intrinsics.checkNotNullParameter(routesQuery, (String)"routesQuery");
        Intrinsics.checkNotNullParameter(solutionVersionsQuery, (String)"solutionVersionsQuery");
        Intrinsics.checkNotNullParameter(combinedSolutionVersionsQuery, (String)"combinedSolutionVersionsQuery");
        this.routesQuery = routesQuery;
        this.solutionVersionsQuery = solutionVersionsQuery;
        this.combinedSolutionVersionsQuery = combinedSolutionVersionsQuery;
    }

    @NotNull
    public final DataFetcher<CompletionStage<RoutesDTO>> getRoutesQuery() {
        return this.routesQuery;
    }

    @NotNull
    public final DataFetcher<CompletionStage<SolutionVersionsDTO>> getSolutionVersionsQuery() {
        return this.solutionVersionsQuery;
    }

    @NotNull
    public final DataFetcher<CompletionStage<List<SolutionVersionsDTO>>> getCombinedSolutionVersionsQuery() {
        return this.combinedSolutionVersionsQuery;
    }
}

