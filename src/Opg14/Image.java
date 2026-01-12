package Opg14;

public class Image {
    String fileName;
    double width, height;

    public Image(String fileName, double width, double height) {
        if (isKnownFileType(fileName)) {
            this.fileName = fileName;
            this.width = width;
            this.height = height;
        }
        else{
            throw new IllegalArgumentException("Ikke gyldigt filnavn :"+fileName);
        }
    }

    public boolean isKnownFileType(String fileName) {
        String[] fileType = fileName.toLowerCase().split("\\.");
        String validFileType = fileType[fileType.length - 1];
        for (FileTypes ft : FileTypes.values()) {
            if (ft.name().equals(validFileType)) {
                return true;
            }
        }
        return false;
    }

    public boolean isPortrait() {
        return height > width;
    }

    public boolean isLandscape() {
        return width > height;
    }
}

/*
Tider:
07-01 : 12,15
 */
