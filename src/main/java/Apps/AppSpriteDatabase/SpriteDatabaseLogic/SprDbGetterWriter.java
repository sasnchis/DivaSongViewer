package Apps.AppSpriteDatabase.SpriteDatabaseLogic;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.Folders.XmlFile;
import Apps.AppSpriteDatabase.SpriteDatabaseLogic.XMLObjects.SpriteDatabase;
import Utility.ReadersAndWriters.TxtWriter;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.*;
import java.util.stream.Collectors;

public class SprDbGetterWriter {
    private XmlFile xmlFile;

    public SprDbGetterWriter(XmlFile file) throws IncorrectFile {
        if (!file.exists()) throw new IncorrectFile("Xml file not exists");
        if (!file.getFileName().contains("spr_db")) throw new IncorrectFile("Not spr_db file");
        this.xmlFile = file;
    }

    public XmlFile getXmlFile() {
        return xmlFile;
    }

    public SpriteDatabase unmarshaller() throws FileNotFoundException, JAXBException {
        BufferedReader br = new BufferedReader(new FileReader(xmlFile.getFullPath()));
        String body = br.lines().collect(Collectors.joining());
        StringReader reader = new StringReader(body);
        JAXBContext context = JAXBContext.newInstance(SpriteDatabase.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();
        return (SpriteDatabase) unmarshaller.unmarshal(reader);
    }

    public String marshaller(SpriteDatabase spriteDatabase) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(SpriteDatabase.class);
        StringWriter writer = new StringWriter();
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        marshaller.marshal(spriteDatabase, writer);
        String output = writer.toString().replace(" standalone=\"yes\"", "");
        return output;
    }

    public boolean writer(SpriteDatabase spriteDatabase) {
        try {
            String toWrite = marshaller(spriteDatabase);
            TxtWriter writer = new TxtWriter(xmlFile.getFile());
            writer.writingToFile(toWrite);
            return true;
        } catch (JAXBException e) {
            e.printStackTrace();
        }
        return false;
    }
}

