/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.vos.AudienceConsumerVO
 *  com.facebook.business.audience.vos.AudienceCriteriaGroupVO
 *  com.facebook.business.audience.vos.AudienceRuleStatusVO
 *  com.facebook.business.audience.vos.AudienceRuleVO
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience;

import com.facebook.business.audience.consumer.vos.AudienceConsumerVO;
import com.facebook.business.audience.vos.AudienceCriteriaGroupVO;
import com.facebook.business.audience.vos.AudienceRuleStatusVO;
import com.facebook.business.audience.vos.AudienceRuleVO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience.AudienceConsumerDTO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001-BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\"\u001a\u00020\tH\u00c6\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u000fH\u00c6\u0003J_\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u00c6\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020+H\u00d6\u0001J\t\u0010,\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016\u00a8\u0006."}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceDTO;", "", "id", "", "storageId", "name", "status", "Lcom/facebook/business/audience/vos/AudienceRuleStatusVO;", "numRecords", "", "consumers", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerDTO;", "description", "criteriaGroup", "Lcom/facebook/business/audience/vos/AudienceCriteriaGroupVO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/vos/AudienceRuleStatusVO;JLjava/util/List;Ljava/lang/String;Lcom/facebook/business/audience/vos/AudienceCriteriaGroupVO;)V", "getConsumers", "()Ljava/util/List;", "getCriteriaGroup", "()Lcom/facebook/business/audience/vos/AudienceCriteriaGroupVO;", "getDescription", "()Ljava/lang/String;", "getId", "getName", "getNumRecords", "()J", "getStatus", "()Lcom/facebook/business/audience/vos/AudienceRuleStatusVO;", "getStorageId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AudienceDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String id;
    @NotNull
    private final String storageId;
    @NotNull
    private final String name;
    @NotNull
    private final AudienceRuleStatusVO status;
    private final long numRecords;
    @NotNull
    private final List<AudienceConsumerDTO> consumers;
    @NotNull
    private final String description;
    @NotNull
    private final AudienceCriteriaGroupVO criteriaGroup;

    public AudienceDTO(@NotNull String id, @NotNull String storageId, @NotNull String name, @NotNull AudienceRuleStatusVO status, long numRecords, @NotNull List<AudienceConsumerDTO> consumers, @NotNull String description, @NotNull AudienceCriteriaGroupVO criteriaGroup) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)storageId, (String)"storageId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter(consumers, (String)"consumers");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)criteriaGroup, (String)"criteriaGroup");
        this.id = id;
        this.storageId = storageId;
        this.name = name;
        this.status = status;
        this.numRecords = numRecords;
        this.consumers = consumers;
        this.description = description;
        this.criteriaGroup = criteriaGroup;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getStorageId() {
        return this.storageId;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final AudienceRuleStatusVO getStatus() {
        return this.status;
    }

    public final long getNumRecords() {
        return this.numRecords;
    }

    @NotNull
    public final List<AudienceConsumerDTO> getConsumers() {
        return this.consumers;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final AudienceCriteriaGroupVO getCriteriaGroup() {
        return this.criteriaGroup;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.storageId;
    }

    @NotNull
    public final String component3() {
        return this.name;
    }

    @NotNull
    public final AudienceRuleStatusVO component4() {
        return this.status;
    }

    public final long component5() {
        return this.numRecords;
    }

    @NotNull
    public final List<AudienceConsumerDTO> component6() {
        return this.consumers;
    }

    @NotNull
    public final String component7() {
        return this.description;
    }

    @NotNull
    public final AudienceCriteriaGroupVO component8() {
        return this.criteriaGroup;
    }

    @NotNull
    public final AudienceDTO copy(@NotNull String id, @NotNull String storageId, @NotNull String name, @NotNull AudienceRuleStatusVO status, long numRecords, @NotNull List<AudienceConsumerDTO> consumers, @NotNull String description, @NotNull AudienceCriteriaGroupVO criteriaGroup) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)storageId, (String)"storageId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter(consumers, (String)"consumers");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)criteriaGroup, (String)"criteriaGroup");
        return new AudienceDTO(id, storageId, name, status, numRecords, consumers, description, criteriaGroup);
    }

    public static /* synthetic */ AudienceDTO copy$default(AudienceDTO audienceDTO, String string, String string2, String string3, AudienceRuleStatusVO audienceRuleStatusVO, long l, List list, String string4, AudienceCriteriaGroupVO audienceCriteriaGroupVO, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = audienceDTO.storageId;
        }
        if ((n & 4) != 0) {
            string3 = audienceDTO.name;
        }
        if ((n & 8) != 0) {
            audienceRuleStatusVO = audienceDTO.status;
        }
        if ((n & 0x10) != 0) {
            l = audienceDTO.numRecords;
        }
        if ((n & 0x20) != 0) {
            list = audienceDTO.consumers;
        }
        if ((n & 0x40) != 0) {
            string4 = audienceDTO.description;
        }
        if ((n & 0x80) != 0) {
            audienceCriteriaGroupVO = audienceDTO.criteriaGroup;
        }
        return audienceDTO.copy(string, string2, string3, audienceRuleStatusVO, l, list, string4, audienceCriteriaGroupVO);
    }

    @NotNull
    public String toString() {
        return "AudienceDTO(id=" + this.id + ", storageId=" + this.storageId + ", name=" + this.name + ", status=" + this.status + ", numRecords=" + this.numRecords + ", consumers=" + this.consumers + ", description=" + this.description + ", criteriaGroup=" + this.criteriaGroup + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.storageId.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + Long.hashCode(this.numRecords);
        result = result * 31 + ((Object)this.consumers).hashCode();
        result = result * 31 + this.description.hashCode();
        result = result * 31 + this.criteriaGroup.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceDTO)) {
            return false;
        }
        AudienceDTO audienceDTO = (AudienceDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)audienceDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.storageId, (Object)audienceDTO.storageId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)audienceDTO.name)) {
            return false;
        }
        if (this.status != audienceDTO.status) {
            return false;
        }
        if (this.numRecords != audienceDTO.numRecords) {
            return false;
        }
        if (!Intrinsics.areEqual(this.consumers, audienceDTO.consumers)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)audienceDTO.description)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.criteriaGroup, (Object)audienceDTO.criteriaGroup);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceDTO$Companion;", "", "()V", "fromAudienceRuleVO", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceDTO;", "vo", "Lcom/facebook/business/audience/vos/AudienceRuleVO;", "consumers", "", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerVO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nAudienceDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceDTO.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceDTO$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1557#2:37\n1628#2,3:38\n*S KotlinDebug\n*F\n+ 1 AudienceDTO.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceDTO$Companion\n*L\n29#1:37\n29#1:38,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final AudienceDTO fromAudienceRuleVO(@NotNull AudienceRuleVO vo, @NotNull List<AudienceConsumerVO> consumers) {
            Collection<AudienceConsumerDTO> collection;
            void $this$mapTo$iv$iv;
            void $this$map$iv;
            Intrinsics.checkNotNullParameter((Object)vo, (String)"vo");
            Intrinsics.checkNotNullParameter(consumers, (String)"consumers");
            Iterable iterable = consumers;
            long l = vo.getNumRecords();
            AudienceRuleStatusVO audienceRuleStatusVO = vo.getStatus();
            String string = vo.getName();
            String string2 = vo.getStoreId();
            String string3 = vo.getId();
            boolean $i$f$map = false;
            void var5_10 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void it;
                AudienceConsumerVO audienceConsumerVO = (AudienceConsumerVO)item$iv$iv;
                collection = destination$iv$iv;
                boolean bl = false;
                collection.add(new AudienceConsumerDTO(it.getId(), it.getName(), it.getType()));
            }
            collection = (List)destination$iv$iv;
            AudienceCriteriaGroupVO audienceCriteriaGroupVO = vo.getCriteriaGroup();
            String string4 = vo.getDescription();
            Collection<AudienceConsumerDTO> collection2 = collection;
            long l2 = l;
            AudienceRuleStatusVO audienceRuleStatusVO2 = audienceRuleStatusVO;
            String string5 = string;
            String string6 = string2;
            String string7 = string3;
            return new AudienceDTO(string7, string6, string5, audienceRuleStatusVO2, l2, (List<AudienceConsumerDTO>)collection2, string4, audienceCriteriaGroupVO);
        }

        public static /* synthetic */ AudienceDTO fromAudienceRuleVO$default(Companion companion, AudienceRuleVO audienceRuleVO, List list, int n, Object object) {
            if ((n & 2) != 0) {
                list = CollectionsKt.emptyList();
            }
            return companion.fromAudienceRuleVO(audienceRuleVO, list);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

