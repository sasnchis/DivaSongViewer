package Apps.AppSpriteDatabase.SpriteDatabaseLogic.XMLObjects;
import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
public class SpriteTextureInfo {
    @XmlElement(name = "Id")
    private String ID;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "Index")
    private String index;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }
}
