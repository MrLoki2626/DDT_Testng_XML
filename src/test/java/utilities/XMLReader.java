package utilities;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.*;
public class XMLReader {
    public static Object[][] getLoginData() throws Exception {
        File file = new File("src/test/resources/loginData.xml");
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(file);
        NodeList nodeList = document.getElementsByTagName("login");
        List<Object[]> data = new ArrayList<Object[]>();
        for(int i=0;i<nodeList.getLength();i++) {
            Element element = (Element) nodeList.item(i);
            String username =
                    element.getElementsByTagName("username").item(0).getTextContent();
            String password =
                    element.getElementsByTagName("password").item(0).getTextContent();
            data.add(new Object[]{username,password});
        }
        return data.toArray(new Object[0][]);
    }
}