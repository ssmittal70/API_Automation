package favqsAPItests;

import favqsAPI.QuotesAPI;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojos.Quotes;

import java.util.List;
import java.util.Map;

public class QuoteTests {

    private static final Logger logger = LogManager.getLogger(QuoteTests.class);
    private Quotes quote;

    @Test(priority = 1)
    public void addSimpleQuote() {
        String author = "Mark Twain";
        String body = "Never let your schooling interfere with your education.";

        Response response = QuotesAPI.addSimpleQuote(author, body);
        Assert.assertEquals(response.statusCode(), 200);

        quote = response.as(Quotes.class);
        Assert.assertNotNull(quote.getId());
        Assert.assertEquals(quote.getAuthor(), author);
        Assert.assertEquals(quote.getBody(), body);
    }

    @Test(priority = 2)
    public void addDialogueQuote() {
        List<Map<String, String>> lines = List.of(
                Map.of("author", "State Trooper", "body", "Pullover!"),
                Map.of("author", "Harry Dunne", "body", "No, it's a cardigan but thanks for noticing."),
                Map.of("author", "Lloyd Christmas", "body", "Yeah, killer boots man!")
        );

        Response response = QuotesAPI.addDialogueQuote(
                lines,
                "Dumb & Dumber, 1994. Film",
                "While being pulled over by a State Trooper on a motorcycle.",
                "funny, movie, dumb and dumber, police"
        );

        Assert.assertEquals(response.getStatusCode(), 200);

        quote = response.as(Quotes.class);
        Assert.assertNotNull(quote.getId());
        Assert.assertTrue(quote.isDialogue());
    }

    @Test(priority = 3)
    public void favoriteQuote() {
        Assert.assertNotNull(quote);

        Response response = QuotesAPI.favoriteQuote(quote.getId());
        Assert.assertEquals(response.getStatusCode(), 200);

        Quotes updated = response.as(Quotes.class);
        Assert.assertEquals(updated.getId(), quote.getId());
        Assert.assertTrue(updated.isFavorite());

        quote = updated;
    }

    @Test(priority = 4)
    public void unfavoriteQuote() {
        Assert.assertNotNull(quote);

        Response response = QuotesAPI.unfavoriteQuote(quote.getId());
        Assert.assertEquals(response.getStatusCode(), 200);

        Quotes updated = response.as(Quotes.class);
        Assert.assertEquals(updated.getId(), quote.getId());
        Assert.assertFalse(updated.isFavorite());

        quote = updated;
    }

    @Test(priority = 5)
    public void favoriteInvalidQuote() {
        int invalidId = -999;

        Response response = QuotesAPI.favoriteQuote(invalidId);
        Assert.assertNotEquals(response.getStatusCode(), 200);

        Assert.assertNotNull(response.jsonPath().get("status"));
        Assert.assertNotNull(response.jsonPath().get("error"));
    }

    @Test(priority = 6)
    public void hideQuote() {
        Assert.assertNotNull(quote);

        Response response = QuotesAPI.hideQuote(quote.getId());
        Assert.assertEquals(response.getStatusCode(), 200);

        Quotes updated = response.as(Quotes.class);
        Assert.assertTrue(updated.isHidden());

        quote = updated;
    }

    @Test(priority = 7)
    public void unhideQuote() {
        Assert.assertNotNull(quote);

        Response response = QuotesAPI.unhideQuote(quote.getId());
        Assert.assertEquals(response.getStatusCode(), 200);

        Quotes updated = response.as(Quotes.class);
        Assert.assertFalse(updated.isHidden());

        quote = updated;
    }
}
