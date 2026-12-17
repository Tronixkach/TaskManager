package taskmanager;

public enum Status {
    TODO("TO DO"), IN_PROGRESS("IN PROGRESS"), DONE("DONE");

    private final String str;

    Status(String str)
    {
        this.str = str;
    }
    String getDescription()
    {
        return str;
    }
}
