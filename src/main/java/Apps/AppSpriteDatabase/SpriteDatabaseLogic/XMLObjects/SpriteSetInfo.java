package Apps.AppSpriteDatabase.SpriteDatabaseLogic.XMLObjects;
import jakarta.xml.bind.annotation.*;
@XmlAccessorType(XmlAccessType.FIELD)
public class SpriteSetInfo {
    @XmlElement(name = "Id")
    private String ID;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "FileName")
    private String fileName;
    @XmlElement(name = "Sprites")
    private Sprites Sprite = new Sprites();
    @XmlElement(name = "Textures")
    private Textures Texture = new Textures();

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

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Sprites getSprite() {
        return Sprite;
    }

    public void setSprite(Sprites sprite) {
        Sprite = sprite;
    }

    public Textures getTexture() {
        return Texture;
    }

    public void setTexture(Textures texture) {
        Texture = texture;
    }
}
