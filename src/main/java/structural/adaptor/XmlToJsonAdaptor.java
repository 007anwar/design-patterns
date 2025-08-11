package structural.adaptor;

import org.json.XML;


public class XmlToJsonAdaptor implements JsonData{
    @Override
    public String getJson(String xml) {
        return XML.toJSONObject(xml).toString();
    }
}
