package pojos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * POJO representing a Quote object returned by the API.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Quotes {

    // === Basic Quote Info ===
    private int id;
    private String author;
    
    @JsonProperty("author_permalink")
    private String authorPermalink;

    private String body;
    private String url;

    // === Voting / Engagement ===
    @JsonProperty("favorites_count")
    private int favoritesCount;

    @JsonProperty("upvotes_count")
    private int upvotesCount;

    @JsonProperty("downvotes_count")
    private int downvotesCount;

    // === Flags ===
    private boolean dialogue;

    @JsonProperty("private")
    private boolean privateQuote;

    private boolean favorite;
    private boolean hidden;

    // === Optional Dialogue Info ===
    private List<Map<String, Object>> lines;
    private String source;
    private String context;
    private List<String> tags;

    // === Flatten nested user_details.favorite & hidden ===
    @JsonProperty("user_details")
    private void unpackUserDetails(Map<String, Object> userDetails) {
        if (userDetails != null) {
            Object fav = userDetails.get("favorite");
            Object hid = userDetails.get("hidden");

            if (fav instanceof Boolean) this.favorite = (Boolean) fav;
            if (hid instanceof Boolean) this.hidden = (Boolean) hid;
        }
    }

    // === Getters and Setters ===

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getAuthorPermalink() { return authorPermalink; }
    public void setAuthorPermalink(String authorPermalink) { this.authorPermalink = authorPermalink; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public int getFavoritesCount() { return favoritesCount; }
    public void setFavoritesCount(int favoritesCount) { this.favoritesCount = favoritesCount; }

    public int getUpvotesCount() { return upvotesCount; }
    public void setUpvotesCount(int upvotesCount) { this.upvotesCount = upvotesCount; }

    public int getDownvotesCount() { return downvotesCount; }
    public void setDownvotesCount(int downvotesCount) { this.downvotesCount = downvotesCount; }

    public boolean isDialogue() { return dialogue; }
    public void setDialogue(boolean dialogue) { this.dialogue = dialogue; }

    public boolean isPrivateQuote() { return privateQuote; }
    public void setPrivateQuote(boolean privateQuote) { this.privateQuote = privateQuote; }

    public boolean isFavorite() { return favorite; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }

    public boolean isHidden() { return hidden; }
    public void setHidden(boolean hidden) { this.hidden = hidden; }

    public List<Map<String, Object>> getLines() { return lines; }
    public void setLines(List<Map<String, Object>> lines) { this.lines = lines; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getContext() { return context; }
    public void setContext(String context) { this.context = context; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
}
