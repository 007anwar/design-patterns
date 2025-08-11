package structural.adaptor;

public class UserClass {
    public static void main(String[] args) {
        new UserClass().getJsonDataAndPrint();
    }
    public void getJsonDataAndPrint()
    {
        String xmlData = XmlDataProvider.getXmlData();
        String json = new XmlToJsonAdaptor().getJson(xmlData);
        System.out.println(json);
    }
}
