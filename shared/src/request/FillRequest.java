package request;

/**
 * FillRequest
 */
public class FillRequest {
    /**
     * Username to fill data for
     */
    String username;
    /**
     * # of generations to fill
     */
    int generations;

    /**
     * Makes FillRequest object
     * @param username Username to fill data for
     * @param generations # of generations to fill
     */
    public FillRequest(String username, int generations) {
        this.username = username;
        this.generations = generations;
    }

    public String getUsername() {
        return username;
    }

    public int getGenerations() {
        return generations;
    }
}
