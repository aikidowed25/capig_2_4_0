/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  graphql.GraphQLError
 *  graphql.GraphqlErrorBuilder
 *  graphql.execution.DataFetcherResult
 *  graphql.schema.DataFetchingEnvironment
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.graphql.controlplane.auth;

import com.facebook.business.cloudbridge.graphql.controlplane.auth.AuthErrorHandlerKt;
import com.facebook.business.cloudbridge.graphql.controlplane.auth.DefaultValueProvider;
import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\nj\u0002`\u000bH\u0002J$\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthErrorHandler;", "", "defaultValueProvider", "Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/DefaultValueProvider;", "(Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/DefaultValueProvider;)V", "createErrorResponse", "Lgraphql/execution/DataFetcherResult;", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "handleAuthFailure", "throwOnFailure", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class AuthErrorHandler {
    @NotNull
    private final DefaultValueProvider defaultValueProvider;

    public AuthErrorHandler(@NotNull DefaultValueProvider defaultValueProvider) {
        Intrinsics.checkNotNullParameter((Object)defaultValueProvider, (String)"defaultValueProvider");
        this.defaultValueProvider = defaultValueProvider;
    }

    @Nullable
    public final Object handleAuthFailure(@NotNull DataFetchingEnvironment environment, @NotNull Exception exception, boolean throwOnFailure) {
        Intrinsics.checkNotNullParameter((Object)environment, (String)"environment");
        Intrinsics.checkNotNullParameter((Object)exception, (String)"exception");
        if (throwOnFailure) {
            throw exception;
        }
        return this.createErrorResponse(environment, exception);
    }

    private final DataFetcherResult<Object> createErrorResponse(DataFetchingEnvironment environment, Exception exception) {
        Throwable throwable;
        if (exception instanceof CompletionException && exception.getCause() != null) {
            Throwable throwable2 = exception.getCause();
            throwable = throwable2;
            Intrinsics.checkNotNull((Object)throwable2);
        } else {
            throwable = exception;
        }
        Throwable actualException = throwable;
        AuthErrorHandlerKt.access$getLogger$p().warn("Authorization failed for field " + environment.getField().getName() + ": " + actualException.getMessage());
        GraphQLError graphQLError = GraphqlErrorBuilder.newError().message("Access denied: " + actualException.getMessage(), new Object[0]).path(environment.getExecutionStepInfo().getPath()).location(environment.getField().getSourceLocation()).build();
        Intrinsics.checkNotNullExpressionValue((Object)graphQLError, (String)"build(...)");
        GraphQLError error = graphQLError;
        DataFetcherResult dataFetcherResult = DataFetcherResult.newResult().data(this.defaultValueProvider.getDefaultValue(environment)).error(error).build();
        Intrinsics.checkNotNullExpressionValue((Object)dataFetcherResult, (String)"build(...)");
        return dataFetcherResult;
    }
}

