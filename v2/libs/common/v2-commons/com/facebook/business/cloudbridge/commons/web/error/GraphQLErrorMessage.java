/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.web.error;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/error/GraphQLErrorMessage;", "", "()V", "GENERIC_ERROR_MESSAGE", "", "GENERIC_ERROR_MESSAGE_DEVELOPERS", "SETTINGS_ERROR_MESSAGE", "mutationErrorMessageMap", "", "getMutationErrorMessageMap", "()Ljava/util/Map;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class GraphQLErrorMessage {
    @NotNull
    public static final GraphQLErrorMessage INSTANCE = new GraphQLErrorMessage();
    @NotNull
    public static final String GENERIC_ERROR_MESSAGE = "Something went wrong, please try again later.";
    @NotNull
    private static final String GENERIC_ERROR_MESSAGE_DEVELOPERS = "Something went wrong! Please try again or reach out to the developers for more information.";
    @NotNull
    private static final String SETTINGS_ERROR_MESSAGE = "Failed to save settings!";
    @NotNull
    private static final Map<String, String> mutationErrorMessageMap;

    private GraphQLErrorMessage() {
    }

    @NotNull
    public final Map<String, String> getMutationErrorMessageMap() {
        return mutationErrorMessageMap;
    }

    static {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"updateDataDestinationCapiConfig", (Object)"Failed to update Meta data destination"), TuplesKt.to((Object)"createAudience", (Object)"Audience creation failed"), TuplesKt.to((Object)"updateAudience", (Object)"Audience update failed"), TuplesKt.to((Object)"deleteAudience", (Object)"Audience deletion failed"), TuplesKt.to((Object)"createAudienceConsumer", (Object)"Failed to create audience consumer"), TuplesKt.to((Object)"deleteAudienceConsumer", (Object)"Failed to delete audience consumer"), TuplesKt.to((Object)"updateAudienceConsumerMetaConfig", (Object)"Failed to update Meta audience consumer"), TuplesKt.to((Object)"createMetaCAPIPipeline", (Object)"Failed to add a new data pipeline"), TuplesKt.to((Object)"updateDataDestination", (Object)"Failed to update the data destination"), TuplesKt.to((Object)"deleteDataSource", (Object)"Failed to delete data source"), TuplesKt.to((Object)"updateEventEnrichment", (Object)SETTINGS_ERROR_MESSAGE), TuplesKt.to((Object)"updateFBLoginIDFlag", (Object)SETTINGS_ERROR_MESSAGE), TuplesKt.to((Object)"terminateTestSession", (Object)"Failed to terminate test session"), TuplesKt.to((Object)"addEmptyUser", (Object)GENERIC_ERROR_MESSAGE_DEVELOPERS), TuplesKt.to((Object)"addUserWithRole", (Object)GENERIC_ERROR_MESSAGE_DEVELOPERS), TuplesKt.to((Object)"createTenant", (Object)"Failed to create new tenant account. Try again later."), TuplesKt.to((Object)"sendInvitation", (Object)"Error occurred! Failed to generate invitation link. Please retry")};
        mutationErrorMessageMap = MapsKt.mapOf((Pair[])pairArray);
    }
}

