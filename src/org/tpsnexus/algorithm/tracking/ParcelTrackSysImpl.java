package org.tpsnexus.algorithm.tracking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ParcelTrackSysImpl implements ParcelTrackingSys {

    // Helper for Level 3 metadata
    private static class TagInfo {
        long timestamp;
        Long ttl;

        public TagInfo(long timestamp, Long ttl) {
            this.timestamp = timestamp;
            this.ttl = ttl;
        }

        public boolean isExpired(long currentTime) {
            return ttl != null && (timestamp + ttl) <= currentTime;
        }
    }

    // Level 1
    public Map<String, Map<String, String>> parcelList;

    // Level 3
    private final Map<String, Map<String, TagInfo>> tagMetadata;

    // Level 4
    private final Map<String, Map<String, Map<String, String>>> checkpoints;

    public ParcelTrackSysImpl() {
        parcelList = new HashMap<>();
        tagMetadata = new HashMap<>();
        checkpoints = new HashMap<>();
    }

    @Override
    public void setTag(String parcelId, String tag, String value) {
        setTag(parcelId, tag, value, System.currentTimeMillis(), null);
    }

    @Override
    public void setTag(String parcelId, String tag, String value, long timestamp, Long ttl) {
        parcelList.computeIfAbsent(parcelId, k -> new HashMap<>()).put(tag, value);
        tagMetadata.computeIfAbsent(parcelId, k -> new HashMap<>()).put(tag, new TagInfo(timestamp, ttl));
    }

    @Override
    public Optional<String> getTag(String parcelId, String tag) {
        return getTag(parcelId, tag, System.currentTimeMillis());
    }

    @Override
    public Optional<String> getTag(String parcelId, String tag, long currentTime) {
        Map<String, TagInfo> metaMap = tagMetadata.get(parcelId);
        if (metaMap != null && metaMap.containsKey(tag)) {
            if (metaMap.get(tag).isExpired(currentTime)) {
                removeTag(parcelId, tag);
                return Optional.empty();
            }
        }

        Map<String, String> tags = parcelList.get(parcelId);
        if (tags != null && tags.containsKey(tag)) {
            return Optional.of(tags.get(tag));
        }
        return Optional.empty();
    }

    @Override
    public boolean removeTag(String parcelId, String tag) {
        Map<String, String> tags = parcelList.get(parcelId);
        if (tags != null && tags.containsKey(tag)) {
            tags.remove(tag);
            if (tags.isEmpty()) {
                parcelList.remove(parcelId);
            }

            Map<String, TagInfo> metaMap = tagMetadata.get(parcelId);
            if (metaMap != null) {
                metaMap.remove(tag);
                if (metaMap.isEmpty()) {
                    tagMetadata.remove(parcelId);
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public List<String> listTags(String parcelId) {
        return listTags(parcelId, System.currentTimeMillis());
    }

    @Override
    public List<String> listTags(String parcelId, long currentTime) {
        Map<String, String> tags = parcelList.get(parcelId);
        if (tags == null || tags.isEmpty()) {
            return Collections.emptyList();
        }

        List<String> activeTags = new ArrayList<>();
        Map<String, TagInfo> metaMap = tagMetadata.get(parcelId);

        for (String tag : new ArrayList<>(tags.keySet())) {
            if (metaMap != null && metaMap.containsKey(tag) && metaMap.get(tag).isExpired(currentTime)) {
                removeTag(parcelId, tag);
            } else {
                activeTags.add(tag);
            }
        }

        return activeTags;
    }

    @Override
    public void saveCheckpoint(String checkpointId) {
        Map<String, Map<String, String>> stateCopy = new HashMap<>();
        for (Map.Entry<String, Map<String, String>> entry : parcelList.entrySet()) {
            stateCopy.put(entry.getKey(), new HashMap<>(entry.getValue()));
        }
        checkpoints.put(checkpointId, stateCopy);
        System.out.println(checkpoints);
    }

    @Override
    public boolean restoreCheckpoint(String checkpointId) {
        if (!checkpoints.containsKey(checkpointId)) {
            return false;
        }
        Map<String, Map<String, String>> savedState = checkpoints.get(checkpointId);
        parcelList.clear();
        for (Map.Entry<String, Map<String, String>> entry : savedState.entrySet()) {
            parcelList.put(entry.getKey(), new HashMap<>(entry.getValue()));
        }
        tagMetadata.clear();
        return true;
    }
}