package Apps.AppSpriteDatabase.SpriteDatabaseLogic.XMLObjects;

import jakarta.xml.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
public class SpriteSets {
    @XmlElement(name = "SpriteSetInfo")
    List<SpriteSetInfo> spriteSetInfoList = new ArrayList<>();

    public List<SpriteSetInfo> getSpriteSetInfoList() {
        return spriteSetInfoList;
    }

    public void setSpriteSetInfoList(List<SpriteSetInfo> spriteSetInfoList) {
        this.spriteSetInfoList = spriteSetInfoList;
    }
}
