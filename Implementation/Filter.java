package twitter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Filter {

    public static List<Tweet> writtenBy(List<Tweet> tweets, String username) {
        List<Tweet> results = new ArrayList<>();
        String lowerUsername = username.toLowerCase();

        for (Tweet tweet : tweets) {
            if (tweet.getAuthor().toLowerCase().equals(lowerUsername)) {
                results.add(tweet);
            }
        }
        return results;
    }

    public static List<Tweet> inTimespan(List<Tweet> tweets, Timespan timespan) {
        List<Tweet> results = new ArrayList<>();

        Instant start = timespan.getStart();
        Instant end = timespan.getEnd();

        for (Tweet tweet : tweets) {
            Instant time = tweet.getTimestamp();
            if (!time.isBefore(start) && !time.isAfter(end)) {  // inclusive
                results.add(tweet);
            }
        }
        return results;
    }

    public static List<Tweet> containing(List<Tweet> tweets, List<String> words) {
        List<Tweet> results = new ArrayList<>();
        List<String> lowerWords = new ArrayList<>();
        for (String w : words) {
            lowerWords.add(w.toLowerCase());
        }

        for (Tweet tweet : tweets) {
            // split tweet text into words, ignore punctuation by splitting on non-word chars
            String[] tweetWords = tweet.getText().toLowerCase().split("\\W+");

            for (String word : tweetWords) {
                if (lowerWords.contains(word)) {
                    results.add(tweet);
                    break; // add only once per tweet
                }
            }
        }
        return results;
    }
}
