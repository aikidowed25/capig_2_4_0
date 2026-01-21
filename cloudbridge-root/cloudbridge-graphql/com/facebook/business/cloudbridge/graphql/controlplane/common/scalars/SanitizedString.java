/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.InputSanitizer
 *  graphql.GraphQLContext
 *  graphql.execution.CoercedVariables
 *  graphql.language.StringValue
 *  graphql.language.Value
 *  graphql.schema.Coercing
 *  graphql.schema.CoercingParseLiteralException
 *  graphql.schema.CoercingParseValueException
 *  graphql.schema.CoercingSerializeException
 *  graphql.schema.GraphQLScalarType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.common.scalars;

import com.facebook.business.cloudbridge.commons.web.InputSanitizer;
import graphql.GraphQLContext;
import graphql.execution.CoercedVariables;
import graphql.language.StringValue;
import graphql.language.Value;
import graphql.schema.Coercing;
import graphql.schema.CoercingParseLiteralException;
import graphql.schema.CoercingParseValueException;
import graphql.schema.CoercingSerializeException;
import graphql.schema.GraphQLScalarType;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\u0005\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/common/scalars/SanitizedString;", "", "()V", "scalar", "Lgraphql/schema/GraphQLScalarType;", "getScalar", "()Lgraphql/schema/GraphQLScalarType;", "SanitizedStringCoercing", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class SanitizedString {
    @NotNull
    private final GraphQLScalarType scalar;

    public SanitizedString() {
        GraphQLScalarType graphQLScalarType = GraphQLScalarType.newScalar().name("SanitizedString").description("String scalar type that sanitizes HTML to prevent XSS attacks").coercing((Coercing)SanitizedStringCoercing.INSTANCE).build();
        Intrinsics.checkNotNullExpressionValue((Object)graphQLScalarType, (String)"build(...)");
        this.scalar = graphQLScalarType;
    }

    @NotNull
    public final GraphQLScalarType getScalar() {
        return this.scalar;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u00c2\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/common/scalars/SanitizedString$SanitizedStringCoercing;", "Lgraphql/schema/Coercing;", "", "()V", "parseLiteral", "input", "Lgraphql/language/Value;", "variables", "Lgraphql/execution/CoercedVariables;", "graphQLContext", "Lgraphql/GraphQLContext;", "locale", "Ljava/util/Locale;", "parseValue", "", "serialize", "dataFetcherResult", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
    private static final class SanitizedStringCoercing
    implements Coercing<String, String> {
        @NotNull
        public static final SanitizedStringCoercing INSTANCE = new SanitizedStringCoercing();

        private SanitizedStringCoercing() {
        }

        @NotNull
        public String serialize(@NotNull Object dataFetcherResult, @NotNull GraphQLContext graphQLContext, @NotNull Locale locale) {
            Intrinsics.checkNotNullParameter((Object)dataFetcherResult, (String)"dataFetcherResult");
            Intrinsics.checkNotNullParameter((Object)graphQLContext, (String)"graphQLContext");
            Intrinsics.checkNotNullParameter((Object)locale, (String)"locale");
            if (!(dataFetcherResult instanceof String)) {
                throw new CoercingSerializeException("Expected type String but got " + Reflection.getOrCreateKotlinClass(dataFetcherResult.getClass()).getSimpleName());
            }
            return InputSanitizer.INSTANCE.sanitize((String)dataFetcherResult);
        }

        @NotNull
        public String parseValue(@NotNull Object input, @NotNull GraphQLContext graphQLContext, @NotNull Locale locale) {
            Intrinsics.checkNotNullParameter((Object)input, (String)"input");
            Intrinsics.checkNotNullParameter((Object)graphQLContext, (String)"graphQLContext");
            Intrinsics.checkNotNullParameter((Object)locale, (String)"locale");
            if (!(input instanceof String)) {
                throw new CoercingParseValueException("Expected a String but got " + Reflection.getOrCreateKotlinClass(input.getClass()).getSimpleName());
            }
            return InputSanitizer.INSTANCE.sanitize((String)input);
        }

        @NotNull
        public String parseLiteral(@NotNull Value<?> input, @NotNull CoercedVariables variables, @NotNull GraphQLContext graphQLContext, @NotNull Locale locale) {
            Intrinsics.checkNotNullParameter(input, (String)"input");
            Intrinsics.checkNotNullParameter((Object)variables, (String)"variables");
            Intrinsics.checkNotNullParameter((Object)graphQLContext, (String)"graphQLContext");
            Intrinsics.checkNotNullParameter((Object)locale, (String)"locale");
            if (!(input instanceof StringValue)) {
                throw new CoercingParseLiteralException("Expected a StringValue but got " + Reflection.getOrCreateKotlinClass(input.getClass()).getSimpleName());
            }
            String string = ((StringValue)input).getValue();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getValue(...)");
            return InputSanitizer.INSTANCE.sanitize(string);
        }
    }
}

