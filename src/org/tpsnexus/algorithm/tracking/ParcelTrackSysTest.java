package org.tpsnexus.algorithm.tracking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ParcelTrackSysTest {

    private ParcelTrackSysImpl system;

    @BeforeEach
    void setUp() {
        system = new ParcelTrackSysImpl();
    }

    // Level 1 Tests

    @Test
    void testLevel1SetAndGetTag() {
        system.setTag("parcel1", "status", "dispatched");
        Optional<String> result = system.getTag("parcel1", "status");

        assertTrue(result.isPresent());
        assertEquals("dispatched", result.get());
    }

    @Test
    void testLevel1OverwriteTag() {
        system.setTag("parcel1", "status", "sorting");
        system.setTag("parcel1", "status", "delivered");

        Optional<String> result = system.getTag("parcel1", "status");
        assertTrue(result.isPresent());
        assertEquals("delivered", result.get());
    }

    @Test
    void testLevel1GetNonExistentTagOrParcel() {
        assertFalse(system.getTag("parcel1", "unknown").isPresent());
        assertFalse(system.getTag("unknown_parcel", "status").isPresent());
    }

    @Test
    void testLevel1RemoveTag() {
        system.setTag("parcel1", "status", "in-transit");
        boolean removed = system.removeTag("parcel1", "status");

        assertTrue(removed);
        assertFalse(system.getTag("parcel1", "status").isPresent());
    }

    @Test
    void testLevel1RemoveNonExistentTag() {
        assertFalse(system.removeTag("parcel1", "non_existent"));
        assertFalse(system.removeTag("unknown_parcel", "status"));
    }

    // Level 2 Tests

    @Test
    void testLevel2ListTags() {
        system.setTag("parcel1", "status", "sorting");
        system.setTag("parcel1", "destination", "Bogota");

        List<String> tags = system.listTags("parcel1");

        assertNotNull(tags);
        assertEquals(2, tags.size());
        assertTrue(tags.contains("status"));
        assertTrue(tags.contains("destination"));
    }

    @Test
    void testLevel2ListTagsForNonExistentParcel() {
        List<String> tags = system.listTags("empty_parcel");
        assertNotNull(tags);
        assertTrue(tags.isEmpty());
    }

    // Level 3 Tests

    @Test
    void testLevel3TtlExpiry() {
        // Tag set at timestamp 100 with TTL of 50 (expires at 150)
        system.setTag("parcel1", "tempCode", "ABC", 100L, 50L);

        // Before expiry time (t = 140) -> should be valid
        Optional<String> beforeExpiry = system.getTag("parcel1", "tempCode", 140L);
        assertTrue(beforeExpiry.isPresent());
        assertEquals("ABC", beforeExpiry.get());

        // After expiry time (t = 160) -> should be expired/empty
        Optional<String> afterExpiry = system.getTag("parcel1", "tempCode", 160L);
        assertFalse(afterExpiry.isPresent());
    }

    @Test
    void testLevel3ListTagsWithExpiry() {
        // Tag 1: Valid (no TTL)
        system.setTag("parcel1", "tag1", "val1");
        // Tag 2: Expired at t=200
        system.setTag("parcel1", "tag2", "val2", 100L, 50L);

        // Query at t=250 (tag2 is expired and should be filtered out)
        List<String> tags = system.listTags("parcel1", 250L);

        assertEquals(1, tags.size());
        assertTrue(tags.contains("tag1"));
        assertFalse(tags.contains("tag2"));
    }

    // Level 4 Tests

    @Test
    void testLevel4CheckpointsSaveAndRestore() {
        system.setTag("parcel1", "status", "initial_state");

        // Save current state under checkpoint ID "cp1"
        system.saveCheckpoint("cp1");

        // Modify state after checkpoint
        system.setTag("parcel1", "status", "modified_state");
        system.setTag("parcel1", "newTag", "added_value");
        assertEquals("modified_state", system.getTag("parcel1", "status").get());

        // Restore checkpoint "cp1"
        boolean restored = system.restoreCheckpoint("cp1");
        assertTrue(restored);

        // Verify state rolled back
        assertEquals("initial_state", system.getTag("parcel1", "status").get());
        assertFalse(system.getTag("parcel1", "newTag").isPresent());
    }

    @Test
    void testLevel4RestoreNonExistentCheckpoint() {
        boolean restored = system.restoreCheckpoint("invalid_cp");
        assertFalse(restored);
    }
}