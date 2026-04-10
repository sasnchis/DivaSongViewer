package Apps.AppSpriteDatabase.SpriteDatabaseLogic.XMLObjects;
import jakarta.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
public class Textures {
    @XmlElement(name = "SpriteTextureInfo")
    List<SpriteTextureInfo> spriteTextureInfoList = new ArrayList<>();

    public List<SpriteTextureInfo> getSpriteTextureInfoList() {
        return spriteTextureInfoList;
    }

    public void setSpriteTextureInfoList(List<SpriteTextureInfo> spriteTextureInfoList) {
        this.spriteTextureInfoList = spriteTextureInfoList;
    }
}
