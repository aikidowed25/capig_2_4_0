/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.jinja.Jinja
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  kotlin.text.Regex
 *  kotlin.text.RegexOption
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.client;

import com.facebook.business.audience.consumer.client.AudienceCustomSchemaParser;
import com.facebook.business.audience.consumer.vos.CustomPublisherStatusConfig;
import com.facebook.business.audience.vos.AudienceRecordVO;
import com.facebook.business.cloudbridge.jinja.Jinja;
import io.vertx.core.json.JsonObject;
import java.security.MessageDigest;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\tH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/audience/consumer/client/AudienceCustomSchemaParser;", "", "jinja", "Lcom/facebook/business/cloudbridge/jinja/Jinja;", "(Lcom/facebook/business/cloudbridge/jinja/Jinja;)V", "hash256Pattern", "Lkotlin/text/Regex;", "userPattern", "hash256", "", "value", "traverseAndReplace", "Lio/vertx/core/json/JsonObject;", "templateString", "publisherConfig", "Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;", "audienceRecords", "", "Lcom/facebook/business/audience/vos/AudienceRecordVO;", "validateSchemaSyntax", "", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceCustomSchemaParser {
    @NotNull
    private final Jinja jinja;
    @NotNull
    private final Regex hash256Pattern;
    @NotNull
    private final Regex userPattern;

    @Inject
    public AudienceCustomSchemaParser(@NotNull Jinja jinja) {
        Intrinsics.checkNotNullParameter((Object)jinja, (String)"jinja");
        this.jinja = jinja;
        this.hash256Pattern = new Regex("\\{\\{hash256\\(user\\.(\\w+)\\)}}");
        this.userPattern = new Regex("\\{\\{user\\.(\\w+)}}");
    }

    @NotNull
    public final String hash256(@NotNull String value) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] byArray = value.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
        byte[] byArray2 = digest.digest(byArray);
        Intrinsics.checkNotNullExpressionValue((Object)byArray2, (String)"digest(...)");
        return ArraysKt.joinToString$default((byte[])byArray2, (CharSequence)"", null, null, (int)0, null, (Function1)hash256.1.INSTANCE, (int)30, null);
    }

    @NotNull
    public final JsonObject traverseAndReplace(@NotNull String templateString, @Nullable CustomPublisherStatusConfig publisherConfig, @NotNull List<AudienceRecordVO> audienceRecords) {
        Intrinsics.checkNotNullParameter((Object)templateString, (String)"templateString");
        Intrinsics.checkNotNullParameter(audienceRecords, (String)"audienceRecords");
        try {
            this.validateSchemaSyntax(templateString);
            if (publisherConfig != null) {
                publisherConfig.setEstimatedNumTotal(audienceRecords.size());
            }
            for (AudienceRecordVO audienceRecord : audienceRecords) {
                if (audienceRecord.getExternalId() != null && !Intrinsics.areEqual((Object)audienceRecord.getExternalId(), (Object)"")) continue;
                audienceRecord.setExternalId("dummy_external_id");
            }
            Object[] objectArray = new Pair[]{new Pair((Object)"users", audienceRecords), new Pair((Object)"session", (Object)publisherConfig)};
            String renderedTemplate = this.jinja.render(templateString, CollectionsKt.mutableListOf((Object[])objectArray));
            return new JsonObject(renderedTemplate);
        }
        catch (Exception e) {
            throw new Exception("Invalid payload schema: " + e.getMessage());
        }
    }

    private final boolean validateSchemaSyntax(String templateString) {
        int curlyBracketCount = 0;
        int squareBracketCount = 0;
        int n = templateString.length();
        for (int i = 0; i < n; ++i) {
            char c = templateString.charAt(i);
            switch (c) {
                case '{': {
                    ++curlyBracketCount;
                    break;
                }
                case '}': {
                    --curlyBracketCount;
                    break;
                }
                case '[': {
                    ++squareBracketCount;
                    break;
                }
                case ']': {
                    --squareBracketCount;
                }
            }
            if (curlyBracketCount < 0) {
                throw new Exception("Unmatched closing curly bracket found.");
            }
            if (squareBracketCount >= 0) continue;
            throw new Exception("Unmatched closing square bracket found.");
        }
        if (curlyBracketCount != 0) {
            throw new Exception("Unmatched opening curly bracket found.");
        }
        if (squareBracketCount != 0) {
            throw new Exception("Unmatched opening square bracket found.");
        }
        Regex loopPattern = new Regex("\\{%\\s*for\\s+user\\s+in\\s+users\\s*%\\}.*?\\{%\\s*endfor\\s*%\\}", RegexOption.DOT_MATCHES_ALL);
        if (!loopPattern.containsMatchIn((CharSequence)templateString)) {
            throw new Exception("Missing or incorrect loop syntax for user blocks.");
        }
        return true;
    }
}

