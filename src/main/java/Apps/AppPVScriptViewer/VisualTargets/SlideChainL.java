package Apps.AppPVScriptViewer.VisualTargets;

import Apps.AppPVScriptViewer.TargetImages;
import LogicAndObjects.Objects.PVScript.Targets.TargetType;

public class SlideChainL extends DivaTarget {
    public SlideChainL(double posX, double posY, double angle, double distance, double amplitude, double frequency) {
        super(posX, posY, angle, distance, amplitude, frequency);
        this.type = TargetType.SlideChainL;
        sizeFly /= 1.5;
        setImages();
    }

    public SlideChainL(double posX, double posY, double angle, double distance, double amplitude, double frequency, boolean sync) {
        super(posX, posY, angle, distance, amplitude, frequency, sync);
        this.type = TargetType.SlideChainL;
        sizeFly /= 1.5;
        setImages();
    }

    public void setImages() {
        noteFlyImage = TargetImages.getAppearByType(TargetType.SlideL, false, false);
        noteFlySyncImage = TargetImages.getAppearByType(TargetType.SlideL, true, false);
        targetImage = TargetImages.getTargetByType(type, false);
        targetSyncImage = TargetImages.getTargetByType(type, true);
    }
}
