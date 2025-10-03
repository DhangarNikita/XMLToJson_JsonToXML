package org.test;

import org.json.JSONObject;
import org.json.XML;

public class XmlToJson {
    public static void main(String[] args) {
        String xmlStr = "<employee>\n" +
                "<emp_id>1</emp_id>\n" +
                "<name>John</name>\n" +
                "<cmpName>TATA</cmpName>\n" +
                "</employee>";

        JSONObject jsonObject = XML.toJSONObject(xmlStr);
        System.out.println(jsonObject.toString(4));

    }
}
