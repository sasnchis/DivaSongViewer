package LogicAndObjects.Objects.Mods.UsefulMods;

class UsefulModJson {
    private final String name;
    private final String link;
    private final String description;

    public UsefulModJson(String name, String link, String description) {
        this.name = name;
        this.link = link;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getLink() {
        return link;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "\t\t\"name\": " + "\"" + name + "\",\n" +
                "\t\t\"link\": " + "\"" + link + "\",\n" +
                "\t\t\"description\": " + "\"" + description + "\",\n";
    }
}