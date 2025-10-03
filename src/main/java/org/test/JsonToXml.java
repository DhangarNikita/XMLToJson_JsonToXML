package org.test;

import org.json.JSONObject;
import org.json.XML;

public class JsonToXml {
    public static void main(String[] args) {
        String jsonStr = "{\n" +
                "\temployee : {\n" +
                "\t\t\"emp_id\" : 101,\n" +
                "\t\t\"name\" : \"Sneha\",\n" +
                "\t\t\"cmpName\" : \"Cdm Smith\"\n" +
                "\t}\n" +
                "}";

        JSONObject jsonObject = new JSONObject(jsonStr);
        System.out.println(XML.toString(jsonObject));

    }
}
