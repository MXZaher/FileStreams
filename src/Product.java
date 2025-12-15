import java.io.Serializable;

public class Product implements Serializable {
    private String id;
    private String name;
    private String description;
    private double cost;

    public Product(String id, String name, String description, double cost){
        this.id = id;
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    public String getID() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getCost() {
        return cost;
    }

    public void setID(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + cost +
                '}';
    }

    public String toCSV() {
        return id + "," + name + "," + description + "," + cost;
    }

    public String toJSON() {
        return "{" +
                "\"id\":\"" + id + '\"' +
                ", \"name\":\"" + name + '\"' +
                ", \"description\":\"" + description + '\"' +
                ", \"price\":" + cost +
                '}';
    }

    public String toXML() {
        return "<Product>" +
                "<id>" + id + "</id>" +
                "<name>" + name + "</name>" +
                "<description>" + description + "</description>" +
                "<price>" + cost + "</price>" +
                "</Product>";
    }

    public String formatName(){
        return String.format("%-35s", name);
    }

    public String formatDescription(){
        return String.format("%-75s", description);
    }

    public String formatID(){
        return String.format("%-6s", id);
    }
}
