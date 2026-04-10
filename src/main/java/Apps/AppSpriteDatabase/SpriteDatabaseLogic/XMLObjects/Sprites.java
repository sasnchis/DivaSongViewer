package Apps.AppSpriteDatabase.SpriteDatabaseLogic.XMLObjects;

import jakarta.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
public class Sprites {
    @XmlElement(name = "SpriteInfo")
    List<SpriteInfo> spritesInfoList = new ArrayList<>();

    public List<SpriteInfo> getSpritesInfoList() {
        return spritesInfoList;
    }

    public void setSpritesInfoList(List<SpriteInfo> spritesInfoList) {
        this.spritesInfoList = spritesInfoList;
    }
}