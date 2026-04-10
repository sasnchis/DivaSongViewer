package Apps.AppSpriteDatabase.SpriteDatabaseLogic.XMLObjects;

import jakarta.xml.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "SpriteDatabase")
@XmlAccessorType(XmlAccessType.FIELD)
public class SpriteDatabase {
    @XmlAttribute(name = "xmlns:xsd")
    private String xsd = "http://www.w3.org/2001/XMLSchema";
    @XmlAttribute(name = "xmlns:xsi")
    private String xsi = "http://www.w3.org/2001/XMLSchema-instance";
    @XmlElement(name = "Format")
    private String format;
    @XmlElement(name = "Endianness")
    private String Endianness;
    @XmlElement(name = "SpriteSets")
    private List<SpriteSets> spriteSets = new ArrayList<>();

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public String getEndianness() {
        return Endianness;
    }

    public void setEndianness(String endianness) {
        Endianness = endianness;
    }

    public String getXsd() {
        return xsd;
    }

    public void setXsd(String xsd) {
        this.xsd = xsd;
    }

    public String getXsi() {
        return xsi;
    }

    public void setXsi(String xsi) {
        this.xsi = xsi;
    }

    public List<SpriteSets> getSpriteSets() {
        return spriteSets;
    }

    public void setSpriteSets(List<SpriteSets> spriteSets) {
        this.spriteSets = spriteSets;
    }
}
