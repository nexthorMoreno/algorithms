package org.tpsnexus.algorithm.tracking;

import java.util.List;
import java.util.Optional;

public interface ParcelTrackingSys {

    // Levels 1 & 2:
    void setTag(String parcelId, String tag, String value);

    Optional<String> getTag(String parcelId, String tag);

    boolean removeTag(String parcelId, String tag);

    List<String> listTags(String parcelId);

    // Level 3: Timestamp & TTL Overloads (with default fallbacks)
    default void setTag(String parcelId, String tag, String value, long timestamp, Long ttl) {
        setTag(parcelId, tag, value);
    }

    default Optional<String> getTag(String parcelId, String tag, long currentTime) {
        return getTag(parcelId, tag);
    }

    default List<String> listTags(String parcelId, long currentTime) {
        return listTags(parcelId);
    }

    // Level 4: Checkpoints (with default fallbacks)
    default void saveCheckpoint(String checkpointId) {
    }

    default boolean restoreCheckpoint(String checkpointId) {
        return false;
    }
}
