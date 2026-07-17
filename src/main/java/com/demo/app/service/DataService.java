package com.demo.app.service;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
@Service
public class DataService {
    public String parseIncomingData(String xml) {
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            Document doc = dbf.newDocumentBuilder().parse(new ByteArrayInputStream(xml.getBytes()));
            return doc.getDocumentElement().getNodeName();
        } catch (Exception e) { return "Error"; }
    }
}