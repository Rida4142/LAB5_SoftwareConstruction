/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package twitter;

import static org.junit.Assert.*;

import java.time.Instant;
import java.util.Arrays;
import java.util.Set;

import org.junit.Test;

public class ExtractTest {

    /*
     * TODO: your testing strategies for these methods should go here.
     * See the ic03-testing exercise for examples of what a testing strategy comment looks like.
     * Make sure you have partitions.
     */
	/*
	 * Testing strategy for getMentionedUsers():
	 * - Test multiple tweets containing multiple distinct mentions.
	 * - Test case-insensitivity of usernames mentioned (e.g., @ALYSSA vs @alyssa).
	 * - Test that mentions are extracted uniquely (no duplicates).
	 * - Test that usernames are normalized to lowercase.
	 * - Test tweets with no mentions (covered elsewhere).
	 *
	 * Testing strategy for getTimespan():
	 * - Test empty list of tweets returns Timespan with start and end at Instant.EPOCH.
	 * - Test single tweet returns Timespan with start and end equal to that tweet's timestamp.
	 * - Test multiple tweets (covered elsewhere).
	 * - Test that Timespan start is <= end.
	 */

    
    private static final Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
    private static final Instant d2 = Instant.parse("2016-02-17T11:00:00Z");
    
    private static final Tweet tweet1 = new Tweet(1, "alyssa", "is it reasonable to talk about rivest so much?", d1);
    private static final Tweet tweet2 = new Tweet(2, "bbitdiddle", "rivest talk in 30 minutes #hype", d2);
    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    @Test
    public void testGetTimespanTwoTweets() {
        Timespan timespan = Extract.getTimespan(Arrays.asList(tweet1, tweet2));
        
        assertEquals("expected start", d1, timespan.getStart());
        assertEquals("expected end", d2, timespan.getEnd());
    }
    
    @Test
    public void testGetMentionedUsersNoMention() {
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet1));
        
        assertTrue("expected empty set", mentionedUsers.isEmpty());
    }

    /*
     * Warning: all the tests you write here must be runnable against any
     * Extract class that follows the spec. It will be run against several staff
     * implementations of Extract, which will be done by overwriting
     * (temporarily) your version of Extract with the staff's version.
     * DO NOT strengthen the spec of Extract or its methods.
     * 
     * In particular, your test cases must not call helper methods of your own
     * that you have put in Extract, because that means you're testing a
     * stronger spec than Extract says. If you need such helper methods, define
     * them in a different class. If you only need them in this test class, then
     * keep them in this test class.
     */
    private static final Instant d3 = Instant.parse("2016-02-17T12:00:00Z");
    private static final Tweet tweet3 = new Tweet(3, "charlie", "Hey @Alyssa, how are you?", d3);
    private static final Tweet tweet4 = new Tweet(4, "dan", "@bbitdiddle and @charlie check this out!", d3);
    private static final Tweet tweet5 = new Tweet(5, "erin", "No mentions here.", d3);
    
    @Test
    public void testGetTimespanEmptyList() {
        Timespan timespan = Extract.getTimespan(Arrays.asList());
        assertEquals(Instant.EPOCH, timespan.getStart());
        assertEquals(Instant.EPOCH, timespan.getEnd());
    }

    @Test
    public void testGetTimespanOneTweet() {
        Timespan timespan = Extract.getTimespan(Arrays.asList(tweet1));
        assertEquals(d1, timespan.getStart());
        assertEquals(d1, timespan.getEnd());
    }
    @Test
    public void testGetMentionedUsersMultipleMentions() {
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet3, tweet4, tweet5));
        Set<String> expectedUsers = Set.of("alyssa", "bbitdiddle", "charlie");
        assertEquals(expectedUsers, mentionedUsers);
    }

    @Test
    public void testGetMentionedUsersCaseInsensitive() {
        Tweet tweet6 = new Tweet(6, "frank", "Hello @ALYSSA and @Alyssa", d3);
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet6));
        Set<String> expectedUsers = Set.of("alyssa");
        assertEquals(expectedUsers, mentionedUsers);
    }


}
