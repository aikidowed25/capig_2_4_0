/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  graphql.GraphQLError
 *  graphql.execution.DataFetcherExceptionHandler
 *  graphql.execution.DataFetcherExceptionHandlerParameters
 *  graphql.execution.DataFetcherExceptionHandlerResult
 *  graphql.execution.ResultPath
 *  graphql.language.SourceLocation
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.commons.web.error;

import com.facebook.business.cloudbridge.commons.web.error.CloudBridgeGraphQLError;
import com.facebook.business.cloudbridge.commons.web.error.CloudBridgeGraphQLExceptionHandlerKt;
import com.facebook.business.cloudbridge.commons.web.error.GraphQLErrorMessage;
import com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException;
import com.facebook.business.cloudbridge.commons.web.error.NotAuthorizedSGException;
import com.facebook.business.cloudbridge.commons.web.error.SGException;
import graphql.GraphQLError;
import graphql.execution.DataFetcherExceptionHandler;
import graphql.execution.DataFetcherExceptionHandlerParameters;
import graphql.execution.DataFetcherExceptionHandlerResult;
import graphql.execution.ResultPath;
import graphql.language.SourceLocation;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/error/CloudBridgeGraphQLExceptionHandler;", "Lgraphql/execution/DataFetcherExceptionHandler;", "()V", "genericErrorMessage", "", "mutationErrorMessageMap", "", "handleException", "Ljava/util/concurrent/CompletableFuture;", "Lgraphql/execution/DataFetcherExceptionHandlerResult;", "handlerParameters", "Lgraphql/execution/DataFetcherExceptionHandlerParameters;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class CloudBridgeGraphQLExceptionHandler
implements DataFetcherExceptionHandler {
    @NotNull
    private final Map<String, String> mutationErrorMessageMap = GraphQLErrorMessage.INSTANCE.getMutationErrorMessageMap();
    @NotNull
    private final String genericErrorMessage;

    public CloudBridgeGraphQLExceptionHandler() {
        this.genericErrorMessage = "Something went wrong, please try again later.";
    }

    @NotNull
    public CompletableFuture<DataFetcherExceptionHandlerResult> handleException(@Nullable DataFetcherExceptionHandlerParameters handlerParameters) {
        Ref.ObjectRef exception = new Ref.ObjectRef();
        DataFetcherExceptionHandlerParameters dataFetcherExceptionHandlerParameters = handlerParameters;
        Intrinsics.checkNotNull((Object)dataFetcherExceptionHandlerParameters);
        Throwable throwable = dataFetcherExceptionHandlerParameters.getException();
        Intrinsics.checkNotNullExpressionValue((Object)throwable, (String)"getException(...)");
        exception.element = throwable;
        SourceLocation sourceLocation = handlerParameters.getSourceLocation();
        ResultPath path = handlerParameters.getPath();
        if (exception.element instanceof CompletionException && ((Throwable)exception.element).getCause() != null) {
            Throwable throwable2 = ((Throwable)exception.element).getCause();
            Intrinsics.checkNotNull((Object)throwable2);
            exception.element = throwable2;
        }
        if (!(exception.element instanceof SGException)) {
            String string = ((Throwable)exception.element).getMessage();
            boolean bl = string != null ? StringsKt.contains$default((CharSequence)string, (CharSequence)"Could not find user with given ID", (boolean)false, (int)2, null) : false;
            if (bl) {
                CloudBridgeGraphQLExceptionHandlerKt.access$getLogger$p().warn((Function0)new Function0<Object>((Ref.ObjectRef<Throwable>)exception){
                    final /* synthetic */ Ref.ObjectRef<Throwable> $exception;
                    {
                        this.$exception = $exception;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Authentication failed - user not found: " + ((Throwable)this.$exception.element).getMessage();
                    }
                });
                exception.element = new NotAuthorizedSGException("auth failed", (Throwable)exception.element);
            } else {
                CloudBridgeGraphQLExceptionHandlerKt.access$getLogger$p().error((Throwable)exception.element, (Function0)new Function0<Object>((Ref.ObjectRef<Throwable>)exception){
                    final /* synthetic */ Ref.ObjectRef<Throwable> $exception;
                    {
                        this.$exception = $exception;
                        super(0);
                    }

                    public final Object invoke() {
                        return "GraphQL query failed with unknown exception - " + ((Throwable)this.$exception.element).getMessage();
                    }
                });
                String string2 = this.mutationErrorMessageMap.get(handlerParameters.getDataFetchingEnvironment().getField().getName());
                if (string2 == null) {
                    string2 = this.genericErrorMessage;
                }
                String errorMessage = string2;
                exception.element = new InternalServerSGException(errorMessage, (Throwable)exception.element);
            }
        } else {
            CloudBridgeGraphQLExceptionHandlerKt.access$getLogger$p().debug((Function0)new Function0<Object>((Ref.ObjectRef<Throwable>)exception){
                final /* synthetic */ Ref.ObjectRef<Throwable> $exception;
                {
                    this.$exception = $exception;
                    super(0);
                }

                public final Object invoke() {
                    return "GraphQL query failed with" + ((Throwable)this.$exception.element).getMessage();
                }
            });
        }
        Intrinsics.checkNotNull((Object)path);
        Throwable throwable3 = (Throwable)exception.element;
        Intrinsics.checkNotNull((Object)sourceLocation);
        CloudBridgeGraphQLError error = new CloudBridgeGraphQLError(path, throwable3, sourceLocation);
        DataFetcherExceptionHandlerResult result = DataFetcherExceptionHandlerResult.newResult().error((GraphQLError)error).build();
        CompletableFuture<DataFetcherExceptionHandlerResult> completableFuture = CompletableFuture.completedFuture(result);
        Intrinsics.checkNotNullExpressionValue(completableFuture, (String)"completedFuture(...)");
        return completableFuture;
    }
}

