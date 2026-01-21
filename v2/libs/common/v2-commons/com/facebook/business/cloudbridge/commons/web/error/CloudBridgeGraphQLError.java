/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  graphql.ErrorType
 *  graphql.GraphQLError
 *  graphql.execution.ResultPath
 *  graphql.language.SourceLocation
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.web.error;

import graphql.ErrorType;
import graphql.GraphQLError;
import graphql.execution.ResultPath;
import graphql.language.SourceLocation;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\u0014\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010H\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/error/CloudBridgeGraphQLError;", "Lgraphql/GraphQLError;", "path", "Lgraphql/execution/ResultPath;", "throwable", "", "location", "Lgraphql/language/SourceLocation;", "(Lgraphql/execution/ResultPath;Ljava/lang/Throwable;Lgraphql/language/SourceLocation;)V", "getErrorType", "Lgraphql/ErrorType;", "getExtensions", "", "", "", "getLocations", "", "getMessage", "getPath", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class CloudBridgeGraphQLError
implements GraphQLError {
    @NotNull
    private final ResultPath path;
    @NotNull
    private final Throwable throwable;
    @NotNull
    private final SourceLocation location;

    public CloudBridgeGraphQLError(@NotNull ResultPath path, @NotNull Throwable throwable, @NotNull SourceLocation location) {
        Intrinsics.checkNotNullParameter((Object)path, (String)"path");
        Intrinsics.checkNotNullParameter((Object)throwable, (String)"throwable");
        Intrinsics.checkNotNullParameter((Object)location, (String)"location");
        this.path = path;
        this.throwable = throwable;
        this.location = location;
    }

    @NotNull
    public String getMessage() {
        String string = this.throwable.getMessage();
        if (string == null) {
            string = "Something went wrong, please try again later.";
        }
        return string;
    }

    @NotNull
    public List<SourceLocation> getLocations() {
        return CollectionsKt.listOf((Object)this.location);
    }

    @NotNull
    public ErrorType getErrorType() {
        return ErrorType.DataFetchingException;
    }

    @NotNull
    public List<Object> getPath() {
        List list = this.path.toList();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"toList(...)");
        return list;
    }

    @NotNull
    public Map<String, Object> getExtensions() {
        LinkedHashMap extensions = new LinkedHashMap();
        ((Map)extensions).put("code", "fail");
        if (this.throwable instanceof GraphQLError) {
            Throwable throwable = this.throwable;
            Intrinsics.checkNotNull((Object)throwable, (String)"null cannot be cast to non-null type graphql.GraphQLError");
            Map map2 = ((GraphQLError)throwable).getExtensions();
            if (map2 != null) {
                extensions.putAll(map2);
            }
        }
        return extensions;
    }
}

